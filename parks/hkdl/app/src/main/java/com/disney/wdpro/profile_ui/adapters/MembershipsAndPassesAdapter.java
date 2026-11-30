package com.disney.wdpro.profile_ui.adapters;

import android.content.Context;
import androidx.collection.m1;
import com.disney.wdpro.profile_ui.MEPConfig;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkMembershipItem;
import com.disney.wdpro.profile_ui.model.adapter_items.MembershipsAndPassesItem;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import qm.r;
import r80.LoaderReportModel;
import r80.VistaRadialLoaderModel;
import r80.VistaRadialLoaderTextModel;
import r80.h;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 -2\u00020\u0001:\u0001-B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\n2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/MembershipsAndPassesAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/ProfileRecyclerViewAdapter;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "onMembershipLinkClickedListener", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "mepConfig", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;Lcom/disney/wdpro/profile_ui/MEPConfig;)V", "", "showLoadingScreen", "()V", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "linkMembershipItem", "showEmptyScreen", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;)V", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/MembershipsAndPassesItem;", "associatedAffiliations", "setUserAffiliations", "(Ljava/util/List;Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;)V", "Lcom/disney/wdpro/commons/adapter/d;", "emptyListViewType", "Lcom/disney/wdpro/commons/adapter/d;", "", "mepTag", "Ljava/lang/String;", "getMepTag", "()Ljava/lang/String;", "loaderMessage", "getLoaderMessage", "Lr80/g;", "model", "Lr80/g;", "getModel", "()Lr80/g;", "Lr80/a;", "reportingModel", "Lr80/a;", "getReportingModel", "()Lr80/a;", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "loaderViewType", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MembershipsAndPassesAdapter extends ProfileRecyclerViewAdapter {
    private static final int FIRST_POSITION = 0;
    private static final int VIEWS_TYPES_COUNT = 4;
    private final com.disney.wdpro.commons.adapter.d emptyListViewType;
    private final String loaderMessage;
    private final LoadingAdapter.LoadingViewType loaderViewType;
    private final String mepTag;
    private final VistaRadialLoaderModel model;
    private final LoaderReportModel reportingModel;

    public MembershipsAndPassesAdapter(Context context, MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener onMembershipLinkClickedListener, MEPConfig mEPConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onMembershipLinkClickedListener, "onMembershipLinkClickedListener");
        Intrinsics.checkNotNullParameter(mEPConfig, "mepConfig");
        this.emptyListViewType = new com.disney.wdpro.commons.adapter.d(1);
        this.mepTag = "MembershipsAndPassesLoader";
        String strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, mEPConfig.getMepLoaderText(), new String[0]);
        this.loaderMessage = strResolveGlueTextFromRes;
        VistaRadialLoaderModel vistaRadialLoaderModel = new VistaRadialLoaderModel("genie_loader.json", new VistaRadialLoaderTextModel(strResolveGlueTextFromRes, strResolveGlueTextFromRes, Integer.valueOf(context.getColor(R.color.black))), h.MEDIUM, r80.f.STACKED, r80.d.LOTTIE, null, null, 96, null);
        this.model = vistaRadialLoaderModel;
        LoaderReportModel loaderReportModel = new LoaderReportModel("MembershipsAndPassesLoader", MembershipsAndPassesAdapter.class.getSimpleName(), r.c.PROFILE, r.b.FULL, MapsKt.emptyMap());
        this.reportingModel = loaderReportModel;
        LoadingAdapter.LoadingViewType loadingViewType = new LoadingAdapter.LoadingViewType(vistaRadialLoaderModel, loaderReportModel);
        this.loaderViewType = loadingViewType;
        m1 m1Var = new m1(4);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.m(1, new MepEmptyLayoutAdapter(R.layout.layout_empty_memberships_and_passes, mEPConfig));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.m(5, new AffiliationRowDelegateAdapter(context));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.m(loadingViewType.getViewType(), new LoadingAdapter());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.m(15, new MembershipLinksDelegateAdapter(onMembershipLinkClickedListener));
    }

    public final String getLoaderMessage() {
        return this.loaderMessage;
    }

    public final String getMepTag() {
        return this.mepTag;
    }

    public final VistaRadialLoaderModel getModel() {
        return this.model;
    }

    public final LoaderReportModel getReportingModel() {
        return this.reportingModel;
    }

    public final void setUserAffiliations(List<MembershipsAndPassesItem> associatedAffiliations, LinkMembershipItem linkMembershipItem) {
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

    public final void showEmptyScreen(LinkMembershipItem linkMembershipItem) {
        clearItemsAndNotify();
        addViewTypeOnceAndNotify(linkMembershipItem);
        addViewTypeOnceAndNotify(this.emptyListViewType);
    }

    public final void showLoadingScreen() {
        clearItemsAndNotify();
        addViewTypeOnceAndNotify(this.loaderViewType);
    }
}
