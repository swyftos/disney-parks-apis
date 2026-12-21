package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.CardCounterModel;
import com.go.disney.disneycruise.common.model.CardCounterViewState;
import com.go.disney.disneycruise.widget.PositionInLineTicker;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CardCounterView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR*\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'R(\u0010/\u001a\u0004\u0018\u00010\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u00104\u001a\u0004\u0018\u00010\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u00107\u001a\u0004\u0018\u00010\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u00101\"\u0004\b6\u00103¨\u00068"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CardCounterView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "Lcom/go/disney/disneycruise/common/model/CardCounterViewState;", "cardCounterViewState", "render", "(Lcom/go/disney/disneycruise/common/model/CardCounterViewState;)V", "numberOfPositionToFlip", "", "countDownToNumber", "playIntroAnimation", "(IZ)Ljava/lang/Boolean;", "_positionInt", "Ljava/lang/Integer;", "", "_messageString", "Ljava/lang/String;", "_infoString", "value", "isEmojiVisible", "Z", "()Z", "setEmojiVisible", "(Z)V", "Lcom/go/disney/disneycruise/widget/PositionInLineTicker;", "positionView", "Lcom/go/disney/disneycruise/widget/PositionInLineTicker;", "Landroid/widget/TextView;", "messageView", "Landroid/widget/TextView;", "tickerContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "infoView", "getPositionInt", "()Ljava/lang/Integer;", "setPositionInt", "(Ljava/lang/Integer;)V", "positionInt", "getMessageString", "()Ljava/lang/String;", "setMessageString", "(Ljava/lang/String;)V", "messageString", "getInfoString", "setInfoString", "infoString", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nCardCounterView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardCounterView.kt\ncom/go/disney/disneycruise/common/view/CardCounterView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1#2:152\n*E\n"})
public final class CardCounterView extends ConstraintLayout {
    private String _infoString;
    private String _messageString;
    private Integer _positionInt;
    private final TextView infoView;
    private boolean isEmojiVisible;
    private final TextView messageView;
    private final PositionInLineTicker positionView;
    private final ConstraintLayout tickerContainer;

    /* JADX INFO: renamed from: getPositionInt, reason: from getter */
    public final Integer get_positionInt() {
        return this._positionInt;
    }

    public final void setPositionInt(Integer num) {
        String string;
        this._positionInt = num;
        PositionInLineTicker positionInLineTicker = this.positionView;
        if (positionInLineTicker != null) {
            positionInLineTicker.setAnimatedPosition(num != null ? num.intValue() : 0);
        }
        PositionInLineTicker positionInLineTicker2 = this.positionView;
        Integer num2 = this._positionInt;
        if (num2 == null || (string = num2.toString()) == null) {
            string = "0";
        }
        positionInLineTicker2.setContentDescription(string);
    }

    /* JADX INFO: renamed from: getMessageString, reason: from getter */
    public final String get_messageString() {
        return this._messageString;
    }

    public final void setMessageString(String str) {
        this._messageString = str;
        TextView textView = this.messageView;
        if (textView != null) {
            textView.setText(str);
        }
    }

    /* JADX INFO: renamed from: getInfoString, reason: from getter */
    public final String get_infoString() {
        return this._infoString;
    }

    public final void setInfoString(String str) {
        this._infoString = str;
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CardCounterView(Context context, AttributeSet attributeSet) throws NoWhenBranchMatchedException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        LayoutInflater.from(getContext()).inflate(R$layout.view_card_counter, (ViewGroup) this, true);
        this.positionView = (PositionInLineTicker) findViewById(R$id.positionView);
        this.messageView = (TextView) findViewById(R$id.messageView);
        ConstraintLayout constraintLayoutFindViewById = findViewById(R$id.tickerContainer);
        this.tickerContainer = constraintLayoutFindViewById;
        this.infoView = (TextView) findViewById(R$id.infoView);
        ViewCompat.setAccessibilityDelegate(constraintLayoutFindViewById, new AccessibilityDelegateCompat() { // from class: com.go.disney.disneycruise.common.view.CardCounterView.1
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                StringBuilder sb = new StringBuilder();
                sb.append(Math.abs(CardCounterView.this.positionView.getPosition()));
                sb.append(' ');
                sb.append((Object) CardCounterView.this.messageView.getText());
                info.setText(sb.toString());
            }
        });
        readAttributes(attributeSet, 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) throws NoWhenBranchMatchedException {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.CardCounterView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this._positionInt = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(R$styleable.CardCounterView_counterPosition, 0));
        this._messageString = typedArrayObtainStyledAttributes.getString(R$styleable.CardCounterView_counterMessage);
        this._infoString = typedArrayObtainStyledAttributes.getString(R$styleable.CardCounterView_counterInfo);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CardCounterView_messageTextAppearance, R$style.Polaris_TextAvenir_S_4_W);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.CardCounterView_infoTextAppearance, R$style.Polaris_TextAvenir_B_4_W);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CardCounterView_CardCounterViewIsEmojiVisible, false);
        typedArrayObtainStyledAttributes.recycle();
        Integer num = this._positionInt;
        render(new CardCounterModel(num != null ? num.intValue() : 0, this._messageString, this._infoString, Integer.valueOf(resourceId), Integer.valueOf(resourceId2), null, z, 32, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void render(CardCounterViewState cardCounterViewState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cardCounterViewState, "cardCounterViewState");
        if (!(cardCounterViewState instanceof CardCounterModel)) {
            throw new NoWhenBranchMatchedException();
        }
        CardCounterModel cardCounterModel = (CardCounterModel) cardCounterViewState;
        setEmojiVisible(cardCounterModel.getIsEmojiVisible());
        setPositionInt(Integer.valueOf(cardCounterModel.getPosition()));
        setMessageString(cardCounterModel.getMessage());
        setInfoString(cardCounterModel.getInfo());
        Integer messageTextAppearance = cardCounterModel.getMessageTextAppearance();
        if (messageTextAppearance != null) {
            int iIntValue = messageTextAppearance.intValue();
            TextView textView = this.messageView;
            if (textView != null) {
                textView.setTextAppearance(iIntValue);
            }
        }
        Integer infoTextAppearance = cardCounterModel.getInfoTextAppearance();
        if (infoTextAppearance != null) {
            int iIntValue2 = infoTextAppearance.intValue();
            TextView textView2 = this.infoView;
            if (textView2 != null) {
                textView2.setTextAppearance(iIntValue2);
            }
        }
        Integer background = cardCounterModel.getBackground();
        if (background != null) {
            setBackground(ContextCompat.getDrawable(getContext(), background.intValue()));
        }
    }

    public static /* synthetic */ Boolean playIntroAnimation$default(CardCounterView cardCounterView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 5;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        return cardCounterView.playIntroAnimation(i, z);
    }

    public final Boolean playIntroAnimation(int numberOfPositionToFlip, boolean countDownToNumber) {
        PositionInLineTicker positionInLineTicker = this.positionView;
        if (positionInLineTicker != null) {
            return Boolean.valueOf(positionInLineTicker.playIntroAnimation(numberOfPositionToFlip, countDownToNumber));
        }
        return null;
    }
}
