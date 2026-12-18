class Solution {
    public List<String> subdomainVisits(String[] cpdomains) {
        Map<String, Integer> freqMap = new HashMap<>();
        for (String dom : cpdomains)
        {
            String[] num_dom = dom.split(" ");
            int rep = Integer.parseInt(num_dom[0]);
            String s = num_dom[1];
            while(s.length()>0)
            {
                freqMap.put(s, freqMap.getOrDefault(s, 0)+rep);
                int ind = s.indexOf(".");
                if (ind>=0)
                {
                    s = s.substring(ind+1);
                }
                else
                {
                    s = "";
                }
            }
        }
        // System.out.println(freqMap);
        List<String> result = new ArrayList<>();
        for (String s : freqMap.keySet())
        {
            result.add(freqMap.get(s)+" "+s);
        }
        return result;
    }
}