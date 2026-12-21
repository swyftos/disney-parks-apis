package P3;

import Q3.k;
import java.security.MessageDigest;
import p291w3.e;

/* JADX INFO: compiled from: ObjectKey.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9717b;

    public d(Object obj) {
        this.f9717b = k.d(obj);
    }

    @Override // p291w3.e
    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.f9717b.toString().getBytes(e.f57961a));
    }

    @Override // p291w3.e
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f9717b.equals(((d) obj).f9717b);
        }
        return false;
    }

    @Override // p291w3.e
    public int hashCode() {
        return this.f9717b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f9717b + '}';
    }
}
