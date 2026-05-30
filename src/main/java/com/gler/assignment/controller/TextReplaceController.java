package com.gler.assignment.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gler.assignment.service.TextReplaceService;

import jakarta.validation.constraints.Size;

/**
 * REST controller exposing GET /api/assignments/replace which accepts a 'text'
 * request parameter (validated for minimum length 2) and returns the transformed
 * result produced by {@link com.gler.assignment.service.TextReplaceService#replaceCharacters(String)}.
 *
 * Primary endpoint: GET /api/assignments/replace -> {@link #replaceText(String)}
 *
 * @author Gourav Kulkarni
 */

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin(origins = "*")
@Validated 
public class TextReplaceController {

    private final TextReplaceService textReplaceService;

    public TextReplaceController(TextReplaceService textReplaceService) {
        this.textReplaceService = textReplaceService;
    }

    @GetMapping("/replace")
    public ResponseEntity<String> replaceText(
            @RequestParam("text") 
            @Size(min = 2, message = "Text length must be at least 2 characters.") String text) {
        
        String result = textReplaceService.replaceCharacters(text);
        return ResponseEntity.ok(result);
    }
}
