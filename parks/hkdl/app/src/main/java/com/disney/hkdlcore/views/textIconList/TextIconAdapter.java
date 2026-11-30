package com.disney.hkdlcore.views.textIconList;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdluilib.view.textbutton.TextIconButton;
import com.disney.hkdluilib.view.textbutton.TextIconButtonDisplayModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R6\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/hkdlcore/views/textIconList/TextIconAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/hkdlcore/views/textIconList/TextIconAdapter$ViewHolder;", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "onClick", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/hkdlcore/views/textIconList/TextIconAdapter$ViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/hkdlcore/views/textIconList/TextIconAdapter$ViewHolder;I)V", "getItemCount", "()I", "Lkotlin/jvm/functions/Function1;", "getOnClick", "()Lkotlin/jvm/functions/Function1;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdluilib/view/textbutton/TextIconButtonDisplayModel;", "value", "textIconList", "Ljava/util/List;", "getTextIconList", "()Ljava/util/List;", "setTextIconList", "(Ljava/util/List;)V", "ViewHolder", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TextIconAdapter extends RecyclerView.h<ViewHolder> {
    public static final int $stable = 8;
    private final Function1<Integer, Unit> onClick;
    private List<TextIconButtonDisplayModel> textIconList;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/hkdlcore/views/textIconList/TextIconAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lcom/disney/hkdluilib/view/textbutton/TextIconButton;", "view", "<init>", "(Lcom/disney/hkdluilib/view/textbutton/TextIconButton;)V", "Lcom/disney/hkdluilib/view/textbutton/TextIconButton;", "getView", "()Lcom/disney/hkdluilib/view/textbutton/TextIconButton;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ViewHolder extends RecyclerView.f0 {
        public static final int $stable = 8;
        private final TextIconButton view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(TextIconButton textIconButton) {
            super(textIconButton);
            Intrinsics.checkNotNullParameter(textIconButton, "view");
            this.view = textIconButton;
        }

        public final TextIconButton getView() {
            return this.view;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TextIconAdapter(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "onClick");
        this.onClick = function1;
        this.textIconList = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1(TextIconAdapter textIconAdapter, int i, View view) {
        textIconAdapter.onClick.invoke(Integer.valueOf(i));
    }

    public int getItemCount() {
        return this.textIconList.size();
    }

    public final Function1<Integer, Unit> getOnClick() {
        return this.onClick;
    }

    public final List<TextIconButtonDisplayModel> getTextIconList() {
        return this.textIconList;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void setTextIconList(List<TextIconButtonDisplayModel> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.textIconList = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(ViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getView().bind(this.textIconList.get(position));
        ((RecyclerView.f0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlcore.views.textIconList.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextIconAdapter.onBindViewHolder$lambda$1(this.a, position, view);
            }
        });
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TextIconButton textIconButton = new TextIconButton(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        textIconButton.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new ViewHolder(textIconButton);
    }
}
