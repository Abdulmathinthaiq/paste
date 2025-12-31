package com.example.pastebin.service;

import com.example.pastebin.entity.Paste;
import com.example.pastebin.repository.PasteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PasteService {

    @Autowired
    private PasteRepository pasteRepository;

    @Transactional
    public Paste createPaste(String content, LocalDateTime expiration, Integer viewLimit) {
        Paste paste = new Paste(content, expiration, viewLimit);
        return pasteRepository.save(paste);
    }

    @Transactional
    public Optional<Paste> getPaste(String id) {
        Optional<Paste> pasteOpt = pasteRepository.findById(id);
        if (pasteOpt.isPresent()) {
            Paste paste = pasteOpt.get();
            // Check expiration
            if (paste.getExpiration() != null && LocalDateTime.now().isAfter(paste.getExpiration())) {
                pasteRepository.delete(paste);
                return Optional.empty();
            }
            // Check view limit
            if (paste.getViewLimit() != null && paste.getViews() >= paste.getViewLimit()) {
                pasteRepository.delete(paste);
                return Optional.empty();
            }
            // Increment views
            paste.setViews(paste.getViews() + 1);
            pasteRepository.save(paste);
            return Optional.of(paste);
        }
        return Optional.empty();
    }
}
