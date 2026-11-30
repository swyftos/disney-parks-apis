package com.disney.cruise.disneycruise.db.entities;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class IconContentImage extends ContentImage implements Serializable {
    private Icon icon;

    public Icon getIcon() {
        return this.icon;
    }

    public void setIcon(Icon icon) {
        this.icon = icon;
    }
}
