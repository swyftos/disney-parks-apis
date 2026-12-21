package p110i4;

import android.content.Context;
import p227r4.a;

/* JADX INFO: compiled from: AutoValue_CreationContext.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f34409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f34410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f34411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f34412d;

    c(Context context, a aVar, a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f34409a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f34410b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f34411c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f34412d = str;
    }

    @Override // p110i4.h
    public Context b() {
        return this.f34409a;
    }

    @Override // p110i4.h
    public String c() {
        return this.f34412d;
    }

    @Override // p110i4.h
    public a d() {
        return this.f34411c;
    }

    @Override // p110i4.h
    public a e() {
        return this.f34410b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f34409a.equals(hVar.b()) && this.f34410b.equals(hVar.e()) && this.f34411c.equals(hVar.d()) && this.f34412d.equals(hVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f34412d.hashCode() ^ ((((((this.f34409a.hashCode() ^ 1000003) * 1000003) ^ this.f34410b.hashCode()) * 1000003) ^ this.f34411c.hashCode()) * 1000003);
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f34409a + ", wallClock=" + this.f34410b + ", monotonicClock=" + this.f34411c + ", backendName=" + this.f34412d + "}";
    }
}
