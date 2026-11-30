package com.disney.wdpro.eservices_ui.resort.ui.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextSwitcher;
import android.widget.ViewSwitcher;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.databinding.ResortTravelPartyControlBinding;
import com.disney.wdpro.eservices_ui.resort.domain.TravelPartyMember;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAccessibilityUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001:\u0001\u001cB/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0012\u001a\u00020\u0013H\u0012J\u001e\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u0005H\u0016J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0005H\u0016J\u0012\u0010\u001a\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0092.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0092.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/views/TravelPartySection;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "roomNumber", "", "resortAccessibilityUtils", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAccessibilityUtils;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAccessibilityUtils;Landroid/util/AttributeSet;)V", "textSwitcher", "Landroid/widget/TextSwitcher;", "travelPartyParentLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "travelPartyCarousel", "Landroidx/recyclerview/widget/RecyclerView;", "setUpTravelPartyDescriptionWithRoomAnimation", "", "setTravelParty", "travelPartyMembers", "", "Lcom/disney/wdpro/eservices_ui/resort/domain/TravelPartyMember;", "travelPartyTitleText", "updateTitle", "setTravelPartyContentDescription", "contentDescription", "TravelPartyItemDecoration", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public class TravelPartySection extends LinearLayout {

    @NotNull
    private final ResortAccessibilityUtils resortAccessibilityUtils;

    @Nullable
    private final String roomNumber;
    private TextSwitcher textSwitcher;
    private RecyclerView travelPartyCarousel;
    private ConstraintLayout travelPartyParentLayout;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/views/TravelPartySection$TravelPartyItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$p;", "", "margin", "outsideMargin", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/views/TravelPartySection;II)V", "Landroid/graphics/Rect;", "outRect", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "", "getItemOffsets", "(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$c0;)V", "I", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TravelPartyItemDecoration extends RecyclerView.p {
        private final int margin;
        private final int outsideMargin;

        public TravelPartyItemDecoration(int i, int i2) {
            this.margin = i;
            this.outsideMargin = i2;
        }

        public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.c0 state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            if (parent.getChildAdapterPosition(view) == 0) {
                outRect.right = this.margin;
                outRect.left = this.outsideMargin;
            } else if (parent.getChildAdapterPosition(view) == state.b() - 1) {
                outRect.left = this.margin;
                outRect.right = this.outsideMargin;
            } else {
                int i = this.margin;
                outRect.left = i;
                outRect.right = i;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TravelPartySection(@NotNull Context context, @Nullable String str, @NotNull ResortAccessibilityUtils resortAccessibilityUtils) {
        this(context, str, resortAccessibilityUtils, null, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resortAccessibilityUtils, "resortAccessibilityUtils");
    }

    private void setUpTravelPartyDescriptionWithRoomAnimation() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.fade_in);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.fade_out);
        TextSwitcher textSwitcher = this.textSwitcher;
        TextSwitcher textSwitcher2 = null;
        if (textSwitcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textSwitcher");
            textSwitcher = null;
        }
        textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.eservices_ui.resort.ui.views.g
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                return TravelPartySection.setUpTravelPartyDescriptionWithRoomAnimation$lambda$0(this.a);
            }
        });
        TextSwitcher textSwitcher3 = this.textSwitcher;
        if (textSwitcher3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textSwitcher");
            textSwitcher3 = null;
        }
        textSwitcher3.setInAnimation(animationLoadAnimation);
        TextSwitcher textSwitcher4 = this.textSwitcher;
        if (textSwitcher4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textSwitcher");
        } else {
            textSwitcher2 = textSwitcher4;
        }
        textSwitcher2.setOutAnimation(animationLoadAnimation2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View setUpTravelPartyDescriptionWithRoomAnimation$lambda$0(TravelPartySection travelPartySection) {
        AppCompatTextView appCompatTextView = new AppCompatTextView(travelPartySection.getContext());
        appCompatTextView.setTextAppearance(R.style.TWDCFont_Heavy_B1_D);
        return appCompatTextView;
    }

    public void setTravelParty(@NotNull List<TravelPartyMember> travelPartyMembers, @NotNull String travelPartyTitleText) {
        Intrinsics.checkNotNullParameter(travelPartyMembers, "travelPartyMembers");
        Intrinsics.checkNotNullParameter(travelPartyTitleText, "travelPartyTitleText");
        TextSwitcher textSwitcher = this.textSwitcher;
        View view = null;
        if (textSwitcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textSwitcher");
            textSwitcher = null;
        }
        textSwitcher.setCurrentText(travelPartyTitleText);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TravelPartyAdapter travelPartyAdapter = new TravelPartyAdapter(context, this.roomNumber, this.resortAccessibilityUtils);
        travelPartyAdapter.setTravelPartyMembers(travelPartyMembers);
        RecyclerView recyclerView = this.travelPartyCarousel;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("travelPartyCarousel");
            recyclerView = null;
        }
        recyclerView.setAdapter(travelPartyAdapter);
        View view2 = this.travelPartyCarousel;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("travelPartyCarousel");
        } else {
            view = view2;
        }
        view.setContentDescription(this.resortAccessibilityUtils.getTravelPartyCarouselContentDescription(this.roomNumber));
    }

    public void setTravelPartyContentDescription(@Nullable String contentDescription) {
        View view = this.travelPartyParentLayout;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("travelPartyParentLayout");
            view = null;
        }
        view.setContentDescription(contentDescription);
    }

    public void updateTitle(@NotNull String travelPartyTitleText) {
        Intrinsics.checkNotNullParameter(travelPartyTitleText, "travelPartyTitleText");
        TextSwitcher textSwitcher = this.textSwitcher;
        if (textSwitcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textSwitcher");
            textSwitcher = null;
        }
        textSwitcher.setText(travelPartyTitleText);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TravelPartySection(@NotNull Context context, @Nullable String str, @NotNull ResortAccessibilityUtils resortAccessibilityUtils, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resortAccessibilityUtils, "resortAccessibilityUtils");
        this.roomNumber = str;
        this.resortAccessibilityUtils = resortAccessibilityUtils;
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        ResortTravelPartyControlBinding resortTravelPartyControlBindingInflate = ResortTravelPartyControlBinding.inflate((LayoutInflater) systemService, this, true);
        Intrinsics.checkNotNullExpressionValue(resortTravelPartyControlBindingInflate, "inflate(...)");
        ConstraintLayout constraintLayout = resortTravelPartyControlBindingInflate.travelPartyLayout;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "travelPartyLayout");
        this.travelPartyParentLayout = constraintLayout;
        TextSwitcher textSwitcher = resortTravelPartyControlBindingInflate.travelPartyTitleSwitcher;
        Intrinsics.checkNotNullExpressionValue(textSwitcher, "travelPartyTitleSwitcher");
        this.textSwitcher = textSwitcher;
        RecyclerView recyclerView = resortTravelPartyControlBindingInflate.travelPartyCarousel;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "travelPartyCarousel");
        this.travelPartyCarousel = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("travelPartyCarousel");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        RecyclerView recyclerView3 = this.travelPartyCarousel;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("travelPartyCarousel");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.addItemDecoration(new TravelPartyItemDecoration((int) context.getResources().getDimension(R.dimen.margin_xsmall), (int) context.getResources().getDimension(R.dimen.margin_normal)));
        setUpTravelPartyDescriptionWithRoomAnimation();
    }

    public /* synthetic */ TravelPartySection(Context context, String str, ResortAccessibilityUtils resortAccessibilityUtils, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, resortAccessibilityUtils, (i & 8) != 0 ? null : attributeSet);
    }
}
