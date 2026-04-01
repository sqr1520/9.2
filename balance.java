import java.util.Deque;
import java.util.Scanner;import java.util.ArrayDeque;
class balance{
    public static void main(String[] args) {
        System.out.println("Enter the parentheses:");
        Scanner sc = new Scanner(System.in);
        String n = sc.nextLine();
        char[] arr = n.toCharArray();
        Deque<Character> stack = new ArrayDeque<>();
        for(int i=0; i<n.length(); i++){
            char c =n.charAt(i);
            if(c=='(' ){
                stack.push('(');
            }
            else if(c=='['){
                stack.push('[');
            }
            else if(c=='{'){
                stack.push('{');}
            
           else if(c==')'){
                if(stack.isEmpty()||stack.pop()!='('){
                    System.out.println("Not balanced");
                    return;
                }
            }
                else if(c==']'){
                    if(stack.isEmpty()||stack.pop()!='['){
                        System.out.println("Not balanced");
                        return;
                    }
                }
                else if(c=='}'){
                    if(stack.isEmpty()||stack.pop()!='{'){
                        System.out.println("Not balanced");
                        return;
                    }
                }
                    else if(c=='}'){
                        if(stack.isEmpty()||stack.pop()!='{'){
                            System.out.println("Not balanced");
                            return;
                        }
                    }
            }
            if(stack.isEmpty()){
                System.out.println("Balanced");
            }
        }
    }

    
