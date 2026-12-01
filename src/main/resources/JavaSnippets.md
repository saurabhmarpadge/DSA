#Java Snippets

### Priority Queue

```java
// min-heap / acending
PriorityQueue<Integer> minHeap = new PriorityQueue<>(); 
PriorityQueue<Integer> ascQueue = new PriorityQueue<>((a,b)->a-b); 


 // max-heap / descending
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
PriorityQueue<Integer> descQueue = new PriorityQueue<>((a,b)->b-a);


PriorityQueue<Integer> queue = new PriorityQueue<>((o1,o2)->hm.get(o1)-hm.get(o2)); // min-heap taking values from map
```
### HashMap
```java
map.putIfAbsent(key, value);          // only inserts if key not present

map.getOrDefault(key, 0) + 1;        // common frequency count pattern
map.put(key, map.getOrDefault(key, 0) + 1);

map.merge(key, 1, Integer::sum);      // cleaner frequency count — same result
```

### Comparator
```java
Comparator (a, b) -> return value meaning:
  negative (-1) -> a comes before b (a is "smaller")
  zero (0)      -> a and b are equal (order unchanged)
  positive (1)  -> a comes after b (a is "larger")

```

## Arrays
```java
Arrays.copyOf(T[] original, int newLength);
System.arraycopy(Object src,  int  srcPos, Object dest, int destPos, int length);

ArrayList<int[]> result = new ArrayList<>();
return result.toArray(new int[result.size()][2]);

int[] nums = new int[5];
Print Array -> Arrays.toString(nums);

Arrays.toString(list.toArray())

paragraph.replaceAll("[!?',;.]*","");
```


### Binary Search mid calculation:
```java
  int mid = (low + high) / 2;            // can overflow if low + high > Integer.MAX_VALUE
  int mid = low + (high - low) / 2;      // overflow-safe version
```

### Intervals
```java
Arrays.sort(intervals, (a,b) -> a[0] - b[0])
Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));  // sort by start
Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));  // sort by end

A[i].end >= B[j].start && B[j].end >= A[i].start
OR
lo = max(A.start, B.start)   // wherever the overlap could start
hi = min(A.end, B.end)       // wherever the overlap could end
if (lo <= hi) → overlap       // valid window exists

// Condition for Overlap:
int cs = Math.max(list.get(idx).start,start);
int ce = Math.min(list.get(idx).end,end);
if(ce>cs){
    return false;
}

//OR

TreeMap<Integer,Integer> calender;
Integer pred = calender.floorKey(start);
Integer succ = calender.ceilingKey(start);
```

### Graph
```java
// TEMPLATE: Graph BFS/DFS for most problems
int[][] directions = {{0,1}, {0,-1}, {1,0}, {-1,0}}; // 4-directional grid

// For grid problems: check bounds
private boolean isValid(int r, int c, int rows, int cols) {
    return r >= 0 && r < rows && c >= 0 && c < cols;
}
```