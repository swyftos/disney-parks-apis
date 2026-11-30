package com.disney.commerce.hkdlcommercelib.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.models.enums.OrderStatus;
import com.disney.commerce.hkdlcommercelib.models.ui.POIType;
import com.squareup.moshi.adapters.EnumJsonAdapter;
import com.squareup.moshi.q;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/squareup/moshi/q$b;", C4Constants.LogDomain.DEFAULT, "addCommerceEnumAdapters", "(Lcom/squareup/moshi/q$b;)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nJsonX.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonX.kt\ncom/disney/commerce/hkdlcommercelib/extensions/JsonXKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,15:1\n1869#2,2:16\n*S KotlinDebug\n*F\n+ 1 JsonX.kt\ncom/disney/commerce/hkdlcommercelib/extensions/JsonXKt\n*L\n12#1:16,2\n*E\n"})
public final class JsonXKt {
    public static final void addCommerceEnumAdapters(q.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        for (Class cls : CollectionsKt.listOf(new Class[]{POIType.class, OrderStatus.class})) {
            bVar.c(cls, EnumJsonAdapter.create(cls).withUnknownFallback((Enum) null));
        }
    }
}
