package androidx.emoji2.text;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class l {

    private static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f7956a;

        a(ByteBuffer byteBuffer) {
            this.f7956a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.l.c
        public int a() throws IOException {
            return this.f7956a.getInt();
        }

        @Override // androidx.emoji2.text.l.c
        public long b() throws IOException {
            return l.c(this.f7956a.getInt());
        }

        @Override // androidx.emoji2.text.l.c
        public long getPosition() {
            return this.f7956a.position();
        }

        @Override // androidx.emoji2.text.l.c
        public int readUnsignedShort() throws IOException {
            return l.d(this.f7956a.getShort());
        }

        @Override // androidx.emoji2.text.l.c
        public void skip(int i6) throws IOException {
            ByteBuffer byteBuffer = this.f7956a;
            byteBuffer.position(byteBuffer.position() + i6);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f7957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f7958b;

        b(long j6, long j7) {
            this.f7957a = j6;
            this.f7958b = j7;
        }

        long a() {
            return this.f7957a;
        }
    }

    private interface c {
        int a() throws IOException;

        long b() throws IOException;

        long getPosition();

        int readUnsignedShort() throws IOException;

        void skip(int i6) throws IOException;
    }

    private static b a(c cVar) throws IOException {
        long jB;
        cVar.skip(4);
        int unsignedShort = cVar.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        cVar.skip(6);
        int i6 = 0;
        while (true) {
            if (i6 >= unsignedShort) {
                jB = -1;
                break;
            }
            int iA = cVar.a();
            cVar.skip(4);
            jB = cVar.b();
            cVar.skip(4);
            if (1835365473 == iA) {
                break;
            }
            i6++;
        }
        if (jB != -1) {
            cVar.skip((int) (jB - cVar.getPosition()));
            cVar.skip(12);
            long jB2 = cVar.b();
            for (int i7 = 0; i7 < jB2; i7++) {
                int iA2 = cVar.a();
                long jB3 = cVar.b();
                long jB4 = cVar.b();
                if (1164798569 == iA2 || 1701669481 == iA2) {
                    return new b(jB3 + jB, jB4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    static o5.b b(ByteBuffer byteBuffer) throws IOException {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) a(new a(byteBufferDuplicate)).a());
        return o5.b.h(byteBufferDuplicate);
    }

    static long c(int i6) {
        return ((long) i6) & 4294967295L;
    }

    static int d(short s5) {
        return s5 & 65535;
    }
}
