package i6;

import e6.u;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c implements u.a {
    public final int a;

    public c(int i) {
        this.a = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.a == ((c) obj).a;
    }

    public int hashCode() {
        return this.a;
    }

    public String toString() {
        return "Mp4AlternateGroup: " + this.a;
    }
}
