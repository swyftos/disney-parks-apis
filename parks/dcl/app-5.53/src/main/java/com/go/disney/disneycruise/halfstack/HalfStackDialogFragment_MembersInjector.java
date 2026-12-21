package com.go.disney.disneycruise.halfstack;

import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import dagger.MembersInjector;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HalfStackDialogFragment_MembersInjector implements MembersInjector<HalfStackDialogFragment> {
    public static void injectBannerHelper(HalfStackDialogFragment halfStackDialogFragment, BannerHelper bannerHelper) {
        halfStackDialogFragment.bannerHelper = bannerHelper;
    }

    public static void injectShipConnectivityLiveData(HalfStackDialogFragment halfStackDialogFragment, ShipConnectivityLiveData shipConnectivityLiveData) {
        halfStackDialogFragment.shipConnectivityLiveData = shipConnectivityLiveData;
    }

    @Named(HalfStackDialogFragment.CONTENT_ADAPTER)
    public static void injectAdapterContent(HalfStackDialogFragment halfStackDialogFragment, DclBaseAdapter dclBaseAdapter) {
        halfStackDialogFragment.adapterContent = dclBaseAdapter;
    }

    @Named(HalfStackDialogFragment.HEADER_ADAPTER)
    public static void injectAdapterHeader(HalfStackDialogFragment halfStackDialogFragment, DclBaseAdapter dclBaseAdapter) {
        halfStackDialogFragment.adapterHeader = dclBaseAdapter;
    }

    @Named(HalfStackDialogFragment.FOOTER_ADAPTER)
    public static void injectAdapterFooter(HalfStackDialogFragment halfStackDialogFragment, DclBaseAdapter dclBaseAdapter) {
        halfStackDialogFragment.adapterFooter = dclBaseAdapter;
    }
}
