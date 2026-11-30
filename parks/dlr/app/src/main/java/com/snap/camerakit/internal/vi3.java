package com.snap.camerakit.internal;

import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class vi3 {
    public static final FileLock a(FileChannel fileChannel) throws InterruptedException, IOException {
        FileLock fileLockTryLock = null;
        while (fileLockTryLock == null) {
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedException("Interrupted while trying to acquire a FileLock");
            }
            try {
                fileLockTryLock = fileChannel.tryLock();
            } catch (OverlappingFileLockException unused) {
            }
        }
        return fileLockTryLock;
    }
}
