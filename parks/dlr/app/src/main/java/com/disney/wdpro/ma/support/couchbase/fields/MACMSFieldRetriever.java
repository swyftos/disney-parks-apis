package com.disney.wdpro.ma.support.couchbase.fields;

import com.disney.wdpro.analytics.o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0006*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/fields/MACMSFieldRetriever;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/o;)V", "K", "Lkotlin/reflect/KProperty0;", "getOrRecordMissingField", "(Lkotlin/reflect/KProperty0;)Ljava/lang/Object;", "Lcom/disney/wdpro/analytics/o;", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MACMSFieldRetriever {

    @NotNull
    private final o crashHelper;

    public MACMSFieldRetriever(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.crashHelper = oVar;
    }

    @Nullable
    public final <K> K getOrRecordMissingField(@NotNull KProperty0<? extends K> kProperty0) {
        Intrinsics.checkNotNullParameter(kProperty0, "<this>");
        K k = (K) kProperty0.get();
        if (k == null) {
            this.crashHelper.recordHandledException(new MAMissingMappingException(kProperty0.getName()));
        }
        return k;
    }
}
