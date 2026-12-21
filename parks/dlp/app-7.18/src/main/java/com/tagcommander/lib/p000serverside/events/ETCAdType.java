package com.tagcommander.lib.p000serverside.events;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public enum ETCAdType {
    pre_roll("pre-roll"),
    mid_roll("mid-roll"),
    post_roll("post-roll");

    private String value;

    ETCAdType(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.value;
    }
}
