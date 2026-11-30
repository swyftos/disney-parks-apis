package com.disney.wdpro.ma.das.api.mock;

import android.net.Uri;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.ma.das.api.model.DasError;
import com.disney.wdpro.ma.das.api.model.DasResult;
import com.disney.wdpro.ma.das.api.model.asset.DasContent;
import com.disney.wdpro.ma.das.api.model.asset.DasContentError;
import com.disney.wdpro.ma.das.api.model.asset.DasContentType;
import com.disney.wdpro.ma.das.api.model.response.DasAvailabilityResponse;
import com.disney.wdpro.ma.das.api.model.response.DasEligibilityResponse;
import com.disney.wdpro.ma.das.api.model.response.DasFacilityResponse;
import com.google.ar.core.ImageMetadata;
import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0096@¢\u0006\u0002\u0010\nJ6\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0096@¢\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/api/mock/MockDasApi;", "Lcom/disney/wdpro/ma/das/api/DasApi;", "mockConfig", "Lcom/disney/wdpro/ma/das/api/mock/MockDasConfig;", "<init>", "(Lcom/disney/wdpro/ma/das/api/mock/MockDasConfig;)V", "getEligibility", "Lcom/disney/wdpro/ma/das/api/model/DasResult;", "Lcom/disney/wdpro/ma/das/api/model/response/DasEligibilityResponse;", "Lcom/disney/wdpro/ma/das/api/model/DasError;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFacilities", "Lcom/disney/wdpro/ma/das/api/model/response/DasAvailabilityResponse;", "facilityId", "", "withAssetType", "Lcom/disney/wdpro/ma/das/api/model/asset/DasContentType;", "parkId", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/api/model/asset/DasContentType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidateEligibilityCache", "", "", "Lcom/disney/wdpro/ma/das/api/model/response/DasFacilityResponse;", "mockDestination", "Lcom/disney/wdpro/ma/das/api/mock/MockDasConfig$MockDestination;", "ma-das-api-mock_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class MockDasApi implements DasApi {

    @NotNull
    private final MockDasConfig mockConfig;

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DasContentType.values().length];
            try {
                iArr[DasContentType.NO_CONTENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DasContentType.FACILITY_DETAILS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DasContentType.FACILITY_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MockDasConfig.MockDestination.values().length];
            try {
                iArr2[MockDasConfig.MockDestination.WDW.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[MockDasConfig.MockDestination.DLR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public MockDasApi(@NotNull MockDasConfig mockDasConfig) {
        Intrinsics.checkNotNullParameter(mockDasConfig, "mockConfig");
        this.mockConfig = mockDasConfig;
    }

    @Override // com.disney.wdpro.ma.das.api.DasApi
    @Nullable
    public Object getEligibility(@NotNull Continuation<? super DasResult<DasEligibilityResponse, DasError>> continuation) {
        return this.mockConfig.getEligibilityServiceError() != null ? new DasResult.Failure(this.mockConfig.getEligibilityServiceError()) : new DasResult.Success(new DasEligibilityResponse(true));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.das.api.DasApi
    @Nullable
    public Object getFacilities(@Nullable String str, @NotNull DasContentType dasContentType, @Nullable String str2, @NotNull Continuation<? super DasResult<DasAvailabilityResponse, DasError>> continuation) throws NoWhenBranchMatchedException {
        DasResult success;
        if (this.mockConfig.getAvailabilityServiceError() != null) {
            return new DasResult.Failure(this.mockConfig.getAvailabilityServiceError());
        }
        DasContentError assetError = this.mockConfig.getAssetError();
        if (Intrinsics.areEqual(assetError, DasContentError.CMSNotFound.INSTANCE) || (assetError instanceof DasContentError.UnknownError)) {
            success = new DasResult.Failure(this.mockConfig.getAssetError());
        } else {
            if (assetError != null) {
                throw new NoWhenBranchMatchedException();
            }
            int i = WhenMappings.$EnumSwitchMapping$0[dasContentType.ordinal()];
            if (i == 1) {
                success = null;
            } else if (i == 2) {
                String string = LocalDateTime.now().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String string2 = new Uri.Builder().encodedPath("mdx://magicaccess/fds").appendQueryParameter("facilityId", "80010107;entityType=Attraction").appendQueryParameter("returnDateTime", string).build().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(string2).k();
                Intrinsics.checkNotNull(deepLinkNavigationEntryK);
                success = new DasResult.Success(new DasContent.FacilityDetails("E55A", "12:00 PM Arrival", true, "12:00 PM Arrival", "Disability Access Service", false, "Disability Access Service", deepLinkNavigationEntryK, "dasSelection", MapsKt.emptyMap()));
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                success = new DasResult.Success(new DasContent.FacilityList("dasList", MapsKt.emptyMap()));
            }
        }
        return new DasResult.Success(new DasAvailabilityResponse(getFacilities(this.mockConfig.getMockDestination()), success));
    }

    @Override // com.disney.wdpro.ma.das.api.DasApi
    public void invalidateEligibilityCache() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final List<DasFacilityResponse> getFacilities(MockDasConfig.MockDestination mockDestination) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$1[mockDestination.ordinal()];
        if (i == 1) {
            return CollectionsKt.listOf(new DasFacilityResponse[]{new DasFacilityResponse("80010107;entityType=Attraction"), new DasFacilityResponse("80010149;entityType=Attraction"), new DasFacilityResponse("80010153;entityType=Attraction")});
        }
        if (i == 2) {
            return CollectionsKt.listOf(new DasFacilityResponse[]{new DasFacilityResponse("353377;entityType=Attraction"), new DasFacilityResponse("353301;entityType=Attraction"), new DasFacilityResponse("353295;entityType=Attraction")});
        }
        throw new NoWhenBranchMatchedException();
    }
}
