package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonLoaderViewRM.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/CommonLoaderViewRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "loaderText", "", "<init>", "(Ljava/lang/String;)V", "getLoaderText", "()Ljava/lang/String;", "getViewType", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommonLoaderViewRM implements RecyclerViewType {
    private final String loaderText;

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return 110;
    }

    public CommonLoaderViewRM(String loaderText) {
        Intrinsics.checkNotNullParameter(loaderText, "loaderText");
        this.loaderText = loaderText;
    }

    public final String getLoaderText() {
        return this.loaderText;
    }
}
