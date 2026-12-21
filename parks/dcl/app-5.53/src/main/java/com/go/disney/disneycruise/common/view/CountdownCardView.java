package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.CountdownCardRM;
import com.go.disney.disneycruise.common.ext.ViewUtils;
import com.go.disney.disneycruise.widget.PositionInLineTicker;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CountdownCardView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R.\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR.\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u0019\u001a\u0004\u0018\u00010 8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R.\u0010'\u001a\u0004\u0018\u00010 2\b\u0010\u0019\u001a\u0004\u0018\u00010 8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R*\u0010*\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0015\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00101\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00105¨\u00068"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CountdownCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/go/disney/disneycruise/common/adapter/CountdownCardRM;", "model", "", "render", "(Lcom/go/disney/disneycruise/common/adapter/CountdownCardRM;)V", "numberOfPositionToFlip", "", "countDownToNumber", "playIntroAnimation", "(IZ)Ljava/lang/Boolean;", "isAnimationPlayed", "Z", "Ljava/lang/Runnable;", "runnable", "Ljava/lang/Runnable;", "value", "positionInt", "Ljava/lang/Integer;", "getPositionInt", "()Ljava/lang/Integer;", "setPositionInt", "(Ljava/lang/Integer;)V", "", "messageString", "Ljava/lang/String;", "getMessageString", "()Ljava/lang/String;", "setMessageString", "(Ljava/lang/String;)V", "infoString", "getInfoString", "setInfoString", "isEmojiVisible", "()Z", "setEmojiVisible", "(Z)V", "Lcom/go/disney/disneycruise/widget/PositionInLineTicker;", "positionView", "Lcom/go/disney/disneycruise/widget/PositionInLineTicker;", "tickerContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "messageView", "Landroid/widget/TextView;", "infoView", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CountdownCardView extends ConstraintLayout {
    private String infoString;
    private final TextView infoView;
    private boolean isAnimationPlayed;
    private boolean isEmojiVisible;
    private String messageString;
    private final TextView messageView;
    private Integer positionInt;
    private final PositionInLineTicker positionView;
    private Runnable runnable;
    private final ConstraintLayout tickerContainer;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountdownCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CountdownCardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CountdownCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.runnable = new Runnable() { // from class: com.go.disney.disneycruise.common.view.CountdownCardView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CountdownCardView.playIntroAnimation$default(this.f$0, 0, true, 1, null);
            }
        };
        this.positionInt = 0;
        this.isEmojiVisible = true;
        LayoutInflater.from(context).inflate(R$layout.view_countdown_card, (ViewGroup) this, true);
        this.positionView = (PositionInLineTicker) findViewById(R$id.positionView);
        this.tickerContainer = findViewById(R$id.tickerContainer);
        this.messageView = (TextView) findViewById(R$id.messageView);
        this.infoView = (TextView) findViewById(R$id.infoView);
    }

    public final Integer getPositionInt() {
        return this.positionInt;
    }

    public final void setPositionInt(Integer num) {
        String string;
        this.positionInt = num;
        PositionInLineTicker positionInLineTicker = this.positionView;
        if (positionInLineTicker != null) {
            positionInLineTicker.setFinalCardPosition(num != null ? num.intValue() : 0);
        }
        PositionInLineTicker positionInLineTicker2 = this.positionView;
        Integer num2 = this.positionInt;
        if (num2 == null || (string = num2.toString()) == null) {
            string = "0";
        }
        positionInLineTicker2.setContentDescription(string);
    }

    public final String getMessageString() {
        return this.messageString;
    }

    public final void setMessageString(String str) {
        this.messageString = str;
        TextView textView = this.messageView;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final String getInfoString() {
        return this.infoString;
    }

    public final void setInfoString(String str) {
        this.infoString = str;
        TextView textView = this.infoView;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void setEmojiVisible(boolean z) {
        PositionInLineTicker positionInLineTicker = this.positionView;
        if (positionInLineTicker != null) {
            positionInLineTicker.setEmojiVisibility(z);
        }
        this.isEmojiVisible = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void render(CountdownCardRM model) {
        Intrinsics.checkNotNullParameter(model, "model");
        setPositionInt(Integer.valueOf(model.getCountdownValue()));
        ViewUtils.setContentDescriptionInNodeInfo(this.tickerContainer, getContext().getString(R$string.accessibility_label_comma_separate_heading, Math.abs(this.positionView.getPosition()) + ' ' + model.getTitle()));
        setMessageString(model.getTitle());
        setInfoString(model.getBody());
        postDelayed(this.runnable, 100L);
    }

    public static /* synthetic */ Boolean playIntroAnimation$default(CountdownCardView countdownCardView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 5;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        return countdownCardView.playIntroAnimation(i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Boolean playIntroAnimation(int numberOfPositionToFlip, boolean countDownToNumber) {
        if (!this.isAnimationPlayed) {
            this.isAnimationPlayed = this.positionView.playIntroAnimation(numberOfPositionToFlip, countDownToNumber);
            postDelayed(this.runnable, 100L);
        }
        return Boolean.valueOf(this.isAnimationPlayed);
    }
}
