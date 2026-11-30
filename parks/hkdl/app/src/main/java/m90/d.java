package m90;

import java.util.Arrays;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
final class d extends o {
    private final String a;
    private final byte[] b;
    private final k90.e c;

    static final class b extends o.a {
        private String a;
        private byte[] b;
        private k90.e c;

        b() {
        }

        @Override // m90.o.a
        public o a() {
            String str = "";
            if (this.a == null) {
                str = " backendName";
            }
            if (this.c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.a, this.b, this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // m90.o.a
        public o.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.a = str;
            return this;
        }

        @Override // m90.o.a
        public o.a c(byte[] bArr) {
            this.b = bArr;
            return this;
        }

        @Override // m90.o.a
        public o.a d(k90.e eVar) {
            if (eVar == null) {
                throw new NullPointerException("Null priority");
            }
            this.c = eVar;
            return this;
        }
    }

    @Override // m90.o
    public String b() {
        return this.a;
    }

    @Override // m90.o
    public byte[] c() {
        return this.b;
    }

    @Override // m90.o
    public k90.e d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.a.equals(oVar.b())) {
                if (Arrays.equals(this.b, oVar instanceof d ? ((d) oVar).b : oVar.c()) && this.c.equals(oVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    private d(String str, byte[] bArr, k90.e eVar) {
        this.a = str;
        this.b = bArr;
        this.c = eVar;
    }
}
