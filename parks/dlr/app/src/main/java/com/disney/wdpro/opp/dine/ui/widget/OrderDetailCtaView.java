package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0006\b\u0007\u0018\u0000 !2\u00020\u0001:\u0003!\"#B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0019\u001a\u00020\u0012J\u0006\u0010\u001a\u001a\u00020\u0012J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "listener", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$Actions;", "orderActionButton", "Landroid/widget/Button;", "changeArrivalWindowButton", "Landroid/widget/TextView;", "cancelOrderButton", "model", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$Model;", "setListener", OppStringUtils.EMPTY_STRING, "setOrUpdateModel", "updateArrivalWindowButton", "updateOrderActionButton", "shouldShowOrderActionButton", OppStringUtils.EMPTY_STRING, "performImHereClick", "applyFoodPodGradientLinkCtaColors", "resetLinkCtaColorsToDefault", "setupAccessibility", "setAccessibilityChangeArrivalWindowButton", "charSequence", OppStringUtils.EMPTY_STRING, "setAccessibilityOrderActionButton", "setAccessibilityCancelButton", "Companion", "Model", "Actions", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderDetailCtaView extends LinearLayout {

    @NotNull
    private final TextView cancelOrderButton;

    @NotNull
    private final TextView changeArrivalWindowButton;

    @Nullable
    private Actions listener;

    @Nullable
    private Model model;

    @NotNull
    private final Button orderActionButton;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$Actions;", OppStringUtils.EMPTY_STRING, "onClickPrepareOrder", OppStringUtils.EMPTY_STRING, "onClickChangeArrivalWindow", "onClickCancelOrder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Actions {
        void onClickCancelOrder();

        void onClickChangeArrivalWindow();

        void onClickPrepareOrder();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$Companion;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "hasVisibleActions", OppStringUtils.EMPTY_STRING, "model", "Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$Model;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean hasVisibleActions(@NotNull Model model) {
            Integer orderArrivalWindowState;
            Intrinsics.checkNotNullParameter(model, "model");
            return (!model.getSuppressPrimaryActionButton() && (model.getForceShowPrimaryActionButton() || !model.getIsArrivalWindowsEnabled() || (model.getIsArrivalWindowsEnabled() && (orderArrivalWindowState = model.getOrderArrivalWindowState()) != null && orderArrivalWindowState.intValue() == 1))) || model.getShowChangeArrivalWindowButton() || model.getShowCancelOrderButton();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001Bs\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/OrderDetailCtaView$Model;", OppStringUtils.EMPTY_STRING, "showChangeArrivalWindowButton", OppStringUtils.EMPTY_STRING, "isArrivalWindowsEnabled", "callToActionText", OppStringUtils.EMPTY_STRING, "orderArrivalWindowState", OppStringUtils.EMPTY_STRING, "orderArrivalStartTime", "orderArrivalEndTime", "labelChangeArrivalWindow", "labelCancelOrder", "forceShowPrimaryActionButton", "showCancelOrderButton", "suppressPrimaryActionButton", "<init>", "(ZZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "getShowChangeArrivalWindowButton", "()Z", "getCallToActionText", "()Ljava/lang/String;", "getOrderArrivalWindowState", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOrderArrivalStartTime", "getOrderArrivalEndTime", "getLabelChangeArrivalWindow", "getLabelCancelOrder", "getForceShowPrimaryActionButton", "getShowCancelOrderButton", "getSuppressPrimaryActionButton", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model {
        public static final int $stable = 0;

        @NotNull
        private final String callToActionText;
        private final boolean forceShowPrimaryActionButton;
        private final boolean isArrivalWindowsEnabled;

        @NotNull
        private final String labelCancelOrder;

        @NotNull
        private final String labelChangeArrivalWindow;

        @Nullable
        private final String orderArrivalEndTime;

        @Nullable
        private final String orderArrivalStartTime;

        @Nullable
        private final Integer orderArrivalWindowState;
        private final boolean showCancelOrderButton;
        private final boolean showChangeArrivalWindowButton;
        private final boolean suppressPrimaryActionButton;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Model(boolean z, boolean z2, @NotNull String str, @Nullable Integer num, @NotNull String str2, @NotNull String str3) {
            this(z, z2, str, num, null, null, str2, str3, false, false, false, 1840, null);
            Intrinsics.checkNotNullParameter(str, "callToActionText");
            Intrinsics.checkNotNullParameter(str2, "labelChangeArrivalWindow");
            Intrinsics.checkNotNullParameter(str3, "labelCancelOrder");
        }

        @NotNull
        public final String getCallToActionText() {
            return this.callToActionText;
        }

        public final boolean getForceShowPrimaryActionButton() {
            return this.forceShowPrimaryActionButton;
        }

        @NotNull
        public final String getLabelCancelOrder() {
            return this.labelCancelOrder;
        }

        @NotNull
        public final String getLabelChangeArrivalWindow() {
            return this.labelChangeArrivalWindow;
        }

        @Nullable
        public final String getOrderArrivalEndTime() {
            return this.orderArrivalEndTime;
        }

        @Nullable
        public final String getOrderArrivalStartTime() {
            return this.orderArrivalStartTime;
        }

        @Nullable
        public final Integer getOrderArrivalWindowState() {
            return this.orderArrivalWindowState;
        }

        public final boolean getShowCancelOrderButton() {
            return this.showCancelOrderButton;
        }

        public final boolean getShowChangeArrivalWindowButton() {
            return this.showChangeArrivalWindowButton;
        }

        public final boolean getSuppressPrimaryActionButton() {
            return this.suppressPrimaryActionButton;
        }

        /* JADX INFO: renamed from: isArrivalWindowsEnabled, reason: from getter */
        public final boolean getIsArrivalWindowsEnabled() {
            return this.isArrivalWindowsEnabled;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Model(boolean z, boolean z2, @NotNull String str, @Nullable Integer num, @Nullable String str2, @NotNull String str3, @NotNull String str4) {
            this(z, z2, str, num, str2, null, str3, str4, false, false, false, 1824, null);
            Intrinsics.checkNotNullParameter(str, "callToActionText");
            Intrinsics.checkNotNullParameter(str3, "labelChangeArrivalWindow");
            Intrinsics.checkNotNullParameter(str4, "labelCancelOrder");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Model(boolean z, boolean z2, @NotNull String str, @Nullable Integer num, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5) {
            this(z, z2, str, num, str2, str3, str4, str5, false, false, false, 1792, null);
            Intrinsics.checkNotNullParameter(str, "callToActionText");
            Intrinsics.checkNotNullParameter(str4, "labelChangeArrivalWindow");
            Intrinsics.checkNotNullParameter(str5, "labelCancelOrder");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Model(boolean z, boolean z2, @NotNull String str, @Nullable Integer num, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, boolean z3) {
            this(z, z2, str, num, str2, str3, str4, str5, z3, false, false, 1536, null);
            Intrinsics.checkNotNullParameter(str, "callToActionText");
            Intrinsics.checkNotNullParameter(str4, "labelChangeArrivalWindow");
            Intrinsics.checkNotNullParameter(str5, "labelCancelOrder");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Model(boolean z, boolean z2, @NotNull String str, @Nullable Integer num, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, boolean z3, boolean z4) {
            this(z, z2, str, num, str2, str3, str4, str5, z3, z4, false, 1024, null);
            Intrinsics.checkNotNullParameter(str, "callToActionText");
            Intrinsics.checkNotNullParameter(str4, "labelChangeArrivalWindow");
            Intrinsics.checkNotNullParameter(str5, "labelCancelOrder");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Model(boolean z, boolean z2, @NotNull String str, @NotNull String str2, @NotNull String str3) {
            this(z, z2, str, null, null, null, str2, str3, false, false, false, 1848, null);
            Intrinsics.checkNotNullParameter(str, "callToActionText");
            Intrinsics.checkNotNullParameter(str2, "labelChangeArrivalWindow");
            Intrinsics.checkNotNullParameter(str3, "labelCancelOrder");
        }

        @JvmOverloads
        public Model(boolean z, boolean z2, @NotNull String str, @Nullable Integer num, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, boolean z3, boolean z4, boolean z5) {
            Intrinsics.checkNotNullParameter(str, "callToActionText");
            Intrinsics.checkNotNullParameter(str4, "labelChangeArrivalWindow");
            Intrinsics.checkNotNullParameter(str5, "labelCancelOrder");
            this.showChangeArrivalWindowButton = z;
            this.isArrivalWindowsEnabled = z2;
            this.callToActionText = str;
            this.orderArrivalWindowState = num;
            this.orderArrivalStartTime = str2;
            this.orderArrivalEndTime = str3;
            this.labelChangeArrivalWindow = str4;
            this.labelCancelOrder = str5;
            this.forceShowPrimaryActionButton = z3;
            this.showCancelOrderButton = z4;
            this.suppressPrimaryActionButton = z5;
        }

        public /* synthetic */ Model(boolean z, boolean z2, String str, Integer num, String str2, String str3, String str4, String str5, boolean z3, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, z2, str, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, str4, str5, (i & 256) != 0 ? false : z3, (i & 512) != 0 ? true : z4, (i & 1024) != 0 ? false : z5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderDetailCtaView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        View.inflate(context, R.layout.opp_dine_order_detail_cta_loader_view, this);
        View viewFindViewById = findViewById(R.id.opp_dine_order_state_transition_cta);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Button button = (Button) viewFindViewById;
        this.orderActionButton = button;
        button.setMaxLines(1);
        ViewExtKt.k(button, new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.widget.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrderDetailCtaView.b(this.a, view);
            }
        });
        View viewFindViewById2 = findViewById(R.id.opp_dine_order_change_arrival_window_cta);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.changeArrivalWindowButton = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.widget.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrderDetailCtaView._init_$lambda$1(this.a, view);
            }
        });
        View viewFindViewById3 = findViewById(R.id.opp_dine_order_cancel_cta);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        this.cancelOrderButton = textView2;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.widget.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OrderDetailCtaView._init_$lambda$2(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(OrderDetailCtaView orderDetailCtaView, View view) {
        Actions actions = orderDetailCtaView.listener;
        if (actions != null) {
            actions.onClickChangeArrivalWindow();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(OrderDetailCtaView orderDetailCtaView, View view) {
        Actions actions = orderDetailCtaView.listener;
        if (actions != null) {
            actions.onClickCancelOrder();
        }
    }

    public static void b(OrderDetailCtaView orderDetailCtaView, View view) {
        Actions actions = orderDetailCtaView.listener;
        if (actions != null) {
            actions.onClickPrepareOrder();
        }
    }

    @JvmStatic
    public static final boolean hasVisibleActions(@NotNull Model model) {
        return INSTANCE.hasVisibleActions(model);
    }

    private final void setAccessibilityCancelButton(CharSequence charSequence) {
        this.cancelOrderButton.setContentDescription(charSequence);
    }

    private final void setAccessibilityChangeArrivalWindowButton(CharSequence charSequence) {
        this.changeArrivalWindowButton.setContentDescription(charSequence);
    }

    private final void setAccessibilityOrderActionButton(CharSequence charSequence) {
        this.orderActionButton.setContentDescription(charSequence);
    }

    private final void setupAccessibility(Model model) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.f(model.getLabelChangeArrivalWindow()).k(R.string.accessibility_button_suffix);
        CharSequence charSequenceP = dVar.p();
        Intrinsics.checkNotNullExpressionValue(charSequenceP, "toCharSequence(...)");
        setAccessibilityChangeArrivalWindowButton(charSequenceP);
        Integer orderArrivalWindowState = model.getOrderArrivalWindowState();
        com.disney.wdpro.support.accessibility.d dVar2 = new com.disney.wdpro.support.accessibility.d(getContext());
        if (model.getIsArrivalWindowsEnabled() && orderArrivalWindowState != null && orderArrivalWindowState.intValue() == 0) {
            String string = getContext().getString(R.string.opp_dine_order_card_main_button_disabled_accessibility);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), string, Arrays.copyOf(new Object[]{model.getOrderArrivalStartTime(), model.getOrderArrivalEndTime()}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dVar2.f(str).k(R.string.accessibility_disabled_suffix);
        } else {
            dVar2.f(model.getCallToActionText());
        }
        CharSequence charSequenceP2 = dVar2.p();
        Intrinsics.checkNotNullExpressionValue(charSequenceP2, "toCharSequence(...)");
        setAccessibilityOrderActionButton(charSequenceP2);
        com.disney.wdpro.support.accessibility.d dVar3 = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar3.f(model.getLabelCancelOrder()).k(R.string.accessibility_button_suffix);
        CharSequence charSequenceP3 = dVar3.p();
        Intrinsics.checkNotNullExpressionValue(charSequenceP3, "toCharSequence(...)");
        setAccessibilityCancelButton(charSequenceP3);
    }

    private final boolean shouldShowOrderActionButton(Model model) {
        Integer orderArrivalWindowState;
        if (model.getSuppressPrimaryActionButton()) {
            return false;
        }
        return model.getForceShowPrimaryActionButton() || !model.getIsArrivalWindowsEnabled() || (model.getIsArrivalWindowsEnabled() && (orderArrivalWindowState = model.getOrderArrivalWindowState()) != null && orderArrivalWindowState.intValue() == 1);
    }

    private final void updateArrivalWindowButton(Model model) {
        this.cancelOrderButton.setText(model.getLabelCancelOrder());
        this.changeArrivalWindowButton.setText(model.getLabelChangeArrivalWindow());
        this.changeArrivalWindowButton.setVisibility(model.getShowChangeArrivalWindowButton() ? 0 : 8);
        this.cancelOrderButton.setVisibility(model.getShowCancelOrderButton() ? 0 : 8);
    }

    private final void updateOrderActionButton(Model model) {
        Button button = this.orderActionButton;
        if (shouldShowOrderActionButton(model)) {
            ViewExtensionKt.setAsVisible(button);
        } else {
            ViewExtensionKt.setAsGone(button);
        }
        button.setText(model.getCallToActionText());
    }

    public final void applyFoodPodGradientLinkCtaColors() {
        int color = androidx.core.content.a.getColor(getContext(), R.color.wasabi_food_pod_link_cta_on_gradient);
        this.cancelOrderButton.setTextColor(color);
        this.changeArrivalWindowButton.setTextColor(color);
    }

    public final void performImHereClick(@NotNull Model model) {
        Actions actions;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!shouldShowOrderActionButton(model) || (actions = this.listener) == null) {
            return;
        }
        actions.onClickPrepareOrder();
    }

    public final void resetLinkCtaColorsToDefault() {
        int color = androidx.core.content.a.getColor(getContext(), R.color.hiperlink);
        this.cancelOrderButton.setTextColor(color);
        this.changeArrivalWindowButton.setTextColor(color);
    }

    public final void setListener(@NotNull Actions listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setOrUpdateModel(@NotNull Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        updateOrderActionButton(model);
        updateArrivalWindowButton(model);
        setupAccessibility(model);
    }
}
