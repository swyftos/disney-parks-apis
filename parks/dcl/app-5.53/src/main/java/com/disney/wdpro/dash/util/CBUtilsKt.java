package com.disney.wdpro.dash.util;

import com.couchbase.lite.Database;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CBUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/couchbase/lite/Database;", "", "isOpenForOperations", "(Lcom/couchbase/lite/Database;)Z", "dash-android_release"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CBUtilsKt {
    public static final boolean isOpenForOperations(Database database) {
        Intrinsics.checkNotNullParameter(database, "<this>");
        String path = database.getPath();
        return !(path == null || path.length() == 0);
    }
}
