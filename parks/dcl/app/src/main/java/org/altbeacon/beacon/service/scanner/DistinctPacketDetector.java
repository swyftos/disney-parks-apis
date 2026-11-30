package org.altbeacon.beacon.service.scanner;

import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class DistinctPacketDetector {
    private final Set<ByteBuffer> mDistinctPacketsDetected = new HashSet();

    public void clearDetections() {
        this.mDistinctPacketsDetected.clear();
    }

    public boolean isPacketDistinct(String str, byte[] bArr) {
        byte[] bytes = str.getBytes();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + bArr.length);
        byteBufferAllocate.put(bytes);
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.rewind();
        if (this.mDistinctPacketsDetected.size() == 1000) {
            return this.mDistinctPacketsDetected.contains(byteBufferAllocate);
        }
        return this.mDistinctPacketsDetected.add(byteBufferAllocate);
    }
}
