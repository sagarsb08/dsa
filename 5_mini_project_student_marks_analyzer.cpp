#include <iostream>
#include <iomanip>
using namespace std;

void sortDescending(float marks[], int n) {
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            if (marks[j] < marks[j + 1]) {
                float temp = marks[j];
                marks[j] = marks[j + 1];
                marks[j + 1] = temp;
            }
        }
    }
}

int main() {
    int n;
    cout << "=== Student Marks Analyzer ===" << endl;
    cout << "Enter number of students: ";
    cin >> n;

    if (n <= 0) {
        cout << "Invalid number of students." << endl;
        return 0;
    }

    float marks[n];
    float sum = 0.0;

    for (int i = 0; i < n; i++) {
        cout << "Enter marks for student " << i + 1 << ": ";
        cin >> marks[i];
        sum += marks[i];
    }

    sortDescending(marks, n);

    float average = sum / n;

    cout << "
--- Analysis Report ---" << endl;
    cout << "Sorted Marks (Highest to Lowest): ";
    for (int i = 0; i < n; i++) {
        cout << marks[i] << " ";
    }
    cout << endl;

    int topCount = (n < 3) ? n : 3;
    cout << "Top " << topCount << " Marks: ";
    for (int i = 0; i < topCount; i++) {
        cout << marks[i] << (i < topCount - 1 ? ", " : "");
    }
    cout << endl;

    cout << fixed << setprecision(2);
    cout << "Average Score: " << average << endl;

    return 0;
}
