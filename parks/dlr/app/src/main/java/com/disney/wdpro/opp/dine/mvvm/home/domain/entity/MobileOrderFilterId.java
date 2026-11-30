package com.disney.wdpro.opp.dine.mvvm.home.domain.entity;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilterId;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "id", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "HEADER_TOGGLE", "SCHEDULE_FOR_LATER", "AS_SOON_AS_POSSIBLE", "AVAILABLE_NOW", "NEAR_BY", "THEME_PARKS", "RESORTS", "LOCATIONS", "POPULAR", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum MobileOrderFilterId {
    HEADER_TOGGLE("header"),
    SCHEDULE_FOR_LATER("sfl"),
    AS_SOON_AS_POSSIBLE("asap"),
    AVAILABLE_NOW("availableNow"),
    NEAR_BY("nearby"),
    THEME_PARKS("themeParks"),
    RESORTS("resorts"),
    LOCATIONS("locations"),
    POPULAR("popular");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String id;

    MobileOrderFilterId(String str) {
        this.id = str;
    }

    @NotNull
    public static EnumEntries<MobileOrderFilterId> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }
}
