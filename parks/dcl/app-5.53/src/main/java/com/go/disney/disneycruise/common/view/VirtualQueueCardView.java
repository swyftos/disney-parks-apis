package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.CardTitleSubtitle;
import com.go.disney.disneycruise.common.model.CardTitleSubtitleViewState;
import com.go.disney.disneycruise.common.model.CardTitleSubtitleWithTextAppearance;
import com.go.disney.disneycruise.common.model.VirtualQueueActive;
import com.go.disney.disneycruise.common.model.VirtualQueueCardViewState;
import com.go.disney.disneycruise.common.model.VirtualQueueClosed;
import com.go.disney.disneycruise.common.model.VirtualQueueInQueue;
import com.go.disney.disneycruise.common.model.VirtualQueueInQueueYourTurn;
import com.go.disney.disneycruise.common.model.VirtualQueueJoinQueueLoading;
import com.go.disney.disneycruise.common.model.VirtualQueueLeaveQueueLoading;
import com.go.disney.disneycruise.common.model.VirtualQueueUpcoming;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueueCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010!\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\"H\u0002J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020%H\u0002J\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020(H\u0002J\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020+H\u0002J\u0010\u0010-\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020.H\u0002J\u0010\u0010/\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020.H\u0002J\u0010\u00100\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u000201H\u0002J\u0010\u00102\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u000201H\u0002J\u0010\u00103\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u000204H\u0002J\u0010\u00105\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u000204H\u0002J\r\u00106\u001a\u0004\u0018\u000107¢\u0006\u0002\u00108R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/go/disney/disneycruise/common/view/VirtualQueueCardView;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "headerContainer", "Lcom/go/disney/disneycruise/common/view/CardTitleSubtitleView;", "cardCounterView", "Lcom/go/disney/disneycruise/common/view/CardCounterView;", "buttonsLayout", "Lcom/go/disney/disneycruise/common/view/ButtonsLayoutView;", "bodyContainer", "loaderView", "Lcom/go/disney/disneycruise/common/view/CommonLoaderView;", "horizontal_divider", "Landroid/view/View;", "screen_loader_container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "common_loader_textView", "Landroid/widget/TextView;", "common_loader_progress_wheel", "Lcom/disney/wdpro/support/widget/ProgressWheel;", "tickerContainer", "render", "", "virtualQueueCardViewState", "Lcom/go/disney/disneycruise/common/model/VirtualQueueCardViewState;", "updateUi", "renderVirtualQueueInQueueYourTurn", "Lcom/go/disney/disneycruise/common/model/VirtualQueueInQueueYourTurn;", "updateVirtualQueueInQueueYourTurn", "renderVirtualQueueLeaveQueueLoading", "Lcom/go/disney/disneycruise/common/model/VirtualQueueLeaveQueueLoading;", "updateVirtualQueueLeaveQueueLoading", "renderVirtualQueueInQueue", "Lcom/go/disney/disneycruise/common/model/VirtualQueueInQueue;", "updateVirtualQueueInQueue", "renderVirtualQueueClosed", "Lcom/go/disney/disneycruise/common/model/VirtualQueueClosed;", "updateVirtualQueueClosed", "renderVirtualQueueJoinQueueLoading", "Lcom/go/disney/disneycruise/common/model/VirtualQueueJoinQueueLoading;", "updateVirtualQueueJoinQueueLoading", "renderVirtualQueueActive", "Lcom/go/disney/disneycruise/common/model/VirtualQueueActive;", "updateVirtualQueueActive", "renderVirtualQueueUpcoming", "Lcom/go/disney/disneycruise/common/model/VirtualQueueUpcoming;", "updateVirtualQueueUpcoming", "playIntroAnimation", "", "()Ljava/lang/Boolean;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualQueueCardView extends CardView {
    private CardTitleSubtitleView bodyContainer;
    private ButtonsLayoutView buttonsLayout;
    private CardCounterView cardCounterView;
    private ProgressWheel common_loader_progress_wheel;
    private TextView common_loader_textView;
    private CardTitleSubtitleView headerContainer;
    private View horizontal_divider;
    private CommonLoaderView loaderView;
    private ConstraintLayout screen_loader_container;
    private ConstraintLayout tickerContainer;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VirtualQueueCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ VirtualQueueCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @JvmOverloads
    public VirtualQueueCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_virtual_queue_card, (ViewGroup) this, true);
        this.headerContainer = (CardTitleSubtitleView) findViewById(R$id.headerContainer);
        this.cardCounterView = (CardCounterView) findViewById(R$id.cardCounterView);
        this.buttonsLayout = (ButtonsLayoutView) findViewById(R$id.buttonsLayout);
        this.bodyContainer = (CardTitleSubtitleView) findViewById(R$id.bodyContainer);
        this.loaderView = (CommonLoaderView) findViewById(R$id.loaderView);
        this.horizontal_divider = findViewById(R$id.horizontal_divider);
        this.screen_loader_container = this.loaderView.findViewById(R$id.screen_loader_container);
        this.common_loader_textView = (TextView) this.loaderView.findViewById(R$id.common_loader_textView);
        this.common_loader_progress_wheel = this.loaderView.findViewById(R$id.common_loader_progress_wheel);
        this.tickerContainer = this.cardCounterView.findViewById(R$id.tickerContainer);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void render(VirtualQueueCardViewState virtualQueueCardViewState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(virtualQueueCardViewState, "virtualQueueCardViewState");
        if (virtualQueueCardViewState instanceof VirtualQueueUpcoming) {
            renderVirtualQueueUpcoming((VirtualQueueUpcoming) virtualQueueCardViewState);
            return;
        }
        if (virtualQueueCardViewState instanceof VirtualQueueActive) {
            renderVirtualQueueActive((VirtualQueueActive) virtualQueueCardViewState);
            return;
        }
        if (virtualQueueCardViewState instanceof VirtualQueueJoinQueueLoading) {
            renderVirtualQueueJoinQueueLoading((VirtualQueueJoinQueueLoading) virtualQueueCardViewState);
            return;
        }
        if (virtualQueueCardViewState instanceof VirtualQueueClosed) {
            renderVirtualQueueClosed((VirtualQueueClosed) virtualQueueCardViewState);
            return;
        }
        if (virtualQueueCardViewState instanceof VirtualQueueInQueue) {
            renderVirtualQueueInQueue((VirtualQueueInQueue) virtualQueueCardViewState);
        } else if (virtualQueueCardViewState instanceof VirtualQueueLeaveQueueLoading) {
            renderVirtualQueueLeaveQueueLoading((VirtualQueueLeaveQueueLoading) virtualQueueCardViewState);
        } else {
            if (!(virtualQueueCardViewState instanceof VirtualQueueInQueueYourTurn)) {
                throw new NoWhenBranchMatchedException();
            }
            renderVirtualQueueInQueueYourTurn((VirtualQueueInQueueYourTurn) virtualQueueCardViewState);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void updateUi(VirtualQueueCardViewState virtualQueueCardViewState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(virtualQueueCardViewState, "virtualQueueCardViewState");
        if (virtualQueueCardViewState instanceof VirtualQueueUpcoming) {
            updateVirtualQueueUpcoming((VirtualQueueUpcoming) virtualQueueCardViewState);
            return;
        }
        if (virtualQueueCardViewState instanceof VirtualQueueActive) {
            updateVirtualQueueActive((VirtualQueueActive) virtualQueueCardViewState);
            return;
        }
        if (virtualQueueCardViewState instanceof VirtualQueueJoinQueueLoading) {
            updateVirtualQueueJoinQueueLoading((VirtualQueueJoinQueueLoading) virtualQueueCardViewState);
            return;
        }
        if (virtualQueueCardViewState instanceof VirtualQueueClosed) {
            updateVirtualQueueClosed((VirtualQueueClosed) virtualQueueCardViewState);
            return;
        }
        if (virtualQueueCardViewState instanceof VirtualQueueInQueue) {
            updateVirtualQueueInQueue((VirtualQueueInQueue) virtualQueueCardViewState);
        } else if (virtualQueueCardViewState instanceof VirtualQueueLeaveQueueLoading) {
            updateVirtualQueueLeaveQueueLoading((VirtualQueueLeaveQueueLoading) virtualQueueCardViewState);
        } else {
            if (!(virtualQueueCardViewState instanceof VirtualQueueInQueueYourTurn)) {
                throw new NoWhenBranchMatchedException();
            }
            updateVirtualQueueInQueueYourTurn((VirtualQueueInQueueYourTurn) virtualQueueCardViewState);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void renderVirtualQueueInQueueYourTurn(VirtualQueueInQueueYourTurn virtualQueueCardViewState) throws NoWhenBranchMatchedException {
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
        CardCounterView cardCounterView = this.cardCounterView;
        if (cardCounterView != null) {
            cardCounterView.render(virtualQueueCardViewState.getCardCounterModel());
        }
        ButtonsLayoutView buttonsLayoutView = this.buttonsLayout;
        if (buttonsLayoutView != null) {
            buttonsLayoutView.setButtons(virtualQueueCardViewState.getCardButtons());
        }
        ConstraintLayout constraintLayout = this.headerContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.cardCounterView;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.bodyContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.loaderView;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        RecyclerView recyclerView = this.buttonsLayout;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.buttonsLayout;
        if (recyclerView2 != null) {
            recyclerView2.setPadding(getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.margin_normal), getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.margin_normal));
        }
        View view = this.horizontal_divider;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateVirtualQueueInQueueYourTurn(VirtualQueueInQueueYourTurn virtualQueueCardViewState) throws NoWhenBranchMatchedException {
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
        CardCounterView cardCounterView = this.cardCounterView;
        if (cardCounterView != null) {
            cardCounterView.render(virtualQueueCardViewState.getCardCounterModel());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void renderVirtualQueueLeaveQueueLoading(VirtualQueueLeaveQueueLoading virtualQueueCardViewState) throws NoWhenBranchMatchedException {
        Integer background;
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
        ButtonsLayoutView buttonsLayoutView = this.buttonsLayout;
        if (buttonsLayoutView != null) {
            buttonsLayoutView.setButtons(virtualQueueCardViewState.getCardButtons());
        }
        ConstraintLayout constraintLayout = this.headerContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.cardCounterView;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.bodyContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.loaderView;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(0);
        }
        CardTitleSubtitleViewState cardHeaderModel = virtualQueueCardViewState.getCardHeaderModel();
        if (cardHeaderModel instanceof CardTitleSubtitle) {
            background = ((CardTitleSubtitle) cardHeaderModel).getBackground();
        } else {
            background = cardHeaderModel instanceof CardTitleSubtitleWithTextAppearance ? ((CardTitleSubtitleWithTextAppearance) cardHeaderModel).getBackground() : Integer.valueOf(R$drawable.bg_blue_gradient);
        }
        ConstraintLayout constraintLayout5 = this.screen_loader_container;
        if (constraintLayout5 != null) {
            constraintLayout5.setBackground(ContextCompat.getDrawable(getContext(), background != null ? background.intValue() : R$drawable.bg_blue_gradient));
        }
        ConstraintLayout constraintLayout6 = this.screen_loader_container;
        if (constraintLayout6 != null) {
            constraintLayout6.setPadding(getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R$dimen.virtual_queue_card_loading_padding), getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R$dimen.virtual_queue_card_loading_padding));
        }
        CommonLoaderView commonLoaderView = this.loaderView;
        if (commonLoaderView != null) {
            String string = getContext().getString(R$string.leaving_queue);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            commonLoaderView.setLoaderText(string);
        }
        TextView textView = this.common_loader_textView;
        if (textView != null) {
            textView.setTextAppearance(R$style.Polaris_TextAvenir_C_2_W);
        }
        ProgressWheel progressWheel = this.common_loader_progress_wheel;
        if (progressWheel != null) {
            progressWheel.setSpinnerColor(ContextCompat.getColor(getContext(), R.color.white));
        }
        RecyclerView recyclerView = this.buttonsLayout;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.buttonsLayout;
        if (recyclerView2 != null) {
            recyclerView2.setPadding(getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.margin_normal), getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.margin_normal));
        }
        View view = this.horizontal_divider;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateVirtualQueueLeaveQueueLoading(VirtualQueueLeaveQueueLoading virtualQueueCardViewState) throws NoWhenBranchMatchedException {
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
        ButtonsLayoutView buttonsLayoutView = this.buttonsLayout;
        if (buttonsLayoutView != null) {
            buttonsLayoutView.setButtons(virtualQueueCardViewState.getCardButtons());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void renderVirtualQueueInQueue(VirtualQueueInQueue virtualQueueCardViewState) throws NoWhenBranchMatchedException {
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
        CardCounterView cardCounterView = this.cardCounterView;
        if (cardCounterView != null) {
            cardCounterView.render(virtualQueueCardViewState.getCardCounterModel());
        }
        ButtonsLayoutView buttonsLayoutView = this.buttonsLayout;
        if (buttonsLayoutView != null) {
            buttonsLayoutView.setButtons(virtualQueueCardViewState.getCardButtons());
        }
        ConstraintLayout constraintLayout = this.headerContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.cardCounterView;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.bodyContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.loaderView;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        RecyclerView recyclerView = this.buttonsLayout;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.buttonsLayout;
        if (recyclerView2 != null) {
            recyclerView2.setPadding(getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.margin_normal), getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.margin_normal));
        }
        View view = this.horizontal_divider;
        if (view != null) {
            view.setVisibility(0);
        }
        ConstraintLayout constraintLayout5 = this.tickerContainer;
        if (constraintLayout5 != null) {
            constraintLayout5.post(new Runnable() { // from class: com.go.disney.disneycruise.common.view.VirtualQueueCardView$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    VirtualQueueCardView.renderVirtualQueueInQueue$lambda$0(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderVirtualQueueInQueue$lambda$0(VirtualQueueCardView virtualQueueCardView) {
        ConstraintLayout constraintLayout = virtualQueueCardView.tickerContainer;
        if (constraintLayout != null) {
            constraintLayout.sendAccessibilityEvent(8);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateVirtualQueueInQueue(VirtualQueueInQueue virtualQueueCardViewState) throws NoWhenBranchMatchedException {
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
        CardCounterView cardCounterView = this.cardCounterView;
        if (cardCounterView != null) {
            cardCounterView.render(virtualQueueCardViewState.getCardCounterModel());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void renderVirtualQueueClosed(VirtualQueueClosed virtualQueueCardViewState) throws NoWhenBranchMatchedException {
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
        CardTitleSubtitleView cardTitleSubtitleView2 = this.bodyContainer;
        if (cardTitleSubtitleView2 != null) {
            cardTitleSubtitleView2.render(virtualQueueCardViewState.getCardBodyModel());
        }
        ButtonsLayoutView buttonsLayoutView = this.buttonsLayout;
        if (buttonsLayoutView != null) {
            buttonsLayoutView.setButtons(virtualQueueCardViewState.getCardButtons());
        }
        ConstraintLayout constraintLayout = this.headerContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.cardCounterView;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.bodyContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(0);
        }
        ConstraintLayout constraintLayout4 = this.loaderView;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        RecyclerView recyclerView = this.buttonsLayout;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.buttonsLayout;
        if (recyclerView2 != null) {
            recyclerView2.setPadding(getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.margin_normal));
        }
        View view = this.horizontal_divider;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private final void updateVirtualQueueClosed(VirtualQueueClosed virtualQueueCardViewState) {
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
        CardTitleSubtitleView cardTitleSubtitleView2 = this.bodyContainer;
        if (cardTitleSubtitleView2 != null) {
            cardTitleSubtitleView2.render(virtualQueueCardViewState.getCardBodyModel());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void renderVirtualQueueJoinQueueLoading(VirtualQueueJoinQueueLoading virtualQueueCardViewState) throws NoWhenBranchMatchedException {
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
        ButtonsLayoutView buttonsLayoutView = this.buttonsLayout;
        if (buttonsLayoutView != null) {
            buttonsLayoutView.setButtons(virtualQueueCardViewState.getCardButtons());
        }
        ConstraintLayout constraintLayout = this.headerContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.cardCounterView;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.bodyContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(8);
        }
        ConstraintLayout constraintLayout4 = this.loaderView;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(0);
        }
        ConstraintLayout constraintLayout5 = this.screen_loader_container;
        if (constraintLayout5 != null) {
            constraintLayout5.setBackground(null);
        }
        CommonLoaderView commonLoaderView = this.loaderView;
        if (commonLoaderView != null) {
            commonLoaderView.setLoaderText("");
        }
        ConstraintLayout constraintLayout6 = this.screen_loader_container;
        if (constraintLayout6 != null) {
            constraintLayout6.setPadding(getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.margin_normal), getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.margin_normal));
        }
        RecyclerView recyclerView = this.buttonsLayout;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.buttonsLayout;
        if (recyclerView2 != null) {
            recyclerView2.setPadding(getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.margin_normal));
        }
        ProgressWheel progressWheel = this.common_loader_progress_wheel;
        if (progressWheel != null) {
            progressWheel.post(new Runnable() { // from class: com.go.disney.disneycruise.common.view.VirtualQueueCardView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    VirtualQueueCardView.renderVirtualQueueJoinQueueLoading$lambda$2(this.f$0);
                }
            });
        }
        View view = this.horizontal_divider;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderVirtualQueueJoinQueueLoading$lambda$2(VirtualQueueCardView virtualQueueCardView) {
        ProgressWheel progressWheel = virtualQueueCardView.common_loader_progress_wheel;
        if (progressWheel != null) {
            progressWheel.setContentDescription(progressWheel.getResources().getString(R$string.accessibility_dashboard_vq_component_loading));
            progressWheel.sendAccessibilityEvent(32768);
        }
    }

    private final void updateVirtualQueueJoinQueueLoading(VirtualQueueJoinQueueLoading virtualQueueCardViewState) {
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void renderVirtualQueueActive(VirtualQueueActive virtualQueueCardViewState) throws NoWhenBranchMatchedException {
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
        CardTitleSubtitleView cardTitleSubtitleView2 = this.bodyContainer;
        if (cardTitleSubtitleView2 != null) {
            cardTitleSubtitleView2.render(virtualQueueCardViewState.getCardBodyModel());
        }
        ButtonsLayoutView buttonsLayoutView = this.buttonsLayout;
        if (buttonsLayoutView != null) {
            buttonsLayoutView.setButtons(virtualQueueCardViewState.getCardButtons());
        }
        ConstraintLayout constraintLayout = this.headerContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.cardCounterView;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.bodyContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(0);
        }
        ConstraintLayout constraintLayout4 = this.loaderView;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        RecyclerView recyclerView = this.buttonsLayout;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.buttonsLayout;
        if (recyclerView2 != null) {
            recyclerView2.setPadding(getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.margin_normal));
        }
        View view = this.horizontal_divider;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private final void updateVirtualQueueActive(VirtualQueueActive virtualQueueCardViewState) {
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
        CardTitleSubtitleView cardTitleSubtitleView2 = this.bodyContainer;
        if (cardTitleSubtitleView2 != null) {
            cardTitleSubtitleView2.render(virtualQueueCardViewState.getCardBodyModel());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void renderVirtualQueueUpcoming(VirtualQueueUpcoming virtualQueueCardViewState) throws NoWhenBranchMatchedException {
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
        CardTitleSubtitleView cardTitleSubtitleView2 = this.bodyContainer;
        if (cardTitleSubtitleView2 != null) {
            cardTitleSubtitleView2.render(virtualQueueCardViewState.getCardBodyModel());
        }
        ButtonsLayoutView buttonsLayoutView = this.buttonsLayout;
        if (buttonsLayoutView != null) {
            buttonsLayoutView.setButtons(virtualQueueCardViewState.getCardButtons());
        }
        ConstraintLayout constraintLayout = this.headerContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.cardCounterView;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        ConstraintLayout constraintLayout3 = this.bodyContainer;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(0);
        }
        ConstraintLayout constraintLayout4 = this.loaderView;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(8);
        }
        RecyclerView recyclerView = this.buttonsLayout;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        RecyclerView recyclerView2 = this.buttonsLayout;
        if (recyclerView2 != null) {
            recyclerView2.setPadding(getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.no_margin), getResources().getDimensionPixelSize(R.dimen.margin_normal));
        }
        View view = this.horizontal_divider;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private final void updateVirtualQueueUpcoming(VirtualQueueUpcoming virtualQueueCardViewState) {
        CardTitleSubtitleView cardTitleSubtitleView = this.headerContainer;
        if (cardTitleSubtitleView != null) {
            cardTitleSubtitleView.render(virtualQueueCardViewState.getCardHeaderModel());
        }
        CardTitleSubtitleView cardTitleSubtitleView2 = this.bodyContainer;
        if (cardTitleSubtitleView2 != null) {
            cardTitleSubtitleView2.render(virtualQueueCardViewState.getCardBodyModel());
        }
    }

    public final Boolean playIntroAnimation() {
        CardCounterView cardCounterView = this.cardCounterView;
        if (cardCounterView != null) {
            return CardCounterView.playIntroAnimation$default(cardCounterView, 0, false, 3, null);
        }
        return null;
    }
}
