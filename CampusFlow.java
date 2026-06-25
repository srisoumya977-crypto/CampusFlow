import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.*;

/**
 * CampusFlow - University Campus Resource Management System
 * A single-file Java application demonstrating OOP, Data Structures, and Algorithms.
 */
public class CampusFlow {

    // =====================================================================
    // UTILITY: Scanner for all user input
    // =====================================================================
    static Scanner sc = new Scanner(System.in);

    // =====================================================================
    // MODULE 1 – FACILITY MANAGEMENT (Binary Search Tree)
    // =====================================================================

   
    /** Represents a campus facility */
    static class Facility {
        int facilityID;
        String facilityName;
        String facilityType;

        Facility(int id, String name, String type) {
            this.facilityID = id;
            this.facilityName = name;
            this.facilityType = type;
        }

        @Override
        public String toString() {
            return String.format("[ID: %d | Name: %-20s | Type: %s]", facilityID, facilityName, facilityType);
        }
    }

    /** BST Node for Facility */
    static class BSTNode {
        Facility data;
        BSTNode left, right;
        BSTNode(Facility f) { data = f; }
    }

    /** Binary Search Tree for Facility Management */
    static class FacilityBST {
        BSTNode root;

        BSTNode insert(BSTNode node, Facility f) {
            if (node == null) return new BSTNode(f);
            if (f.facilityID < node.data.facilityID) node.left = insert(node.left, f);
            else if (f.facilityID > node.data.facilityID) node.right = insert(node.right, f);
            else System.out.println("  Facility ID " + f.facilityID + " already exists.");
            return node;
        }

        void insert(Facility f) { root = insert(root, f); }

        BSTNode search(BSTNode node, int id) {
            if (node == null || node.data.facilityID == id) return node;
            if (id < node.data.facilityID) return search(node.left, id);
            return search(node.right, id);
        }

        BSTNode minNode(BSTNode node) {
            while (node.left != null) node = node.left;
            return node;
        }

        BSTNode delete(BSTNode node, int id) {
            if (node == null) { System.out.println("  Facility ID " + id + " not found."); return null; }
            if (id < node.data.facilityID) node.left = delete(node.left, id);
            else if (id > node.data.facilityID) node.right = delete(node.right, id);
            else {
                if (node.left == null) return node.right;
                if (node.right == null) return node.left;
                BSTNode min = minNode(node.right);
                node.data = min.data;
                node.right = delete(node.right, min.data.facilityID);
            }
            return node;
        }

        void delete(int id) { root = delete(root, id); }

        void inorder(BSTNode node) {
            if (node == null) return;
            inorder(node.left);
            System.out.println("  " + node.data);
            inorder(node.right);
        }

        void preorder(BSTNode node) {
            if (node == null) return;
            System.out.println("  " + node.data);
            preorder(node.left);
            preorder(node.right);
        }

        void postorder(BSTNode node) {
            if (node == null) return;
            postorder(node.left);
            postorder(node.right);
            System.out.println("  " + node.data);
        }
    }

    // =====================================================================
    // MODULE 2 – CLASSROOM BOOKING (AVL Tree)
    // =====================================================================

    /** Represents a classroom booking */
    static class Booking {
        int bookingID;
        String room;
        String date;
        String timeSlot;
        String bookedBy;

        Booking(int id, String room, String date, String timeSlot, String bookedBy) {
            this.bookingID = id; this.room = room; this.date = date;
            this.timeSlot = timeSlot; this.bookedBy = bookedBy;
        }

        @Override
        public String toString() {
            return String.format("[BID: %d | Room: %-10s | Date: %-12s | Slot: %-10s | By: %s]",
                    bookingID, room, date, timeSlot, bookedBy);
        }
    }

    /** AVL Tree Node */
    static class AVLNode {
        Booking data;
        AVLNode left, right;
        int height;
        AVLNode(Booking b) { data = b; height = 1; }
    }

    /** AVL Tree for Classroom Booking */
    static class BookingAVL {
        AVLNode root;

        int height(AVLNode n) { return n == null ? 0 : n.height; }
        int balance(AVLNode n) { return n == null ? 0 : height(n.left) - height(n.right); }

        AVLNode rotateRight(AVLNode y) {
            AVLNode x = y.left, T2 = x.right;
            x.right = y; y.left = T2;
            y.height = Math.max(height(y.left), height(y.right)) + 1;
            x.height = Math.max(height(x.left), height(x.right)) + 1;
            return x;
        }

        AVLNode rotateLeft(AVLNode x) {
            AVLNode y = x.right, T2 = y.left;
            y.left = x; x.right = T2;
            x.height = Math.max(height(x.left), height(x.right)) + 1;
            y.height = Math.max(height(y.left), height(y.right)) + 1;
            return y;
        }

        AVLNode insert(AVLNode node, Booking b) {
            if (node == null) return new AVLNode(b);
            if (b.bookingID < node.data.bookingID) node.left = insert(node.left, b);
            else if (b.bookingID > node.data.bookingID) node.right = insert(node.right, b);
            else { System.out.println("  Booking ID exists."); return node; }
            node.height = Math.max(height(node.left), height(node.right)) + 1;
            int bf = balance(node);
            if (bf > 1 && b.bookingID < node.left.data.bookingID) return rotateRight(node);
            if (bf < -1 && b.bookingID > node.right.data.bookingID) return rotateLeft(node);
            if (bf > 1 && b.bookingID > node.left.data.bookingID) { node.left = rotateLeft(node.left); return rotateRight(node); }
            if (bf < -1 && b.bookingID < node.right.data.bookingID) { node.right = rotateRight(node.right); return rotateLeft(node); }
            return node;
        }

        void insert(Booking b) { root = insert(root, b); }

        AVLNode minNode(AVLNode n) { while (n.left != null) n = n.left; return n; }

        AVLNode delete(AVLNode node, int id) {
            if (node == null) return null;
            if (id < node.data.bookingID) node.left = delete(node.left, id);
            else if (id > node.data.bookingID) node.right = delete(node.right, id);
            else {
                if (node.left == null || node.right == null) {
                    node = (node.left != null) ? node.left : node.right;
                } else {
                    AVLNode min = minNode(node.right);
                    node.data = min.data;
                    node.right = delete(node.right, min.data.bookingID);
                }
            }
            if (node == null) return null;
            node.height = Math.max(height(node.left), height(node.right)) + 1;
            int bf = balance(node);
            if (bf > 1 && balance(node.left) >= 0) return rotateRight(node);
            if (bf > 1 && balance(node.left) < 0) { node.left = rotateLeft(node.left); return rotateRight(node); }
            if (bf < -1 && balance(node.right) <= 0) return rotateLeft(node);
            if (bf < -1 && balance(node.right) > 0) { node.right = rotateRight(node.right); return rotateLeft(node); }
            return node;
        }

        void delete(int id) { root = delete(root, id); }

        AVLNode search(AVLNode node, int id) {
            if (node == null || node.data.bookingID == id) return node;
            if (id < node.data.bookingID) return search(node.left, id);
            return search(node.right, id);
        }

        void inorder(AVLNode node) {
            if (node == null) return;
            inorder(node.left);
            System.out.println("  " + node.data);
            inorder(node.right);
        }
    }

    // =====================================================================
    // MODULE 3 – FACILITY DATABASE INDEXING (B-Tree Simulation)
    // =====================================================================

    /** Simplified B-Tree simulation using sorted lists */
    static class BTreeSim {
        // Each "page" holds up to T*2-1 keys; we simulate with a flat sorted list for demonstration
        static final int T = 3; // min degree
        List<int[]> records = new ArrayList<>(); // {id, metaIndex}
        List<String> metaData = new ArrayList<>();

        void insert(int id, String info) {
            // Keep sorted by id
            int idx = Collections.binarySearch(records, new int[]{id, 0}, Comparator.comparingInt(a -> a[0]));
            if (idx >= 0) { System.out.println("  Record ID " + id + " already indexed."); return; }
            int pos = -idx - 1;
            metaData.add(info);
            records.add(pos, new int[]{id, metaData.size() - 1});
            System.out.println("  Inserted record ID " + id + " into B-Tree index.");
        }

        void search(int id) {
            int idx = Collections.binarySearch(records, new int[]{id, 0}, Comparator.comparingInt(a -> a[0]));
            if (idx >= 0) System.out.println("  Found: ID=" + id + " | " + metaData.get(records.get(idx)[1]));
            else System.out.println("  Record ID " + id + " not found.");
        }

        void display() {
            System.out.println("  B-Tree Indexed Records (" + records.size() + " entries):");
            for (int[] r : records) {
                System.out.printf("  [ID: %-5d | %s]%n", r[0], metaData.get(r[1]));
            }
        }
    }

    // =====================================================================
    // MODULE 4 – RANGE QUERIES (B+ Tree Simulation)
    // =====================================================================

    /** Simplified B+ Tree simulation: leaf nodes as sorted list, supports range queries */
    static class BPlusTreeSim {
        // Store (date-as-int, bookingID) pairs sorted by date
        // Date format: YYYYMMDD as int for easy comparison
        List<long[]> leaves = new ArrayList<>(); // {dateInt, bookingID}

        int dateToInt(String date) {
            // Expects YYYY-MM-DD
            try { return Integer.parseInt(date.replace("-", "")); }
            catch (Exception e) { return 0; }
        }

        void insert(String date, int bookingID) {
            int di = dateToInt(date);
            int pos = upperBound(di);
            leaves.add(pos, new long[]{di, bookingID});
            System.out.println("  Inserted booking " + bookingID + " on date " + date);
        }

        int upperBound(int di) {
            int lo = 0, hi = leaves.size();
            while (lo < hi) {
                int mid = (lo + hi) / 2;
                if (leaves.get(mid)[0] <= di) lo = mid + 1; else hi = mid;
            }
            return lo;
        }

        void rangeQuery(String from, String to) {
            int f = dateToInt(from), t = dateToInt(to);
            System.out.println("  Bookings from " + from + " to " + to + ":");
            boolean found = false;
            for (long[] entry : leaves) {
                if (entry[0] >= f && entry[0] <= t) {
                    System.out.printf("  Date: %s | BookingID: %d%n", intToDate((int) entry[0]), (int) entry[1]);
                    found = true;
                }
            }
            if (!found) System.out.println("  No bookings found in range.");
        }

        String intToDate(int d) {
            String s = String.valueOf(d);
            if (s.length() == 8) return s.substring(0,4) + "-" + s.substring(4,6) + "-" + s.substring(6,8);
            return s;
        }

        void display() {
            System.out.println("  All B+ Tree Leaf Records:");
            for (long[] e : leaves)
                System.out.printf("  Date: %s | BookingID: %d%n", intToDate((int) e[0]), (int) e[1]);
        }
    }

    // =====================================================================
    // MODULE 5 – USAGE ANALYTICS (Segment Tree)
    // =====================================================================

    static class SegmentTree {
        int[] tree, data;
        int n;

        SegmentTree(int[] arr) {
            n = arr.length;
            data = arr.clone();
            tree = new int[4 * n];
            build(1, 0, n - 1);
        }

        void build(int node, int lo, int hi) {
            if (lo == hi) { tree[node] = data[lo]; return; }
            int mid = (lo + hi) / 2;
            build(2 * node, lo, mid);
            build(2 * node + 1, mid + 1, hi);
            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }

        void update(int node, int lo, int hi, int idx, int val) {
            if (lo == hi) { data[idx] = val; tree[node] = val; return; }
            int mid = (lo + hi) / 2;
            if (idx <= mid) update(2 * node, lo, mid, idx, val);
            else update(2 * node + 1, mid + 1, hi, idx, val);
            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }

        int query(int node, int lo, int hi, int l, int r) {
            if (r < lo || hi < l) return 0;
            if (l <= lo && hi <= r) return tree[node];
            int mid = (lo + hi) / 2;
            return query(2 * node, lo, mid, l, r) + query(2 * node + 1, mid + 1, hi, l, r);
        }

        void update(int idx, int val) { update(1, 0, n - 1, idx, val); }
        int query(int l, int r) { return query(1, 0, n - 1, l, r); }

        void display(String[] labels) {
            System.out.println("  Room Usage Data:");
            for (int i = 0; i < n; i++)
                System.out.printf("  [%d] %-20s : %d hours%n", i, labels[i], data[i]);
        }
    }

    // =====================================================================
    // MODULE 6 – CUMULATIVE STATISTICS (Fenwick Tree / BIT)
    // =====================================================================

    static class FenwickTree {
        int[] bit;
        int n;

        FenwickTree(int size) { n = size; bit = new int[n + 1]; }

        void update(int i, int delta) {
            for (i++; i <= n; i += i & (-i)) bit[i] += delta;
        }

        int prefixSum(int i) {
            int s = 0;
            for (i++; i > 0; i -= i & (-i)) s += bit[i];
            return s;
        }

        int rangeSum(int l, int r) {
            return prefixSum(r) - (l > 0 ? prefixSum(l - 1) : 0);
        }
    }

    // =====================================================================
    // MODULE 7 – CAMPUS NETWORK GRAPH
    // =====================================================================

    static class CampusGraph {
        Map<String, List<String>> adjList = new LinkedHashMap<>();

        void addBuilding(String name) {
            adjList.putIfAbsent(name, new ArrayList<>());
            System.out.println("  Added building: " + name);
        }

        void addPathway(String from, String to) {
            adjList.computeIfAbsent(from, k -> new ArrayList<>()).add(to);
            adjList.computeIfAbsent(to, k -> new ArrayList<>()).add(from);
            System.out.println("  Pathway added: " + from + " <-> " + to);
        }

        void bfs(String start) {
            if (!adjList.containsKey(start)) { System.out.println("  Building not found."); return; }
            Set<String> visited = new LinkedHashSet<>();
            Queue<String> q = new LinkedList<>();
            q.add(start); visited.add(start);
            System.out.print("  BFS: ");
            while (!q.isEmpty()) {
                String cur = q.poll();
                System.out.print(cur + " ");
                for (String nb : adjList.getOrDefault(cur, new ArrayList<>()))
                    if (!visited.contains(nb)) { visited.add(nb); q.add(nb); }
            }
            System.out.println();
        }

        void dfs(String start, Set<String> visited) {
            visited.add(start);
            System.out.print(start + " ");
            for (String nb : adjList.getOrDefault(start, new ArrayList<>()))
                if (!visited.contains(nb)) dfs(nb, visited);
        }

        void dfs(String start) {
            if (!adjList.containsKey(start)) { System.out.println("  Building not found."); return; }
            System.out.print("  DFS: ");
            dfs(start, new LinkedHashSet<>());
            System.out.println();
        }

        void display() {
            System.out.println("  Campus Network Adjacency List:");
            for (Map.Entry<String, List<String>> e : adjList.entrySet())
                System.out.println("  " + e.getKey() + " -> " + e.getValue());
        }
    }

    // =====================================================================
    // MODULE 8 – SHORTEST PATH ALGORITHMS
    // =====================================================================

    static class ShortestPath {
        int V;
        int[][] adjMatrix; // weighted adjacency matrix (0 = no edge, except diagonal)
        String[] names;
        static final int INF = Integer.MAX_VALUE / 2;

        ShortestPath(int v, String[] names) {
            V = v; this.names = names;
            adjMatrix = new int[V][V];
            for (int[] row : adjMatrix) Arrays.fill(row, INF);
            for (int i = 0; i < V; i++) adjMatrix[i][i] = 0;
        }

        void addEdge(int u, int v, int w) { adjMatrix[u][v] = w; adjMatrix[v][u] = w; }

        // Dijkstra's Algorithm
        void dijkstra(int src) {
            int[] dist = new int[V]; Arrays.fill(dist, INF);
            boolean[] visited = new boolean[V];
            dist[src] = 0;
            for (int i = 0; i < V - 1; i++) {
                int u = -1;
                for (int j = 0; j < V; j++) if (!visited[j] && (u == -1 || dist[j] < dist[u])) u = j;
                if (u == -1 || dist[u] == INF) break;
                visited[u] = true;
                for (int j = 0; j < V; j++)
                    if (adjMatrix[u][j] != INF && dist[u] + adjMatrix[u][j] < dist[j])
                        dist[j] = dist[u] + adjMatrix[u][j];
            }
            System.out.println("  Dijkstra from " + names[src] + ":");
            for (int i = 0; i < V; i++)
                System.out.printf("    -> %-20s : %s%n", names[i], dist[i] == INF ? "UNREACHABLE" : dist[i]);
        }

        // Bellman-Ford Algorithm
        void bellmanFord(int src) {
            int[] dist = new int[V]; Arrays.fill(dist, INF);
            dist[src] = 0;
            for (int i = 0; i < V - 1; i++)
                for (int u = 0; u < V; u++)
                    for (int v = 0; v < V; v++)
                        if (adjMatrix[u][v] != INF && dist[u] != INF && dist[u] + adjMatrix[u][v] < dist[v])
                            dist[v] = dist[u] + adjMatrix[u][v];
            System.out.println("  Bellman-Ford from " + names[src] + ":");
            for (int i = 0; i < V; i++)
                System.out.printf("    -> %-20s : %s%n", names[i], dist[i] == INF ? "UNREACHABLE" : dist[i]);
        }

        // Floyd-Warshall Algorithm
        void floydWarshall() {
            int[][] dist = new int[V][V];
            for (int i = 0; i < V; i++) dist[i] = adjMatrix[i].clone();
            for (int k = 0; k < V; k++)
                for (int i = 0; i < V; i++)
                    for (int j = 0; j < V; j++)
                        if (dist[i][k] != INF && dist[k][j] != INF && dist[i][k] + dist[k][j] < dist[i][j])
                            dist[i][j] = dist[i][k] + dist[k][j];
            System.out.println("  Floyd-Warshall All-Pairs Shortest Paths:");
            System.out.printf("  %-20s", "FROM \\ TO");
            for (String n : names) System.out.printf("%-12s", n);
            System.out.println();
            for (int i = 0; i < V; i++) {
                System.out.printf("  %-20s", names[i]);
                for (int j = 0; j < V; j++)
                    System.out.printf("%-12s", dist[i][j] == INF ? "INF" : dist[i][j]);
                System.out.println();
            }
        }
    }

    // =====================================================================
    // MODULE 9 – SCHEDULING & MAINTENANCE (Topological Sort)
    // =====================================================================

    static class MaintenanceScheduler {
        Map<String, List<String>> graph = new LinkedHashMap<>();
        Map<String, Integer> inDegree = new LinkedHashMap<>();

        void addTask(String task) {
            graph.putIfAbsent(task, new ArrayList<>());
            inDegree.putIfAbsent(task, 0);
        }

        void addDependency(String from, String to) {
            // from must be done before to
            graph.computeIfAbsent(from, k -> new ArrayList<>()).add(to);
            inDegree.merge(to, 1, Integer::sum);
            inDegree.putIfAbsent(from, 0);
            graph.putIfAbsent(to, new ArrayList<>());
        }

        void topologicalSort() {
            Map<String, Integer> deg = new LinkedHashMap<>(inDegree);
            Queue<String> q = new LinkedList<>();
            for (Map.Entry<String, Integer> e : deg.entrySet())
                if (e.getValue() == 0) q.add(e.getKey());
            List<String> order = new ArrayList<>();
            while (!q.isEmpty()) {
                String cur = q.poll(); order.add(cur);
                for (String nb : graph.getOrDefault(cur, new ArrayList<>())) {
                    deg.merge(nb, -1, Integer::sum);
                    if (deg.get(nb) == 0) q.add(nb);
                }
            }
            if (order.size() != graph.size()) System.out.println("  Cycle detected! No valid schedule.");
            else { System.out.println("  Maintenance Schedule (Topological Order):"); order.forEach(t -> System.out.println("    -> " + t)); }
        }
    }

    // =====================================================================
    // MODULE 10 – SORTING & RANKING
    // =====================================================================

    static class Sorting {

        // Merge Sort
        static void mergeSort(int[] arr, int l, int r) {
            if (l >= r) return;
            int m = (l + r) / 2;
            mergeSort(arr, l, m); mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
        static void merge(int[] arr, int l, int m, int r) {
            int[] L = Arrays.copyOfRange(arr, l, m + 1), R = Arrays.copyOfRange(arr, m + 1, r + 1);
            int i = 0, j = 0, k = l;
            while (i < L.length && j < R.length) arr[k++] = L[i] <= R[j] ? L[i++] : R[j++];
            while (i < L.length) arr[k++] = L[i++];
            while (j < R.length) arr[k++] = R[j++];
        }

        // Quick Sort
        static void quickSort(int[] arr, int l, int r) {
            if (l >= r) return;
            int p = partition(arr, l, r);
            quickSort(arr, l, p - 1); quickSort(arr, p + 1, r);
        }
        static int partition(int[] arr, int l, int r) {
            int pivot = arr[r], i = l - 1;
            for (int j = l; j < r; j++) if (arr[j] <= pivot) { i++; int t = arr[i]; arr[i] = arr[j]; arr[j] = t; }
            int t = arr[i + 1]; arr[i + 1] = arr[r]; arr[r] = t;
            return i + 1;
        }

        // Heap Sort
        static void heapSort(int[] arr) {
            int n = arr.length;
            for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
            for (int i = n - 1; i > 0; i--) { int t = arr[0]; arr[0] = arr[i]; arr[i] = t; heapify(arr, i, 0); }
        }
        static void heapify(int[] arr, int n, int i) {
            int largest = i, l = 2 * i + 1, r = 2 * i + 2;
            if (l < n && arr[l] > arr[largest]) largest = l;
            if (r < n && arr[r] > arr[largest]) largest = r;
            if (largest != i) { int t = arr[i]; arr[i] = arr[largest]; arr[largest] = t; heapify(arr, n, largest); }
        }

        // Counting Sort
        static int[] countingSort(int[] arr) {
            int max = Arrays.stream(arr).max().orElse(0);
            int[] count = new int[max + 1], out = new int[arr.length];
            for (int x : arr) count[x]++;
            for (int i = 1; i <= max; i++) count[i] += count[i - 1];
            for (int i = arr.length - 1; i >= 0; i--) out[--count[arr[i]]] = arr[i];
            return out;
        }

        // Radix Sort
        static void radixSort(int[] arr) {
            int max = Arrays.stream(arr).max().orElse(0);
            for (int exp = 1; max / exp > 0; exp *= 10) radixCountSort(arr, exp);
        }
        static void radixCountSort(int[] arr, int exp) {
            int n = arr.length;
            int[] out = new int[n], count = new int[10];
            for (int x : arr) count[(x / exp) % 10]++;
            for (int i = 1; i < 10; i++) count[i] += count[i - 1];
            for (int i = n - 1; i >= 0; i--) out[--count[(arr[i] / exp) % 10]] = arr[i];
            System.arraycopy(out, 0, arr, 0, n);
        }

        static void printArray(int[] arr) {
            System.out.print("  [");
            for (int i = 0; i < arr.length; i++) { System.out.print(arr[i]); if (i < arr.length - 1) System.out.print(", "); }
            System.out.println("]");
        }
    }

    // =====================================================================
    // MODULE 11 – GREEDY ALGORITHMS
    // =====================================================================

    static class Greedy {

        // Activity Selection (sorted by finish time)
        static void activitySelection(int[] start, int[] finish, String[] names) {
            int n = start.length;
            Integer[] idx = new Integer[n];
            for (int i = 0; i < n; i++) idx[i] = i;
            Arrays.sort(idx, Comparator.comparingInt(i -> finish[i]));
            System.out.println("  Activity Selection (Classroom Scheduling):");
            int last = -1;
            for (int i : idx) {
                if (start[i] >= last) {
                    System.out.printf("    Selected: %-20s Start: %2d  Finish: %2d%n", names[i], start[i], finish[i]);
                    last = finish[i];
                }
            }
        }

        // Fractional Knapsack
        static void fractionalKnapsack(double[] values, double[] weights, double capacity, String[] items) {
            int n = items.length;
            Integer[] idx = new Integer[n];
            for (int i = 0; i < n; i++) idx[i] = i;
            Arrays.sort(idx, (a, b) -> Double.compare(values[b] / weights[b], values[a] / weights[a]));
            double totalValue = 0;
            System.out.println("  Fractional Knapsack (Facility Time Slot Optimization):");
            for (int i : idx) {
                if (capacity <= 0) break;
                double take = Math.min(weights[i], capacity);
                double gain = take * (values[i] / weights[i]);
                totalValue += gain;
                capacity -= take;
                System.out.printf("    Item: %-20s Take: %.2f / %.2f  Value Gained: %.2f%n",
                        items[i], take, weights[i], gain);
            }
            System.out.printf("  Total Value: %.2f%n", totalValue);
        }
    }

    // =====================================================================
    // MODULE 12 – DYNAMIC PROGRAMMING
    // =====================================================================

    static class DynamicProgramming {

        // 0/1 Knapsack
        static void knapsack01(int[] values, int[] weights, int capacity, String[] items) {
            int n = items.length;
            int[][] dp = new int[n + 1][capacity + 1];
            for (int i = 1; i <= n; i++)
                for (int w = 0; w <= capacity; w++) {
                    dp[i][w] = dp[i-1][w];
                    if (weights[i-1] <= w)
                        dp[i][w] = Math.max(dp[i][w], dp[i-1][w - weights[i-1]] + values[i-1]);
                }
            System.out.println("  0/1 Knapsack (Infrastructure Investment):");
            System.out.println("  Maximum Value: " + dp[n][capacity]);
            // Traceback
            int w = capacity;
            List<String> chosen = new ArrayList<>();
            for (int i = n; i > 0; i--)
                if (dp[i][w] != dp[i-1][w]) { chosen.add(items[i-1]); w -= weights[i-1]; }
            System.out.println("  Selected Projects: " + chosen);
        }

        // Longest Increasing Subsequence
        static void lis(int[] arr, String context) {
            int n = arr.length;
            int[] dp = new int[n], parent = new int[n];
            Arrays.fill(dp, 1); Arrays.fill(parent, -1);
            int maxLen = 1, maxIdx = 0;
            for (int i = 1; i < n; i++)
                for (int j = 0; j < i; j++)
                    if (arr[j] < arr[i] && dp[j] + 1 > dp[i]) { dp[i] = dp[j] + 1; parent[i] = j; }
            for (int i = 0; i < n; i++) if (dp[i] > maxLen) { maxLen = dp[i]; maxIdx = i; }
            // Reconstruct
            List<Integer> seq = new ArrayList<>();
            for (int i = maxIdx; i != -1; i = parent[i]) seq.add(arr[i]);
            Collections.reverse(seq);
            System.out.println("  LIS (" + context + "):");
            System.out.println("  Length: " + maxLen + " | Sequence: " + seq);
        }
    }

    // =====================================================================
    // GLOBAL SAMPLE DATA HOLDERS
    // =====================================================================

    static FacilityBST facilityBST = new FacilityBST();
    static BookingAVL bookingAVL = new BookingAVL();
    static BTreeSim bTree = new BTreeSim();
    static BPlusTreeSim bPlusTree = new BPlusTreeSim();
    static SegmentTree segTree;
    static String[] roomLabels;
    static FenwickTree fenwick;
    static CampusGraph campusGraph = new CampusGraph();
    static ShortestPath shortestPath;
    static MaintenanceScheduler scheduler = new MaintenanceScheduler();

    /** Load sample data for all modules */
    static void loadSampleData() {
        // Module 1 – Facilities
        facilityBST.insert(new Facility(101, "Main Library", "Library"));
        facilityBST.insert(new Facility(205, "Science Lab A", "Laboratory"));
        facilityBST.insert(new Facility(150, "Auditorium", "Event Hall"));
        facilityBST.insert(new Facility(310, "Sports Complex", "Sports"));
        facilityBST.insert(new Facility(88,  "Cafeteria",  "Dining"));
        facilityBST.insert(new Facility(400, "IT Center", "Technology"));

        // Module 2 – Bookings
        bookingAVL.insert(new Booking(1001, "Room 101", "2026-06-25", "09:00-10:00", "Prof. Smith"));
        bookingAVL.insert(new Booking(1002, "Room 202", "2026-06-25", "10:00-11:00", "Prof. Jones"));
        bookingAVL.insert(new Booking(1003, "Room 303", "2026-06-26", "14:00-15:00", "Prof. Lee"));
        bookingAVL.insert(new Booking(1004, "Auditorium", "2026-06-27", "09:00-12:00", "Admin"));
        bookingAVL.insert(new Booking(1005, "Lab B",     "2026-06-28", "11:00-13:00", "Dr. Patel"));

        // Module 3 – B-Tree index
        bTree.insert(101, "Main Library | Type: Library | Capacity: 500");
        bTree.insert(205, "Science Lab A | Type: Lab | Capacity: 40");
        bTree.insert(150, "Auditorium | Type: Event Hall | Capacity: 800");
        bTree.insert(310, "Sports Complex | Type: Sports | Capacity: 2000");
        bTree.insert(88,  "Cafeteria | Type: Dining | Capacity: 300");

        // Module 4 – B+ Tree
        bPlusTree.insert("2026-06-25", 1001);
        bPlusTree.insert("2026-06-25", 1002);
        bPlusTree.insert("2026-06-26", 1003);
        bPlusTree.insert("2026-06-27", 1004);
        bPlusTree.insert("2026-06-28", 1005);
        bPlusTree.insert("2026-07-01", 1006);

        // Module 5 – Segment Tree
        roomLabels = new String[]{"Room 101", "Room 202", "Room 303", "Lab A", "Lab B", "Auditorium"};
        segTree = new SegmentTree(new int[]{12, 8, 15, 20, 5, 30});

        // Module 6 – Fenwick Tree
        fenwick = new FenwickTree(6);
        int[] usageCounts = {12, 8, 15, 20, 5, 30};
        for (int i = 0; i < usageCounts.length; i++) fenwick.update(i, usageCounts[i]);

        // Module 7 – Campus Graph
        String[] buildings = {"Library", "SciBlock", "Admin", "Cafeteria", "EngBlock", "Sports"};
        for (String b : buildings) campusGraph.addBuilding(b);
        campusGraph.addPathway("Library",   "SciBlock");
        campusGraph.addPathway("Library",   "Admin");
        campusGraph.addPathway("SciBlock",  "EngBlock");
        campusGraph.addPathway("Admin",     "Cafeteria");
        campusGraph.addPathway("Cafeteria", "Sports");
        campusGraph.addPathway("EngBlock",  "Sports");

        // Module 8 – Shortest Path
        String[] spNodes = {"Library", "SciBlock", "Admin", "Cafeteria", "EngBlock", "Sports"};
        shortestPath = new ShortestPath(6, spNodes);
        shortestPath.addEdge(0, 1, 4);
        shortestPath.addEdge(0, 2, 2);
        shortestPath.addEdge(1, 4, 3);
        shortestPath.addEdge(2, 3, 5);
        shortestPath.addEdge(3, 5, 2);
        shortestPath.addEdge(4, 5, 1);

        // Module 9 – Maintenance scheduler
        String[] tasks = {"Inspect Wiring", "Power Off", "Replace Parts", "Test System", "Restore Power", "Final Check"};
        for (String t : tasks) scheduler.addTask(t);
        scheduler.addDependency("Power Off",      "Inspect Wiring");
        scheduler.addDependency("Inspect Wiring", "Replace Parts");
        scheduler.addDependency("Replace Parts",  "Test System");
        scheduler.addDependency("Test System",    "Restore Power");
        scheduler.addDependency("Restore Power",  "Final Check");
    }

    // =====================================================================
    // MENU HELPERS
    // =====================================================================

    static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  " + title);
        System.out.println("=".repeat(60));
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("  Invalid input. Please enter a number."); }
        }
    }

    static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    // =====================================================================
    // MODULE MENUS
    // =====================================================================

    static void menuFacilityBST() {
        while (true) {
            printHeader("MODULE 1 – FACILITY MANAGEMENT (BST)");
            System.out.println("  1. Insert Facility");
            System.out.println("  2. Search Facility");
            System.out.println("  3. Delete Facility");
            System.out.println("  4. Inorder Traversal");
            System.out.println("  5. Preorder Traversal");
            System.out.println("  6. Postorder Traversal");
            System.out.println("  0. Back to Main Menu");
            int ch = readInt("  Choice: ");
            switch (ch) {
                case 1: {
    int id = readInt("  Facility ID: ");
    String name = readLine("  Facility Name: ");
    String type = readLine("  Facility Type: ");

    // Insert into BST
    facilityBST.insert(new Facility(id, name, type));

    // Insert into PostgreSQL
    try {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO facility (facilityid, facilityname, facilitytype) VALUES (?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, type);

        ps.executeUpdate();

        System.out.println("  Facility saved to PostgreSQL successfully!");

    } catch (Exception e) {
        System.out.println("Database Error: " + e.getMessage());
    }

    System.out.println("  Facility inserted.");
    break;
}
                case 2: {
                    int id = readInt("  Search by ID: ");
                    BSTNode res = facilityBST.search(facilityBST.root, id);
                    System.out.println(res != null ? "  Found: " + res.data : "  Not found.");
                    break;
                }
                case 3: {
                    int id = readInt("  Delete Facility ID: ");
                    facilityBST.delete(id);
                    System.out.println("  Operation complete.");
                    break;
                }
                case 4: System.out.println("  Inorder:"); facilityBST.inorder(facilityBST.root); break;
                case 5: System.out.println("  Preorder:"); facilityBST.preorder(facilityBST.root); break;
                case 6: System.out.println("  Postorder:"); facilityBST.postorder(facilityBST.root); break;
                case 0: return;
                default: System.out.println("  Invalid choice.");
            }
        }
    }

    static void menuBookingAVL() {
        while (true) {
            printHeader("MODULE 2 – CLASSROOM BOOKING (AVL Tree)");
            System.out.println("  1. Add Booking");
            System.out.println("  2. Delete Booking");
            System.out.println("  3. Search Booking");
            System.out.println("  4. Display All Bookings (Balanced)");
            System.out.println("  0. Back");
            int ch = readInt("  Choice: ");
            switch (ch) {
                case 1: {
                    int id   = readInt("  Booking ID: ");
                    String room = readLine("  Room: ");
                    String date = readLine("  Date (YYYY-MM-DD): ");
                    String slot = readLine("  Time Slot: ");
                    String by   = readLine("  Booked By: ");
                    bookingAVL.insert(new Booking(id, room, date, slot, by));
                    System.out.println("  Booking added.");
                    break;
                }
                case 2: { int id = readInt("  Booking ID to delete: "); bookingAVL.delete(id); System.out.println("  Done."); break; }
                case 3: { int id = readInt("  Search Booking ID: "); AVLNode r = bookingAVL.search(bookingAVL.root, id); System.out.println(r != null ? "  Found: " + r.data : "  Not found."); break; }
                case 4: System.out.println("  All Bookings:"); bookingAVL.inorder(bookingAVL.root); break;
                case 0: return;
                default: System.out.println("  Invalid choice.");
            }
        }
    }

    static void menuBTree() {
        while (true) {
            printHeader("MODULE 3 – FACILITY DATABASE INDEXING (B-Tree)");
            System.out.println("  1. Insert Record");
            System.out.println("  2. Search Record");
            System.out.println("  3. Display All Records");
            System.out.println("  0. Back");
            int ch = readInt("  Choice: ");
            switch (ch) {
                case 1: { int id = readInt("  Record ID: "); String info = readLine("  Info: "); bTree.insert(id, info); break; }
                case 2: { int id = readInt("  Search ID: "); bTree.search(id); break; }
                case 3: bTree.display(); break;
                case 0: return;
                default: System.out.println("  Invalid choice.");
            }
        }
    }

    static void menuBPlusTree() {
        while (true) {
            printHeader("MODULE 4 – BOOKING RANGE QUERIES (B+ Tree)");
            System.out.println("  1. Insert Booking Date");
            System.out.println("  2. Range Query");
            System.out.println("  3. Display All");
            System.out.println("  0. Back");
            int ch = readInt("  Choice: ");
            switch (ch) {
                case 1: { String date = readLine("  Date (YYYY-MM-DD): "); int bid = readInt("  Booking ID: "); bPlusTree.insert(date, bid); break; }
                case 2: { String from = readLine("  From Date (YYYY-MM-DD): "); String to = readLine("  To Date (YYYY-MM-DD): "); bPlusTree.rangeQuery(from, to); break; }
                case 3: bPlusTree.display(); break;
                case 0: return;
                default: System.out.println("  Invalid choice.");
            }
        }
    }

    static void menuSegmentTree() {
        while (true) {
            printHeader("MODULE 5 – USAGE ANALYTICS (Segment Tree)");
            System.out.println("  1. Display Room Usage");
            System.out.println("  2. Range Sum Query");
            System.out.println("  3. Update Usage Value");
            System.out.println("  0. Back");
            int ch = readInt("  Choice: ");
            switch (ch) {
                case 1: segTree.display(roomLabels); break;
                case 2: {
                    int l = readInt("  From index (0-" + (roomLabels.length - 1) + "): ");
                    int r = readInt("  To index (0-" + (roomLabels.length - 1) + "): ");
                    if (l < 0 || r >= roomLabels.length || l > r) { System.out.println("  Invalid range."); break; }
                    System.out.println("  Sum of usage [" + l + ".." + r + "]: " + segTree.query(l, r));
                    break;
                }
                case 3: {
                    int idx = readInt("  Room index (0-" + (roomLabels.length - 1) + "): ");
                    int val = readInt("  New usage value: ");
                    segTree.update(idx, val);
                    System.out.println("  Updated.");
                    break;
                }
                case 0: return;
                default: System.out.println("  Invalid choice.");
            }
        }
    }

    static void menuFenwick() {
        while (true) {
            printHeader("MODULE 6 – CUMULATIVE STATISTICS (Fenwick Tree)");
            System.out.println("  Rooms: " + Arrays.toString(roomLabels));
            System.out.println("  1. Update Usage Count");
            System.out.println("  2. Prefix Sum Query");
            System.out.println("  3. Range Sum Query");
            System.out.println("  4. Total Facility Usage");
            System.out.println("  0. Back");
            int ch = readInt("  Choice: ");
            switch (ch) {
                case 1: { int i = readInt("  Room index: "); int d = readInt("  Add delta: "); fenwick.update(i, d); System.out.println("  Updated."); break; }
                case 2: { int i = readInt("  Prefix up to index: "); System.out.println("  Prefix Sum [0.." + i + "]: " + fenwick.prefixSum(i)); break; }
                case 3: { int l = readInt("  From: "); int r = readInt("  To: "); System.out.println("  Range Sum [" + l + ".." + r + "]: " + fenwick.rangeSum(l, r)); break; }
                case 4: System.out.println("  Total Usage: " + fenwick.prefixSum(roomLabels.length - 1)); break;
                case 0: return;
                default: System.out.println("  Invalid choice.");
            }
        }
    }

    static void menuCampusGraph() {
        while (true) {
            printHeader("MODULE 7 – CAMPUS NETWORK GRAPH");
            System.out.println("  1. Add Building");
            System.out.println("  2. Add Pathway");
            System.out.println("  3. BFS Traversal");
            System.out.println("  4. DFS Traversal");
            System.out.println("  5. Display Graph");
            System.out.println("  0. Back");
            int ch = readInt("  Choice: ");
            switch (ch) {
                case 1: campusGraph.addBuilding(readLine("  Building Name: ")); break;
                case 2: campusGraph.addPathway(readLine("  From: "), readLine("  To: ")); break;
                case 3: campusGraph.bfs(readLine("  Start Building: ")); break;
                case 4: campusGraph.dfs(readLine("  Start Building: ")); break;
                case 5: campusGraph.display(); break;
                case 0: return;
                default: System.out.println("  Invalid choice.");
            }
        }
    }

    static void menuShortestPath() {
        while (true) {
            printHeader("MODULE 8 – SHORTEST PATH ALGORITHMS");
            System.out.println("  Nodes: " + Arrays.toString(shortestPath.names));
            System.out.println("  1. Dijkstra Algorithm");
            System.out.println("  2. Bellman-Ford Algorithm");
            System.out.println("  3. Floyd-Warshall Algorithm");
            System.out.println("  4. Add Custom Edge");
            System.out.println("  0. Back");
            int ch = readInt("  Choice: ");
            switch (ch) {
                case 1: { int s = readInt("  Source index (0-" + (shortestPath.V - 1) + "): "); shortestPath.dijkstra(s); break; }
                case 2: { int s = readInt("  Source index (0-" + (shortestPath.V - 1) + "): "); shortestPath.bellmanFord(s); break; }
                case 3: shortestPath.floydWarshall(); break;
                case 4: {
                    int u = readInt("  From index: "); int v = readInt("  To index: "); int w = readInt("  Weight: ");
                    if (u >= 0 && u < shortestPath.V && v >= 0 && v < shortestPath.V) { shortestPath.addEdge(u, v, w); System.out.println("  Edge added."); }
                    else System.out.println("  Invalid indices.");
                    break;
                }
                case 0: return;
                default: System.out.println("  Invalid choice.");
            }
        }
    }

    static void menuScheduler() {
        while (true) {
            printHeader("MODULE 9 – SCHEDULING & MAINTENANCE");
            System.out.println("  1. Add Maintenance Task");
            System.out.println("  2. Add Dependency (A must precede B)");
            System.out.println("  3. Generate Topological Schedule");
            System.out.println("  0. Back");
            int ch = readInt("  Choice: ");
            switch (ch) {
                case 1: scheduler.addTask(readLine("  Task Name: ")); System.out.println("  Task added."); break;
                case 2: { String a = readLine("  Prerequisite Task: "); String b = readLine("  Dependent Task: "); scheduler.addDependency(a, b); System.out.println("  Dependency added."); break; }
                case 3: scheduler.topologicalSort(); break;
                case 0: return;
                default: System.out.println("  Invalid choice.");
            }
        }
    }

    static void menuSorting() {
        // Sample datasets
        int[] facilityIDs   = {310, 88, 205, 400, 101, 150};
        int[] bookingIDs    = {1003, 1001, 1005, 1002, 1004};
        int[] usageStats    = {30, 12, 20, 8, 15, 5};

        while (true) {
            printHeader("MODULE 10 – SORTING & RANKING");
            System.out.println("  Choose dataset:");
            System.out.println("    A. Facility IDs    : " + Arrays.toString(facilityIDs));
            System.out.println("    B. Booking IDs     : " + Arrays.toString(bookingIDs));
            System.out.println("    C. Usage Statistics: " + Arrays.toString(usageStats));
            System.out.println();
            System.out.println("  Choose algorithm:");
            System.out.println("  1. Merge Sort      2. Quick Sort     3. Heap Sort");
            System.out.println("  4. Counting Sort   5. Radix Sort");
            System.out.println("  0. Back");
            int ch = readInt("  Choice: ");
            if (ch == 0) return;
            String ds = readLine("  Dataset (A/B/C): ").toUpperCase();
            int[] arr;
            switch (ds) {
                case "A": arr = facilityIDs.clone(); break;
                case "B": arr = bookingIDs.clone(); break;
                case "C": arr = usageStats.clone(); break;
                default:  System.out.println("  Invalid dataset."); continue;
            }
            System.out.print("  Before: "); Sorting.printArray(arr);
            switch (ch) {
                case 1: Sorting.mergeSort(arr, 0, arr.length - 1); break;
                case 2: Sorting.quickSort(arr, 0, arr.length - 1); break;
                case 3: Sorting.heapSort(arr); break;
                case 4: arr = Sorting.countingSort(arr); break;
                case 5: Sorting.radixSort(arr); break;
                default: System.out.println("  Invalid choice."); continue;
            }
            System.out.print("  After : "); Sorting.printArray(arr);
        }
    }

    static void menuGreedy() {
        while (true) {
            printHeader("MODULE 11 – GREEDY ALGORITHMS");
            System.out.println("  1. Activity Selection (Classroom Scheduling)");
            System.out.println("  2. Fractional Knapsack (Facility Time Slot Optimization)");
            System.out.println("  0. Back");
            int ch = readInt("  Choice: ");
            switch (ch) {
                case 1: {
                    String[] acts = {"CS101", "MA201", "PH301", "CH101", "EE201", "BIO401", "ME501"};
                    int[] start  = {  1,       3,       0,       5,       8,       5,        2};
                    int[] finish = {  4,       5,       6,       7,       9,       9,        14};
                    Greedy.activitySelection(start, finish, acts);
                    break;
                }
                case 2: {
                    String[] items   = {"Conference Room", "Lab Slot", "Auditorium", "Study Room", "Workshop Bay"};
                    double[] values  = {60, 100, 120, 40, 80};
                    double[] weights = {10,  20,  30,  5, 15};
                    Greedy.fractionalKnapsack(values, weights, 50, items);
                    break;
                }
                case 0: return;
                default: System.out.println("  Invalid choice.");
            }
        }
    }

    static void menuDP() {
        while (true) {
            printHeader("MODULE 12 – DYNAMIC PROGRAMMING");
            System.out.println("  1. 0/1 Knapsack (Infrastructure Investment)");
            System.out.println("  2. Longest Increasing Subsequence (Demand Trend)");
            System.out.println("  0. Back");
            int ch = readInt("  Choice: ");
            switch (ch) {
                case 1: {
                    String[] projects = {"Library Renovation", "Lab Upgrade", "Sports Complex", "Cafeteria Expansion", "IT Infrastructure"};
                    int[]    values   = {60, 100, 120, 40, 80};
                    int[]    weights  = {10,  20,  30, 15, 25};
                    DynamicProgramming.knapsack01(values, weights, 50, projects);
                    break;
                }
                case 2: {
                    int[] demand = {3, 10, 2, 1, 20, 4, 11, 15, 7, 14};
                    System.out.println("  Demand data: " + Arrays.toString(demand));
                    DynamicProgramming.lis(demand, "Facility Demand Trend");
                    break;
                }
                case 0: return;
                default: System.out.println("  Invalid choice.");
            }
        }
    }

    // =====================================================================
    // MODULE 13 – GENERATE REPORTS
    // =====================================================================

    static void menuReports() {
        while (true) {
            printHeader("MODULE 13 – GENERATE REPORTS");
            System.out.println("  1. Facility Report");
            System.out.println("  2. Booking Report");
            System.out.println("  3. Usage Analytics Report");
            System.out.println("  4. Campus Network Summary");
            System.out.println("  0. Back");
            int ch = readInt("  Choice: ");
            switch (ch) {
                case 1: {
                    printHeader("FACILITY REPORT");
                    System.out.println("  All Facilities (Inorder by ID):");
                    facilityBST.inorder(facilityBST.root);
                    System.out.println("\n  B-Tree Indexed Records:");
                    bTree.display();
                    break;
                }
                case 2: {
                    printHeader("BOOKING REPORT");
                    System.out.println("  All Bookings (Sorted by ID):");
                    bookingAVL.inorder(bookingAVL.root);
                    System.out.println("\n  B+ Tree Date Index:");
                    bPlusTree.display();
                    break;
                }
                case 3: {
                    printHeader("USAGE ANALYTICS REPORT");
                    segTree.display(roomLabels);
                    System.out.println("\n  Total Usage (Fenwick): " + fenwick.prefixSum(roomLabels.length - 1));
                    System.out.println("\n  Peak Usage Room: ");
                    int max = 0, maxIdx = 0;
                    for (int i = 0; i < roomLabels.length; i++) {
                        int u = segTree.query(i, i);
                        if (u > max) { max = u; maxIdx = i; }
                    }
                    System.out.printf("    %s with %d hours%n", roomLabels[maxIdx], max);
                    break;
                }
                case 4: {
                    printHeader("CAMPUS NETWORK SUMMARY");
                    campusGraph.display();
                    System.out.println("\n  BFS from Library:"); campusGraph.bfs("Library");
                    System.out.println("\n  DFS from Library:"); campusGraph.dfs("Library");
                    System.out.println("\n  Shortest Paths (Dijkstra from Library [idx 0]):");
                    shortestPath.dijkstra(0);
                    break;
                }
                case 0: return;
                default: System.out.println("  Invalid choice.");
            }
        }
    }

    // =====================================================================
    // MAIN MENU & ENTRY POINT
    // =====================================================================

    static void mainMenu() {
        while (true) {
            printHeader("CAMPUSFLOW – UNIVERSITY CAMPUS RESOURCE MANAGEMENT SYSTEM");
            System.out.println("  MAIN MENU");
            System.out.println("  ---------");
            System.out.println("   1.  Facility Management         (BST)");
            System.out.println("   2.  Classroom Booking           (AVL Tree)");
            System.out.println("   3.  Facility Database Indexing  (B-Tree Simulation)");
            System.out.println("   4.  Booking Range Queries       (B+ Tree Simulation)");
            System.out.println("   5.  Usage Analytics             (Segment Tree)");
            System.out.println("   6.  Cumulative Statistics       (Fenwick Tree)");
            System.out.println("   7.  Campus Network Graph");
            System.out.println("   8.  Shortest Path Algorithms");
            System.out.println("   9.  Scheduling & Maintenance");
            System.out.println("  10.  Sorting & Ranking");
            System.out.println("  11.  Greedy Algorithms");
            System.out.println("  12.  Dynamic Programming");
            System.out.println("  13.  Generate Reports");
            System.out.println("   0.  Exit");
            System.out.println("=".repeat(60));
            int ch = readInt("  Enter choice: ");
            switch (ch) {
                case  1: menuFacilityBST();   break;
                case  2: menuBookingAVL();    break;
                case  3: menuBTree();         break;
                case  4: menuBPlusTree();     break;
                case  5: menuSegmentTree();   break;
                case  6: menuFenwick();       break;
                case  7: menuCampusGraph();   break;
                case  8: menuShortestPath();  break;
                case  9: menuScheduler();     break;
                case 10: menuSorting();       break;
                case 11: menuGreedy();        break;
                case 12: menuDP();            break;
                case 13: menuReports();       break;
                case  0:
                    System.out.println("\n  Thank you for using CampusFlow. Goodbye!");
                    return;
                default:
                    System.out.println("  Invalid choice. Please try again.");
            }
        }
    }

    public static void main(String[] args) {
        Connection con = DBConnection.getConnection();
        System.out.println("  Initializing CampusFlow with sample data...");
        loadSampleData();
        System.out.println("  Sample data loaded successfully.\n");
        mainMenu();
        sc.close();
    }

} // end class CampusFlow
