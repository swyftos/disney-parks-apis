package com.disney.wdpro.ma.support.jam;

import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u001a\u0010\u0018R(\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001c0\u001b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150!8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010&\u001a\u00020%8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "<init>", "()V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "getItemViewType", "(I)I", "", "Lcom/disney/wdpro/commons/adapter/g;", "sections", "addSections", "(Ljava/util/List;)V", "updatedSections", "updateSections", "Landroidx/collection/m1;", "Lcom/disney/wdpro/commons/adapter/c;", "delegateAdapters", "Landroidx/collection/m1;", "getDelegateAdapters", "()Landroidx/collection/m1;", "", "Ljava/util/List;", "getSections", "()Ljava/util/List;", "Landroidx/recyclerview/widget/RecyclerView$w;", "partyMemberViewPool", "Landroidx/recyclerview/widget/RecyclerView$w;", "getPartyMemberViewPool", "()Landroidx/recyclerview/widget/RecyclerView$w;", "JAMSectionDiffCallback", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MAJamAdapter extends RecyclerView.h<RecyclerView.g0> {

    @NotNull
    private final m1<com.disney.wdpro.commons.adapter.c<?, ?>> delegateAdapters = new m1<>(2);

    @NotNull
    private final List<g> sections = new ArrayList();

    @NotNull
    private final RecyclerView.w partyMemberViewPool = new RecyclerView.w();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamAdapter$JAMSectionDiffCallback;", "Landroidx/recyclerview/widget/h$b;", "", "Lcom/disney/wdpro/commons/adapter/g;", "oldList", "newList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "getOldListSize", "()I", "getNewListSize", "areContentsTheSame", "Ljava/util/List;", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class JAMSectionDiffCallback extends h.b {

        @NotNull
        private final List<g> newList;

        @NotNull
        private final List<g> oldList;

        public JAMSectionDiffCallback(@NotNull List<? extends g> list, @NotNull List<? extends g> list2) {
            Intrinsics.checkNotNullParameter(list, "oldList");
            Intrinsics.checkNotNullParameter(list2, "newList");
            this.oldList = list;
            this.newList = list2;
        }

        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            return Intrinsics.areEqual(this.oldList.get(oldItemPosition), this.newList.get(newItemPosition));
        }

        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            g gVar = this.oldList.get(oldItemPosition);
            g gVar2 = this.newList.get(newItemPosition);
            if ((gVar instanceof MAJamSection) && (gVar2 instanceof MAJamSection)) {
                return Intrinsics.areEqual(((MAJamSection) gVar).getConflictType(), ((MAJamSection) gVar2).getConflictType());
            }
            if ((gVar instanceof MAHorzLineDelegateAdapter.MAHorzLineViewType) && (gVar2 instanceof MAHorzLineDelegateAdapter.MAHorzLineViewType)) {
                return Intrinsics.areEqual(gVar, gVar2);
            }
            return false;
        }

        public int getNewListSize() {
            return this.newList.size();
        }

        public int getOldListSize() {
            return this.oldList.size();
        }
    }

    public final void addSections(@NotNull List<? extends g> sections) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.sections.clear();
        this.sections.addAll(sections);
        notifyDataSetChanged();
    }

    @NotNull
    protected final m1<com.disney.wdpro.commons.adapter.c<?, ?>> getDelegateAdapters() {
        return this.delegateAdapters;
    }

    public int getItemCount() {
        return this.sections.size();
    }

    public int getItemViewType(int position) {
        return this.sections.get(position).getViewType();
    }

    @NotNull
    protected final RecyclerView.w getPartyMemberViewPool() {
        return this.partyMemberViewPool;
    }

    @NotNull
    protected final List<g> getSections() {
        return this.sections;
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(position);
        g gVar = this.sections.get(position);
        Object objE = this.delegateAdapters.e(itemViewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        ((com.disney.wdpro.commons.adapter.c) objE).onBindViewHolder(holder, gVar);
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        if (objE == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        RecyclerView.g0 g0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return g0VarOnCreateViewHolder;
    }

    public final void updateSections(@NotNull List<? extends g> updatedSections) {
        Intrinsics.checkNotNullParameter(updatedSections, "updatedSections");
        h.e eVarB = h.b(new JAMSectionDiffCallback(this.sections, updatedSections));
        Intrinsics.checkNotNullExpressionValue(eVarB, "calculateDiff(...)");
        this.sections.clear();
        this.sections.addAll(updatedSections);
        eVarB.c(this);
    }
}
