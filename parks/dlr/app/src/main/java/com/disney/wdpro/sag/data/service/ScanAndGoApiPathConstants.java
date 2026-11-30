package com.disney.wdpro.sag.data.service;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/sag/data/service/ScanAndGoApiPathConstants;", "", "<init>", "()V", "PATH_VERSION_1", "", "PATH_VERSION_2", "PATH_VERSION_3", "PATH_VERSION_4", "PATH_CART", "PATH_CLIENT_SETTINGS", "PATH_DESTINATIONS", "PATH_DVIC_BANNER", "PATH_FACILITIES", "PATH_FACILITY", "PATH_GUESTS", "PATH_ITEM", "PATH_LOCATION", "PATH_LOCATIONS", "PATH_ORDER", "PATH_ORDER_TOTAL", "PATH_PUBLIC", "PATH_REJECT_ORDER", "QUERY_DVIC_BANNER_PAGE", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoApiPathConstants {
    public static final int $stable = 0;

    @NotNull
    public static final ScanAndGoApiPathConstants INSTANCE = new ScanAndGoApiPathConstants();

    @NotNull
    public static final String PATH_CART = "cart";

    @NotNull
    public static final String PATH_CLIENT_SETTINGS = "client-settings";

    @NotNull
    public static final String PATH_DESTINATIONS = "destinations";

    @NotNull
    public static final String PATH_DVIC_BANNER = "dvic-banner";

    @NotNull
    public static final String PATH_FACILITIES = "facilities";

    @NotNull
    public static final String PATH_FACILITY = "facility";

    @NotNull
    public static final String PATH_GUESTS = "guests";

    @NotNull
    public static final String PATH_ITEM = "item";

    @NotNull
    public static final String PATH_LOCATION = "location";

    @NotNull
    public static final String PATH_LOCATIONS = "locations";

    @NotNull
    public static final String PATH_ORDER = "order";

    @NotNull
    public static final String PATH_ORDER_TOTAL = "order-total";

    @NotNull
    public static final String PATH_PUBLIC = "public";

    @NotNull
    public static final String PATH_REJECT_ORDER = "reject-order";

    @NotNull
    public static final String PATH_VERSION_1 = "v1";

    @NotNull
    public static final String PATH_VERSION_2 = "v2";

    @NotNull
    public static final String PATH_VERSION_3 = "v3";

    @NotNull
    public static final String PATH_VERSION_4 = "v4";

    @NotNull
    public static final String QUERY_DVIC_BANNER_PAGE = "page";

    private ScanAndGoApiPathConstants() {
    }
}
