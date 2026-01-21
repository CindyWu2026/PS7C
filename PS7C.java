import java.util.ArrayList;
public class PS7C
{
    public static void main(String[] args)
    {
        sieve(20);
        goldbach(20);
        ArrayList<Integer> list1=new ArrayList<Integer>();
        list1.add(9);
        list1.add(8);
        list1.add(7);
        list1.add(3);
        list1.add(8);
        list1.add(1);
        list1.add(0);
        ArrayList<Integer> list2=new ArrayList<Integer>();
        list2.add(3);
        list2.add(5);
        list2.add(8);
        list2.add(9);
        list2.add(7);
        list2.add(3);
        list2.add(7);
        list2.add(2);
        list2.add(9);
        list2.add(0);
        //System.out.println(list1);
        // System.out.println(list2);
        ArrayList<Integer> add=bigInts(list1,list2);
        System.out.println(add);
    }
    public static ArrayList sieve(int n)
    {
        ArrayList<Integer> list=new ArrayList<Integer>();
        for(int i=2;i<=n;i++)
        {
            list.add(i);
        }
        for(int i=0;i<list.size();i++)
        {
            for(int j=0;j<list.size();j++)
            {
                if((int)list.get(j)%(int)list.get(i)==0 && i!=j)
                {
                    list.remove(j);
                    j-=1;
                }
            }
        }
        //System.out.println(list);
        return list;
    }
    public static void goldbach(int n)
    {
        ArrayList<Integer>list=sieve(n);
        for(int i=0;i<list.size();i++)
        {
            for(int j=i;j<list.size();j++)
            {
                if(((int)list.get(i)+(int)list.get(j))==n)
                {
                    System.out.println(list.get(i)+"+"+list.get(j)+"="+n);
                }
            }
        }
    }
    public static ArrayList<Integer> bigInts(ArrayList<Integer> a, ArrayList<Integer> b)
    {
        ArrayList<Integer> sum=new ArrayList<Integer>();
        ArrayList<Integer> l1=a;
        ArrayList<Integer> l2=b;
        boolean flag=false;
        int size;
        if(l2.size()>l1.size())
        {
            size=l2.size();
        }
        else
        {
            size=l1.size();
        }
        for(int i=l2.size();i<size;i++)
        {
            l2.add(0,0);
        }
        for(int i=l1.size();i<size;i++)
        {
            l1.add(0,0);
        }
        for(int i=size-1;i>=0;i--)
        {
            int m=0;
            m+=l1.get(i)+l2.get(i);
            //System.out.println(i);
            if(flag)
            {
                m+=1;
            }
            if(m>=10)
            {
                flag=true;
            }
            else
            {
                flag=false;
            }
            m%=10;
            //System.out.print(m);
            sum.add(0,m);
        }
        if(flag)
        {
            sum.add(0,1);
        }
        return sum;
    }
}