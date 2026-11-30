package com.disney.wdpro.opp.dine.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import iy.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ud.i0;
import ud.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0016\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u0011J\r\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010*R\u0014\u0010.\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010*R\u0014\u0010/\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00101\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u00103\u001a\u0002028\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00109¨\u0006;"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lud/j;", "composition", "", "k", "(Lud/j;)V", "m", "()V", "", "srcAnimation", "height", "width", "p", "(Lud/j;Ljava/lang/String;II)V", "Landroid/animation/AnimatorSet;", "n", "()Landroid/animation/AnimatorSet;", "j", "o", "Liy/n;", "binding", "Liy/n;", "Landroid/widget/TextView;", "labelTextView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/opp/dine/ui/widget/AnimatingIconView;", "iconView", "Lcom/disney/wdpro/opp/dine/ui/widget/AnimatingIconView;", "Landroid/view/View;", "mainView", "Landroid/view/View;", "collapsedSize", "I", "expandedSize", "expandedWithExtraSize", "iconMapHeight", "iconMapWidth", "mapReenterLottieFile", "Ljava/lang/String;", "mapFullLottieFile", "", "alphaDefaultValue", "F", "Lk70/d;", "contentDescriptionBuilder", "Lk70/d;", "mapReenterLottieComposition", "Lud/j;", "mapFullLottieComposition", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatingLabelView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatingLabelView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView\n+ 2 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n105#2,17:146\n105#2,17:164\n105#2,17:181\n105#2,17:198\n115#2,7:215\n1#3:163\n*S KotlinDebug\n*F\n+ 1 AnimatingLabelView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView\n*L\n75#1:146,17\n82#1:164,17\n89#1:181,17\n96#1:198,17\n129#1:215,7\n*E\n"})
public final class AnimatingLabelView extends FrameLayout {
    private final float alphaDefaultValue;
    private final n binding;
    private final int collapsedSize;
    private final k70.d contentDescriptionBuilder;
    private final int expandedSize;
    private final int expandedWithExtraSize;
    private final int iconMapHeight;
    private final int iconMapWidth;
    private final AnimatingIconView iconView;
    private final TextView labelTextView;
    private final View mainView;
    private j mapFullLottieComposition;
    private final String mapFullLottieFile;
    private j mapReenterLottieComposition;
    private final String mapReenterLottieFile;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt$addOnEndAnimationListener$1", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewAnimationExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt$addOnEndAnimationListener$1\n+ 2 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n+ 3 AnimatingLabelView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView\n*L\n1#1,201:1\n107#2:202\n76#3,4:203\n*E\n"})
    public static final class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            ViewExtKt.g(AnimatingLabelView.this.mainView);
            ViewExtKt.g(AnimatingLabelView.this.labelTextView);
            AnimatingLabelView.this.iconView.e();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt$addOnEndAnimationListener$1", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewAnimationExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt$addOnEndAnimationListener$1\n+ 2 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n+ 3 AnimatingLabelView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView\n*L\n1#1,201:1\n107#2:202\n82#3:203\n*E\n"})
    public static final class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            AnimatingLabelView.this.labelTextView.setAlpha(1.0f);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt$addOnEndAnimationListener$1", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewAnimationExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt$addOnEndAnimationListener$1\n+ 2 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n+ 3 AnimatingLabelView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView\n*L\n1#1,201:1\n107#2:202\n89#3:203\n*E\n"})
    public static final class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            AnimatingLabelView.this.m();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt$addOnEndAnimationListener$1", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewAnimationExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt$addOnEndAnimationListener$1\n+ 2 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt\n+ 3 AnimatingLabelView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView\n*L\n1#1,201:1\n107#2:202\n96#3:203\n*E\n"})
    public static final class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            AnimatingLabelView.this.labelTextView.setAlpha(0.0f);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView$e", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewAnimationExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewAnimationExtension.kt\ncom/disney/wdpro/opp/dine/ui/util/ViewAnimationExtensionKt$addOnEndAnimationListener$1\n+ 2 AnimatingLabelView.kt\ncom/disney/wdpro/opp/dine/ui/widget/AnimatingLabelView\n*L\n1#1,201:1\n129#2:202\n*E\n"})
    public static final class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            ViewExtKt.f(AnimatingLabelView.this.mainView);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatingLabelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(AnimatingLabelView animatingLabelView, j jVar) {
        animatingLabelView.mapReenterLottieComposition = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(AnimatingLabelView animatingLabelView, j jVar) {
        animatingLabelView.mapFullLottieComposition = jVar;
    }

    private final void k(j composition) {
        ViewExtKt.g(this.mainView);
        p(composition, this.mapReenterLottieFile, this.iconMapHeight, this.iconMapWidth);
        this.iconView.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(AnimatingLabelView animatingLabelView, j jVar) {
        animatingLabelView.mapReenterLottieComposition = jVar;
        if (jVar != null) {
            animatingLabelView.k(jVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        p(this.mapFullLottieComposition, this.mapFullLottieFile, this.iconMapHeight, this.iconMapWidth);
        this.iconView.d();
    }

    private final void p(j composition, String srcAnimation, int height, int width) {
        if (composition != null) {
            this.iconView.f(composition, height, width);
        } else {
            this.iconView.h(srcAnimation, height, width);
        }
    }

    public final void j() {
        j jVar = this.mapReenterLottieComposition;
        if (jVar != null) {
            k(jVar);
        } else {
            j.b.a(getContext(), this.mapReenterLottieFile, new i0() { // from class: com.disney.wdpro.opp.dine.ui.widget.c
                public final void a(j jVar2) {
                    AnimatingLabelView.l(this.a, jVar2);
                }
            });
        }
    }

    public final AnimatorSet n() {
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0);
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        valueAnimatorOfInt.addListener(new a());
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "apply(...)");
        ValueAnimator duration = u00.f.b(this.iconView, this.alphaDefaultValue, 1.0f).setDuration(300L);
        duration.setStartDelay(500L);
        Unit unit = Unit.INSTANCE;
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0);
        Intrinsics.checkNotNull(valueAnimatorOfInt2);
        valueAnimatorOfInt2.addListener(new b());
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt2, "apply(...)");
        ValueAnimator duration2 = u00.f.h(this.labelTextView, this.collapsedSize, this.expandedWithExtraSize).setDuration(800L);
        ValueAnimator duration3 = u00.f.h(this.labelTextView, this.expandedWithExtraSize, this.expandedSize).setDuration(200L);
        ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(0);
        Intrinsics.checkNotNull(valueAnimatorOfInt3);
        valueAnimatorOfInt3.addListener(new c());
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt3, "apply(...)");
        ValueAnimator duration4 = u00.f.h(this.labelTextView, this.expandedSize, this.expandedWithExtraSize).setDuration(200L);
        duration4.setStartDelay(2500L);
        ValueAnimator duration5 = u00.f.h(this.labelTextView, this.expandedWithExtraSize, this.collapsedSize).setDuration(300L);
        ValueAnimator valueAnimatorOfInt4 = ValueAnimator.ofInt(0);
        Intrinsics.checkNotNull(valueAnimatorOfInt4);
        valueAnimatorOfInt4.addListener(new d());
        Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt4, "apply(...)");
        animatorSet.playSequentially(valueAnimatorOfInt, duration, valueAnimatorOfInt2, duration2, duration3, valueAnimatorOfInt3, duration4, duration5, valueAnimatorOfInt4, u00.f.b(this.iconView, 1.0f, this.alphaDefaultValue).setDuration(500L));
        return animatorSet;
    }

    public final AnimatorSet o() {
        AnimatorSet animatorSetB = this.iconView.b();
        animatorSetB.addListener(new e());
        return animatorSetB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AnimatingLabelView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        n nVarC = n.c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(nVarC, "inflate(...)");
        this.binding = nVarC;
        TextView textView = nVarC.oppDineRestaurantIconLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "oppDineRestaurantIconLabel");
        this.labelTextView = textView;
        AnimatingIconView animatingIconView = nVarC.oppDineRestaurantIcon;
        Intrinsics.checkNotNullExpressionValue(animatingIconView, "oppDineRestaurantIcon");
        this.iconView = animatingIconView;
        FrameLayout root = nVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.mainView = root;
        this.collapsedSize = getResources().getDimensionPixelSize(rx.c.opp_dine_restaurant_icon_label_collapsed_size);
        this.expandedSize = getResources().getDimensionPixelSize(rx.c.opp_dine_restaurant_icon_label_expanded_size);
        this.expandedWithExtraSize = getResources().getDimensionPixelSize(rx.c.opp_dine_restaurant_icon_label_expanded_extra_size);
        this.iconMapHeight = getResources().getDimensionPixelSize(rx.c.opp_dine_restaurant_icon_map_height);
        this.iconMapWidth = getResources().getDimensionPixelSize(rx.c.opp_dine_restaurant_icon_map_width);
        this.mapReenterLottieFile = "lottie_anim/opp_dine_restaurant_icon_map_reenter.json";
        this.mapFullLottieFile = "lottie_anim/opp_dine_restaurant_icon_map_full.json";
        this.alphaDefaultValue = 0.75f;
        k70.d dVar = new k70.d(context);
        this.contentDescriptionBuilder = dVar;
        dVar.j(rx.j.opp_dine_restaurant_icon_map_label_content_description).j(rx.j.opp_dine_accessibility_button_suffix);
        root.setContentDescription(dVar.o());
        j.b.a(getContext(), "lottie_anim/opp_dine_restaurant_icon_map_reenter.json", new i0() { // from class: com.disney.wdpro.opp.dine.ui.widget.a
            public final void a(j jVar) {
                AnimatingLabelView.d(this.a, jVar);
            }
        });
        j.b.a(getContext(), "lottie_anim/opp_dine_restaurant_icon_map_full.json", new i0() { // from class: com.disney.wdpro.opp.dine.ui.widget.b
            public final void a(j jVar) {
                AnimatingLabelView.e(this.a, jVar);
            }
        });
    }

    public /* synthetic */ AnimatingLabelView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
