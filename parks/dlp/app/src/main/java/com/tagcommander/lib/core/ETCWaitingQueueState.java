package com.tagcommander.lib.core;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes4.dex */
enum ETCWaitingQueueState {
    WAITING(1),
    EXECUTING(2),
    OFFLINE(3);

    private final int value;

    ETCWaitingQueueState(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
