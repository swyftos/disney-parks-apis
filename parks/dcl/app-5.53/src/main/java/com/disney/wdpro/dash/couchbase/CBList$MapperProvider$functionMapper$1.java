package com.disney.wdpro.dash.couchbase;

import com.couchbase.lite.Result;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CBList.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
/* synthetic */ class CBList$MapperProvider$functionMapper$1 extends FunctionReferenceImpl implements Function1<Result, Map<String, ? extends Object>> {
    CBList$MapperProvider$functionMapper$1(Object obj) {
        super(1, obj, CBList.MapperProvider.class, "resultToJsonMap", "resultToJsonMap(Lcom/couchbase/lite/Result;)Ljava/util/Map;", 0);
    }

    public final Map<String, Object> invoke(Result result) {
        Intrinsics.checkNotNullParameter(result, "p0");
        return ((CBList.MapperProvider) ((CallableReference) this).receiver).resultToJsonMap(result);
    }
}
