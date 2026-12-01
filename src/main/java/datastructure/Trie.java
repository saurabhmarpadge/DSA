package datastructure;

import java.util.HashMap;
import java.util.Map;

public class Trie {

    public static void main(String[] args){
        TrieArray trieArray = new TrieArray();
        trieArray.add("hack");
        trieArray.add("hackerrank");
        int count = trieArray.count("hac");
        int result = trieArray.count("hak");

        TrieArrayIterative trieIter = new TrieArrayIterative();
        trieIter.add("hack");
        trieIter.add("hackerrank");
        int countIter = trieIter.count("hac");
        int resultIter = trieIter.count("hak");
        trieIter.delete("hack");

        TrieNodeIterative trieMapIter = new TrieNodeIterative();
        trieMapIter.add("hack");
        trieMapIter.add("hackerrank");
        int countMapIter = trieMapIter.count("hac");
        int resultMapIter = trieMapIter.count("hak");
        trieMapIter.delete("hack");

        TrieNode trieMap = new TrieNode();
        trieMap.add("abc");
        trieMap.add("abc");
        trieMap.add("abc");
        trieMap.add("bc");
        int countTM = trieMap.count("abc",trieMap);
        trieMap.delete("abc");
        int resultTM = trieMap.count("abc",trieMap);
    }

}

class TrieArray{

    int count=0;
    TrieArray[] charArray;
    boolean endOfWord;
    TrieArray(){
        count=0;
        charArray = new TrieArray[26];
        endOfWord = false;
    }
    public void add(String str){
        if(str.isEmpty()){
            return;
        }
        if(this.charArray[str.charAt(0)-'a']==null){
            this.charArray[str.charAt(0)-'a'] = new TrieArray();
        }
        if(str.length()==1){
            this.charArray[str.charAt(0)-'a'].endOfWord=true;
        }
        this.charArray[str.charAt(0)-'a'].count++;
        this.charArray[str.charAt(0)-'a'].add(str.substring(1));
    }

    public int count(String str){
        if(str.isEmpty()||this.charArray[str.charAt(0)-'a']==null){
            return 0;
        }
        if(str.length()==1&&this.charArray[str.charAt(0)-'a'].endOfWord==true){
            return this.charArray[str.charAt(0)-'a'].count;
        }
        return charArray[str.charAt(0)-'a']!=null?charArray[str.charAt(0)-'a'].count(str.substring(1)):0;
    }

    public void delete(String str){
        if(str.isEmpty()){
            return;
        }
        if(str.length()==1&&this.charArray[str.charAt(0)-'a'].endOfWord&&this.charArray[str.charAt(0)-'a'].count==0){
            this.charArray[str.charAt(0)-'a'].endOfWord=false;
        }
        this.charArray[str.charAt(0)-'a'].count--;
        if(this.charArray[str.charAt(0)-'a'].count==0){
            this.charArray[str.charAt(0)-'a']=null;
        }
        this.charArray[str.charAt(0)-'a'].delete(str.substring(1));
    }
}

class TrieArrayNode{
    int count=0;
    TrieArrayNode[] children;
    boolean endOfWord;

    TrieArrayNode(){
        count=0;
        children = new TrieArrayNode[26];
        endOfWord = false;
    }
}

class TrieArrayIterative{

    TrieArrayNode root;

    TrieArrayIterative(){
        root = new TrieArrayNode();
    }

    public void add(String str){
        TrieArrayNode current = root;
        for(int i=0; i<str.length(); i++){
            int idx = str.charAt(i)-'a';
            if(current.children[idx]==null){
                current.children[idx] = new TrieArrayNode();
            }
            current.children[idx].count++;
            current = current.children[idx];
        }
        current.endOfWord = true;
    }

    public int count(String str){
        TrieArrayNode current = root;
        for(int i=0; i<str.length(); i++){
            int idx = str.charAt(i)-'a';
            if(current.children[idx]==null){
                return 0;
            }
            current = current.children[idx];
        }
        return current.count;
    }

    public boolean contains(String str){
        TrieArrayNode current = root;
        for(int i=0; i<str.length(); i++){
            int idx = str.charAt(i)-'a';
            if(current.children[idx]==null){
                return false;
            }
            current = current.children[idx];
        }
        return current.endOfWord;
    }

    public void delete(String str){
        // Only delete whole words that exist; otherwise counts would be corrupted.
        if(!contains(str)){
            return;
        }
        TrieArrayNode current = root;
        for(int i=0; i<str.length(); i++){
            int idx = str.charAt(i)-'a';
            current.children[idx].count--;
            if(current.children[idx].count==0){
                current.children[idx] = null;
                return;
            }
            current = current.children[idx];
        }
        current.endOfWord = false;
    }
}

class TrieMapNode{
    int count=0;
    Map<Character, TrieMapNode> children;
    boolean endOfWord;

    TrieMapNode(){
        count=0;
        children = new HashMap<>();
        endOfWord = false;
    }
}

class TrieNodeIterative{

    TrieMapNode root;

    TrieNodeIterative(){
        root = new TrieMapNode();
    }

    public void add(String str){
        TrieMapNode current = root;
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(!current.children.containsKey(ch)){
                current.children.put(ch, new TrieMapNode());
            }
            current.children.get(ch).count++;
            current = current.children.get(ch);
        }
        current.endOfWord = true;
    }

    public int count(String str){
        TrieMapNode current = root;
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(!current.children.containsKey(ch)){
                return 0;
            }
            current = current.children.get(ch);
        }
        return current.count;
    }

    public boolean contains(String str){
        TrieMapNode current = root;
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(!current.children.containsKey(ch)){
                return false;
            }
            current = current.children.get(ch);
        }
        return current.endOfWord;
    }

    public void delete(String str){
        // Only delete whole words that exist; otherwise counts would be corrupted.
        if(!contains(str)){
            return;
        }
        TrieMapNode current = root;
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            current.children.get(ch).count--;
            if(current.children.get(ch).count==0){
                current.children.remove(ch);
                return;
            }
            current = current.children.get(ch);
        }
        current.endOfWord = false;
    }
}

class TrieNode {

    int count=0;
    Map<Character, TrieNode> trieMap;
    boolean endOfWord;
    TrieNode(){
        this.count=0;
        this.trieMap = new HashMap<>();
        this.endOfWord = false;
    }
    public void add(String str){
        if(str.isEmpty()){
            return;
        }
        if(!this.trieMap.containsKey(str.charAt(0))){
            this.trieMap.put(str.charAt(0), new TrieNode());
        }
        if(str.length()==1){
            this.trieMap.get(str.charAt(0)).endOfWord=true;
        }
        this.trieMap.get(str.charAt(0)).count++;
        this.trieMap.get(str.charAt(0)).add(str.substring(1));
    }

    public int count(String str, TrieNode trieNode){
        if(str.isEmpty()){
            return trieNode.count;
        }
        return trieNode.trieMap.containsKey(str.charAt(0))? trieNode.count(str.substring(1),trieNode.trieMap.get(str.charAt(0))):0;
    }

    public void delete(String str){
        if(str.isEmpty()){
            return;
        }
        if(str.length()==1&&this.trieMap.get(str.charAt(0)).endOfWord&&this.trieMap.get(str.charAt(0)).count==0){
            this.trieMap.get(str.charAt(0)).endOfWord=false;
        }
        this.trieMap.get(str.charAt(0)).count--;
        if(this.trieMap.get(str.charAt(0)).count==0){
            this.trieMap.put(str.charAt(0),null);
        }
        this.trieMap.get(str.charAt(0)).delete(str.substring(1));
    }
}