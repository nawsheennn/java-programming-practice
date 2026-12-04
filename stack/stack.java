public class Stack {
    private int stackSize;
    private char [] stackArr;
    private int top = -1;
    
    Stack (int size)
    {
        stackSize = size;
        stackArr = new char [stackSize];
    }
    
    public void push (char item)
    {
        if (top>=-1 && top<stackSize-1)
        {
            stackArr[++top] = item;
        }
    }
    
    public char pop ()
    {
        if (top>=0 && top<stackSize)
        {
            return stackArr[top--];
        }
        else return 0;
    }
    
    public char peek ()
    {
        if (top>=0 && top<stackSize)
        {
            return stackArr[top];
        }
        else return 0;
    }
    
    public boolean isStackEmpty()
    {
        if (top<0)
        {
            return true;
        }
        else return false;
    }
    
    public boolean isStackFull()
    {
        if (top>=stackSize)
        {
            return true;
        }
        else return false;
    }
}
