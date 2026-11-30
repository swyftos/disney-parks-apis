package com.disney.wdpro.mmdp.changetheme.adapter;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.images.views.scaling.MAProportionalScalingImageView;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.changetheme.custom.selection.ThemeDeselectionListener;
import com.disney.wdpro.mmdp.changetheme.model.ThemeCardModel;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0006\b\u0000\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0003'(&B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001e\u001a\u00020\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignCardViewHolder;", "Lcom/disney/wdpro/mmdp/changetheme/custom/selection/ThemeDeselectionListener;", "Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignSelectionListener;", "designSelectionListener", "<init>", "(Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignSelectionListener;)V", "Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;", "deselectedTheme", "", "notifyDesignDeselected", "(Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignCardViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignCardViewHolder;I)V", "item", "getItemPosition", "(Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;)I", "", "items", "setItemsAndNotify", "(Ljava/util/List;)V", "theme", "onThemeDeselected", "Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignSelectionListener;", "", "themeList", "Ljava/util/List;", "Companion", "DesignSelectionListener", "DesignCardViewHolder", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class HorizontalThemeCategoryAdapter extends RecyclerView.h<DesignCardViewHolder> implements ThemeDeselectionListener {
    public static final float CARD_DESIGN_SCALE = 0.9f;
    public static final long CARD_DESIGN_SCALE_ANIMATION_DURATION = 200;

    @NotNull
    private final DesignSelectionListener designSelectionListener;

    @NotNull
    private List<ThemeCardModel> themeList;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u001c\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\n \u0011*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignSelectionListener;", "designSelectionListener", "<init>", "(Landroid/view/ViewGroup;Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignSelectionListener;)V", "", "animateSelection", "()V", "Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;", "model", "bind", "(Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;)V", "Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignSelectionListener;", "Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalScalingImageView;", "kotlin.jvm.PlatformType", "guestPassDesign", "Lcom/disney/wdpro/ma/support/images/views/scaling/MAProportionalScalingImageView;", "Landroidx/cardview/widget/CardView;", "roundingContainer", "Landroidx/cardview/widget/CardView;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHorizontalThemeCategoryAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HorizontalThemeCategoryAdapter.kt\ncom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignCardViewHolder\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,114:1\n29#2:115\n85#2,18:116\n*S KotlinDebug\n*F\n+ 1 HorizontalThemeCategoryAdapter.kt\ncom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignCardViewHolder\n*L\n91#1:115\n91#1:116,18\n*E\n"})
    public static final class DesignCardViewHolder extends RecyclerView.g0 {

        @NotNull
        private final DesignSelectionListener designSelectionListener;
        private final MAProportionalScalingImageView guestPassDesign;
        private final CardView roundingContainer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DesignCardViewHolder(@NotNull ViewGroup viewGroup, @NotNull DesignSelectionListener designSelectionListener) {
            super(ViewExtensionsKt.inflate$default(viewGroup, R.layout.mmdp_item_change_design_card, false, 2, null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            Intrinsics.checkNotNullParameter(designSelectionListener, "designSelectionListener");
            this.designSelectionListener = designSelectionListener;
            this.guestPassDesign = ((RecyclerView.g0) this).itemView.findViewById(R.id.guestPassDesign);
            this.roundingContainer = ((RecyclerView.g0) this).itemView.findViewById(R.id.roundingContainer);
        }

        private final void animateSelection() {
            final View view = ((RecyclerView.g0) this).itemView;
            Property property = View.SCALE_X;
            PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) property, 1.0f, 0.9f);
            Property property2 = View.SCALE_Y;
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.roundingContainer, propertyValuesHolderOfFloat, PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 1.0f, 0.9f));
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new DecelerateInterpolator());
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "apply(...)");
            objectAnimatorOfPropertyValuesHolder.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.mmdp.changetheme.adapter.HorizontalThemeCategoryAdapter$DesignCardViewHolder$animateSelection$lambda$0$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    View view2 = view;
                    view2.setBackground(view2.getResources().getDrawable(R.drawable.mmdp_change_design_selection_border, view.getContext().getTheme()));
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
            ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(this.roundingContainer, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.9f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 0.9f, 1.0f));
            objectAnimatorOfPropertyValuesHolder2.setInterpolator(new AccelerateInterpolator());
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "apply(...)");
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(200L);
            animatorSet.play(objectAnimatorOfPropertyValuesHolder2).after(objectAnimatorOfPropertyValuesHolder);
            animatorSet.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0(ThemeCardModel themeCardModel, View view, DesignCardViewHolder designCardViewHolder) {
            themeCardModel.setSelected(true);
            view.setContentDescription(themeCardModel.getSelectedContentDescription());
            designCardViewHolder.designSelectionListener.onDesignSelected(themeCardModel);
            designCardViewHolder.animateSelection();
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final ThemeCardModel model) {
            Drawable drawable;
            Intrinsics.checkNotNullParameter(model, "model");
            final View view = ((RecyclerView.g0) this).itemView;
            Picasso.get().load(model.getImageHolder().getUrlPath()).placeholder(model.getPlaceholderDrawable()).into(this.guestPassDesign);
            if (model.getSelected()) {
                view.setContentDescription(model.getSelectedContentDescription());
                drawable = view.getResources().getDrawable(R.drawable.mmdp_change_design_selection_border, view.getContext().getTheme());
            } else {
                view.setContentDescription(model.getUnselectedContentDescription());
                drawable = null;
            }
            view.setBackground(drawable);
            Intrinsics.checkNotNull(view);
            ViewExtensionsKt.setOnDebouncedClickListener$default(view, 0, new Function0() { // from class: com.disney.wdpro.mmdp.changetheme.adapter.a
                public final Object invoke() {
                    return HorizontalThemeCategoryAdapter.DesignCardViewHolder.bind$lambda$0$0(model, view, this);
                }
            }, 1, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/changetheme/adapter/HorizontalThemeCategoryAdapter$DesignSelectionListener;", "", "onDesignSelected", "", "theme", "Lcom/disney/wdpro/mmdp/changetheme/model/ThemeCardModel;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface DesignSelectionListener {
        void onDesignSelected(@NotNull ThemeCardModel theme);
    }

    public HorizontalThemeCategoryAdapter(@NotNull DesignSelectionListener designSelectionListener) {
        Intrinsics.checkNotNullParameter(designSelectionListener, "designSelectionListener");
        this.designSelectionListener = designSelectionListener;
        this.themeList = new ArrayList();
    }

    private final void notifyDesignDeselected(ThemeCardModel deselectedTheme) {
        if (this.themeList.contains(deselectedTheme)) {
            notifyItemChanged(this.themeList.indexOf(deselectedTheme));
        }
    }

    public int getItemCount() {
        return this.themeList.size();
    }

    public final int getItemPosition(@NotNull ThemeCardModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.themeList.indexOf(item);
    }

    @Override // com.disney.wdpro.mmdp.changetheme.custom.selection.ThemeDeselectionListener
    public void onThemeDeselected(@NotNull ThemeCardModel theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        notifyDesignDeselected(theme);
    }

    public final void setItemsAndNotify(@NotNull List<ThemeCardModel> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.themeList.clear();
        this.themeList.addAll(items);
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull DesignCardViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.themeList.get(position));
    }

    @NotNull
    public DesignCardViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new DesignCardViewHolder(parent, this.designSelectionListener);
    }
}
