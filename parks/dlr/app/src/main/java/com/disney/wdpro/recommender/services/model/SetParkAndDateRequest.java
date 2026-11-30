package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/SetParkAndDateRequest;", "", "park", "Lcom/disney/wdpro/recommender/services/model/SetParkAndDateRequest$Park;", RecommenderServiceConstants.DATE, "", "<init>", "(Lcom/disney/wdpro/recommender/services/model/SetParkAndDateRequest$Park;Ljava/lang/String;)V", "getPark", "()Lcom/disney/wdpro/recommender/services/model/SetParkAndDateRequest$Park;", "getDate", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Park", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class SetParkAndDateRequest {

    @NotNull
    private final String date;

    @NotNull
    private final Park park;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/SetParkAndDateRequest$Park;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ANIMALKINGDOM", "EPCOT", "HOLLYWOODSTUDIOS", "MAGICKINGDOM", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum Park {
        ANIMALKINGDOM("ANIMAL_KINGDOM"),
        EPCOT("EPCOT"),
        HOLLYWOODSTUDIOS("HOLLYWOOD_STUDIOS"),
        MAGICKINGDOM("MAGIC_KINGDOM");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        Park(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<Park> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public SetParkAndDateRequest(@NotNull Park park, @NotNull String str) {
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(str, RecommenderServiceConstants.DATE);
        this.park = park;
        this.date = str;
    }

    public static /* synthetic */ SetParkAndDateRequest copy$default(SetParkAndDateRequest setParkAndDateRequest, Park park, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            park = setParkAndDateRequest.park;
        }
        if ((i & 2) != 0) {
            str = setParkAndDateRequest.date;
        }
        return setParkAndDateRequest.copy(park, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Park getPark() {
        return this.park;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final SetParkAndDateRequest copy(@NotNull Park park, @NotNull String date) {
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        return new SetParkAndDateRequest(park, date);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetParkAndDateRequest)) {
            return false;
        }
        SetParkAndDateRequest setParkAndDateRequest = (SetParkAndDateRequest) other;
        return this.park == setParkAndDateRequest.park && Intrinsics.areEqual(this.date, setParkAndDateRequest.date);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final Park getPark() {
        return this.park;
    }

    public int hashCode() {
        return (this.park.hashCode() * 31) + this.date.hashCode();
    }

    @NotNull
    public String toString() {
        return "SetParkAndDateRequest(park=" + this.park + ", date=" + this.date + ")";
    }
}
