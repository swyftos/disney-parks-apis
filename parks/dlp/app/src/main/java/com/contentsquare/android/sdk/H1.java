package com.contentsquare.android.sdk;

import androidx.annotation.AnyThread;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class H1 {

    @NotNull
    public final ArrayList a = new ArrayList();

    @AnyThread
    public final synchronized void a(@NotNull AbstractC0181i6 abstractC0181i6) {
        Intrinsics.checkNotNullParameter(abstractC0181i6, "event");
        this.a.add(abstractC0181i6);
    }

    @NotNull
    public final synchronized List<AbstractC0181i6> a() {
        List<AbstractC0181i6> list;
        list = CollectionsKt.toList(this.a);
        this.a.clear();
        return list;
    }
}
