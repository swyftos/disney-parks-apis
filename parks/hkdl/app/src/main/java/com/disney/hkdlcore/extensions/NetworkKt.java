package com.disney.hkdlcore.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.models.bases.BaseResponse;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003¨\u0006\u0004"}, d2 = {"getErrorResponse", "Lcom/disney/hkdlcore/models/bases/BaseResponse;", C4Constants.LogDomain.DEFAULT, "Lokio/BufferedSource;", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class NetworkKt {
    public static final BaseResponse<Object> getErrorResponse(BufferedSource bufferedSource) {
        Intrinsics.checkNotNullParameter(bufferedSource, "<this>");
        JsonAdapter jsonAdapterD = new q.b().a(new com.squareup.moshi.kotlin.reflect.a()).e().d(s.j(BaseResponse.class, new Type[]{Object.class}));
        Intrinsics.checkNotNullExpressionValue(jsonAdapterD, "adapter(...)");
        try {
            return (BaseResponse) jsonAdapterD.fromJson(bufferedSource);
        } catch (Throwable unused) {
            return null;
        }
    }
}
