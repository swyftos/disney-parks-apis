package com.tagcommander.lib.p000serverside;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
public enum ETCApplicationState {
    FOREGROUND(1),
    BACKGROUND(2);

    private final int value;

    ETCApplicationState(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
