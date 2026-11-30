package com.disney.wdpro.facilityui.util;

import androidx.lifecycle.q1;
import androidx.lifecycle.r0;
import io.FacilityCtaData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/facilityui/util/p;", "", "Lvo/a;", "availabilitySource", "<init>", "(Lvo/a;)V", "", "facilityId", "parkId", "Landroidx/lifecycle/m0;", "Lio/a;", "c", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/lifecycle/m0;", "Lvo/a;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/facilityui/util/p$a;", "facilityIdLiveData", "Landroidx/lifecycle/r0;", "fdsAvailability", "Landroidx/lifecycle/m0;", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class p {

    @NotNull
    private final vo.a availabilitySource;

    @NotNull
    private final r0<FdsFacilityAvailabilityCheckData> facilityIdLiveData;

    @NotNull
    private final androidx.lifecycle.m0<FacilityCtaData> fdsAvailability;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.util.p$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/facilityui/util/p$a;", "", "", "facilityId", "parkId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class FdsFacilityAvailabilityCheckData {

        @NotNull
        private final String facilityId;

        @Nullable
        private final String parkId;

        public FdsFacilityAvailabilityCheckData(@NotNull String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(str, "facilityId");
            this.facilityId = str;
            this.parkId = str2;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getParkId() {
            return this.parkId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FdsFacilityAvailabilityCheckData)) {
                return false;
            }
            FdsFacilityAvailabilityCheckData fdsFacilityAvailabilityCheckData = (FdsFacilityAvailabilityCheckData) other;
            return Intrinsics.areEqual(this.facilityId, fdsFacilityAvailabilityCheckData.facilityId) && Intrinsics.areEqual(this.parkId, fdsFacilityAvailabilityCheckData.parkId);
        }

        public int hashCode() {
            int iHashCode = this.facilityId.hashCode() * 31;
            String str = this.parkId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "FdsFacilityAvailabilityCheckData(facilityId=" + this.facilityId + ", parkId=" + this.parkId + ")";
        }
    }

    @Inject
    public p(@NotNull vo.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "availabilitySource");
        this.availabilitySource = aVar;
        r0<FdsFacilityAvailabilityCheckData> r0Var = new r0<>();
        this.facilityIdLiveData = r0Var;
        this.fdsAvailability = q1.i(r0Var, new Function1() { // from class: com.disney.wdpro.facilityui.util.o
            public final Object invoke(Object obj) {
                return p.b(this.a, (p.FdsFacilityAvailabilityCheckData) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 b(p pVar, FdsFacilityAvailabilityCheckData fdsFacilityAvailabilityCheckData) {
        return pVar.availabilitySource.a(fdsFacilityAvailabilityCheckData.getFacilityId(), fdsFacilityAvailabilityCheckData.getParkId());
    }

    @NotNull
    public final androidx.lifecycle.m0<FacilityCtaData> c(@NotNull String facilityId, @Nullable String parkId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.facilityIdLiveData.setValue(new FdsFacilityAvailabilityCheckData(facilityId, parkId));
        return this.fdsAvailability;
    }
}
