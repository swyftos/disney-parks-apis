package com.disney.wdpro.profile_ui.adapters;

import android.content.Context;
import androidx.collection.SparseArrayCompat;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.EmptyRecyclerViewType;
import com.disney.wdpro.profile_ui.MEPConfig;
import com.disney.wdpro.profile_ui.R$layout;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkMembershipItem;
import com.disney.wdpro.profile_ui.model.adapter_items.MembershipsAndPassesItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MembershipsAndPassesAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ \u0010\r\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0010\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u0015\u001a\u00020\u000eR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/MembershipsAndPassesAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/ProfileRecyclerViewAdapter;", "context", "Landroid/content/Context;", "onMembershipLinkClickedListener", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "mepConfig", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "(Landroid/content/Context;Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;Lcom/disney/wdpro/profile_ui/MEPConfig;)V", "emptyListViewType", "Lcom/disney/wdpro/commons/adapter/EmptyRecyclerViewType;", "loaderViewType", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "setUserAffiliations", "", "associatedAffiliations", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;", "linkMembershipItem", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "showEmptyScreen", "showLoadingScreen", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MembershipsAndPassesAdapter extends ProfileRecyclerViewAdapter {
    private final EmptyRecyclerViewType emptyListViewType;
    private final LoadingAdapter.LoadingViewType loaderViewType;

    public MembershipsAndPassesAdapter(Context context, MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener onMembershipLinkClickedListener, MEPConfig mEPConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onMembershipLinkClickedListener, "onMembershipLinkClickedListener");
        Intrinsics.checkNotNullParameter(mEPConfig, "mepConfig");
        this.emptyListViewType = new EmptyRecyclerViewType(1);
        LoadingAdapter.LoadingViewType loadingViewType = new LoadingAdapter.LoadingViewType(context.getString(mEPConfig.getMepLoaderText()));
        this.loaderViewType = loadingViewType;
        SparseArrayCompat<DelegateAdapter> sparseArrayCompat = new SparseArrayCompat<>(4);
        this.delegateAdapters = sparseArrayCompat;
        sparseArrayCompat.put(1, new MepEmptyLayoutAdapter(R$layout.layout_empty_memberships_and_passes, mEPConfig));
        this.delegateAdapters.put(5, new AffiliationRowDelegateAdapter(context));
        this.delegateAdapters.put(loadingViewType.getViewType(), new LoadingAdapter());
        this.delegateAdapters.put(15, new MembershipLinksDelegateAdapter(onMembershipLinkClickedListener));
    }

    public final void showLoadingScreen() {
        clearItemsAndNotify();
        addViewTypeOnceAndNotify(this.loaderViewType);
    }

    public final void showEmptyScreen(LinkMembershipItem linkMembershipItem) {
        clearItemsAndNotify();
        addViewTypeOnceAndNotify(linkMembershipItem);
        addViewTypeOnceAndNotify(this.emptyListViewType);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void setUserAffiliations(List<MembershipsAndPassesItem> associatedAffiliations, LinkMembershipItem linkMembershipItem) {
        List<MembershipsAndPassesItem> list = associatedAffiliations;
        if (list != null && !list.isEmpty()) {
            clearItemsAndNotify();
            this.items.add(linkMembershipItem);
            this.items.addAll(list);
            notifyItemRangeInserted(0, this.items.size());
            return;
        }
        showEmptyScreen(linkMembershipItem);
    }
}
