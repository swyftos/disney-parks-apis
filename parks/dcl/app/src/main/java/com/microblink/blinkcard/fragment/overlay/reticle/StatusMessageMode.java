package com.microblink.blinkcard.fragment.overlay.reticle;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public enum StatusMessageMode {
    IMMEDIATE,
    DELAYED;

    public StatusMessageMode hurried() {
        return this == DELAYED ? IMMEDIATE : this;
    }
}
