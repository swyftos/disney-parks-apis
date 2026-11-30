package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/CartItemFooterCopyModel;", OppStringUtils.EMPTY_STRING, "changeDiningPlanOptionsCta", OppStringUtils.EMPTY_STRING, "perEntreeLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getChangeDiningPlanOptionsCta", "()Ljava/lang/String;", "getPerEntreeLabel", "component1", "component2", "copy", "equals", OppStringUtils.EMPTY_STRING, "other", "hashCode", OppStringUtils.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CartItemFooterCopyModel {
    public static final int $stable = 0;

    @NotNull
    private final String changeDiningPlanOptionsCta;

    @NotNull
    private final String perEntreeLabel;

    public CartItemFooterCopyModel(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "changeDiningPlanOptionsCta");
        Intrinsics.checkNotNullParameter(str2, "perEntreeLabel");
        this.changeDiningPlanOptionsCta = str;
        this.perEntreeLabel = str2;
    }

    public static /* synthetic */ CartItemFooterCopyModel copy$default(CartItemFooterCopyModel cartItemFooterCopyModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cartItemFooterCopyModel.changeDiningPlanOptionsCta;
        }
        if ((i & 2) != 0) {
            str2 = cartItemFooterCopyModel.perEntreeLabel;
        }
        return cartItemFooterCopyModel.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChangeDiningPlanOptionsCta() {
        return this.changeDiningPlanOptionsCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPerEntreeLabel() {
        return this.perEntreeLabel;
    }

    @NotNull
    public final CartItemFooterCopyModel copy(@NotNull String changeDiningPlanOptionsCta, @NotNull String perEntreeLabel) {
        Intrinsics.checkNotNullParameter(changeDiningPlanOptionsCta, "changeDiningPlanOptionsCta");
        Intrinsics.checkNotNullParameter(perEntreeLabel, "perEntreeLabel");
        return new CartItemFooterCopyModel(changeDiningPlanOptionsCta, perEntreeLabel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartItemFooterCopyModel)) {
            return false;
        }
        CartItemFooterCopyModel cartItemFooterCopyModel = (CartItemFooterCopyModel) other;
        return Intrinsics.areEqual(this.changeDiningPlanOptionsCta, cartItemFooterCopyModel.changeDiningPlanOptionsCta) && Intrinsics.areEqual(this.perEntreeLabel, cartItemFooterCopyModel.perEntreeLabel);
    }

    @NotNull
    public final String getChangeDiningPlanOptionsCta() {
        return this.changeDiningPlanOptionsCta;
    }

    @NotNull
    public final String getPerEntreeLabel() {
        return this.perEntreeLabel;
    }

    public int hashCode() {
        return (this.changeDiningPlanOptionsCta.hashCode() * 31) + this.perEntreeLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "CartItemFooterCopyModel(changeDiningPlanOptionsCta=" + this.changeDiningPlanOptionsCta + ", perEntreeLabel=" + this.perEntreeLabel + ")";
    }
}
