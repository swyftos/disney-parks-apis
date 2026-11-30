package com.disney.commerce.hkdlcommercelib.view.genericpopup;

import android.annotation.SuppressLint;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import h4.h;
import j70.d;
import j70.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\r\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R6\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/TextAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/TextAdapter$ViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", C4Constants.LogDomain.DEFAULT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/TextAdapter$ViewHolder;", "holder", "position", C4Constants.LogDomain.DEFAULT, "onBindViewHolder", "(Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/TextAdapter$ViewHolder;I)V", "getItemCount", "()I", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "value", "textList", "Ljava/util/List;", "getTextList", "()Ljava/util/List;", "setTextList", "(Ljava/util/List;)V", "ViewHolder", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TextAdapter extends RecyclerView.h<ViewHolder> {
    public static final int $stable = 8;
    private List<? extends CharSequence> textList = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/genericpopup/TextAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/widget/TextView;", "textView", "<init>", "(Landroid/widget/TextView;)V", "Landroid/widget/TextView;", "getTextView", "()Landroid/widget/TextView;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ViewHolder extends RecyclerView.f0 {
        public static final int $stable = 8;
        private final TextView textView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(TextView textView) {
            super(textView);
            Intrinsics.checkNotNullParameter(textView, "textView");
            this.textView = textView;
        }

        public final TextView getTextView() {
            return this.textView;
        }
    }

    public int getItemCount() {
        return this.textList.size();
    }

    public final List<CharSequence> getTextList() {
        return this.textList;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setTextList(List<? extends CharSequence> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.textList = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        TextView textView = holder.getTextView();
        textView.setText(this.textList.get(position));
        textView.setTypeface(h.h(textView.getContext(), f.twdc_font_roman));
        textView.setTextSize(0, textView.getResources().getDimension(d.font_size_14));
        textView.setTextColor(androidx.core.content.a.getColor(textView.getContext(), j70.c.hyperion_slate_900));
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        TextView textView = new TextView(parent.getContext());
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new ViewHolder(textView);
    }
}
