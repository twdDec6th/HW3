
package bulidheap.min;

public class BulidHeapMin {


    public static void heapify(int[] A,int i,int heapSize)
    {
        int l=2*i;
        int r=2*i+1;
        int smallest;
        if (l<=heapSize&&A[l]<A[i])
        {
            smallest=l;
        }
        else 
        {
            smallest=i;
        }

        if (r<=heapSize&&A[r]<A[smallest])
        {
            smallest = r;
        }

        if (smallest!= i) 
        {
            int temp=A[i];
            A[i]=A[smallest];
            A[smallest]=temp;
            heapify(A,smallest,heapSize);
        }
    }

    public static void buildHeap(int[] A)
    {
        int heapSize=A.length-1;
        for (int i=heapSize/2;i>=1;i--)
        {
            heapify(A,i,heapSize);
        }
    }

    public static void main(String[] args) {

        int[] A={0,20,15,10,4,7,8};
        buildHeap(A);

        for (int i=1;i<A.length;i++) 
        {
            System.out.print(A[i] + " ");
        }
    }
}
  
  
