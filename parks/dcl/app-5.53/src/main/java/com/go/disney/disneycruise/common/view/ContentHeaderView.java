package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.ContentHeaderRM;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentHeaderView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\n\u001a\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/common/view/ContentHeaderView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "articleContentHeader", "categoryTag", "Landroid/widget/TextView;", "title", "subtitle", "body", "render", "", "model", "Lcom/go/disney/disneycruise/common/adapter/ContentHeaderRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ContentHeaderView extends LinearLayoutCompat {
    private final ContentHeaderView articleContentHeader;
    private final TextView body;
    private final TextView categoryTag;
    private final TextView subtitle;
    private final TextView title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ContentHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ContentHeaderView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.view.View, com.go.disney.disneycruise.common.view.ContentHeaderView] */
    @JvmOverloads
    public ContentHeaderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.layout_article_content_header_view, (ViewGroup) this, true);
        ?? r2 = (ContentHeaderView) findViewById(R$id.articleContentHeader);
        this.articleContentHeader = r2;
        this.categoryTag = (TextView) r2.findViewById(R$id.categoryTag);
        this.title = (TextView) r2.findViewById(R$id.title);
        this.subtitle = (TextView) r2.findViewById(R$id.subtitle);
        this.body = (TextView) r2.findViewById(R$id.body);
    }

    public final void render(ContentHeaderRM model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.articleContentHeader.categoryTag.setText(model.getCategoryTag());
        this.articleContentHeader.categoryTag.setContentDescription(model.getCategoryTag());
        this.articleContentHeader.title.setText(model.getTitle());
        TextView textView = this.articleContentHeader.title;
        textView.setContentDescription(textView.getContext().getString(R$string.accessibility_label_comma_separate_heading, model.getAccessibilityTitle()));
        String subtitle = model.getSubtitle();
        if (subtitle == null || subtitle.length() == 0) {
            this.articleContentHeader.subtitle.setVisibility(4);
        } else {
            this.articleContentHeader.subtitle.setText(model.getSubtitle());
            this.articleContentHeader.subtitle.setContentDescription(model.getAccessibilitySubtitle());
        }
        String body = model.getBody();
        if (body == null || body.length() == 0) {
            this.articleContentHeader.body.setVisibility(8);
        } else {
            this.articleContentHeader.body.setText(model.getBody());
            this.articleContentHeader.body.setContentDescription(model.getAccessibilityBody());
        }
    }
}
