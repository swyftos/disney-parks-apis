package ak;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class q {
    public final long a;
    public final long b;

    @Nullable
    public final int c;

    public q(long j, long j2, @Nullable int i) {
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.a == qVar.a && this.b == qVar.b && this.c == qVar.c;
    }

    public final int hashCode() {
        int iHashCode = (Long.hashCode(this.b) + (Long.hashCode(this.a) * 31)) * 31;
        int i = this.c;
        return iHashCode + (i == 0 ? 0 : q4.a(i));
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("SessionState(sessionId=");
        sb.append(this.a);
        sb.append(", screenNumber=");
        sb.append(this.b);
        sb.append(", changeReason=");
        sb.append(this.c != 1 ? "null" : "SCREEN_NUMBER_CHANGED");
        sb.append(')');
        return sb.toString();
    }
}
