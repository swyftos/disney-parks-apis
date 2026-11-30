package com.disney.wdpro.virtualqueue.ui.my_queues;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qm.r;
import r80.LoaderReportModel;
import r80.VistaRadialLoaderModel;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b!\u0010\u001fJ/\u0010'\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b)\u0010\u001fR$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "Landroid/widget/FrameLayout;", "La90/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "initView", "()V", "", "fromPrepareRefresh", "startRefreshAnimation", "(Z)V", "", "textToAnnounce", "sendAnnouncementEvent", "(Ljava/lang/String;)V", "loaderTag", "className", "configureLoader", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;", "frame", "onUIRefreshPrepare", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;)V", "onUIRefreshBegin", "onUIRefreshComplete", "isUnderTouch", "", "status", "Lb90/a;", "ptrIndicator", "onUIPositionChange", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;ZBLb90/a;)V", "onUIReset", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "getVqThemer", "()Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "setVqThemer", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "Lcom/disney/wdpro/virtualqueue/themer/VQStringType;", "loadingStringType", "Lcom/disney/wdpro/virtualqueue/themer/VQStringType;", "getLoadingStringType", "()Lcom/disney/wdpro/virtualqueue/themer/VQStringType;", "setLoadingStringType", "(Lcom/disney/wdpro/virtualqueue/themer/VQStringType;)V", "Landroid/widget/TextView;", "messageTextView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "ptrLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Ljava/util/Date;", "lastUpdate", "Ljava/util/Date;", "Ljava/text/SimpleDateFormat;", "ptrDateFormat$delegate", "Lkotlin/Lazy;", "getPtrDateFormat", "()Ljava/text/SimpleDateFormat;", "ptrDateFormat", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PtrMyQueuesHeader extends FrameLayout implements a90.c {
    public static final int $stable = 8;
    private Date lastUpdate;
    private VQStringType loadingStringType;
    private TextView messageTextView;

    /* JADX INFO: renamed from: ptrDateFormat$delegate, reason: from kotlin metadata */
    private final Lazy ptrDateFormat;
    private VistaRadialLoader ptrLoader;
    private VirtualQueueThemer vqThemer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PtrMyQueuesHeader(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.loadingStringType = VQStringType.MyLinesLoading;
        this.ptrDateFormat = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.virtualqueue.ui.my_queues.l
            public final Object invoke() {
                return PtrMyQueuesHeader.ptrDateFormat_delegate$lambda$0(this.a);
            }
        });
        initView();
    }

    private final SimpleDateFormat getPtrDateFormat() {
        return (SimpleDateFormat) this.ptrDateFormat.getValue();
    }

    private final void initView() {
        View viewInflate = View.inflate(getContext(), R.layout.vq_my_queues_ptr_header, null);
        View viewFindViewById = viewInflate.findViewById(R.id.loadingMessage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.messageTextView = (TextView) viewFindViewById;
        Object objFindViewById = viewInflate.findViewById(R.id.ptrLoader);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.ptrLoader = (VistaRadialLoader) objFindViewById;
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -2, 17));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleDateFormat ptrDateFormat_delegate$lambda$0(PtrMyQueuesHeader ptrMyQueuesHeader) {
        String string$default;
        VirtualQueueThemer virtualQueueThemer = ptrMyQueuesHeader.vqThemer;
        if (virtualQueueThemer == null || (string$default = VirtualQueueThemer.getString$default(virtualQueueThemer, VQStringType.MyLinesLastUpdatedDateFormat, null, false, 6, null)) == null) {
            string$default = "";
        }
        return new SimpleDateFormat(string$default, Locale.US);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendAnnouncementEvent(String textToAnnounce) {
        Object systemService = getContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(PtrMyQueuesHeader.class.getName());
            accessibilityEventObtain.setPackageName(getContext().getPackageName());
            accessibilityEventObtain.getText().add(textToAnnounce);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    private final void startRefreshAnimation(boolean fromPrepareRefresh) {
        TextView textView = this.messageTextView;
        VistaRadialLoader vistaRadialLoader = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
            textView = null;
        }
        ObjectAnimator objectAnimatorG = v80.d.g(textView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader$startRefreshAnimation$textAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                String string$default;
                String string$default2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                TextView textView2 = this.this$0.messageTextView;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView2 = null;
                }
                VirtualQueueThemer vqThemer = this.this$0.getVqThemer();
                String str = "";
                if (vqThemer == null || (string$default = VirtualQueueThemer.getString$default(vqThemer, this.this$0.getLoadingStringType(), null, false, 6, null)) == null) {
                    string$default = "";
                }
                textView2.setText(string$default);
                PtrMyQueuesHeader ptrMyQueuesHeader = this.this$0;
                VirtualQueueThemer vqThemer2 = ptrMyQueuesHeader.getVqThemer();
                if (vqThemer2 != null && (string$default2 = VirtualQueueThemer.getString$default(vqThemer2, VQStringType.MyLinesLoadingAccessibility, null, false, 6, null)) != null) {
                    str = string$default2;
                }
                ptrMyQueuesHeader.sendAnnouncementEvent(str);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1 */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                TextView textView2 = this.this$0.messageTextView;
                ?? r0 = 0;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView2 = null;
                }
                textView2.setText("");
                VistaRadialLoader vistaRadialLoader2 = this.this$0.ptrLoader;
                if (vistaRadialLoader2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                } else {
                    r0 = vistaRadialLoader2;
                }
                r0.setVisibility(4);
            }
        });
        VistaRadialLoader vistaRadialLoader2 = this.ptrLoader;
        if (vistaRadialLoader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
        } else {
            vistaRadialLoader = vistaRadialLoader2;
        }
        ObjectAnimator objectAnimatorG2 = v80.d.g(vistaRadialLoader, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader$startRefreshAnimation$progressAppearAnimator$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) throws NoWhenBranchMatchedException {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ConstraintLayout constraintLayout = this.this$0.ptrLoader;
                VistaRadialLoader vistaRadialLoader3 = null;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                    constraintLayout = null;
                }
                constraintLayout.setVisibility(0);
                VistaRadialLoader vistaRadialLoader4 = this.this$0.ptrLoader;
                if (vistaRadialLoader4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                } else {
                    vistaRadialLoader3 = vistaRadialLoader4;
                }
                vistaRadialLoader3.B();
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

    public final void configureLoader(String loaderTag, String className) {
        Intrinsics.checkNotNullParameter(loaderTag, "loaderTag");
        VistaRadialLoader vistaRadialLoader = this.ptrLoader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.q(new VistaRadialLoaderModel(null, null, r80.h.SMALL, r80.f.STACKED, r80.d.LOTTIE, null, null, 99, null), new LoaderReportModel(loaderTag, className, r.c.MA, r.b.PARTIAL, null, 16, null));
    }

    public final VQStringType getLoadingStringType() {
        return this.loadingStringType;
    }

    public final VirtualQueueThemer getVqThemer() {
        return this.vqThemer;
    }

    @Override // a90.c
    public void onUIPositionChange(PtrBaseContainer frame, boolean isUnderTouch, byte status, b90.a ptrIndicator) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(ptrIndicator, "ptrIndicator");
    }

    @Override // a90.c
    public void onUIRefreshBegin(PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        startRefreshAnimation(false);
    }

    @Override // a90.c
    public void onUIRefreshComplete(PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.lastUpdate = new Date();
        final String str = getPtrDateFormat().format(this.lastUpdate);
        VistaRadialLoader vistaRadialLoader = this.ptrLoader;
        TextView textView = null;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
            vistaRadialLoader = null;
        }
        ObjectAnimator objectAnimatorH = v80.d.h(vistaRadialLoader, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader$onUIRefreshComplete$progressDisappearAnimator$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1 */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) throws NoWhenBranchMatchedException {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                VistaRadialLoader vistaRadialLoader2 = this.this$0.ptrLoader;
                ?? r0 = 0;
                if (vistaRadialLoader2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                    vistaRadialLoader2 = null;
                }
                vistaRadialLoader2.stop();
                VistaRadialLoader vistaRadialLoader3 = this.this$0.ptrLoader;
                if (vistaRadialLoader3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                } else {
                    r0 = vistaRadialLoader3;
                }
                r0.setVisibility(4);
            }
        });
        TextView textView2 = this.messageTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
            textView2 = null;
        }
        ObjectAnimator objectAnimatorH2 = v80.d.h(textView2, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader$onUIRefreshComplete$textDisappearAnimator$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1 */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                TextView textView3 = this.this$0.messageTextView;
                ?? r0 = 0;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView3 = null;
                }
                textView3.setText("");
                VistaRadialLoader vistaRadialLoader2 = this.this$0.ptrLoader;
                if (vistaRadialLoader2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                } else {
                    r0 = vistaRadialLoader2;
                }
                r0.setVisibility(4);
            }
        });
        objectAnimatorH2.setStartDelay(getResources().getInteger(android.R.integer.config_shortAnimTime));
        TextView textView3 = this.messageTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
        } else {
            textView = textView3;
        }
        ObjectAnimator objectAnimatorG = v80.d.g(textView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader$onUIRefreshComplete$textAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                TextView textView4 = this.this$0.messageTextView;
                TextView textView5 = null;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView4 = null;
                }
                VirtualQueueThemer vqThemer = this.this$0.getVqThemer();
                textView4.setText(vqThemer != null ? VirtualQueueThemer.getString$default(vqThemer, VQStringType.MyLinesLoadingLastUpdated, MapsKt.mapOf(TuplesKt.to(APIConstants.UrlParams.DATE, str)), null, false, 12, null) : null);
                PtrMyQueuesHeader ptrMyQueuesHeader = this.this$0;
                TextView textView6 = ptrMyQueuesHeader.messageTextView;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                } else {
                    textView5 = textView6;
                }
                ptrMyQueuesHeader.sendAnnouncementEvent(textView5.getText().toString());
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorH, objectAnimatorH2, objectAnimatorG);
        animatorSet.start();
    }

    @Override // a90.c
    public void onUIRefreshPrepare(PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        ConstraintLayout constraintLayout = this.ptrLoader;
        TextView textView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
            constraintLayout = null;
        }
        constraintLayout.setVisibility(4);
        if (this.lastUpdate == null) {
            startRefreshAnimation(true);
            return;
        }
        final String str = getPtrDateFormat().format(this.lastUpdate);
        TextView textView2 = this.messageTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
        } else {
            textView = textView2;
        }
        ObjectAnimator objectAnimatorG = v80.d.g(textView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader$onUIRefreshPrepare$textAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                String string$default;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                TextView textView3 = this.this$0.messageTextView;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView3 = null;
                }
                VirtualQueueThemer vqThemer = this.this$0.getVqThemer();
                if (vqThemer == null || (string$default = VirtualQueueThemer.getString$default(vqThemer, VQStringType.MyLinesLoadingLastUpdated, MapsKt.mapOf(TuplesKt.to(APIConstants.UrlParams.DATE, str)), null, false, 12, null)) == null) {
                    string$default = "";
                }
                textView3.setText(string$default);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1 */
            /* JADX WARN: Type inference failed for: r0v2 */
            /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                TextView textView3 = this.this$0.messageTextView;
                ?? r0 = 0;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("messageTextView");
                    textView3 = null;
                }
                textView3.setText("");
                VistaRadialLoader vistaRadialLoader = this.this$0.ptrLoader;
                if (vistaRadialLoader == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ptrLoader");
                } else {
                    r0 = vistaRadialLoader;
                }
                r0.setVisibility(4);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorG);
        animatorSet.start();
    }

    @Override // a90.c
    public void onUIReset(PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
    }

    public final void setLoadingStringType(VQStringType vQStringType) {
        Intrinsics.checkNotNullParameter(vQStringType, "<set-?>");
        this.loadingStringType = vQStringType;
    }

    public final void setVqThemer(VirtualQueueThemer virtualQueueThemer) {
        this.vqThemer = virtualQueueThemer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PtrMyQueuesHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.loadingStringType = VQStringType.MyLinesLoading;
        this.ptrDateFormat = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.virtualqueue.ui.my_queues.l
            public final Object invoke() {
                return PtrMyQueuesHeader.ptrDateFormat_delegate$lambda$0(this.a);
            }
        });
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PtrMyQueuesHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.loadingStringType = VQStringType.MyLinesLoading;
        this.ptrDateFormat = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.virtualqueue.ui.my_queues.l
            public final Object invoke() {
                return PtrMyQueuesHeader.ptrDateFormat_delegate$lambda$0(this.a);
            }
        });
        initView();
    }
}
