package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CollapsableEntryPointCta.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0010J\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015J&\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/common/view/CollapsableEntryPointCta;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "entry_chat_title_text", "Landroid/widget/TextView;", "entry_chat_subtitle_text", "setTitleText", "", "title", "", "setSubtitleText", "subtitle", "setCollapsedState", "status", "", "setPaddingToTitle", "start", "top", "end", "bottom", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class CollapsableEntryPointCta extends CardView {
    private final TextView entry_chat_subtitle_text;
    private final TextView entry_chat_title_text;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CollapsableEntryPointCta(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CollapsableEntryPointCta(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CollapsableEntryPointCta(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_common_collapsable_entry_point_cta, (ViewGroup) this, true);
        this.entry_chat_title_text = (TextView) findViewById(R$id.entry_chat_title_text);
        this.entry_chat_subtitle_text = (TextView) findViewById(R$id.entry_chat_subtitle_text);
    }

    public final void setTitleText(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (StringsKt.isBlank(title)) {
            return;
        }
        this.entry_chat_title_text.setText(title);
    }

    public final void setSubtitleText(String subtitle) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        if (StringsKt.isBlank(subtitle)) {
            return;
        }
        this.entry_chat_subtitle_text.setText(subtitle);
    }

    public final void setCollapsedState(boolean status) {
        if (status) {
            this.entry_chat_subtitle_text.setVisibility(8);
            int i = R.dimen.zero_dimen;
            setPaddingToTitle(i, i, i, R.dimen.margin_normal);
        } else {
            this.entry_chat_subtitle_text.setVisibility(0);
            int i2 = R.dimen.zero_dimen;
            setPaddingToTitle(i2, i2, i2, R$dimen.entry_point_2dp);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setPaddingToTitle(int start, int top, int end, int bottom) {
        this.entry_chat_title_text.setPaddingRelative(getContext().getResources().getDimensionPixelSize(start), getContext().getResources().getDimensionPixelSize(top), getContext().getResources().getDimensionPixelSize(end), getContext().getResources().getDimensionPixelSize(bottom));
    }
}
