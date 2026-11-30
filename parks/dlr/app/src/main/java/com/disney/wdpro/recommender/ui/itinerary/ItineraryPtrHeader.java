package com.disney.wdpro.recommender.ui.itinerary;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J/\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\u0017R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001b\u0010A\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010=¨\u0006B"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryPtrHeader;", "Landroid/widget/FrameLayout;", "Le80/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initView", "()V", "", "fromPrepareRefresh", "startRefreshAnimation", "(Z)V", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;", "frame", "onUIRefreshPrepare", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;)V", "onUIRefreshBegin", "onUIRefreshComplete", "isUnderTouch", "", "status", "Lcom/disney/wdpro/support/widget/pull_to_refresh/indicator/a;", "ptrIndicator", "onUIPositionChange", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;ZBLcom/disney/wdpro/support/widget/pull_to_refresh/indicator/a;)V", "onUIReset", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Landroid/widget/TextView;", "messageTextView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "ptrLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Ljava/util/Date;", "lastUpdate", "Ljava/util/Date;", "Ljava/text/SimpleDateFormat;", "ptrDateFormat$delegate", "Lkotlin/Lazy;", "getPtrDateFormat", "()Ljava/text/SimpleDateFormat;", "ptrDateFormat", "ptrTimeFormat$delegate", "getPtrTimeFormat", "ptrTimeFormat", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ItineraryPtrHeader extends FrameLayout implements e80.c {
    public static final int $stable = 8;

    @Nullable
    private Date lastUpdate;
    private TextView messageTextView;

    /* JADX INFO: renamed from: ptrDateFormat$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy ptrDateFormat;
    private VistaRadialLoader ptrLoader;

    /* JADX INFO: renamed from: ptrTimeFormat$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy ptrTimeFormat;

    @Nullable
    private RecommenderThemer recommenderThemer;

    @Inject
    public x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItineraryPtrHeader(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        RecommenderComponentProvider applicationContext = getContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        this.ptrDateFormat = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.k
            public final Object invoke() {
                return ItineraryPtrHeader.ptrDateFormat_delegate$lambda$0();
            }
        });
        this.ptrTimeFormat = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.l
            public final Object invoke() {
                return ItineraryPtrHeader.ptrTimeFormat_delegate$lambda$0();
            }
        });
        initView();
    }

    private final SimpleDateFormat getPtrDateFormat() {
        return (SimpleDateFormat) this.ptrDateFormat.getValue();
    }

    private final SimpleDateFormat getPtrTimeFormat() {
        return (SimpleDateFormat) this.ptrTimeFormat.getValue();
    }

    private final void initView() {
        VistaRadialLoader vistaRadialLoader = null;
        View viewInflate = View.inflate(getContext(), R.layout.itinerary_dayview_ptr_header, null);
        View viewFindViewById = viewInflate.findViewById(R.id.ptr_loading_message);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.messageTextView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.ptr_loader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        VistaRadialLoader vistaRadialLoader2 = (VistaRadialLoader) viewFindViewById2;
        this.ptrLoader = vistaRadialLoader2;
        if (vistaRadialLoader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
        } else {
            vistaRadialLoader = vistaRadialLoader2;
        }
        vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i("", "", (Integer) null, 4, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.SMALL, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("RecommenderItineraryPtrLoader", Reflection.getOrCreateKotlinClass(ItineraryPtrHeader.class).getSimpleName(), com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.PARTIAL, MapsKt.emptyMap()));
        addView(viewInflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleDateFormat ptrDateFormat_delegate$lambda$0() {
        return new SimpleDateFormat("MMM d, yyyy", Locale.US);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleDateFormat ptrTimeFormat_delegate$lambda$0() {
        return new SimpleDateFormat(RecommenderServiceConstants.TIME_DISPLAY_FORMAT, Locale.US);
    }

    private final void startRefreshAnimation(boolean fromPrepareRefresh) {
        TextView textView = this.messageTextView;
        VistaRadialLoader vistaRadialLoader = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
            textView = null;
        }
        ObjectAnimator objectAnimatorG = com.disney.wdpro.support.util.d.g(textView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryPtrHeader$startRefreshAnimation$textAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                String string;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                RecommenderThemer recommenderThemer = this.this$0.getRecommenderThemer();
                if (recommenderThemer == null || (string = recommenderThemer.getString(MerlinStringType.ItineraryLoadingDescription)) == null) {
                    string = "";
                }
                TextView textView2 = this.this$0.messageTextView;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView2 = null;
                }
                textView2.setText(string);
                this.this$0.getRootView().announceForAccessibility(string);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                TextView textView2 = this.this$0.messageTextView;
                VistaRadialLoader vistaRadialLoader2 = null;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView2 = null;
                }
                textView2.setText("");
                VistaRadialLoader vistaRadialLoader3 = this.this$0.ptrLoader;
                if (vistaRadialLoader3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                } else {
                    vistaRadialLoader2 = vistaRadialLoader3;
                }
                vistaRadialLoader2.stop();
            }
        });
        VistaRadialLoader vistaRadialLoader2 = this.ptrLoader;
        if (vistaRadialLoader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
        } else {
            vistaRadialLoader = vistaRadialLoader2;
        }
        ObjectAnimator objectAnimatorG2 = com.disney.wdpro.support.util.d.g(vistaRadialLoader, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryPtrHeader$startRefreshAnimation$progressAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                VistaRadialLoader vistaRadialLoader3 = this.this$0.ptrLoader;
                if (vistaRadialLoader3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                    vistaRadialLoader3 = null;
                }
                vistaRadialLoader3.u();
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        if (fromPrepareRefresh) {
            animatorSet.playSequentially(objectAnimatorG, objectAnimatorG2);
        } else {
            animatorSet.playTogether(objectAnimatorG, objectAnimatorG2);
        }
        animatorSet.setStartDelay(getResources().getInteger(android.R.integer.config_shortAnimTime));
        animatorSet.start();
    }

    @Nullable
    public final RecommenderThemer getRecommenderThemer() {
        return this.recommenderThemer;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public void onUIPositionChange(@NotNull PtrBaseContainer frame, boolean isUnderTouch, byte status, @NotNull com.disney.wdpro.support.widget.pull_to_refresh.indicator.a ptrIndicator) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(ptrIndicator, "ptrIndicator");
    }

    public void onUIRefreshBegin(@NotNull PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        startRefreshAnimation(false);
    }

    public void onUIRefreshComplete(@Nullable PtrBaseContainer frame) {
        this.lastUpdate = getTime().i().getTime();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        Date date = this.lastUpdate;
        if (date != null) {
            String str = getPtrDateFormat().format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            objectRef.element = str;
            String str2 = getPtrTimeFormat().format(date);
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            objectRef2.element = str2;
        }
        VistaRadialLoader vistaRadialLoader = this.ptrLoader;
        TextView textView = null;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
            vistaRadialLoader = null;
        }
        ObjectAnimator objectAnimatorH = com.disney.wdpro.support.util.d.h(vistaRadialLoader, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryPtrHeader$onUIRefreshComplete$progressDisappearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                VistaRadialLoader vistaRadialLoader2 = this.this$0.ptrLoader;
                if (vistaRadialLoader2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                    vistaRadialLoader2 = null;
                }
                vistaRadialLoader2.stop();
            }
        });
        TextView textView2 = this.messageTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
            textView2 = null;
        }
        ObjectAnimator objectAnimatorH2 = com.disney.wdpro.support.util.d.h(textView2, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryPtrHeader$onUIRefreshComplete$textDisappearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                TextView textView3 = this.this$0.messageTextView;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView3 = null;
                }
                textView3.setText("");
            }
        });
        objectAnimatorH2.setStartDelay(getResources().getInteger(android.R.integer.config_shortAnimTime));
        TextView textView3 = this.messageTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
        } else {
            textView = textView3;
        }
        ObjectAnimator objectAnimatorG = com.disney.wdpro.support.util.d.g(textView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryPtrHeader$onUIRefreshComplete$textAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                TextView textView4 = this.this$0.messageTextView;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView4 = null;
                }
                RecommenderThemer recommenderThemer = this.this$0.getRecommenderThemer();
                textView4.setText(recommenderThemer != null ? recommenderThemer.getString(MerlinStringType.ItineraryPtrLastUpdatedDescription, MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderServiceConstants.DATE, objectRef.element), TuplesKt.to("time", objectRef2.element)})) : null);
                RecommenderThemer recommenderThemer2 = this.this$0.getRecommenderThemer();
                this.this$0.getRootView().announceForAccessibility(recommenderThemer2 != null ? recommenderThemer2.getString(MerlinStringType.ItineraryPtrLastUpdatedDescriptionForAnnouncement, MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderServiceConstants.DATE, objectRef.element), TuplesKt.to("time", objectRef2.element)})) : null);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorH, objectAnimatorH2, objectAnimatorG);
        animatorSet.start();
    }

    public void onUIRefreshPrepare(@Nullable PtrBaseContainer frame) {
        VistaRadialLoader vistaRadialLoader = this.ptrLoader;
        TextView textView = null;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.stop();
        if (this.lastUpdate == null) {
            startRefreshAnimation(true);
            return;
        }
        SimpleDateFormat ptrDateFormat = getPtrDateFormat();
        Date date = this.lastUpdate;
        Intrinsics.checkNotNull(date);
        final String str = ptrDateFormat.format(date);
        SimpleDateFormat ptrTimeFormat = getPtrTimeFormat();
        Date date2 = this.lastUpdate;
        Intrinsics.checkNotNull(date2);
        final String str2 = ptrTimeFormat.format(date2);
        TextView textView2 = this.messageTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
        } else {
            textView = textView2;
        }
        ObjectAnimator objectAnimatorG = com.disney.wdpro.support.util.d.g(textView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.recommender.ui.itinerary.ItineraryPtrHeader$onUIRefreshPrepare$textAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                TextView textView3 = this.this$0.messageTextView;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView3 = null;
                }
                RecommenderThemer recommenderThemer = this.this$0.getRecommenderThemer();
                String string = recommenderThemer != null ? recommenderThemer.getString(MerlinStringType.ItineraryPtrLastUpdatedDescription, MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderServiceConstants.DATE, str), TuplesKt.to("time", str2)})) : null;
                if (string == null) {
                    string = "";
                }
                textView3.setText(string);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                TextView textView3 = this.this$0.messageTextView;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView3 = null;
                }
                textView3.setText("");
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorG);
        animatorSet.start();
    }

    public void onUIReset(@NotNull PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        VistaRadialLoader vistaRadialLoader = this.ptrLoader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.stop();
    }

    public final void setRecommenderThemer(@Nullable RecommenderThemer recommenderThemer) {
        this.recommenderThemer = recommenderThemer;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItineraryPtrHeader(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        RecommenderComponentProvider applicationContext = getContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        this.ptrDateFormat = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.k
            public final Object invoke() {
                return ItineraryPtrHeader.ptrDateFormat_delegate$lambda$0();
            }
        });
        this.ptrTimeFormat = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.l
            public final Object invoke() {
                return ItineraryPtrHeader.ptrTimeFormat_delegate$lambda$0();
            }
        });
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItineraryPtrHeader(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        RecommenderComponentProvider applicationContext = getContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        this.ptrDateFormat = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.k
            public final Object invoke() {
                return ItineraryPtrHeader.ptrDateFormat_delegate$lambda$0();
            }
        });
        this.ptrTimeFormat = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.l
            public final Object invoke() {
                return ItineraryPtrHeader.ptrTimeFormat_delegate$lambda$0();
            }
        });
        initView();
    }
}
