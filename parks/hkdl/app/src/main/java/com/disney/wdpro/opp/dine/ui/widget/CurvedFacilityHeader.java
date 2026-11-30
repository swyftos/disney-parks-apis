package com.disney.wdpro.opp.dine.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0014\u0010!\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/CurvedFacilityHeader;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/disney/wdpro/opp/dine/ui/widget/CurvedFacilityHeader$a;", "model", "", "setText", "(Lcom/disney/wdpro/opp/dine/ui/widget/CurvedFacilityHeader$a;)V", "", "value", "setCurvedBackgroundAlpha", "(F)V", "Landroid/widget/TextView;", "facilityNameTextView", "Landroid/widget/TextView;", "facilityLocationTextView", "Landroid/view/ViewGroup;", "facilityContainer", "Landroid/view/ViewGroup;", "Lcom/disney/wdpro/opp/dine/ui/widget/CurvedHeaderView;", "curvedHeaderView", "Lcom/disney/wdpro/opp/dine/ui/widget/CurvedHeaderView;", "", "standardStartColor", "I", "standardEndColor", "wasabiStartColor", "wasabiEndColor", "standardCurvatureHeightPx", "F", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCurvedFacilityHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CurvedFacilityHeader.kt\ncom/disney/wdpro/opp/dine/ui/widget/CurvedFacilityHeader\n+ 2 ViewExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewExtensionKt\n*L\n1#1,117:1\n54#2,11:118\n*S KotlinDebug\n*F\n+ 1 CurvedFacilityHeader.kt\ncom/disney/wdpro/opp/dine/ui/widget/CurvedFacilityHeader\n*L\n82#1:118,11\n*E\n"})
public final class CurvedFacilityHeader extends LinearLayout {
    private final CurvedHeaderView curvedHeaderView;
    private final ViewGroup facilityContainer;
    private final TextView facilityLocationTextView;
    private final TextView facilityNameTextView;
    private final float standardCurvatureHeightPx;
    private final int standardEndColor;
    private final int standardStartColor;
    private final int wasabiEndColor;
    private final int wasabiStartColor;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/CurvedFacilityHeader$a;", "", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurvedFacilityHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        View.inflate(context, rx.h.opp_dine_curved_facility_header_view, this);
        View viewFindViewById = findViewById(rx.f.opp_dine_facility_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.facilityNameTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(rx.f.opp_dine_facility_location);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.facilityLocationTextView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(rx.f.opp_dine_facility_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.facilityContainer = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(rx.f.opp_dine_curved_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.curvedHeaderView = (CurvedHeaderView) viewFindViewById4;
        int color = androidx.core.content.a.getColor(context, rx.b.opp_dine_order_header_blue);
        this.standardStartColor = color;
        int color2 = androidx.core.content.a.getColor(context, rx.b.opp_dine_order_header_purple);
        this.standardEndColor = color2;
        this.wasabiStartColor = color;
        this.wasabiEndColor = color2;
        this.standardCurvatureHeightPx = TypedValue.applyDimension(1, 32.0f, context.getResources().getDisplayMetrics());
    }

    public final void setCurvedBackgroundAlpha(float value) {
        this.curvedHeaderView.setAlpha(value);
    }

    public final void setText(a model) {
        Intrinsics.checkNotNullParameter(model, "model");
        throw null;
    }
}
