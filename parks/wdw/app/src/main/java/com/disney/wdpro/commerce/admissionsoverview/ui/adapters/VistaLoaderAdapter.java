package com.disney.wdpro.commerce.admissionsoverview.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.a;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import fb.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0018\u0012\u000e\u0012\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001bB\u001b\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0011\u001a\u00020\u00102\u0010\u0010\u000e\u001a\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\"\u0010\u0019\u001a\u000e\u0018\u00010\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/VistaLoaderAdapter;", "Lcom/disney/wdpro/commons/adapter/g;", "T", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/VistaLoaderAdapter$VistaLoaderAdapterViewHolder;", "", "className", CheckoutCouchbaseConstants.TITLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/VistaLoaderAdapter$VistaLoaderAdapterViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/VistaLoaderAdapter$VistaLoaderAdapterViewHolder;Lcom/disney/wdpro/commons/adapter/g;)V", "stopVistaLoader", "()V", "newLabel", "updateLabel", "(Ljava/lang/String;)V", "Ljava/lang/String;", "viewHolder", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/VistaLoaderAdapter$VistaLoaderAdapterViewHolder;", "VistaLoaderAdapterViewHolder", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVistaLoaderAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaLoaderAdapter.kt\ncom/disney/wdpro/commerce/admissionsoverview/ui/adapters/VistaLoaderAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
public final class VistaLoaderAdapter<T extends g> implements c<VistaLoaderAdapter<T>.VistaLoaderAdapterViewHolder, T> {

    @NotNull
    private final String className;

    @Nullable
    private final String title;

    @Nullable
    private VistaLoaderAdapter<T>.VistaLoaderAdapterViewHolder viewHolder;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/VistaLoaderAdapter$VistaLoaderAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/VistaLoaderAdapter;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "vistaLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "getVistaLoader", "()Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "setVistaLoader", "(Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;)V", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class VistaLoaderAdapterViewHolder extends RecyclerView.g0 {
        final /* synthetic */ VistaLoaderAdapter<T> this$0;
        public VistaRadialLoader vistaLoader;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VistaLoaderAdapterViewHolder(@NotNull VistaLoaderAdapter vistaLoaderAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.admission_overview_item_general_loader, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            this.this$0 = vistaLoaderAdapter;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.vista_loader);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            setVistaLoader((VistaRadialLoader) viewFindViewById);
        }

        @NotNull
        public final VistaRadialLoader getVistaLoader() {
            VistaRadialLoader vistaRadialLoader = this.vistaLoader;
            if (vistaRadialLoader != null) {
                return vistaRadialLoader;
            }
            Intrinsics.throwUninitializedPropertyAccessException("vistaLoader");
            return null;
        }

        public final void setVistaLoader(@NotNull VistaRadialLoader vistaRadialLoader) {
            Intrinsics.checkNotNullParameter(vistaRadialLoader, "<set-?>");
            this.vistaLoader = vistaRadialLoader;
        }
    }

    public VistaLoaderAdapter(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "className");
        this.className = str;
        this.title = str2;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void stopVistaLoader() {
        VistaLoaderAdapter<T>.VistaLoaderAdapterViewHolder vistaLoaderAdapterViewHolder = this.viewHolder;
        if (vistaLoaderAdapterViewHolder != null) {
            vistaLoaderAdapterViewHolder.getVistaLoader().stop();
        }
    }

    public final void updateLabel(@NotNull String newLabel) {
        VistaRadialLoader vistaLoader;
        Intrinsics.checkNotNullParameter(newLabel, "newLabel");
        i iVar = new i(newLabel, (String) null, (Integer) null);
        VistaLoaderAdapter<T>.VistaLoaderAdapterViewHolder vistaLoaderAdapterViewHolder = this.viewHolder;
        if (vistaLoaderAdapterViewHolder == null || (vistaLoader = vistaLoaderAdapterViewHolder.getVistaLoader()) == null) {
            return;
        }
        vistaLoader.x(iVar);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public VistaLoaderAdapter<T>.VistaLoaderAdapterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        VistaLoaderAdapter<T>.VistaLoaderAdapterViewHolder vistaLoaderAdapterViewHolder = new VistaLoaderAdapterViewHolder(this, parent);
        this.viewHolder = vistaLoaderAdapterViewHolder;
        return vistaLoaderAdapterViewHolder;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull VistaLoaderAdapter<T>.VistaLoaderAdapterViewHolder holder, @Nullable T item) {
        i iVar;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String str = this.title;
        if (str == null) {
            iVar = null;
        } else {
            if (!m.b(str)) {
                str = null;
            }
            if (str != null) {
                iVar = new i(str, (String) null, (Integer) null);
            } else {
                iVar = null;
            }
        }
        holder.getVistaLoader().i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", iVar, h.LARGE, f.STACKED, d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null), new a("Loader", this.className, t.c.COMMERCE, t.b.PARTIAL, MapsKt.emptyMap()));
        holder.getVistaLoader().u();
    }

    public /* synthetic */ VistaLoaderAdapter(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }
}
