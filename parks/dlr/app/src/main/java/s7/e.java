package s7;

import com.google.common.primitives.i;
import e6.u;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e implements u.a {
    public final long a;

    public e(long j) {
        this.a = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && e.class == obj.getClass() && this.a == ((e) obj).a;
    }

    public int hashCode() {
        return 527 + i.c(this.a);
    }

    public String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.a;
    }
}
