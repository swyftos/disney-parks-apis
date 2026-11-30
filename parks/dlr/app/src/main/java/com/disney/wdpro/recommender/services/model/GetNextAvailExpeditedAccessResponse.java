package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.common.base.o;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0017\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018R\u001b\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetNextAvailExpeditedAccessResponse;", "", "nextAvailEAExperiences", "", "Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "nextAvailEAUnavailable", "", "<init>", "([Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;[Ljava/lang/String;)V", "getNextAvailEAExperiences", "()[Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "[Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "getNextAvailEAUnavailable", "()[Ljava/lang/String;", "[Ljava/lang/String;", "equals", "", "other", "hashCode", "", "toString", "component1", "component2", "copy", "([Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;[Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/GetNextAvailExpeditedAccessResponse;", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetNextAvailExpeditedAccessResponse {

    @Nullable
    private final NextAvailEAExperience[] nextAvailEAExperiences;

    @Nullable
    private final String[] nextAvailEAUnavailable;

    /* JADX WARN: Multi-variable type inference failed */
    public GetNextAvailExpeditedAccessResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GetNextAvailExpeditedAccessResponse copy$default(GetNextAvailExpeditedAccessResponse getNextAvailExpeditedAccessResponse, NextAvailEAExperience[] nextAvailEAExperienceArr, String[] strArr, int i, Object obj) {
        if ((i & 1) != 0) {
            nextAvailEAExperienceArr = getNextAvailExpeditedAccessResponse.nextAvailEAExperiences;
        }
        if ((i & 2) != 0) {
            strArr = getNextAvailExpeditedAccessResponse.nextAvailEAUnavailable;
        }
        return getNextAvailExpeditedAccessResponse.copy(nextAvailEAExperienceArr, strArr);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NextAvailEAExperience[] getNextAvailEAExperiences() {
        return this.nextAvailEAExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String[] getNextAvailEAUnavailable() {
        return this.nextAvailEAUnavailable;
    }

    @NotNull
    public final GetNextAvailExpeditedAccessResponse copy(@Nullable NextAvailEAExperience[] nextAvailEAExperiences, @Nullable String[] nextAvailEAUnavailable) {
        return new GetNextAvailExpeditedAccessResponse(nextAvailEAExperiences, nextAvailEAUnavailable);
    }

    public boolean equals(@Nullable Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof GetNextAvailExpeditedAccessResponse))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.GetNextAvailExpeditedAccessResponse");
            GetNextAvailExpeditedAccessResponse getNextAvailExpeditedAccessResponse = (GetNextAvailExpeditedAccessResponse) other;
            if (Arrays.equals(this.nextAvailEAExperiences, getNextAvailExpeditedAccessResponse.nextAvailEAExperiences) && Arrays.equals(this.nextAvailEAUnavailable, getNextAvailExpeditedAccessResponse.nextAvailEAUnavailable)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final NextAvailEAExperience[] getNextAvailEAExperiences() {
        return this.nextAvailEAExperiences;
    }

    @Nullable
    public final String[] getNextAvailEAUnavailable() {
        return this.nextAvailEAUnavailable;
    }

    public int hashCode() {
        return o.b(new Object[]{this.nextAvailEAExperiences, this.nextAvailEAUnavailable});
    }

    @NotNull
    public String toString() {
        return "{nextAvailEAExperiences: " + this.nextAvailEAExperiences + ", nextAvailEAUnavailable: " + this.nextAvailEAUnavailable + "}";
    }

    public GetNextAvailExpeditedAccessResponse(@Nullable NextAvailEAExperience[] nextAvailEAExperienceArr, @Nullable String[] strArr) {
        this.nextAvailEAExperiences = nextAvailEAExperienceArr;
        this.nextAvailEAUnavailable = strArr;
    }

    public /* synthetic */ GetNextAvailExpeditedAccessResponse(NextAvailEAExperience[] nextAvailEAExperienceArr, String[] strArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : nextAvailEAExperienceArr, (i & 2) != 0 ? null : strArr);
    }
}
