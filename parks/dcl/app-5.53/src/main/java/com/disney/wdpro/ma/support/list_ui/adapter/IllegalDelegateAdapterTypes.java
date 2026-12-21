package com.disney.wdpro.ma.support.list_ui.adapter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MABaseDiffUtilAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/IllegalDelegateAdapterTypes;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "adapterClass", "", "(Ljava/lang/String;)V", "ma-list-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IllegalDelegateAdapterTypes extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IllegalDelegateAdapterTypes(String adapterClass) {
        super("Delegate adapter " + adapterClass + " has incorrect type parameters. Expected parameters are subclasses of ViewHolder and MmdpListAdapterItem");
        Intrinsics.checkNotNullParameter(adapterClass, "adapterClass");
    }
}
