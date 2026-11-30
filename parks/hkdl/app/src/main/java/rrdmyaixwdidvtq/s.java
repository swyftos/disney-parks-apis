package rrdmyaixwdidvtq;

import io.heap.core.common.proto.TrackProtos$Message;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/datacollection/core/AccelerometerLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "<init>", "(Lcom/inmobile/sse/datacollection/providers/DataManager;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccelerometerLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccelerometerLogsProvider.kt\ncom/inmobile/sse/datacollection/core/AccelerometerLogsProvider\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,28:1\n50#2,4:29\n*S KotlinDebug\n*F\n+ 1 AccelerometerLogsProvider.kt\ncom/inmobile/sse/datacollection/core/AccelerometerLogsProvider\n*L\n20#1:29,4\n*E\n"})
public final class s extends gq0.d<JsonArray> {
    public static int i = 46;
    public static int j = 0;
    public static int k = 2;
    public static int l = 1;
    private final j h;

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/serialization/json/JsonObjectBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function1<JsonObjectBuilder, Unit> {
        public final /* synthetic */ gq0.m a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(gq0.m mVar) {
            super(1);
            this.a = mVar;
        }

        public static int b() {
            return 0;
        }

        public static int c() {
            return 2;
        }

        public static int d() {
            return 30;
        }

        public static int e() {
            return 1;
        }

        public final void a(JsonObjectBuilder addJsonObject) {
            Intrinsics.checkNotNullParameter(addJsonObject, "$this$addJsonObject");
            JsonElementBuildersKt.put(addJsonObject, "total_acceleration", this.a.d());
            JsonElementBuildersKt.put(addJsonObject, "is_moving", this.a.e());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JsonObjectBuilder jsonObjectBuilder) {
            if (((d() + e()) * d()) % c() != b()) {
                int iD = ((d() + e()) * d()) % c();
                b();
            }
            a(jsonObjectBuilder);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.AccelerometerLogsProvider", f = "AccelerometerLogsProvider.kt", i = {}, l = {TrackProtos$Message.ACTIVE_CONTEXTS_FIELD_NUMBER}, m = "provide", n = {}, s = {})
    public static final class b extends ContinuationImpl {
        public /* synthetic */ Object j;
        public int l;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public static int k() {
            return 0;
        }

        public static int l() {
            return 2;
        }

        public static int m() {
            return 52;
        }

        public static int n() {
            return 1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            int iM = ((m() + n()) * m()) % l();
            k();
            this.l |= IntCompanionObject.MIN_VALUE;
            int iM2 = ((m() + n()) * m()) % l();
            k();
            return s.this.f(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(j dataManager) {
        super(rrdmyaixwdidvtq.a.C0100a.a.i(), null, 2, null);
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        this.h = dataManager;
    }

    public static int i() {
        return 86;
    }

    public static int j() {
        return 1;
    }

    public static int k() {
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // gq0.d
    public Object f(Continuation<? super JsonArray> continuation) {
        b bVar;
        int i2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i3 = bVar.l;
            if ((i3 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.l = i3 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(continuation);
                i2 = i;
                if ((i2 * (l + i2)) % k() != 0) {
                    i = i();
                    j = 40;
                }
            }
        } else {
            bVar = new b(continuation);
            i2 = i;
            if ((i2 * (l + i2)) % k() != 0) {
                i = i();
                j = 40;
            }
        }
        Object objA = bVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = bVar.l;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objA);
            j jVar = this.h;
            List<? extends gq0.o<?>> listListOf = CollectionsKt.listOf(rrdmyaixwdidvtq.a.a.o());
            bVar.l = 1;
            objA = jVar.a(listListOf, bVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        gq0.m mVar = (gq0.m) ((f) objA).f(rrdmyaixwdidvtq.a.a.o());
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        a aVar = new a(mVar);
        if (((i + j()) * i) % k != j) {
            i = i();
            j = 64;
        }
        JsonElementBuildersKt.addJsonObject(jsonArrayBuilder, aVar);
        return jsonArrayBuilder.build();
    }
}
