package com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.review_selection.R$string;
import com.disney.wdpro.ma.support.review_selection.databinding.MaReviewSelectionPartyMemberExpandedListBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAReviewSelectionExpandedPartyListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0002\u001a\u001bB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/ma/support/review_selection/databinding/MaReviewSelectionPartyMemberExpandedListBinding;", "binding", "Lcom/disney/wdpro/ma/support/review_selection/databinding/MaReviewSelectionPartyMemberExpandedListBinding;", "headerContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "", "closedIcon", "Ljava/lang/String;", "openIcon", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State;", "expansionState", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State;", "Companion", "State", "ma-review-selection_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAReviewSelectionExpandedPartyListView extends ConstraintLayout implements MAViewAccessibilityExtensions {
    private final AccessibilityManager accessibilityManager;
    private final MaReviewSelectionPartyMemberExpandedListBinding binding;
    private final String closedIcon;
    private State expansionState;
    private final ConstraintLayout headerContainer;
    private final String openIcon;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAReviewSelectionExpandedPartyListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MAReviewSelectionExpandedPartyListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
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
    public MAReviewSelectionExpandedPartyListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        this.accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        MaReviewSelectionPartyMemberExpandedListBinding maReviewSelectionPartyMemberExpandedListBindingInflate = MaReviewSelectionPartyMemberExpandedListBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maReviewSelectionPartyMemberExpandedListBindingInflate, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = maReviewSelectionPartyMemberExpandedListBindingInflate;
        ConstraintLayout constraintLayout = maReviewSelectionPartyMemberExpandedListBindingInflate.clMaReviewSelectionPartyHeaderContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "binding.clMaReviewSelectionPartyHeaderContainer");
        this.headerContainer = constraintLayout;
        setAccessibilityClassName(constraintLayout, Button.class);
        String string = context.getString(R$string.icon_norgie_closed);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.icon_norgie_closed)");
        this.closedIcon = string;
        String string2 = context.getString(R$string.icon_norgie_opened);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(R.string.icon_norgie_opened)");
        this.openIcon = string2;
        this.expansionState = State.Collapsed.INSTANCE;
    }

    /* JADX INFO: compiled from: MAReviewSelectionExpandedPartyListView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\tB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0001\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State;", "", "", "accessibilityTextResource", "<init>", "(I)V", "I", "getAccessibilityTextResource", "()I", "Collapsed", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State$Collapsed;", "ma-review-selection_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class State {
        private final int accessibilityTextResource;

        public /* synthetic */ State(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        private State(int i) {
            this.accessibilityTextResource = i;
        }

        /* JADX INFO: compiled from: MAReviewSelectionExpandedPartyListView.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State$Collapsed;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State;", "()V", "ma-review-selection_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Collapsed extends State {
            public static final Collapsed INSTANCE = new Collapsed();

            private Collapsed() {
                super(R$string.ma_collapsed_state_accessibility, null);
            }
        }
    }
}
