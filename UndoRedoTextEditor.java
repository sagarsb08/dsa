import java.util.Scanner;
import java.util.Stack;

public class UndoRedoTextEditor {
    private StringBuilder text;
    private Stack<String> undoStack;
    private Stack<String> redoStack;

    public UndoRedoTextEditor() {
        this.text = new StringBuilder();
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }

    // Push current state to undoStack before applying a new action
    public void write(String newText) {
        undoStack.push(text.toString());
        redoStack.clear(); // New action invalidates redo history
        text.append(newText);
        System.out.println("Current Text: "" + text + """);
    }

    // Delete last n characters
    public void deleteLast(int count) {
        if (count <= 0 || text.length() == 0) {
            System.out.println("Nothing to delete.");
            return;
        }
        undoStack.push(text.toString());
        redoStack.clear();
        int deleteCount = Math.min(count, text.length());
        text.delete(text.length() - deleteCount, text.length());
        System.out.println("Current Text: "" + text + """);
    }

    // Undo last action
    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
        redoStack.push(text.toString());
        text = new StringBuilder(undoStack.pop());
        System.out.println("Undo performed. Current Text: "" + text + """);
    }

    // Redo last undone action
    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo.");
            return;
        }
        undoStack.push(text.toString());
        text = new StringBuilder(redoStack.pop());
        System.out.println("Redo performed. Current Text: "" + text + """);
    }

    public void showText() {
        System.out.println("Current Text: "" + text + """);
    }

    public static void main(String[] args) {
        UndoRedoTextEditor editor = new UndoRedoTextEditor();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Undo-Redo Text Editor Simulation ===");
        System.out.println("Commands: write <text> | delete <n> | undo | redo | show | exit");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting editor.");
                break;
            } else if (input.equalsIgnoreCase("undo")) {
                editor.undo();
            } else if (input.equalsIgnoreCase("redo")) {
                editor.redo();
            } else if (input.equalsIgnoreCase("show")) {
                editor.showText();
            } else if (input.toLowerCase().startsWith("write ")) {
                editor.write(input.substring(6));
            } else if (input.toLowerCase().startsWith("delete ")) {
                try {
                    int n = Integer.parseInt(input.substring(7).trim());
                    editor.deleteLast(n);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number of characters to delete.");
                }
            } else {
                System.out.println("Unknown command. Try: write <text>, delete <n>, undo, redo, show, exit");
            }
        }
        scanner.close();
    }
}
