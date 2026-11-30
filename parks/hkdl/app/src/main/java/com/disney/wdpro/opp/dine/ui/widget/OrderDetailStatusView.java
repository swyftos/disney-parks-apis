package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.animations.MobileOrderProgressBar;
import com.disney.wdpro.opp.dine.animations.MobileOrderStatusIllustration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 :2\u00020\u0001:\u0003;<=B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\fJ\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\fR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010,R\u0014\u0010.\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101R\u0014\u00103\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u00108\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006>"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$c;", "model", "", "setArrivalWindowOrderState", "(Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$c;)V", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$a;", "listener", "setListener", "(Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$a;)V", "setOrUpdateModel", "", "reserveSpaceForCta", "setFoodPodInlineErrorBodySpacing", "(Z)V", "recyclerModel", "setAccessibilityBasedOnState", "Landroid/widget/TextView;", "orderStatusTitleTextView", "Landroid/widget/TextView;", "orderStatusSubtitleTextView", "arriveBeforeTextView", "arrivalWindowStatusTextView", "Lcom/disney/wdpro/opp/dine/animations/MobileOrderStatusIllustration;", "orderDetailStatusLottieView", "Lcom/disney/wdpro/opp/dine/animations/MobileOrderStatusIllustration;", "Landroid/widget/ImageView;", "wasabiStaticIllustrationView", "Landroid/widget/ImageView;", "Landroid/view/View;", "illustrationContainer", "Landroid/view/View;", "Lcom/disney/wdpro/opp/dine/animations/MobileOrderProgressBar;", "statusProgressBar", "Lcom/disney/wdpro/opp/dine/animations/MobileOrderProgressBar;", "", "xLargeMargin", "I", "wasabiErrorIllustrationTopPadding", "wasabiErrorBodyBottomPadding", "", "arrivalWindowStatusFormat", "Ljava/lang/String;", "arrivalWindowStatusAccessibilityFormat", "statusStepsFormat", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$a;", "Landroid/os/Vibrator;", "vibrator", "Landroid/os/Vibrator;", "imperativeErrorIllustrationActive", "Z", "Companion", "c", "a", "b", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderDetailStatusView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderDetailStatusView.kt\ncom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,678:1\n81#2:679\n*S KotlinDebug\n*F\n+ 1 OrderDetailStatusView.kt\ncom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView\n*L\n552#1:679\n*E\n"})
public final class OrderDetailStatusView extends LinearLayout {
    private final String arrivalWindowStatusAccessibilityFormat;
    private final String arrivalWindowStatusFormat;
    private final TextView arrivalWindowStatusTextView;
    private final TextView arriveBeforeTextView;
    private final View illustrationContainer;
    private boolean imperativeErrorIllustrationActive;
    private a listener;
    private final MobileOrderStatusIllustration orderDetailStatusLottieView;
    private final TextView orderStatusSubtitleTextView;
    private final TextView orderStatusTitleTextView;
    private final MobileOrderProgressBar statusProgressBar;
    private final String statusStepsFormat;
    private Vibrator vibrator;
    private final int wasabiErrorBodyBottomPadding;
    private final int wasabiErrorIllustrationTopPadding;
    private final ImageView wasabiStaticIllustrationView;
    private final int xLargeMargin;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0002À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$a;", "", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailStatusView$c;", "", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        View.inflate(context, rx.h.opp_dine_order_detail_status_view, this);
        Resources resources = context.getResources();
        this.xLargeMargin = resources.getDimensionPixelOffset(rx.c.margin_xlarge);
        this.wasabiErrorIllustrationTopPadding = resources.getDimensionPixelSize(rx.c.opp_dine_wasabi_error_illustration_top_padding);
        this.wasabiErrorBodyBottomPadding = resources.getDimensionPixelSize(rx.c.opp_dine_wasabi_error_body_bottom_padding);
        View viewFindViewById = findViewById(rx.f.opp_dine_order_status_lottie_animation);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.orderDetailStatusLottieView = (MobileOrderStatusIllustration) viewFindViewById;
        View viewFindViewById2 = findViewById(rx.f.opp_dine_wasabi_static_illustration);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.wasabiStaticIllustrationView = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(rx.f.opp_dine_order_status_illustration_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.illustrationContainer = viewFindViewById3;
        View viewFindViewById4 = findViewById(rx.f.opp_dine_order_status_title_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.orderStatusTitleTextView = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(rx.f.opp_dine_order_status_text_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.orderStatusSubtitleTextView = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(rx.f.opp_dine_order_arrive_before);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.arriveBeforeTextView = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(rx.f.opp_dine_order_status_progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.statusProgressBar = (MobileOrderProgressBar) viewFindViewById7;
        View viewFindViewById8 = findViewById(rx.f.opp_dine_arrival_window_order_status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.arrivalWindowStatusTextView = (TextView) viewFindViewById8;
        String string = resources.getString(j.opp_dine_order_detail_arrival_window_status_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.arrivalWindowStatusFormat = string;
        String string2 = resources.getString(j.opp_dine_order_detail_arrival_window_status_accessibility_format);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.arrivalWindowStatusAccessibilityFormat = string2;
        String string3 = resources.getString(j.opp_dine_order_detail_steps);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.statusStepsFormat = string3;
        this.vibrator = (Vibrator) context.getSystemService("vibrator");
    }

    private final void setArrivalWindowOrderState(c model) {
        throw null;
    }

    public final void setAccessibilityBasedOnState(c recyclerModel) {
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        throw null;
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

    public final void setListener(a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setOrUpdateModel(c model) {
        Intrinsics.checkNotNullParameter(model, "model");
        throw null;
    }
}
