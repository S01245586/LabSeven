class Main {
  public static void main(String[] args) {
    // 1. Define the vertices (buildings) based on the campus map
    String[] buildings = {
            "Liberal Arts",              // 0
            "Student Services",          // 1
            "Health Careers & Sciences", // 2
            "Health Technologies Center",// 3
            "Recreation Center",         // 4
            "Technology Learning Center",// 5
            "Business & Technology",     // 6
            "Theatre"                    // 7
        };

    // 2-Define Edges
    // UNDIRECTED → add both (u,v) and (v,u)
        List<Edge> edges = new ArrayList<>();

        // Liberal Arts (0)
        edges.add(new Edge(0,1)); // → Student Services
        edges.add(new Edge(1,0));

        // Student Services (1)
        edges.add(new Edge(1,2));
        edges.add(new Edge(1,5));
        edges.add(new Edge(1,7));

        edges.add(new Edge(2,1));
        edges.add(new Edge(5,1));
        edges.add(new Edge(7,1));

        // Health Careers & Sciences (2)
        edges.add(new Edge(2,3)); // → Health Technologies
        edges.add(new Edge(3,2));

        // Health Technologies Center (3)
        edges.add(new Edge(3,4)); // → Recreation
        edges.add(new Edge(4,3));

        // Recreation Center (4)
        edges.add(new Edge(4,5)); // → Tech Learning
        edges.add(new Edge(5,4));

        // Technology Learning Center (5)
        edges.add(new Edge(5,6)); // → Business & Tech
        edges.add(new Edge(6,5));

        // Business & Technology (6)
        edges.add(new Edge(6,7)); // → Theatre
        edges.add(new Edge(7,6));

    // 3. Create the graph (name "graph") using the vertices and edges
    UnweightedGraph<String> graph =
                new UnweightedGraph<>(Arrays.asList(buildings), edges);

    // 4. Perform a depth-first search (name "dfs")(DFS) starting from the "Business & Technology" building
    UnweightedGraph<String>.SearchTree dfs = graph.dfs(6);

    // 5. Retrieve and print the search order of the DFS traversal
     System.out.println("DFS Search Order starting from Business & Technology:");
     System.out.println(dfs.getSearchOrder());
     System.out.println();

    // 6. Print the parent-child relationships for each vertex during the DFS traversal
    System.out.println("Parent-child relationships:");
        for (int i = 0; i < buildings.length; i++) {
            System.out.println("Vertex " + i + " (" + buildings[i] +
                    ") parent: " + dfs.getParent(i));
        }
        System.out.println();

    // 7. Call the printPath method (assuming this method exists in the UnweightedGraph class)
    System.out.println("\nPath to Health Technologies Center:");
    dfs.printPath(3);
    System.out.println("\n");

    System.out.println("Path to Student Services:");
    dfs.printPath(1);
    System.out.println("\n");

    System.out.println("Path to Recreation Center:");
    dfs.printPath(4);
    System.out.println("\n");

     // 8. Call printTree() to print the entire DFS tree (assuming this method exists in the UnweightedGraph class)
     System.out.println("DFS Tree:");
     dfs.printTree();
  }
}