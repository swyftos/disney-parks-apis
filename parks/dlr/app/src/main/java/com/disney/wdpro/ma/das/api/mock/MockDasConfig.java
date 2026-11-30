package com.disney.wdpro.ma.das.api.mock;

import com.disney.wdpro.ma.das.api.model.DasError;
import com.disney.wdpro.ma.das.api.model.asset.DasContentError;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/das/api/mock/MockDasConfig;", "", "mockDestination", "Lcom/disney/wdpro/ma/das/api/mock/MockDasConfig$MockDestination;", "eligibilityServiceError", "Lcom/disney/wdpro/ma/das/api/model/DasError;", "availabilityServiceError", "assetError", "Lcom/disney/wdpro/ma/das/api/model/asset/DasContentError;", "<init>", "(Lcom/disney/wdpro/ma/das/api/mock/MockDasConfig$MockDestination;Lcom/disney/wdpro/ma/das/api/model/DasError;Lcom/disney/wdpro/ma/das/api/model/DasError;Lcom/disney/wdpro/ma/das/api/model/asset/DasContentError;)V", "getMockDestination", "()Lcom/disney/wdpro/ma/das/api/mock/MockDasConfig$MockDestination;", "getEligibilityServiceError", "()Lcom/disney/wdpro/ma/das/api/model/DasError;", "getAvailabilityServiceError", "getAssetError", "()Lcom/disney/wdpro/ma/das/api/model/asset/DasContentError;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "MockDestination", "ma-das-api-mock_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class MockDasConfig {

    @Nullable
    private final DasContentError assetError;

    @Nullable
    private final DasError availabilityServiceError;

    @Nullable
    private final DasError eligibilityServiceError;

    @NotNull
    private final MockDestination mockDestination;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/das/api/mock/MockDasConfig$MockDestination;", "", "<init>", "(Ljava/lang/String;I)V", "WDW", "DLR", "ma-das-api-mock_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public enum MockDestination {
        WDW,
        DLR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<MockDestination> getEntries() {
            return $ENTRIES;
        }
    }

    public MockDasConfig(@NotNull MockDestination mockDestination, @Nullable DasError dasError, @Nullable DasError dasError2, @Nullable DasContentError dasContentError) {
        Intrinsics.checkNotNullParameter(mockDestination, "mockDestination");
        this.mockDestination = mockDestination;
        this.eligibilityServiceError = dasError;
        this.availabilityServiceError = dasError2;
        this.assetError = dasContentError;
    }

    public static /* synthetic */ MockDasConfig copy$default(MockDasConfig mockDasConfig, MockDestination mockDestination, DasError dasError, DasError dasError2, DasContentError dasContentError, int i, Object obj) {
        if ((i & 1) != 0) {
            mockDestination = mockDasConfig.mockDestination;
        }
        if ((i & 2) != 0) {
            dasError = mockDasConfig.eligibilityServiceError;
        }
        if ((i & 4) != 0) {
            dasError2 = mockDasConfig.availabilityServiceError;
        }
        if ((i & 8) != 0) {
            dasContentError = mockDasConfig.assetError;
        }
        return mockDasConfig.copy(mockDestination, dasError, dasError2, dasContentError);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MockDestination getMockDestination() {
        return this.mockDestination;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DasError getEligibilityServiceError() {
        return this.eligibilityServiceError;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DasError getAvailabilityServiceError() {
        return this.availabilityServiceError;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DasContentError getAssetError() {
        return this.assetError;
    }

    @NotNull
    public final MockDasConfig copy(@NotNull MockDestination mockDestination, @Nullable DasError eligibilityServiceError, @Nullable DasError availabilityServiceError, @Nullable DasContentError assetError) {
        Intrinsics.checkNotNullParameter(mockDestination, "mockDestination");
        return new MockDasConfig(mockDestination, eligibilityServiceError, availabilityServiceError, assetError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MockDasConfig)) {
            return false;
        }
        MockDasConfig mockDasConfig = (MockDasConfig) other;
        return this.mockDestination == mockDasConfig.mockDestination && Intrinsics.areEqual(this.eligibilityServiceError, mockDasConfig.eligibilityServiceError) && Intrinsics.areEqual(this.availabilityServiceError, mockDasConfig.availabilityServiceError) && Intrinsics.areEqual(this.assetError, mockDasConfig.assetError);
    }

    @Nullable
    public final DasContentError getAssetError() {
        return this.assetError;
    }

    @Nullable
    public final DasError getAvailabilityServiceError() {
        return this.availabilityServiceError;
    }

    @Nullable
    public final DasError getEligibilityServiceError() {
        return this.eligibilityServiceError;
    }

    @NotNull
    public final MockDestination getMockDestination() {
        return this.mockDestination;
    }

    public int hashCode() {
        int iHashCode = this.mockDestination.hashCode() * 31;
        DasError dasError = this.eligibilityServiceError;
        int iHashCode2 = (iHashCode + (dasError == null ? 0 : dasError.hashCode())) * 31;
        DasError dasError2 = this.availabilityServiceError;
        int iHashCode3 = (iHashCode2 + (dasError2 == null ? 0 : dasError2.hashCode())) * 31;
        DasContentError dasContentError = this.assetError;
        return iHashCode3 + (dasContentError != null ? dasContentError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MockDasConfig(mockDestination=" + this.mockDestination + ", eligibilityServiceError=" + this.eligibilityServiceError + ", availabilityServiceError=" + this.availabilityServiceError + ", assetError=" + this.assetError + ")";
    }

    public /* synthetic */ MockDasConfig(MockDestination mockDestination, DasError dasError, DasError dasError2, DasContentError dasContentError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mockDestination, (i & 2) != 0 ? null : dasError, (i & 4) != 0 ? null : dasError2, (i & 8) != 0 ? null : dasContentError);
    }
}
