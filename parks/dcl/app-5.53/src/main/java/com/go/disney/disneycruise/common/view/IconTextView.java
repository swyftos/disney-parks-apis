package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$styleable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.templates.Template456;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IconTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/common/view/IconTextView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "", "readAttributes", "(Landroid/util/AttributeSet;I)V", "", "accessibilityDescription", "setAccessibilityDescription", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template456;", "template456", "render", "(Lcom/go/disney/disneycruise/common/model/sdui/templates/Template456;)V", "iconTextViewContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/ImageView;", "icon", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "text", "Landroid/widget/TextView;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class IconTextView extends ConstraintLayout {
    private final ImageView icon;
    private final ConstraintLayout iconTextViewContainer;
    private final TextView text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public IconTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        LayoutInflater.from(getContext()).inflate(R$layout.view_icon_text, (ViewGroup) this, true);
        this.iconTextViewContainer = findViewById(R$id.iconTextViewContainer);
        this.icon = (ImageView) findViewById(R$id.icon);
        this.text = (TextView) findViewById(R$id.text);
        readAttributes(attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void readAttributes(AttributeSet attrs, int defStyle) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R$styleable.IconTextView, defStyle, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.IconTextView_Icon);
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.IconTextView_Text);
        typedArrayObtainStyledAttributes.recycle();
        render(new Template456(null, new Media(null, null, string, null, null, 27, null), string2, null, 9, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void render(Template456 template456) {
        String accessibilityText;
        String text;
        Media icon;
        String mediaPath;
        if (template456 != null && template456.getTheme() != null) {
            if (Intrinsics.areEqual(template456.getTheme(), "white")) {
                this.iconTextViewContainer.setBackgroundColor(getContext().getColor(R.color.transparent));
                this.text.setTextColor(-1);
            } else {
                this.iconTextViewContainer.setBackgroundColor(getContext().getColor(R.color.transparent));
                this.text.setTextColor(getContext().getColor(R$color.snowball_blue_native));
            }
        }
        if (template456 != null && (icon = template456.getIcon()) != null && (mediaPath = icon.getMediaPath()) != null) {
            Picasso.get().load(mediaPath).placeholder(R$drawable.ic_dcl_notification_white).into(this.icon);
        }
        if (template456 != null && (text = template456.getText()) != null) {
            this.text.setText(text);
        }
        if (template456 == null || (accessibilityText = template456.getAccessibilityText()) == null) {
            return;
        }
        this.text.setContentDescription(accessibilityText);
    }

    private final void setAccessibilityDescription(String accessibilityDescription) {
        this.icon.setContentDescription(accessibilityDescription);
    }
}
