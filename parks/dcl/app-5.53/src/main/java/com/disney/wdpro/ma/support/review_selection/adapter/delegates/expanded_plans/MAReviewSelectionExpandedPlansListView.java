package com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.review_selection.R$string;
import com.disney.wdpro.ma.support.review_selection.databinding.MaReviewSelectionPlansExpandedListBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MAReviewSelectionExpandedPlansListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0002\u001c\u001dB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$Config;", "config", "", "setupView", "(Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$Config;)V", "Lcom/disney/wdpro/ma/support/review_selection/databinding/MaReviewSelectionPlansExpandedListBinding;", "binding", "Lcom/disney/wdpro/ma/support/review_selection/databinding/MaReviewSelectionPlansExpandedListBinding;", "", "closedIcon", "Ljava/lang/String;", "openIcon", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "plansHeaderContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Companion", "Config", "ma-review-selection_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAReviewSelectionExpandedPlansListView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAReviewSelectionExpandedPlansListView.kt\ncom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
public final class MAReviewSelectionExpandedPlansListView extends ConstraintLayout implements MAViewAccessibilityExtensions {
    private final AccessibilityManager accessibilityManager;
    private final MaReviewSelectionPlansExpandedListBinding binding;
    private final String closedIcon;
    private final String openIcon;
    private final ConstraintLayout plansHeaderContainer;

    /* JADX INFO: compiled from: MAReviewSelectionExpandedPlansListView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_plans/MAReviewSelectionExpandedPlansListView$Config;", "", "ma-review-selection_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Config {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAReviewSelectionExpandedPlansListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MAReviewSelectionExpandedPlansListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public AccessibilityManager getAccessibilityManager(View view) {
        return MAViewAccessibilityExtensions.DefaultImpls.getAccessibilityManager(this, view);
    }

    public void setAccessibilityClassName(View view, Class<? extends View> cls) {
        MAViewAccessibilityExtensions.DefaultImpls.setAccessibilityClassName(this, view, cls);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAReviewSelectionExpandedPlansListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R$string.icon_norgie_closed);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.icon_norgie_closed)");
        this.closedIcon = string;
        String string2 = context.getString(R$string.icon_norgie_opened);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.string.icon_norgie_opened)");
        this.openIcon = string2;
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = (AccessibilityManager) systemService;
        MaReviewSelectionPlansExpandedListBinding maReviewSelectionPlansExpandedListBindingInflate = MaReviewSelectionPlansExpandedListBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maReviewSelectionPlansExpandedListBindingInflate, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = maReviewSelectionPlansExpandedListBindingInflate;
        setImportantForAccessibility(2);
        ConstraintLayout constraintLayout = maReviewSelectionPlansExpandedListBindingInflate.clMaReviewSelectionPlansHeaderContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "binding.clMaReviewSelectionPlansHeaderContainer");
        this.plansHeaderContainer = constraintLayout;
        setAccessibilityClassName(constraintLayout, Button.class);
    }

    public final void setupView(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        throw null;
    }
}
