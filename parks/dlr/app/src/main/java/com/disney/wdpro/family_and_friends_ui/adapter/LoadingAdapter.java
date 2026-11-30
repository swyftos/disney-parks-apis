package com.disney.wdpro.family_and_friends_ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/LoadingAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/LoadingAdapter$LoadingViewHolder;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/LoadingAdapter$LoadingViewType;", "", TtmlNode.TAG_LAYOUT, "<init>", "(I)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/LoadingAdapter$LoadingViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/LoadingAdapter$LoadingViewHolder;Lcom/disney/wdpro/family_and_friends_ui/adapter/LoadingAdapter$LoadingViewType;)V", "I", "Companion", "LoadingViewHolder", "LoadingViewType", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LoadingAdapter implements com.disney.wdpro.commons.adapter.c<LoadingViewHolder, LoadingViewType> {
    public static final int VIEW_TYPE = 5002;
    private final int layout;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/LoadingAdapter$LoadingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "", "layoutId", "<init>", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/LoadingAdapter;Landroid/view/ViewGroup;I)V", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "getLoader$family_and_friends_ui_release", "()Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            Intrinsics.checkNotNullExpressionValue(vistaRadialLoaderFindViewById, "findViewById(...)");
            this.loader = vistaRadialLoaderFindViewById;
        }

        @NotNull
        /* JADX INFO: renamed from: getLoader$family_and_friends_ui_release, reason: from getter */
        public final VistaRadialLoader getLoader() {
            return this.loader;
        }
    }

    @JvmOverloads
    public LoadingAdapter() {
        this(0, 1, null);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @JvmOverloads
    public LoadingAdapter(int i) {
        this.layout = i;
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
    }

    public /* synthetic */ LoadingAdapter(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? R.layout.item_friend_loader : i);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bB\u0013\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/LoadingAdapter$LoadingViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "", "viewType", "", "loadingText", "Lcom/disney/wdpro/support/radial_spinner/g;", "loaderModel", "Lcom/disney/wdpro/support/radial_spinner/a;", "loaderReportingModel", "<init>", "(ILjava/lang/String;Lcom/disney/wdpro/support/radial_spinner/g;Lcom/disney/wdpro/support/radial_spinner/a;)V", "(Ljava/lang/String;)V", "getViewType", "()I", "I", "Ljava/lang/String;", "getLoadingText", "()Ljava/lang/String;", "setLoadingText", "Lcom/disney/wdpro/support/radial_spinner/g;", "getLoaderModel", "()Lcom/disney/wdpro/support/radial_spinner/g;", "setLoaderModel", "(Lcom/disney/wdpro/support/radial_spinner/g;)V", "Lcom/disney/wdpro/support/radial_spinner/a;", "getLoaderReportingModel", "()Lcom/disney/wdpro/support/radial_spinner/a;", "setLoaderReportingModel", "(Lcom/disney/wdpro/support/radial_spinner/a;)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoadingViewType implements com.disney.wdpro.commons.adapter.g {

        @Nullable
        private com.disney.wdpro.support.radial_spinner.g loaderModel;

        @Nullable
        private com.disney.wdpro.support.radial_spinner.a loaderReportingModel;

        @Nullable
        private String loadingText;
        private int viewType;

        public LoadingViewType(int i, @Nullable String str, @Nullable com.disney.wdpro.support.radial_spinner.g gVar, @Nullable com.disney.wdpro.support.radial_spinner.a aVar) {
            this.viewType = i;
            this.loadingText = str;
            this.loaderModel = gVar;
            this.loaderReportingModel = aVar;
        }

        @Nullable
        public final com.disney.wdpro.support.radial_spinner.g getLoaderModel() {
            return this.loaderModel;
        }

        @Nullable
        public final com.disney.wdpro.support.radial_spinner.a getLoaderReportingModel() {
            return this.loaderReportingModel;
        }

        @Nullable
        public final String getLoadingText() {
            return this.loadingText;
        }

        public int getViewType() {
            return this.viewType;
        }

        public final void setLoaderModel(@Nullable com.disney.wdpro.support.radial_spinner.g gVar) {
            this.loaderModel = gVar;
        }

        public final void setLoaderReportingModel(@Nullable com.disney.wdpro.support.radial_spinner.a aVar) {
            this.loaderReportingModel = aVar;
        }

        public final void setLoadingText(@Nullable String str) {
            this.loadingText = str;
        }

        public /* synthetic */ LoadingViewType(int i, String str, com.disney.wdpro.support.radial_spinner.g gVar, com.disney.wdpro.support.radial_spinner.a aVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : gVar, (i2 & 8) != 0 ? null : aVar);
        }

        public LoadingViewType(@Nullable String str) {
            this(5002, str, null, null, 12, null);
        }
    }
}
