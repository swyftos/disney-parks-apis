package com.disney.wdpro.facilityui.fragments;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import co.HeaderModel;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 X2\u00020\u00012\u00020\u0002:\u0002YZB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010)R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00103\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010>R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\u0017\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010DR\u0016\u0010E\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010>R\u0016\u0010F\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001b\u0010N\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010)R\u001b\u0010Q\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010L\u001a\u0004\bP\u0010)R\u001b\u0010T\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010L\u001a\u0004\bS\u0010)R\u001b\u0010W\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010L\u001a\u0004\bV\u0010)¨\u0006["}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/n0;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/facilityui/fragments/x0;", "<init>", "()V", "Landroid/view/View;", "view", "", "m0", "(Landroid/view/View;)V", "Lco/f;", "headerModel", "o0", "(Lco/f;)V", "l0", "j0", "q0", "animateImageView", "removeImageView", "b0", "(Landroid/view/View;Landroid/view/View;)V", "k0", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "image", "p0", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getAnalyticsPageName", "()Ljava/lang/String;", "", "x", "()I", "J", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Lcom/disney/wdpro/facilityui/viewmodels/c2;", "genericMapViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/c2;", "Landroid/widget/TextView;", "toolbarTitle", "Landroid/widget/TextView;", "toolbarSubTitle", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rootContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "imagePlaceHolder", "imageHeaderGroup", "Landroid/view/View;", "Lcom/disney/wdpro/facilityui/fragments/n0$b;", "displayMode", "Lcom/disney/wdpro/facilityui/fragments/n0$b;", "titleHeight$delegate", "Lkotlin/Lazy;", "g0", "titleHeight", "subtitleHeight$delegate", "f0", "subtitleHeight", "headerImageBackgroundHeight$delegate", "c0", "headerImageBackgroundHeight", "headerImageContainerHeight$delegate", "e0", "headerImageContainerHeight", "Companion", "a", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n0 extends com.disney.wdpro.commons.f implements x0 {
    private static final long IMAGE_FADE_IN_ANIMATION_DURATION = 1000;

    @Nullable
    private b displayMode;
    private com.disney.wdpro.facilityui.viewmodels.c2 genericMapViewModel;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;
    private ImageView image;
    private View imageHeaderGroup;
    private TextView imagePlaceHolder;
    private ConstraintLayout rootContainer;
    private TextView toolbarSubTitle;
    private TextView toolbarTitle;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    /* JADX INFO: renamed from: titleHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy titleHeight = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.fragments.i0
        public final Object invoke() {
            return Integer.valueOf(n0.s0(this.a));
        }
    });

    /* JADX INFO: renamed from: subtitleHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy subtitleHeight = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.fragments.j0
        public final Object invoke() {
            return Integer.valueOf(n0.r0(this.a));
        }
    });

    /* JADX INFO: renamed from: headerImageBackgroundHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy headerImageBackgroundHeight = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.fragments.k0
        public final Object invoke() {
            return Integer.valueOf(n0.h0(this.a));
        }
    });

    /* JADX INFO: renamed from: headerImageContainerHeight$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy headerImageContainerHeight = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.facilityui.fragments.l0
        public final Object invoke() {
            return Integer.valueOf(n0.i0(this.a));
        }
    });

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/n0$b;", "", "<init>", "(Ljava/lang/String;I)V", "IMAGE", "TITLE", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        IMAGE,
        TITLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.TITLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/fragments/n0$d", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ View $removeImageView;
        final /* synthetic */ n0 this$0;

        d(View view, n0 n0Var) {
            this.$removeImageView = view;
            this.this$0 = n0Var;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.$removeImageView.setVisibility(8);
            com.disney.wdpro.facilityui.viewmodels.c2 c2Var = this.this$0.genericMapViewModel;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            c2Var.J0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class e implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00022\u000e\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/facilityui/fragments/n0$f", "Lcom/disney/wdpro/support/util/p;", "", "onSuccess", "()V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "onError", "(Ljava/lang/Exception;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements com.disney.wdpro.support.util.p {
        f() {
        }

        public void onError(Exception e) {
            n0.this.q0();
        }

        public void onSuccess() {
            n0.this.k0();
        }
    }

    private final void b0(View animateImageView, View removeImageView) {
        ArrayList arrayList = new ArrayList();
        animateImageView.setAlpha(0.0f);
        animateImageView.setVisibility(0);
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(animateImageView, (Property<View, Float>) property, animateImageView.getAlpha(), 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(removeImageView, (Property<View, Float>) property, removeImageView.getAlpha(), 0.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        arrayList.add(objectAnimatorOfFloat2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(1000L);
        animatorSet.addListener(new d(removeImageView, this));
        animatorSet.start();
    }

    private final int c0() {
        return ((Number) this.headerImageBackgroundHeight.getValue()).intValue();
    }

    private final int e0() {
        return ((Number) this.headerImageContainerHeight.getValue()).intValue();
    }

    private final int f0() {
        return ((Number) this.subtitleHeight.getValue()).intValue();
    }

    private final int g0() {
        return ((Number) this.titleHeight.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h0(n0 n0Var) {
        return n0Var.requireContext().getResources().getDimensionPixelSize(com.disney.wdpro.facilityui.g2.top_menu_bar_height);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i0(n0 n0Var) {
        return n0Var.requireContext().getResources().getDimensionPixelSize(com.disney.wdpro.facilityui.g2.curated_map_header_image_container_height);
    }

    private final void j0() {
        View view = this.imageHeaderGroup;
        TextView textView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageHeaderGroup");
            view = null;
        }
        view.setVisibility(8);
        ImageView imageView = this.image;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("image");
            imageView = null;
        }
        imageView.setVisibility(8);
        TextView textView2 = this.imagePlaceHolder;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imagePlaceHolder");
        } else {
            textView = textView2;
        }
        textView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k0() {
        ImageView imageView = this.image;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("image");
            imageView = null;
        }
        TextView textView2 = this.imagePlaceHolder;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imagePlaceHolder");
        } else {
            textView = textView2;
        }
        b0(imageView, textView);
    }

    private final void l0() {
        TextView textView = this.toolbarTitle;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarTitle");
            textView = null;
        }
        textView.setVisibility(8);
        TextView textView3 = this.toolbarSubTitle;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarSubTitle");
        } else {
            textView2 = textView3;
        }
        textView2.setVisibility(8);
    }

    private final void m0(View view) {
        ConstraintLayout constraintLayoutFindViewById = view.findViewById(com.disney.wdpro.facilityui.j2.root_container);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.rootContainer = constraintLayoutFindViewById;
        View viewFindViewById = view.findViewById(com.disney.wdpro.facilityui.j2.toolbarTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.toolbarTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(com.disney.wdpro.facilityui.j2.toolbarSubTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.toolbarSubTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(com.disney.wdpro.facilityui.j2.image_header_group);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.imageHeaderGroup = viewFindViewById3;
        View viewFindViewById4 = view.findViewById(com.disney.wdpro.facilityui.j2.image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.image = (ImageView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(com.disney.wdpro.facilityui.j2.image_placeholder);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.imagePlaceHolder = (TextView) viewFindViewById5;
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = this.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.l0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.m0
            public final Object invoke(Object obj) {
                return n0.n0(this.a, (HeaderModel) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n0(n0 n0Var, HeaderModel headerModel) {
        n0Var.o0(headerModel);
        return Unit.INSTANCE;
    }

    private final void o0(HeaderModel headerModel) {
        Text title;
        ImageDefinition headerImage;
        ImageDefinition headerImage2;
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var = null;
        String imageRef = (headerModel == null || (headerImage2 = headerModel.getHeaderImage()) == null) ? null : headerImage2.getImageRef();
        if (imageRef == null || imageRef.length() == 0) {
            this.displayMode = b.TITLE;
            View view = this.rootContainer;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                view = null;
            }
            view.setBackgroundColor(-1);
            j0();
            TextView textView = this.toolbarTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarTitle");
                textView = null;
            }
            textView.setVisibility(0);
            if (headerModel != null && (title = headerModel.getTitle()) != null) {
                TextView textView2 = this.toolbarTitle;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarTitle");
                    textView2 = null;
                }
                textView2.setText(title.getText());
                TextView textView3 = this.toolbarTitle;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarTitle");
                    textView3 = null;
                }
                String accessibilityText = title.getAccessibilityText();
                if (accessibilityText == null) {
                    accessibilityText = title.getText();
                }
                textView3.setContentDescription(accessibilityText);
            }
            Text subTitle = headerModel != null ? headerModel.getSubTitle() : null;
            if (subTitle != null) {
                TextView textView4 = this.toolbarSubTitle;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarSubTitle");
                    textView4 = null;
                }
                com.disney.wdpro.support.extensions.a.g(textView4, subTitle.getText(), 0, 2, (Object) null);
                TextView textView5 = this.toolbarSubTitle;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarSubTitle");
                    textView5 = null;
                }
                String accessibilityText2 = subTitle.getAccessibilityText();
                if (accessibilityText2 == null) {
                    accessibilityText2 = subTitle.getText();
                }
                textView5.setContentDescription(accessibilityText2);
            } else {
                TextView textView6 = this.toolbarSubTitle;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarSubTitle");
                    textView6 = null;
                }
                textView6.setVisibility(8);
            }
            com.disney.wdpro.facilityui.viewmodels.c2 c2Var2 = this.genericMapViewModel;
            if (c2Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var2 = null;
            }
            c2Var2.J0();
        } else {
            this.displayMode = b.IMAGE;
            l0();
            if (headerModel != null && (headerImage = headerModel.getHeaderImage()) != null) {
                p0(headerImage);
            }
            View view2 = this.imageHeaderGroup;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageHeaderGroup");
                view2 = null;
            }
            view2.setVisibility(0);
            View view3 = this.rootContainer;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootContainer");
                view3 = null;
            }
            view3.setBackgroundColor(0);
        }
        com.disney.wdpro.facilityui.viewmodels.c2 c2Var3 = this.genericMapViewModel;
        if (c2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var = c2Var3;
        }
        c2Var.E1();
    }

    private final void p0(ImageDefinition image) {
        ImageView imageView;
        TextView textView = this.imagePlaceHolder;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imagePlaceHolder");
            textView = null;
        }
        com.disney.wdpro.support.extensions.a.b(textView, image.getPlaceHolderPeptasia(), image.getPlaceHolderPeptasiaBackgroundColorHex(), image.getPlaceHolderPeptasiaColorHex());
        String imageRef = image.getImageRef();
        if (imageRef != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ImageView imageView2 = this.image;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("image");
                imageView = null;
            } else {
                imageView = imageView2;
            }
            com.disney.wdpro.support.util.r.m(contextRequireContext, imageRef, imageView, (Integer) null, new f(), 8, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0() {
        ImageView imageView = this.image;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("image");
            imageView = null;
        }
        imageView.setVisibility(8);
        View view = this.imageHeaderGroup;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageHeaderGroup");
            view = null;
        }
        view.setVisibility(0);
        TextView textView = this.imagePlaceHolder;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imagePlaceHolder");
            textView = null;
        }
        textView.setVisibility(0);
        TextView textView2 = this.imagePlaceHolder;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imagePlaceHolder");
            textView2 = null;
        }
        ImageView imageView3 = this.image;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("image");
        } else {
            imageView2 = imageView3;
        }
        b0(textView2, imageView2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r0(n0 n0Var) {
        return n0Var.requireContext().getResources().getDimensionPixelSize(com.disney.wdpro.facilityui.g2.map_subtitle_height);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s0(n0 n0Var) {
        return n0Var.requireContext().getResources().getDimensionPixelSize(com.disney.wdpro.facilityui.g2.map_title_height);
    }

    @Override // com.disney.wdpro.facilityui.fragments.x0
    public int J() {
        b bVar = this.displayMode;
        int i = bVar == null ? -1 : c.$EnumSwitchMapping$0[bVar.ordinal()];
        if (i == 1) {
            return e0();
        }
        if (i != 2) {
            return f0();
        }
        int iG0 = g0();
        TextView textView = this.toolbarSubTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarSubTitle");
            textView = null;
        }
        return iG0 + (textView.getVisibility() == 8 ? 0 : f0());
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.genericMapViewModel = (com.disney.wdpro.facilityui.viewmodels.c2) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(com.disney.wdpro.facilityui.viewmodels.c2.class);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(com.disney.wdpro.facilityui.l2.curated_map_header, container, false);
        Intrinsics.checkNotNull(viewInflate);
        m0(viewInflate);
        return viewInflate;
    }

    @Override // com.disney.wdpro.facilityui.fragments.x0
    public int x() {
        b bVar = this.displayMode;
        int i = bVar == null ? -1 : c.$EnumSwitchMapping$0[bVar.ordinal()];
        if (i == 1) {
            return c0();
        }
        if (i != 2) {
            return f0();
        }
        int iG0 = g0();
        TextView textView = this.toolbarSubTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarSubTitle");
            textView = null;
        }
        return iG0 + (textView.getVisibility() == 8 ? 0 : f0());
    }
}
