package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.factory;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithTwoOptionsContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2.OrionGenieReviewDetailsV2ScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionTwoButtonDialogModel;
import com.disney.wdpro.ma.orion.compose.ui.review.alert_dialog.ExperienceExpiredModel;
import com.disney.wdpro.ma.orion.compose.ui.review.alert_dialog.ShowDialog;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailsDialogState;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0002¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailsDialogState;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "dialogState", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory$OrionReviewDetailsDialogStates;", "OrionReviewDetailsDialogStates", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionReviewDetailsV2DialogStatesFactory {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory$OrionReviewDetailsDialogStates;", "", "RemoveProductConfirmation", "CloseConfirmation", "OfferExpired", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory$OrionReviewDetailsDialogStates$CloseConfirmation;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory$OrionReviewDetailsDialogStates$OfferExpired;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory$OrionReviewDetailsDialogStates$RemoveProductConfirmation;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OrionReviewDetailsDialogStates {

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003JS\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory$OrionReviewDetailsDialogStates$CloseConfirmation;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory$OrionReviewDetailsDialogStates;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "leftButtonListener", "Lkotlin/Function0;", "", "rightButtonListener", "dismissListener", "backButtonListener", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "getLeftButtonListener", "()Lkotlin/jvm/functions/Function0;", "getRightButtonListener", "getDismissListener", "getBackButtonListener", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CloseConfirmation implements OrionReviewDetailsDialogStates {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> backButtonListener;

            @NotNull
            private final Function0<Unit> dismissListener;

            @NotNull
            private final Function0<Unit> leftButtonListener;

            @NotNull
            private final Function0<Unit> rightButtonListener;

            @NotNull
            private final OrionGenieReviewDetailsV2ScreenContent screenContent;

            public CloseConfirmation(@NotNull OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2, @NotNull Function0<Unit> function3) {
                Intrinsics.checkNotNullParameter(orionGenieReviewDetailsV2ScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(function0, "leftButtonListener");
                Intrinsics.checkNotNullParameter(function1, "rightButtonListener");
                Intrinsics.checkNotNullParameter(function2, "dismissListener");
                Intrinsics.checkNotNullParameter(function3, "backButtonListener");
                this.screenContent = orionGenieReviewDetailsV2ScreenContent;
                this.leftButtonListener = function0;
                this.rightButtonListener = function1;
                this.dismissListener = function2;
                this.backButtonListener = function3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CloseConfirmation copy$default(CloseConfirmation closeConfirmation, OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionGenieReviewDetailsV2ScreenContent = closeConfirmation.screenContent;
                }
                if ((i & 2) != 0) {
                    function0 = closeConfirmation.leftButtonListener;
                }
                if ((i & 4) != 0) {
                    function1 = closeConfirmation.rightButtonListener;
                }
                if ((i & 8) != 0) {
                    function2 = closeConfirmation.dismissListener;
                }
                if ((i & 16) != 0) {
                    function3 = closeConfirmation.backButtonListener;
                }
                Function0 function4 = function3;
                Function0 function5 = function1;
                return closeConfirmation.copy(orionGenieReviewDetailsV2ScreenContent, function0, function5, function2, function4);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.leftButtonListener;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.rightButtonListener;
            }

            @NotNull
            public final Function0<Unit> component4() {
                return this.dismissListener;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.backButtonListener;
            }

            @NotNull
            public final CloseConfirmation copy(@NotNull OrionGenieReviewDetailsV2ScreenContent screenContent, @NotNull Function0<Unit> leftButtonListener, @NotNull Function0<Unit> rightButtonListener, @NotNull Function0<Unit> dismissListener, @NotNull Function0<Unit> backButtonListener) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(leftButtonListener, "leftButtonListener");
                Intrinsics.checkNotNullParameter(rightButtonListener, "rightButtonListener");
                Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
                Intrinsics.checkNotNullParameter(backButtonListener, "backButtonListener");
                return new CloseConfirmation(screenContent, leftButtonListener, rightButtonListener, dismissListener, backButtonListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CloseConfirmation)) {
                    return false;
                }
                CloseConfirmation closeConfirmation = (CloseConfirmation) other;
                return Intrinsics.areEqual(this.screenContent, closeConfirmation.screenContent) && Intrinsics.areEqual(this.leftButtonListener, closeConfirmation.leftButtonListener) && Intrinsics.areEqual(this.rightButtonListener, closeConfirmation.rightButtonListener) && Intrinsics.areEqual(this.dismissListener, closeConfirmation.dismissListener) && Intrinsics.areEqual(this.backButtonListener, closeConfirmation.backButtonListener);
            }

            @NotNull
            public final Function0<Unit> getBackButtonListener() {
                return this.backButtonListener;
            }

            @NotNull
            public final Function0<Unit> getDismissListener() {
                return this.dismissListener;
            }

            @NotNull
            public final Function0<Unit> getLeftButtonListener() {
                return this.leftButtonListener;
            }

            @NotNull
            public final Function0<Unit> getRightButtonListener() {
                return this.rightButtonListener;
            }

            @NotNull
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (((((((this.screenContent.hashCode() * 31) + this.leftButtonListener.hashCode()) * 31) + this.rightButtonListener.hashCode()) * 31) + this.dismissListener.hashCode()) * 31) + this.backButtonListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "CloseConfirmation(screenContent=" + this.screenContent + ", leftButtonListener=" + this.leftButtonListener + ", rightButtonListener=" + this.rightButtonListener + ", dismissListener=" + this.dismissListener + ", backButtonListener=" + this.backButtonListener + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003JC\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory$OrionReviewDetailsDialogStates$OfferExpired;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory$OrionReviewDetailsDialogStates;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "buttonListener", "Lkotlin/Function0;", "", "dismissListener", "backButtonListener", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "getButtonListener", "()Lkotlin/jvm/functions/Function0;", "getDismissListener", "getBackButtonListener", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OfferExpired implements OrionReviewDetailsDialogStates {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> backButtonListener;

            @NotNull
            private final Function0<Unit> buttonListener;

            @NotNull
            private final Function0<Unit> dismissListener;

            @NotNull
            private final OrionGenieReviewDetailsV2ScreenContent screenContent;

            public OfferExpired(@NotNull OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2) {
                Intrinsics.checkNotNullParameter(orionGenieReviewDetailsV2ScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(function0, "buttonListener");
                Intrinsics.checkNotNullParameter(function1, "dismissListener");
                Intrinsics.checkNotNullParameter(function2, "backButtonListener");
                this.screenContent = orionGenieReviewDetailsV2ScreenContent;
                this.buttonListener = function0;
                this.dismissListener = function1;
                this.backButtonListener = function2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OfferExpired copy$default(OfferExpired offerExpired, OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, Function0 function0, Function0 function1, Function0 function2, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionGenieReviewDetailsV2ScreenContent = offerExpired.screenContent;
                }
                if ((i & 2) != 0) {
                    function0 = offerExpired.buttonListener;
                }
                if ((i & 4) != 0) {
                    function1 = offerExpired.dismissListener;
                }
                if ((i & 8) != 0) {
                    function2 = offerExpired.backButtonListener;
                }
                return offerExpired.copy(orionGenieReviewDetailsV2ScreenContent, function0, function1, function2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.buttonListener;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.dismissListener;
            }

            @NotNull
            public final Function0<Unit> component4() {
                return this.backButtonListener;
            }

            @NotNull
            public final OfferExpired copy(@NotNull OrionGenieReviewDetailsV2ScreenContent screenContent, @NotNull Function0<Unit> buttonListener, @NotNull Function0<Unit> dismissListener, @NotNull Function0<Unit> backButtonListener) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(buttonListener, "buttonListener");
                Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
                Intrinsics.checkNotNullParameter(backButtonListener, "backButtonListener");
                return new OfferExpired(screenContent, buttonListener, dismissListener, backButtonListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OfferExpired)) {
                    return false;
                }
                OfferExpired offerExpired = (OfferExpired) other;
                return Intrinsics.areEqual(this.screenContent, offerExpired.screenContent) && Intrinsics.areEqual(this.buttonListener, offerExpired.buttonListener) && Intrinsics.areEqual(this.dismissListener, offerExpired.dismissListener) && Intrinsics.areEqual(this.backButtonListener, offerExpired.backButtonListener);
            }

            @NotNull
            public final Function0<Unit> getBackButtonListener() {
                return this.backButtonListener;
            }

            @NotNull
            public final Function0<Unit> getButtonListener() {
                return this.buttonListener;
            }

            @NotNull
            public final Function0<Unit> getDismissListener() {
                return this.dismissListener;
            }

            @NotNull
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (((((this.screenContent.hashCode() * 31) + this.buttonListener.hashCode()) * 31) + this.dismissListener.hashCode()) * 31) + this.backButtonListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "OfferExpired(screenContent=" + this.screenContent + ", buttonListener=" + this.buttonListener + ", dismissListener=" + this.dismissListener + ", backButtonListener=" + this.backButtonListener + ")";
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003JS\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory$OrionReviewDetailsDialogStates$RemoveProductConfirmation;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/factory/OrionReviewDetailsV2DialogStatesFactory$OrionReviewDetailsDialogStates;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "leftButtonListener", "Lkotlin/Function0;", "", "rightButtonListener", "dismissListener", "backButtonListener", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "getLeftButtonListener", "()Lkotlin/jvm/functions/Function0;", "getRightButtonListener", "getDismissListener", "getBackButtonListener", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class RemoveProductConfirmation implements OrionReviewDetailsDialogStates {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> backButtonListener;

            @NotNull
            private final Function0<Unit> dismissListener;

            @NotNull
            private final Function0<Unit> leftButtonListener;

            @NotNull
            private final Function0<Unit> rightButtonListener;

            @NotNull
            private final OrionGenieReviewDetailsV2ScreenContent screenContent;

            public RemoveProductConfirmation(@NotNull OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull Function0<Unit> function2, @NotNull Function0<Unit> function3) {
                Intrinsics.checkNotNullParameter(orionGenieReviewDetailsV2ScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(function0, "leftButtonListener");
                Intrinsics.checkNotNullParameter(function1, "rightButtonListener");
                Intrinsics.checkNotNullParameter(function2, "dismissListener");
                Intrinsics.checkNotNullParameter(function3, "backButtonListener");
                this.screenContent = orionGenieReviewDetailsV2ScreenContent;
                this.leftButtonListener = function0;
                this.rightButtonListener = function1;
                this.dismissListener = function2;
                this.backButtonListener = function3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ RemoveProductConfirmation copy$default(RemoveProductConfirmation removeProductConfirmation, OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionGenieReviewDetailsV2ScreenContent = removeProductConfirmation.screenContent;
                }
                if ((i & 2) != 0) {
                    function0 = removeProductConfirmation.leftButtonListener;
                }
                if ((i & 4) != 0) {
                    function1 = removeProductConfirmation.rightButtonListener;
                }
                if ((i & 8) != 0) {
                    function2 = removeProductConfirmation.dismissListener;
                }
                if ((i & 16) != 0) {
                    function3 = removeProductConfirmation.backButtonListener;
                }
                Function0 function4 = function3;
                Function0 function5 = function1;
                return removeProductConfirmation.copy(orionGenieReviewDetailsV2ScreenContent, function0, function5, function2, function4);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.leftButtonListener;
            }

            @NotNull
            public final Function0<Unit> component3() {
                return this.rightButtonListener;
            }

            @NotNull
            public final Function0<Unit> component4() {
                return this.dismissListener;
            }

            @NotNull
            public final Function0<Unit> component5() {
                return this.backButtonListener;
            }

            @NotNull
            public final RemoveProductConfirmation copy(@NotNull OrionGenieReviewDetailsV2ScreenContent screenContent, @NotNull Function0<Unit> leftButtonListener, @NotNull Function0<Unit> rightButtonListener, @NotNull Function0<Unit> dismissListener, @NotNull Function0<Unit> backButtonListener) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(leftButtonListener, "leftButtonListener");
                Intrinsics.checkNotNullParameter(rightButtonListener, "rightButtonListener");
                Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
                Intrinsics.checkNotNullParameter(backButtonListener, "backButtonListener");
                return new RemoveProductConfirmation(screenContent, leftButtonListener, rightButtonListener, dismissListener, backButtonListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RemoveProductConfirmation)) {
                    return false;
                }
                RemoveProductConfirmation removeProductConfirmation = (RemoveProductConfirmation) other;
                return Intrinsics.areEqual(this.screenContent, removeProductConfirmation.screenContent) && Intrinsics.areEqual(this.leftButtonListener, removeProductConfirmation.leftButtonListener) && Intrinsics.areEqual(this.rightButtonListener, removeProductConfirmation.rightButtonListener) && Intrinsics.areEqual(this.dismissListener, removeProductConfirmation.dismissListener) && Intrinsics.areEqual(this.backButtonListener, removeProductConfirmation.backButtonListener);
            }

            @NotNull
            public final Function0<Unit> getBackButtonListener() {
                return this.backButtonListener;
            }

            @NotNull
            public final Function0<Unit> getDismissListener() {
                return this.dismissListener;
            }

            @NotNull
            public final Function0<Unit> getLeftButtonListener() {
                return this.leftButtonListener;
            }

            @NotNull
            public final Function0<Unit> getRightButtonListener() {
                return this.rightButtonListener;
            }

            @NotNull
            public final OrionGenieReviewDetailsV2ScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return (((((((this.screenContent.hashCode() * 31) + this.leftButtonListener.hashCode()) * 31) + this.rightButtonListener.hashCode()) * 31) + this.dismissListener.hashCode()) * 31) + this.backButtonListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "RemoveProductConfirmation(screenContent=" + this.screenContent + ", leftButtonListener=" + this.leftButtonListener + ", rightButtonListener=" + this.rightButtonListener + ", dismissListener=" + this.dismissListener + ", backButtonListener=" + this.backButtonListener + ")";
            }
        }
    }

    @Inject
    public OrionReviewDetailsV2DialogStatesFactory() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<ReviewDetailsDialogState> invoke(@NotNull OrionReviewDetailsDialogStates dialogState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        try {
            if (dialogState instanceof OrionReviewDetailsDialogStates.RemoveProductConfirmation) {
                OrionDialogWithTwoOptionsContent remove = ((OrionReviewDetailsDialogStates.RemoveProductConfirmation) dialogState).getScreenContent().getDialogs().getRemove();
                return new Result.Success(new ReviewDetailsDialogState.RemoveProductDialog(new OrionTwoButtonDialogModel(remove.getTitle(), remove.getDescription(), new OrionTwoButtonDialogModel.OrionDialogCtaWithListener(remove.getCancelCTA(), ((OrionReviewDetailsDialogStates.RemoveProductConfirmation) dialogState).getLeftButtonListener()), new OrionTwoButtonDialogModel.OrionDialogCtaWithListener(remove.getContinueCTA(), ((OrionReviewDetailsDialogStates.RemoveProductConfirmation) dialogState).getRightButtonListener())), ((OrionReviewDetailsDialogStates.RemoveProductConfirmation) dialogState).getDismissListener(), ((OrionReviewDetailsDialogStates.RemoveProductConfirmation) dialogState).getBackButtonListener()));
            }
            if (dialogState instanceof OrionReviewDetailsDialogStates.CloseConfirmation) {
                OrionDialogWithTwoOptionsContent exitScreen = ((OrionReviewDetailsDialogStates.CloseConfirmation) dialogState).getScreenContent().getDialogs().getExitScreen();
                return new Result.Success(new ReviewDetailsDialogState.CloseDialog(new OrionTwoButtonDialogModel(exitScreen.getTitle(), exitScreen.getDescription(), new OrionTwoButtonDialogModel.OrionDialogCtaWithListener(exitScreen.getCancelCTA(), ((OrionReviewDetailsDialogStates.CloseConfirmation) dialogState).getLeftButtonListener()), new OrionTwoButtonDialogModel.OrionDialogCtaWithListener(exitScreen.getContinueCTA(), ((OrionReviewDetailsDialogStates.CloseConfirmation) dialogState).getRightButtonListener())), ((OrionReviewDetailsDialogStates.CloseConfirmation) dialogState).getDismissListener(), ((OrionReviewDetailsDialogStates.CloseConfirmation) dialogState).getBackButtonListener()));
            }
            if (!(dialogState instanceof OrionReviewDetailsDialogStates.OfferExpired)) {
                throw new NoWhenBranchMatchedException();
            }
            OrionDialogWithSingleOptionContent expired = ((OrionReviewDetailsDialogStates.OfferExpired) dialogState).getScreenContent().getDialogs().getExpired();
            return new Result.Success(new ReviewDetailsDialogState.OfferExpiredDialog(new ExperienceExpiredModel(expired.getTitle(), expired.getDescription(), expired.getCta(), new ShowDialog(true), false, false, (Function0) null, ((OrionReviewDetailsDialogStates.OfferExpired) dialogState).getButtonListener(), (Function0) null, 368, (DefaultConstructorMarker) null), ((OrionReviewDetailsDialogStates.OfferExpired) dialogState).getDismissListener(), ((OrionReviewDetailsDialogStates.OfferExpired) dialogState).getBackButtonListener()));
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
