package com.disney.wdpro.profile_ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.profile_ui.R$id;
import com.disney.wdpro.profile_ui.R$layout;
import com.disney.wdpro.support.widget.Loader;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadingAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u000f\u0010\u0011B\u0007\b\u0016¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0014\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewHolder;", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "()V", "layout", "", "(I)V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "Companion", "LoadingViewHolder", "LoadingViewType", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LoadingAdapter implements DelegateAdapter<LoadingViewHolder, LoadingViewType> {
    private final int layout;

    public LoadingAdapter(int i) {
        this.layout = i;
    }

    public LoadingAdapter() {
        this(R$layout.adapter_loading);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public LoadingViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new LoadingViewHolder(this, parent, this.layout);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(LoadingViewHolder holder, LoadingViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getLoader().setMessage(item.getLoadingText());
    }

    /* JADX INFO: compiled from: LoadingAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "layoutId", "", "(Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter;Landroid/view/ViewGroup;I)V", "loader", "Lcom/disney/wdpro/support/widget/Loader;", "getLoader$profile_ui_release", "()Lcom/disney/wdpro/support/widget/Loader;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class LoadingViewHolder extends RecyclerView.ViewHolder {
        private final Loader loader;
        final /* synthetic */ LoadingAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadingViewHolder(LoadingAdapter loadingAdapter, ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = loadingAdapter;
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.loader_loading_message);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.disney.wdpro.support.widget.Loader");
            this.loader = (Loader) viewFindViewById;
        }

        /* JADX INFO: renamed from: getLoader$profile_ui_release, reason: from getter */
        public final Loader getLoader() {
            return this.loader;
        }
    }

    /* JADX INFO: compiled from: LoadingAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0005¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "loadingText", "<init>", "(Ljava/lang/String;)V", "", "getViewType", "()I", "Ljava/lang/String;", "getLoadingText", "()Ljava/lang/String;", "setLoadingText", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class LoadingViewType implements RecyclerViewType {
        private String loadingText;

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public LoadingViewType() {
            String str = null;
            this(str, 1, str);
        }

        @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
        public int getViewType() {
            return 9;
        }

        @JvmOverloads
        public LoadingViewType(String str) {
            this.loadingText = str;
        }

        public /* synthetic */ LoadingViewType(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }

        public final String getLoadingText() {
            return this.loadingText;
        }
    }
}
