// import java.util.ArrayList;
// import java.util.LinkedList;
// import java.util.Queue;

// class NoOfProvinces
// {
//     static int numProvinces(ArrayList<ArrayList<Integer>> adj, int n)
//     {
//         int count = 0;
//         boolean[] visited = new boolean[n];
//         for(int i=0; i<n; i++)
//         {
//             if(!visited[i])
//             {
//                 bfs(i,visited,adj);
//                 count++;
//             }
//         }
//         return count;
//     }
//     static void bfs(int i, boolean[] visited, ArrayList<ArrayList<Integer>> adj)
//     {
//         int n = adj.size();
//         Queue<Integer> q = new LinkedList<>();
//         q.add(i);
//         visited[i] = true;
//         while(q.size() > 0)
//         {
//             int front = q.remove();
//             for(int j=0; j<n; j++)
//             {
//                 if(adj.get(front).get(j)==1 && visited[j] == false)
//                 {
//                     q.add(j);
//                     visited[j] = true;
//                 }
//             }
//         }
//     }
// }


import java.util.ArrayList;
import java.util.Arrays;

class NoOfProvinces
{
    static int numProvinces(ArrayList<ArrayList<Integer>> adj, int n)
    {
        DSU dsu = new DSU(n);
        for(int i=0; i<n; i++)
        {
            for(int j=0; j<n; j++)
            {
                if(adj.get(i).get(j) == 1)
                {
                    if(dsu.groupLeader(i) != dsu.groupLeader(j))
                        dsu.union(i,j);
                }
            }
        }
        int count = 0;
        for(int i=0; i<n; i++)
        {
            if(dsu.parent[i] == i)
                count++;
        }
        return count;
    }
    static class DSU
    {
        int[] parent;
        private int[] size;
        DSU(int vertices)
        {
            parent = new int[vertices];
            for(int i=0; i<vertices; i++)
                make(i);
            size = new int[vertices];
            Arrays.fill(size,1);
        }
        void make(int n)
        {
            parent[n] = n;
        }
        int groupLeader(int n)
        {
            if(parent[n] == n)
                return n;
            return parent[n] = groupLeader(parent[n]);
        }
        void union(int a, int b)
        {
            a = groupLeader(a);
            b = groupLeader(b);
            if(size[a] > size[b])
            {
                parent[b] = a;
                size[a] += size[b];
            }
            else
            {
                parent[a] = b;
                size[b] += size[a];
            }
        }
    }
}