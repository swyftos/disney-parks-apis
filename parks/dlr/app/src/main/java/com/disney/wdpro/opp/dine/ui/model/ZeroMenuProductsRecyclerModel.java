package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", OppStringUtils.EMPTY_STRING, "title", "message", "ctaCopy", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getMessage", "getCtaCopy", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeroMenuProductsRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    public static final int $stable = 0;

    @NotNull
    private final String ctaCopy;

    @NotNull
    private final String message;

    @NotNull
    private final String title;

    public ZeroMenuProductsRecyclerModel(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "message");
        Intrinsics.checkNotNullParameter(str3, "ctaCopy");
        this.title = str;
        this.message = str2;
        this.ctaCopy = str3;
    }

    @NotNull
    public final String getCtaCopy() {
        return this.ctaCopy;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return OPPAdapterConstants.MENU_ZERO_PRODUCTS_MESSAGE_VIEW_TYPE;
    }
}
