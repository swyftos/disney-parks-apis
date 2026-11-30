package com.disney.wdpro.mmdp.partyselection.adapter;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.AnimationConstant;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import com.disney.wdpro.mmdp.common.ui.MmdpDisneyCheckBox;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.model.guests.MmdpGuest;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassThemeAsset;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$ViewHolder;", "Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$Model;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$ViewHolder;Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$Model;)V", "Companion", "Model", "ViewHolder", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class GuestSelectionRowDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final long DURATION_GUEST_NAME_FADE = 300;
    public static final long DURATION_PASS_FADE = 500;
    public static final long DURATION_PASS_PLACEHOLDER_EXPANSION = 300;
    public static final int VIEW_TYPE = 304;

    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0014J\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010 \u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010#\u001a\n \u001f*\u0004\u0018\u00010\"0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010&\u001a\n \u001f*\u0004\u0018\u00010%0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010)\u001a\n \u001f*\u0004\u0018\u00010(0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010+\u001a\n \u001f*\u0004\u0018\u00010(0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u001c\u0010,\u001a\n \u001f*\u0004\u0018\u00010(0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u001c\u0010.\u001a\n \u001f*\u0004\u0018\u00010-0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00101\u001a\n \u001f*\u0004\u0018\u000100008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R$\u00103\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u0010\u001dR\u001b\u0010<\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010?¨\u0006A"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "", "checked", "", "onCheckBoxStateChanged", "(Z)V", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassThemeAsset;", "themeAsset", "", "placeholderDrawable", "styleGuestPass", "(Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassThemeAsset;I)V", "show", "showGuestPass", "animateCardHide", "()V", "animateCardReveal", "onAnimationStart", "onAnimationEnd", "disableItemView", "enableItemView", "Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$Model;", "newModel", "bind", "(Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$Model;)V", "Landroidx/cardview/widget/CardView;", "kotlin.jvm.PlatformType", "mmdpGuestPassLayout", "Landroidx/cardview/widget/CardView;", "Lcom/disney/wdpro/mmdp/common/ui/MmdpDisneyCheckBox;", "guestCheckedBox", "Lcom/disney/wdpro/mmdp/common/ui/MmdpDisneyCheckBox;", "Landroid/widget/FrameLayout;", "changeThemeContainer", "Landroid/widget/FrameLayout;", "Landroid/widget/TextView;", "guestName", "Landroid/widget/TextView;", "changeThemeBtn", "passGuestName", "Landroidx/constraintlayout/widget/ConstraintLayout;", "guestActionsContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/ImageView;", "passImage", "Landroid/widget/ImageView;", "model", "Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$Model;", "getModel", "()Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$Model;", "setModel", "defaultBottomBarBackground$delegate", "Lkotlin/Lazy;", "getDefaultBottomBarBackground", "()I", "defaultBottomBarBackground", "Landroid/view/View$OnClickListener;", "onGuestNameClicked", "Landroid/view/View$OnClickListener;", "onChangeThemeClicked", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGuestSelectionRowDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestSelectionRowDA.kt\ncom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$ViewHolder\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n*L\n1#1,289:1\n29#2:290\n85#2,18:291\n29#2:309\n85#2,18:310\n*S KotlinDebug\n*F\n+ 1 GuestSelectionRowDA.kt\ncom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$ViewHolder\n*L\n215#1:290\n215#1:291,18\n248#1:309\n248#1:310,18\n*E\n"})
    public static final class ViewHolder extends RecyclerView.g0 {
        private final TextView changeThemeBtn;
        private final FrameLayout changeThemeContainer;

        /* JADX INFO: renamed from: defaultBottomBarBackground$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy defaultBottomBarBackground;
        private final ConstraintLayout guestActionsContainer;
        private final MmdpDisneyCheckBox guestCheckedBox;
        private final TextView guestName;
        private final CardView mmdpGuestPassLayout;

        @Nullable
        private Model model;

        @NotNull
        private final View.OnClickListener onChangeThemeClicked;

        @NotNull
        private final View.OnClickListener onGuestNameClicked;
        private final TextView passGuestName;
        private final ImageView passImage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Type inference failed for: r6v7, types: [android.view.View, android.widget.CompoundButton, com.disney.wdpro.mmdp.common.ui.MmdpDisneyCheckBox] */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mmdp_guest_selection_row, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.mmdpGuestPassLayout = ((RecyclerView.g0) this).itemView.findViewById(R.id.mmdpGuestPassLayout);
            ?? r6 = (MmdpDisneyCheckBox) ((RecyclerView.g0) this).itemView.findViewById(R.id.guestCheckedBox);
            this.guestCheckedBox = r6;
            FrameLayout frameLayout = (FrameLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.changeThemeContainer);
            this.changeThemeContainer = frameLayout;
            TextView textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.guestName);
            this.guestName = textView;
            this.changeThemeBtn = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.changeThemeBtn);
            this.passGuestName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.passGuestName);
            this.guestActionsContainer = ((RecyclerView.g0) this).itemView.findViewById(R.id.guestActionsContainer);
            this.passImage = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.passImage);
            this.defaultBottomBarBackground = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mmdp.partyselection.adapter.a
                public final Object invoke() {
                    return Integer.valueOf(GuestSelectionRowDA.ViewHolder.defaultBottomBarBackground_delegate$lambda$0(this.a));
                }
            });
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.mmdp.partyselection.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GuestSelectionRowDA.ViewHolder.onGuestNameClicked$lambda$0(this.a, view);
                }
            };
            this.onGuestNameClicked = onClickListener;
            View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.disney.wdpro.mmdp.partyselection.adapter.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GuestSelectionRowDA.ViewHolder.onChangeThemeClicked$lambda$0(this.a, view);
                }
            };
            this.onChangeThemeClicked = onClickListener2;
            r6.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.mmdp.partyselection.adapter.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GuestSelectionRowDA.ViewHolder._init_$lambda$0(this.a, view);
                }
            });
            r6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.mmdp.partyselection.adapter.e
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    GuestSelectionRowDA.ViewHolder._init_$lambda$1(this.a, compoundButton, z);
                }
            });
            Intrinsics.checkNotNullExpressionValue(frameLayout, "changeThemeContainer");
            ViewExtensionsKt.setOnDebouncedClickListener(frameLayout, onClickListener2);
            Intrinsics.checkNotNullExpressionValue(textView, "guestName");
            ViewExtensionsKt.setOnDebouncedClickListener(textView, onClickListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(ViewHolder viewHolder, View view) {
            viewHolder.onCheckBoxStateChanged(viewHolder.guestCheckedBox.isChecked());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(ViewHolder viewHolder, CompoundButton compoundButton, boolean z) {
            Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
            viewHolder.onCheckBoxStateChanged(z);
        }

        private final void animateCardHide() {
            final View view = ((RecyclerView.g0) this).itemView;
            onAnimationStart();
            this.mmdpGuestPassLayout.animate().alpha(AnimationConstant.ALPHA_TRANSPARENT).setDuration(500L).withEndAction(new Runnable() { // from class: com.disney.wdpro.mmdp.partyselection.adapter.i
                @Override // java.lang.Runnable
                public final void run() {
                    GuestSelectionRowDA.ViewHolder.animateCardHide$lambda$0$0(view, this);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void animateCardHide$lambda$0$0(final View view, final ViewHolder viewHolder) {
            int height = view.getHeight();
            viewHolder.guestName.setVisibility(0);
            viewHolder.mmdpGuestPassLayout.setVisibility(8);
            viewHolder.guestName.setAlpha(AnimationConstant.ALPHA_TRANSPARENT);
            view.measure(View.MeasureSpec.makeMeasureSpec(((RecyclerView.g0) viewHolder).itemView.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, view.getMeasuredHeight());
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.mmdp.partyselection.adapter.h
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    GuestSelectionRowDA.ViewHolder.animateCardHide$lambda$0$0$0$0(view, valueAnimator);
                }
            });
            Intrinsics.checkNotNull(valueAnimatorOfInt);
            valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.mmdp.partyselection.adapter.GuestSelectionRowDA$ViewHolder$animateCardHide$lambda$0$0$0$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    view.getLayoutParams().height = -2;
                    view.requestLayout();
                    viewHolder.guestName.animate().alpha(1.0f).setDuration(300L).withEndAction(new k(viewHolder)).start();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
            valueAnimatorOfInt.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void animateCardHide$lambda$0$0$0$0(View view, ValueAnimator valueAnimator) {
            Intrinsics.checkNotNullParameter(valueAnimator, "heightAnimator");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            view.requestLayout();
        }

        private final void animateCardReveal() {
            onAnimationStart();
            this.guestName.animate().alpha(AnimationConstant.ALPHA_TRANSPARENT).setDuration(300L).withEndAction(new Runnable() { // from class: com.disney.wdpro.mmdp.partyselection.adapter.j
                @Override // java.lang.Runnable
                public final void run() {
                    GuestSelectionRowDA.ViewHolder.animateCardReveal$lambda$0(this.a);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void animateCardReveal$lambda$0(final ViewHolder viewHolder) {
            final View view = ((RecyclerView.g0) viewHolder).itemView;
            int height = view.getHeight();
            viewHolder.guestName.setVisibility(8);
            viewHolder.mmdpGuestPassLayout.setVisibility(0);
            viewHolder.mmdpGuestPassLayout.setAlpha(AnimationConstant.ALPHA_TRANSPARENT);
            view.measure(View.MeasureSpec.makeMeasureSpec(((RecyclerView.g0) viewHolder).itemView.getWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, view.getMeasuredHeight());
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.disney.wdpro.mmdp.partyselection.adapter.f
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    GuestSelectionRowDA.ViewHolder.animateCardReveal$lambda$0$0$0$0(view, valueAnimator);
                }
            });
            Intrinsics.checkNotNull(valueAnimatorOfInt);
            valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.mmdp.partyselection.adapter.GuestSelectionRowDA$ViewHolder$animateCardReveal$lambda$0$0$0$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    view.getLayoutParams().height = -2;
                    view.requestLayout();
                    viewHolder.mmdpGuestPassLayout.animate().alpha(1.0f).setDuration(500L).withEndAction(new k(viewHolder)).start();
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
            valueAnimatorOfInt.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void animateCardReveal$lambda$0$0$0$0(View view, ValueAnimator valueAnimator) {
            Intrinsics.checkNotNullParameter(valueAnimator, "heightAnimator");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            view.requestLayout();
        }

        /* JADX INFO: Access modifiers changed from: private */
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
        public static final Unit bind$lambda$0$0(ViewHolder viewHolder, View view, Model model) {
            if (com.disney.wdpro.support.util.b.u(((RecyclerView.g0) viewHolder).itemView.getContext()).z()) {
                AppCompatCheckBox appCompatCheckBox = viewHolder.guestCheckedBox;
                appCompatCheckBox.setChecked(!appCompatCheckBox.isChecked());
                view.setContentDescription(viewHolder.guestCheckedBox.isChecked() ? model.getCheckedStateContentDescription() : model.getUncheckedStateContentDescription());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int defaultBottomBarBackground_delegate$lambda$0(ViewHolder viewHolder) {
            return androidx.core.content.a.getColor(((RecyclerView.g0) viewHolder).itemView.getContext(), R.color.mmdp_card_placeholder_color);
        }

        private final void disableItemView() {
            ((RecyclerView.g0) this).itemView.setEnabled(false);
            this.guestCheckedBox.setEnabled(false);
            TextView textView = this.guestName;
            Intrinsics.checkNotNullExpressionValue(textView, "guestName");
            ViewExtensionsKt.setOnDebouncedClickListener(textView, null);
        }

        private final void enableItemView() {
            ((RecyclerView.g0) this).itemView.setEnabled(true);
            this.guestCheckedBox.setEnabled(true);
            TextView textView = this.guestName;
            Intrinsics.checkNotNullExpressionValue(textView, "guestName");
            ViewExtensionsKt.setOnDebouncedClickListener(textView, this.onGuestNameClicked);
        }

        private final int getDefaultBottomBarBackground() {
            return ((Number) this.defaultBottomBarBackground.getValue()).intValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onAnimationEnd() {
            this.guestCheckedBox.setViewTogglingInProcess(false);
            enableItemView();
        }

        private final void onAnimationStart() {
            this.guestCheckedBox.setViewTogglingInProcess(true);
            disableItemView();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onChangeThemeClicked$lambda$0(ViewHolder viewHolder, View view) {
            Function1<Model, Unit> changeThemeListener;
            Model model = viewHolder.model;
            if (model == null || (changeThemeListener = model.getChangeThemeListener()) == null) {
                return;
            }
            changeThemeListener.invoke(model);
        }

        private final void onCheckBoxStateChanged(boolean checked) {
            Model model = this.model;
            if (model == null || model.getSelectedForProvision() == checked) {
                return;
            }
            model.setSelectedForProvision(checked);
            Function1<Model, Unit> selectionListener = model.getSelectionListener();
            if (selectionListener != null) {
                selectionListener.invoke(model);
            }
            showGuestPass(checked);
        }

        /* JADX INFO: Access modifiers changed from: private */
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
        public static final void onGuestNameClicked$lambda$0(ViewHolder viewHolder, View view) {
            if (viewHolder.model != null) {
                AppCompatCheckBox appCompatCheckBox = viewHolder.guestCheckedBox;
                appCompatCheckBox.setChecked(!appCompatCheckBox.isChecked());
            }
        }

        private final void showGuestPass(boolean show) {
            MmdpUiPass pass;
            MmdpGuest owner;
            if (!show) {
                TextView textView = this.guestName;
                Model model = this.model;
                textView.setText((model == null || (pass = model.getPass()) == null || (owner = pass.getOwner()) == null) ? null : owner.getName());
                animateCardHide();
                return;
            }
            Model model2 = this.model;
            if (model2 != null) {
                this.passGuestName.setText(model2.getPass().getOwner().getName());
                styleGuestPass(model2.getPass().getTheme().getThemeAsset(), model2.getPlaceholderDrawable());
                animateCardReveal();
            }
        }

        private final void styleGuestPass(final MmdpPassThemeAsset themeAsset, int placeholderDrawable) {
            this.guestActionsContainer.setBackgroundColor(getDefaultBottomBarBackground());
            Picasso.get().load(themeAsset.getImageHolder().getUrlPath()).placeholder(placeholderDrawable).into(this.passImage, new Callback() { // from class: com.disney.wdpro.mmdp.partyselection.adapter.GuestSelectionRowDA$ViewHolder$styleGuestPass$1
                public void onError(Exception e) {
                }

                public void onSuccess() {
                    this.this$0.guestActionsContainer.setBackgroundColor(themeAsset.getColor());
                }
            });
        }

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
        public final void bind(@NotNull final Model newModel) {
            Intrinsics.checkNotNullParameter(newModel, "newModel");
            this.model = newModel;
            final View view = ((RecyclerView.g0) this).itemView;
            this.guestCheckedBox.setChecked(newModel.getSelectedForProvision());
            this.changeThemeContainer.setContentDescription(view.getContext().getString(R.string.content_description_with_button_role, newModel.getChangeThemeMmdpAccessibilityText().getAccessibilityText()));
            this.changeThemeBtn.setText(newModel.getChangeThemeMmdpAccessibilityText().getText());
            this.guestCheckedBox.setImportantForAccessibility(2);
            this.mmdpGuestPassLayout.setImportantForAccessibility(2);
            Intrinsics.checkNotNull(view);
            ViewExtensionsKt.setOnDebouncedClickListener$default(view, 0, new Function0() { // from class: com.disney.wdpro.mmdp.partyselection.adapter.g
                public final Object invoke() {
                    return GuestSelectionRowDA.ViewHolder.bind$lambda$0$0(this.a, view, newModel);
                }
            }, 1, null);
            if (newModel.getSelectedForProvision()) {
                styleGuestPass(newModel.getPass().getTheme().getThemeAsset(), newModel.getPlaceholderDrawable());
                view.setContentDescription(newModel.getCheckedStateContentDescription());
                this.guestName.setVisibility(8);
                this.guestName.setAlpha(AnimationConstant.ALPHA_TRANSPARENT);
                this.mmdpGuestPassLayout.setVisibility(0);
                this.mmdpGuestPassLayout.setAlpha(1.0f);
                this.passGuestName.setText(newModel.getPass().getOwner().getName());
            } else {
                this.guestName.setVisibility(0);
                this.guestName.setAlpha(1.0f);
                TextView textView = this.guestName;
                Intrinsics.checkNotNullExpressionValue(textView, "guestName");
                ViewExtensionsKt.setOnDebouncedClickListener(textView, this.onGuestNameClicked);
                this.mmdpGuestPassLayout.setVisibility(8);
                this.mmdpGuestPassLayout.setAlpha(AnimationConstant.ALPHA_TRANSPARENT);
                this.guestName.setText(newModel.getPass().getOwner().getName());
                view.setContentDescription(newModel.getUncheckedStateContentDescription());
            }
            if (newModel.getItemEnabled()) {
                enableItemView();
            } else {
                disableItemView();
            }
        }

        @Nullable
        public final Model getModel() {
            return this.model;
        }

        public final void setModel(@Nullable Model model) {
            this.model = model;
        }
    }

    @Inject
    public GuestSelectionRowDA() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u0001H\u0016J\u0010\u0010(\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u0001H\u0016J\b\u0010)\u001a\u00020\u0005H\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\tHÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\u0017\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u0017\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\t\u00101\u001a\u00020\u0010HÆ\u0003Ju\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u00103\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u000104HÖ\u0003J\t\u00105\u001a\u00020\u0005HÖ\u0001J\t\u00106\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001f\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"¨\u00067"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/adapter/GuestSelectionRowDA$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "pass", "Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass;", "placeholderDrawable", "", "changeThemeMmdpAccessibilityText", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "checkedStateContentDescription", "", "uncheckedStateContentDescription", "selectionListener", "Lkotlin/Function1;", "", "changeThemeListener", "itemEnabled", "", "<init>", "(Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass;ILcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V", "getPass", "()Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass;", "getPlaceholderDrawable", "()I", "getChangeThemeMmdpAccessibilityText", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getCheckedStateContentDescription", "()Ljava/lang/String;", "getUncheckedStateContentDescription", "getSelectionListener", "()Lkotlin/jvm/functions/Function1;", "getChangeThemeListener", "getItemEnabled", "()Z", "setItemEnabled", "(Z)V", "selectedForProvision", "getSelectedForProvision", "setSelectedForProvision", "compareContentTo", "other", "isTheSameAs", "getViewType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "hashCode", "toString", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {

        @Nullable
        private final Function1<Model, Unit> changeThemeListener;

        @NotNull
        private final MmdpAccessibilityText changeThemeMmdpAccessibilityText;

        @NotNull
        private final String checkedStateContentDescription;
        private boolean itemEnabled;

        @NotNull
        private final MmdpUiPass pass;
        private final int placeholderDrawable;
        private boolean selectedForProvision;

        @Nullable
        private final Function1<Model, Unit> selectionListener;

        @NotNull
        private final String uncheckedStateContentDescription;

        /* JADX WARN: Multi-variable type inference failed */
        public Model(@NotNull MmdpUiPass mmdpUiPass, int i, @NotNull MmdpAccessibilityText mmdpAccessibilityText, @NotNull String str, @NotNull String str2, @Nullable Function1<? super Model, Unit> function1, @Nullable Function1<? super Model, Unit> function2, boolean z) {
            Intrinsics.checkNotNullParameter(mmdpUiPass, "pass");
            Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "changeThemeMmdpAccessibilityText");
            Intrinsics.checkNotNullParameter(str, "checkedStateContentDescription");
            Intrinsics.checkNotNullParameter(str2, "uncheckedStateContentDescription");
            this.pass = mmdpUiPass;
            this.placeholderDrawable = i;
            this.changeThemeMmdpAccessibilityText = mmdpAccessibilityText;
            this.checkedStateContentDescription = str;
            this.uncheckedStateContentDescription = str2;
            this.selectionListener = function1;
            this.changeThemeListener = function2;
            this.itemEnabled = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, MmdpUiPass mmdpUiPass, int i, MmdpAccessibilityText mmdpAccessibilityText, String str, String str2, Function1 function1, Function1 function2, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mmdpUiPass = model.pass;
            }
            if ((i2 & 2) != 0) {
                i = model.placeholderDrawable;
            }
            if ((i2 & 4) != 0) {
                mmdpAccessibilityText = model.changeThemeMmdpAccessibilityText;
            }
            if ((i2 & 8) != 0) {
                str = model.checkedStateContentDescription;
            }
            if ((i2 & 16) != 0) {
                str2 = model.uncheckedStateContentDescription;
            }
            if ((i2 & 32) != 0) {
                function1 = model.selectionListener;
            }
            if ((i2 & 64) != 0) {
                function2 = model.changeThemeListener;
            }
            if ((i2 & 128) != 0) {
                z = model.itemEnabled;
            }
            Function1 function3 = function2;
            boolean z2 = z;
            String str3 = str2;
            Function1 function4 = function1;
            return model.copy(mmdpUiPass, i, mmdpAccessibilityText, str, str3, function4, function3, z2);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.pass.getTheme().getThemeId(), model.pass.getTheme().getThemeId()) && this.itemEnabled == model.itemEnabled;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MmdpUiPass getPass() {
            return this.pass;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPlaceholderDrawable() {
            return this.placeholderDrawable;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MmdpAccessibilityText getChangeThemeMmdpAccessibilityText() {
            return this.changeThemeMmdpAccessibilityText;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCheckedStateContentDescription() {
            return this.checkedStateContentDescription;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getUncheckedStateContentDescription() {
            return this.uncheckedStateContentDescription;
        }

        @Nullable
        public final Function1<Model, Unit> component6() {
            return this.selectionListener;
        }

        @Nullable
        public final Function1<Model, Unit> component7() {
            return this.changeThemeListener;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getItemEnabled() {
            return this.itemEnabled;
        }

        @NotNull
        public final Model copy(@NotNull MmdpUiPass pass, int placeholderDrawable, @NotNull MmdpAccessibilityText changeThemeMmdpAccessibilityText, @NotNull String checkedStateContentDescription, @NotNull String uncheckedStateContentDescription, @Nullable Function1<? super Model, Unit> selectionListener, @Nullable Function1<? super Model, Unit> changeThemeListener, boolean itemEnabled) {
            Intrinsics.checkNotNullParameter(pass, "pass");
            Intrinsics.checkNotNullParameter(changeThemeMmdpAccessibilityText, "changeThemeMmdpAccessibilityText");
            Intrinsics.checkNotNullParameter(checkedStateContentDescription, "checkedStateContentDescription");
            Intrinsics.checkNotNullParameter(uncheckedStateContentDescription, "uncheckedStateContentDescription");
            return new Model(pass, placeholderDrawable, changeThemeMmdpAccessibilityText, checkedStateContentDescription, uncheckedStateContentDescription, selectionListener, changeThemeListener, itemEnabled);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.pass, model.pass) && this.placeholderDrawable == model.placeholderDrawable && Intrinsics.areEqual(this.changeThemeMmdpAccessibilityText, model.changeThemeMmdpAccessibilityText) && Intrinsics.areEqual(this.checkedStateContentDescription, model.checkedStateContentDescription) && Intrinsics.areEqual(this.uncheckedStateContentDescription, model.uncheckedStateContentDescription) && Intrinsics.areEqual(this.selectionListener, model.selectionListener) && Intrinsics.areEqual(this.changeThemeListener, model.changeThemeListener) && this.itemEnabled == model.itemEnabled;
        }

        @Nullable
        public final Function1<Model, Unit> getChangeThemeListener() {
            return this.changeThemeListener;
        }

        @NotNull
        public final MmdpAccessibilityText getChangeThemeMmdpAccessibilityText() {
            return this.changeThemeMmdpAccessibilityText;
        }

        @NotNull
        public final String getCheckedStateContentDescription() {
            return this.checkedStateContentDescription;
        }

        public final boolean getItemEnabled() {
            return this.itemEnabled;
        }

        @NotNull
        public final MmdpUiPass getPass() {
            return this.pass;
        }

        public final int getPlaceholderDrawable() {
            return this.placeholderDrawable;
        }

        public final boolean getSelectedForProvision() {
            return this.selectedForProvision;
        }

        @Nullable
        public final Function1<Model, Unit> getSelectionListener() {
            return this.selectionListener;
        }

        @NotNull
        public final String getUncheckedStateContentDescription() {
            return this.uncheckedStateContentDescription;
        }

        public int getViewType() {
            return 304;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.pass.hashCode() * 31) + Integer.hashCode(this.placeholderDrawable)) * 31) + this.changeThemeMmdpAccessibilityText.hashCode()) * 31) + this.checkedStateContentDescription.hashCode()) * 31) + this.uncheckedStateContentDescription.hashCode()) * 31;
            Function1<Model, Unit> function1 = this.selectionListener;
            int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
            Function1<Model, Unit> function2 = this.changeThemeListener;
            return ((iHashCode2 + (function2 != null ? function2.hashCode() : 0)) * 31) + Boolean.hashCode(this.itemEnabled);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.pass.getId(), ((Model) other).pass.getId());
        }

        public final void setItemEnabled(boolean z) {
            this.itemEnabled = z;
        }

        public final void setSelectedForProvision(boolean z) {
            this.selectedForProvision = z;
        }

        @NotNull
        public String toString() {
            return "Model(pass=" + this.pass + ", placeholderDrawable=" + this.placeholderDrawable + ", changeThemeMmdpAccessibilityText=" + this.changeThemeMmdpAccessibilityText + ", checkedStateContentDescription=" + this.checkedStateContentDescription + ", uncheckedStateContentDescription=" + this.uncheckedStateContentDescription + ", selectionListener=" + this.selectionListener + ", changeThemeListener=" + this.changeThemeListener + ", itemEnabled=" + this.itemEnabled + ")";
        }

        public /* synthetic */ Model(MmdpUiPass mmdpUiPass, int i, MmdpAccessibilityText mmdpAccessibilityText, String str, String str2, Function1 function1, Function1 function2, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(mmdpUiPass, i, mmdpAccessibilityText, str, str2, (i2 & 32) != 0 ? null : function1, (i2 & 64) != 0 ? null : function2, (i2 & 128) != 0 ? true : z);
        }
    }
}
