class DisjointSet{
    List<Integer> rank = new ArrayList<>();
    List<Integer> parent = new ArrayList<>();
    List<Integer> size = new ArrayList<>();

    public DisjointSet(int n){
        for(int i = 0; i < n; i++){
            rank.add(0);
            parent.add(i);
            size.add(1);
        }
    }
    public int findUPar(int node){
        if(node == parent.get(node)){
            return node;
        }
        int Ulp = findUPar(parent.get(node));
        parent.set(node, Ulp);
        return parent.get(node);
    }
    public void unionByRank(int u, int v){
        int Ulp_V = findUPar(u);
        int Ulp_U = findUPar(v);
        if(Ulp_U == Ulp_V) return;

        if(rank.get(Ulp_U) < rank.get(Ulp_V)){
            parent.set(Ulp_U, Ulp_V);
        }
        else if(rank.get(Ulp_V) < rank.get(Ulp_U)){
            parent.set(Ulp_V, Ulp_U);
        }
        else{
            parent.set(Ulp_V, Ulp_U);
            int rankU = rank.get(Ulp_U);
            rank.set(Ulp_U, rankU + 1);
        }
    }
    public void unionBySize(int u, int v){
        int Ulp_U = findUPar(u);
        int Ulp_V = findUPar(v);
        if(Ulp_U == Ulp_V) return;

        if(size.get(Ulp_U) < size.get(Ulp_V)){
            parent.set(Ulp_U, Ulp_V);
            size.set(Ulp_V, size.get(Ulp_U) + size.get(Ulp_V));
        }
        else{
            parent.set(Ulp_V, Ulp_U);
            size.set(Ulp_U, size.get(Ulp_U) + size.get(Ulp_V));
        }
    }
}

class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        DisjointSet ds = new DisjointSet(n);
        HashMap<String, Integer> mapMailNode = new HashMap<>();
        for(int i = 0; i < n; i++){
            for(int j = 1; j < accounts.get(i).size(); j++){
                String mail = accounts.get(i).get(j);
                if(mapMailNode.containsKey(mail) == false){
                    mapMailNode.put(mail, i);
                }
                else{
                    ds.unionBySize(i, mapMailNode.get(mail));
                }
            }
        }
        ArrayList<String>[] mergedMail = new ArrayList[n];
        for(int i = 0; i < n; i++){
            mergedMail[i] = new ArrayList<String>();
        }
        for(Map.Entry<String, Integer> it : mapMailNode.entrySet()){
            String mail = it.getKey();
            int node = ds.findUPar(it.getValue());
            mergedMail[node].add(mail);
        }
        List<List<String>> ans = new ArrayList<>();
        for(int i = 0; i < n; i++){
            if(mergedMail[i].size() == 0) continue;
            Collections.sort(mergedMail[i]);
            List<String> temp = new ArrayList<>();
            temp.add(accounts.get(i).get(0));
            for(String it : mergedMail[i]){
                temp.add(it);
            }
            ans.add(temp);
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna