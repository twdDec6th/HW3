package minheap;

public class MinHeap {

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
        if (r<=heapSize&&A[r]<A[smallest]) {
            smallest=r;
        }

        if (smallest!=i)
        {
            int temp=A[i];
            A[i]=A[smallest];
            A[smallest]=temp;
            heapify(A,smallest,heapSize);
        }
    }
    public static void main(String[] args) {
        int[] A={0,20,15,10,4,7};
        heapify(A,1,5);
        for (int i=1;i<=5;i++)
        {
            System.out.print(A[i]+" ");
        }
    }
}
