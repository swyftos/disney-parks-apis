package hk0;

import com.squareup.otto.Bus;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class qc {
    public static void a(vn mAttributedCallsite) {
        Intrinsics.checkNotNullParameter(mAttributedCallsite, "attributedCallsite");
        Intrinsics.checkNotNullParameter(Bus.DEFAULT_IDENTIFIER, "prefix");
        Intrinsics.checkNotNullParameter(mAttributedCallsite, "mAttributedCallsite");
        Intrinsics.checkNotNullParameter(Bus.DEFAULT_IDENTIFIER, "nPrefix");
    }

    public static void b(Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
    }
}
