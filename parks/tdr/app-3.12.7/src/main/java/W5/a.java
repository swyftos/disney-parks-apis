package W5;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: AtProtobuf.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d.a f12720b = d.a.DEFAULT;

    /* JADX INFO: renamed from: W5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AtProtobuf.java */
    private static final class C0145a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f12721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d.a f12722b;

        C0145a(int i10, d.a aVar) {
            this.f12721a = i10;
            this.f12722b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f12721a == dVar.tag() && this.f12722b.equals(dVar.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f12721a) + (this.f12722b.hashCode() ^ 2041407134);
        }

        @Override // W5.d
        public d.a intEncoding() {
            return this.f12722b;
        }

        @Override // W5.d
        public int tag() {
            return this.f12721a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f12721a + "intEncoding=" + this.f12722b + ')';
        }
    }

    public static a b() {
        return new a();
    }

    public d a() {
        return new C0145a(this.f12719a, this.f12720b);
    }

    public a c(int i10) {
        this.f12719a = i10;
        return this;
    }
}
