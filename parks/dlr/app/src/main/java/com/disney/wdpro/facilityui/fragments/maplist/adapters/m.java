package com.disney.wdpro.facilityui.fragments.maplist.adapters;

import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0004\b\u0016\u0018\u0000 +*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001,B'\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\u00152\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b¢\u0006\u0004\b \u0010!R4\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00070\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010*¨\u0006-"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/m;", "Lcom/disney/wdpro/commons/adapter/g;", "T", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "", "", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/n;", "delegateAdapterMap", "<init>", "(Ljava/util/Map;)V", "", "getItems", "()Ljava/util/List;", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "", "payloads", "(Landroidx/recyclerview/widget/RecyclerView$g0;ILjava/util/List;)V", "getItemCount", "()I", "getItemViewType", "(I)I", "items", "setItemsAndNotify", "(Ljava/util/List;)V", "Landroidx/collection/m1;", "delegateAdapters", "Landroidx/collection/m1;", "getDelegateAdapters", "()Landroidx/collection/m1;", "setDelegateAdapters", "(Landroidx/collection/m1;)V", "", "Ljava/util/List;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericMapListBaseAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMapListBaseAdapter.kt\ncom/disney/wdpro/facilityui/fragments/maplist/adapters/GenericMapListBaseAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
public class m<T extends com.disney.wdpro.commons.adapter.g> extends RecyclerView.h<RecyclerView.g0> {
    protected static final int NO_POSITION = -1;

    @NotNull
    private m1<n<RecyclerView.g0, com.disney.wdpro.commons.adapter.g>> delegateAdapters;

    @NotNull
    private List<T> items;

    public m(@NotNull Map<Integer, ? extends n<RecyclerView.g0, com.disney.wdpro.commons.adapter.g>> map) {
        Intrinsics.checkNotNullParameter(map, "delegateAdapterMap");
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.items = arrayListI;
        this.delegateAdapters = new m1<>(map.size());
        for (Map.Entry<Integer, ? extends n<RecyclerView.g0, com.disney.wdpro.commons.adapter.g>> entry : map.entrySet()) {
            this.delegateAdapters.k(entry.getKey().intValue(), entry.getValue());
        }
    }

    @NotNull
    public final m1<n<RecyclerView.g0, com.disney.wdpro.commons.adapter.g>> getDelegateAdapters() {
        return this.delegateAdapters;
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        T t = this.items.get(position);
        Intrinsics.checkNotNull(t);
        return t.getViewType();
    }

    @NotNull
    public final List<T> getItems() {
        return this.items;
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (position < 0 || position >= this.items.size()) {
            return;
        }
        n nVar = (n) this.delegateAdapters.e(getItemViewType(position));
        T t = this.items.get(position);
        if (t == null || nVar == null) {
            return;
        }
        nVar.c(holder, t, getItemCount(), position);
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        n nVar = (n) this.delegateAdapters.e(viewType);
        if (nVar == null) {
            throw new IllegalStateException("The method onCreateViewHolder cannot return null");
        }
        RecyclerView.g0 g0VarOnCreateViewHolder = nVar.onCreateViewHolder(parent);
        Intrinsics.checkNotNull(g0VarOnCreateViewHolder, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
        return g0VarOnCreateViewHolder;
    }

    public final void setItemsAndNotify(@Nullable List<? extends T> items) {
        this.items.clear();
        if (items != null) {
            this.items.addAll(items);
        }
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position, @NotNull List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        n nVar = (n) this.delegateAdapters.e(getItemViewType(position));
        if (nVar != null) {
            if (com.disney.wdpro.commons.utils.d.a(payloads)) {
                onBindViewHolder(holder, position);
                return;
            }
            T t = this.items.get(position);
            if (t != null) {
                nVar.e(holder, t, payloads, getItemCount(), position);
            }
        }
    }
}
