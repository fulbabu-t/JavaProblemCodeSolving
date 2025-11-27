import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class classroom {
  static class Edge {
    int src;
    int dest;
    int wt;

    public Edge(int s, int d, int w) {
      this.src = s;
      this.dest = d;
      this.wt = w;
    }
  }

  public static void createGraph(ArrayList<Edge> graph[]) {
    for (int i = 0; i < graph.length; i++) {
      graph[i] = new ArrayList<Edge>();
    }
    graph[0].add(new Edge(0, 2, 1));
    graph[1].add(new Edge(1, 0, 1));
    graph[2].add(new Edge(2, 3, 1));
    graph[3].add(new Edge(3, 0, 1));
  }
  public static void topSort(ArrayList<Edge> graph[], int V) {
    int indegree[] = new int[V];
    for (int i = 0; i < V; i++) {
      for (Edge e : graph[i]) {
        indegree[e.dest]++;
      }
    }
    Queue<Integer> q = new LinkedList<>();

    for (int i = 0; i < V; i++) {
      if (indegree[i] == 0) {
        q.add(i);
      }
    }
    while (!q.isEmpty()) {
      int curr = q.poll();
      System.out.print(curr + " ");
      for (Edge e : graph[curr]) {
        indegree[e.dest]--;
        if (indegree[e.dest] == 0) {
          q.add(e.dest);
        }
      }
    }
    System.out.println();
  }
  public static void main(String args[]) {
    int V = 4;
    ArrayList<Edge> graph[] = new ArrayList[V];
    createGraph(graph);
    topSort(graph, V);
  }
}