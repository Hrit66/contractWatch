package com.hritabrata.contractwatch.model;

import lombok.Data;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
public class Change {

    private String field;
    private String oldType;
    private String newType;
    private ChangeType changeType;
    private boolean breaking;

}