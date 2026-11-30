package com.disney.wdpro.opp.dine.review.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.adapter.ExpandableSelectorViewHolder;
import com.disney.wdpro.opp.dine.ui.model.PackagingOptionsRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0012B\u0013\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00060\u0002R\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/PackagingOptionsDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/review/adapter/PackagingOptionsDA$PackagingOptionsViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/PackagingOptionsRecyclerModel;", "Lcom/disney/wdpro/opp/dine/ui/adapter/ExpandableSelectorViewHolder$ActionListener;", "listener", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/adapter/ExpandableSelectorViewHolder$ActionListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/review/adapter/PackagingOptionsDA$PackagingOptionsViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/review/adapter/PackagingOptionsDA$PackagingOptionsViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/PackagingOptionsRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/adapter/ExpandableSelectorViewHolder$ActionListener;", "Companion", "PackagingOptionsViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PackagingOptionsDA implements com.disney.wdpro.commons.adapter.c<PackagingOptionsViewHolder, PackagingOptionsRecyclerModel> {
    public static final int VIEW_TYPE = 11000;

    @Nullable
    private final ExpandableSelectorViewHolder.ActionListener listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/PackagingOptionsDA$PackagingOptionsViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/adapter/ExpandableSelectorViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/disney/wdpro/opp/dine/review/adapter/PackagingOptionsDA;Landroid/view/View;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PackagingOptionsViewHolder extends ExpandableSelectorViewHolder {
        final /* synthetic */ PackagingOptionsDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackagingOptionsViewHolder(@NotNull PackagingOptionsDA packagingOptionsDA, View view) {
            super(view, packagingOptionsDA.listener, 0, 4, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = packagingOptionsDA;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PackagingOptionsDA() {
        ExpandableSelectorViewHolder.ActionListener actionListener = null;
        this(actionListener, 1, actionListener);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public PackagingOptionsDA(@Nullable ExpandableSelectorViewHolder.ActionListener actionListener) {
        this.listener = actionListener;
    }

    @NotNull
    public PackagingOptionsViewHolder onCreateViewHolder(@Nullable ViewGroup parent) {
        View viewInflate;
        if (parent == null || (viewInflate = ViewExtensionKt.inflate(parent, R.layout.opp_dine_expandable_selector, false)) == null) {
            throw new IllegalStateException("error inflating view");
        }
        return new PackagingOptionsViewHolder(this, viewInflate);
    }

    public /* synthetic */ PackagingOptionsDA(ExpandableSelectorViewHolder.ActionListener actionListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : actionListener);
    }

    public void onBindViewHolder(@Nullable PackagingOptionsViewHolder holder, @NotNull PackagingOptionsRecyclerModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (holder != null) {
            holder.bind(item);
        }
    }
}
