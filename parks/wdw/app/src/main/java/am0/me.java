package am0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes31.dex */
public final class me {
    public final jj a;

    public me(jj mediaCase) {
        Intrinsics.checkNotNullParameter(mediaCase, "mediaCase");
        this.a = mediaCase;
    }

    public final jf a() {
        jf jfVar = new jf(this.a, vg.a.incrementAndGet(), null);
        jfVar.toString();
        Object[] args = new Object[0];
        Intrinsics.checkNotNullParameter(args, "args");
        return jfVar;
    }
}
