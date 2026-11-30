package com.disney.wdpro.ma.support.adapter;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Deprecated(message = "Moved to ma-list-ui", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.list_ui.adapter.IllegalDelegateAdapterTypes", imports = {}))
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/adapter/IllegalDelegateAdapterTypes;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "adapterClass", MAAnalyticsSList.EMPTY, "<init>", "(Ljava/lang/String;)V", "ma-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IllegalDelegateAdapterTypes extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IllegalDelegateAdapterTypes(@NotNull String str) {
        super("Delegate adapter " + str + " has incorrect type parameters. Expected parameters are subclasses of ViewHolder and MmdpListAdapterItem");
        Intrinsics.checkNotNullParameter(str, "adapterClass");
    }
}
