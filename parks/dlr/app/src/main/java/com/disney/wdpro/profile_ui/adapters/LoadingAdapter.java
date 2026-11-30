package com.disney.wdpro.profile_ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0014\u0015\u0013B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewHolder;", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "", "layout", "<init>", "(I)V", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewHolder;Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;)V", "I", "Companion", "LoadingViewHolder", "LoadingViewType", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LoadingAdapter implements com.disney.wdpro.commons.adapter.c<LoadingViewHolder, LoadingViewType> {
    public static final int VIEW_TYPE = 9;
    private final int layout;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "", "layoutId", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter;Landroid/view/ViewGroup;I)V", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "getLoader$profile_ui_release", "()Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class LoadingViewHolder extends RecyclerView.g0 {

        @NotNull
        private final VistaRadialLoader loader;
        final /* synthetic */ LoadingAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadingViewHolder(@NotNull LoadingAdapter loadingAdapter, ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = loadingAdapter;
            VistaRadialLoader vistaRadialLoaderFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.loader_loading_message);
            Intrinsics.checkNotNull(vistaRadialLoaderFindViewById, "null cannot be cast to non-null type com.disney.wdpro.support.radial_spinner.VistaRadialLoader");
            this.loader = vistaRadialLoaderFindViewById;
        }

        @NotNull
        /* JADX INFO: renamed from: getLoader$profile_ui_release, reason: from getter */
        public final VistaRadialLoader getLoader() {
            return this.loader;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/support/radial_spinner/g;", "loaderModel", "Lcom/disney/wdpro/support/radial_spinner/a;", "loaderReportingModel", "<init>", "(Lcom/disney/wdpro/support/radial_spinner/g;Lcom/disney/wdpro/support/radial_spinner/a;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/support/radial_spinner/g;", "getLoaderModel", "()Lcom/disney/wdpro/support/radial_spinner/g;", "setLoaderModel", "(Lcom/disney/wdpro/support/radial_spinner/g;)V", "Lcom/disney/wdpro/support/radial_spinner/a;", "getLoaderReportingModel", "()Lcom/disney/wdpro/support/radial_spinner/a;", "setLoaderReportingModel", "(Lcom/disney/wdpro/support/radial_spinner/a;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoadingViewType implements g {

        @Nullable
        private com.disney.wdpro.support.radial_spinner.g loaderModel;

        @Nullable
        private com.disney.wdpro.support.radial_spinner.a loaderReportingModel;

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public LoadingViewType() {
            com.disney.wdpro.support.radial_spinner.g gVar = null;
            this(gVar, gVar, 3, gVar);
        }

        @Nullable
        public final com.disney.wdpro.support.radial_spinner.g getLoaderModel() {
            return this.loaderModel;
        }

        @Nullable
        public final com.disney.wdpro.support.radial_spinner.a getLoaderReportingModel() {
            return this.loaderReportingModel;
        }

        public int getViewType() {
            return 9;
        }

        public final void setLoaderModel(@Nullable com.disney.wdpro.support.radial_spinner.g gVar) {
            this.loaderModel = gVar;
        }

        public final void setLoaderReportingModel(@Nullable com.disney.wdpro.support.radial_spinner.a aVar) {
            this.loaderReportingModel = aVar;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public LoadingViewType(@Nullable com.disney.wdpro.support.radial_spinner.g gVar) {
            com.disney.wdpro.support.radial_spinner.a aVar = null;
            this(gVar, aVar, 2, aVar);
        }

        @JvmOverloads
        public LoadingViewType(@Nullable com.disney.wdpro.support.radial_spinner.g gVar, @Nullable com.disney.wdpro.support.radial_spinner.a aVar) {
            this.loaderModel = gVar;
            this.loaderReportingModel = aVar;
        }

        public /* synthetic */ LoadingViewType(com.disney.wdpro.support.radial_spinner.g gVar, com.disney.wdpro.support.radial_spinner.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : gVar, (i & 2) != 0 ? null : aVar);
        }
    }

    public LoadingAdapter(int i) {
        this.layout = i;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public LoadingAdapter() {
        this(R.layout.adapter_loading);
    }

    @NotNull
    public LoadingViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new LoadingViewHolder(this, parent, this.layout);
    }

    public void onBindViewHolder(@NotNull LoadingViewHolder holder, @NotNull LoadingViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getLoader().i(item.getLoaderModel(), item.getLoaderReportingModel());
        holder.getLoader().u();
        if (holder.getLoader().m()) {
            return;
        }
        holder.getLoader().stop();
    }
}
