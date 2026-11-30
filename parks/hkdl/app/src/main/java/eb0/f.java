package eb0;

import android.app.PendingIntent;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class f extends d {
    private final int a;
    private final int b;
    private final int c;
    private final long d;
    private final long e;
    private final List f;
    private final List g;
    private final PendingIntent h;
    private final List i;

    f(int i, int i2, int i3, long j, long j2, List list, List list2, PendingIntent pendingIntent, List list3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
        this.f = list;
        this.g = list2;
        this.h = pendingIntent;
        this.i = list3;
    }

    @Override // eb0.d
    public final long a() {
        return this.d;
    }

    @Override // eb0.d
    public final int b() {
        return this.c;
    }

    @Override // eb0.d
    @Deprecated
    public final PendingIntent c() {
        return this.h;
    }

    @Override // eb0.d
    public final int d() {
        return this.a;
    }

    @Override // eb0.d
    public final int e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        List list;
        List list2;
        PendingIntent pendingIntent;
        List list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.a == dVar.d() && this.b == dVar.e() && this.c == dVar.b() && this.d == dVar.a() && this.e == dVar.f() && ((list = this.f) != null ? list.equals(dVar.h()) : dVar.h() == null) && ((list2 = this.g) != null ? list2.equals(dVar.g()) : dVar.g() == null) && ((pendingIntent = this.h) != null ? pendingIntent.equals(dVar.c()) : dVar.c() == null) && ((list3 = this.i) != null ? list3.equals(dVar.i()) : dVar.i() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // eb0.d
    public final long f() {
        return this.e;
    }

    @Override // eb0.d
    final List g() {
        return this.g;
    }

    @Override // eb0.d
    final List h() {
        return this.f;
    }

    public final int hashCode() {
        int i = ((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
        long j = this.d;
        long j2 = j ^ (j >>> 32);
        long j3 = this.e;
        long j4 = (j3 >>> 32) ^ j3;
        List list = this.f;
        int iHashCode = ((((((i * 1000003) ^ ((int) j2)) * 1000003) ^ ((int) j4)) * 1000003) ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.g;
        int iHashCode2 = (iHashCode ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        PendingIntent pendingIntent = this.h;
        int iHashCode3 = (iHashCode2 ^ (pendingIntent == null ? 0 : pendingIntent.hashCode())) * 1000003;
        List list3 = this.i;
        return iHashCode3 ^ (list3 != null ? list3.hashCode() : 0);
    }

    @Override // eb0.d
    final List i() {
        return this.i;
    }

    public final String toString() {
        return "SplitInstallSessionState{sessionId=" + this.a + ", status=" + this.b + ", errorCode=" + this.c + ", bytesDownloaded=" + this.d + ", totalBytesToDownload=" + this.e + ", moduleNamesNullable=" + String.valueOf(this.f) + ", languagesNullable=" + String.valueOf(this.g) + ", resolutionIntent=" + String.valueOf(this.h) + ", splitFileIntents=" + String.valueOf(this.i) + "}";
    }
}
