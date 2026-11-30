package com.disney.wdpro.opp.dine.order.details.ptr;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.order.details.ptr.PtrOrderDetailsHeader;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx.h;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J/\u0010!\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b#\u0010\u0019R$\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u00109\u001a\u0004\u0018\u0001048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeader;", "Landroid/widget/FrameLayout;", "La90/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "f", "()V", "", "fromPrepareRefresh", "i", "(Z)V", "", "textToAnnounce", "h", "(Ljava/lang/String;)V", "Ll00/b;", "copyModel", "setCopyModel", "(Ll00/b;)V", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;", "frame", "onUIRefreshPrepare", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;)V", "onUIRefreshBegin", "onUIRefreshComplete", "isUnderTouch", "", "status", "Lb90/a;", "ptrIndicator", "onUIPositionChange", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;ZBLb90/a;)V", "onUIReset", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Landroid/widget/TextView;", "messageTextView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/widget/ProgressWheel;", "ptrLoader", "Lcom/disney/wdpro/support/widget/ProgressWheel;", "Ljava/util/Date;", "lastUpdate", "Ljava/util/Date;", "Ljava/text/SimpleDateFormat;", "ptrDateFormat$delegate", "Lkotlin/Lazy;", "getPtrDateFormat", "()Ljava/text/SimpleDateFormat;", "ptrDateFormat", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class PtrOrderDetailsHeader extends FrameLayout implements a90.c {
    private Date lastUpdate;
    private TextView messageTextView;

    /* JADX INFO: renamed from: ptrDateFormat$delegate, reason: from kotlin metadata */
    private final Lazy ptrDateFormat;
    private ProgressWheel ptrLoader;
    private x time;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeader$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            ProgressWheel progressWheel = PtrOrderDetailsHeader.this.ptrLoader;
            if (progressWheel != null) {
                progressWheel.setVisibility(4);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeader$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPtrOrderDetailsHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PtrOrderDetailsHeader.kt\ncom/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeader$onUIRefreshComplete$textAppearAnimator$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,192:1\n1#2:193\n*E\n"})
    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ String $formattedDate;

        b(String str) {
            this.$formattedDate = str;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            CharSequence text;
            String string;
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            TextView textView = PtrOrderDetailsHeader.this.messageTextView;
            if (textView != null) {
                PtrOrderDetailsHeader.b(PtrOrderDetailsHeader.this);
                textView.setText((CharSequence) null);
            }
            TextView textView2 = PtrOrderDetailsHeader.this.messageTextView;
            if (textView2 == null || (text = textView2.getText()) == null || (string = text.toString()) == null) {
                return;
            }
            PtrOrderDetailsHeader.this.h(string);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeader$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            TextView textView = PtrOrderDetailsHeader.this.messageTextView;
            if (textView != null) {
                textView.setText("");
            }
            ProgressWheel progressWheel = PtrOrderDetailsHeader.this.ptrLoader;
            if (progressWheel != null) {
                progressWheel.setVisibility(4);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeader$d", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPtrOrderDetailsHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PtrOrderDetailsHeader.kt\ncom/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeader$onUIRefreshPrepare$textAppearAnimator$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,192:1\n1#2:193\n*E\n"})
    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ String $formattedDate;

        d(String str) {
            this.$formattedDate = str;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            TextView textView = PtrOrderDetailsHeader.this.messageTextView;
            if (textView != null) {
                PtrOrderDetailsHeader.b(PtrOrderDetailsHeader.this);
                textView.setText((CharSequence) null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationStart(animation);
            TextView textView = PtrOrderDetailsHeader.this.messageTextView;
            if (textView != null) {
                textView.setText("");
            }
            ProgressWheel progressWheel = PtrOrderDetailsHeader.this.ptrLoader;
            if (progressWheel != null) {
                progressWheel.setVisibility(4);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeader$e", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class e extends AnimatorListenerAdapter {
        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            ProgressWheel progressWheel = PtrOrderDetailsHeader.this.ptrLoader;
            if (progressWheel != null) {
                progressWheel.setVisibility(0);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeader$f", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationEnd(animation);
            TextView textView = PtrOrderDetailsHeader.this.messageTextView;
            if (textView != null) {
                PtrOrderDetailsHeader.b(PtrOrderDetailsHeader.this);
                textView.setText((CharSequence) null);
            }
            PtrOrderDetailsHeader ptrOrderDetailsHeader = PtrOrderDetailsHeader.this;
            PtrOrderDetailsHeader.b(ptrOrderDetailsHeader);
            ptrOrderDetailsHeader.h("");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            super.onAnimationStart(animation);
            TextView textView = PtrOrderDetailsHeader.this.messageTextView;
            if (textView != null) {
                textView.setText("");
            }
            ProgressWheel progressWheel = PtrOrderDetailsHeader.this.ptrLoader;
            if (progressWheel != null) {
                progressWheel.setVisibility(4);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PtrOrderDetailsHeader(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ptrDateFormat = LazyKt.lazy(new Function0() { // from class: l00.a
            public final Object invoke() {
                return PtrOrderDetailsHeader.g(this.a);
            }
        });
        f();
    }

    public static final /* synthetic */ l00.b b(PtrOrderDetailsHeader ptrOrderDetailsHeader) {
        ptrOrderDetailsHeader.getClass();
        return null;
    }

    private final void f() {
        View viewInflate = View.inflate(getContext(), h.opp_dine_order_detail_ptr_header, null);
        this.messageTextView = (TextView) viewInflate.findViewById(rx.f.loadingMessage);
        this.ptrLoader = viewInflate.findViewById(rx.f.progressWheel);
        addView(viewInflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleDateFormat g(PtrOrderDetailsHeader ptrOrderDetailsHeader) {
        x xVar = ptrOrderDetailsHeader.time;
        if (xVar != null) {
            return v00.e.b(xVar);
        }
        return null;
    }

    private final SimpleDateFormat getPtrDateFormat() {
        return (SimpleDateFormat) this.ptrDateFormat.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(String textToAnnounce) {
        Object systemService = getContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
            accessibilityEventObtain.setEventType(16384);
            accessibilityEventObtain.setClassName(PtrOrderDetailsHeader.class.getName());
            accessibilityEventObtain.setPackageName(getContext().getPackageName());
            accessibilityEventObtain.getText().add(textToAnnounce);
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    private final void i(boolean fromPrepareRefresh) {
        ObjectAnimator objectAnimatorG = v80.d.g(this.messageTextView, new f());
        ObjectAnimator objectAnimatorG2 = v80.d.g(this.ptrLoader, new e());
        AnimatorSet animatorSet = new AnimatorSet();
        if (fromPrepareRefresh) {
            animatorSet.playSequentially(objectAnimatorG, objectAnimatorG2);
        } else {
            animatorSet.playTogether(objectAnimatorG, objectAnimatorG2);
        }
        animatorSet.setStartDelay(getResources().getInteger(R.integer.config_shortAnimTime));
        animatorSet.start();
    }

    public final x getTime() {
        return this.time;
    }

    public void onUIPositionChange(PtrBaseContainer frame, boolean isUnderTouch, byte status, b90.a ptrIndicator) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(ptrIndicator, "ptrIndicator");
    }

    public void onUIRefreshBegin(PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        i(false);
    }

    public void onUIRefreshComplete(PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.lastUpdate = new Date();
        SimpleDateFormat ptrDateFormat = getPtrDateFormat();
        String str = ptrDateFormat != null ? ptrDateFormat.format(this.lastUpdate) : null;
        ObjectAnimator objectAnimatorH = v80.d.h(this.ptrLoader, new a());
        ObjectAnimator objectAnimatorH2 = v80.d.h(this.messageTextView, new c());
        objectAnimatorH2.setStartDelay(getResources().getInteger(R.integer.config_shortAnimTime));
        ObjectAnimator objectAnimatorG = v80.d.g(this.messageTextView, new b(str));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorH, objectAnimatorH2, objectAnimatorG);
        animatorSet.start();
    }

    public void onUIRefreshPrepare(PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        ProgressWheel progressWheel = this.ptrLoader;
        if (progressWheel != null) {
            progressWheel.setVisibility(4);
        }
        if (this.lastUpdate == null) {
            i(true);
            return;
        }
        SimpleDateFormat ptrDateFormat = getPtrDateFormat();
        ObjectAnimator objectAnimatorG = v80.d.g(this.messageTextView, new d(ptrDateFormat != null ? ptrDateFormat.format(this.lastUpdate) : null));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorG);
        animatorSet.start();
    }

    public void onUIReset(PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
    }

    public final void setCopyModel(l00.b copyModel) {
        Intrinsics.checkNotNullParameter(copyModel, "copyModel");
    }

    public final void setTime(x xVar) {
        this.time = xVar;
    }
}
