package com.disney.wdpro.facilityui.search;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.l2;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uo.SAYTCell;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/search/r0;", "Lcom/disney/wdpro/facilityui/search/g;", "Lcom/disney/wdpro/facilityui/search/c;", "Luo/a;", "Lcom/disney/wdpro/facilityui/search/p0$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/disney/wdpro/facilityui/search/p0$a;)V", "holder", "item", "", "itemPosition", "accessibilityCount", "", "d", "(Lcom/disney/wdpro/facilityui/search/c;Luo/a;II)V", "Landroid/view/ViewGroup;", "parent", "f", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/facilityui/search/c;", "b", "(Lcom/disney/wdpro/facilityui/search/c;Luo/a;)V", "Lcom/disney/wdpro/facilityui/search/p0$a;", "getListener", "()Lcom/disney/wdpro/facilityui/search/p0$a;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class r0 implements g<c, SAYTCell> {

    @NotNull
    private final p0.a listener;

    public r0(@NotNull p0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(r0 r0Var, SAYTCell sAYTCell, int i, View view) {
        r0Var.listener.B(sAYTCell, i);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@Nullable c holder, @Nullable SAYTCell item) {
    }

    @Override // com.disney.wdpro.facilityui.search.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void c(@NotNull c holder, @NotNull final SAYTCell item, final int itemPosition, int accessibilityCount) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.c(item, itemPosition, accessibilityCount);
        ((RecyclerView.g0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.search.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r0.e(this.a, item, itemPosition, view);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(@Nullable ViewGroup parent) {
        Intrinsics.checkNotNull(parent);
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(l2.view_sayt_cell, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new c(viewInflate, this.listener);
    }
}
