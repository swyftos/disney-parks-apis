package com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.review_selection.MAReviewSelectionGuestModel;
import com.disney.wdpro.ma.support.review_selection.R;
import com.disney.wdpro.ma.support.review_selection.databinding.MaReviewSelectionPartyMemberExpandedListBinding;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.decorators.MARecyclerViewOffsetDecoration;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0002%&B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJH\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u001b2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00170#J\u0014\u0010$\u001a\u00020\u0017*\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/support/review_selection/databinding/MaReviewSelectionPartyMemberExpandedListBinding;", "headerContainer", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "closedIcon", "", "openIcon", "expansionState", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State;", "rvOffsetDecoration", "Lcom/disney/wdpro/ma/view_commons/decorators/MARecyclerViewOffsetDecoration;", "setupView", "", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "usesAdmissionTypeIcons", "", "headerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "selectedGuests", "", "Lcom/disney/wdpro/ma/support/review_selection/MAReviewSelectionGuestModel;", "isExpanded", "onPartyContainerState", "Lkotlin/Function1;", "updateUI", "State", "Companion", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAReviewSelectionExpandedPartyListView extends ConstraintLayout {
    private static final int DEBOUNCED_CONTAINER_CLICK_INTERVAL_IN_MILLIS = 50;

    @Nullable
    private final AccessibilityManager accessibilityManager;

    @NotNull
    private final MaReviewSelectionPartyMemberExpandedListBinding binding;

    @NotNull
    private final String closedIcon;

    @NotNull
    private State expansionState;

    @NotNull
    private final ConstraintLayout headerContainer;

    @NotNull
    private final String openIcon;

    @Nullable
    private MARecyclerViewOffsetDecoration rvOffsetDecoration;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State;", "", "<init>", "()V", "Expanded", "Collapsed", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State$Collapsed;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State$Expanded;", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class State {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State$Collapsed;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State;", "<init>", "()V", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Collapsed extends State {

            @NotNull
            public static final Collapsed INSTANCE = new Collapsed();

            private Collapsed() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State$Expanded;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/delegates/expanded_party/MAReviewSelectionExpandedPartyListView$State;", "<init>", "()V", "ma-review-selection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Expanded extends State {

            @NotNull
            public static final Expanded INSTANCE = new Expanded();

            private Expanded() {
                super(null);
            }
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private State() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAReviewSelectionExpandedPartyListView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupView$lambda$2(MAReviewSelectionExpandedPartyListView mAReviewSelectionExpandedPartyListView, Function1 function1, TextWithAccessibility textWithAccessibility) throws NoWhenBranchMatchedException {
        State state;
        State state2 = mAReviewSelectionExpandedPartyListView.expansionState;
        State.Expanded expanded = State.Expanded.INSTANCE;
        if (Intrinsics.areEqual(state2, expanded)) {
            state = State.Collapsed.INSTANCE;
        } else {
            if (!Intrinsics.areEqual(state2, State.Collapsed.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            state = expanded;
        }
        mAReviewSelectionExpandedPartyListView.updateUI(state, textWithAccessibility);
        AccessibilityManager accessibilityManager = mAReviewSelectionExpandedPartyListView.accessibilityManager;
        if (accessibilityManager != null) {
            AccessibilityManagerExtensionsKt.announceMessage$default(accessibilityManager, mAReviewSelectionExpandedPartyListView.headerContainer.getContentDescription().toString(), 0, 2, (Object) null);
        }
        mAReviewSelectionExpandedPartyListView.expansionState = state;
        function1.invoke(Boolean.valueOf(Intrinsics.areEqual(state, expanded)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateUI(State state, TextWithAccessibility textWithAccessibility) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(state, State.Expanded.INSTANCE)) {
            this.binding.tvMaReviewSelectionPartyHeaderIcon.setText(this.openIcon);
            this.binding.lvMaReviewSelectionPartyList.setVisibility(0);
        } else {
            if (!Intrinsics.areEqual(state, State.Collapsed.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            this.binding.tvMaReviewSelectionPartyHeaderIcon.setText(this.closedIcon);
            this.binding.lvMaReviewSelectionPartyList.setVisibility(8);
        }
        this.headerContainer.setContentDescription(textWithAccessibility.getAccessibilityText());
        final boolean z = state instanceof State.Expanded;
        r0.n0(this.headerContainer, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party.MAReviewSelectionExpandedPartyListView.updateUI.1
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.q0(Button.class.getName());
                if (z) {
                    info.b(j.a.x);
                    info.h0(j.a.w);
                } else {
                    info.b(j.a.w);
                    info.h0(j.a.x);
                }
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setupView(@NotNull MAAssetTypeRendererFactory rendererFactory, boolean usesAdmissionTypeIcons, @NotNull final TextWithAccessibility headerText, @NotNull List<MAReviewSelectionGuestModel> selectedGuests, boolean isExpanded, @NotNull final Function1<? super Boolean, Unit> onPartyContainerState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
        Intrinsics.checkNotNullParameter(onPartyContainerState, "onPartyContainerState");
        this.binding.tvMaReviewSelectionPartyHeaderIcon.setVisibility(0);
        this.binding.tvMaReviewSelectionPartyHeaderText.setText(headerText.getText());
        State state = isExpanded ? State.Expanded.INSTANCE : State.Collapsed.INSTANCE;
        updateUI(state, headerText);
        this.expansionState = state;
        MAReviewSelectionPartyMemberAdapter mAReviewSelectionPartyMemberAdapter = new MAReviewSelectionPartyMemberAdapter(selectedGuests, rendererFactory, usesAdmissionTypeIcons);
        this.binding.lvMaReviewSelectionPartyList.setHasFixedSize(true);
        this.binding.lvMaReviewSelectionPartyList.setAdapter(mAReviewSelectionPartyMemberAdapter);
        this.binding.lvMaReviewSelectionPartyList.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        if (this.rvOffsetDecoration == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ViewMargins viewMargins = new ViewMargins(R.dimen.ma_review_party_member_margin, 0, 0, 0);
            int i = R.dimen.ma_review_party_member_margin;
            MARecyclerViewOffsetDecoration mARecyclerViewOffsetDecoration = new MARecyclerViewOffsetDecoration(new MARecyclerViewOffsetDecoration.MADefaultOffsetMeasuringStrategy(context, viewMargins, new MARecyclerViewOffsetDecoration.MADefaultOffsetMeasuringStrategy.ListPositionMarginOverride.EndOfList(new ViewMargins(i, 0, i, 0))));
            this.binding.lvMaReviewSelectionPartyList.addItemDecoration(mARecyclerViewOffsetDecoration);
            this.rvOffsetDecoration = mARecyclerViewOffsetDecoration;
        }
        mAReviewSelectionPartyMemberAdapter.notifyDataSetChanged();
        ConstraintLayout constraintLayout = this.binding.clMaReviewSelectionPartyHeaderContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "clMaReviewSelectionPartyHeaderContainer");
        ViewExtensionsKt.setOnDebouncedClickListener(constraintLayout, DEBOUNCED_CONTAINER_CLICK_INTERVAL_IN_MILLIS, new Function0() { // from class: com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party.a
            public final Object invoke() {
                return MAReviewSelectionExpandedPartyListView.setupView$lambda$2(this.a, onPartyContainerState, headerText);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAReviewSelectionExpandedPartyListView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAReviewSelectionExpandedPartyListView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        this.accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        MaReviewSelectionPartyMemberExpandedListBinding maReviewSelectionPartyMemberExpandedListBindingInflate = MaReviewSelectionPartyMemberExpandedListBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maReviewSelectionPartyMemberExpandedListBindingInflate, "inflate(...)");
        this.binding = maReviewSelectionPartyMemberExpandedListBindingInflate;
        ConstraintLayout constraintLayout = maReviewSelectionPartyMemberExpandedListBindingInflate.clMaReviewSelectionPartyHeaderContainer;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "clMaReviewSelectionPartyHeaderContainer");
        this.headerContainer = constraintLayout;
        String string = context.getString(R.string.icon_norgie_closed);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.closedIcon = string;
        String string2 = context.getString(R.string.icon_norgie_opened);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.openIcon = string2;
        this.expansionState = State.Collapsed.INSTANCE;
    }

    public /* synthetic */ MAReviewSelectionExpandedPartyListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
