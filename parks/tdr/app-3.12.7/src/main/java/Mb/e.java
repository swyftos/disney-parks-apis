package Mb;

import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: DistinctPacketDetector.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<ByteBuffer> f8899a = new HashSet();

    public void a() {
        this.f8899a.clear();
    }

    public boolean b(String str, byte[] bArr) {
        byte[] bytes = str.getBytes();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + bArr.length);
        byteBufferAllocate.put(bytes);
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.rewind();
        return this.f8899a.size() == 1000 ? this.f8899a.contains(byteBufferAllocate) : this.f8899a.add(byteBufferAllocate);
    }
}
