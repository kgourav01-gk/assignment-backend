package com.gler.assignment.service;

import org.springframework.stereotype.Service;

/**
 * Service that transforms an input string by replacing its first character with '*'
 * and its last character with '$', returning the middle substring unchanged.
 *
 * Primary method: {@link #replaceCharacters(String)}
 *
 * @author Gourav Kulkarni
 */

@Service
public class TextReplaceService {

	public String replaceCharacters(String text) {

		if (text.length() == 2) {
			return "";
		}

		return "*" + text.substring(1, text.length() - 1) + "$";
	}
}