package com.assaabloy.mobilekeys.api.internal.j;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ApplicationProperty;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import com.assaabloy.mobilekeys.api.internal.b.a;
import com.assaabloy.mobilekeys.api.internal.f.i;
import com.assaabloy.mobilekeys.api.internal.q.e.c;
import com.assaabloy.mobilekeys.api.internal.q.e.d;
import com.assaabloy.mobilekeys.api.internal.q.e.e;
import com.assaabloy.mobilekeys.api.internal.statistics.h;
import java.util.List;
import java.util.Queue;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b implements c {

    @NotNull
    public final a b;

    @NotNull
    public final Context c;

    @NotNull
    public final h d;

    public b(@NotNull Context context, @NotNull h hVar, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(hVar, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.c = context;
        this.d = hVar;
        this.b = aVar;
    }

    @Override // com.assaabloy.mobilekeys.api.internal.q.e.c
    @NotNull
    public final e a(@NotNull MobileKeysCallback mobileKeysCallback, @NotNull com.assaabloy.mobilekeys.api.internal.f.c cVar, @NotNull com.assaabloy.mobilekeys.api.internal.r.c cVar2, @NotNull a aVar, @NotNull Queue<i> queue, @NotNull List<? extends ApplicationProperty> list) {
        Intrinsics.checkNotNullParameter(mobileKeysCallback, "");
        Intrinsics.checkNotNullParameter(cVar, "");
        Intrinsics.checkNotNullParameter(cVar2, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        Intrinsics.checkNotNullParameter(queue, "");
        Intrinsics.checkNotNullParameter(list, "");
        return new e(CollectionsKt.listOf(new d[]{new com.assaabloy.mobilekeys.api.internal.f.d(aVar), new com.assaabloy.mobilekeys.api.internal.b.h(this.c, cVar2, list)}), this.d, mobileKeysCallback, aVar);
    }
}
