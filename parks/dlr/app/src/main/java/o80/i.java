package o80;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class i implements Closeable {
    private final int a = 1179403647;
    private final FileChannel b;

    public i(File file) throws FileNotFoundException {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.b = new FileInputStream(file).getChannel();
    }

    private long a(d dVar, long j, long j2) throws IOException {
        for (long j3 = 0; j3 < j; j3++) {
            e eVarB = dVar.b(j3);
            if (eVarB.a == 1) {
                long j4 = eVarB.c;
                if (j4 <= j2 && j2 <= eVarB.d + j4) {
                    return (j2 - j4) + eVarB.b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    protected long D(ByteBuffer byteBuffer, long j) throws IOException {
        q(byteBuffer, j, 8);
        return byteBuffer.getLong();
    }

    protected String H(ByteBuffer byteBuffer, long j) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j2 = 1 + j;
            short sU = u(byteBuffer, j);
            if (sU == 0) {
                return sb.toString();
            }
            sb.append((char) sU);
            j = j2;
        }
    }

    protected long K(ByteBuffer byteBuffer, long j) throws IOException {
        q(byteBuffer, j, 4);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    public d b() throws IOException {
        this.b.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (K(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sU = u(byteBufferAllocate, 4L);
        boolean z = u(byteBufferAllocate, 5L) == 2;
        if (sU == 1) {
            return new g(z, this);
        }
        if (sU == 2) {
            return new h(z, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    public List<String> n() throws IOException {
        long j;
        long j2;
        this.b.position(0L);
        ArrayList arrayList = new ArrayList();
        d dVarB = b();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVarB.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j3 = dVarB.f;
        int i = 0;
        if (j3 == 65535) {
            j3 = dVarB.c(0).a;
        }
        long j4 = 0;
        while (true) {
            j = 1;
            if (j4 >= j3) {
                j2 = 0;
                break;
            }
            e eVarB = dVarB.b(j4);
            if (eVarB.a == 2) {
                j2 = eVarB.b;
                break;
            }
            j4++;
        }
        if (j2 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j5 = 0;
        while (true) {
            c cVarA = dVarB.a(j2, i);
            long j6 = j;
            long j7 = cVarA.a;
            if (j7 == j6) {
                arrayList2.add(Long.valueOf(cVarA.b));
            } else if (j7 == 5) {
                j5 = cVarA.b;
            }
            i++;
            if (cVarA.a == 0) {
                break;
            }
            j = j6;
            j3 = j3;
        }
        if (j5 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jA = a(dVarB, j3, j5);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(H(byteBufferAllocate, ((Long) it.next()).longValue() + jA));
        }
        return arrayList;
    }

    protected void q(ByteBuffer byteBuffer, long j, int i) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i);
        long j2 = 0;
        while (j2 < i) {
            int i2 = this.b.read(byteBuffer, j + j2);
            if (i2 == -1) {
                throw new EOFException();
            }
            j2 += (long) i2;
        }
        byteBuffer.position(0);
    }

    protected short u(ByteBuffer byteBuffer, long j) throws IOException {
        q(byteBuffer, j, 1);
        return (short) (byteBuffer.get() & 255);
    }

    protected int w(ByteBuffer byteBuffer, long j) throws IOException {
        q(byteBuffer, j, 2);
        return byteBuffer.getShort() & 65535;
    }
}
