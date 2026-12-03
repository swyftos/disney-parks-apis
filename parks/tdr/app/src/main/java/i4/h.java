package i4;

import java.util.Arrays;

/* JADX INFO: compiled from: EncodedPayload.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g4.c f17798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f17799b;

    public h(g4.c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f17798a = cVar;
        this.f17799b = bArr;
    }

    public byte[] a() {
        return this.f17799b;
    }

    public g4.c b() {
        return this.f17798a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f17798a.equals(hVar.f17798a)) {
            return Arrays.equals(this.f17799b, hVar.f17799b);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f17799b) ^ ((this.f17798a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f17798a + ", bytes=[...]}";
    }
}
