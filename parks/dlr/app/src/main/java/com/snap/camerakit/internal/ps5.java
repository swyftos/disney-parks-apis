package com.snap.camerakit.internal;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ps5 implements Serializable {
    public final Throwable a;

    public ps5(Throwable th) {
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ps5) {
            return Objects.equals(this.a, ((ps5) obj).a);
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
