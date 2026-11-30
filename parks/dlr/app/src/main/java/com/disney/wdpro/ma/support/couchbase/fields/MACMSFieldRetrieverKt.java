package com.disney.wdpro.ma.support.couchbase.fields;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aJ\u0010\t\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"I", "O", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/couchbase/fields/MACMSFieldRetriever;", "Lkotlin/ExtensionFunctionType;", "init", "guardRetrieval", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/analytics/o;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ma-couchbase_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MACMSFieldRetrieverKt {
    public static final <I, O> O guardRetrieval(@NotNull ModelMapper<I, O> modelMapper, @NotNull o oVar, @NotNull Function1<? super MACMSFieldRetriever, ? extends O> function1) {
        Intrinsics.checkNotNullParameter(modelMapper, "<this>");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(function1, "init");
        return (O) function1.invoke(new MACMSFieldRetriever(oVar));
    }
}
