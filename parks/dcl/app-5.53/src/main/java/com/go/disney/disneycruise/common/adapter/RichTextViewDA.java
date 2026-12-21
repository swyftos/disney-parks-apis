package com.go.disney.disneycruise.common.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import com.go.disney.disneycruise.common.view.RichTextView;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.RichTextStyles;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RichTextViewDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/RichTextViewDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/RichTextViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/RichTextViewRM;", "onHyperlinkClickListener", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "richTextStyles", "Lcom/go/disney/disneycruise/widget/RichTextStyles;", "<init>", "(Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;Lcom/go/disney/disneycruise/widget/RichTextStyles;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class RichTextViewDA implements DelegateAdapter<ViewHolder, RichTextViewRM> {
    private final OnHyperlinkClickListener onHyperlinkClickListener;
    private final RichTextStyles richTextStyles;

    public RichTextViewDA(OnHyperlinkClickListener onHyperlinkClickListener, RichTextStyles richTextStyles) {
        Intrinsics.checkNotNullParameter(onHyperlinkClickListener, "onHyperlinkClickListener");
        this.onHyperlinkClickListener = onHyperlinkClickListener;
        this.richTextStyles = richTextStyles;
    }

    public /* synthetic */ RichTextViewDA(OnHyperlinkClickListener onHyperlinkClickListener, RichTextStyles richTextStyles, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(onHyperlinkClickListener, (i & 2) != 0 ? null : richTextStyles);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, RichTextViewRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: RichTextViewDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/RichTextViewDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/RichTextViewRM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/RichTextViewDA;Landroid/view/ViewGroup;)V", "bind", "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nRichTextViewDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RichTextViewDA.kt\ncom/go/disney/disneycruise/common/adapter/RichTextViewDA$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<RichTextViewRM> {
        final /* synthetic */ RichTextViewDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RichTextViewDA richTextViewDA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.layout_rich_text_view);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = richTextViewDA;
        }

        public void bind$dcl_commons_release(RichTextViewRM item) {
            int iIntValue;
            int iIntValue2;
            int iIntValue3;
            Intrinsics.checkNotNullParameter(item, "item");
            Object obj = ((RecyclerView.ViewHolder) this).itemView;
            Intrinsics.checkNotNullExpressionValue(obj, "itemView");
            if (obj instanceof RichTextView) {
                RichTextView richTextView = (RichTextView) obj;
                richTextView.setHyperLinkClickListener(this.this$0.onHyperlinkClickListener);
                richTextView.setRichTextStyles(this.this$0.richTextStyles);
                String richText = item.getRichText();
                if (richText != null) {
                    richTextView.setRichText(richText);
                }
                Integer horizontalPadding = item.getHorizontalPadding();
                int dimensionPixelSize = 0;
                int dimensionPixelSize2 = (horizontalPadding == null || (iIntValue3 = horizontalPadding.intValue()) <= 0) ? 0 : ((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelSize(iIntValue3);
                Integer topPadding = item.getTopPadding();
                int dimensionPixelSize3 = (topPadding == null || (iIntValue2 = topPadding.intValue()) <= 0) ? 0 : ((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelSize(iIntValue2);
                Integer bottomPadding = item.getBottomPadding();
                if (bottomPadding != null && (iIntValue = bottomPadding.intValue()) > 0) {
                    dimensionPixelSize = ((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelSize(iIntValue);
                }
                ((RecyclerView.ViewHolder) this).itemView.setPadding(dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize2, dimensionPixelSize);
                Integer bgColor = item.getBgColor();
                if (bgColor != null) {
                    int iIntValue4 = bgColor.intValue();
                    View view = ((RecyclerView.ViewHolder) this).itemView;
                    view.setBackgroundColor(ContextCompat.getColor(view.getContext(), iIntValue4));
                }
            }
        }
    }
}
