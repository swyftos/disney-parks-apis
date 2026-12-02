package com.disney.cruise.disneycruise.db.entities;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class Icon implements Serializable {
    private String hexCharacter;
    private String id;
    private String title;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getHexCharacter() {
        return this.hexCharacter;
    }

    public void setHexCharacter(String hexCharacter) {
        this.hexCharacter = hexCharacter;
    }
}
