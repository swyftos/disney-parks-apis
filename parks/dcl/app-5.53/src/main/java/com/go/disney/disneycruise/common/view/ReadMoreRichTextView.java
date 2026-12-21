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
import com.go.disney.disneycruise.common.adapter.ReadMoreRichTextRM;
import com.go.disney.disneycruise.common.ext.ViewUtils;
import com.go.disney.disneycruise.common.model.sdui.templates.Template431;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReadMoreRichTextView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018R\u001b\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\n \f*\u0004\u0018\u00010\u00110\u0011¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/go/disney/disneycruise/common/view/ReadMoreRichTextView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "previewContent", "Lcom/go/disney/disneycruise/common/view/RichTextView;", "kotlin.jvm.PlatformType", "getPreviewContent", "()Lcom/go/disney/disneycruise/common/view/RichTextView;", "Lcom/go/disney/disneycruise/common/view/RichTextView;", "expandLabel", "Landroid/widget/TextView;", "getExpandLabel", "()Landroid/widget/TextView;", "Landroid/widget/TextView;", "render", "", "model", "Lcom/go/disney/disneycruise/common/adapter/ReadMoreRichTextRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ReadMoreRichTextView extends ConstraintLayout {
    private final TextView expandLabel;
    private final RichTextView previewContent;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ReadMoreRichTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ReadMoreRichTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ReadMoreRichTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_read_more_rich_text, (ViewGroup) this, true);
        this.previewContent = (RichTextView) findViewById(R$id.previewContent);
        this.expandLabel = (TextView) findViewById(R$id.expandLabel);
    }

    public final RichTextView getPreviewContent() {
        return this.previewContent;
    }

    public final TextView getExpandLabel() {
        return this.expandLabel;
    }

    public final void render(ReadMoreRichTextRM model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Template431 previewContent = model.getPreviewContent();
        this.previewContent.setRichText(previewContent != null ? previewContent.getText() : null);
        String expandLabel = model.getExpandLabel();
        if (expandLabel == null || expandLabel.length() == 0) {
            this.expandLabel.setVisibility(8);
            return;
        }
        this.expandLabel.setText(model.getExpandLabel());
        this.expandLabel.setContentDescription(model.getAccessibilityExpandLabel());
        TextView textView = this.expandLabel;
        Intrinsics.checkNotNullExpressionValue(textView, "expandLabel");
        ViewUtils.setAccessibilityDelegate(textView, R$string.button_action);
    }
}
