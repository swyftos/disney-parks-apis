package lp0;

import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class e {
    private final Set<ByteBuffer> a = new HashSet();

    public void a() {
        this.a.clear();
    }

    public boolean b(String str, byte[] bArr) {
        byte[] bytes = str.getBytes();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + bArr.length);
        byteBufferAllocate.put(bytes);
        byteBufferAllocate.put(bArr);
        byteBufferAllocate.rewind();
        return this.a.size() == 1000 ? this.a.contains(byteBufferAllocate) : this.a.add(byteBufferAllocate);
    }
}
