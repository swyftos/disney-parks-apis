package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.util.LinkAccessibilityHelper;
import com.go.disney.disneycruise.util.RichTextTagHandler;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.RichTextStyles;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RichTextParagraphView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0007J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000bJ\u0010\u0010\u0016\u001a\u00020\u00122\b\u0010\f\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u0017\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/common/view/RichTextParagraphView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "richTextTagHandler", "Lcom/go/disney/disneycruise/util/RichTextTagHandler;", "hyperlinkClickListener", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "richTextStyles", "Lcom/go/disney/disneycruise/widget/RichTextStyles;", "hyperLinkTextDefaultStyle", "setHyperLinkTextDefaultStyle", "", "style", "setRichTextHandler", "handler", "setHyperLinkClickListener", "setRichTextStyles", "setRichText", "richTextString", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nRichTextParagraphView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichTextParagraphView.kt\ncom/go/disney/disneycruise/common/view/RichTextParagraphView\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,91:1\n216#2,2:92\n*S KotlinDebug\n*F\n+ 1 RichTextParagraphView.kt\ncom/go/disney/disneycruise/common/view/RichTextParagraphView\n*L\n55#1:92,2\n*E\n"})
public final class RichTextParagraphView extends AppCompatTextView {
    private int hyperLinkTextDefaultStyle;
    private OnHyperlinkClickListener hyperlinkClickListener;
    private RichTextStyles richTextStyles;
    private RichTextTagHandler richTextTagHandler;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RichTextParagraphView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RichTextParagraphView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RichTextParagraphView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.richTextTagHandler = new RichTextTagHandler.RichTextTagHandlerBuilder(context).build();
        this.hyperLinkTextDefaultStyle = R$style.Polaris_TextAvenir_B_3_P;
    }

    public final void setHyperLinkTextDefaultStyle(int style) {
        this.hyperLinkTextDefaultStyle = style;
    }

    public final void setRichTextHandler(RichTextTagHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.richTextTagHandler = handler;
    }

    public final void setHyperLinkClickListener(OnHyperlinkClickListener hyperlinkClickListener) {
        this.hyperlinkClickListener = hyperlinkClickListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setRichTextStyles(RichTextStyles richTextStyles) {
        this.richTextStyles = richTextStyles;
        if (richTextStyles != null) {
            RichTextTagHandler.RichTextTagHandlerBuilder richTextTagHandlerBuilder = new RichTextTagHandler.RichTextTagHandlerBuilder(getContext());
            for (Map.Entry<String, Integer> entry : richTextStyles.toMap().entrySet()) {
                richTextTagHandlerBuilder.textAppearance(entry.getValue().intValue(), entry.getKey());
            }
            this.richTextTagHandler = richTextTagHandlerBuilder.build();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setRichText(String richTextString) {
        Integer hyperLinkStyle;
        Intrinsics.checkNotNullParameter(richTextString, "richTextString");
        RichTextTagHandler richTextTagHandler = this.richTextTagHandler;
        OnHyperlinkClickListener onHyperlinkClickListener = this.hyperlinkClickListener;
        Context context = getContext();
        RichTextStyles richTextStyles = this.richTextStyles;
        setText(StringUtils.fromHtml(richTextString, richTextTagHandler, onHyperlinkClickListener, new TextAppearanceSpan(context, (richTextStyles == null || (hyperLinkStyle = richTextStyles.getHyperLinkStyle()) == null) ? this.hyperLinkTextDefaultStyle : hyperLinkStyle.intValue())));
        setMovementMethod(LinkMovementMethod.getInstance());
        setLineSpacing(getResources().getDimension(R$dimen.text_line_spacing_extra), 1.2f);
        if (StringUtils.hasHyperLink(richTextString)) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ViewCompat.setAccessibilityDelegate(this, new LinkAccessibilityHelper(this, context2, getContext().getString(R$string.rich_text_view_link_cta)));
        }
        if (StringUtils.isHtmlList(richTextString)) {
            setPadding(24, 0, 0, 0);
        }
    }
}
