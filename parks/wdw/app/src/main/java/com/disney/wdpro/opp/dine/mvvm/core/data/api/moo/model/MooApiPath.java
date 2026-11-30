package com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.model;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/model/MooApiPath;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "path", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPath", "()Ljava/lang/String;", "AVAILABILITY", "GUEST", "DESTINATIONS", "ORDER_TOTAL", "DDP_ENTITLEMENTS", "CUSTOM_APPLICABILITY", "DEFAULT_APPLICABILITY", "ORDERS", "PICKUP_MATERIAL", "ORDER_STATUS", "MENU_ITEMS", "INVENTORY", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum MooApiPath {
    AVAILABILITY("availability"),
    GUEST("guests"),
    DESTINATIONS("destinations"),
    ORDER_TOTAL("order-total"),
    DDP_ENTITLEMENTS("ddp-entitlements"),
    CUSTOM_APPLICABILITY("custom-applicability"),
    DEFAULT_APPLICABILITY("default-applicability"),
    ORDERS("orders"),
    PICKUP_MATERIAL("pickup-material"),
    ORDER_STATUS("status"),
    MENU_ITEMS("menu-items"),
    INVENTORY("inventory");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String path;

    MooApiPath(String str) {
        this.path = str;
    }

    @NotNull
    public static EnumEntries<MooApiPath> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }
}
