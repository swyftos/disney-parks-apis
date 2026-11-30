package com.disney.wdpro.profile_ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r80.LoaderReportModel;
import r80.VistaRadialLoaderModel;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0014\u0015\u0013B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewHolder;", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "", "layout", "<init>", "(I)V", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewHolder;Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;)V", "I", "Companion", "LoadingViewHolder", "LoadingViewType", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LoadingAdapter implements com.disney.wdpro.commons.adapter.c<LoadingViewHolder, LoadingViewType> {
    public static final int VIEW_TYPE = 9;
    private final int layout;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/view/ViewGroup;", "parent", "", "layoutId", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter;Landroid/view/ViewGroup;I)V", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "getLoader$profile_ui_release", "()Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class LoadingViewHolder extends RecyclerView.f0 {
        private final VistaRadialLoader loader;
        final /* synthetic */ LoadingAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadingViewHolder(LoadingAdapter loadingAdapter, ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = loadingAdapter;
            Object objFindViewById = ((RecyclerView.f0) this).itemView.findViewById(R.id.loader_loading_message);
            Intrinsics.checkNotNull(objFindViewById, "null cannot be cast to non-null type com.disney.wdpro.support.radial_spinner.VistaRadialLoader");
            this.loader = (VistaRadialLoader) objFindViewById;
        }

        /* JADX INFO: renamed from: getLoader$profile_ui_release, reason: from getter */
        public final VistaRadialLoader getLoader() {
            return this.loader;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lr80/g;", "loaderModel", "Lr80/a;", "loaderReportingModel", "<init>", "(Lr80/g;Lr80/a;)V", "", "getViewType", "()I", "Lr80/g;", "getLoaderModel", "()Lr80/g;", "setLoaderModel", "(Lr80/g;)V", "Lr80/a;", "getLoaderReportingModel", "()Lr80/a;", "setLoaderReportingModel", "(Lr80/a;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoadingViewType implements g {
        private VistaRadialLoaderModel loaderModel;
        private LoaderReportModel loaderReportingModel;

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public LoadingViewType() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public final VistaRadialLoaderModel getLoaderModel() {
            return this.loaderModel;
        }

        public final LoaderReportModel getLoaderReportingModel() {
            return this.loaderReportingModel;
        }

        public int getViewType() {
            return 9;
        }

        public final void setLoaderModel(VistaRadialLoaderModel vistaRadialLoaderModel) {
            this.loaderModel = vistaRadialLoaderModel;
        }

        public final void setLoaderReportingModel(LoaderReportModel loaderReportModel) {
            this.loaderReportingModel = loaderReportModel;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public LoadingViewType(VistaRadialLoaderModel vistaRadialLoaderModel) {
            LoaderReportModel loaderReportModel = null;
            this(vistaRadialLoaderModel, loaderReportModel, 2, loaderReportModel);
        }

        @JvmOverloads
        public LoadingViewType(VistaRadialLoaderModel vistaRadialLoaderModel, LoaderReportModel loaderReportModel) {
            this.loaderModel = vistaRadialLoaderModel;
            this.loaderReportingModel = loaderReportModel;
        }

        public /* synthetic */ LoadingViewType(VistaRadialLoaderModel vistaRadialLoaderModel, LoaderReportModel loaderReportModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : vistaRadialLoaderModel, (i & 2) != 0 ? null : loaderReportModel);
        }
    }

    public LoadingAdapter(int i) {
        this.layout = i;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, g gVar, List list) {
        super.onBindViewHolder(f0Var, gVar, list);
    }

    public LoadingAdapter() {
        this(R.layout.adapter_loading);
    }

    public LoadingViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new LoadingViewHolder(this, parent, this.layout);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(LoadingViewHolder holder, LoadingViewType item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getLoader().q(item.getLoaderModel(), item.getLoaderReportingModel());
        holder.getLoader().B();
        if (holder.getLoader().getIsAnimating()) {
            return;
        }
        holder.getLoader().stop();
    }
}
