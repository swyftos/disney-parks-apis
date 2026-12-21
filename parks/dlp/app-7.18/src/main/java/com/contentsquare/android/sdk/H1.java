package com.contentsquare.android.sdk;

import androidx.annotation.AnyThread;
import com.amplitude.android.migration.DatabaseConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class H1 {

    @NotNull
    public final ArrayList a = new ArrayList();

    @AnyThread
    public final synchronized void a(@NotNull AbstractC0211i6 abstractC0211i6) {
        Intrinsics.checkNotNullParameter(abstractC0211i6, DatabaseConstants.EVENT_FIELD);
        this.a.add(abstractC0211i6);
    }

    @NotNull
    public final synchronized List<AbstractC0211i6> a() {
        List<AbstractC0211i6> list;
        list = CollectionsKt.toList(this.a);
        this.a.clear();
        return list;
    }
}
