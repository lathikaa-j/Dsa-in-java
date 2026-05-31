import java.util.*;
public class Operations
{
    static void insert(int [] arr, int size , int e, int pos)
    {
        for(int i= size; i>pos-1; i--)
        {
            arr[i]= arr[i-1];
        }
        arr[pos-1]= e;
    }
    static void delete(int arr[], int size, int pos)
    {
        for(int i = pos-1; i<size-1;i++)
        {
            arr[i]= arr[i+1];
        }
    }
    static void display(int arr[], int size)
    {
        if(size==0)
        {
            System.out.println("Array is empty");
        }
        for(int i = 0; i<size;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
     
    public static void main(String args[])
    {
            Scanner s= new Scanner(System.in);
            System.out.println("Enter the size of array");
            int n= s.nextInt();
            int [] arr= new int[n+1];
            System.out.println("Enter the elements of array");
            for(int i=0;i<n;i++)
            {
                arr[i] = s.nextInt();
            }
            System.out.println("Insert");
            System.out.println("Delete");
            System.out.println("Display");
            System.out.println("Exit");
            int choice;
            do
            {
                System.out.println("Enter Choice");
                choice = s.nextInt();
                switch(choice)
                {
                    case 1:
                        System.out.print("Enter value: ");
                        int val= s.nextInt();
                        System.out.print("Enter position: ");
                        int pos = s.nextInt();
                        if(pos<1 || pos>n+1)
                            System.out.println("Invalid position");
                        else
                        {
                            insert(arr,n,val,pos);
                            n++;
                            System.out.println("Success");
                        }
                        break;
                    case 2:
                        System.out.print("Enter position: ");
                        pos = s.nextInt();
                        if(pos<1 || pos>n)
                            System.out.println("Invalid position");
                        else
                        {
                            delete(arr,n,pos);
                            n--;
                            System.out.println("Success");
                        }
                        break;
                    case 3:
                        display(arr, n);
                        break;
                    case 4:
                        break;
                }
                
            }while(choice !=4);
        
    }  
}

