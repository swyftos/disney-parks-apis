package com.disney.wdpro.opp.dine.order.details.ptr;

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
import com.disney.wdpro.commons.x;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.util.KOppTimeUtilsKt;
import com.disney.wdpro.support.util.d;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import e80.c;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b!\u0010\u001fJ/\u0010'\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b)\u0010\u001fR$\u0010+\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001d\u0010?\u001a\u0004\u0018\u00010:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010@¨\u0006A"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeader;", "Landroid/widget/FrameLayout;", "Le80/c;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initView", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fromPrepareRefresh", "startRefreshAnimation", "(Z)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "textToAnnounce", "sendAnnouncementEvent", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeaderCopy;", "copyModel", "setCopyModel", "(Lcom/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeaderCopy;)V", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;", "frame", "onUIRefreshPrepare", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;)V", "onUIRefreshBegin", "onUIRefreshComplete", "isUnderTouch", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "status", "Lcom/disney/wdpro/support/widget/pull_to_refresh/indicator/a;", "ptrIndicator", "onUIPositionChange", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;ZBLcom/disney/wdpro/support/widget/pull_to_refresh/indicator/a;)V", "onUIReset", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Landroid/widget/TextView;", "messageTextView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/support/widget/ProgressWheel;", "ptrLoader", "Lcom/disney/wdpro/support/widget/ProgressWheel;", "Ljava/util/Date;", "lastUpdate", "Ljava/util/Date;", "Ljava/text/SimpleDateFormat;", "ptrDateFormat$delegate", "Lkotlin/Lazy;", "getPtrDateFormat", "()Ljava/text/SimpleDateFormat;", "ptrDateFormat", "Lcom/disney/wdpro/opp/dine/order/details/ptr/PtrOrderDetailsHeaderCopy;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PtrOrderDetailsHeader extends FrameLayout implements c {
    public static final int $stable = 8;

    @Nullable
    private PtrOrderDetailsHeaderCopy copyModel;

    @Nullable
    private Date lastUpdate;

    @Nullable
    private TextView messageTextView;

    /* JADX INFO: renamed from: ptrDateFormat$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy ptrDateFormat;

    @Nullable
    private ProgressWheel ptrLoader;

    @Nullable
    private x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PtrOrderDetailsHeader(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.ptrDateFormat = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.order.details.ptr.a
            public final Object invoke() {
                return PtrOrderDetailsHeader.ptrDateFormat_delegate$lambda$0(this.a);
            }
        });
        initView();
    }

    private final SimpleDateFormat getPtrDateFormat() {
        return (SimpleDateFormat) this.ptrDateFormat.getValue();
    }

    private final void initView() {
        View viewInflate = View.inflate(getContext(), R.layout.opp_dine_order_detail_ptr_header, null);
        this.messageTextView = (TextView) viewInflate.findViewById(R.id.loadingMessage);
        this.ptrLoader = viewInflate.findViewById(R.id.progressWheel);
        addView(viewInflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SimpleDateFormat ptrDateFormat_delegate$lambda$0(PtrOrderDetailsHeader ptrOrderDetailsHeader) {
        x xVar = ptrOrderDetailsHeader.time;
        if (xVar != null) {
            return KOppTimeUtilsKt.getOrderPullToRefreshDateFormat(xVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendAnnouncementEvent(String textToAnnounce) {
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

    private final void startRefreshAnimation(boolean fromPrepareRefresh) {
        ObjectAnimator objectAnimatorG = d.g(this.messageTextView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.order.details.ptr.PtrOrderDetailsHeader$startRefreshAnimation$textAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                TextView textView = this.this$0.messageTextView;
                if (textView != null) {
                    PtrOrderDetailsHeaderCopy ptrOrderDetailsHeaderCopy = this.this$0.copyModel;
                    textView.setText(ptrOrderDetailsHeaderCopy != null ? ptrOrderDetailsHeaderCopy.getPullToRefreshMessage() : null);
                }
                PtrOrderDetailsHeader ptrOrderDetailsHeader = this.this$0;
                PtrOrderDetailsHeaderCopy ptrOrderDetailsHeaderCopy2 = ptrOrderDetailsHeader.copyModel;
                String pullToRefreshMessage = ptrOrderDetailsHeaderCopy2 != null ? ptrOrderDetailsHeaderCopy2.getPullToRefreshMessage() : null;
                if (pullToRefreshMessage == null) {
                    pullToRefreshMessage = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                ptrOrderDetailsHeader.sendAnnouncementEvent(pullToRefreshMessage);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                TextView textView = this.this$0.messageTextView;
                if (textView != null) {
                    textView.setText(FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
                }
                ProgressWheel progressWheel = this.this$0.ptrLoader;
                if (progressWheel != null) {
                    progressWheel.setVisibility(4);
                }
            }
        });
        ObjectAnimator objectAnimatorG2 = d.g(this.ptrLoader, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.order.details.ptr.PtrOrderDetailsHeader$startRefreshAnimation$progressAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ProgressWheel progressWheel = this.this$0.ptrLoader;
                if (progressWheel != null) {
                    progressWheel.setVisibility(0);
                }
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
    public final x getTime() {
        return this.time;
    }

    public void onUIPositionChange(@NotNull PtrBaseContainer frame, boolean isUnderTouch, byte status, @NotNull com.disney.wdpro.support.widget.pull_to_refresh.indicator.a ptrIndicator) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        Intrinsics.checkNotNullParameter(ptrIndicator, "ptrIndicator");
    }

    public void onUIRefreshBegin(@NotNull PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        startRefreshAnimation(false);
    }

    public void onUIRefreshComplete(@NotNull PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.lastUpdate = new Date();
        SimpleDateFormat ptrDateFormat = getPtrDateFormat();
        final String str = ptrDateFormat != null ? ptrDateFormat.format(this.lastUpdate) : null;
        ObjectAnimator objectAnimatorH = d.h(this.ptrLoader, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.order.details.ptr.PtrOrderDetailsHeader$onUIRefreshComplete$progressDisappearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                ProgressWheel progressWheel = this.this$0.ptrLoader;
                if (progressWheel != null) {
                    progressWheel.setVisibility(4);
                }
            }
        });
        ObjectAnimator objectAnimatorH2 = d.h(this.messageTextView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.order.details.ptr.PtrOrderDetailsHeader$onUIRefreshComplete$textDisappearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                TextView textView = this.this$0.messageTextView;
                if (textView != null) {
                    textView.setText(FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
                }
                ProgressWheel progressWheel = this.this$0.ptrLoader;
                if (progressWheel != null) {
                    progressWheel.setVisibility(4);
                }
            }
        });
        objectAnimatorH2.setStartDelay(getResources().getInteger(android.R.integer.config_shortAnimTime));
        ObjectAnimator objectAnimatorG = d.g(this.messageTextView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.order.details.ptr.PtrOrderDetailsHeader$onUIRefreshComplete$textAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                CharSequence text;
                String string;
                String str2;
                Function1<String, String> pullToRefreshLastUpdate;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                TextView textView = this.this$0.messageTextView;
                if (textView != null) {
                    PtrOrderDetailsHeaderCopy ptrOrderDetailsHeaderCopy = this.this$0.copyModel;
                    if (ptrOrderDetailsHeaderCopy == null || (pullToRefreshLastUpdate = ptrOrderDetailsHeaderCopy.getPullToRefreshLastUpdate()) == null) {
                        str2 = null;
                    } else {
                        String str3 = str;
                        if (str3 == null) {
                            str3 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        }
                        str2 = (String) pullToRefreshLastUpdate.invoke(str3);
                    }
                    textView.setText(str2);
                }
                TextView textView2 = this.this$0.messageTextView;
                if (textView2 == null || (text = textView2.getText()) == null || (string = text.toString()) == null) {
                    return;
                }
                this.this$0.sendAnnouncementEvent(string);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorH, objectAnimatorH2, objectAnimatorG);
        animatorSet.start();
    }

    public void onUIRefreshPrepare(@NotNull PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        ProgressWheel progressWheel = this.ptrLoader;
        if (progressWheel != null) {
            progressWheel.setVisibility(4);
        }
        if (this.lastUpdate == null) {
            startRefreshAnimation(true);
            return;
        }
        SimpleDateFormat ptrDateFormat = getPtrDateFormat();
        final String str = ptrDateFormat != null ? ptrDateFormat.format(this.lastUpdate) : null;
        ObjectAnimator objectAnimatorG = d.g(this.messageTextView, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.opp.dine.order.details.ptr.PtrOrderDetailsHeader$onUIRefreshPrepare$textAppearAnimator$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                String str2;
                Function1<String, String> pullToRefreshLastUpdate;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                TextView textView = this.this$0.messageTextView;
                if (textView != null) {
                    PtrOrderDetailsHeaderCopy ptrOrderDetailsHeaderCopy = this.this$0.copyModel;
                    if (ptrOrderDetailsHeaderCopy == null || (pullToRefreshLastUpdate = ptrOrderDetailsHeaderCopy.getPullToRefreshLastUpdate()) == null) {
                        str2 = null;
                    } else {
                        String str3 = str;
                        if (str3 == null) {
                            str3 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                        }
                        str2 = (String) pullToRefreshLastUpdate.invoke(str3);
                    }
                    textView.setText(str2);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                TextView textView = this.this$0.messageTextView;
                if (textView != null) {
                    textView.setText(FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
                }
                ProgressWheel progressWheel2 = this.this$0.ptrLoader;
                if (progressWheel2 != null) {
                    progressWheel2.setVisibility(4);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorG);
        animatorSet.start();
    }

    public void onUIReset(@NotNull PtrBaseContainer frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
    }

    public final void setCopyModel(@NotNull PtrOrderDetailsHeaderCopy copyModel) {
        Intrinsics.checkNotNullParameter(copyModel, "copyModel");
        this.copyModel = copyModel;
    }

    public final void setTime(@Nullable x xVar) {
        this.time = xVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PtrOrderDetailsHeader(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.ptrDateFormat = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.order.details.ptr.a
            public final Object invoke() {
                return PtrOrderDetailsHeader.ptrDateFormat_delegate$lambda$0(this.a);
            }
        });
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PtrOrderDetailsHeader(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        this.ptrDateFormat = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.opp.dine.order.details.ptr.a
            public final Object invoke() {
                return PtrOrderDetailsHeader.ptrDateFormat_delegate$lambda$0(this.a);
            }
        });
        initView();
    }
}
