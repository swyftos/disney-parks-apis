package l6;

import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface j0 {

    public static final class b {
        public final byte[] a;
        public final z6.y b;

        public static final class a {
            private final byte[] a;
            private z6.y b;

            public a(byte[] bArr) {
                this.a = bArr;
            }

            public b c() {
                return new b(this);
            }

            public a d(z6.y yVar) {
                this.b = yVar;
                return this;
            }
        }

        private b(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
        }
    }

    b executeKeyRequest(UUID uuid, a0.a aVar) throws k0;

    b executeProvisionRequest(UUID uuid, a0.d dVar) throws k0;
}
