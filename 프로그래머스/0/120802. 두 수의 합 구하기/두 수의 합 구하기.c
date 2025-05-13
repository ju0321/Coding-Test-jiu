#include <stdio.h>
#include <stdbool.h>
#include <stdlib.h>

int solution(int num1, int num2) {
    int answer = -1;
    answer = num1 + num2;
    return answer;
}

int main(){
    int num1 = 2;
    int num2 = 3;
    
    printf("%d" , solution(num1, num2));
}