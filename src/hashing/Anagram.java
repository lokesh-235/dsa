package hashing;

public class Anagram {
	public static void main(String[] args) {
		String str1 = "lokeasssshihiam";
		String str2 = "hiiaamlokessssh";
		
		System.out.println(isAnagram( str1, str2) ? "Anagrams" : "Not Anagrams");
	}

	private static boolean isAnagram(String str1,String str2) {
		// TODO Auto-generated method stub
		if(str1.length()!=str2.length())
			return false;
		
		int hash[] = new int[26];
		
		for(int i = 0;i<str1.length();i++) {
			char c1 = str1.charAt(i);
			char c2 = str2.charAt(i);
			hash[c1-97]++;
			hash[c2-97]--;
		}
		
		for(int i=0;i<26;i++)
			if(hash[i]!=0)
				return false;
		
		return true;
	}
}
