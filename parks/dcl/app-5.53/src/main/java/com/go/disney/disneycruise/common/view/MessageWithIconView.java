package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.MessageWithIcon;
import com.go.disney.disneycruise.common.model.MessageWithIconViewState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MessageWithIconView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/common/view/MessageWithIconView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "", "message", "setMessageText", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/common/model/MessageWithIconViewState;", "messageWithIconViewState", "render", "(Lcom/go/disney/disneycruise/common/model/MessageWithIconViewState;)V", "Landroid/widget/TextView;", "tv_message", "Landroid/widget/TextView;", "tv_error_icon", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nMessageWithIconView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageWithIconView.kt\ncom/go/disney/disneycruise/common/view/MessageWithIconView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
public final class MessageWithIconView extends ConstraintLayout {
    private TextView tv_error_icon;
    private TextView tv_message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MessageWithIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        LayoutInflater.from(getContext()).inflate(R$layout.view_message_with_icon, (ViewGroup) this, true);
        this.tv_message = (TextView) findViewById(R$id.tv_message);
        this.tv_error_icon = (TextView) findViewById(R$id.tv_error_icon);
        readAttributes(attributeSet, 0);
    }

    public final void setMessageText(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.tv_message.setText(message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void render(MessageWithIconViewState messageWithIconViewState) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(messageWithIconViewState, "messageWithIconViewState");
        if (messageWithIconViewState instanceof MessageWithIcon) {
            MessageWithIcon messageWithIcon = (MessageWithIcon) messageWithIconViewState;
            String messageText = messageWithIcon.getMessageText();
            if (messageText != null) {
                this.tv_message.setText(messageText);
            }
            String iconText = messageWithIcon.getIconText();
            if (iconText != null) {
                this.tv_error_icon.setText(iconText);
            }
            String messageContentDescription = messageWithIcon.getMessageContentDescription();
            if (messageContentDescription != null) {
                this.tv_message.setContentDescription(messageContentDescription);
            }
            Integer messageTopMargin = messageWithIcon.getMessageTopMargin();
            if (messageTopMargin != null) {
                int iIntValue2 = messageTopMargin.intValue();
                ViewGroup.LayoutParams layoutParams = this.tv_message.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = getContext().getResources().getDimensionPixelSize(iIntValue2);
            }
            Integer topMargin = messageWithIcon.getTopMargin();
            if (topMargin != null) {
                int iIntValue3 = topMargin.intValue();
                ViewGroup.LayoutParams layoutParams2 = this.tv_error_icon.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = getContext().getResources().getDimensionPixelSize(iIntValue3);
            }
            Integer backgroundResource = messageWithIcon.getBackgroundResource();
            if (backgroundResource != null) {
                setBackgroundResource(backgroundResource.intValue());
            }
            Integer iconSize = messageWithIcon.getIconSize();
            if (iconSize != null && (iIntValue = iconSize.intValue()) != 0) {
                this.tv_error_icon.setTextSize(getContext().getResources().getDimensionPixelSize(iIntValue));
            }
            Integer iconColor = messageWithIcon.getIconColor();
            if (iconColor != null) {
                this.tv_error_icon.setTextColor(ContextCompat.getColor(getContext(), iconColor.intValue()));
            }
            Integer messageLeftMargin = messageWithIcon.getMessageLeftMargin();
            if (messageLeftMargin != null) {
                int iIntValue4 = messageLeftMargin.intValue();
                ViewGroup.LayoutParams layoutParams3 = this.tv_message.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = getContext().getResources().getDimensionPixelSize(iIntValue4);
            }
            Integer messageRightMargin = messageWithIcon.getMessageRightMargin();
            if (messageRightMargin != null) {
                int iIntValue5 = messageRightMargin.intValue();
                ViewGroup.LayoutParams layoutParams4 = this.tv_message.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = getContext().getResources().getDimensionPixelSize(iIntValue5);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.MessageWithIconView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.MessageWithIconView_messageText);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.MessageWithIconView_iconText);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.MessageWithIconView_iconTextSize, 0.0f);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.MessageWithIconView_iconTextColor, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.MessageWithIconView_iconFontPadding, true);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R$styleable.MessageWithIconView_iconHeight, 0.0f);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MessageWithIconView_messageMarginTop, -1);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MessageWithIconView_messageMarginLeft, R.dimen.margin_xxlarge);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MessageWithIconView_messageMarginRight, R.dimen.margin_xxlarge);
        typedArrayObtainStyledAttributes.recycle();
        if (color != 0) {
            this.tv_error_icon.setTextColor(color);
        }
        if (!z) {
            this.tv_error_icon.setIncludeFontPadding(z);
        }
        if (dimension != 0.0f) {
            this.tv_error_icon.setTextSize(dimension);
        }
        if (dimension2 != 0.0f) {
            this.tv_error_icon.getLayoutParams().height = (int) dimension2;
        }
        if (dimensionPixelSize != -1) {
            ViewGroup.LayoutParams layoutParams = this.tv_message.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = dimensionPixelSize;
        }
        render(new MessageWithIcon(string, string2, null, null, null, Integer.valueOf(dimensionPixelSize2), Integer.valueOf(dimensionPixelSize3), null, null, null, 924, null));
    }
}
