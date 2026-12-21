package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.inmobile.InMobileException;
import com.inmobile.RootLog;
import com.inmobile.sse.models.RootModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνννΰΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0019\u0010\u000b\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0011R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/inmobile/sse/datacollection/core/RootCheckLogsDataProvider;", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "json", "Lkotlinx/serialization/json/Json;", "(Lkotlinx/serialization/json/Json;)V", "dataProvided", "", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "Lkotlinx/serialization/json/JsonArray;", "getDataProvided", "()Ljava/util/List;", "provide", "", AnalyticsConstants.EVENT_ID, "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deep", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nRootCheckLogsDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootCheckLogsDataProvider.kt\ncom/inmobile/sse/datacollection/core/RootCheckLogsDataProvider\n+ 2 Json.kt\nkotlinx/serialization/json/JsonKt\n+ 3 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 4 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,78:1\n199#2:79\n32#3:80\n80#4:81\n*S KotlinDebug\n*F\n+ 1 RootCheckLogsDataProvider.kt\ncom/inmobile/sse/datacollection/core/RootCheckLogsDataProvider\n*L\n75#1:79\n75#1:80\n75#1:81\n*E\n"})
public final class C0100 implements InterfaceC0074 {

    /* JADX INFO: renamed from: њ045A045Aњ045Aњ045A, reason: contains not printable characters */
    public static int f310045A045A045A045A = 45;

    /* JADX INFO: renamed from: њ045Aњ045A045Aњ045A, reason: contains not printable characters */
    public static int f311045A045A045A045A = 1;

    /* JADX INFO: renamed from: њњ045A045A045Aњ045A, reason: contains not printable characters */
    public static int f312045A045A045A045A = 2;

    /* JADX INFO: renamed from: њњњњњ045A045A, reason: contains not printable characters */
    public static int f313045A045A;

    /* JADX INFO: renamed from: ч044704470447ч04470447, reason: contains not printable characters */
    private final List<C0114<JsonArray>> f31404470447044704470447;

    /* JADX INFO: renamed from: чч04470447ч04470447, reason: contains not printable characters */
    private final Json f3150447044704470447;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνννΰΰΰ$ΰΰΰΰνΰΰ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.RootCheckLogsDataProvider", f = "RootCheckLogsDataProvider.kt", i = {0}, l = {DelegateType.CONNECT_TO_NETWORK}, m = "provide", n = {"this"}, s = {"L$0"})
    public static final class C0101 extends ContinuationImpl {

        /* JADX INFO: renamed from: ч04470447ч044704470447, reason: contains not printable characters */
        public int f31604470447044704470447;

        /* JADX INFO: renamed from: ч0447чч044704470447, reason: contains not printable characters */
        public /* synthetic */ Object f3170447044704470447;

        /* JADX INFO: renamed from: чччч044704470447, reason: contains not printable characters */
        public Object f319044704470447;

        public C0101(Continuation<? super C0101> continuation) {
            super(continuation);
        }

        /* JADX INFO: renamed from: њ045A045Aњњ045A045A, reason: contains not printable characters */
        public static int m2132045A045A045A045A() {
            return 0;
        }

        /* JADX INFO: renamed from: њ045Aњ045Aњ045A045A, reason: contains not printable characters */
        public static int m2133045A045A045A045A() {
            return 2;
        }

        /* JADX INFO: renamed from: њњ045Aњњ045A045A, reason: contains not printable characters */
        public static int m2134045A045A045A() {
            return 88;
        }

        /* JADX INFO: renamed from: њњњ045Aњ045A045A, reason: contains not printable characters */
        public static int m2135045A045A045A() {
            return 1;
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            this.f3170447044704470447 = obj;
            this.f31604470447044704470447 |= Integer.MIN_VALUE;
            Object objM21310425042504250425 = C0100.this.m21310425042504250425(false, this);
            int iM2134045A045A045A = (m2134045A045A045A() + m2135045A045A045A()) * m2134045A045A045A();
            int iM2134045A045A045A2 = m2134045A045A045A();
            int iM2135045A045A045A = (iM2134045A045A045A2 * (m2135045A045A045A() + iM2134045A045A045A2)) % m2133045A045A045A045A();
            int iM2133045A045A045A045A = iM2134045A045A045A % m2133045A045A045A045A();
            m2132045A045A045A045A();
            return objM21310425042504250425;
        }
    }

    public C0100(Json json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.f3150447044704470447 = json;
        C0058.C0059 c0059 = C0058.C0059.f6604630463;
        this.f31404470447044704470447 = CollectionsKt.listOf(new C0114[]{c0059.m19300454045404540454(), c0059.m1938045404540454()});
    }

    /* JADX INFO: renamed from: њ045A045A045A045Aњ045A, reason: contains not printable characters */
    public static int m2128045A045A045A045A045A() {
        return 1;
    }

    /* JADX INFO: renamed from: њ045Aњњњ045A045A, reason: contains not printable characters */
    public static int m2129045A045A045A() {
        return 2;
    }

    /* JADX INFO: renamed from: њњњ045A045Aњ045A, reason: contains not printable characters */
    public static int m2130045A045A045A() {
        return 0;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0074
    /* JADX INFO: renamed from: Х042504250425ХХХ */
    public Object mo2021042504250425(C0114<?> c0114, Continuation<Object> continuation) throws Exception {
        C0058.C0059 c0059 = C0058.C0059.f6604630463;
        if (Intrinsics.areEqual(c0114, c0059.m19300454045404540454())) {
            int i = f310045A045A045A045A;
            if (((f311045A045A045A045A + i) * i) % f312045A045A045A045A != f313045A045A) {
                f310045A045A045A045A = 3;
                f313045A045A = 81;
            }
            Object objM21310425042504250425 = m21310425042504250425(false, continuation);
            return objM21310425042504250425 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM21310425042504250425 : (JsonArray) objM21310425042504250425;
        }
        if (!Intrinsics.areEqual(c0114, c0059.m1938045404540454())) {
            return null;
        }
        int i2 = f310045A045A045A045A;
        if (((f311045A045A045A045A + i2) * i2) % m2129045A045A045A() != f313045A045A) {
            f310045A045A045A045A = m2128045A045A045A045A045A();
            f313045A045A = m2128045A045A045A045A045A();
        }
        Object objM21310425042504250426 = m21310425042504250425(true, continuation);
        return objM21310425042504250426 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM21310425042504250426 : (JsonArray) objM21310425042504250426;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0074
    /* JADX INFO: renamed from: ХХ04250425ХХХ */
    public List<C0114<JsonArray>> mo202204250425() {
        List<C0114<JsonArray>> list = this.f31404470447044704470447;
        int i = f310045A045A045A045A;
        if (((f311045A045A045A045A + i) * i) % f312045A045A045A045A != m2130045A045A045A()) {
            f310045A045A045A045A = m2128045A045A045A045A045A();
            f311045A045A045A045A = 76;
        }
        return list;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: ХХ0425Х042504250425, reason: contains not printable characters */
    public final Object m21310425042504250425(boolean z, Continuation<? super JsonArray> continuation) throws Exception {
        C0101 c0101;
        RootModel rootModel;
        if (continuation instanceof C0101) {
            c0101 = (C0101) continuation;
            int i = c0101.f31604470447044704470447;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0101.f31604470447044704470447 = i - Integer.MIN_VALUE;
            } else {
                c0101 = new C0101(continuation);
            }
        } else {
            c0101 = new C0101(continuation);
        }
        Object objM3831047204720472 = c0101.f3170447044704470447;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0101.f31604470447044704470447;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objM3831047204720472);
                    int i3 = f310045A045A045A045A;
                    if (((f311045A045A045A045A + i3) * i3) % f312045A045A045A045A != f313045A045A) {
                        f310045A045A045A045A = m2128045A045A045A045A045A();
                        f313045A045A = 61;
                    }
                    try {
                        C0459 c0459 = C0459.f1880047804780478;
                        c0101.f319044704470447 = this;
                        c0101.f31604470447044704470447 = 1;
                        objM3831047204720472 = c0459.m3831047204720472(z, c0101);
                        if (objM3831047204720472 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (C0100) c0101.f319044704470447;
                    ResultKt.throwOnFailure(objM3831047204720472);
                }
                RootLog rootLog = (RootLog) objM3831047204720472;
                rootModel = new RootModel(rootLog.getRootStatus(), rootLog.getRootReasonCode(), rootLog.getSdkVersion$sse_stNormalRelease(), rootLog.getRootVersion$sse_stNormalRelease(), rootLog.getSigFileVersion$sse_stNormalRelease(), rootLog.getRootList());
                if (!C0177.f624040E040E040E040E.m251104000400()) {
                    rootModel = RootModel.copy$default(rootModel, (String) null, (String) null, (String) null, (String) null, (String) null, CollectionsKt.emptyList(), 31, (Object) null);
                }
            } catch (InMobileException e2) {
                String message = e2.getMessage();
                if (((m2128045A045A045A045A045A() + f311045A045A045A045A) * m2128045A045A045A045A045A()) % f312045A045A045A045A != f313045A045A) {
                    f310045A045A045A045A = m2128045A045A045A045A045A();
                    f313045A045A = 23;
                }
                if (Intrinsics.areEqual(message, "MISSING_ROOT_SIGNATURES")) {
                    rootModel = new RootModel("COMPROMISED", "MISSING_SIGFILE", "5.0.1", "5.0.1", C0459.f1880047804780478.m3832047204720472(), (List) null);
                } else {
                    rootModel = Intrinsics.areEqual(message, "SIGFILE_CORRUPT") ? new RootModel("COMPROMISED", "DECRYPTION_FAILURE", "5.0.1", "5.0.1", C0459.f1880047804780478.m3832047204720472(), (List) null) : new RootModel((String) null, (String) null, (String) null, (String) null, (String) null, (List) null);
                }
            }
            Json json = this.f3150447044704470447;
            KSerializer kSerializerSerializer = SerializersKt.serializer(json.getSerializersModule(), Reflection.typeOf(RootModel.class));
            Intrinsics.checkNotNull(kSerializerSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            return new JsonArray(CollectionsKt.listOf(json.encodeToJsonElement(kSerializerSerializer, rootModel)));
        } catch (Exception e3) {
            throw e3;
        }
    }
}
