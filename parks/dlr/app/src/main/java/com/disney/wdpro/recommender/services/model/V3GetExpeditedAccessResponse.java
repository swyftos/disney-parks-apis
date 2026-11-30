package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J<\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3GetExpeditedAccessResponse;", "", "EAExperiences", "", "Lcom/disney/wdpro/recommender/services/model/V3EAExperience;", "EAUnavailable", "", "nextLoadingScreen", "Lcom/disney/wdpro/recommender/services/model/V3GetExpeditedAccessResponse$NextLoadingScreen;", "<init>", "([Lcom/disney/wdpro/recommender/services/model/V3EAExperience;[Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/V3GetExpeditedAccessResponse$NextLoadingScreen;)V", "getEAExperiences", "()[Lcom/disney/wdpro/recommender/services/model/V3EAExperience;", "[Lcom/disney/wdpro/recommender/services/model/V3EAExperience;", "getEAUnavailable", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getNextLoadingScreen", "()Lcom/disney/wdpro/recommender/services/model/V3GetExpeditedAccessResponse$NextLoadingScreen;", "component1", "component2", "component3", "copy", "([Lcom/disney/wdpro/recommender/services/model/V3EAExperience;[Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/V3GetExpeditedAccessResponse$NextLoadingScreen;)Lcom/disney/wdpro/recommender/services/model/V3GetExpeditedAccessResponse;", "equals", "", "other", "hashCode", "", "toString", "NextLoadingScreen", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3GetExpeditedAccessResponse {

    @NotNull
    private final V3EAExperience[] EAExperiences;

    @Nullable
    private final String[] EAUnavailable;

    @Nullable
    private final NextLoadingScreen nextLoadingScreen;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3GetExpeditedAccessResponse$NextLoadingScreen;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ITINERARY", "GENIEPLUS", "NEXTAVAILEA", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum NextLoadingScreen {
        ITINERARY("ITINERARY"),
        GENIEPLUS("GENIE_PLUS"),
        NEXTAVAILEA("NEXT_AVAIL_EA");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        NextLoadingScreen(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<NextLoadingScreen> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public V3GetExpeditedAccessResponse(@NotNull V3EAExperience[] v3EAExperienceArr, @Nullable String[] strArr, @Nullable NextLoadingScreen nextLoadingScreen) {
        Intrinsics.checkNotNullParameter(v3EAExperienceArr, "EAExperiences");
        this.EAExperiences = v3EAExperienceArr;
        this.EAUnavailable = strArr;
        this.nextLoadingScreen = nextLoadingScreen;
    }

    public static /* synthetic */ V3GetExpeditedAccessResponse copy$default(V3GetExpeditedAccessResponse v3GetExpeditedAccessResponse, V3EAExperience[] v3EAExperienceArr, String[] strArr, NextLoadingScreen nextLoadingScreen, int i, Object obj) {
        if ((i & 1) != 0) {
            v3EAExperienceArr = v3GetExpeditedAccessResponse.EAExperiences;
        }
        if ((i & 2) != 0) {
            strArr = v3GetExpeditedAccessResponse.EAUnavailable;
        }
        if ((i & 4) != 0) {
            nextLoadingScreen = v3GetExpeditedAccessResponse.nextLoadingScreen;
        }
        return v3GetExpeditedAccessResponse.copy(v3EAExperienceArr, strArr, nextLoadingScreen);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final V3EAExperience[] getEAExperiences() {
        return this.EAExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String[] getEAUnavailable() {
        return this.EAUnavailable;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final NextLoadingScreen getNextLoadingScreen() {
        return this.nextLoadingScreen;
    }

    @NotNull
    public final V3GetExpeditedAccessResponse copy(@NotNull V3EAExperience[] EAExperiences, @Nullable String[] EAUnavailable, @Nullable NextLoadingScreen nextLoadingScreen) {
        Intrinsics.checkNotNullParameter(EAExperiences, "EAExperiences");
        return new V3GetExpeditedAccessResponse(EAExperiences, EAUnavailable, nextLoadingScreen);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3GetExpeditedAccessResponse)) {
            return false;
        }
        V3GetExpeditedAccessResponse v3GetExpeditedAccessResponse = (V3GetExpeditedAccessResponse) other;
        return Intrinsics.areEqual(this.EAExperiences, v3GetExpeditedAccessResponse.EAExperiences) && Intrinsics.areEqual(this.EAUnavailable, v3GetExpeditedAccessResponse.EAUnavailable) && this.nextLoadingScreen == v3GetExpeditedAccessResponse.nextLoadingScreen;
    }

    @NotNull
    public final V3EAExperience[] getEAExperiences() {
        return this.EAExperiences;
    }

    @Nullable
    public final String[] getEAUnavailable() {
        return this.EAUnavailable;
    }

    @Nullable
    public final NextLoadingScreen getNextLoadingScreen() {
        return this.nextLoadingScreen;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.EAExperiences) * 31;
        String[] strArr = this.EAUnavailable;
        int iHashCode2 = (iHashCode + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        NextLoadingScreen nextLoadingScreen = this.nextLoadingScreen;
        return iHashCode2 + (nextLoadingScreen != null ? nextLoadingScreen.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V3GetExpeditedAccessResponse(EAExperiences=" + Arrays.toString(this.EAExperiences) + ", EAUnavailable=" + Arrays.toString(this.EAUnavailable) + ", nextLoadingScreen=" + this.nextLoadingScreen + ")";
    }

    public /* synthetic */ V3GetExpeditedAccessResponse(V3EAExperience[] v3EAExperienceArr, String[] strArr, NextLoadingScreen nextLoadingScreen, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(v3EAExperienceArr, (i & 2) != 0 ? null : strArr, (i & 4) != 0 ? null : nextLoadingScreen);
    }
}
