package com.disney.wdpro.dash.util;

import com.couchbase.lite.Collection;
import com.couchbase.lite.Database;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CollectionExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"safeCollection", "Lcom/couchbase/lite/Collection;", "Lcom/couchbase/lite/Database;", "getSafeCollection", "(Lcom/couchbase/lite/Database;)Lcom/couchbase/lite/Collection;", "dash-android_release"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCollectionExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionExt.kt\ncom/disney/wdpro/dash/util/CollectionExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5:1\n1#2:6\n*E\n"})
public final class CollectionExtKt {
    public static final Collection getSafeCollection(Database database) {
        Object objM1381constructorimpl;
        Intrinsics.checkNotNullParameter(database, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(database.getDefaultCollection());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1387isFailureimpl(objM1381constructorimpl)) {
            objM1381constructorimpl = null;
        }
        return (Collection) objM1381constructorimpl;
    }
}
