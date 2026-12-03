package f4;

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

/* JADX INFO: compiled from: ElfParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17341a = 1179403647;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FileChannel f17342b;

    public i(File file) throws FileNotFoundException {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.f17342b = new FileInputStream(file).getChannel();
    }

    private long a(d dVar, long j5, long j6) throws IOException {
        for (long j7 = 0; j7 < j5; j7++) {
            e eVarB = dVar.b(j7);
            if (eVarB.f17334a == 1) {
                long j8 = eVarB.f17336c;
                if (j8 <= j6 && j6 <= eVarB.f17337d + j8) {
                    return (j6 - j8) + eVarB.f17335b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    protected int E(ByteBuffer byteBuffer, long j5) throws IOException {
        i(byteBuffer, j5, 2);
        return byteBuffer.getShort() & 65535;
    }

    protected long G(ByteBuffer byteBuffer, long j5) throws IOException {
        i(byteBuffer, j5, 8);
        return byteBuffer.getLong();
    }

    protected String O(ByteBuffer byteBuffer, long j5) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j6 = 1 + j5;
            short sK = k(byteBuffer, j5);
            if (sK == 0) {
                return sb.toString();
            }
            sb.append((char) sK);
            j5 = j6;
        }
    }

    protected long P(ByteBuffer byteBuffer, long j5) throws IOException {
        i(byteBuffer, j5, 4);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    public d c() throws IOException {
        this.f17342b.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (P(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sK = k(byteBufferAllocate, 4L);
        boolean z4 = k(byteBufferAllocate, 5L) == 2;
        if (sK == 1) {
            return new g(z4, this);
        }
        if (sK == 2) {
            return new h(z4, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f17342b.close();
    }

    public List<String> h() throws IOException {
        long j5;
        long j6;
        this.f17342b.position(0L);
        ArrayList arrayList = new ArrayList();
        d dVarC = c();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVarC.f17325a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j7 = dVarC.f17330f;
        int i5 = 0;
        if (j7 == 65535) {
            j7 = dVarC.c(0).f17338a;
        }
        long j8 = 0;
        while (true) {
            j5 = 1;
            if (j8 >= j7) {
                j6 = 0;
                break;
            }
            e eVarB = dVarC.b(j8);
            if (eVarB.f17334a == 2) {
                j6 = eVarB.f17335b;
                break;
            }
            j8++;
        }
        if (j6 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j9 = 0;
        while (true) {
            c cVarA = dVarC.a(j6, i5);
            long j10 = j5;
            long j11 = cVarA.f17323a;
            if (j11 == j10) {
                arrayList2.add(Long.valueOf(cVarA.f17324b));
            } else if (j11 == 5) {
                j9 = cVarA.f17324b;
            }
            i5++;
            if (cVarA.f17323a == 0) {
                break;
            }
            j5 = j10;
            j7 = j7;
        }
        if (j9 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jA = a(dVarC, j7, j9);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(O(byteBufferAllocate, ((Long) it.next()).longValue() + jA));
        }
        return arrayList;
    }

    protected void i(ByteBuffer byteBuffer, long j5, int i5) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i5);
        long j6 = 0;
        while (j6 < i5) {
            int i6 = this.f17342b.read(byteBuffer, j5 + j6);
            if (i6 == -1) {
                throw new EOFException();
            }
            j6 += (long) i6;
        }
        byteBuffer.position(0);
    }

    protected short k(ByteBuffer byteBuffer, long j5) throws IOException {
        i(byteBuffer, j5, 1);
        return (short) (byteBuffer.get() & 255);
    }
}
