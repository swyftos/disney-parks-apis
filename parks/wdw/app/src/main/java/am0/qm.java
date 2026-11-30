package am0;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes31.dex */
public final class qm implements Serializable {
    public final Throwable a;

    public qm(Throwable th) {
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qm) {
            return Objects.equals(this.a, ((qm) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NotificationLite.Error[" + this.a + "]";
    }
}
