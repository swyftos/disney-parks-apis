package com.disney.wdpro.mstemplate.base;

import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u000b\u001a\u00020\f2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\bJ\u0018\u0010\u000e\u001a\u00020\f2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\bJ\u0006\u0010\u000f\u001a\u00020\u0010R\u0018\u0010\u0007\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mstemplate/base/HeaderFooterAdapter;", "T", "VB", "Landroidx/viewbinding/ViewBinding;", "Lcom/disney/wdpro/mstemplate/base/BaseViewBindingAdapter;", "<init>", "()V", "headerAdapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "footerAdapter", "setHeaderAdapter", "", "adapter", "setFooterAdapter", "asConcatAdapter", "Landroidx/recyclerview/widget/ConcatAdapter;", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class HeaderFooterAdapter<T, VB extends ViewBinding> extends BaseViewBindingAdapter<T, VB> {
    private RecyclerView.Adapter footerAdapter;
    private RecyclerView.Adapter headerAdapter;

    public final ConcatAdapter asConcatAdapter() {
        ArrayList arrayList = new ArrayList();
        RecyclerView.Adapter adapter = this.headerAdapter;
        if (adapter != null) {
            arrayList.add(adapter);
        }
        arrayList.add(this);
        RecyclerView.Adapter adapter2 = this.footerAdapter;
        if (adapter2 != null) {
            arrayList.add(adapter2);
        }
        return new ConcatAdapter(arrayList);
    }

    public final void setFooterAdapter(RecyclerView.Adapter adapter) {
        this.footerAdapter = adapter;
    }

    public final void setHeaderAdapter(RecyclerView.Adapter adapter) {
        this.headerAdapter = adapter;
    }
}
