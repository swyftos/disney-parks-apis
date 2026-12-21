package com.go.disney.disneycruise.chat.presentation.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$styleable;
import com.go.disney.disneycruise.chat.utils.VirtualGuestChatAnimationUtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VirtualGuestQueueLoader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0014\u001a\u00020\rJ(\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0019J\u001e\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u0019R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/views/VirtualGuestQueueLoader;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "animationView", "Lcom/airbnb/lottie/LottieAnimationView;", "stateTextView", "Landroid/widget/TextView;", "setStatus", "", "status", "", "getStatus", "setAnimation", "jsonAnimationName", "showStatus", "hideStatus", "setAnimationStatus", "duration", "", "nextAction", "Lkotlin/Function0;", "removeAnimationStatus", "nextFlowAnimation", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nVirtualGuestQueueLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualGuestQueueLoader.kt\ncom/go/disney/disneycruise/chat/presentation/views/VirtualGuestQueueLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,78:1\n1#2:79\n*E\n"})
public final class VirtualGuestQueueLoader extends RelativeLayout {
    private LottieAnimationView animationView;
    private TextView stateTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public VirtualGuestQueueLoader(Context context, AttributeSet attributeSet) {
        TextView textView;
        LottieAnimationView lottieAnimationView;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R$layout.view_virtual_guest_queue_loader, this);
        setFocusableInTouchMode(true);
        this.animationView = findViewById(R$id.queue_loader);
        this.stateTextView = (TextView) findViewById(R$id.queue_state_text);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.VirtualGuestQueueLoader, 0, 0);
            try {
                String string = typedArrayObtainStyledAttributes.getString(R$styleable.VirtualGuestQueueLoader_animation_source);
                String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.VirtualGuestQueueLoader_state);
                if (string != null && (lottieAnimationView = this.animationView) != null) {
                    lottieAnimationView.setAnimation(string);
                }
                if (string2 != null && (textView = this.stateTextView) != null) {
                    textView.setText(string2);
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    public final void setStatus(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        TextView textView = this.stateTextView;
        if (textView != null) {
            textView.setText(status);
        }
    }

    public final String getStatus() {
        TextView textView = this.stateTextView;
        return String.valueOf(textView != null ? textView.getText() : null);
    }

    public final void setAnimation(String jsonAnimationName) {
        Intrinsics.checkNotNullParameter(jsonAnimationName, "jsonAnimationName");
        LottieAnimationView lottieAnimationView = this.animationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation(jsonAnimationName);
        }
    }

    public final void showStatus(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        TextView textView = this.stateTextView;
        if (textView != null) {
            textView.setText(status);
        }
        LottieAnimationView lottieAnimationView = this.animationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        TextView textView2 = this.stateTextView;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
    }

    public final void hideStatus() {
        LottieAnimationView lottieAnimationView = this.animationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        TextView textView = this.stateTextView;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public static /* synthetic */ void setAnimationStatus$default(VirtualGuestQueueLoader virtualGuestQueueLoader, String str, long j, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            j = 500;
        }
        virtualGuestQueueLoader.setAnimationStatus(str, j, function0);
    }

    public final void setAnimationStatus(String status, long duration, Function0<Unit> nextAction) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(nextAction, "nextAction");
        VirtualGuestChatAnimationUtilsKt.setLoaderFadeInAnimation(this, duration, status, nextAction);
    }

    public static /* synthetic */ void removeAnimationStatus$default(VirtualGuestQueueLoader virtualGuestQueueLoader, long j, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 300;
        }
        virtualGuestQueueLoader.removeAnimationStatus(j, function0);
    }

    public final void removeAnimationStatus(long duration, Function0<Unit> nextFlowAnimation) {
        Intrinsics.checkNotNullParameter(nextFlowAnimation, "nextFlowAnimation");
        VirtualGuestChatAnimationUtilsKt.setLoaderFadeOutAnimation(this, duration, nextFlowAnimation);
    }
}
