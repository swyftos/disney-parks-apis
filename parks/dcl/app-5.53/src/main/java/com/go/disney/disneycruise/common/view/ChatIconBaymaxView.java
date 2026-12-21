package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatIconBaymaxView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/common/view/ChatIconBaymaxView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "counter", "", "setCounter", "(I)V", "Landroid/widget/TextView;", "chatCount", "Landroid/widget/TextView;", "Landroid/widget/ImageView;", "chatIcon", "Landroid/widget/ImageView;", "chatFull", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChatIconBaymaxView extends RelativeLayout {
    private final TextView chatCount;
    private final ImageView chatFull;
    private final ImageView chatIcon;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChatIconBaymaxView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ChatIconBaymaxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(getContext(), R$layout.layout_new_chat_icon, this);
        TextView textView = (TextView) findViewById(R$id.chatCount);
        this.chatCount = textView;
        ImageView imageView = (ImageView) findViewById(R$id.chatIcon);
        this.chatIcon = imageView;
        ImageView imageView2 = (ImageView) findViewById(R$id.chatFull);
        this.chatFull = imageView2;
        textView.setVisibility(8);
        textView.setText("");
        imageView.setVisibility(0);
        imageView2.setVisibility(8);
    }

    public /* synthetic */ ChatIconBaymaxView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setCounter(int counter) {
        String strValueOf;
        if (counter <= 0) {
            this.chatCount.setVisibility(8);
            ImageView imageView = this.chatIcon;
            imageView.setVisibility(0);
            imageView.setContentDescription(imageView.getContext().getString(R$string.accessibility_chat_button_not_logged_user));
            this.chatFull.setVisibility(8);
            return;
        }
        TextView textView = this.chatCount;
        textView.setVisibility(0);
        textView.setImportantForAccessibility(2);
        if (counter <= 99) {
            strValueOf = String.valueOf(counter);
        } else {
            strValueOf = "···";
        }
        textView.setText(strValueOf);
        this.chatIcon.setVisibility(8);
        ImageView imageView2 = this.chatFull;
        imageView2.setVisibility(0);
        imageView2.setContentDescription(imageView2.getContext().getString(R$string.accessibility_chat_button_logged_user, Integer.valueOf(counter)));
    }
}
