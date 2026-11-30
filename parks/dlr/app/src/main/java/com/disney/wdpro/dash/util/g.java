package com.disney.wdpro.dash.util;

import com.couchbase.lite.Collection;
import com.couchbase.lite.Database;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/couchbase/lite/Database;", "Lcom/couchbase/lite/Collection;", "a", "(Lcom/couchbase/lite/Database;)Lcom/couchbase/lite/Collection;", "safeCollection", "dash-android_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCollectionExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionExt.kt\ncom/disney/wdpro/dash/util/CollectionExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5:1\n1#2:6\n*E\n"})
public final class g {
    @Nullable
    public static final Collection a(@NotNull Database database) {
        Object obj;
        Intrinsics.checkNotNullParameter(database, "<this>");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(database.getDefaultCollection());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        return (Collection) obj;
    }
}
