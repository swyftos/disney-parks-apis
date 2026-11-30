package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qi extends Throwable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi() {
        super("Cannot have more than 6 custom dimensions");
        Intrinsics.checkNotNullParameter("Cannot have more than 6 custom dimensions", "message");
    }
}
