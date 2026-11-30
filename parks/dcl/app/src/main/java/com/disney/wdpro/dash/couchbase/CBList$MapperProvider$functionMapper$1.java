package com.disney.wdpro.dash.couchbase;

import com.couchbase.lite.Result;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CBList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* synthetic */ class CBList$MapperProvider$functionMapper$1 extends FunctionReferenceImpl implements Function1<Result, Map<String, ? extends Object>> {
    CBList$MapperProvider$functionMapper$1(Object obj) {
        super(1, obj, CBList.MapperProvider.class, "resultToJsonMap", "resultToJsonMap(Lcom/couchbase/lite/Result;)Ljava/util/Map;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Map<String, Object> invoke(Result p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((CBList.MapperProvider) this.receiver).resultToJsonMap(p0);
    }
}
