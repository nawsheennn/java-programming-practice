public class DelimiterMatching
{
    public boolean isDelimiterMatching (String inputExpr)
    {
        Stack stack = new Stack (inputExpr.length());
        boolean matched = true;
        for (int i=0; i<inputExpr.length(); i++)
        {
            if (inputExpr.charAt(i) =='(' || inputExpr.charAt(i)=='[' || inputExpr.charAt(i)=='{')
            {
                stack.push(inputExpr.charAt(i));
            }
            else if ((inputExpr.charAt(i)==')' && stack.peek()=='(') || 
            (inputExpr.charAt(i)==']' && stack.peek()=='[') || 
            (inputExpr.charAt(i)=='}' && stack.peek()=='{'))
            {
                stack.pop();
            }
            else if ((inputExpr.charAt(i)==')' && stack.peek()!='(') || 
            (inputExpr.charAt(i)==']' && stack.peek()!='[') || 
            (inputExpr.charAt(i)=='}' && stack.peek()!='{'))
            {
                System.out.println("Mismatch found: " +inputExpr.charAt(i)+ " at " +i);
                matched = false;
                stack.pop();
            }
        }
        if (matched == true) {
            return true;
        }
        else
            return false;
    } 
} //{(a+b)*(c+d)}
// {(a+b)+[x*c+d)}}
