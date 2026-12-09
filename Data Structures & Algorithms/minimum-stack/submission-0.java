class MinStack {
    private final List<Integer> stack;
    private final List<Integer> minValueStack;

    public MinStack() {
        stack = new ArrayList();
        minValueStack = new ArrayList();
    }

    public void push(int val) {
        stack.add(val);
        if (minValueStack.isEmpty()) {
            minValueStack.add(val);
        } else {
            int prevMin = minValueStack.get(minValueStack.size() - 1);
            int newMin = val <= prevMin ? val : prevMin;
            minValueStack.add(newMin);
        }
    }

    public void pop() {
        stack.remove(stack.size() - 1);
        minValueStack.remove(minValueStack.size() - 1);
    }

    public int top() {
        return stack.get(stack.size() - 1);
    }

    public int getMin() {
        return minValueStack.get(minValueStack.size() - 1);
    }
}
