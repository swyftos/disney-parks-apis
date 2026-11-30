package com.disney.wdpro.opp.dine.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.g0;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.animations.MobileOrderProgressBar;
import com.disney.wdpro.opp.dine.animations.MobileOrderStatusIllustration;
import com.disney.wdpro.opp.dine.animations.OrderDetailAnimationConstantsKt;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.mvvm.my_orders.presentation.model.OrderArrivalWindowModel;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 U2\u00020\u0001:\u0003STUB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010)\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020*J\u0006\u0010/\u001a\u00020*J\u000e\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020!J\b\u00102\u001a\u00020*H\u0002J\b\u00103\u001a\u00020*H\u0002J\b\u00104\u001a\u00020*H\u0002J\u0010\u00105\u001a\u00020*2\u0006\u00106\u001a\u00020\u0016H\u0002J\u0010\u00107\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u00108\u001a\u0002092\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010:\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010;\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0002J\u000e\u0010<\u001a\u00020*2\u0006\u0010=\u001a\u00020-J\b\u0010>\u001a\u00020*H\u0002J\b\u0010?\u001a\u00020*H\u0002J\u0016\u0010@\u001a\u00020*2\u0006\u0010A\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001aJ\u0006\u0010C\u001a\u00020*J\u0016\u0010C\u001a\u00020*2\u0006\u0010A\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001aJ\u0006\u0010D\u001a\u00020*J\u0016\u0010D\u001a\u00020*2\u0006\u0010A\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u001aJ\u0018\u0010E\u001a\u00020*2\u0006\u0010,\u001a\u00020-2\u0006\u0010F\u001a\u00020!H\u0002J\u001c\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0H2\u0006\u0010,\u001a\u00020-H\u0002J\u0006\u0010I\u001a\u00020*J\b\u0010J\u001a\u00020*H\u0002J\u0010\u0010K\u001a\u00020*2\u0006\u0010,\u001a\u00020-H\u0002J'\u0010L\u001a\u00020\u001a2\u0006\u0010M\u001a\u00020\u00162\b\u0010N\u001a\u0004\u0018\u00010\u00162\u0006\u0010O\u001a\u000209H\u0002¢\u0006\u0002\u0010PJ\u001f\u0010Q\u001a\u00020\u001a2\u0006\u0010M\u001a\u00020\u00162\b\u0010N\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0002\u0010RR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "orderStatusTitleTextView", "Landroid/widget/TextView;", "orderStatusSubtitleTextView", "arriveBeforeTextView", "arrivalWindowStatusTextView", "orderDetailStatusLottieView", "Lcom/disney/wdpro/opp/dine/animations/MobileOrderStatusIllustration;", "wasabiStaticIllustrationView", "Landroid/widget/ImageView;", "illustrationContainer", "Landroid/view/View;", "statusProgressBar", "Lcom/disney/wdpro/opp/dine/animations/MobileOrderProgressBar;", "xLargeMargin", OppStringUtils.EMPTY_STRING, "wasabiErrorIllustrationTopPadding", "wasabiErrorBodyBottomPadding", "arrivalWindowStatusFormat", OppStringUtils.EMPTY_STRING, "arrivalWindowStatusAccessibilityFormat", "statusStepsFormat", "accessibilityTime", "listener", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$Actions;", "isInReadyForPickupState", OppStringUtils.EMPTY_STRING, "vibrator", "Landroid/os/Vibrator;", "pickupDetails", "orderNumberView", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailPickUpInfoSingleView;", "pickupLocationView", "imperativeErrorIllustrationActive", "setListener", OppStringUtils.EMPTY_STRING, "setOrUpdateModel", "model", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$Model;", "showFoodPodErrorIllustration", "clearFoodPodStaticIllustration", "setFoodPodInlineErrorBodySpacing", "reserveSpaceForCta", "restoreSubtitleBottomMarginAfterInlineError", "applyWasabiErrorIllustrationTopPadding", "clearWasabiErrorIllustrationTopPadding", "dismissImperativeErrorIllustrationForTerminalState", "orderState", "applyOrderStatusIllustration", "resolveStaticIllustration", "Lcom/disney/wdpro/opp/dine/ui/widget/WasabiStaticIllustration;", "applyDefaultOrderStatusIllustration", "setArrivalWindowOrderState", "setAccessibilityBasedOnState", "recyclerModel", "setTitleMargin", "setSubtitleMargin", "fadeTextToWhite", "title", "subtitle", "setTextToWhite", "setTextToDefault", "transitionStatusText", "showTransition", "getTitleAndSubtitleText", "Lkotlin/Pair;", "displayPickUpDetails", "hidePickUpDetails", "initPickUpDetailsViews", "getIllustrationContentDescription", "state", "arrivalWindowState", "wasabiStaticIllustration", "(ILjava/lang/Integer;Lcom/disney/wdpro/opp/dine/ui/widget/WasabiStaticIllustration;)Ljava/lang/String;", "getLottieAnimationContentDescription", "(ILjava/lang/Integer;)Ljava/lang/String;", "Model", "Actions", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderDetailStatusView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderDetailStatusView.kt\ncom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,678:1\n81#2:679\n*S KotlinDebug\n*F\n+ 1 OrderDetailStatusView.kt\ncom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView\n*L\n552#1:679\n*E\n"})
public final class OrderDetailStatusView extends LinearLayout {
    private static final int ONE = 1;
    private static final float PICKUP_DETAILS_CONTENT_MULTIPLE_LINES_TEXT_SIZE = 18.0f;
    private static final float PICKUP_DETAILS_HEADER_MULTIPLE_LINES_TEXT_SIZE = 14.0f;
    private static final int THREE = 3;
    private static final int TWO = 2;

    @Nullable
    private String accessibilityTime;

    @NotNull
    private final String arrivalWindowStatusAccessibilityFormat;

    @NotNull
    private final String arrivalWindowStatusFormat;

    @NotNull
    private final TextView arrivalWindowStatusTextView;

    @NotNull
    private final TextView arriveBeforeTextView;

    @NotNull
    private final View illustrationContainer;
    private boolean imperativeErrorIllustrationActive;
    private boolean isInReadyForPickupState;

    @Nullable
    private Actions listener;

    @NotNull
    private final MobileOrderStatusIllustration orderDetailStatusLottieView;

    @Nullable
    private OrderDetailPickUpInfoSingleView orderNumberView;

    @NotNull
    private final TextView orderStatusSubtitleTextView;

    @NotNull
    private final TextView orderStatusTitleTextView;

    @Nullable
    private View pickupDetails;

    @Nullable
    private OrderDetailPickUpInfoSingleView pickupLocationView;

    @NotNull
    private final MobileOrderProgressBar statusProgressBar;

    @NotNull
    private final String statusStepsFormat;

    @Nullable
    private Vibrator vibrator;
    private final int wasabiErrorBodyBottomPadding;
    private final int wasabiErrorIllustrationTopPadding;

    @NotNull
    private final ImageView wasabiStaticIllustrationView;
    private final int xLargeMargin;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\b\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$Actions;", OppStringUtils.EMPTY_STRING, "onReadyForPickupWithoutTransition", OppStringUtils.EMPTY_STRING, "onTransitionToReadyState", "title", OppStringUtils.EMPTY_STRING, "subtitle", "onTransitionFromReadyState", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Actions {
        void onReadyForPickupWithoutTransition();

        void onTransitionFromReadyState();

        void onTransitionToReadyState(@NotNull String title, @NotNull String subtitle);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001By\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0006\u0010*\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$Model;", OppStringUtils.EMPTY_STRING, "orderState", OppStringUtils.EMPTY_STRING, "orderTitle", OppStringUtils.EMPTY_STRING, "orderId", "orderStatusText", "animateProgressBar", OppStringUtils.EMPTY_STRING, "mealPeriodEndTime", "orderArrivalWindowModel", "Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;", "callToActionText", "orderNumber", "pickUpLocation", "copyModel", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailsStatusCopyModel;", "showProgressBar", "wasabiStaticIllustration", "Lcom/disney/wdpro/opp/dine/ui/widget/WasabiStaticIllustration;", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailsStatusCopyModel;ZLcom/disney/wdpro/opp/dine/ui/widget/WasabiStaticIllustration;)V", "getOrderState", "()I", "getOrderTitle", "()Ljava/lang/String;", "getOrderId", "getOrderStatusText", "getAnimateProgressBar", "()Z", "getMealPeriodEndTime", "getOrderArrivalWindowModel", "()Lcom/disney/wdpro/opp/dine/mvvm/my_orders/presentation/model/OrderArrivalWindowModel;", "getCallToActionText", "getOrderNumber", "getPickUpLocation", "getCopyModel", "()Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailsStatusCopyModel;", "getShowProgressBar", "getWasabiStaticIllustration", "()Lcom/disney/wdpro/opp/dine/ui/widget/WasabiStaticIllustration;", "isArrivalTimeWindowsEnabled", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model {
        public static final int $stable = 0;
        private final boolean animateProgressBar;

        @NotNull
        private final String callToActionText;

        @NotNull
        private final OrderDetailsStatusCopyModel copyModel;

        @NotNull
        private final String mealPeriodEndTime;

        @Nullable
        private final OrderArrivalWindowModel orderArrivalWindowModel;

        @NotNull
        private final String orderId;

        @NotNull
        private final String orderNumber;
        private final int orderState;

        @NotNull
        private final String orderStatusText;

        @NotNull
        private final String orderTitle;

        @Nullable
        private final String pickUpLocation;
        private final boolean showProgressBar;

        @NotNull
        private final WasabiStaticIllustration wasabiStaticIllustration;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Model(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, @Nullable OrderArrivalWindowModel orderArrivalWindowModel, @NotNull String str5, @NotNull String str6, @Nullable String str7, @NotNull OrderDetailsStatusCopyModel orderDetailsStatusCopyModel) {
            this(i, str, str2, str3, z, str4, orderArrivalWindowModel, str5, str6, str7, orderDetailsStatusCopyModel, false, null, 6144, null);
            Intrinsics.checkNotNullParameter(str, "orderTitle");
            Intrinsics.checkNotNullParameter(str2, "orderId");
            Intrinsics.checkNotNullParameter(str3, "orderStatusText");
            Intrinsics.checkNotNullParameter(str4, "mealPeriodEndTime");
            Intrinsics.checkNotNullParameter(str5, "callToActionText");
            Intrinsics.checkNotNullParameter(str6, "orderNumber");
            Intrinsics.checkNotNullParameter(orderDetailsStatusCopyModel, "copyModel");
        }

        public final boolean getAnimateProgressBar() {
            return this.animateProgressBar;
        }

        @NotNull
        public final String getCallToActionText() {
            return this.callToActionText;
        }

        @NotNull
        public final OrderDetailsStatusCopyModel getCopyModel() {
            return this.copyModel;
        }

        @NotNull
        public final String getMealPeriodEndTime() {
            return this.mealPeriodEndTime;
        }

        @Nullable
        public final OrderArrivalWindowModel getOrderArrivalWindowModel() {
            return this.orderArrivalWindowModel;
        }

        @NotNull
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final String getOrderNumber() {
            return this.orderNumber;
        }

        public final int getOrderState() {
            return this.orderState;
        }

        @NotNull
        public final String getOrderStatusText() {
            return this.orderStatusText;
        }

        @NotNull
        public final String getOrderTitle() {
            return this.orderTitle;
        }

        @Nullable
        public final String getPickUpLocation() {
            return this.pickUpLocation;
        }

        public final boolean getShowProgressBar() {
            return this.showProgressBar;
        }

        @NotNull
        public final WasabiStaticIllustration getWasabiStaticIllustration() {
            return this.wasabiStaticIllustration;
        }

        public final boolean isArrivalTimeWindowsEnabled() {
            return this.orderArrivalWindowModel != null;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Model(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, @Nullable OrderArrivalWindowModel orderArrivalWindowModel, @NotNull String str5, @NotNull String str6, @Nullable String str7, @NotNull OrderDetailsStatusCopyModel orderDetailsStatusCopyModel, boolean z2) {
            this(i, str, str2, str3, z, str4, orderArrivalWindowModel, str5, str6, str7, orderDetailsStatusCopyModel, z2, null, 4096, null);
            Intrinsics.checkNotNullParameter(str, "orderTitle");
            Intrinsics.checkNotNullParameter(str2, "orderId");
            Intrinsics.checkNotNullParameter(str3, "orderStatusText");
            Intrinsics.checkNotNullParameter(str4, "mealPeriodEndTime");
            Intrinsics.checkNotNullParameter(str5, "callToActionText");
            Intrinsics.checkNotNullParameter(str6, "orderNumber");
            Intrinsics.checkNotNullParameter(orderDetailsStatusCopyModel, "copyModel");
        }

        @JvmOverloads
        public Model(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, @Nullable OrderArrivalWindowModel orderArrivalWindowModel, @NotNull String str5, @NotNull String str6, @Nullable String str7, @NotNull OrderDetailsStatusCopyModel orderDetailsStatusCopyModel, boolean z2, @NotNull WasabiStaticIllustration wasabiStaticIllustration) {
            Intrinsics.checkNotNullParameter(str, "orderTitle");
            Intrinsics.checkNotNullParameter(str2, "orderId");
            Intrinsics.checkNotNullParameter(str3, "orderStatusText");
            Intrinsics.checkNotNullParameter(str4, "mealPeriodEndTime");
            Intrinsics.checkNotNullParameter(str5, "callToActionText");
            Intrinsics.checkNotNullParameter(str6, "orderNumber");
            Intrinsics.checkNotNullParameter(orderDetailsStatusCopyModel, "copyModel");
            Intrinsics.checkNotNullParameter(wasabiStaticIllustration, "wasabiStaticIllustration");
            this.orderState = i;
            this.orderTitle = str;
            this.orderId = str2;
            this.orderStatusText = str3;
            this.animateProgressBar = z;
            this.mealPeriodEndTime = str4;
            this.orderArrivalWindowModel = orderArrivalWindowModel;
            this.callToActionText = str5;
            this.orderNumber = str6;
            this.pickUpLocation = str7;
            this.copyModel = orderDetailsStatusCopyModel;
            this.showProgressBar = z2;
            this.wasabiStaticIllustration = wasabiStaticIllustration;
        }

        public /* synthetic */ Model(int i, String str, String str2, String str3, boolean z, String str4, OrderArrivalWindowModel orderArrivalWindowModel, String str5, String str6, String str7, OrderDetailsStatusCopyModel orderDetailsStatusCopyModel, boolean z2, WasabiStaticIllustration wasabiStaticIllustration, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, str2, str3, z, str4, orderArrivalWindowModel, str5, str6, str7, orderDetailsStatusCopyModel, (i2 & 2048) != 0 ? true : z2, (i2 & 4096) != 0 ? WasabiStaticIllustration.NONE : wasabiStaticIllustration);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WasabiStaticIllustration.values().length];
            try {
                iArr[WasabiStaticIllustration.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WasabiStaticIllustration.FULFILLED_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WasabiStaticIllustration.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.ui.widget.OrderDetailStatusView$transitionStatusText$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$transitionStatusText$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", OppStringUtils.EMPTY_STRING, "animation", "Landroid/animation/Animator;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 extends AnimatorListenerAdapter {
        final /* synthetic */ String $titleText;

        AnonymousClass1(String str) {
            this.$titleText = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onAnimationEnd$lambda$0(OrderDetailStatusView orderDetailStatusView) {
            AnimUtils.fadeInAnimator(orderDetailStatusView.orderStatusTitleTextView).start();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            OrderDetailStatusView.this.orderStatusTitleTextView.setText(this.$titleText);
            TextView textView = OrderDetailStatusView.this.orderStatusTitleTextView;
            final OrderDetailStatusView orderDetailStatusView = OrderDetailStatusView.this;
            textView.postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.ui.widget.l
                @Override // java.lang.Runnable
                public final void run() {
                    OrderDetailStatusView.AnonymousClass1.onAnimationEnd$lambda$0(orderDetailStatusView);
                }
            }, 30L);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.ui.widget.OrderDetailStatusView$transitionStatusText$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$transitionStatusText$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", OppStringUtils.EMPTY_STRING, "animation", "Landroid/animation/Animator;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass2 extends AnimatorListenerAdapter {
        final /* synthetic */ String $subtitleText;

        AnonymousClass2(String str) {
            this.$subtitleText = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onAnimationEnd$lambda$0(OrderDetailStatusView orderDetailStatusView) {
            AnimUtils.fadeInAnimator(orderDetailStatusView.orderStatusSubtitleTextView).start();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            OrderDetailStatusView.this.orderStatusSubtitleTextView.setText(this.$subtitleText);
            TextView textView = OrderDetailStatusView.this.orderStatusSubtitleTextView;
            final OrderDetailStatusView orderDetailStatusView = OrderDetailStatusView.this;
            textView.postDelayed(new Runnable() { // from class: com.disney.wdpro.opp.dine.ui.widget.m
                @Override // java.lang.Runnable
                public final void run() {
                    OrderDetailStatusView.AnonymousClass2.onAnimationEnd$lambda$0(orderDetailStatusView);
                }
            }, 30L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailStatusView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        View.inflate(context, R.layout.opp_dine_order_detail_status_view, this);
        Resources resources = context.getResources();
        this.xLargeMargin = resources.getDimensionPixelOffset(R.dimen.margin_xlarge);
        this.wasabiErrorIllustrationTopPadding = resources.getDimensionPixelSize(R.dimen.opp_dine_wasabi_error_illustration_top_padding);
        this.wasabiErrorBodyBottomPadding = resources.getDimensionPixelSize(R.dimen.opp_dine_wasabi_error_body_bottom_padding);
        MobileOrderStatusIllustration mobileOrderStatusIllustrationFindViewById = findViewById(R.id.opp_dine_order_status_lottie_animation);
        Intrinsics.checkNotNullExpressionValue(mobileOrderStatusIllustrationFindViewById, "findViewById(...)");
        this.orderDetailStatusLottieView = mobileOrderStatusIllustrationFindViewById;
        View viewFindViewById = findViewById(R.id.opp_dine_wasabi_static_illustration);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.wasabiStaticIllustrationView = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.opp_dine_order_status_illustration_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.illustrationContainer = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.opp_dine_order_status_title_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.orderStatusTitleTextView = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.opp_dine_order_status_text_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.orderStatusSubtitleTextView = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.opp_dine_order_arrive_before);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.arriveBeforeTextView = (TextView) viewFindViewById5;
        MobileOrderProgressBar mobileOrderProgressBarFindViewById = findViewById(R.id.opp_dine_order_status_progress_bar);
        Intrinsics.checkNotNullExpressionValue(mobileOrderProgressBarFindViewById, "findViewById(...)");
        this.statusProgressBar = mobileOrderProgressBarFindViewById;
        View viewFindViewById6 = findViewById(R.id.opp_dine_arrival_window_order_status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.arrivalWindowStatusTextView = (TextView) viewFindViewById6;
        String string = resources.getString(R.string.opp_dine_order_detail_arrival_window_status_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.arrivalWindowStatusFormat = string;
        String string2 = resources.getString(R.string.opp_dine_order_detail_arrival_window_status_accessibility_format);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.arrivalWindowStatusAccessibilityFormat = string2;
        String string3 = resources.getString(R.string.opp_dine_order_detail_steps);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.statusStepsFormat = string3;
        this.vibrator = (Vibrator) context.getSystemService("vibrator");
    }

    private final void applyDefaultOrderStatusIllustration(final Model model) {
        if (!model.getShowProgressBar()) {
            this.statusProgressBar.hide();
            this.orderDetailStatusLottieView.start(model);
            return;
        }
        if (model.getOrderState() == 2 && model.getAnimateProgressBar()) {
            this.statusProgressBar.animate(model.getOrderState());
            this.orderDetailStatusLottieView.transitionToPreparing();
        } else if (model.getOrderState() != 3 || !model.getAnimateProgressBar()) {
            this.orderDetailStatusLottieView.start(model);
            this.statusProgressBar.setToState(model.getOrderState(), model.getOrderArrivalWindowModel());
        } else {
            final Actions actions = this.listener;
            if (actions != null) {
                this.orderDetailStatusLottieView.transitionToReady(new Function0() { // from class: com.disney.wdpro.opp.dine.ui.widget.k
                    public final Object invoke() {
                        return OrderDetailStatusView.applyDefaultOrderStatusIllustration$lambda$0$0(actions, model, this);
                    }
                });
            }
            ViewExtensionKt.performOrderIsReadyVibration(this.orderDetailStatusLottieView, this.vibrator);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit applyDefaultOrderStatusIllustration$lambda$0$0(Actions actions, Model model, OrderDetailStatusView orderDetailStatusView) {
        actions.onTransitionToReadyState(model.getOrderTitle(), model.getOrderStatusText());
        orderDetailStatusView.statusProgressBar.animate(model.getOrderState());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void applyOrderStatusIllustration(Model model) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[resolveStaticIllustration(model).ordinal()];
        if (i == 1) {
            this.statusProgressBar.hide();
            this.orderDetailStatusLottieView.hide();
            this.wasabiStaticIllustrationView.setImageResource(R.drawable.mobileorder_wasabi_error);
            this.wasabiStaticIllustrationView.setContentDescription(getContext().getString(R.string.wasabi_food_pod_error_illustration_a11y));
            applyWasabiErrorIllustrationTopPadding();
            ViewExtKt.j(this.wasabiStaticIllustrationView);
            return;
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            clearWasabiErrorIllustrationTopPadding();
            ViewExtKt.i(this.wasabiStaticIllustrationView);
            applyDefaultOrderStatusIllustration(model);
            return;
        }
        this.imperativeErrorIllustrationActive = false;
        clearWasabiErrorIllustrationTopPadding();
        this.statusProgressBar.hide();
        this.orderDetailStatusLottieView.hide();
        this.wasabiStaticIllustrationView.setImageResource(R.drawable.mobileorder_wasabi_success);
        this.wasabiStaticIllustrationView.setContentDescription(getContext().getString(R.string.wasabi_food_pod_success_illustration_a11y));
        ViewExtKt.j(this.wasabiStaticIllustrationView);
    }

    private final void applyWasabiErrorIllustrationTopPadding() {
        View view = this.illustrationContainer;
        view.setPadding(view.getPaddingLeft(), this.wasabiErrorIllustrationTopPadding, this.illustrationContainer.getPaddingRight(), this.illustrationContainer.getPaddingBottom());
    }

    private final void clearWasabiErrorIllustrationTopPadding() {
        View view = this.illustrationContainer;
        view.setPadding(view.getPaddingLeft(), 0, this.illustrationContainer.getPaddingRight(), this.illustrationContainer.getPaddingBottom());
    }

    private final void dismissImperativeErrorIllustrationForTerminalState(int orderState) {
        if (this.imperativeErrorIllustrationActive) {
            if (orderState == 4 || orderState == 6 || orderState == 7 || orderState == 8) {
                clearFoodPodStaticIllustration();
            }
        }
    }

    private final String getIllustrationContentDescription(int state, Integer arrivalWindowState, WasabiStaticIllustration wasabiStaticIllustration) {
        if (this.imperativeErrorIllustrationActive || wasabiStaticIllustration == WasabiStaticIllustration.ERROR) {
            String string = getContext().getString(R.string.wasabi_food_pod_error_illustration_a11y);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (wasabiStaticIllustration != WasabiStaticIllustration.FULFILLED_SUCCESS) {
            return getLottieAnimationContentDescription(state, arrivalWindowState);
        }
        String string2 = getContext().getString(R.string.wasabi_food_pod_success_illustration_a11y);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    private final String getLottieAnimationContentDescription(int state, Integer arrivalWindowState) {
        Resources resources = getContext().getResources();
        if (state != 1) {
            if (state == 2) {
                String string = resources.getString(R.string.opp_dine_order_detail_lottie_animation_being_prepared);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            if (state != 3) {
                return OppStringUtils.EMPTY_STRING;
            }
            String string2 = resources.getString(R.string.opp_dine_order_detail_lottie_animation_ready_for_pickup);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (arrivalWindowState != null && arrivalWindowState.intValue() == 1) {
            String string3 = resources.getString(R.string.opp_dine_order_detail_lottie_animation_placed_active);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (arrivalWindowState == null || arrivalWindowState.intValue() != 0) {
            return OppStringUtils.EMPTY_STRING;
        }
        String string4 = resources.getString(R.string.opp_dine_order_detail_lottie_animation_placed_inactive);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    private final Pair<String, String> getTitleAndSubtitleText(Model model) {
        OrderDetailsStatusCopyModel copyModel = model.getCopyModel();
        String orderTitle = model.getOrderTitle();
        String orderStatusText = model.getOrderStatusText();
        if (model.isArrivalTimeWindowsEnabled() && model.getOrderState() == 1) {
            OrderArrivalWindowModel orderArrivalWindowModel = model.getOrderArrivalWindowModel();
            Integer numValueOf = orderArrivalWindowModel != null ? Integer.valueOf(orderArrivalWindowModel.getArrivalWindowState()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                orderTitle = copyModel.getArriveMessageInactiveTitle();
                orderStatusText = copyModel.getArriveMessageInactiveSubtitle();
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                orderTitle = copyModel.getArrivalWindowExpiredTitle();
                orderStatusText = copyModel.getArrivalWindowExpiredSubtitle();
            }
        }
        return TuplesKt.to(orderTitle, orderStatusText);
    }

    private final void hidePickUpDetails() {
        ViewExtKt.i(this.pickupDetails);
        ViewExtKt.i(this.orderNumberView);
    }

    private final void initPickUpDetailsViews(Model model) {
        OrderDetailsStatusCopyModel copyModel = model.getCopyModel();
        String pickUpLocation = model.getPickUpLocation();
        if (pickUpLocation == null || pickUpLocation.length() == 0) {
            OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleView = (OrderDetailPickUpInfoSingleView) findViewById(R.id.opp_dine_order_status_pick_up_details_order_number);
            this.orderNumberView = orderDetailPickUpInfoSingleView;
            if (orderDetailPickUpInfoSingleView != null) {
                orderDetailPickUpInfoSingleView.setHeaderText(copyModel.getLabelOrderNumber());
            }
            OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleView2 = this.orderNumberView;
            if (orderDetailPickUpInfoSingleView2 != null) {
                orderDetailPickUpInfoSingleView2.setContentText(model.getOrderNumber());
            }
        } else {
            View viewFindViewById = findViewById(R.id.opp_dine_order_status_pick_up_details_with_location);
            this.pickupDetails = viewFindViewById;
            this.pickupLocationView = viewFindViewById != null ? (OrderDetailPickUpInfoSingleView) viewFindViewById.findViewById(R.id.opp_dine_pick_up_detail_location) : null;
            OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleView3 = viewFindViewById != null ? (OrderDetailPickUpInfoSingleView) viewFindViewById.findViewById(R.id.opp_dine_pick_up_detail_order_number) : null;
            this.orderNumberView = orderDetailPickUpInfoSingleView3;
            if (orderDetailPickUpInfoSingleView3 != null) {
                orderDetailPickUpInfoSingleView3.setHeaderText(copyModel.getLabelOrderNumber());
            }
            OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleView4 = this.orderNumberView;
            if (orderDetailPickUpInfoSingleView4 != null) {
                orderDetailPickUpInfoSingleView4.setContentText(model.getOrderNumber());
            }
            OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleView5 = this.pickupLocationView;
            if (orderDetailPickUpInfoSingleView5 != null) {
                orderDetailPickUpInfoSingleView5.setHeaderText(copyModel.getLabelPickupLocation());
            }
            OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleView6 = this.pickupLocationView;
            if (orderDetailPickUpInfoSingleView6 != null) {
                orderDetailPickUpInfoSingleView6.setContentText(model.getPickUpLocation());
            }
        }
        if (model.getAnimateProgressBar()) {
            return;
        }
        displayPickUpDetails();
    }

    private final WasabiStaticIllustration resolveStaticIllustration(Model model) {
        return this.imperativeErrorIllustrationActive ? WasabiStaticIllustration.ERROR : model.getWasabiStaticIllustration();
    }

    private final void restoreSubtitleBottomMarginAfterInlineError() {
        setSubtitleMargin();
    }

    private final void setArrivalWindowOrderState(Model model) {
        if (!model.isArrivalTimeWindowsEnabled()) {
            ViewExtKt.i(this.arrivalWindowStatusTextView);
            String mealPeriodEndTime = model.getMealPeriodEndTime();
            if (mealPeriodEndTime.length() > 0) {
                ViewExtKt.j(this.arriveBeforeTextView);
                this.arriveBeforeTextView.setText((CharSequence) model.getCopyModel().getPleaseArriveBefore().invoke(mealPeriodEndTime));
                this.accessibilityTime = (String) model.getCopyModel().getPleaseArriveBefore().invoke(mealPeriodEndTime);
                return;
            }
            return;
        }
        OrderArrivalWindowModel orderArrivalWindowModel = model.getOrderArrivalWindowModel();
        if (orderArrivalWindowModel != null) {
            int arrivalWindowState = orderArrivalWindowModel.getArrivalWindowState();
            if (arrivalWindowState == 0) {
                ViewExtKt.i(this.arriveBeforeTextView);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.getDefault(), this.arrivalWindowStatusFormat, Arrays.copyOf(new Object[]{orderArrivalWindowModel.getStartTime(), orderArrivalWindowModel.getEndTime()}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                TextView textView = this.arrivalWindowStatusTextView;
                textView.setText(str);
                ViewExtKt.j(textView);
                String str2 = String.format(Locale.getDefault(), this.arrivalWindowStatusAccessibilityFormat, Arrays.copyOf(new Object[]{orderArrivalWindowModel.getStartTime(), orderArrivalWindowModel.getEndTime()}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                this.accessibilityTime = str2;
                return;
            }
            if (arrivalWindowState != 1) {
                if (arrivalWindowState != 2) {
                    return;
                }
                ViewExtKt.i(this.arriveBeforeTextView);
                setTitleMargin();
                return;
            }
            if (!model.getShowProgressBar()) {
                ViewExtKt.i(this.arriveBeforeTextView);
                return;
            }
            String str3 = (String) model.getCopyModel().getPleaseArriveBefore().invoke(orderArrivalWindowModel.getEndTime());
            TextView textView2 = this.arriveBeforeTextView;
            textView2.setText(str3);
            ViewExtKt.j(textView2);
            this.accessibilityTime = str3;
        }
    }

    private final void setSubtitleMargin() {
        ViewGroup.LayoutParams layoutParams = this.orderStatusSubtitleTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = this.xLargeMargin;
        TextView textView = this.orderStatusSubtitleTextView;
        textView.setLayoutParams(marginLayoutParams);
        textView.invalidate();
    }

    private final void setTitleMargin() {
        ViewGroup.LayoutParams layoutParams = this.orderStatusTitleTextView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = this.xLargeMargin;
        TextView textView = this.orderStatusTitleTextView;
        textView.setLayoutParams(marginLayoutParams);
        textView.invalidate();
    }

    private final void transitionStatusText(Model model, boolean showTransition) {
        Pair<String, String> titleAndSubtitleText = getTitleAndSubtitleText(model);
        String str = (String) titleAndSubtitleText.component1();
        String str2 = (String) titleAndSubtitleText.component2();
        if (showTransition) {
            AnimUtils.fadeOutAnimator(this.orderStatusTitleTextView, new AnonymousClass1(str)).start();
            AnimUtils.fadeOutAnimator(this.orderStatusSubtitleTextView, new AnonymousClass2(str2)).start();
        } else {
            this.orderStatusTitleTextView.setText(str);
            this.orderStatusSubtitleTextView.setText(str2);
        }
    }

    public final void clearFoodPodStaticIllustration() {
        this.imperativeErrorIllustrationActive = false;
        clearWasabiErrorIllustrationTopPadding();
        restoreSubtitleBottomMarginAfterInlineError();
        ViewExtKt.i(this.wasabiStaticIllustrationView);
    }

    public final void displayPickUpDetails() {
        final ConstraintLayout constraintLayout = this.pickupLocationView;
        if (constraintLayout != null) {
            g0.a(constraintLayout, new Runnable() { // from class: com.disney.wdpro.opp.dine.ui.widget.OrderDetailStatusView$displayPickUpDetails$$inlined$doOnPreDraw$1
                @Override // java.lang.Runnable
                public final void run() {
                    ConstraintLayout constraintLayout2 = this.pickupLocationView;
                    TextView textView = constraintLayout2 != null ? (TextView) constraintLayout2.findViewById(R.id.opp_dine_pick_up_detail_content) : null;
                    if ((textView != null ? textView.getLineCount() : 0) > 1) {
                        OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleView = this.pickupLocationView;
                        if (orderDetailPickUpInfoSingleView != null) {
                            orderDetailPickUpInfoSingleView.setContentSize(18.0f);
                        }
                        OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleView2 = this.pickupLocationView;
                        if (orderDetailPickUpInfoSingleView2 != null) {
                            orderDetailPickUpInfoSingleView2.setHeaderSize(14.0f);
                        }
                        OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleView3 = this.orderNumberView;
                        if (orderDetailPickUpInfoSingleView3 != null) {
                            orderDetailPickUpInfoSingleView3.setHeaderSize(14.0f);
                        }
                    }
                }
            });
        }
        ViewExtKt.j(this.pickupDetails);
        ViewExtKt.j(this.orderNumberView);
    }

    public final void fadeTextToWhite(@NotNull String title, @NotNull String subtitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        int color = androidx.core.content.a.getColor(this.orderStatusTitleTextView.getContext(), R.color.white);
        int color2 = androidx.core.content.a.getColor(this.orderStatusSubtitleTextView.getContext(), R.color.opp_dine_order_detail_subtitle_white);
        OrderDetailAnimationConstantsKt.readyForPickupTransitionFade(this.orderStatusTitleTextView, title, Integer.valueOf(color));
        OrderDetailAnimationConstantsKt.readyForPickupTransitionFade(this.orderStatusSubtitleTextView, subtitle, Integer.valueOf(color2));
        OrderDetailAnimationConstantsKt.readyForPickupTransitionFade(this.arriveBeforeTextView, (String) null, Integer.valueOf(color2));
    }

    public final void setAccessibilityBasedOnState(@NotNull Model recyclerModel) {
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        OrderDetailsStatusCopyModel copyModel = recyclerModel.getCopyModel();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        String orderTitle = recyclerModel.getOrderTitle();
        String orderStatusText = recyclerModel.getOrderStatusText();
        int orderState = recyclerModel.getOrderState();
        OrderArrivalWindowModel orderArrivalWindowModel = recyclerModel.getOrderArrivalWindowModel();
        String illustrationContentDescription = getIllustrationContentDescription(orderState, orderArrivalWindowModel != null ? Integer.valueOf(orderArrivalWindowModel.getArrivalWindowState()) : null, recyclerModel.getWasabiStaticIllustration());
        int orderState2 = recyclerModel.getOrderState();
        if (orderState2 == 1) {
            OrderArrivalWindowModel orderArrivalWindowModel2 = recyclerModel.getOrderArrivalWindowModel();
            if (orderArrivalWindowModel2 == null) {
                dVar.f(orderTitle).m(orderStatusText).m(this.accessibilityTime);
                if (recyclerModel.getShowProgressBar()) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format(this.statusStepsFormat, Arrays.copyOf(new Object[]{1}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    dVar.m(str);
                }
            } else if (orderArrivalWindowModel2.isActive()) {
                dVar.f(illustrationContentDescription).m(orderTitle).m(orderStatusText).m(this.accessibilityTime);
                if (recyclerModel.getShowProgressBar()) {
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    String str2 = String.format(this.statusStepsFormat, Arrays.copyOf(new Object[]{1}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    dVar.m(str2);
                }
            } else if (orderArrivalWindowModel2.isInactive()) {
                dVar.f(illustrationContentDescription).m(copyModel.getArriveMessageInactiveTitle()).m(this.accessibilityTime).m(copyModel.getArriveMessageInactiveSubtitle());
            } else {
                dVar.f(copyModel.getArrivalWindowExpiredTitle()).m(this.accessibilityTime).m(copyModel.getArrivalWindowExpiredSubtitle());
            }
        } else if (orderState2 == 2) {
            dVar.f(illustrationContentDescription).m(orderTitle).m(orderStatusText);
            if (recyclerModel.getShowProgressBar()) {
                StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                String str3 = String.format(this.statusStepsFormat, Arrays.copyOf(new Object[]{2}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                dVar.m(str3);
            }
        } else if (orderState2 == 3) {
            dVar.f(illustrationContentDescription).m(orderTitle).m(orderStatusText);
            if (recyclerModel.getShowProgressBar()) {
                StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
                String str4 = String.format(this.statusStepsFormat, Arrays.copyOf(new Object[]{3}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                dVar.m(str4);
            }
        } else if (orderState2 != 4) {
            if (this.imperativeErrorIllustrationActive) {
                dVar.f(illustrationContentDescription).m(orderTitle).m(orderStatusText);
            }
        } else if (illustrationContentDescription.length() > 0) {
            dVar.f(illustrationContentDescription).m(orderTitle).m(orderStatusText);
        } else {
            dVar.f(orderTitle).m(orderStatusText);
        }
        setContentDescription(dVar.p());
    }

    public final void setFoodPodInlineErrorBodySpacing(boolean reserveSpaceForCta) {
        if (this.imperativeErrorIllustrationActive) {
            ViewGroup.LayoutParams layoutParams = this.orderStatusSubtitleTextView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = reserveSpaceForCta ? 0 : this.wasabiErrorBodyBottomPadding;
            this.orderStatusSubtitleTextView.setLayoutParams(marginLayoutParams);
        }
    }

    public final void setListener(@NotNull Actions listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setOrUpdateModel(@NotNull Model model) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(model, "model");
        dismissImperativeErrorIllustrationForTerminalState(model.getOrderState());
        if (model.getOrderState() != 3) {
            hidePickUpDetails();
            if (this.isInReadyForPickupState) {
                this.isInReadyForPickupState = false;
                Actions actions = this.listener;
                if (actions != null) {
                    actions.onTransitionFromReadyState();
                }
                transitionStatusText(model, false);
            } else {
                transitionStatusText(model, model.getAnimateProgressBar());
            }
        }
        ViewExtKt.i(this.arriveBeforeTextView);
        applyOrderStatusIllustration(model);
        ViewExtKt.i(this.arrivalWindowStatusTextView);
        int orderState = model.getOrderState();
        if (orderState == 1) {
            setArrivalWindowOrderState(model);
            return;
        }
        if (orderState == 2) {
            ViewExtKt.i(this.arriveBeforeTextView);
            setSubtitleMargin();
            return;
        }
        if (orderState != 3) {
            setTitleMargin();
            setSubtitleMargin();
            return;
        }
        initPickUpDetailsViews(model);
        this.isInReadyForPickupState = true;
        if (!model.getAnimateProgressBar()) {
            transitionStatusText(model, false);
            Actions actions2 = this.listener;
            if (actions2 != null) {
                actions2.onReadyForPickupWithoutTransition();
            }
            setTextToWhite();
        }
        setSubtitleMargin();
    }

    public final void setTextToDefault() {
        int color = androidx.core.content.a.getColor(this.orderStatusTitleTextView.getContext(), R.color.sb_NB);
        int color2 = androidx.core.content.a.getColor(this.orderStatusSubtitleTextView.getContext(), R.color.opp_dine_cart_upsell_price_cents_color);
        this.orderStatusTitleTextView.setTextColor(color);
        this.orderStatusSubtitleTextView.setTextColor(color2);
        this.arriveBeforeTextView.setTextColor(color2);
    }

    public final void setTextToWhite() {
        int color = androidx.core.content.a.getColor(this.orderStatusTitleTextView.getContext(), R.color.white);
        int color2 = androidx.core.content.a.getColor(this.orderStatusSubtitleTextView.getContext(), R.color.opp_dine_order_detail_subtitle_white);
        this.orderStatusTitleTextView.setTextColor(color);
        this.orderStatusSubtitleTextView.setTextColor(color2);
        this.arriveBeforeTextView.setTextColor(color2);
    }

    public final void showFoodPodErrorIllustration() {
        setContentDescription(null);
        this.imperativeErrorIllustrationActive = true;
        this.statusProgressBar.hide();
        this.orderDetailStatusLottieView.hide();
        this.wasabiStaticIllustrationView.setImageResource(R.drawable.mobileorder_wasabi_error);
        this.wasabiStaticIllustrationView.setImportantForAccessibility(1);
        this.wasabiStaticIllustrationView.setContentDescription(getContext().getString(R.string.wasabi_food_pod_error_illustration_a11y));
        applyWasabiErrorIllustrationTopPadding();
        ViewExtKt.j(this.wasabiStaticIllustrationView);
        this.orderStatusTitleTextView.setImportantForAccessibility(1);
        this.orderStatusSubtitleTextView.setImportantForAccessibility(1);
    }

    public final void setTextToDefault(@NotNull String title, @NotNull String subtitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.orderStatusTitleTextView.setText(title);
        this.orderStatusSubtitleTextView.setText(subtitle);
        setTextToDefault();
    }

    public final void setTextToWhite(@NotNull String title, @NotNull String subtitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.orderStatusTitleTextView.setText(title);
        this.orderStatusSubtitleTextView.setText(subtitle);
        setTextToWhite();
    }
}
