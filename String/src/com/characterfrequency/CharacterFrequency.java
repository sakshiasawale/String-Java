package com.characterfrequency;

public class CharacterFrequency {

	public static void main(String[] args) {

		String s = "SAkshiiii";

		for (int i = 0; i < s.length(); i++)

		{
			int frequencyCount = 1;
			boolean alreadycount = false;

			for (int k = 0; k < i; k++) {
				if (s.charAt(i) == s.charAt(k)) {
					alreadycount = true;
					break;
				}

			}
			if (alreadycount) {
				continue;
			}
			for (int j = i + 1; j < s.length(); j++) {
				if (s.charAt(i) == s.charAt(j)) {

				}
			}
			System.out.println(s.charAt(i) + "=" + frequencyCount);
		}
	}
}
