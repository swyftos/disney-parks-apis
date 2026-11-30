package com.sticky.emokeyboard.continuous;

import disney.com.stickies.lib.beans.Emo;

/* JADX INFO: loaded from: classes6.dex */
public class EmoListItem {
    private Emo emo;

    public EmoListItem() {
    }

    public EmoListItem(Emo emo) {
        this.emo = emo;
    }

    public boolean isEmpty() {
        return this.emo == null;
    }

    public Emo getEmo() {
        return this.emo;
    }
}
