package com.disney.wdpro.ma.orion.services.tipboard.models.response;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/HeightRequirement;", "", "inches", "", "centimeters", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getInches", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCentimeters", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/HeightRequirement;", "equals", "", "other", "hashCode", "toString", "", "orion-tipboard-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HeightRequirement {

    @Nullable
    private final Integer centimeters;

    @Nullable
    private final Integer inches;

    public HeightRequirement(@Nullable Integer num, @Nullable Integer num2) {
        this.inches = num;
        this.centimeters = num2;
    }

    public static /* synthetic */ HeightRequirement copy$default(HeightRequirement heightRequirement, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = heightRequirement.inches;
        }
        if ((i & 2) != 0) {
            num2 = heightRequirement.centimeters;
        }
        return heightRequirement.copy(num, num2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getInches() {
        return this.inches;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCentimeters() {
        return this.centimeters;
    }

    @NotNull
    public final HeightRequirement copy(@Nullable Integer inches, @Nullable Integer centimeters) {
        return new HeightRequirement(inches, centimeters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeightRequirement)) {
            return false;
        }
        HeightRequirement heightRequirement = (HeightRequirement) other;
        return Intrinsics.areEqual(this.inches, heightRequirement.inches) && Intrinsics.areEqual(this.centimeters, heightRequirement.centimeters);
    }

    @Nullable
    public final Integer getCentimeters() {
        return this.centimeters;
    }

    @Nullable
    public final Integer getInches() {
        return this.inches;
    }

    public int hashCode() {
        Integer num = this.inches;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.centimeters;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HeightRequirement(inches=" + this.inches + ", centimeters=" + this.centimeters + ")";
    }
}
