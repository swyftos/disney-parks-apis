package p097h4;

import java.util.Arrays;
import p071f4.c;

/* JADX INFO: compiled from: EncodedPayload.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f33961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f33962b;

    public h(c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f33961a = cVar;
        this.f33962b = bArr;
    }

    public byte[] a() {
        return this.f33962b;
    }

    public c b() {
        return this.f33961a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f33961a.equals(hVar.f33961a)) {
            return Arrays.equals(this.f33962b, hVar.f33962b);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f33962b) ^ ((this.f33961a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f33961a + ", bytes=[...]}";
    }
}
