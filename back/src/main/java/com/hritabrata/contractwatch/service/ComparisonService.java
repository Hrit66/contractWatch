package com.hritabrata.contractwatch.service;

import com.hritabrata.contractwatch.dto.CompareRequest;
import com.hritabrata.contractwatch.model.Change;
import com.hritabrata.contractwatch.model.ChangeType;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.List;
import java.util.ArrayList;

@Service
public class ComparisonService {

    public List<Change> compare(CompareRequest request) {

        Map<String, String> oldMap = request.getOldContract();
        Map<String, String> newMap = request.getNewContract();

        List<Change> changes = new ArrayList<>();

        // Comparison logic goes here
        for (String key : oldMap.keySet()) {

            // Detect removed fields
            if (!newMap.containsKey(key)) {
                changes.add(new Change(
                    key,
                    oldMap.get(key),
                    null,
                    ChangeType.REMOVED,
                    true
                ));
            }

            // Detect modified fields
            else if (!oldMap.get(key).equals(newMap.get(key))) {
                changes.add(new Change(
                    key,
                    oldMap.get(key),
                    newMap.get(key),
                    ChangeType.MODIFIED,
                    true
                ));
            }
        }
        // Detect added fields
        for (String key : newMap.keySet()) {
            if (!oldMap.containsKey(key)) {
                changes.add(new Change(
                    key,
                    null,
                    newMap.get(key),
                    ChangeType.ADDED,
                    false
                ));
            }
        }



        return changes;
    }
}