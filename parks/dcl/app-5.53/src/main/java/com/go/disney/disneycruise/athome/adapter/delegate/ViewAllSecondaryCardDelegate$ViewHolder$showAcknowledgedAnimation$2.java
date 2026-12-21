package com.go.disney.disneycruise.athome.adapter.delegate;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewAllSecondaryCardDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/go/disney/disneycruise/athome/adapter/delegate/ViewAllSecondaryCardDelegate$ViewHolder$showAcknowledgedAnimation$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ViewAllSecondaryCardDelegate$ViewHolder$showAcknowledgedAnimation$2 extends AnimatorListenerAdapter {
    final /* synthetic */ ViewAllSecondaryCardDelegate.ViewHolder $holder;

    ViewAllSecondaryCardDelegate$ViewHolder$showAcknowledgedAnimation$2(ViewAllSecondaryCardDelegate.ViewHolder viewHolder) {
        this.$holder = viewHolder;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        super.onAnimationEnd(animation);
        TextView textView = this.$holder.titleAcknowledgement;
        final ViewAllSecondaryCardDelegate.ViewHolder viewHolder = this.$holder;
        textView.post(new Runnable() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate$ViewHolder$showAcknowledgedAnimation$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ViewAllSecondaryCardDelegate$ViewHolder$showAcknowledgedAnimation$2.onAnimationEnd$lambda$0(viewHolder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAnimationEnd$lambda$0(ViewAllSecondaryCardDelegate.ViewHolder viewHolder) {
        viewHolder.titleAcknowledgement.sendAccessibilityEvent(8);
    }
}
