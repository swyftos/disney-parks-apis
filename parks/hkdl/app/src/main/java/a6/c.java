package a6;

import x5.u;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class c implements u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f599a;

    public c(int i6) {
        this.f599a = i6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f599a == ((c) obj).f599a;
    }

    public int hashCode() {
        return this.f599a;
    }

    public String toString() {
        return "Mp4AlternateGroup: " + this.f599a;
    }
}
