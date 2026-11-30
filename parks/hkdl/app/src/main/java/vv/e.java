package vv;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.das.api.config.DasApiConfig;
import com.disney.wdpro.ma.das.api.config.DasApiConfigProviderImpl;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetail;
import com.disney.wdpro.ma.das.domain.repositories.active.DasActiveEntitlementsRepository;
import com.disney.wdpro.ma.das.domain.repositories.facility.HkdlDasFacilityLookup;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 )2\u00020\u0001:\u0001 BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0096@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010(¨\u0006*"}, d2 = {"Lvv/e;", "Ll10/a$a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/ma/das/domain/repositories/active/DasActiveEntitlementsRepository;", "activeEntitlementsRepository", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "facilityRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup;", "hkdlDasFacilityLookup", "Lvv/c;", "cardMapper", "Lqm/n;", "crashHelper", "Lcom/disney/wdpro/ma/das/api/config/DasApiConfigProviderImpl;", "dasApiConfigProvider", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/ma/das/domain/repositories/active/DasActiveEntitlementsRepository;Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup;Lvv/c;Lqm/n;Lcom/disney/wdpro/ma/das/api/config/DasApiConfigProviderImpl;)V", "", "c", "()Z", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", "entitlementDetail", "Lvv/b;", "e", "(Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "", "d", "(Lcom/disney/wdpro/ma/support/facility/model/MAFacility;)Ljava/lang/String;", "", "Ll10/a;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/ma/das/domain/repositories/active/DasActiveEntitlementsRepository;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/HkdlDasFacilityLookup;", "Lvv/c;", "Lqm/n;", "Lcom/disney/wdpro/ma/das/api/config/DasApiConfigProviderImpl;", "Companion", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHKDLDashboardDasService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLDashboardDasService.kt\ncom/disney/wdpro/hkdl/dashboard/das/HKDLDashboardDasService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,112:1\n1696#2,8:113\n1205#2,2:121\n1282#2,4:123\n*S KotlinDebug\n*F\n+ 1 HKDLDashboardDasService.kt\ncom/disney/wdpro/hkdl/dashboard/das/HKDLDashboardDasService\n*L\n57#1:113,8\n58#1:121,2\n58#1:123,4\n*E\n"})
public final class e implements l10.a.a {
    private static final a Companion = new a(null);
    private final DasActiveEntitlementsRepository activeEntitlementsRepository;
    private final AuthenticationManager authenticationManager;
    private final vv.c cardMapper;
    private final n crashHelper;
    private final DasApiConfigProviderImpl dasApiConfigProvider;
    private final MAFacilityRepository facilityRepository;
    private final HkdlDasFacilityLookup hkdlDasFacilityLookup;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lvv/e$a;", "", "<init>", "()V", "", "HKDL_DESTINATION_KEY", "Ljava/lang/String;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hkdl.dashboard.das.HKDLDashboardDasService", f = "HKDLDashboardDasService.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {51, 58}, m = "getDASCardsData", n = {"entitlements", "$this$associate$iv", "$this$associateTo$iv$iv", "destination$iv$iv", "element$iv$iv", "it", "$i$f$associate", "capacity$iv", "$i$f$associateTo", "$i$a$-associate-HKDLDashboardDasService$getDASCardsData$facilities$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$7", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    static final class b extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.a(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hkdl.dashboard.das.HKDLDashboardDasService", f = "HKDLDashboardDasService.kt", i = {0, 1, 1}, l = {68, 79}, m = "resolveFacility", n = {"entitlementDetail", "entitlementDetail", "dbId"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class c extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.e(null, this);
        }
    }

    @Inject
    public e(AuthenticationManager authenticationManager, DasActiveEntitlementsRepository dasActiveEntitlementsRepository, MAFacilityRepository mAFacilityRepository, HkdlDasFacilityLookup hkdlDasFacilityLookup, vv.c cVar, n nVar, DasApiConfigProviderImpl dasApiConfigProviderImpl) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(dasActiveEntitlementsRepository, "activeEntitlementsRepository");
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "facilityRepository");
        Intrinsics.checkNotNullParameter(hkdlDasFacilityLookup, "hkdlDasFacilityLookup");
        Intrinsics.checkNotNullParameter(cVar, "cardMapper");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(dasApiConfigProviderImpl, "dasApiConfigProvider");
        this.authenticationManager = authenticationManager;
        this.activeEntitlementsRepository = dasActiveEntitlementsRepository;
        this.facilityRepository = mAFacilityRepository;
        this.hkdlDasFacilityLookup = hkdlDasFacilityLookup;
        this.cardMapper = cVar;
        this.crashHelper = nVar;
        this.dasApiConfigProvider = dasApiConfigProviderImpl;
    }

    private final boolean c() {
        return ((DasApiConfig) ResultKt.successOr(this.dasApiConfigProvider.getConfig(), new DasApiConfig(false))).isEnabled();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String d(MAFacility mAFacility) throws NoWhenBranchMatchedException {
        if (mAFacility instanceof MAFacility.MAAttraction) {
            return ((MAFacility.MAAttraction) mAFacility).getImageUrl();
        }
        if (mAFacility instanceof MAFacility.MAEntertainment) {
            return ((MAFacility.MAEntertainment) mAFacility).getImageUrl();
        }
        if ((mAFacility instanceof MAFacility.MAThemePark) || (mAFacility instanceof MAFacility.MAPointOfInterest)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
    
        if (r9 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c2, code lost:
    
        if (r9 == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(DasEntitlementDetail dasEntitlementDetail, Continuation<? super DasCardFacility> continuation) throws NoWhenBranchMatchedException {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.label = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objFindWithIdSuspend = cVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.ResultKt.throwOnFailure(objFindWithIdSuspend);
                HkdlDasFacilityLookup.ResolvedFacility resolvedFacility = (HkdlDasFacilityLookup.ResolvedFacility) objFindWithIdSuspend;
                return resolvedFacility != null ? new DasCardFacility(resolvedFacility.getFacility().getName(), d(resolvedFacility.getFacility()), resolvedFacility.getFacility() instanceof MAFacility.MAEntertainment) : DasCardFacility.INSTANCE.a();
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.throwOnFailure(objFindWithIdSuspend);
            Result.Success success = (Result) objFindWithIdSuspend;
            if (success instanceof Result.Success) {
                Result.Success success2 = success;
                return new DasCardFacility(((MAFacility) success2.getData()).getName(), d((MAFacility) success2.getData()), success2.getData() instanceof MAFacility.MAEntertainment);
            }
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) success).getException());
            return DasCardFacility.INSTANCE.a();
        }
        kotlin.ResultKt.throwOnFailure(objFindWithIdSuspend);
        if (StringsKt.contains$default(dasEntitlementDetail.getFacilityType(), "destination=hkdl", false, 2, (Object) null)) {
            HkdlDasFacilityLookup hkdlDasFacilityLookup = this.hkdlDasFacilityLookup;
            String facilityId = dasEntitlementDetail.getFacilityId();
            cVar.L$0 = SpillingKt.nullOutSpilledVariable(dasEntitlementDetail);
            cVar.label = 1;
            objFindWithIdSuspend = hkdlDasFacilityLookup.resolve(facilityId, cVar);
        } else {
            String str = dasEntitlementDetail.getFacilityId() + ";entityType=" + dasEntitlementDetail.getFacilityType();
            MAFacilityRepository mAFacilityRepository = this.facilityRepository;
            cVar.L$0 = SpillingKt.nullOutSpilledVariable(dasEntitlementDetail);
            cVar.L$1 = SpillingKt.nullOutSpilledVariable(str);
            cVar.label = 2;
            objFindWithIdSuspend = mAFacilityRepository.findWithIdSuspend(str, cVar);
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:41:0x0130  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0130 -> B:42:0x0132). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object a(kotlin.coroutines.Continuation<? super java.util.List<? extends l10.a>> r18) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vv.e.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
