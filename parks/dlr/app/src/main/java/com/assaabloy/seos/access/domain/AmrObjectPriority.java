package com.assaabloy.seos.access.domain;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public enum AmrObjectPriority {
    OID_PRIORITY(0),
    DIVERSIFIER_PRIORITY(1),
    ACCESS_LIST_PRIORITY(2),
    KEYS_PRIORITY(3),
    RESERVED_TAGS_PRIORITY(4),
    DATA_PRIORITY(5);

    private final int priority;

    AmrObjectPriority(int i) {
        this.priority = i;
    }

    final int priority() {
        return this.priority;
    }
}
