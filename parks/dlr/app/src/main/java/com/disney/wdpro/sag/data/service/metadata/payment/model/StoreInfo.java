package com.disney.wdpro.sag.data.service.metadata.payment.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/data/service/metadata/payment/model/StoreInfo;", "", "<init>", "()V", "storeId", "", "storeLocation", "setStoreId", "setStoreLocation", "getStoreId", "getStoreLocation", "buildInfo", "", "Lcom/disney/wdpro/sag/data/service/metadata/payment/model/DescriptorType;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class StoreInfo {

    @NotNull
    public static final String GROUP_NAME = "store_info";

    @NotNull
    public static final String STORE_ENTITY_NAME = "store_entity_name";

    @NotNull
    public static final String STORE_ID = "store_id";

    @NotNull
    public static final String STORE_LOCATION = "store_location";

    @Nullable
    private String storeId;

    @Nullable
    private String storeLocation;
    public static final int $stable = 8;

    @NotNull
    public final List<DescriptorType> buildInfo() {
        return CollectionsKt.listOf(new DescriptorType[]{new DescriptorType(STORE_ID, this.storeId), new DescriptorType(STORE_LOCATION, this.storeLocation), new DescriptorType(STORE_ENTITY_NAME, this.storeLocation)});
    }

    @Nullable
    public final String getStoreId() {
        return this.storeId;
    }

    @Nullable
    public final String getStoreLocation() {
        return this.storeLocation;
    }

    @NotNull
    public final StoreInfo setStoreId(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        this.storeId = storeId;
        return this;
    }

    @NotNull
    public final StoreInfo setStoreLocation(@NotNull String storeLocation) {
        Intrinsics.checkNotNullParameter(storeLocation, "storeLocation");
        this.storeLocation = storeLocation;
        return this;
    }
}
