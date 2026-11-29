class MedianFinder {
    PriorityQueue<Integer> min;
    PriorityQueue<Integer> max;
    public MedianFinder() {
        min = new PriorityQueue<>();
        max = new PriorityQueue<>(Collections.reverseOrder());
    }
    
    public void addNum(int num) {
        if(max.isEmpty()){
            max.add(num);
        }
        else{
            max.add(num);
            min.add(max.poll());
            if(min.size()>max.size()){
                max.add(min.poll());
            }
        }
    }
    
    public double findMedian() {
        return max.size() > min.size() ? max.peek() : (max.peek() + min.peek()) /2.0;
    }
}

