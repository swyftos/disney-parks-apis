package p097h4;

import java.util.Arrays;
import p071f4.e;

/* JADX INFO: compiled from: AutoValue_TransportContext.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f33942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f33943c;

    /* JADX INFO: compiled from: AutoValue_TransportContext.java */
    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f33944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f33945b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private e f33946c;

        b() {
        }

        @Override // h4.o.a
        public o a() {
            String str = "";
            if (this.f33944a == null) {
                str = " backendName";
            }
            if (this.f33946c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new d(this.f33944a, this.f33945b, this.f33946c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // h4.o.a
        public o.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f33944a = str;
            return this;
        }

        @Override // h4.o.a
        public o.a c(byte[] bArr) {
            this.f33945b = bArr;
            return this;
        }

        @Override // h4.o.a
        public o.a d(e eVar) {
            if (eVar == null) {
                throw new NullPointerException("Null priority");
            }
            this.f33946c = eVar;
            return this;
        }
    }

    @Override // p097h4.o
    public String b() {
        return this.f33941a;
    }

    @Override // p097h4.o
    public byte[] c() {
        return this.f33942b;
    }

    @Override // p097h4.o
    public e d() {
        return this.f33943c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f33941a.equals(oVar.b())) {
                if (Arrays.equals(this.f33942b, oVar instanceof d ? ((d) oVar).f33942b : oVar.c()) && this.f33943c.equals(oVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f33943c.hashCode() ^ ((((this.f33941a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f33942b)) * 1000003);
    }

    private d(String str, byte[] bArr, e eVar) {
        this.f33941a = str;
        this.f33942b = bArr;
        this.f33943c = eVar;
    }
}
