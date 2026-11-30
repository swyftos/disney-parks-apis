package com.assaabloy.mobilekeys.api.analytics.c.f;

import com.assaabloy.mobilekeys.api.analytics.c.j.c;
import com.assaabloy.mobilekeys.api.analytics.c.j.d;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b implements a {

    @NotNull
    private c b = new c((char) 0);

    @Override // com.assaabloy.mobilekeys.api.analytics.c.f.a
    @NotNull
    public final com.assaabloy.mobilekeys.api.analytics.c.j.a d(@NotNull String str, @NotNull String str2, @NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(map, "");
        return this.b.a(str, str2, d.a.a, map);
    }
}
