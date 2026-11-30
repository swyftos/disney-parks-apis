package com.assaabloy.mobilekeys.api;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class ProgressEvent {
    private final ProgressType progressType;

    public ProgressEvent(ProgressType progressType) {
        this.progressType = progressType;
    }

    public ProgressType progressType() {
        return this.progressType;
    }
}
