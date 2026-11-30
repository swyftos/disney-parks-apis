package com.disney.wdpro.facility.model;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class CardTitle {
    private final String accessibility;
    private final String text;

    public CardTitle(@Nullable String str, @Nullable String str2) {
        this.text = str;
        this.accessibility = str2;
    }

    @Nullable
    public String getText() {
        return this.text;
    }

    @Nullable
    public String getAccessibility() {
        return this.accessibility;
    }
}
