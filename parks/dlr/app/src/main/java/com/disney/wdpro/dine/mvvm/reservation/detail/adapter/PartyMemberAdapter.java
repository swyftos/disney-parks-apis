package com.disney.wdpro.dine.mvvm.reservation.detail.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.ui.databinding.DinePartyMemberItemBinding;
import com.disney.wdpro.support.widget.CircleImageView;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/PartyMemberAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/PartyMemberAdapter$ViewHolder;", "<init>", "()V", "", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/PartyMemberRecyclerModel;", "list", "", "setParty", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/PartyMemberAdapter$ViewHolder;", "getItemCount", "()I", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/PartyMemberAdapter$ViewHolder;I)V", "partyMemberList", "Ljava/util/List;", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PartyMemberAdapter extends RecyclerView.h<ViewHolder> {

    @NotNull
    private List<PartyMemberRecyclerModel> partyMemberList = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/PartyMemberAdapter$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DinePartyMemberItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/PartyMemberRecyclerModel;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPartyMemberAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartyMemberAdapter.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/PartyMemberAdapter$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,41:1\n20#2:42\n*S KotlinDebug\n*F\n+ 1 PartyMemberAdapter.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/adapter/PartyMemberAdapter$ViewHolder\n*L\n31#1:42\n*E\n"})
    public static final class ViewHolder extends LayoutViewHolder<DinePartyMemberItemBinding> {
        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DinePartyMemberItemBinding dinePartyMemberItemBindingInflate = DinePartyMemberItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dinePartyMemberItemBindingInflate, "create(...)");
            super(dinePartyMemberItemBindingInflate);
        }

        public final void bind$dine_ui_release(@NotNull PartyMemberRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            DinePartyMemberItemBinding binding = getBinding();
            binding.partyMemberName.setText(item.getName());
            CircleImageView circleImageView = binding.partyMemberAvatar;
            Intrinsics.checkNotNullExpressionValue(circleImageView, "partyMemberAvatar");
            ViewExtensionsKt.loadAvatarInto(circleImageView, item.getImageUrl());
        }
    }

    public int getItemCount() {
        return this.partyMemberList.size();
    }

    public final void setParty(@NotNull List<PartyMemberRecyclerModel> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.partyMemberList = list;
        notifyDataSetChanged();
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind$dine_ui_release(this.partyMemberList.get(position));
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent);
    }
}
