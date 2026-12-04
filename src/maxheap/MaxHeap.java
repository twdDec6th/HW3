
package maxheap;


public class MaxHeap {
public static void heapify(int[] A,int i,int heapSize)
{
    int l=2*i;
    int r=2*i+1;
    int largest;
    if (l<=heapSize&&A[l]>A[i])
    {
        largest=l;
    } else 
    {
        largest=i;
    }
    if (r<=heapSize&&A[r]>A[largest]) 
    {
        largest=r;
    }

    if (largest!=i) {
        int temp=A[i];
        A[i]=A[largest];
        A[largest]=temp;
        heapify(A,largest,heapSize);
    }
}
    
    public static void main(String[] args) {
     int[] A={0,10,15,20,4,7};
     heapify(A,1,5);
     for (int i=1;i<=5;i++)
     {
       System.out.print(A[i] + " ");  
    }
    }
    
}
