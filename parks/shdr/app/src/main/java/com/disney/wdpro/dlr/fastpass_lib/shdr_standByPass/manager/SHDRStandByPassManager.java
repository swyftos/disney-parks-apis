package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager;

import android.app.Application;
import androidx.media3.extractor.ts.TsExtractor;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassFeatureToggle;
import com.disney.wdpro.dlr.fastpass_lib.common.service.DLRFastPassApiClient;
import com.disney.wdpro.facility.business.DSPScheduleApiClient;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.DSPSchedule;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.OperationSchedule;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.fastpassui.business.tranformer.ExperienceTransformer;
import com.disney.wdpro.guestphotolib.model.GuestImageModel;
import com.disney.wdpro.guestphotolib.model.GuestPhotoEnvironment;
import com.disney.wdpro.guestphotolib.services.GuestPhotoApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 G2\u00020\u0001:\u0001GBa\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020 H\u0086@¢\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u001c\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0'H\u0086@¢\u0006\u0002\u0010(J$\u0010)\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001d0'2\u0006\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010,J4\u0010-\u001a\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001d0'2\u0006\u0010.\u001a\u00020%2\u0006\u0010/\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u00100J\u0010\u00101\u001a\u0004\u0018\u000102H\u0086@¢\u0006\u0002\u0010!J\u0016\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ(\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u000208072\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u001d0'H\u0086@¢\u0006\u0002\u0010(J\u0018\u0010:\u001a\u0004\u0018\u00010\u001d2\u0006\u0010;\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u0016\u0010<\u001a\u0002082\u0006\u0010#\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u001c\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001d0'2\u0006\u0010;\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ&\u0010>\u001a\u00020?2\u0006\u00105\u001a\u00020\u001d2\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010'H\u0086@¢\u0006\u0002\u0010AJ\u0016\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u0018\u0010E\u001a\u0004\u0018\u0001082\u0006\u0010F\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/manager/SHDRStandByPassManager;", "", "context", "Landroid/app/Application;", "standByPassApiClient", "Lcom/disney/wdpro/dlr/fastpass_lib/common/service/DLRFastPassApiClient;", "guestPhotoApiClient", "Lcom/disney/wdpro/guestphotolib/services/GuestPhotoApiClient;", "guestPhotoEnvironment", "Lcom/disney/wdpro/guestphotolib/model/GuestPhotoEnvironment;", "dlrFeatureToggle", "Lcom/disney/wdpro/dlr/fastpass_lib/common/model/DLRFastPassFeatureToggle;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "time", "Lcom/disney/wdpro/commons/Time;", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "dspScheduleApiClient", "Lcom/disney/wdpro/facility/business/DSPScheduleApiClient;", "<init>", "(Landroid/app/Application;Lcom/disney/wdpro/dlr/fastpass_lib/common/service/DLRFastPassApiClient;Lcom/disney/wdpro/guestphotolib/services/GuestPhotoApiClient;Lcom/disney/wdpro/guestphotolib/model/GuestPhotoEnvironment;Lcom/disney/wdpro/dlr/fastpass_lib/common/model/DLRFastPassFeatureToggle;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/facility/dao/FacilityDAO;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;Lcom/disney/wdpro/facility/business/DSPScheduleApiClient;)V", "createParty", "Lcom/disney/wdpro/dlr/fastpass_lib/choose_party/model/DLRFastPassAllPartyMembers;", HybridConstant.SBP_CATEGORY_CODE, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanPartyCache", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuestImage", "id", "getEligibleDate", "Ljava/util/Date;", "xids", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOffers", "Lcom/disney/wdpro/dlr/fastpass_lib/common/model/DLRFastPassTimeAndExperienceOffersWithConflicts;", "guestXids", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshExperienceOffer", "startDate", "experienceId", "(Ljava/util/List;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDSPSchedule", "Lcom/disney/wdpro/facility/model/DSPSchedule;", "lockOffer", "Lcom/disney/wdpro/fastpassui/model/LockOffer;", "offerId", "getFacilityMapByIds", "", "Lcom/disney/wdpro/facility/model/Facility;", "ids", "getAttractionPermitHeight", "facilityId", "getFacilityById", "getTagsById", "bookOffer", "Lcom/disney/wdpro/dlr/fastpass_lib/review_and_confirm/model/DLRFastPassBookStatus;", "guestsToExclude", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFinderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "facilityDbId", "getDPAFacilityByDSPId", "dspRawId", "Companion", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRStandByPassManager {
    public static final String parkId = "shdr";
    private final AuthenticationManager authenticationManager;
    private final Application context;
    private final DLRFastPassFeatureToggle dlrFeatureToggle;
    private final DSPScheduleApiClient dspScheduleApiClient;
    private final FacilityDAO facilityDAO;
    private final FacilityLocationRule facilityLocationRule;
    private final FacilityUIManager facilityUIManager;
    private final GuestPhotoApiClient guestPhotoApiClient;
    private final GuestPhotoEnvironment guestPhotoEnvironment;
    private final DLRFastPassApiClient standByPassApiClient;
    private final Time time;

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$bookOffer$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager", f = "SHDRStandByPassManager.kt", l = {166}, m = "bookOffer")
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SHDRStandByPassManager.this.bookOffer(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$bookOffer$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/dlr/fastpass_lib/review_and_confirm/model/DLRFastPassBookStatus;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$bookOffer$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $guestsToExclude;
        final /* synthetic */ String $offerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, List<String> list, Continuation continuation) {
            super(2, continuation);
            this.$offerId = str;
            this.$guestsToExclude = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new AnonymousClass2(this.$offerId, this.$guestsToExclude, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SHDRStandByPassManager.this.standByPassApiClient.getDlrBookStatus(this.$offerId, SHDRStandByPassManager.this.authenticationManager.getUserSwid(), this.$guestsToExclude);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$cleanPartyCache$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$cleanPartyCache$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class C03112 extends SuspendLambda implements Function2 {
        int label;

        C03112(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03112(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03112) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SHDRStandByPassManager.this.standByPassApiClient.cleanPartyCache();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$createParty$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager", f = "SHDRStandByPassManager.kt", l = {46}, m = "createParty")
    static final class C03121 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03121(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SHDRStandByPassManager.this.createParty(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$createParty$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/dlr/fastpass_lib/choose_party/model/DLRFastPassAllPartyMembers;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$createParty$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class C03132 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $categoryCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03132(String str, Continuation continuation) {
            super(2, continuation);
            this.$categoryCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03132(this.$categoryCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03132) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SHDRStandByPassManager.this.standByPassApiClient.getDlrParty(SHDRStandByPassManager.this.authenticationManager.getUserSwid(), SHDRStandByPassManager.this.dlrFeatureToggle.getParksList(), this.$categoryCode);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getAttractionPermitHeight$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getAttractionPermitHeight$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class C03142 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03142(String str, Continuation continuation) {
            super(2, continuation);
            this.$facilityId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03142(this.$facilityId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03142) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object next;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<FacilityFacet> listFindFacetsByFacilityId = SHDRStandByPassManager.this.facilityDAO.findFacetsByFacilityId(this.$facilityId);
            Intrinsics.checkNotNull(listFindFacetsByFacilityId);
            Iterator<T> it = listFindFacetsByFacilityId.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((FacilityFacet) next).getCategory(), UIProperty.height));
            FacilityFacet facilityFacet = (FacilityFacet) next;
            if (facilityFacet != null) {
                return facilityFacet.getValue();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getDPAFacilityByDSPId$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/facility/model/Facility;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getDPAFacilityByDSPId$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class C03152 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $dspRawId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03152(String str, Continuation continuation) {
            super(2, continuation);
            this.$dspRawId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03152(this.$dspRawId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03152) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object next;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<OperationSchedule> operationSchedules = ((DSPSchedule) SharedPreferenceUtility.getObject(SHDRStandByPassManager.this.context, DSPSchedule.class.getSimpleName(), null, DSPSchedule.class)).getOperationSchedules();
            Intrinsics.checkNotNull(operationSchedules);
            String str = this.$dspRawId;
            Iterator<T> it = operationSchedules.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((OperationSchedule) next).getFacilityId(), str));
            OperationSchedule operationSchedule = (OperationSchedule) next;
            if (operationSchedule == null) {
                return null;
            }
            return SHDRStandByPassManager.this.facilityDAO.findWithId(ExperienceTransformer.createDbId(operationSchedule.getMappingId(), operationSchedule.getFacilityType()));
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getDSPSchedule$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/facility/model/DSPSchedule;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getDSPSchedule$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class C03162 extends SuspendLambda implements Function2 {
        int label;

        C03162(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03162(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03162) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                DSPSchedule dSPSchedule = (DSPSchedule) SharedPreferenceUtility.getObject(SHDRStandByPassManager.this.context, DSPSchedule.class.getSimpleName(), null, DSPSchedule.class);
                if (dSPSchedule != null) {
                    return dSPSchedule;
                }
                DSPSchedule dSPScheduleRetrieveDSPScheduleForParkID = SHDRStandByPassManager.this.dspScheduleApiClient.retrieveDSPScheduleForParkID();
                Intrinsics.checkNotNullExpressionValue(dSPScheduleRetrieveDSPScheduleForParkID, "retrieveDSPScheduleForParkID(...)");
                SharedPreferenceUtility.putObject(SHDRStandByPassManager.this.context, DSPSchedule.class.getSimpleName(), dSPScheduleRetrieveDSPScheduleForParkID, DSPSchedule.class);
                return dSPScheduleRetrieveDSPScheduleForParkID;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getEligibleDate$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager", f = "SHDRStandByPassManager.kt", l = {66}, m = "getEligibleDate")
    static final class C03171 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03171(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SHDRStandByPassManager.this.getEligibleDate(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getEligibleDate$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Ljava/util/Date;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getEligibleDate$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class C03182 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $xids;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03182(List<String> list, Continuation continuation) {
            super(2, continuation);
            this.$xids = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03182(this.$xids, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03182) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SHDRStandByPassManager.this.standByPassApiClient.getDlrEligibleDates(this.$xids, SHDRStandByPassManager.this.authenticationManager.getUserSwid()).getDates().get(0);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getFacilityById$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager", f = "SHDRStandByPassManager.kt", l = {147}, m = "getFacilityById")
    static final class C03191 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03191(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SHDRStandByPassManager.this.getFacilityById(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getFacilityById$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/facility/model/Facility;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getFacilityById$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class C03202 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03202(String str, Continuation continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03202(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03202) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SHDRStandByPassManager.this.facilityDAO.findWithId(this.$id);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getFacilityMapByIds$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager", f = "SHDRStandByPassManager.kt", l = {TsExtractor.TS_STREAM_TYPE_DTS_HD}, m = "getFacilityMapByIds")
    static final class C03211 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03211(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SHDRStandByPassManager.this.getFacilityMapByIds(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getFacilityMapByIds$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\u0010\u0000\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00050\u0001*\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "Lcom/disney/wdpro/facility/model/Facility;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getFacilityMapByIds$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class C03222 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $ids;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03222(List<String> list, Continuation continuation) {
            super(2, continuation);
            this.$ids = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03222(this.$ids, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03222) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SHDRStandByPassManager.this.facilityDAO.findMapWithIdList(this.$ids);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getFinderItem$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager", f = "SHDRStandByPassManager.kt", l = {172}, m = "getFinderItem")
    static final class C03231 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03231(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SHDRStandByPassManager.this.getFinderItem(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getFinderItem$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getFinderItem$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class C03242 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $facilityDbId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03242(String str, Continuation continuation) {
            super(2, continuation);
            this.$facilityDbId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03242(this.$facilityDbId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03242) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SHDRStandByPassManager.this.facilityUIManager.getFinderItem(this.$facilityDbId);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getGuestImage$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getGuestImage$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class C03252 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03252(String str, Continuation continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03252(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03252) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GuestImageModel guestImage = SHDRStandByPassManager.this.guestPhotoApiClient.getGuestImage(this.$id);
            return SHDRStandByPassManager.this.guestPhotoEnvironment.getMediaServiceUrl() + guestImage.imageUrl;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getOffers$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager", f = "SHDRStandByPassManager.kt", l = {76}, m = "getOffers")
    static final class C03261 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03261(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SHDRStandByPassManager.this.getOffers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getOffers$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/dlr/fastpass_lib/common/model/DLRFastPassTimeAndExperienceOffersWithConflicts;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getOffers$2", f = "SHDRStandByPassManager.kt", l = {EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID}, m = "invokeSuspend")
    static final class C03272 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $categoryCode;
        final /* synthetic */ List<String> $guestXids;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03272(List<String> list, String str, Continuation continuation) {
            super(2, continuation);
            this.$guestXids = list;
            this.$categoryCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03272(this.$guestXids, this.$categoryCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03272) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SHDRStandByPassManager sHDRStandByPassManager = SHDRStandByPassManager.this;
                List<String> list = this.$guestXids;
                this.label = 1;
                obj = sHDRStandByPassManager.getEligibleDate(list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return SHDRStandByPassManager.this.standByPassApiClient.getDlrExperiencesTimes(this.$guestXids, SHDRStandByPassManager.parkId, SHDRStandByPassManager.this.time.getServiceDateFormatter().format((Date) obj), null, null, SHDRStandByPassManager.this.authenticationManager.getUserSwid(), this.$categoryCode);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getTagsById$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$getTagsById$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class C03282 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03282(String str, Continuation continuation) {
            super(2, continuation);
            this.$facilityId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03282(this.$facilityId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03282) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object next;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FinderItem finderItem = SHDRStandByPassManager.this.facilityUIManager.getFinderItem(this.$facilityId);
            List<FacilityFacet> listFindFacetsByFacilityId = SHDRStandByPassManager.this.facilityDAO.findFacetsByFacilityId(this.$facilityId);
            Intrinsics.checkNotNull(listFindFacetsByFacilityId);
            Iterator<T> it = listFindFacetsByFacilityId.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((FacilityFacet) next).getCategory(), UIProperty.height));
            FacilityFacet facilityFacet = (FacilityFacet) next;
            String value = facilityFacet != null ? facilityFacet.getValue() : null;
            String locationString = SHDRStandByPassManager.this.facilityLocationRule.getLocationString(finderItem);
            return value != null ? CollectionsKt.listOf((Object[]) new String[]{locationString, value}) : CollectionsKt.listOf(locationString);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$lockOffer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager", f = "SHDRStandByPassManager.kt", l = {130}, m = "lockOffer")
    static final class C03291 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03291(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SHDRStandByPassManager.this.lockOffer(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$lockOffer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/fastpassui/model/LockOffer;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$lockOffer$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class C03302 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $offerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03302(String str, Continuation continuation) {
            super(2, continuation);
            this.$offerId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03302(this.$offerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return SHDRStandByPassManager.this.standByPassApiClient.lockOffer(this.$offerId, SHDRStandByPassManager.this.authenticationManager.getUserSwid());
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$refreshExperienceOffer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager", f = "SHDRStandByPassManager.kt", l = {95}, m = "refreshExperienceOffer")
    static final class C03311 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03311(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SHDRStandByPassManager.this.refreshExperienceOffer(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$refreshExperienceOffer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/dlr/fastpass_lib/common/model/DLRFastPassTimeAndExperienceOffersWithConflicts;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager$refreshExperienceOffer$2", f = "SHDRStandByPassManager.kt", l = {}, m = "invokeSuspend")
    static final class C03322 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $categoryCode;
        final /* synthetic */ String $experienceId;
        final /* synthetic */ List<String> $guestXids;
        final /* synthetic */ Date $startDate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03322(Date date, List<String> list, String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$startDate = date;
            this.$guestXids = list;
            this.$experienceId = str;
            this.$categoryCode = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRStandByPassManager.this.new C03322(this.$startDate, this.$guestXids, this.$experienceId, this.$categoryCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03322) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String userSwid = SHDRStandByPassManager.this.authenticationManager.getUserSwid();
            return SHDRStandByPassManager.this.standByPassApiClient.refreshAttractionOffer(this.$guestXids, SHDRStandByPassManager.parkId, SHDRStandByPassManager.this.time.getServiceDateFormatter().format(this.$startDate), this.$experienceId, userSwid, this.$categoryCode);
        }
    }

    @Inject
    public SHDRStandByPassManager(Application context, DLRFastPassApiClient standByPassApiClient, GuestPhotoApiClient guestPhotoApiClient, GuestPhotoEnvironment guestPhotoEnvironment, DLRFastPassFeatureToggle dlrFeatureToggle, AuthenticationManager authenticationManager, Time time, FacilityDAO facilityDAO, FacilityUIManager facilityUIManager, FacilityLocationRule facilityLocationRule, DSPScheduleApiClient dspScheduleApiClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(standByPassApiClient, "standByPassApiClient");
        Intrinsics.checkNotNullParameter(guestPhotoApiClient, "guestPhotoApiClient");
        Intrinsics.checkNotNullParameter(guestPhotoEnvironment, "guestPhotoEnvironment");
        Intrinsics.checkNotNullParameter(dlrFeatureToggle, "dlrFeatureToggle");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(facilityDAO, "facilityDAO");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(facilityLocationRule, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(dspScheduleApiClient, "dspScheduleApiClient");
        this.context = context;
        this.standByPassApiClient = standByPassApiClient;
        this.guestPhotoApiClient = guestPhotoApiClient;
        this.guestPhotoEnvironment = guestPhotoEnvironment;
        this.dlrFeatureToggle = dlrFeatureToggle;
        this.authenticationManager = authenticationManager;
        this.time = time;
        this.facilityDAO = facilityDAO;
        this.facilityUIManager = facilityUIManager;
        this.facilityLocationRule = facilityLocationRule;
        this.dspScheduleApiClient = dspScheduleApiClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object bookOffer(String str, List<String> list, Continuation continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, list, null);
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(io2, anonymousClass2, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    public final Object cleanPartyCache(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C03112(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object createParty(String str, Continuation continuation) {
        C03121 c03121;
        if (continuation instanceof C03121) {
            c03121 = (C03121) continuation;
            int i = c03121.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03121.label = i - Integer.MIN_VALUE;
            } else {
                c03121 = new C03121(continuation);
            }
        } else {
            c03121 = new C03121(continuation);
        }
        Object objWithContext = c03121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03121.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C03132 c03132 = new C03132(str, null);
            c03121.label = 1;
            objWithContext = BuildersKt.withContext(io2, c03132, c03121);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    public final Object getAttractionPermitHeight(String str, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C03142(str, null), continuation);
    }

    public final Object getDPAFacilityByDSPId(String str, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C03152(str, null), continuation);
    }

    public final Object getDSPSchedule(Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C03162(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getEligibleDate(List<String> list, Continuation continuation) {
        C03171 c03171;
        if (continuation instanceof C03171) {
            c03171 = (C03171) continuation;
            int i = c03171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03171.label = i - Integer.MIN_VALUE;
            } else {
                c03171 = new C03171(continuation);
            }
        } else {
            c03171 = new C03171(continuation);
        }
        Object objWithContext = c03171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03171.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C03182 c03182 = new C03182(list, null);
            c03171.label = 1;
            objWithContext = BuildersKt.withContext(io2, c03182, c03171);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getFacilityById(String str, Continuation continuation) {
        C03191 c03191;
        if (continuation instanceof C03191) {
            c03191 = (C03191) continuation;
            int i = c03191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03191.label = i - Integer.MIN_VALUE;
            } else {
                c03191 = new C03191(continuation);
            }
        } else {
            c03191 = new C03191(continuation);
        }
        Object objWithContext = c03191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03191.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C03202 c03202 = new C03202(str, null);
            c03191.label = 1;
            objWithContext = BuildersKt.withContext(io2, c03202, c03191);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getFacilityMapByIds(List<String> list, Continuation continuation) {
        C03211 c03211;
        if (continuation instanceof C03211) {
            c03211 = (C03211) continuation;
            int i = c03211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03211.label = i - Integer.MIN_VALUE;
            } else {
                c03211 = new C03211(continuation);
            }
        } else {
            c03211 = new C03211(continuation);
        }
        Object objWithContext = c03211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03211.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C03222 c03222 = new C03222(list, null);
            c03211.label = 1;
            objWithContext = BuildersKt.withContext(io2, c03222, c03211);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getFinderItem(String str, Continuation continuation) {
        C03231 c03231;
        if (continuation instanceof C03231) {
            c03231 = (C03231) continuation;
            int i = c03231.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03231.label = i - Integer.MIN_VALUE;
            } else {
                c03231 = new C03231(continuation);
            }
        } else {
            c03231 = new C03231(continuation);
        }
        Object objWithContext = c03231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03231.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C03242 c03242 = new C03242(str, null);
            c03231.label = 1;
            objWithContext = BuildersKt.withContext(io2, c03242, c03231);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    public final Object getGuestImage(String str, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C03252(str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getOffers(List<String> list, String str, Continuation continuation) {
        C03261 c03261;
        if (continuation instanceof C03261) {
            c03261 = (C03261) continuation;
            int i = c03261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03261.label = i - Integer.MIN_VALUE;
            } else {
                c03261 = new C03261(continuation);
            }
        } else {
            c03261 = new C03261(continuation);
        }
        Object objWithContext = c03261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03261.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C03272 c03272 = new C03272(list, str, null);
            c03261.label = 1;
            objWithContext = BuildersKt.withContext(io2, c03272, c03261);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    public final Object getTagsById(String str, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C03282(str, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object lockOffer(String str, Continuation continuation) throws Throwable {
        C03291 c03291;
        if (continuation instanceof C03291) {
            c03291 = (C03291) continuation;
            int i = c03291.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03291.label = i - Integer.MIN_VALUE;
            } else {
                c03291 = new C03291(continuation);
            }
        } else {
            c03291 = new C03291(continuation);
        }
        Object objWithContext = c03291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03291.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C03302 c03302 = new C03302(str, null);
            c03291.label = 1;
            objWithContext = BuildersKt.withContext(io2, c03302, c03291);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object refreshExperienceOffer(List<String> list, Date date, String str, String str2, Continuation continuation) {
        C03311 c03311;
        if (continuation instanceof C03311) {
            c03311 = (C03311) continuation;
            int i = c03311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03311.label = i - Integer.MIN_VALUE;
            } else {
                c03311 = new C03311(continuation);
            }
        } else {
            c03311 = new C03311(continuation);
        }
        Object objWithContext = c03311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03311.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C03322 c03322 = new C03322(date, list, str, str2, null);
            c03311.label = 1;
            objWithContext = BuildersKt.withContext(io2, c03322, c03311);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }
}
