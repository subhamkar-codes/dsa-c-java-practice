#include <stdio.h>
#include <stdlib.h>
struct stack
{
    int size;
    int top;
    int *arr;
};

int isFull(struct stack* ptr){
if (ptr -> top == ptr -> size -1)
{
    return 1;
}
else{
    return 0;
}
}

int isEmpty(struct stack* ptr){
if (ptr -> top == -1)
{
    return 1;
}
else{
    return 0;
}
}

void push(struct stack * ptr, int val){

    if (isFull(ptr))
    {
        printf("Stack Overflow\n");
    }
    else{
        ptr -> top++;
        ptr -> arr[ptr -> top] = val;
    } 
}

int pop(struct stack * ptr){


    if (isEmpty(ptr))
    {
        printf("Stack Underflow\n");
        return -1;
    }
    else{
       int val = ptr -> arr[ptr-> top];
       ptr->top--;
       return val;
    } 
}

int peek(struct stack * ptr , int i){
    if (ptr -> top - i +1 < 0)
    {
        printf("Invalid index\n");
        return -1;
    }
    else {
        return ptr-> arr[ptr->top - i+ 1];
    }
    
}

int stackTop(struct stack * ptr ){
    return ptr ->arr [ptr-> top];
}
int stackBottom(struct stack * ptr){
    return ptr -> arr[0];
}



int main(){
    struct stack *sp = (struct stack*) malloc (sizeof(struct stack));
        sp -> size = 10;
        sp -> top = -1;
        sp -> arr = (int *) malloc (sp -> size * sizeof(int));
        printf("Stack has been created successfully\n");
        printf("\n");
        
printf("Before Pushing, Full:  %d\n", isFull(sp));
printf("Before Pushing, Empty: %d\n", isEmpty(sp));

push(sp,1);
push(sp,2);
push(sp,3);
push(sp,4);
push(sp,5);
push(sp,6);
push(sp,7);
push(sp,8);
push(sp,9);
push(sp,10); 
// push(sp,11);


printf("\n");
printf("\n");

for (int j = 1; j <= sp->top+1; j++)
{
    printf("The value at position %d is %d\n", j , peek(sp, j));
    
}
printf("The top of the Stack is %d\n",stackTop(sp));
printf("The Bottom of the Stack is %d\n",stackBottom(sp));




    return 0;
}