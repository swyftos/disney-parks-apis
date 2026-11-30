package com.disney.wdpro.locationservices.location_regions.services.controllers;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.httpclient.l;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
final /* synthetic */ class BaseController$getRequestBuilders$restFun$4<R> extends FunctionReferenceImpl implements Function1<Class<R>, l.d<R>> {
    BaseController$getRequestBuilders$restFun$4(Object obj) {
        super(1, obj, BaseController.class, "delete", "delete(Ljava/lang/Class;)Lcom/disney/wdpro/httpclient/HttpApiClient$RequestBuilder;", 0);
    }

    public final l.d<R> invoke(Class<R> cls) {
        Intrinsics.checkNotNullParameter(cls, "p0");
        return ((BaseController) ((CallableReference) this).receiver).delete(cls);
    }
}
