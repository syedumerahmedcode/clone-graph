
import java.util.ArrayList;
import java.util.HashMap;

public class Solution {

    HashMap<Node, Node> visited = new HashMap<>();

    public Node cloneGraph(Node node) {
        /**
         * Handling edge case
         */
        if (node == null) {
            return null;
        }
        /**
         * If node has already been visited, then return value stored for that key in visited Hashmap
         */
        if (visited.containsKey(node)) {
            return visited.get(node);
        }
        Node cloneNode = new Node(node.val, new ArrayList<>());
        visited.put(node, cloneNode);

        for (Node neighbour : node.neighbors) {
            cloneNode.neighbors.add(cloneGraph(neighbour));
        }
        return cloneNode;
    }

}
