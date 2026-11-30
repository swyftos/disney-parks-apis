package org.jivesoftware.smackx.workgroup.user;

/* JADX INFO: loaded from: classes7.dex */
public interface QueueListener {
    void departedQueue();

    void joinedQueue();

    void queuePositionUpdated(int i);

    void queueWaitTimeUpdated(int i);
}
