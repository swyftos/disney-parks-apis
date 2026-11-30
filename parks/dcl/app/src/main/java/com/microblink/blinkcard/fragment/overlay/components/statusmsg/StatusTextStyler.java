package com.microblink.blinkcard.fragment.overlay.components.statusmsg;

import android.widget.TextView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public interface StatusTextStyler {

    /* JADX INFO: compiled from: line */
    public static class Default implements StatusTextStyler {
        final int llIIlIlIIl;

        public Default(int i) {
            this.llIIlIlIIl = i;
        }

        @Override // com.microblink.blinkcard.fragment.overlay.components.statusmsg.StatusTextStyler
        public void applyStyle(TextView textView) {
            textView.setTextAppearance(textView.getContext(), this.llIIlIlIIl);
        }
    }

    void applyStyle(TextView textView);
}
