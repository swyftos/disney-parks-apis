package com.disney.wdpro.profile_ui.adapters;

import android.content.Context;
import androidx.collection.m1;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.profile_ui.MEPConfig;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkMembershipItem;
import com.disney.wdpro.profile_ui.model.adapter_items.MembershipsAndPassesItem;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\n2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/MembershipsAndPassesAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/ProfileRecyclerViewAdapter;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "onMembershipLinkClickedListener", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "mepConfig", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;Lcom/disney/wdpro/profile_ui/MEPConfig;)V", "", "showLoadingScreen", "()V", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "linkMembershipItem", "showEmptyScreen", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;)V", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;", "associatedAffiliations", "setUserAffiliations", "(Ljava/util/List;Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;)V", "Lcom/disney/wdpro/commons/adapter/d;", "emptyListViewType", "Lcom/disney/wdpro/commons/adapter/d;", "", "mepTag", "Ljava/lang/String;", "getMepTag", "()Ljava/lang/String;", "loaderMessage", "getLoaderMessage", "Lcom/disney/wdpro/support/radial_spinner/g;", "model", "Lcom/disney/wdpro/support/radial_spinner/g;", "getModel", "()Lcom/disney/wdpro/support/radial_spinner/g;", "Lcom/disney/wdpro/support/radial_spinner/a;", "reportingModel", "Lcom/disney/wdpro/support/radial_spinner/a;", "getReportingModel", "()Lcom/disney/wdpro/support/radial_spinner/a;", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "loaderViewType", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MembershipsAndPassesAdapter extends ProfileRecyclerViewAdapter {
    private static final int FIRST_POSITION = 0;
    private static final int VIEWS_TYPES_COUNT = 4;

    @NotNull
    private final com.disney.wdpro.commons.adapter.d emptyListViewType;

    @NotNull
    private final String loaderMessage;

    @NotNull
    private final LoadingAdapter.LoadingViewType loaderViewType;

    @NotNull
    private final String mepTag;

    @NotNull
    private final g model;

    @NotNull
    private final com.disney.wdpro.support.radial_spinner.a reportingModel;

    public MembershipsAndPassesAdapter(@NotNull Context context, @NotNull MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener onMembershipLinkClickedListener, @NotNull MEPConfig mEPConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onMembershipLinkClickedListener, "onMembershipLinkClickedListener");
        Intrinsics.checkNotNullParameter(mEPConfig, "mepConfig");
        this.emptyListViewType = new com.disney.wdpro.commons.adapter.d(1);
        this.mepTag = "MembershipsAndPassesLoader";
        String strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, mEPConfig.getMepLoaderText(), new String[0]);
        this.loaderMessage = strResolveGlueTextFromRes;
        g gVar = new g("genie_loader.json", new i(strResolveGlueTextFromRes, strResolveGlueTextFromRes, Integer.valueOf(context.getColor(R.color.black))), h.MEDIUM, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null);
        this.model = gVar;
        com.disney.wdpro.support.radial_spinner.a aVar = new com.disney.wdpro.support.radial_spinner.a("MembershipsAndPassesLoader", MembershipsAndPassesAdapter.class.getSimpleName(), t.c.PROFILE, t.b.FULL, MapsKt.emptyMap());
        this.reportingModel = aVar;
        LoadingAdapter.LoadingViewType loadingViewType = new LoadingAdapter.LoadingViewType(gVar, aVar);
        this.loaderViewType = loadingViewType;
        m1 m1Var = new m1(4);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.k(1, new MepEmptyLayoutAdapter(R.layout.layout_empty_memberships_and_passes, mEPConfig));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(5, new AffiliationRowDelegateAdapter(context));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(loadingViewType.getViewType(), new LoadingAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(15, new MembershipLinksDelegateAdapter(onMembershipLinkClickedListener));
    }

    @NotNull
    public final String getLoaderMessage() {
        return this.loaderMessage;
    }

    @NotNull
    public final String getMepTag() {
        return this.mepTag;
    }

    @NotNull
    public final g getModel() {
        return this.model;
    }

    @NotNull
    public final com.disney.wdpro.support.radial_spinner.a getReportingModel() {
        return this.reportingModel;
    }

    public final void setUserAffiliations(@Nullable List<MembershipsAndPassesItem> associatedAffiliations, @Nullable LinkMembershipItem linkMembershipItem) {
        List<MembershipsAndPassesItem> list = associatedAffiliations;
        if (list == null || list.isEmpty()) {
            showEmptyScreen(linkMembershipItem);
            return;
        }
        clearItemsAndNotify();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(linkMembershipItem);
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
        notifyItemRangeInserted(0, ((com.disney.wdpro.commons.adapter.e) this).items.size());
    }

    public final void showEmptyScreen(@Nullable LinkMembershipItem linkMembershipItem) {
        clearItemsAndNotify();
        addViewTypeOnceAndNotify(linkMembershipItem);
        addViewTypeOnceAndNotify(this.emptyListViewType);
    }

    public final void showLoadingScreen() {
        clearItemsAndNotify();
        addViewTypeOnceAndNotify(this.loaderViewType);
    }
}
