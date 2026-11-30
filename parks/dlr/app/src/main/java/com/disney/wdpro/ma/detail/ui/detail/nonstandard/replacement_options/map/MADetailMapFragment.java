package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.commons.deeplink.q;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.fragments.v0;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.support.activities.f;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po.e;
import ro.x;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001e\u0010\u0003R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/map/MADetailMapFragment;", "Lcom/disney/wdpro/facilityui/fragments/v0;", "<init>", "()V", "", "facilityId", "", "onNavigateToFinderDetails", "(Ljava/lang/String;)V", "updateBounds", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lso/a;", "pinStackDialogData", "", "canNavigateToDetails", "showPinStackDialog", "(Lso/a;Z)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onFacilityInformationLoaded", "Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;", "selectedItem", "Lcom/disney/wdpro/facilityui/maps/pins/FinderClusterItem;", "Companion", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailMapFragment extends v0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FINDER_ITEM_LIST_PARAM = "finder_item_list";

    @NotNull
    private static final String FINDER_ITEM_PARAM = "facilities";

    @NotNull
    private static final String SHOULD_DISPLAY_CTAS = "shouldDisplayCTAs";

    @NotNull
    private static final String SHOW_HEADER_PARAM = "show_header_param";

    @Nullable
    private FinderClusterItem selectedItem;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\n\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/map/MADetailMapFragment$Companion;", "", "<init>", "()V", "", "Lro/x;", "finderItems", "", MADetailMapFragment.SHOULD_DISPLAY_CTAS, "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/map/MADetailMapFragment;", "newInstance", "(Ljava/util/List;Z)Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/map/MADetailMapFragment;", "finderItem", "(Lro/x;)Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/replacement_options/map/MADetailMapFragment;", "", "SHOW_HEADER_PARAM", "Ljava/lang/String;", "FINDER_ITEM_LIST_PARAM", "FINDER_ITEM_PARAM", "SHOULD_DISPLAY_CTAS", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MADetailMapFragment newInstance(@NotNull List<? extends x> finderItems, boolean shouldDisplayCTAs) {
            Intrinsics.checkNotNullParameter(finderItems, "finderItems");
            MADetailMapFragment mADetailMapFragment = new MADetailMapFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean(MADetailMapFragment.SHOW_HEADER_PARAM, false);
            bundle.putSerializable(MADetailMapFragment.FINDER_ITEM_LIST_PARAM, (Serializable) finderItems);
            bundle.putBoolean(MADetailMapFragment.SHOULD_DISPLAY_CTAS, shouldDisplayCTAs);
            if (shouldDisplayCTAs) {
                bundle.putSerializable(FinderDetailsActivity.DETAILS_CONTEXT_PARAM, FinderDetailsActivity.b.NON_STD_FASTPASS);
            }
            mADetailMapFragment.setArguments(bundle);
            return mADetailMapFragment;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final MADetailMapFragment newInstance(@NotNull x finderItem) {
            Intrinsics.checkNotNullParameter(finderItem, "finderItem");
            MADetailMapFragment mADetailMapFragment = new MADetailMapFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean(MADetailMapFragment.SHOW_HEADER_PARAM, false);
            bundle.putSerializable(MADetailMapFragment.FINDER_ITEM_PARAM, finderItem);
            mADetailMapFragment.setArguments(bundle);
            return mADetailMapFragment;
        }
    }

    @JvmStatic
    @NotNull
    public static final MADetailMapFragment newInstance(@NotNull List<? extends x> list, boolean z) {
        return INSTANCE.newInstance(list, z);
    }

    private final void onNavigateToFinderDetails(String facilityId) {
        com.disney.wdpro.aligator.c cVar;
        Context context = getContext();
        if (context != null) {
            Uri uriA = com.disney.wdpro.commons.deeplink.o0.a(context, q.DETAIL.getLink() + "?facilityId=" + facilityId);
            DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(daggerOptionalFoundationStackActivityRequireActivity, "requireActivity(...)");
            DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(uriA).k();
            if (daggerOptionalFoundationStackActivityRequireActivity instanceof DaggerOptionalFoundationStackActivity) {
                ((com.disney.wdpro.commons.d) daggerOptionalFoundationStackActivityRequireActivity).navigator.o(deepLinkNavigationEntryK);
            } else {
                if (!(daggerOptionalFoundationStackActivityRequireActivity instanceof f) || (cVar = ((com.disney.wdpro.commons.d) ((f) daggerOptionalFoundationStackActivityRequireActivity)).navigator) == null) {
                    return;
                }
                cVar.o(deepLinkNavigationEntryK);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(MADetailMapFragment mADetailMapFragment, po.d dVar) {
        FinderClusterItem finderClusterItem = mADetailMapFragment.selectedItem;
        if (finderClusterItem != null) {
            String id = finderClusterItem.getFacility().getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            mADetailMapFragment.onNavigateToFinderDetails(id);
        }
    }

    private final void updateBounds() {
        ViewGroup mapView = ((com.disney.wdpro.facilityui.maps.b) this).mapProvider.getMapView();
        if (mapView != null) {
            mapView.post(new Runnable() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.refreshBounds();
                }
            });
        }
    }

    public /* bridge */ /* synthetic */ boolean isLiveMapDisplaying() {
        return super/*com.disney.wdpro.facilityui.maps.a*/.isLiveMapDisplaying();
    }

    public /* bridge */ /* synthetic */ boolean isMapProviderConfigInvalid() {
        return super/*com.disney.wdpro.facilityui.maps.a*/.isMapProviderConfigInvalid();
    }

    public /* bridge */ /* synthetic */ com.disney.wdpro.facilityui.maps.a.a mapDisplayMode() {
        return super/*com.disney.wdpro.facilityui.maps.a*/.mapDisplayMode();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.disney.wdpro.facilityui.maps.provider.a aVar = ((com.disney.wdpro.facilityui.maps.b) this).mapProvider;
        if (aVar instanceof com.disney.wdpro.facilityui.maps.provider.a) {
            com.disney.wdpro.facilityui.maps.provider.a aVar2 = aVar instanceof com.disney.wdpro.facilityui.maps.provider.a ? aVar : null;
            if (aVar2 != null) {
                ((com.disney.wdpro.facilityui.maps.b) this).mapProvider = new MAMapProvider(aVar2);
            }
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MAMapProvider mAMapProvider = ((com.disney.wdpro.facilityui.maps.b) this).mapProvider;
        MAMapProvider mAMapProvider2 = mAMapProvider instanceof MAMapProvider ? mAMapProvider : null;
        if (mAMapProvider2 != null) {
            mAMapProvider2.clearListeners();
        }
        return super.onCreateView(inflater, container, savedInstanceState);
    }

    protected void onFacilityInformationLoaded() {
        super.onFacilityInformationLoaded();
        updateBounds();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if ((arguments != null ? arguments.getSerializable(FINDER_ITEM_LIST_PARAM) : null) != null) {
            updateBounds();
        }
        com.disney.wdpro.facilityui.maps.provider.a aVar = ((com.disney.wdpro.facilityui.maps.b) this).mapProvider;
        com.disney.wdpro.facilityui.maps.provider.a aVar2 = aVar instanceof com.disney.wdpro.facilityui.maps.provider.a ? aVar : null;
        if (aVar2 != null) {
            aVar2.setOnFacilitySelectedListener(new e() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map.a
                public final void C(FinderClusterItem finderClusterItem) {
                    this.a.selectedItem = finderClusterItem;
                }
            });
        }
        com.disney.wdpro.facilityui.maps.provider.a aVar3 = ((com.disney.wdpro.facilityui.maps.b) this).mapProvider;
        com.disney.wdpro.facilityui.maps.provider.a aVar4 = aVar3 instanceof com.disney.wdpro.facilityui.maps.provider.a ? aVar3 : null;
        if (aVar4 != null) {
            aVar4.setOnInfoWindowClickListener(new com.disney.wdpro.facilityui.maps.provider.a.b() { // from class: com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.map.b
                public final void k(po.d dVar) {
                    MADetailMapFragment.onViewCreated$lambda$1(this.a, dVar);
                }
            });
        }
        View viewFindViewById = view.findViewById(j2.detail_title_wrapper);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = view.findViewById(j2.finder_detail_name);
        if (viewFindViewById2 != null) {
            Object parent = viewFindViewById2.getParent();
            View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
    }

    public /* bridge */ /* synthetic */ void reloadMapIfMapProviderConfigIsInvalid(FragmentManager fragmentManager, Fragment fragment) {
        super/*com.disney.wdpro.facilityui.maps.a*/.reloadMapIfMapProviderConfigIsInvalid(fragmentManager, fragment);
    }

    public /* bridge */ /* synthetic */ boolean shouldBeVisibleOnReload() {
        return super/*com.disney.wdpro.facilityui.maps.a*/.shouldBeVisibleOnReload();
    }

    public /* bridge */ /* synthetic */ boolean shouldDisplayLiveMap() {
        return super/*com.disney.wdpro.facilityui.maps.a*/.shouldDisplayLiveMap();
    }

    protected void showPinStackDialog(@NotNull so.a pinStackDialogData, boolean canNavigateToDetails) {
        Intrinsics.checkNotNullParameter(pinStackDialogData, "pinStackDialogData");
        super/*com.disney.wdpro.facilityui.maps.b*/.showPinStackDialog(pinStackDialogData, true);
    }

    @JvmStatic
    @NotNull
    public static final MADetailMapFragment newInstance(@NotNull x xVar) {
        return INSTANCE.newInstance(xVar);
    }
}
