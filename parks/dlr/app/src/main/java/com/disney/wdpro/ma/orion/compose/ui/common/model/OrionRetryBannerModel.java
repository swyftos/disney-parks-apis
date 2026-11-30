package com.disney.wdpro.ma.orion.compose.ui.common.model;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionRetryBannerModel;", "", "header", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "body", "retryLabel", "addExtraSpace", "", "onRetryClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLkotlin/jvm/functions/Function0;)V", "getHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getBody", "getRetryLabel", "getAddExtraSpace", "()Z", "getOnRetryClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionRetryBannerModel {
    public static final int $stable = 8;
    private final boolean addExtraSpace;

    @NotNull
    private final TextWithAccessibility body;

    @NotNull
    private final TextWithAccessibility header;

    @NotNull
    private final Function0<Unit> onRetryClick;

    @NotNull
    private final TextWithAccessibility retryLabel;

    public OrionRetryBannerModel(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, boolean z, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "header");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "body");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "retryLabel");
        Intrinsics.checkNotNullParameter(function0, "onRetryClick");
        this.header = textWithAccessibility;
        this.body = textWithAccessibility2;
        this.retryLabel = textWithAccessibility3;
        this.addExtraSpace = z;
        this.onRetryClick = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionRetryBannerModel copy$default(OrionRetryBannerModel orionRetryBannerModel, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionRetryBannerModel.header;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionRetryBannerModel.body;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = orionRetryBannerModel.retryLabel;
        }
        if ((i & 8) != 0) {
            z = orionRetryBannerModel.addExtraSpace;
        }
        if ((i & 16) != 0) {
            function0 = orionRetryBannerModel.onRetryClick;
        }
        Function0 function1 = function0;
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
        return orionRetryBannerModel.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility4, z, function1);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getHeader() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getBody() {
        return this.body;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getRetryLabel() {
        return this.retryLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAddExtraSpace() {
        return this.addExtraSpace;
    }

    @NotNull
    public final Function0<Unit> component5() {
        return this.onRetryClick;
    }

    @NotNull
    public final OrionRetryBannerModel copy(@NotNull TextWithAccessibility header, @NotNull TextWithAccessibility body, @NotNull TextWithAccessibility retryLabel, boolean addExtraSpace, @NotNull Function0<Unit> onRetryClick) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(retryLabel, "retryLabel");
        Intrinsics.checkNotNullParameter(onRetryClick, "onRetryClick");
        return new OrionRetryBannerModel(header, body, retryLabel, addExtraSpace, onRetryClick);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionRetryBannerModel)) {
            return false;
        }
        OrionRetryBannerModel orionRetryBannerModel = (OrionRetryBannerModel) other;
        return Intrinsics.areEqual(this.header, orionRetryBannerModel.header) && Intrinsics.areEqual(this.body, orionRetryBannerModel.body) && Intrinsics.areEqual(this.retryLabel, orionRetryBannerModel.retryLabel) && this.addExtraSpace == orionRetryBannerModel.addExtraSpace && Intrinsics.areEqual(this.onRetryClick, orionRetryBannerModel.onRetryClick);
    }

    public final boolean getAddExtraSpace() {
        return this.addExtraSpace;
    }

    @NotNull
    public final TextWithAccessibility getBody() {
        return this.body;
    }

    @NotNull
    public final TextWithAccessibility getHeader() {
        return this.header;
    }

    @NotNull
    public final Function0<Unit> getOnRetryClick() {
        return this.onRetryClick;
    }

    @NotNull
    public final TextWithAccessibility getRetryLabel() {
        return this.retryLabel;
    }

    public int hashCode() {
        return (((((((this.header.hashCode() * 31) + this.body.hashCode()) * 31) + this.retryLabel.hashCode()) * 31) + Boolean.hashCode(this.addExtraSpace)) * 31) + this.onRetryClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionRetryBannerModel(header=" + this.header + ", body=" + this.body + ", retryLabel=" + this.retryLabel + ", addExtraSpace=" + this.addExtraSpace + ", onRetryClick=" + this.onRetryClick + ")";
    }
}
