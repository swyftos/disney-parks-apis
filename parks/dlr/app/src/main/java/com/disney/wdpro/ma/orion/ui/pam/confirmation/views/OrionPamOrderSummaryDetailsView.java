package com.disney.wdpro.ma.orion.ui.pam.confirmation.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import com.disney.wdpro.ma.orion.ui.databinding.OrionOrderSummarySectionDetailsBinding;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionOrderSummarySectionDetailsBinding;", "setUpView", "", "summaryDetails", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView$OrderSummaryDetails;", "OrderSummaryDetails", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamOrderSummaryDetailsView extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private final OrionOrderSummarySectionDetailsBinding binding;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B7\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u0082\u0001\u0002\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView$OrderSummaryDetails;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "validOn", "guestPricing", "importantDetails", "importantDetailsClickHandler", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getValidOn", "getGuestPricing", "getImportantDetails", "getImportantDetailsClickHandler", "()Lkotlin/jvm/functions/Function0;", "GeniePlusOrder", "ExpeditedAccessOrder", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView$OrderSummaryDetails$ExpeditedAccessOrder;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView$OrderSummaryDetails$GeniePlusOrder;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrderSummaryDetails {
        public static final int $stable = 8;

        @NotNull
        private final TextWithAccessibility guestPricing;

        @NotNull
        private final TextWithAccessibility importantDetails;

        @NotNull
        private final Function0<Unit> importantDetailsClickHandler;

        @NotNull
        private final TextWithAccessibility title;

        @NotNull
        private final TextWithAccessibility validOn;

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003JW\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u000bHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView$OrderSummaryDetails$ExpeditedAccessOrder;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView$OrderSummaryDetails;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "validOn", "guestPricing", "importantDetails", "importantDetailsClickHandler", "Lkotlin/Function0;", "", "parkName", "", "redeem", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getValidOn", "getGuestPricing", "getImportantDetails", "getImportantDetailsClickHandler", "()Lkotlin/jvm/functions/Function0;", "getParkName", "()Ljava/lang/String;", "getRedeem", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ExpeditedAccessOrder extends OrderSummaryDetails {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility guestPricing;

            @NotNull
            private final TextWithAccessibility importantDetails;

            @NotNull
            private final Function0<Unit> importantDetailsClickHandler;

            @NotNull
            private final String parkName;

            @Nullable
            private final TextWithAccessibility redeem;

            @NotNull
            private final TextWithAccessibility title;

            @NotNull
            private final TextWithAccessibility validOn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ExpeditedAccessOrder(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull Function0<Unit> function0, @NotNull String str, @Nullable TextWithAccessibility textWithAccessibility5) {
                super(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, function0, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "validOn");
                Intrinsics.checkNotNullParameter(textWithAccessibility3, "guestPricing");
                Intrinsics.checkNotNullParameter(textWithAccessibility4, "importantDetails");
                Intrinsics.checkNotNullParameter(function0, "importantDetailsClickHandler");
                Intrinsics.checkNotNullParameter(str, "parkName");
                this.title = textWithAccessibility;
                this.validOn = textWithAccessibility2;
                this.guestPricing = textWithAccessibility3;
                this.importantDetails = textWithAccessibility4;
                this.importantDetailsClickHandler = function0;
                this.parkName = str;
                this.redeem = textWithAccessibility5;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ExpeditedAccessOrder copy$default(ExpeditedAccessOrder expeditedAccessOrder, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, Function0 function0, String str, TextWithAccessibility textWithAccessibility5, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = expeditedAccessOrder.title;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility2 = expeditedAccessOrder.validOn;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility3 = expeditedAccessOrder.guestPricing;
                }
                if ((i & 8) != 0) {
                    textWithAccessibility4 = expeditedAccessOrder.importantDetails;
                }
                if ((i & 16) != 0) {
                    function0 = expeditedAccessOrder.importantDetailsClickHandler;
                }
                if ((i & 32) != 0) {
                    str = expeditedAccessOrder.parkName;
                }
                if ((i & 64) != 0) {
                    textWithAccessibility5 = expeditedAccessOrder.redeem;
                }
                String str2 = str;
                TextWithAccessibility textWithAccessibility6 = textWithAccessibility5;
                Function0 function1 = function0;
                TextWithAccessibility textWithAccessibility7 = textWithAccessibility3;
                return expeditedAccessOrder.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility7, textWithAccessibility4, function1, str2, textWithAccessibility6);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getValidOn() {
                return this.validOn;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getGuestPricing() {
                return this.guestPricing;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final TextWithAccessibility getImportantDetails() {
                return this.importantDetails;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.importantDetailsClickHandler;
            }

            @NotNull
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getParkName() {
                return this.parkName;
            }

            @Nullable
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final TextWithAccessibility getRedeem() {
                return this.redeem;
            }

            @NotNull
            public final ExpeditedAccessOrder copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility validOn, @NotNull TextWithAccessibility guestPricing, @NotNull TextWithAccessibility importantDetails, @NotNull Function0<Unit> importantDetailsClickHandler, @NotNull String parkName, @Nullable TextWithAccessibility redeem) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(validOn, "validOn");
                Intrinsics.checkNotNullParameter(guestPricing, "guestPricing");
                Intrinsics.checkNotNullParameter(importantDetails, "importantDetails");
                Intrinsics.checkNotNullParameter(importantDetailsClickHandler, "importantDetailsClickHandler");
                Intrinsics.checkNotNullParameter(parkName, "parkName");
                return new ExpeditedAccessOrder(title, validOn, guestPricing, importantDetails, importantDetailsClickHandler, parkName, redeem);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExpeditedAccessOrder)) {
                    return false;
                }
                ExpeditedAccessOrder expeditedAccessOrder = (ExpeditedAccessOrder) other;
                return Intrinsics.areEqual(this.title, expeditedAccessOrder.title) && Intrinsics.areEqual(this.validOn, expeditedAccessOrder.validOn) && Intrinsics.areEqual(this.guestPricing, expeditedAccessOrder.guestPricing) && Intrinsics.areEqual(this.importantDetails, expeditedAccessOrder.importantDetails) && Intrinsics.areEqual(this.importantDetailsClickHandler, expeditedAccessOrder.importantDetailsClickHandler) && Intrinsics.areEqual(this.parkName, expeditedAccessOrder.parkName) && Intrinsics.areEqual(this.redeem, expeditedAccessOrder.redeem);
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamOrderSummaryDetailsView.OrderSummaryDetails
            @NotNull
            public TextWithAccessibility getGuestPricing() {
                return this.guestPricing;
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamOrderSummaryDetailsView.OrderSummaryDetails
            @NotNull
            public TextWithAccessibility getImportantDetails() {
                return this.importantDetails;
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamOrderSummaryDetailsView.OrderSummaryDetails
            @NotNull
            public Function0<Unit> getImportantDetailsClickHandler() {
                return this.importantDetailsClickHandler;
            }

            @NotNull
            public final String getParkName() {
                return this.parkName;
            }

            @Nullable
            public final TextWithAccessibility getRedeem() {
                return this.redeem;
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamOrderSummaryDetailsView.OrderSummaryDetails
            @NotNull
            public TextWithAccessibility getTitle() {
                return this.title;
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamOrderSummaryDetailsView.OrderSummaryDetails
            @NotNull
            public TextWithAccessibility getValidOn() {
                return this.validOn;
            }

            public int hashCode() {
                int iHashCode = ((((((((((this.title.hashCode() * 31) + this.validOn.hashCode()) * 31) + this.guestPricing.hashCode()) * 31) + this.importantDetails.hashCode()) * 31) + this.importantDetailsClickHandler.hashCode()) * 31) + this.parkName.hashCode()) * 31;
                TextWithAccessibility textWithAccessibility = this.redeem;
                return iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode());
            }

            @NotNull
            public String toString() {
                return "ExpeditedAccessOrder(title=" + this.title + ", validOn=" + this.validOn + ", guestPricing=" + this.guestPricing + ", importantDetails=" + this.importantDetails + ", importantDetailsClickHandler=" + this.importantDetailsClickHandler + ", parkName=" + this.parkName + ", redeem=" + this.redeem + ")";
            }
        }

        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView$OrderSummaryDetails$GeniePlusOrder;", "Lcom/disney/wdpro/ma/orion/ui/pam/confirmation/views/OrionPamOrderSummaryDetailsView$OrderSummaryDetails;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "validOn", "guestPricing", "importantDetails", "importantDetailsClickHandler", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getValidOn", "getGuestPricing", "getImportantDetails", "getImportantDetailsClickHandler", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GeniePlusOrder extends OrderSummaryDetails {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility guestPricing;

            @NotNull
            private final TextWithAccessibility importantDetails;

            @NotNull
            private final Function0<Unit> importantDetailsClickHandler;

            @NotNull
            private final TextWithAccessibility title;

            @NotNull
            private final TextWithAccessibility validOn;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GeniePlusOrder(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull Function0<Unit> function0) {
                super(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, function0, null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "validOn");
                Intrinsics.checkNotNullParameter(textWithAccessibility3, "guestPricing");
                Intrinsics.checkNotNullParameter(textWithAccessibility4, "importantDetails");
                Intrinsics.checkNotNullParameter(function0, "importantDetailsClickHandler");
                this.title = textWithAccessibility;
                this.validOn = textWithAccessibility2;
                this.guestPricing = textWithAccessibility3;
                this.importantDetails = textWithAccessibility4;
                this.importantDetailsClickHandler = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GeniePlusOrder copy$default(GeniePlusOrder geniePlusOrder, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = geniePlusOrder.title;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility2 = geniePlusOrder.validOn;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility3 = geniePlusOrder.guestPricing;
                }
                if ((i & 8) != 0) {
                    textWithAccessibility4 = geniePlusOrder.importantDetails;
                }
                if ((i & 16) != 0) {
                    function0 = geniePlusOrder.importantDetailsClickHandler;
                }
                Function0 function1 = function0;
                TextWithAccessibility textWithAccessibility5 = textWithAccessibility3;
                return geniePlusOrder.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility5, textWithAccessibility4, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getValidOn() {
                return this.validOn;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getGuestPricing() {
                return this.guestPricing;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final TextWithAccessibility getImportantDetails() {
                return this.importantDetails;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.importantDetailsClickHandler;
            }

            @NotNull
            public final GeniePlusOrder copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility validOn, @NotNull TextWithAccessibility guestPricing, @NotNull TextWithAccessibility importantDetails, @NotNull Function0<Unit> importantDetailsClickHandler) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(validOn, "validOn");
                Intrinsics.checkNotNullParameter(guestPricing, "guestPricing");
                Intrinsics.checkNotNullParameter(importantDetails, "importantDetails");
                Intrinsics.checkNotNullParameter(importantDetailsClickHandler, "importantDetailsClickHandler");
                return new GeniePlusOrder(title, validOn, guestPricing, importantDetails, importantDetailsClickHandler);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GeniePlusOrder)) {
                    return false;
                }
                GeniePlusOrder geniePlusOrder = (GeniePlusOrder) other;
                return Intrinsics.areEqual(this.title, geniePlusOrder.title) && Intrinsics.areEqual(this.validOn, geniePlusOrder.validOn) && Intrinsics.areEqual(this.guestPricing, geniePlusOrder.guestPricing) && Intrinsics.areEqual(this.importantDetails, geniePlusOrder.importantDetails) && Intrinsics.areEqual(this.importantDetailsClickHandler, geniePlusOrder.importantDetailsClickHandler);
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamOrderSummaryDetailsView.OrderSummaryDetails
            @NotNull
            public TextWithAccessibility getGuestPricing() {
                return this.guestPricing;
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamOrderSummaryDetailsView.OrderSummaryDetails
            @NotNull
            public TextWithAccessibility getImportantDetails() {
                return this.importantDetails;
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamOrderSummaryDetailsView.OrderSummaryDetails
            @NotNull
            public Function0<Unit> getImportantDetailsClickHandler() {
                return this.importantDetailsClickHandler;
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamOrderSummaryDetailsView.OrderSummaryDetails
            @NotNull
            public TextWithAccessibility getTitle() {
                return this.title;
            }

            @Override // com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamOrderSummaryDetailsView.OrderSummaryDetails
            @NotNull
            public TextWithAccessibility getValidOn() {
                return this.validOn;
            }

            public int hashCode() {
                return (((((((this.title.hashCode() * 31) + this.validOn.hashCode()) * 31) + this.guestPricing.hashCode()) * 31) + this.importantDetails.hashCode()) * 31) + this.importantDetailsClickHandler.hashCode();
            }

            @NotNull
            public String toString() {
                return "GeniePlusOrder(title=" + this.title + ", validOn=" + this.validOn + ", guestPricing=" + this.guestPricing + ", importantDetails=" + this.importantDetails + ", importantDetailsClickHandler=" + this.importantDetailsClickHandler + ")";
            }
        }

        public /* synthetic */ OrderSummaryDetails(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, textWithAccessibility4, function0);
        }

        @NotNull
        public TextWithAccessibility getGuestPricing() {
            return this.guestPricing;
        }

        @NotNull
        public TextWithAccessibility getImportantDetails() {
            return this.importantDetails;
        }

        @NotNull
        public Function0<Unit> getImportantDetailsClickHandler() {
            return this.importantDetailsClickHandler;
        }

        @NotNull
        public TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public TextWithAccessibility getValidOn() {
            return this.validOn;
        }

        private OrderSummaryDetails(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, Function0<Unit> function0) {
            this.title = textWithAccessibility;
            this.validOn = textWithAccessibility2;
            this.guestPricing = textWithAccessibility3;
            this.importantDetails = textWithAccessibility4;
            this.importantDetailsClickHandler = function0;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionPamOrderSummaryDetailsView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpView$lambda$0$0(OrderSummaryDetails orderSummaryDetails) {
        orderSummaryDetails.getImportantDetailsClickHandler().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setUpView(@NotNull final OrderSummaryDetails summaryDetails) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(summaryDetails, "summaryDetails");
        if (summaryDetails instanceof OrderSummaryDetails.ExpeditedAccessOrder) {
            this.binding.parkNameTextView.setVisibility(0);
            OrderSummaryDetails.ExpeditedAccessOrder expeditedAccessOrder = (OrderSummaryDetails.ExpeditedAccessOrder) summaryDetails;
            this.binding.parkNameTextView.setText(expeditedAccessOrder.getParkName());
            if (expeditedAccessOrder.getRedeem() != null) {
                this.binding.redeemTextView.setVisibility(0);
                this.binding.redeemTextView.setText(expeditedAccessOrder.getRedeem().getText());
                this.binding.redeemTextView.setContentDescription(expeditedAccessOrder.getRedeem().getAccessibilityText());
            } else {
                this.binding.redeemTextView.setVisibility(8);
            }
        } else {
            if (!(summaryDetails instanceof OrderSummaryDetails.GeniePlusOrder)) {
                throw new NoWhenBranchMatchedException();
            }
            this.binding.parkNameTextView.setVisibility(8);
            this.binding.redeemTextView.setVisibility(8);
        }
        this.binding.expeditedAccessTitleTextView.setText(summaryDetails.getTitle().getText());
        this.binding.expeditedAccessTitleTextView.setContentDescription(summaryDetails.getTitle().getAccessibilityText());
        this.binding.validOnTextView.setText(summaryDetails.getValidOn().getText());
        this.binding.validOnTextView.setContentDescription(summaryDetails.getValidOn().getAccessibilityText());
        this.binding.guestPricingTextView.setText(summaryDetails.getGuestPricing().getText());
        this.binding.guestPricingTextView.setContentDescription(summaryDetails.getGuestPricing().getAccessibilityText());
        this.binding.importantDetailsTextView.setText(summaryDetails.getImportantDetails().getText());
        this.binding.importantDetailsTextView.setContentDescription(summaryDetails.getImportantDetails().getAccessibilityText());
        r0.n0(this.binding.importantDetailsTextView, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.orion.ui.pam.confirmation.views.OrionPamOrderSummaryDetailsView$setUpView$1$1
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.q0(Button.class.getName());
            }
        });
        TextView textView = this.binding.importantDetailsTextView;
        Intrinsics.checkNotNullExpressionValue(textView, "importantDetailsTextView");
        ViewExtensionsKt.setOnDebouncedClickListener$default(textView, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.pam.confirmation.views.a
            public final Object invoke() {
                return OrionPamOrderSummaryDetailsView.setUpView$lambda$0$0(summaryDetails);
            }
        }, 1, (Object) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionPamOrderSummaryDetailsView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public OrionPamOrderSummaryDetailsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        OrionOrderSummarySectionDetailsBinding orionOrderSummarySectionDetailsBindingInflate = OrionOrderSummarySectionDetailsBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(orionOrderSummarySectionDetailsBindingInflate, "inflate(...)");
        this.binding = orionOrderSummarySectionDetailsBindingInflate;
    }

    public /* synthetic */ OrionPamOrderSummaryDetailsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
