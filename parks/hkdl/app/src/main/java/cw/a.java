package cw;

import com.disney.hkdlcore.couchbase.HKDLConfigInfo;
import com.disney.hkdlcore.couchbase.HKDLConfigInfoRepository;
import com.disney.hkdlcore.data.model.OnePlatformUiConfigKt;
import com.disney.hkdlcore.data.model.PoiLocationConfig;
import com.disney.hkdlcore.data.model.SalesConfig;
import com.disney.hkdlcore.data.repository.PoiLocationConfigRepository;
import com.disney.hkdlcore.domain.DataResourceUseCase;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import com.disney.id.android.OneIDSCALPController;
import com.disney.wdpro.facility.flex.ModuleDTO;
import com.disney.wdpro.park.hubcampaign.HubCampaignUserPreferencesManager;
import com.disney.wdpro.park.hubcampaign.f;
import il.a0;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u0000 12\u00020\u0001:\u00012BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010!\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0015H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010)R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00063"}, d2 = {"Lcw/a;", "Lcom/disney/wdpro/park/hubcampaign/d;", "Lcom/disney/wdpro/park/hubcampaign/f;", "hubCampaignFacilityManager", "Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;", "hubUserPreferencesManager", "Lcom/disney/hkdlcore/domain/DataResourceUseCase;", "dataResourceUseCase", "Lil/a0;", "translationUseCase", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "uiConfigUseCase", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;", "configInfoRepository", "Lcom/disney/hkdlcore/data/repository/PoiLocationConfigRepository;", "poiLocationConfigRepository", "<init>", "(Lcom/disney/wdpro/park/hubcampaign/f;Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;Lcom/disney/hkdlcore/domain/DataResourceUseCase;Lil/a0;Lcom/disney/hkdlcore/domain/UiConfigUseCase;Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;Lcom/disney/hkdlcore/data/repository/PoiLocationConfigRepository;)V", "", "Lcom/disney/wdpro/facility/flex/ModuleDTO;", "modules", "", "m", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Ljava/util/List;)V", "", "poiCode", "k", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "feature", "subFeature", "facilityId", "l", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "g", "()V", "Lcom/disney/wdpro/park/hubcampaign/HubCampaignUserPreferencesManager;", "Lcom/disney/hkdlcore/domain/DataResourceUseCase;", "Lil/a0;", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;", "Lcom/disney/hkdlcore/data/repository/PoiLocationConfigRepository;", "Lkotlinx/coroutines/f2;", "pollingJob", "Lkotlinx/coroutines/f2;", "", "pollingInterval", "J", "Companion", "a", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHKDLHubCampaignAuxiliaryDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLHubCampaignAuxiliaryDataProvider.kt\ncom/disney/wdpro/hkdl/hubcampaign/HKDLHubCampaignAuxiliaryDataProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,203:1\n1915#2:204\n1916#2:207\n1642#2,10:208\n1915#2:218\n1916#2:221\n1652#2:222\n29#3:205\n29#3:219\n1#4:206\n1#4:220\n*S KotlinDebug\n*F\n+ 1 HKDLHubCampaignAuxiliaryDataProvider.kt\ncom/disney/wdpro/hkdl/hubcampaign/HKDLHubCampaignAuxiliaryDataProvider\n*L\n91#1:204\n91#1:207\n136#1:208,10\n136#1:218\n136#1:221\n136#1:222\n98#1:205\n137#1:219\n136#1:220\n*E\n"})
public final class a extends com.disney.wdpro.park.hubcampaign.d {
    private final HKDLConfigInfoRepository configInfoRepository;
    private final DataResourceUseCase dataResourceUseCase;
    private final HubCampaignUserPreferencesManager hubUserPreferencesManager;
    private final PoiLocationConfigRepository poiLocationConfigRepository;
    private final long pollingInterval;
    private f2 pollingJob;
    private final a0 translationUseCase;
    private final UiConfigUseCase uiConfigUseCase;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hkdl.hubcampaign.HKDLHubCampaignAuxiliaryDataProvider", f = "HKDLHubCampaignAuxiliaryDataProvider.kt", i = {0}, l = {147}, m = "getOrderFlowByPoiCode", n = {"poiCode"}, s = {"L$0"}, v = 1)
    static final class b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.k(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hkdl.hubcampaign.HKDLHubCampaignAuxiliaryDataProvider$refreshAuxiliaryDataModules$1", f = "HKDLHubCampaignAuxiliaryDataProvider.kt", i = {}, l = {71, 72}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<ModuleDTO> $modules;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List<ModuleDTO> list, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$modules = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(this.$modules, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x001e  */
        /* JADX WARN: Code duplicated, block: B:14:0x002b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0037 -> B:11:0x001e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L1b
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L2b
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
            L1e:
                cw.a r7 = cw.a.this
                java.util.List<com.disney.wdpro.facility.flex.ModuleDTO> r1 = r6.$modules
                r6.label = r3
                java.lang.Object r7 = cw.a.j(r7, r1, r6)
                if (r7 != r0) goto L2b
                goto L39
            L2b:
                cw.a r7 = cw.a.this
                long r4 = cw.a.i(r7)
                r6.label = r2
                java.lang.Object r7 = kotlinx.coroutines.z0.b(r4, r6)
                if (r7 != r0) goto L1e
            L39:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: cw.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hkdl.hubcampaign.HKDLHubCampaignAuxiliaryDataProvider", f = "HKDLHubCampaignAuxiliaryDataProvider.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {114, 125}, m = "refreshData", n = {"modules", "facilityIds", "onePlatformList", "$this$forEach$iv", "element$iv", "module", "uri", "poi", "it", "productListingId", "listingId", "matchingListing", "poiLocationConfigUrl", "$i$f$forEach", "$i$a$-forEach-HKDLHubCampaignAuxiliaryDataProvider$refreshData$2", "$i$a$-let-HKDLHubCampaignAuxiliaryDataProvider$refreshData$2$3", "$i$a$-let-HKDLHubCampaignAuxiliaryDataProvider$refreshData$2$3$1", "$i$a$-let-HKDLHubCampaignAuxiliaryDataProvider$refreshData$2$3$1$2", "modules", "facilityIds", "onePlatformList", "$this$forEach$iv", "element$iv", "module", "uri", "poi", "it", "productListingId", "listingId", "matchingListing", "orderFlow", "poiLocationConfigUrl", "$i$f$forEach", "$i$a$-forEach-HKDLHubCampaignAuxiliaryDataProvider$refreshData$2", "$i$a$-let-HKDLHubCampaignAuxiliaryDataProvider$refreshData$2$3", "$i$a$-let-HKDLHubCampaignAuxiliaryDataProvider$refreshData$2$3$1", "$i$a$-let-HKDLHubCampaignAuxiliaryDataProvider$refreshData$2$3$1$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "I$4", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$14", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 1)
    static final class d extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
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

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.m(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public a(f fVar, HubCampaignUserPreferencesManager hubCampaignUserPreferencesManager, DataResourceUseCase dataResourceUseCase, a0 a0Var, UiConfigUseCase uiConfigUseCase, HKDLConfigInfoRepository hKDLConfigInfoRepository, PoiLocationConfigRepository poiLocationConfigRepository) {
        super(fVar, hubCampaignUserPreferencesManager);
        Intrinsics.checkNotNullParameter(fVar, "hubCampaignFacilityManager");
        Intrinsics.checkNotNullParameter(hubCampaignUserPreferencesManager, "hubUserPreferencesManager");
        Intrinsics.checkNotNullParameter(dataResourceUseCase, "dataResourceUseCase");
        Intrinsics.checkNotNullParameter(a0Var, "translationUseCase");
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        Intrinsics.checkNotNullParameter(hKDLConfigInfoRepository, "configInfoRepository");
        Intrinsics.checkNotNullParameter(poiLocationConfigRepository, "poiLocationConfigRepository");
        this.hubUserPreferencesManager = hubCampaignUserPreferencesManager;
        this.dataResourceUseCase = dataResourceUseCase;
        this.translationUseCase = a0Var;
        this.uiConfigUseCase = uiConfigUseCase;
        this.configInfoRepository = hKDLConfigInfoRepository;
        this.poiLocationConfigRepository = poiLocationConfigRepository;
        this.pollingInterval = 300000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:108:0x0328  */
    /* JADX WARN: Code duplicated, block: B:177:0x01bb A[EDGE_INSN: B:177:0x01bb->B:62:0x01bb BREAK  A[LOOP:0: B:55:0x0199->B:60:0x01b4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x019f  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b4 A[LOOP:0: B:55:0x0199->B:60:0x01b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:87:0x0268 A[Catch: GenericError | Exception -> 0x0257, TryCatch #6 {GenericError | Exception -> 0x0257, blocks: (B:79:0x024c, B:81:0x0252, B:87:0x0268, B:92:0x0278), top: B:165:0x024c }] */
    /* JADX WARN: Code duplicated, block: B:89:0x026e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0273  */
    /* JADX WARN: Code duplicated, block: B:92:0x0278 A[Catch: GenericError | Exception -> 0x0257, TRY_LEAVE, TryCatch #6 {GenericError | Exception -> 0x0257, blocks: (B:79:0x024c, B:81:0x0252, B:87:0x0268, B:92:0x0278), top: B:165:0x024c }] */
    /* JADX WARN: Code duplicated, block: B:98:0x02bb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0328 -> B:171:0x0332). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x0363 -> B:124:0x0365). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(java.util.List<com.disney.wdpro.facility.flex.ModuleDTO> r29, kotlin.coroutines.Continuation<? super kotlin.Unit> r30) {
        /*
            Method dump skipped, instruction units count: 975
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cw.a.m(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void f(List<ModuleDTO> modules) {
        Intrinsics.checkNotNullParameter(modules, "modules");
        f2 f2Var = this.pollingJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.pollingJob = i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new c(modules, null), 3, (Object) null);
    }

    public void g() {
        f2 f2Var = this.pollingJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.pollingJob = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, Continuation<? super String> continuation) {
        b bVar;
        SalesConfig salesConfig;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object remotePoiLocationConfig = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(remotePoiLocationConfig);
                PoiLocationConfigRepository poiLocationConfigRepository = this.poiLocationConfigRepository;
                String poiLocationConfigUrl = OnePlatformUiConfigKt.getPoiLocationConfigUrl(str);
                if (poiLocationConfigUrl == null) {
                    poiLocationConfigUrl = "";
                }
                bVar.L$0 = str;
                bVar.label = 1;
                remotePoiLocationConfig = poiLocationConfigRepository.getRemotePoiLocationConfig(poiLocationConfigUrl, bVar);
                if (remotePoiLocationConfig == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(remotePoiLocationConfig);
            }
            PoiLocationConfig poiLocationConfig = (PoiLocationConfig) remotePoiLocationConfig;
            if (poiLocationConfig != null && (salesConfig = poiLocationConfig.getSalesConfig()) != null) {
                return salesConfig.getOrderFlow();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final String l(String feature, String subFeature, String facilityId) {
        Object orDefault;
        Object obj;
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(subFeature, "subFeature");
        Object obj2 = ((HKDLConfigInfo) this.configInfoRepository.getHkdlConfig().get(0)).getData().get("deeplink");
        Map map = obj2 instanceof Map ? (Map) obj2 : null;
        if (map != null && (orDefault = map.getOrDefault(feature, null)) != null && (orDefault instanceof Map) && (obj = ((Map) orDefault).get(subFeature)) != null && (obj instanceof Map)) {
            Map map2 = (Map) obj;
            if (map2.containsKey(facilityId)) {
                Object obj3 = map2.get(facilityId);
                Map map3 = obj3 instanceof Map ? (Map) obj3 : null;
                return map3 != null ? (String) map3.get("value") : "";
            }
            Object obj4 = map2.get(OneIDSCALPController.USE_VERSION_DEFAULT);
            if (obj4 instanceof String) {
                return (String) obj4;
            }
        }
        return null;
    }
}
