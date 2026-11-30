package hk0;

import com.squareup.otto.Bus;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f1 {
    public static final f1 a = new f1(se.c.a(Bus.DEFAULT_IDENTIFIER));

    public f1(vn feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(Bus.DEFAULT_IDENTIFIER, "prefix");
        qc.a(feature);
    }
}
