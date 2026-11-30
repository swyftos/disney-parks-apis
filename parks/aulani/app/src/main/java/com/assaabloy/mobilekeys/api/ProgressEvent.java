package com.assaabloy.mobilekeys.api;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class ProgressEvent {
    private final ProgressType progressType;

    public ProgressEvent(ProgressType progressType) {
        this.progressType = progressType;
    }

    public ProgressType progressType() {
        return this.progressType;
    }
}
