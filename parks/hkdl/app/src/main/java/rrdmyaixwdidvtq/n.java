package rrdmyaixwdidvtq;

import android.annotation.SuppressLint;
import io.heap.core.common.proto.TrackProtos$Message;
import java.util.ArrayList;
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

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\u0002H\u0097@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/inmobile/sse/datacollection/core/TelephonyInfoLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "dataManager", "<init>", "(Lcom/inmobile/sse/datacollection/providers/DataManager;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class n extends gq0.d<JsonArray> {
    public static int i = 37;
    public static int j = 2;
    public static int k = 0;
    public static int l = 1;
    private final j h;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.TelephonyInfoLogsProvider", f = "TelephonyInfoLogsProvider.kt", i = {}, l = {TrackProtos$Message.IDENTITY_FIELD_NUMBER}, m = "provide", n = {}, s = {})
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object j;
        public int l;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= IntCompanionObject.MIN_VALUE;
            return n.this.f(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00060\u0002R\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotUtilSession;", "Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTelephonyInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelephonyInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/TelephonyInfoLogsProvider$provide$jsonObj$1\n+ 2 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotUtilSession\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n56#2,2:172\n59#2:175\n58#2,18:176\n76#2,2:195\n1855#3:174\n1856#3:194\n*S KotlinDebug\n*F\n+ 1 TelephonyInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/TelephonyInfoLogsProvider$provide$jsonObj$1\n*L\n159#1:172,2\n159#1:175\n159#1:176,18\n159#1:195,2\n159#1:174\n159#1:194\n*E\n"})
    public static final class b extends Lambda implements Function1<d.a, Unit> {
        public static final b a;

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class a extends Lambda implements Function1 {
            public static final a a;

            static {
                a aVar = new a();
                int iA = a();
                int iD = d();
                int iA2 = ((a() + d()) * a()) % b();
                c();
                int iA3 = ((iA + iD) * a()) % b();
                c();
                a = aVar;
            }

            public a() {
                super(1);
            }

            public static int a() {
                return 96;
            }

            public static int b() {
                return 2;
            }

            public static int c() {
                return 0;
            }

            public static int d() {
                return 1;
            }

            public final Void e(c cVar) {
                int iA = ((a() + d()) * a()) % b();
                c();
                Intrinsics.checkNotNullParameter(cVar, "<anonymous parameter 0>");
                int iA2 = a();
                int iD = (iA2 * (d() + iA2)) % b();
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                if (((a() + d()) * a()) % b() != c()) {
                    int iA = ((a() + d()) * a()) % b();
                    c();
                }
                return e((c) obj);
            }
        }

        static {
            b bVar = new b();
            int iA = a();
            int iA2 = a();
            int iB = (iA2 * (b() + iA2)) % c();
            int iB2 = (iA * (b() + iA)) % c();
            a = bVar;
        }

        public b() {
            super(1);
        }

        public static int a() {
            return 25;
        }

        public static int b() {
            return 1;
        }

        public static int c() {
            return 2;
        }

        public static int d() {
            return 0;
        }

        public final void e(d.a formJson) {
            Intrinsics.checkNotNullParameter(formJson, "$this$formJson");
            a aVar = a.a;
            rrdmyaixwdidvtq.a aVar2 = rrdmyaixwdidvtq.a.a;
            d.a.g(formJson, "mobile_country_code", aVar2.s(), false, null, 12, null);
            d.a.g(formJson, "mobile_country_code", aVar2.s(), false, null, 12, null);
            d.a.g(formJson, "iso_country_code", aVar2.m(), false, null, 12, null);
            d.a.g(formJson, "mobile_network_code", aVar2.d(), false, null, 12, null);
            d.a.g(formJson, "phone_type", aVar2.D(), false, null, 12, null);
            d.a.g(formJson, "sim_state", aVar2.n(), false, null, 12, null);
            d.a.g(formJson, "network_name", aVar2.h(), false, null, 12, null);
            d.a.e(formJson, "cell_tower_id", aVar2.e(), false, null, 12, null);
            d.a.e(formJson, "local_area_code", aVar2.c(), false, null, 12, null);
            d.a.e(formJson, "cell_tower_latitude", aVar2.y(), false, null, 12, null);
            d.a.e(formJson, "cell_tower_longitude", aVar2.i(), false, null, 12, null);
            d.a.g(formJson, "subscriber_id", aVar2.v(), false, aVar, 4, null);
            d.a.g(formJson, "network_type", aVar2.p(), false, null, 12, null);
            d.a.g(formJson, "group_identifier_level1", aVar2.q(), false, null, 12, null);
            d.a.g(formJson, "mms_user_agent_profile", aVar2.k(), false, null, 12, null);
            gq0.o<String> oVarA = aVar2.A();
            int iA = ((a() + b()) * a()) % c();
            d();
            d.a.g(formJson, "mms_user_agent", oVarA, false, null, 12, null);
            gq0.o<String> oVarX = aVar2.x();
            int iA2 = ((a() + b()) * a()) % c();
            d();
            d.a.g(formJson, "network_country_iso", oVarX, false, null, 12, null);
            d.a.e(formJson, "phone_count", aVar2.a(), false, null, 12, null);
            d.a.f(formJson, "has_icc_card", aVar2.b(), false, null, 12, null);
            int iA3 = ((a() + b()) * a()) % c();
            d();
            d.a.f(formJson, "hearing_aid_compatible", aVar2.C(), false, null, 12, null);
            d.a.f(formJson, "is_network_roaming", aVar2.u(), false, null, 12, null);
            d.a.f(formJson, "is_sms_capable", aVar2.f(), false, null, 12, null);
            d.a.f(formJson, "is_tty_mode_supported", aVar2.z(), false, null, 12, null);
            d.a.f(formJson, "is_voice_capable", aVar2.j(), false, null, 12, null);
            d.a.f(formJson, "is_world_phone", aVar2.r(), false, null, 12, null);
            ArrayList arrayList = new ArrayList();
            List<d.b> listH = formJson.h();
            int iA4 = ((a() + b()) * a()) % c();
            d();
            for (d.b bVar : listH) {
                String strB = bVar.b();
                gq0.o<?> oVarC = bVar.c();
                c cVarE = bVar.e();
                s0.a.g(" Collection of telephony_info_logs." + strB + " (" + oVarC + ") failed due to " + cVarE + ". Value will be null in the log.", new Object[0]);
                c cVarF = c.a.f(null);
                if (cVarF != null) {
                    if (cVarF == bVar.e() || Intrinsics.areEqual(cVarF, bVar.e())) {
                        arrayList.add(bVar);
                    } else if (cVarF instanceof gq0.k) {
                        formJson.b(bVar.b(), bVar.c(), ((gq0.k) cVarF).b());
                    } else {
                        arrayList.add(d.b.a(bVar, null, null, null, cVarF, 7, null));
                    }
                }
            }
            formJson.j(arrayList);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d.a aVar) {
            int iA = a();
            int iB = (iA * (b() + iA)) % c();
            int iA2 = a();
            int iB2 = (iA2 * (b() + iA2)) % c();
            e(aVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(j dataManager) {
        super(rrdmyaixwdidvtq.a.C0100a.a.p(), null, 2, null);
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        this.h = dataManager;
    }

    public static int i() {
        return 1;
    }

    public static int j() {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    @Override // gq0.d
    @SuppressLint({"PrivateApi", "MissingPermission"})
    public Object f(Continuation<? super JsonArray> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i2 = aVar.l;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.l = i2 - IntCompanionObject.MIN_VALUE;
                if (((i + i()) * i) % j != j()) {
                    i = 74;
                    j = 24;
                }
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = aVar.l;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            j jVar = this.h;
            gq0.o[] oVarArr = new gq0.o[24];
            rrdmyaixwdidvtq.a aVar2 = rrdmyaixwdidvtq.a.a;
            oVarArr[0] = aVar2.s();
            oVarArr[1] = aVar2.m();
            oVarArr[2] = aVar2.d();
            oVarArr[3] = aVar2.D();
            oVarArr[4] = aVar2.n();
            oVarArr[5] = aVar2.h();
            oVarArr[6] = aVar2.e();
            oVarArr[7] = aVar2.c();
            oVarArr[8] = aVar2.y();
            oVarArr[9] = aVar2.i();
            oVarArr[10] = aVar2.v();
            oVarArr[11] = aVar2.p();
            oVarArr[12] = aVar2.q();
            int i4 = i;
            if (((l + i4) * i4) % j != k) {
                i = 43;
                k = 34;
            }
            oVarArr[13] = aVar2.k();
            oVarArr[14] = aVar2.A();
            oVarArr[15] = aVar2.x();
            oVarArr[16] = aVar2.a();
            oVarArr[17] = aVar2.b();
            oVarArr[18] = aVar2.C();
            oVarArr[19] = aVar2.u();
            oVarArr[20] = aVar2.f();
            oVarArr[21] = aVar2.z();
            oVarArr[22] = aVar2.j();
            oVarArr[23] = aVar2.r();
            List<? extends gq0.o<?>> listListOf = CollectionsKt.listOf((Object[]) oVarArr);
            aVar.l = 1;
            objA = jVar.a(listListOf, aVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        return new JsonArray(CollectionsKt.listOf(new d((f) objA).a(b.a)));
    }
}
