package com.disney.wdpro.ma.support.jam;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.f0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamPartyMemberCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "PartyMemberViewHolderType", "GuestModelType", "Landroidx/recyclerview/widget/RecyclerView$h;", "", "guestModels", "<init>", "(Ljava/util/List;)V", "", "getItemCount", "()I", "getLayout", "Landroid/view/View;", "view", "getPartyMemberViewHolder", "(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$f0;", "Ljava/util/List;", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MAJamPartyMemberCardAdapter<PartyMemberViewHolderType extends RecyclerView.f0, GuestModelType> extends RecyclerView.h<PartyMemberViewHolderType> {
    private final List<GuestModelType> guestModels;

    /* JADX WARN: Multi-variable type inference failed */
    public MAJamPartyMemberCardAdapter(List<? extends GuestModelType> list) {
        Intrinsics.checkNotNullParameter(list, "guestModels");
        this.guestModels = list;
    }

    public int getItemCount() {
        return this.guestModels.size();
    }

    public abstract int getLayout();

    public abstract PartyMemberViewHolderType getPartyMemberViewHolder(View view);

    public PartyMemberViewHolderType onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(getLayout(), parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return (PartyMemberViewHolderType) getPartyMemberViewHolder(viewInflate);
    }
}
