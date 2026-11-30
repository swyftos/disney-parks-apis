package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/facility/model/TheaterMode;", "Ljava/io/Serializable;", "activationTimeInMs", "", "<init>", "(I)V", "getActivationTimeInMs", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "facility-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TheaterMode implements Serializable {
    private final int activationTimeInMs;

    public TheaterMode() {
        this(0, 1, null);
    }

    public static /* synthetic */ TheaterMode copy$default(TheaterMode theaterMode, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = theaterMode.activationTimeInMs;
        }
        return theaterMode.copy(i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getActivationTimeInMs() {
        return this.activationTimeInMs;
    }

    @NotNull
    public final TheaterMode copy(@JsonProperty("activationTimeInMs") int activationTimeInMs) {
        return new TheaterMode(activationTimeInMs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TheaterMode) && this.activationTimeInMs == ((TheaterMode) other).activationTimeInMs;
    }

    public final int getActivationTimeInMs() {
        return this.activationTimeInMs;
    }

    public int hashCode() {
        return Integer.hashCode(this.activationTimeInMs);
    }

    @NotNull
    public String toString() {
        return "TheaterMode(activationTimeInMs=" + this.activationTimeInMs + ")";
    }

    public TheaterMode(@JsonProperty("activationTimeInMs") int i) {
        this.activationTimeInMs = i;
    }

    public /* synthetic */ TheaterMode(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
