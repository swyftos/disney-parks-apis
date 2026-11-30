package com.assaabloy.mobilekeys.api.analytics.c.j;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e implements b {

    @NotNull
    private final Context a;

    public e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.a = context;
    }

    @Override // com.assaabloy.mobilekeys.api.analytics.c.j.b
    public final boolean b() {
        return com.assaabloy.mobilekeys.api.analytics.c.n.d.c(this.a);
    }
}
