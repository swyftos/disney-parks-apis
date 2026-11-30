package rrdmyaixwdidvtq;

import com.inmobile.InMobileException;
import com.inmobile.RootLog;
import com.inmobile.sse.models.RootModel;
import io.flutter.Build;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u0004\u0018\u00010\b2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\t\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\u000eR&\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00060\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/inmobile/sse/datacollection/core/RootCheckLogsDataProvider;", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "Lkotlinx/serialization/json/Json;", "json", "<init>", "(Lkotlinx/serialization/json/Json;)V", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "id", "", "provide", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deep", "Lkotlinx/serialization/json/JsonArray;", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "dataProvided", "Ljava/util/List;", "getDataProvided", "()Ljava/util/List;", "Lkotlinx/serialization/json/Json;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRootCheckLogsDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootCheckLogsDataProvider.kt\ncom/inmobile/sse/datacollection/core/RootCheckLogsDataProvider\n+ 2 Json.kt\nkotlinx/serialization/json/JsonKt\n+ 3 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 4 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,78:1\n199#2:79\n32#3:80\n80#4:81\n*S KotlinDebug\n*F\n+ 1 RootCheckLogsDataProvider.kt\ncom/inmobile/sse/datacollection/core/RootCheckLogsDataProvider\n*L\n75#1:79\n75#1:80\n75#1:81\n*E\n"})
public final class l implements gq0.e {
    public static int c = 45;
    public static int d = 1;
    public static int e = 2;
    public static int f;
    private final Json a;
    private final List<gq0.o<JsonArray>> b;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.RootCheckLogsDataProvider", f = "RootCheckLogsDataProvider.kt", i = {0}, l = {Build.API_LEVELS.API_31}, m = "provide", n = {"this"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {
        public Object j;
        public /* synthetic */ Object k;
        public int m;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 88;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            this.k = obj;
            this.m |= IntCompanionObject.MIN_VALUE;
            Object objA = l.this.a(false, this);
            int iM = (m() + n()) * m();
            int iM2 = m();
            int iN = (iM2 * (n() + iM2)) % l();
            int iL = iM % l();
            k();
            return objA;
        }
    }

    public l(Json json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.a = json;
        rrdmyaixwdidvtq.a.C0100a c0100a = rrdmyaixwdidvtq.a.C0100a.a;
        this.b = CollectionsKt.listOf((Object[]) new gq0.o[]{c0100a.g(), c0100a.o()});
    }

    public static int b() {
        return 1;
    }

    public static int e() {
        return 2;
    }

    public static int f() {
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.inmobile.InMobileException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, Continuation<? super JsonArray> continuation) throws Exception {
        a aVar;
        RootModel rootModel;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.m;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.m = i - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objI = aVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.m;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objI);
                    int i3 = c;
                    if (((d + i3) * i3) % e != f) {
                        c = b();
                        f = 61;
                    }
                    try {
                        u0 u0Var = u0.a;
                        aVar.j = this;
                        aVar.m = 1;
                        objI = u0Var.i(z, aVar);
                        if (objI == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this = (l) aVar.j;
                    ResultKt.throwOnFailure(objI);
                }
                RootLog rootLog = (RootLog) objI;
                rootModel = new RootModel(rootLog.getRootStatus(), rootLog.getRootReasonCode(), rootLog.getSdkVersion$sse_stNormalRelease(), rootLog.getRootVersion$sse_stNormalRelease(), rootLog.getSigFileVersion$sse_stNormalRelease(), rootLog.getRootList());
                if (!gq0.v.a.b()) {
                    rootModel = RootModel.copy$default(rootModel, (String) null, (String) null, (String) null, (String) null, (String) null, CollectionsKt.emptyList(), 31, (Object) null);
                }
            } catch (InMobileException e3) {
                String message = e3.getMessage();
                if (((b() + d) * b()) % e != f) {
                    c = b();
                    f = 23;
                }
                if (Intrinsics.areEqual(message, "MISSING_ROOT_SIGNATURES")) {
                    rootModel = new RootModel("COMPROMISED", "MISSING_SIGFILE", "5.0.1", "5.0.1", u0.a.l(), (List) null);
                } else {
                    rootModel = Intrinsics.areEqual(message, "SIGFILE_CORRUPT") ? new RootModel("COMPROMISED", "DECRYPTION_FAILURE", "5.0.1", "5.0.1", u0.a.l(), (List) null) : new RootModel((String) null, (String) null, (String) null, (String) null, (String) null, (List) null);
                }
            }
            Json json = this.a;
            KSerializer<Object> kSerializerSerializer = SerializersKt.serializer(json.getSerializersModule(), Reflection.typeOf(RootModel.class));
            Intrinsics.checkNotNull(kSerializerSerializer, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            return new JsonArray(CollectionsKt.listOf(json.encodeToJsonElement(kSerializerSerializer, rootModel)));
        } catch (Exception e4) {
            throw e4;
        }
    }

    @Override // gq0.e
    public List<gq0.o<JsonArray>> c() {
        List<gq0.o<JsonArray>> list = this.b;
        int i = c;
        if (((d + i) * i) % e != f()) {
            c = b();
            d = 76;
        }
        return list;
    }

    @Override // gq0.e
    public Object d(gq0.o<?> oVar, Continuation<Object> continuation) throws Exception {
        rrdmyaixwdidvtq.a.C0100a c0100a = rrdmyaixwdidvtq.a.C0100a.a;
        if (Intrinsics.areEqual(oVar, c0100a.g())) {
            int i = c;
            if (((d + i) * i) % e != f) {
                c = 3;
                f = 81;
            }
            Object objA = a(false, continuation);
            return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : (JsonArray) objA;
        }
        if (!Intrinsics.areEqual(oVar, c0100a.o())) {
            return null;
        }
        int i2 = c;
        if (((d + i2) * i2) % e() != f) {
            c = b();
            f = b();
        }
        Object objA2 = a(true, continuation);
        return objA2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA2 : (JsonArray) objA2;
    }
}
