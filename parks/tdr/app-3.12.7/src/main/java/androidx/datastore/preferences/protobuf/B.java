package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AbstractC2283g f18021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C2290n f18022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile P f18023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile AbstractC2283g f18024d;

    protected void a(P p10) {
        if (this.f18023c != null) {
            return;
        }
        synchronized (this) {
            if (this.f18023c != null) {
                return;
            }
            try {
                if (this.f18021a != null) {
                    this.f18023c = p10.getParserForType().a(this.f18021a, this.f18022b);
                    this.f18024d = this.f18021a;
                } else {
                    this.f18023c = p10;
                    this.f18024d = AbstractC2283g.f18110b;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f18023c = p10;
                this.f18024d = AbstractC2283g.f18110b;
            }
        }
    }

    public int b() {
        if (this.f18024d != null) {
            return this.f18024d.size();
        }
        AbstractC2283g abstractC2283g = this.f18021a;
        if (abstractC2283g != null) {
            return abstractC2283g.size();
        }
        if (this.f18023c != null) {
            return this.f18023c.getSerializedSize();
        }
        return 0;
    }

    public P c(P p10) {
        a(p10);
        return this.f18023c;
    }

    public P d(P p10) {
        P p11 = this.f18023c;
        this.f18021a = null;
        this.f18024d = null;
        this.f18023c = p10;
        return p11;
    }

    public AbstractC2283g e() {
        if (this.f18024d != null) {
            return this.f18024d;
        }
        AbstractC2283g abstractC2283g = this.f18021a;
        if (abstractC2283g != null) {
            return abstractC2283g;
        }
        synchronized (this) {
            try {
                if (this.f18024d != null) {
                    return this.f18024d;
                }
                if (this.f18023c == null) {
                    this.f18024d = AbstractC2283g.f18110b;
                } else {
                    this.f18024d = this.f18023c.b();
                }
                return this.f18024d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        P p10 = this.f18023c;
        P p11 = b10.f18023c;
        if (p10 == null && p11 == null) {
            return e().equals(b10.e());
        }
        if (p10 == null || p11 == null) {
            return p10 != null ? p10.equals(b10.c(p10.getDefaultInstanceForType())) : c(p11.getDefaultInstanceForType()).equals(p11);
        }
        return p10.equals(p11);
    }

    public int hashCode() {
        return 1;
    }
}
