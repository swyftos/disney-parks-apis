package com.disney.wdpro.virtualqueue.service.model;

import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\u000b\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/TripGuestIneligibleMetadata;", "Ljava/io/Serializable;", "eligibleDateTime", "", "productContentIds", "", "facilityIds", "facilityId", "selectionLimit", "Lcom/disney/wdpro/virtualqueue/service/model/TripGuestSelectionLimit;", "parkIds", "segment", "productType", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/TripGuestSelectionLimit;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getEligibleDateTime", "()Ljava/lang/String;", "getProductContentIds", "()Ljava/util/List;", "getFacilityIds", "getFacilityId", "getSelectionLimit", "()Lcom/disney/wdpro/virtualqueue/service/model/TripGuestSelectionLimit;", "getParkIds", "getSegment", "getProductType", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TripGuestIneligibleMetadata implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final String eligibleDateTime;

    @NotNull
    private final String facilityId;

    @NotNull
    private final List<String> facilityIds;

    @NotNull
    private final List<String> parkIds;

    @NotNull
    private final List<String> productContentIds;

    @NotNull
    private final String productType;

    @NotNull
    private final String segment;

    @Nullable
    private final TripGuestSelectionLimit selectionLimit;

    public TripGuestIneligibleMetadata() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    @NotNull
    public final String getEligibleDateTime() {
        String str = this.eligibleDateTime;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getFacilityId() {
        String str = this.facilityId;
        return str == null ? "" : str;
    }

    @NotNull
    public final List<String> getFacilityIds() {
        List<String> list = this.facilityIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final List<String> getParkIds() {
        List<String> list = this.parkIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final List<String> getProductContentIds() {
        List<String> list = this.productContentIds;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final String getProductType() {
        String str = this.productType;
        return str == null ? "" : str;
    }

    @NotNull
    public final String getSegment() {
        String str = this.segment;
        return str == null ? "" : str;
    }

    @Nullable
    public final TripGuestSelectionLimit getSelectionLimit() {
        return this.selectionLimit;
    }

    public TripGuestIneligibleMetadata(@NotNull String str, @NotNull List<String> list, @NotNull List<String> list2, @NotNull String str2, @Nullable TripGuestSelectionLimit tripGuestSelectionLimit, @NotNull List<String> list3, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "eligibleDateTime");
        Intrinsics.checkNotNullParameter(list, "productContentIds");
        Intrinsics.checkNotNullParameter(list2, "facilityIds");
        Intrinsics.checkNotNullParameter(str2, "facilityId");
        Intrinsics.checkNotNullParameter(list3, "parkIds");
        Intrinsics.checkNotNullParameter(str3, "segment");
        Intrinsics.checkNotNullParameter(str4, "productType");
        this.eligibleDateTime = str;
        this.productContentIds = list;
        this.facilityIds = list2;
        this.facilityId = str2;
        this.selectionLimit = tripGuestSelectionLimit;
        this.parkIds = list3;
        this.segment = str3;
        this.productType = str4;
    }

    public /* synthetic */ TripGuestIneligibleMetadata(String str, List list, List list2, String str2, TripGuestSelectionLimit tripGuestSelectionLimit, List list3, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? null : tripGuestSelectionLimit, (i & 32) != 0 ? CollectionsKt.emptyList() : list3, (i & 64) != 0 ? "" : str3, (i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0 ? "" : str4);
    }
}
