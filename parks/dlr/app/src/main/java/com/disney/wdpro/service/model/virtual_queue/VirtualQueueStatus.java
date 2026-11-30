package com.disney.wdpro.service.model.virtual_queue;

import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public enum VirtualQueueStatus {
    SUMMONED("SUMMONED"),
    IN_PROGRESS("IN_PROGRESS"),
    RELEASED("RELEASED"),
    EXPIRED("EXPIRED"),
    OTHER("OTHER"),
    UNKNOWN("UNKNOWN");

    private final String queueStatus;

    VirtualQueueStatus(String str) {
        this.queueStatus = str;
    }

    public static VirtualQueueStatus findQueueStatus(String str) {
        VirtualQueueStatus virtualQueueStatus = UNKNOWN;
        if (!y.b(str)) {
            for (VirtualQueueStatus virtualQueueStatus2 : values()) {
                if (virtualQueueStatus2.getValue().equalsIgnoreCase(str)) {
                    return virtualQueueStatus2;
                }
            }
        }
        return virtualQueueStatus;
    }

    public String getValue() {
        return this.queueStatus;
    }
}
