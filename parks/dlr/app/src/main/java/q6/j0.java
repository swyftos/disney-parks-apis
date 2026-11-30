package q6;

import java.util.UUID;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface j0 {

    public static final class b {
        public final byte[] a;
        public final b7.y b;

        public static final class a {
            private final byte[] a;
            private b7.y b;

            public a(byte[] bArr) {
                this.a = bArr;
            }

            public b c() {
                return new b(this);
            }

            public a d(b7.y yVar) {
                this.b = yVar;
                return this;
            }
        }

        private b(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
        }
    }

    b a(UUID uuid, a0.a aVar) throws k0;

    b b(UUID uuid, a0.d dVar) throws k0;
}
