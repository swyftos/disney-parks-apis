package com.disney.wdpro.opp.dine.ui.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.util.AnimUtils;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001&B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u0015J\u0016\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/CurvedFacilityHeader;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "facilityNameTextView", "Landroid/widget/TextView;", "facilityLocationTextView", "facilityContainer", "Landroid/view/ViewGroup;", "curvedHeaderView", "Lcom/disney/wdpro/opp/dine/ui/widget/CurvedHeaderView;", "standardStartColor", OppStringUtils.EMPTY_STRING, "standardEndColor", "wasabiStartColor", "wasabiEndColor", "standardCurvatureHeightPx", OppStringUtils.EMPTY_STRING, "wasabiCurvatureHeightPx", "wasabiHeaderStyleActive", OppStringUtils.EMPTY_STRING, "applyHeaderStyle", OppStringUtils.EMPTY_STRING, "useWasabiMobileOrderPurpleHeader", "setGradient", "setText", "model", "Lcom/disney/wdpro/opp/dine/ui/widget/CurvedFacilityHeader$Model;", "setCurvedBackgroundAlpha", "value", "fadeOutBackground", "duration", OppStringUtils.EMPTY_STRING, "delay", "Model", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCurvedFacilityHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CurvedFacilityHeader.kt\ncom/disney/wdpro/opp/dine/ui/widget/CurvedFacilityHeader\n+ 2 ViewExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewExtensionKt\n*L\n1#1,117:1\n54#2,11:118\n*S KotlinDebug\n*F\n+ 1 CurvedFacilityHeader.kt\ncom/disney/wdpro/opp/dine/ui/widget/CurvedFacilityHeader\n*L\n82#1:118,11\n*E\n"})
public final class CurvedFacilityHeader extends LinearLayout {
    public static final int $stable = 8;

    @NotNull
    private final CurvedHeaderView curvedHeaderView;

    @NotNull
    private final ViewGroup facilityContainer;

    @NotNull
    private final TextView facilityLocationTextView;

    @NotNull
    private final TextView facilityNameTextView;
    private final float standardCurvatureHeightPx;
    private final int standardEndColor;
    private final int standardStartColor;
    private final float wasabiCurvatureHeightPx;
    private final int wasabiEndColor;
    private boolean wasabiHeaderStyleActive;
    private final int wasabiStartColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurvedFacilityHeader(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        View.inflate(context, R.layout.opp_dine_curved_facility_header_view, this);
        View viewFindViewById = findViewById(R.id.opp_dine_facility_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.facilityNameTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.opp_dine_facility_location);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.facilityLocationTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.opp_dine_facility_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.facilityContainer = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.opp_dine_curved_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.curvedHeaderView = (CurvedHeaderView) viewFindViewById4;
        int color = androidx.core.content.a.getColor(context, R.color.opp_dine_order_header_blue);
        this.standardStartColor = color;
        int color2 = androidx.core.content.a.getColor(context, R.color.opp_dine_order_header_purple);
        this.standardEndColor = color2;
        this.wasabiStartColor = color;
        this.wasabiEndColor = color2;
        this.standardCurvatureHeightPx = TypedValue.applyDimension(1, 32.0f, context.getResources().getDisplayMetrics());
    }

    private final void applyHeaderStyle(boolean useWasabiMobileOrderPurpleHeader) {
        if (this.wasabiHeaderStyleActive == useWasabiMobileOrderPurpleHeader) {
            return;
        }
        this.wasabiHeaderStyleActive = useWasabiMobileOrderPurpleHeader;
        Resources resources = getContext().getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.padding_normal);
        if (useWasabiMobileOrderPurpleHeader) {
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.opp_dine_wasabi_facility_header_vertical_padding);
            this.facilityContainer.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
            this.curvedHeaderView.setCurvatureHeight(this.wasabiCurvatureHeightPx);
        } else {
            this.facilityContainer.setPadding(dimensionPixelSize, resources.getDimensionPixelSize(R.dimen.padding_normal), dimensionPixelSize, resources.getDimensionPixelSize(R.dimen.opp_dine_order_detail_header_curvature_bottom_padding));
            this.curvedHeaderView.setCurvatureHeight(this.standardCurvatureHeightPx);
        }
        this.curvedHeaderView.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fadeOutBackground$lambda$0(CurvedFacilityHeader curvedFacilityHeader, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        CurvedHeaderView curvedHeaderView = curvedFacilityHeader.curvedHeaderView;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        curvedHeaderView.setAlpha(((Float) animatedValue).floatValue());
    }

    private final void setGradient() {
        final CurvedHeaderView curvedHeaderView = this.curvedHeaderView;
        curvedHeaderView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.opp.dine.ui.widget.CurvedFacilityHeader$setGradient$$inlined$afterMeasured$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (curvedHeaderView.getMeasuredWidth() <= 0 || curvedHeaderView.getMeasuredHeight() <= 0) {
                    if (ViewExtensionKt.isVisible(curvedHeaderView)) {
                        return;
                    }
                    curvedHeaderView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                } else {
                    curvedHeaderView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    this.curvedHeaderView.setMobileOrderPurpleHeaderGradient(this.wasabiHeaderStyleActive ? this.wasabiStartColor : this.standardStartColor, this.wasabiHeaderStyleActive ? this.wasabiEndColor : this.standardEndColor);
                }
            }
        });
    }

    public final void fadeOutBackground(long duration, long delay) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.curvedHeaderView.getAlpha(), AnimUtils.SCALE_DOWN);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.opp.dine.ui.widget.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CurvedFacilityHeader.fadeOutBackground$lambda$0(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.setDuration(duration);
        valueAnimatorOfFloat.setStartDelay(delay);
        valueAnimatorOfFloat.start();
    }

    public final void setCurvedBackgroundAlpha(float value) {
        this.curvedHeaderView.setAlpha(value);
    }

    public final void setText(@NotNull Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.facilityNameTextView.setText(model.getFacilityName());
        this.facilityLocationTextView.setText(model.getFacilityLocation());
        applyHeaderStyle(model.getUseWasabiMobileOrderPurpleHeader());
        setCurvedBackgroundAlpha(1.0f);
        setGradient();
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/CurvedFacilityHeader$Model;", OppStringUtils.EMPTY_STRING, "facilityName", OppStringUtils.EMPTY_STRING, "facilityLocation", "useWasabiMobileOrderPurpleHeader", OppStringUtils.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getFacilityName", "()Ljava/lang/String;", "getFacilityLocation", "getUseWasabiMobileOrderPurpleHeader", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model {
        public static final int $stable = 0;

        @NotNull
        private final String facilityLocation;

        @NotNull
        private final String facilityName;
        private final boolean useWasabiMobileOrderPurpleHeader;

        public Model(@NotNull String str, @NotNull String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "facilityName");
            Intrinsics.checkNotNullParameter(str2, "facilityLocation");
            this.facilityName = str;
            this.facilityLocation = str2;
            this.useWasabiMobileOrderPurpleHeader = z;
        }

        @NotNull
        public final String getFacilityLocation() {
            return this.facilityLocation;
        }

        @NotNull
        public final String getFacilityName() {
            return this.facilityName;
        }

        public final boolean getUseWasabiMobileOrderPurpleHeader() {
            return this.useWasabiMobileOrderPurpleHeader;
        }

        public /* synthetic */ Model(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? false : z);
        }
    }
}
