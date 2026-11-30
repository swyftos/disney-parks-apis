package com.disney.wdpro.ma.das.api.usecases;

import android.content.Context;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.commons.deeplink.w;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.ma.das.api.model.DasError;
import com.disney.wdpro.ma.das.api.model.DasLocalizedErrorBody;
import com.disney.wdpro.ma.das.api.model.DasResult;
import com.disney.wdpro.ma.das.api.model.asset.DasContent;
import com.disney.wdpro.ma.das.api.model.asset.DasContentError;
import com.disney.wdpro.ma.das.api.model.asset.DasContentType;
import com.disney.wdpro.ma.das.api.model.response.DasAvailabilityResponse;
import com.disney.wdpro.ma.das.api.model.response.DasFacilityResponse;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderErrorScreenContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderScreenContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderScreenContentRepository;
import com.disney.wdpro.ma.das.domain.model.DasExperienceAvailabilityResponse;
import com.disney.wdpro.ma.das.domain.model.FdsUserEligibilityResponse;
import com.disney.wdpro.ma.das.domain.repositories.availability.DasSingleExperienceAvailabilityRepository;
import com.disney.wdpro.ma.das.domain.repositories.availability.FdsExperienceAvailabilityRepository;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.DasUserEligibilityRepository;
import com.disney.wdpro.ma.das.services.format.DasDisplayDateTimeFormatter;
import com.disney.wdpro.ma.support.core.result.Result;
import com.google.ar.core.ImageMetadata;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001.BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JQ\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001c2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J:\u0010%\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u001c2\b\u0010!\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\u0010\"\u001a\u0004\u0018\u00010\u001aH\u0086B¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010-¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/das/api/usecases/FdsGetAvailableFacilitiesUseCase;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/FdsExperienceAvailabilityRepository;", "availabilityRepository", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderScreenContentRepository;", "screenContentRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/DasUserEligibilityRepository;", "eligibilityRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/DasSingleExperienceAvailabilityRepository;", "singleExperienceAvailabilityRepository", "Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;", "dateTimeFormatter", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/das/domain/repositories/availability/FdsExperienceAvailabilityRepository;Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderScreenContentRepository;Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/DasUserEligibilityRepository;Lcom/disney/wdpro/ma/das/domain/repositories/availability/DasSingleExperienceAvailabilityRepository;Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;)V", "Lcom/disney/wdpro/ma/das/api/usecases/FdsGetAvailableFacilitiesUseCase$DasFacility;", "selectedFacility", "Lcom/disney/wdpro/ma/das/api/model/asset/DasContentType;", "withAssetType", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderScreenContent;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "screenContentResult", "", "requestedFacilityDbId", "Lcom/disney/wdpro/ma/das/api/model/DasResult;", "Lcom/disney/wdpro/ma/das/api/model/asset/DasContent;", "Lcom/disney/wdpro/ma/das/api/model/asset/DasContentError;", "getContentResult", "(Lcom/disney/wdpro/ma/das/api/usecases/FdsGetAvailableFacilitiesUseCase$DasFacility;Lcom/disney/wdpro/ma/das/api/model/asset/DasContentType;Lcom/disney/wdpro/ma/support/core/result/Result;Ljava/lang/String;)Lcom/disney/wdpro/ma/das/api/model/DasResult;", "facilityId", "parkId", "Lcom/disney/wdpro/ma/das/api/model/response/DasAvailabilityResponse;", "Lcom/disney/wdpro/ma/das/api/model/DasError;", "invoke", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/api/model/asset/DasContentType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/FdsExperienceAvailabilityRepository;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/finder/FdsFinderScreenContentRepository;", "Lcom/disney/wdpro/ma/das/domain/repositories/eligibility/DasUserEligibilityRepository;", "Lcom/disney/wdpro/ma/das/domain/repositories/availability/DasSingleExperienceAvailabilityRepository;", "Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;", "DasFacility", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nFdsGetAvailableFacilitiesUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FdsGetAvailableFacilitiesUseCase.kt\ncom/disney/wdpro/ma/das/api/usecases/FdsGetAvailableFacilitiesUseCase\n+ 2 DasPrimarySelectionScreenContentRepository.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/primary_selection/DasPrimarySelectionScreenContentRepositoryKt\n+ 3 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n59#2,2:223\n61#2,3:241\n92#3,3:225\n1563#4:228\n1634#4,3:229\n295#4,2:232\n1563#4:234\n1634#4,3:235\n295#4,2:238\n1#5:240\n*S KotlinDebug\n*F\n+ 1 FdsGetAvailableFacilitiesUseCase.kt\ncom/disney/wdpro/ma/das/api/usecases/FdsGetAvailableFacilitiesUseCase\n*L\n59#1:223,2\n59#1:241,3\n70#1:225,3\n78#1:228\n78#1:229,3\n91#1:232,2\n94#1:234\n94#1:235,3\n97#1:238,2\n*E\n"})
public final class FdsGetAvailableFacilitiesUseCase {

    @NotNull
    private final FdsExperienceAvailabilityRepository availabilityRepository;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DasDisplayDateTimeFormatter dateTimeFormatter;

    @NotNull
    private final DasUserEligibilityRepository eligibilityRepository;

    @NotNull
    private final FdsFinderScreenContentRepository screenContentRepository;

    @NotNull
    private final DasSingleExperienceAvailabilityRepository singleExperienceAvailabilityRepository;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/das/api/usecases/FdsGetAvailableFacilitiesUseCase$DasFacility;", "", "dbId", "", "startDateTime", "Ljava/time/LocalDateTime;", "endDateTime", "<init>", "(Ljava/lang/String;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "getDbId", "()Ljava/lang/String;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "getEndDateTime", "experienceId", "getExperienceId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    private static final /* data */ class DasFacility {

        @NotNull
        private final String dbId;

        @NotNull
        private final LocalDateTime endDateTime;

        @NotNull
        private final LocalDateTime startDateTime;

        public DasFacility(@NotNull String str, @NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
            Intrinsics.checkNotNullParameter(str, "dbId");
            Intrinsics.checkNotNullParameter(localDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(localDateTime2, "endDateTime");
            this.dbId = str;
            this.startDateTime = localDateTime;
            this.endDateTime = localDateTime2;
        }

        public static /* synthetic */ DasFacility copy$default(DasFacility dasFacility, String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dasFacility.dbId;
            }
            if ((i & 2) != 0) {
                localDateTime = dasFacility.startDateTime;
            }
            if ((i & 4) != 0) {
                localDateTime2 = dasFacility.endDateTime;
            }
            return dasFacility.copy(str, localDateTime, localDateTime2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDbId() {
            return this.dbId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LocalDateTime getEndDateTime() {
            return this.endDateTime;
        }

        @NotNull
        public final DasFacility copy(@NotNull String dbId, @NotNull LocalDateTime startDateTime, @NotNull LocalDateTime endDateTime) {
            Intrinsics.checkNotNullParameter(dbId, "dbId");
            Intrinsics.checkNotNullParameter(startDateTime, "startDateTime");
            Intrinsics.checkNotNullParameter(endDateTime, "endDateTime");
            return new DasFacility(dbId, startDateTime, endDateTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DasFacility)) {
                return false;
            }
            DasFacility dasFacility = (DasFacility) other;
            return Intrinsics.areEqual(this.dbId, dasFacility.dbId) && Intrinsics.areEqual(this.startDateTime, dasFacility.startDateTime) && Intrinsics.areEqual(this.endDateTime, dasFacility.endDateTime);
        }

        @NotNull
        public final String getDbId() {
            return this.dbId;
        }

        @NotNull
        public final LocalDateTime getEndDateTime() {
            return this.endDateTime;
        }

        @NotNull
        public final String getExperienceId() {
            return FdsGetAvailableFacilitiesUseCaseKt.toExperienceId(this.dbId);
        }

        @NotNull
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        public int hashCode() {
            return (((this.dbId.hashCode() * 31) + this.startDateTime.hashCode()) * 31) + this.endDateTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "DasFacility(dbId=" + this.dbId + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ")";
        }
    }

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.api.usecases.FdsGetAvailableFacilitiesUseCase$invoke$1, reason: invalid class name */
    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.das.api.usecases.FdsGetAvailableFacilitiesUseCase", f = "FdsGetAvailableFacilitiesUseCase.kt", i = {ImageMetadata.COLOR_CORRECTION_MODE, ImageMetadata.COLOR_CORRECTION_MODE, ImageMetadata.COLOR_CORRECTION_MODE, ImageMetadata.COLOR_CORRECTION_MODE, ImageMetadata.COLOR_CORRECTION_MODE, ImageMetadata.COLOR_CORRECTION_MODE, ImageMetadata.COLOR_CORRECTION_MODE, ImageMetadata.COLOR_CORRECTION_MODE, ImageMetadata.COLOR_CORRECTION_MODE, ImageMetadata.COLOR_CORRECTION_TRANSFORM, ImageMetadata.COLOR_CORRECTION_TRANSFORM, ImageMetadata.COLOR_CORRECTION_TRANSFORM, ImageMetadata.COLOR_CORRECTION_TRANSFORM, ImageMetadata.COLOR_CORRECTION_TRANSFORM, ImageMetadata.COLOR_CORRECTION_TRANSFORM, ImageMetadata.COLOR_CORRECTION_TRANSFORM, ImageMetadata.COLOR_CORRECTION_TRANSFORM, ImageMetadata.COLOR_CORRECTION_TRANSFORM, ImageMetadata.COLOR_CORRECTION_TRANSFORM, ImageMetadata.COLOR_CORRECTION_TRANSFORM, ImageMetadata.COLOR_CORRECTION_TRANSFORM, ImageMetadata.COLOR_CORRECTION_TRANSFORM, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS}, l = {60, 70, 72}, m = "invoke", n = {"facilityId", "withAssetType", "parkId", "screenContentResult", "errorBodyScreenContent", "localizedErrorBody", "crashHelper$iv", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-FdsGetAvailableFacilitiesUseCase$invoke$useCaseResult$1", "facilityId", "withAssetType", "parkId", "screenContentResult", "errorBodyScreenContent", "localizedErrorBody", "crashHelper$iv", "eligibilityResult", "experienceId", "eligibility", "plainParkId", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-FdsGetAvailableFacilitiesUseCase$invoke$useCaseResult$1", "facilityId", "withAssetType", "parkId", "screenContentResult", "errorBodyScreenContent", "localizedErrorBody", "crashHelper$iv", "eligibilityResult", "experienceId", "eligibility", "plainParkId", "$i$f$runCatchingWith", "$i$a$-runCatchingWith-FdsGetAvailableFacilitiesUseCase$invoke$useCaseResult$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1"}, v = ImageMetadata.COLOR_CORRECTION_TRANSFORM)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FdsGetAvailableFacilitiesUseCase.this.invoke(null, null, null, this);
        }
    }

    @Inject
    public FdsGetAvailableFacilitiesUseCase(@NotNull Context context, @NotNull o oVar, @NotNull FdsExperienceAvailabilityRepository fdsExperienceAvailabilityRepository, @NotNull FdsFinderScreenContentRepository fdsFinderScreenContentRepository, @NotNull DasUserEligibilityRepository dasUserEligibilityRepository, @NotNull DasSingleExperienceAvailabilityRepository dasSingleExperienceAvailabilityRepository, @NotNull DasDisplayDateTimeFormatter dasDisplayDateTimeFormatter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(fdsExperienceAvailabilityRepository, "availabilityRepository");
        Intrinsics.checkNotNullParameter(fdsFinderScreenContentRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(dasUserEligibilityRepository, "eligibilityRepository");
        Intrinsics.checkNotNullParameter(dasSingleExperienceAvailabilityRepository, "singleExperienceAvailabilityRepository");
        Intrinsics.checkNotNullParameter(dasDisplayDateTimeFormatter, "dateTimeFormatter");
        this.context = context;
        this.crashHelper = oVar;
        this.availabilityRepository = fdsExperienceAvailabilityRepository;
        this.screenContentRepository = fdsFinderScreenContentRepository;
        this.eligibilityRepository = dasUserEligibilityRepository;
        this.singleExperienceAvailabilityRepository = dasSingleExperienceAvailabilityRepository;
        this.dateTimeFormatter = dasDisplayDateTimeFormatter;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final DasResult<DasContent, DasContentError> getContentResult(DasFacility selectedFacility, DasContentType withAssetType, Result<FdsFinderScreenContent> screenContentResult, String requestedFacilityDbId) throws NoWhenBranchMatchedException {
        if (!(screenContentResult instanceof Result.Success)) {
            if (screenContentResult instanceof Result.Failure) {
                return new DasResult.Failure(new DasContentError.UnknownError(((Result.Failure) screenContentResult).getException()));
            }
            throw new NoWhenBranchMatchedException();
        }
        int i = WhenMappings.$EnumSwitchMapping$0[withAssetType.ordinal()];
        if (i == 1) {
            return null;
        }
        if (i != 2) {
            if (i == 3) {
                return new DasResult.Success(new DasContent.FacilityList("disabilityAccessService", MapsKt.emptyMap()));
            }
            throw new NoWhenBranchMatchedException();
        }
        if (selectedFacility == null) {
            return new DasResult.Failure(new DasContentError.UnknownError(new IllegalStateException("No Selected Facility Found for Facility Details")));
        }
        FdsFinderScreenContent fdsFinderScreenContent = (FdsFinderScreenContent) ((Result.Success) screenContentResult).getData();
        LocalDateTime startDateTime = selectedFacility.getStartDateTime();
        String time = this.dateTimeFormatter.formatTime(startDateTime);
        String string = o0.a(this.context, w.FDS_SELECTION.getLink()).buildUpon().appendQueryParameter("facilityId", requestedFacilityDbId == null ? selectedFacility.getDbId() : requestedFacilityDbId).appendQueryParameter("returnDateTime", startDateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(string).k();
        String icon = fdsFinderScreenContent.getIcon();
        String strReplace$default = StringsKt.replace$default(fdsFinderScreenContent.getTitle().getText(), DasContent.FacilityDetails.RETURN_TIME, time, false, 4, (Object) null);
        boolean titleBold = fdsFinderScreenContent.getTitleBold();
        String strReplace$default2 = StringsKt.replace$default(fdsFinderScreenContent.getTitle().getAccessibilityText(), DasContent.FacilityDetails.RETURN_TIME, time, false, 4, (Object) null);
        String text = fdsFinderScreenContent.getSubtitle().getText();
        boolean subtitleBold = fdsFinderScreenContent.getSubtitleBold();
        String accessibilityText = fdsFinderScreenContent.getSubtitle().getAccessibilityText();
        Intrinsics.checkNotNull(deepLinkNavigationEntryK);
        return new DasResult.Success(new DasContent.FacilityDetails(icon, strReplace$default, titleBold, strReplace$default2, text, subtitleBold, accessibilityText, deepLinkNavigationEntryK, "disabilityAccessService", MapsKt.emptyMap()));
    }

    public static /* synthetic */ Object invoke$default(FdsGetAvailableFacilitiesUseCase fdsGetAvailableFacilitiesUseCase, String str, DasContentType dasContentType, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            dasContentType = DasContentType.NO_CONTENT;
        }
        return fdsGetAvailableFacilitiesUseCase.invoke(str, dasContentType, str2, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:103:0x02ce A[Catch: Exception -> 0x0060, LOOP:2: B:101:0x02c8->B:103:0x02ce, LOOP_END, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02eb A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0307 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x031e A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0322 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x032d A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x033f A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0350 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0376  */
    /* JADX WARN: Code duplicated, block: B:136:0x037f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0383  */
    /* JADX WARN: Code duplicated, block: B:140:0x0394  */
    /* JADX WARN: Code duplicated, block: B:150:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x0300 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[LOOP:3: B:105:0x02e5->B:155:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x01da A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01ec A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01f0 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01fc A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0202 A[Catch: Exception -> 0x0148, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x0148, blocks: (B:46:0x013e, B:48:0x0144, B:53:0x014d, B:56:0x015a, B:60:0x0164, B:63:0x016c, B:65:0x0188, B:70:0x0195, B:82:0x0202, B:126:0x0356), top: B:145:0x013e }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0240  */
    /* JADX WARN: Code duplicated, block: B:89:0x024c A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0269 A[Catch: Exception -> 0x0060, LOOP:0: B:90:0x0263->B:92:0x0269, LOOP_END, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x02a6 A[Catch: Exception -> 0x0060, TryCatch #0 {Exception -> 0x0060, blocks: (B:14:0x005b, B:86:0x0245, B:87:0x0248, B:89:0x024c, B:90:0x0263, B:92:0x0269, B:93:0x029c, B:94:0x02a0, B:96:0x02a6, B:100:0x02b9, B:101:0x02c8, B:103:0x02ce, B:104:0x02e1, B:105:0x02e5, B:107:0x02eb, B:111:0x0303, B:113:0x0307, B:117:0x030f, B:128:0x0361, B:118:0x031e, B:120:0x0322, B:122:0x032d, B:123:0x033f, B:124:0x0350, B:125:0x0355, B:21:0x0097, B:74:0x01d4, B:76:0x01da, B:77:0x01ec, B:79:0x01f0, B:80:0x01fc, B:81:0x0201), top: B:142:0x0027 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x0269, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Nullable
    public final Object invoke(@Nullable String str, @NotNull DasContentType dasContentType, @Nullable String str2, @NotNull Continuation<? super DasResult<DasAvailabilityResponse, DasError>> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        Result.Success failure;
        DasLocalizedErrorBody dasLocalizedErrorBody;
        FdsFinderErrorScreenContent defaultErrorMessage;
        String str3;
        DasContentType dasContentType2;
        String str4;
        DasLocalizedErrorBody dasLocalizedErrorBody2;
        o oVar;
        FdsFinderErrorScreenContent fdsFinderErrorScreenContent;
        int i;
        Result result;
        int i2;
        FdsFinderScreenContent fdsFinderScreenContent;
        Object failure2;
        DasLocalizedErrorBody dasLocalizedErrorBody3;
        String str5;
        String str6;
        String str7;
        Result result2;
        DasLocalizedErrorBody dasLocalizedErrorBody4;
        String str8;
        DasContentType dasContentType3;
        DasLocalizedErrorBody dasLocalizedErrorBody5;
        Result.Success success;
        Result failure3;
        DasLocalizedErrorBody dasLocalizedErrorBody6;
        j0 exception;
        ArrayList arrayList;
        Iterator it;
        Object next;
        List arrayList2;
        Iterator it2;
        Iterator it3;
        Object obj;
        DasFacilityResponse dasFacilityResponse;
        List listListOf;
        Object next2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object allAvailability = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        o oVar2 = anonymousClass1.label;
        ?? r5 = 3;
        try {
            try {
                if (oVar2 == 0) {
                    ResultKt.throwOnFailure(allAvailability);
                    Result screenContent = this.screenContentRepository.getScreenContent();
                    Result.Success success2 = screenContent instanceof Result.Success ? (Result.Success) screenContent : null;
                    if (success2 == null || (fdsFinderScreenContent = (FdsFinderScreenContent) success2.getData()) == null || (defaultErrorMessage = fdsFinderScreenContent.getError()) == null) {
                        defaultErrorMessage = FdsFinderErrorScreenContent.Companion.getDefaultErrorMessage();
                    }
                    FdsFinderErrorScreenContent fdsFinderErrorScreenContent2 = defaultErrorMessage;
                    DasLocalizedErrorBody dasLocalizedErrorBody7 = new DasLocalizedErrorBody(fdsFinderErrorScreenContent2.getPrimaryMessage(), fdsFinderErrorScreenContent2.getSecondaryMessage());
                    o oVar3 = this.crashHelper;
                    try {
                        DasUserEligibilityRepository dasUserEligibilityRepository = this.eligibilityRepository;
                        str3 = str;
                        anonymousClass1.L$0 = str3;
                        dasContentType2 = dasContentType;
                        anonymousClass1.L$1 = dasContentType2;
                        str4 = str2;
                        anonymousClass1.L$2 = str4;
                        anonymousClass1.L$3 = screenContent;
                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(fdsFinderErrorScreenContent2);
                        anonymousClass1.L$5 = dasLocalizedErrorBody7;
                        anonymousClass1.L$6 = oVar3;
                        anonymousClass1.I$0 = 0;
                        anonymousClass1.I$1 = 0;
                        anonymousClass1.label = 1;
                        Object userEligibility = dasUserEligibilityRepository.getUserEligibility(anonymousClass1);
                        if (userEligibility != coroutine_suspended) {
                            dasLocalizedErrorBody2 = dasLocalizedErrorBody7;
                            oVar = oVar3;
                            fdsFinderErrorScreenContent = fdsFinderErrorScreenContent2;
                            i = 0;
                            result = screenContent;
                            allAvailability = userEligibility;
                            i2 = 0;
                        }
                        return coroutine_suspended;
                    } catch (Exception e) {
                        e = e;
                        r5 = dasLocalizedErrorBody7;
                        oVar2 = oVar3;
                        oVar2.recordHandledException(e);
                        failure = new Result.Failure(e);
                        dasLocalizedErrorBody = r5;
                    }
                } else {
                    if (oVar2 != 1) {
                        if (oVar2 != 2) {
                            if (oVar2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str7 = (String) anonymousClass1.L$8;
                            DasLocalizedErrorBody dasLocalizedErrorBody8 = (DasLocalizedErrorBody) anonymousClass1.L$5;
                            result2 = (Result) anonymousClass1.L$3;
                            dasContentType3 = (DasContentType) anonymousClass1.L$1;
                            str8 = (String) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(allAvailability);
                            dasLocalizedErrorBody4 = dasLocalizedErrorBody8;
                            failure3 = (Result) allAvailability;
                            dasLocalizedErrorBody6 = dasLocalizedErrorBody4;
                            if (failure3 instanceof Result.Success) {
                                Iterable<DasExperienceAvailabilityResponse> iterable = (Iterable) ((Result.Success) failure3).getData();
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                                for (DasExperienceAvailabilityResponse dasExperienceAvailabilityResponse : iterable) {
                                    arrayList.add(new DasFacility(dasExperienceAvailabilityResponse.getFacilityId() + ";entityType=" + dasExperienceAvailabilityResponse.getType(), dasExperienceAvailabilityResponse.getNextAvailableStartDateTime(), dasExperienceAvailabilityResponse.getNextAvailableEndDateTime()));
                                }
                                it = arrayList.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                } while (!Intrinsics.areEqual(((DasFacility) next).getExperienceId(), str7));
                                DasFacility dasFacility = (DasFacility) next;
                                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                                it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(new DasFacilityResponse(((DasFacility) it2.next()).getDbId()));
                                }
                                it3 = arrayList2.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj = null;
                                        break;
                                    }
                                    next2 = it3.next();
                                    if (Intrinsics.areEqual(FdsGetAvailableFacilitiesUseCaseKt.toExperienceId(((DasFacilityResponse) next2).getDbId()), str7)) {
                                        obj = next2;
                                        break;
                                    }
                                }
                                dasFacilityResponse = (DasFacilityResponse) obj;
                                if (dasFacilityResponse != null && (listListOf = CollectionsKt.listOf(dasFacilityResponse)) != null) {
                                    arrayList2 = listListOf;
                                }
                                failure2 = new DasResult.Success(new DasAvailabilityResponse(arrayList2, getContentResult(dasFacility, dasContentType3, result2, str8)));
                                dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                            } else {
                                if (failure3 instanceof Result.Failure) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                exception = ((Result.Failure) failure3).getException();
                                if (exception instanceof j0) {
                                    failure2 = new DasResult.Failure(new DasError.ServiceError(dasLocalizedErrorBody6, exception.getStatusCode()));
                                    dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                                } else {
                                    failure2 = new DasResult.Failure(new DasError.UnknownError(dasLocalizedErrorBody6, ((Result.Failure) failure3).getException()));
                                    dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                                }
                            }
                            failure = new Result.Success(failure2);
                            dasLocalizedErrorBody = dasLocalizedErrorBody3;
                            if (failure instanceof Result.Success) {
                                return (DasResult) failure.getData();
                            }
                            if (failure instanceof Result.Failure) {
                                return new DasResult.Failure(new DasError.UnknownError(dasLocalizedErrorBody, ((Result.Failure) failure).getException()));
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        str7 = (String) anonymousClass1.L$8;
                        DasLocalizedErrorBody dasLocalizedErrorBody9 = (DasLocalizedErrorBody) anonymousClass1.L$5;
                        result2 = (Result) anonymousClass1.L$3;
                        dasContentType3 = (DasContentType) anonymousClass1.L$1;
                        str8 = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(allAvailability);
                        dasLocalizedErrorBody5 = dasLocalizedErrorBody9;
                        success = (Result) allAvailability;
                        if (success instanceof Result.Success) {
                            failure3 = new Result.Success(CollectionsKt.listOf((DasExperienceAvailabilityResponse) success.getData()));
                            dasLocalizedErrorBody6 = dasLocalizedErrorBody5;
                        } else {
                            if (success instanceof Result.Failure) {
                                throw new NoWhenBranchMatchedException();
                            }
                            failure3 = new Result.Failure(((Result.Failure) success).getException());
                            dasLocalizedErrorBody6 = dasLocalizedErrorBody5;
                        }
                        if (failure3 instanceof Result.Success) {
                            Iterable<DasExperienceAvailabilityResponse> iterable2 = (Iterable) ((Result.Success) failure3).getData();
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
                            while (r1.hasNext()) {
                                arrayList.add(new DasFacility(dasExperienceAvailabilityResponse.getFacilityId() + ";entityType=" + dasExperienceAvailabilityResponse.getType(), dasExperienceAvailabilityResponse.getNextAvailableStartDateTime(), dasExperienceAvailabilityResponse.getNextAvailableEndDateTime()));
                            }
                            it = arrayList.iterator();
                            do {
                                if (it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!Intrinsics.areEqual(((DasFacility) next).getExperienceId(), str7));
                            DasFacility dasFacility2 = (DasFacility) next;
                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                            it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(new DasFacilityResponse(((DasFacility) it2.next()).getDbId()));
                            }
                            it3 = arrayList2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                next2 = it3.next();
                                if (Intrinsics.areEqual(FdsGetAvailableFacilitiesUseCaseKt.toExperienceId(((DasFacilityResponse) next2).getDbId()), str7)) {
                                    obj = next2;
                                    break;
                                }
                            }
                            dasFacilityResponse = (DasFacilityResponse) obj;
                            if (dasFacilityResponse != null) {
                                arrayList2 = listListOf;
                            }
                            failure2 = new DasResult.Success(new DasAvailabilityResponse(arrayList2, getContentResult(dasFacility2, dasContentType3, result2, str8)));
                            dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                        } else {
                            if (failure3 instanceof Result.Failure) {
                                throw new NoWhenBranchMatchedException();
                            }
                            exception = ((Result.Failure) failure3).getException();
                            if (exception instanceof j0) {
                                failure2 = new DasResult.Failure(new DasError.ServiceError(dasLocalizedErrorBody6, exception.getStatusCode()));
                                dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                            } else {
                                failure2 = new DasResult.Failure(new DasError.UnknownError(dasLocalizedErrorBody6, ((Result.Failure) failure3).getException()));
                                dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                            }
                        }
                        failure = new Result.Success(failure2);
                        dasLocalizedErrorBody = dasLocalizedErrorBody3;
                        if (failure instanceof Result.Success) {
                            return (DasResult) failure.getData();
                        }
                        if (failure instanceof Result.Failure) {
                            return new DasResult.Failure(new DasError.UnknownError(dasLocalizedErrorBody, ((Result.Failure) failure).getException()));
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    int i4 = anonymousClass1.I$1;
                    int i5 = anonymousClass1.I$0;
                    o oVar4 = (o) anonymousClass1.L$6;
                    dasLocalizedErrorBody2 = (DasLocalizedErrorBody) anonymousClass1.L$5;
                    FdsFinderErrorScreenContent fdsFinderErrorScreenContent3 = (FdsFinderErrorScreenContent) anonymousClass1.L$4;
                    Result result3 = (Result) anonymousClass1.L$3;
                    String str9 = (String) anonymousClass1.L$2;
                    DasContentType dasContentType4 = (DasContentType) anonymousClass1.L$1;
                    String str10 = (String) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(allAvailability);
                        str4 = str9;
                        dasContentType2 = dasContentType4;
                        fdsFinderErrorScreenContent = fdsFinderErrorScreenContent3;
                        i = i5;
                        i2 = i4;
                        oVar = oVar4;
                        result = result3;
                        str3 = str10;
                    } catch (Exception e2) {
                        e = e2;
                        oVar2 = oVar4;
                        r5 = dasLocalizedErrorBody2;
                        oVar2.recordHandledException(e);
                        failure = new Result.Failure(e);
                        dasLocalizedErrorBody = r5;
                        if (failure instanceof Result.Success) {
                            return (DasResult) failure.getData();
                        }
                        if (failure instanceof Result.Failure) {
                            return new DasResult.Failure(new DasError.UnknownError(dasLocalizedErrorBody, ((Result.Failure) failure).getException()));
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                }
                Result.Success success3 = (Result) allAvailability;
                Result.Success success4 = success3 instanceof Result.Success ? success3 : null;
                FdsUserEligibilityResponse fdsUserEligibilityResponse = success4 != null ? (FdsUserEligibilityResponse) success4.getData() : null;
                if (fdsUserEligibilityResponse != null && fdsUserEligibilityResponse.getEligible()) {
                    String experienceId = str3 != null ? FdsGetAvailableFacilitiesUseCaseKt.toExperienceId(str3) : null;
                    if (str4 != null) {
                        str5 = experienceId;
                        List listSplit$default = StringsKt.split$default(str4, new String[]{";"}, false, 0, 6, (Object) null);
                        str6 = listSplit$default != null ? (String) CollectionsKt.firstOrNull(listSplit$default) : null;
                        if (str5 != null || str6 == null) {
                            FdsExperienceAvailabilityRepository fdsExperienceAvailabilityRepository = this.availabilityRepository;
                            String parkId = fdsUserEligibilityResponse.getParkId();
                            anonymousClass1.L$0 = str3;
                            anonymousClass1.L$1 = dasContentType2;
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                            anonymousClass1.L$3 = result;
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(fdsFinderErrorScreenContent);
                            anonymousClass1.L$5 = dasLocalizedErrorBody2;
                            anonymousClass1.L$6 = oVar;
                            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(success3);
                            anonymousClass1.L$8 = str5;
                            anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(fdsUserEligibilityResponse);
                            anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(str6);
                            anonymousClass1.I$0 = i;
                            anonymousClass1.I$1 = i2;
                            anonymousClass1.label = 3;
                            allAvailability = fdsExperienceAvailabilityRepository.getAllAvailability(parkId, anonymousClass1);
                            if (allAvailability != coroutine_suspended) {
                                str7 = str5;
                                result2 = result;
                                dasLocalizedErrorBody4 = dasLocalizedErrorBody2;
                                str8 = str3;
                                dasContentType3 = dasContentType2;
                                failure3 = (Result) allAvailability;
                                dasLocalizedErrorBody6 = dasLocalizedErrorBody4;
                                if (failure3 instanceof Result.Success) {
                                    Iterable<DasExperienceAvailabilityResponse> iterable3 = (Iterable) ((Result.Success) failure3).getData();
                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable3, 10));
                                    while (r1.hasNext()) {
                                        arrayList.add(new DasFacility(dasExperienceAvailabilityResponse.getFacilityId() + ";entityType=" + dasExperienceAvailabilityResponse.getType(), dasExperienceAvailabilityResponse.getNextAvailableStartDateTime(), dasExperienceAvailabilityResponse.getNextAvailableEndDateTime()));
                                    }
                                    it = arrayList.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                    } while (!Intrinsics.areEqual(((DasFacility) next).getExperienceId(), str7));
                                    DasFacility dasFacility3 = (DasFacility) next;
                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                                    it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(new DasFacilityResponse(((DasFacility) it2.next()).getDbId()));
                                    }
                                    it3 = arrayList2.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        next2 = it3.next();
                                        if (Intrinsics.areEqual(FdsGetAvailableFacilitiesUseCaseKt.toExperienceId(((DasFacilityResponse) next2).getDbId()), str7)) {
                                            obj = next2;
                                            break;
                                        }
                                    }
                                    dasFacilityResponse = (DasFacilityResponse) obj;
                                    if (dasFacilityResponse != null) {
                                        arrayList2 = listListOf;
                                    }
                                    failure2 = new DasResult.Success(new DasAvailabilityResponse(arrayList2, getContentResult(dasFacility3, dasContentType3, result2, str8)));
                                    dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                                } else {
                                    if (failure3 instanceof Result.Failure) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    exception = ((Result.Failure) failure3).getException();
                                    if (exception instanceof j0) {
                                        failure2 = new DasResult.Failure(new DasError.ServiceError(dasLocalizedErrorBody6, exception.getStatusCode()));
                                        dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                                    } else {
                                        failure2 = new DasResult.Failure(new DasError.UnknownError(dasLocalizedErrorBody6, ((Result.Failure) failure3).getException()));
                                        dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                                    }
                                }
                            }
                        } else {
                            DasSingleExperienceAvailabilityRepository dasSingleExperienceAvailabilityRepository = this.singleExperienceAvailabilityRepository;
                            anonymousClass1.L$0 = str3;
                            anonymousClass1.L$1 = dasContentType2;
                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                            anonymousClass1.L$3 = result;
                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(fdsFinderErrorScreenContent);
                            anonymousClass1.L$5 = dasLocalizedErrorBody2;
                            anonymousClass1.L$6 = oVar;
                            anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(success3);
                            anonymousClass1.L$8 = str5;
                            anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(fdsUserEligibilityResponse);
                            anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(str6);
                            anonymousClass1.I$0 = i;
                            anonymousClass1.I$1 = i2;
                            anonymousClass1.label = 2;
                            allAvailability = dasSingleExperienceAvailabilityRepository.getSingleExperienceAvailability(str6, str5, anonymousClass1);
                            if (allAvailability != coroutine_suspended) {
                                str7 = str5;
                                result2 = result;
                                dasLocalizedErrorBody5 = dasLocalizedErrorBody2;
                                str8 = str3;
                                dasContentType3 = dasContentType2;
                                success = (Result) allAvailability;
                                if (success instanceof Result.Success) {
                                    failure3 = new Result.Success(CollectionsKt.listOf((DasExperienceAvailabilityResponse) success.getData()));
                                    dasLocalizedErrorBody6 = dasLocalizedErrorBody5;
                                } else {
                                    if (success instanceof Result.Failure) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    failure3 = new Result.Failure(((Result.Failure) success).getException());
                                    dasLocalizedErrorBody6 = dasLocalizedErrorBody5;
                                }
                                if (failure3 instanceof Result.Success) {
                                    Iterable<DasExperienceAvailabilityResponse> iterable4 = (Iterable) ((Result.Success) failure3).getData();
                                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable4, 10));
                                    while (r1.hasNext()) {
                                        arrayList.add(new DasFacility(dasExperienceAvailabilityResponse.getFacilityId() + ";entityType=" + dasExperienceAvailabilityResponse.getType(), dasExperienceAvailabilityResponse.getNextAvailableStartDateTime(), dasExperienceAvailabilityResponse.getNextAvailableEndDateTime()));
                                    }
                                    it = arrayList.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                    } while (!Intrinsics.areEqual(((DasFacility) next).getExperienceId(), str7));
                                    DasFacility dasFacility4 = (DasFacility) next;
                                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                                    it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(new DasFacilityResponse(((DasFacility) it2.next()).getDbId()));
                                    }
                                    it3 = arrayList2.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        next2 = it3.next();
                                        if (Intrinsics.areEqual(FdsGetAvailableFacilitiesUseCaseKt.toExperienceId(((DasFacilityResponse) next2).getDbId()), str7)) {
                                            obj = next2;
                                            break;
                                        }
                                    }
                                    dasFacilityResponse = (DasFacilityResponse) obj;
                                    if (dasFacilityResponse != null) {
                                        arrayList2 = listListOf;
                                    }
                                    failure2 = new DasResult.Success(new DasAvailabilityResponse(arrayList2, getContentResult(dasFacility4, dasContentType3, result2, str8)));
                                    dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                                } else {
                                    if (failure3 instanceof Result.Failure) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    exception = ((Result.Failure) failure3).getException();
                                    if (exception instanceof j0) {
                                        failure2 = new DasResult.Failure(new DasError.ServiceError(dasLocalizedErrorBody6, exception.getStatusCode()));
                                        dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                                    } else {
                                        failure2 = new DasResult.Failure(new DasError.UnknownError(dasLocalizedErrorBody6, ((Result.Failure) failure3).getException()));
                                        dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                    str5 = experienceId;
                    if (str5 != null) {
                        FdsExperienceAvailabilityRepository fdsExperienceAvailabilityRepository2 = this.availabilityRepository;
                        String parkId2 = fdsUserEligibilityResponse.getParkId();
                        anonymousClass1.L$0 = str3;
                        anonymousClass1.L$1 = dasContentType2;
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                        anonymousClass1.L$3 = result;
                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(fdsFinderErrorScreenContent);
                        anonymousClass1.L$5 = dasLocalizedErrorBody2;
                        anonymousClass1.L$6 = oVar;
                        anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(success3);
                        anonymousClass1.L$8 = str5;
                        anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(fdsUserEligibilityResponse);
                        anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(str6);
                        anonymousClass1.I$0 = i;
                        anonymousClass1.I$1 = i2;
                        anonymousClass1.label = 3;
                        allAvailability = fdsExperienceAvailabilityRepository2.getAllAvailability(parkId2, anonymousClass1);
                        if (allAvailability != coroutine_suspended) {
                            str7 = str5;
                            result2 = result;
                            dasLocalizedErrorBody4 = dasLocalizedErrorBody2;
                            str8 = str3;
                            dasContentType3 = dasContentType2;
                            failure3 = (Result) allAvailability;
                            dasLocalizedErrorBody6 = dasLocalizedErrorBody4;
                            if (failure3 instanceof Result.Success) {
                                Iterable<DasExperienceAvailabilityResponse> iterable5 = (Iterable) ((Result.Success) failure3).getData();
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable5, 10));
                                while (r1.hasNext()) {
                                    arrayList.add(new DasFacility(dasExperienceAvailabilityResponse.getFacilityId() + ";entityType=" + dasExperienceAvailabilityResponse.getType(), dasExperienceAvailabilityResponse.getNextAvailableStartDateTime(), dasExperienceAvailabilityResponse.getNextAvailableEndDateTime()));
                                }
                                it = arrayList.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                } while (!Intrinsics.areEqual(((DasFacility) next).getExperienceId(), str7));
                                DasFacility dasFacility5 = (DasFacility) next;
                                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                                it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(new DasFacilityResponse(((DasFacility) it2.next()).getDbId()));
                                }
                                it3 = arrayList2.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj = null;
                                        break;
                                    }
                                    next2 = it3.next();
                                    if (Intrinsics.areEqual(FdsGetAvailableFacilitiesUseCaseKt.toExperienceId(((DasFacilityResponse) next2).getDbId()), str7)) {
                                        obj = next2;
                                        break;
                                    }
                                }
                                dasFacilityResponse = (DasFacilityResponse) obj;
                                if (dasFacilityResponse != null) {
                                    arrayList2 = listListOf;
                                }
                                failure2 = new DasResult.Success(new DasAvailabilityResponse(arrayList2, getContentResult(dasFacility5, dasContentType3, result2, str8)));
                                dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                            } else {
                                if (failure3 instanceof Result.Failure) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                exception = ((Result.Failure) failure3).getException();
                                if (exception instanceof j0) {
                                    failure2 = new DasResult.Failure(new DasError.ServiceError(dasLocalizedErrorBody6, exception.getStatusCode()));
                                    dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                                } else {
                                    failure2 = new DasResult.Failure(new DasError.UnknownError(dasLocalizedErrorBody6, ((Result.Failure) failure3).getException()));
                                    dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                                }
                            }
                        }
                    } else {
                        FdsExperienceAvailabilityRepository fdsExperienceAvailabilityRepository3 = this.availabilityRepository;
                        String parkId3 = fdsUserEligibilityResponse.getParkId();
                        anonymousClass1.L$0 = str3;
                        anonymousClass1.L$1 = dasContentType2;
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                        anonymousClass1.L$3 = result;
                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(fdsFinderErrorScreenContent);
                        anonymousClass1.L$5 = dasLocalizedErrorBody2;
                        anonymousClass1.L$6 = oVar;
                        anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(success3);
                        anonymousClass1.L$8 = str5;
                        anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(fdsUserEligibilityResponse);
                        anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(str6);
                        anonymousClass1.I$0 = i;
                        anonymousClass1.I$1 = i2;
                        anonymousClass1.label = 3;
                        allAvailability = fdsExperienceAvailabilityRepository3.getAllAvailability(parkId3, anonymousClass1);
                        if (allAvailability != coroutine_suspended) {
                            str7 = str5;
                            result2 = result;
                            dasLocalizedErrorBody4 = dasLocalizedErrorBody2;
                            str8 = str3;
                            dasContentType3 = dasContentType2;
                            failure3 = (Result) allAvailability;
                            dasLocalizedErrorBody6 = dasLocalizedErrorBody4;
                            if (failure3 instanceof Result.Success) {
                                Iterable<DasExperienceAvailabilityResponse> iterable6 = (Iterable) ((Result.Success) failure3).getData();
                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable6, 10));
                                while (r1.hasNext()) {
                                    arrayList.add(new DasFacility(dasExperienceAvailabilityResponse.getFacilityId() + ";entityType=" + dasExperienceAvailabilityResponse.getType(), dasExperienceAvailabilityResponse.getNextAvailableStartDateTime(), dasExperienceAvailabilityResponse.getNextAvailableEndDateTime()));
                                }
                                it = arrayList.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                } while (!Intrinsics.areEqual(((DasFacility) next).getExperienceId(), str7));
                                DasFacility dasFacility6 = (DasFacility) next;
                                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                                it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(new DasFacilityResponse(((DasFacility) it2.next()).getDbId()));
                                }
                                it3 = arrayList2.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        obj = null;
                                        break;
                                    }
                                    next2 = it3.next();
                                    if (Intrinsics.areEqual(FdsGetAvailableFacilitiesUseCaseKt.toExperienceId(((DasFacilityResponse) next2).getDbId()), str7)) {
                                        obj = next2;
                                        break;
                                    }
                                }
                                dasFacilityResponse = (DasFacilityResponse) obj;
                                if (dasFacilityResponse != null) {
                                    arrayList2 = listListOf;
                                }
                                failure2 = new DasResult.Success(new DasAvailabilityResponse(arrayList2, getContentResult(dasFacility6, dasContentType3, result2, str8)));
                                dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                            } else {
                                if (failure3 instanceof Result.Failure) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                exception = ((Result.Failure) failure3).getException();
                                if (exception instanceof j0) {
                                    failure2 = new DasResult.Failure(new DasError.ServiceError(dasLocalizedErrorBody6, exception.getStatusCode()));
                                    dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                                } else {
                                    failure2 = new DasResult.Failure(new DasError.UnknownError(dasLocalizedErrorBody6, ((Result.Failure) failure3).getException()));
                                    dasLocalizedErrorBody3 = dasLocalizedErrorBody6;
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                failure2 = new DasResult.Failure(new DasError.NotEligible(dasLocalizedErrorBody2));
                dasLocalizedErrorBody3 = dasLocalizedErrorBody2;
                failure = new Result.Success(failure2);
                dasLocalizedErrorBody = dasLocalizedErrorBody3;
            } catch (Exception e3) {
                e = e3;
                oVar2 = oVar;
                r5 = dasLocalizedErrorBody2;
                oVar2.recordHandledException(e);
                failure = new Result.Failure(e);
                dasLocalizedErrorBody = r5;
            }
        } catch (Exception e4) {
            e = e4;
        }
        if (failure instanceof Result.Success) {
            return (DasResult) failure.getData();
        }
        if (failure instanceof Result.Failure) {
            return new DasResult.Failure(new DasError.UnknownError(dasLocalizedErrorBody, ((Result.Failure) failure).getException()));
        }
        throw new NoWhenBranchMatchedException();
    }
}
