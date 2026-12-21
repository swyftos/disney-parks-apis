package rrdmyaixwdidvtq;

import android.annotation.SuppressLint;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.JsonArray;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰννννΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u0002H\u0097@ø\u0001\u0000¢\u0006\u0002\u0010\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/inmobile/sse/datacollection/core/TelephonyInfoLogsProvider;", "Lcom/inmobile/sse/datacollection/providers/SingleDatumProvider;", "Lkotlinx/serialization/json/JsonArray;", "dataManager", "Lcom/inmobile/sse/datacollection/providers/DataManager;", "(Lcom/inmobile/sse/datacollection/providers/DataManager;)V", "provide", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0109 extends AbstractC0073<JsonArray> {

    /* JADX INFO: renamed from: у0443у044304430443у, reason: contains not printable characters */
    public static int f3430443044304430443 = 0;

    /* JADX INFO: renamed from: у0443уу04430443у, reason: contains not printable characters */
    public static int f344044304430443 = 37;

    /* JADX INFO: renamed from: уу0443044304430443у, reason: contains not printable characters */
    public static int f3450443044304430443 = 1;

    /* JADX INFO: renamed from: ууу044304430443у, reason: contains not printable characters */
    public static int f346044304430443 = 2;

    /* JADX INFO: renamed from: ѓѓ04530453ѓ0453ѓ, reason: contains not printable characters */
    private final C0089 f347045304530453;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰννννΰΰ$ΰΰΰΰΰνΰ, reason: contains not printable characters */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.inmobile.sse.datacollection.core.TelephonyInfoLogsProvider", f = "TelephonyInfoLogsProvider.kt", i = {}, l = {19}, m = "provide", n = {}, s = {})
    public static final class C0110 extends ContinuationImpl {

        /* JADX INFO: renamed from: ѓ045304530453ѓ0453ѓ, reason: contains not printable characters */
        public /* synthetic */ Object f3480453045304530453;

        /* JADX INFO: renamed from: ѓ0453ѓѓ04530453ѓ, reason: contains not printable characters */
        public int f349045304530453;

        public C0110(Continuation<? super C0110> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f3480453045304530453 = obj;
            this.f349045304530453 |= Integer.MIN_VALUE;
            return C0109.this.mo19610464046404640464(this);
        }
    }

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰννννΰΰ$ΰνΰΰΰνΰ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00060\u0002R\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotUtilSession;", "Lcom/inmobile/sse/datacollection/snapshots/SnapshotBuilder;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nTelephonyInfoLogsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelephonyInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/TelephonyInfoLogsProvider$provide$jsonObj$1\n+ 2 SnapshotBuilder.kt\ncom/inmobile/sse/datacollection/snapshots/SnapshotBuilder$SnapshotUtilSession\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n56#2,2:172\n59#2:175\n58#2,18:176\n76#2,2:195\n1855#3:174\n1856#3:194\n*S KotlinDebug\n*F\n+ 1 TelephonyInfoLogsProvider.kt\ncom/inmobile/sse/datacollection/core/TelephonyInfoLogsProvider$provide$jsonObj$1\n*L\n159#1:172,2\n159#1:175\n159#1:176,18\n159#1:195,2\n159#1:174\n159#1:194\n*E\n"})
    public static final class C0111 extends Lambda implements Function1<C0066.C0067, Unit> {

        /* JADX INFO: renamed from: ѓѓ0453ѓ04530453ѓ, reason: contains not printable characters */
        public static final C0111 f351045304530453;

        /* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰννννΰΰ$ΰνΰΰΰνΰ$ΰΰνΰΰνΰ, reason: contains not printable characters */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class C0112 extends Lambda implements Function1 {

            /* JADX INFO: renamed from: ѓ04530453ѓ04530453ѓ, reason: contains not printable characters */
            public static final C0112 f3520453045304530453;

            static {
                C0112 c0112 = new C0112();
                int iM21640443044304430443 = m21640443044304430443();
                int iM216704430443 = m216704430443();
                int iM21640443044304430444 = ((m21640443044304430443() + m216704430443()) * m21640443044304430443()) % m2165044304430443();
                m2166044304430443();
                int iM21640443044304430445 = ((iM21640443044304430443 + iM216704430443) * m21640443044304430443()) % m2165044304430443();
                m2166044304430443();
                f3520453045304530453 = c0112;
            }

            public C0112() {
                super(1);
            }

            /* JADX INFO: renamed from: у044304430443уу0443, reason: contains not printable characters */
            public static int m21640443044304430443() {
                return 96;
            }

            /* JADX INFO: renamed from: у0443уу0443у0443, reason: contains not printable characters */
            public static int m2165044304430443() {
                return 2;
            }

            /* JADX INFO: renamed from: уу0443у0443у0443, reason: contains not printable characters */
            public static int m2166044304430443() {
                return 0;
            }

            /* JADX INFO: renamed from: уууу0443у0443, reason: contains not printable characters */
            public static int m216704430443() {
                return 1;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                if (((m21640443044304430443() + m216704430443()) * m21640443044304430443()) % m2165044304430443() != m2166044304430443()) {
                    int iM21640443044304430443 = ((m21640443044304430443() + m216704430443()) * m21640443044304430443()) % m2165044304430443();
                    m2166044304430443();
                }
                return m21680454((InterfaceC0064) obj);
            }

            /* JADX INFO: renamed from: єє0454єєєє, reason: contains not printable characters */
            public final Void m21680454(InterfaceC0064 interfaceC0064) {
                int iM21640443044304430443 = ((m21640443044304430443() + m216704430443()) * m21640443044304430443()) % m2165044304430443();
                m2166044304430443();
                Intrinsics.checkNotNullParameter(interfaceC0064, "<anonymous parameter 0>");
                int iM21640443044304430444 = m21640443044304430443();
                int iM216704430443 = (iM21640443044304430444 * (m216704430443() + iM21640443044304430444)) % m2165044304430443();
                return null;
            }
        }

        static {
            C0111 c0111 = new C0111();
            int iM2159044304430443 = m2159044304430443();
            int iM2159044304430444 = m2159044304430443();
            int iM2160044304430443 = (iM2159044304430444 * (m2160044304430443() + iM2159044304430444)) % m2161044304430443();
            int iM2160044304430444 = (iM2159044304430443 * (m2160044304430443() + iM2159044304430443)) % m2161044304430443();
            f351045304530453 = c0111;
        }

        public C0111() {
            super(1);
        }

        /* JADX INFO: renamed from: у04430443ууу0443, reason: contains not printable characters */
        public static int m2159044304430443() {
            return 25;
        }

        /* JADX INFO: renamed from: у0443у0443уу0443, reason: contains not printable characters */
        public static int m2160044304430443() {
            return 1;
        }

        /* JADX INFO: renamed from: уу04430443уу0443, reason: contains not printable characters */
        public static int m2161044304430443() {
            return 2;
        }

        /* JADX INFO: renamed from: ууу0443уу0443, reason: contains not printable characters */
        public static int m216204430443() {
            return 0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            int iM2159044304430443 = m2159044304430443();
            int iM2160044304430443 = (iM2159044304430443 * (m2160044304430443() + iM2159044304430443)) % m2161044304430443();
            int iM2159044304430444 = m2159044304430443();
            int iM2160044304430444 = (iM2159044304430444 * (m2160044304430443() + iM2159044304430444)) % m2161044304430443();
            m216304540454((C0066.C0067) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: є04540454єєєє, reason: contains not printable characters */
        public final void m216304540454(C0066.C0067 c0067) {
            Intrinsics.checkNotNullParameter(c0067, "$this$formJson");
            C0112 c0112 = C0112.f3520453045304530453;
            C0058 c0058 = C0058.f80453045304530453;
            C0066.C0067.m1982043B043B(c0067, "mobile_country_code", c0058.m1911042304230423(), false, null, 12, null);
            C0066.C0067.m1982043B043B(c0067, "mobile_country_code", c0058.m1911042304230423(), false, null, 12, null);
            C0066.C0067.m1982043B043B(c0067, "iso_country_code", c0058.m190504230423(), false, null, 12, null);
            C0066.C0067.m1982043B043B(c0067, "mobile_network_code", c0058.m18960423042304230423(), false, null, 12, null);
            C0066.C0067.m1982043B043B(c0067, "phone_type", c0058.m19220423(), false, null, 12, null);
            C0066.C0067.m1982043B043B(c0067, "sim_state", c0058.m190604230423(), false, null, 12, null);
            C0066.C0067.m1982043B043B(c0067, "network_name", c0058.m19000423042304230423(), false, null, 12, null);
            C0066.C0067.m1980043B043B043B(c0067, "cell_tower_id", c0058.m1897042304230423(), false, null, 12, null);
            C0066.C0067.m1980043B043B043B(c0067, "local_area_code", c0058.m18950423042304230423(), false, null, 12, null);
            C0066.C0067.m1980043B043B043B(c0067, "cell_tower_latitude", c0058.m191704230423(), false, null, 12, null);
            C0066.C0067.m1980043B043B043B(c0067, "cell_tower_longitude", c0058.m1901042304230423(), false, null, 12, null);
            C0066.C0067.m1982043B043B(c0067, "subscriber_id", c0058.m191404230423(), false, c0112, 4, null);
            C0066.C0067.m1982043B043B(c0067, "network_type", c0058.m19080423042304230423(), false, null, 12, null);
            C0066.C0067.m1982043B043B(c0067, "group_identifier_level1", c0058.m1909042304230423(), false, null, 12, null);
            C0066.C0067.m1982043B043B(c0067, "mms_user_agent_profile", c0058.m1903042304230423(), false, null, 12, null);
            C0114<String> c0114M191904230423 = c0058.m191904230423();
            int iM2159044304430443 = ((m2159044304430443() + m2160044304430443()) * m2159044304430443()) % m2161044304430443();
            m216204430443();
            C0066.C0067.m1982043B043B(c0067, "mms_user_agent", c0114M191904230423, false, null, 12, null);
            C0114<String> c0114M1916042304230423 = c0058.m1916042304230423();
            int iM2159044304430444 = ((m2159044304430443() + m2160044304430443()) * m2159044304430443()) % m2161044304430443();
            m216204430443();
            C0066.C0067.m1982043B043B(c0067, "network_country_iso", c0114M1916042304230423, false, null, 12, null);
            C0066.C0067.m1980043B043B043B(c0067, "phone_count", c0058.m189304230423042304230423(), false, null, 12, null);
            C0066.C0067.m1981043B043B(c0067, "has_icc_card", c0058.m18940423042304230423(), false, null, 12, null);
            int iM2159044304430445 = ((m2159044304430443() + m2160044304430443()) * m2159044304430443()) % m2161044304430443();
            m216204430443();
            C0066.C0067.m1981043B043B(c0067, "hearing_aid_compatible", c0058.m19210423(), false, null, 12, null);
            C0066.C0067.m1981043B043B(c0067, "is_network_roaming", c0058.m191304230423(), false, null, 12, null);
            C0066.C0067.m1981043B043B(c0067, "is_sms_capable", c0058.m1898042304230423(), false, null, 12, null);
            C0066.C0067.m1981043B043B(c0067, "is_tty_mode_supported", c0058.m191804230423(), false, null, 12, null);
            C0066.C0067.m1981043B043B(c0067, "is_voice_capable", c0058.m1902042304230423(), false, null, 12, null);
            C0066.C0067.m1981043B043B(c0067, "is_world_phone", c0058.m1910042304230423(), false, null, 12, null);
            ArrayList arrayList = new ArrayList();
            List<C0066.C0068> listM1991043B043B = c0067.m1991043B043B();
            int iM2159044304430446 = ((m2159044304430443() + m2160044304430443()) * m2159044304430443()) % m2161044304430443();
            m216204430443();
            for (C0066.C0068 c0068 : listM1991043B043B) {
                String strM199804230423042304230423 = c0068.m199804230423042304230423();
                C0114<?> c0114M199904230423042304230423 = c0068.m199904230423042304230423();
                InterfaceC0064 interfaceC0064M2001043B = c0068.m2001043B();
                C0456.f1863043E043E.m3806047F047F047F(" Collection of telephony_info_logs." + strM199804230423042304230423 + " (" + c0114M199904230423042304230423 + ") failed due to " + interfaceC0064M2001043B + ". Value will be null in the log.", new Object[0]);
                InterfaceC0064 interfaceC0064M197204540454 = InterfaceC0064.f970453045304530453.m197204540454(null);
                if (interfaceC0064M197204540454 != null) {
                    if (interfaceC0064M197204540454 == c0068.m2001043B() || Intrinsics.areEqual(interfaceC0064M197204540454, c0068.m2001043B())) {
                        arrayList.add(c0068);
                    } else if (interfaceC0064M197204540454 instanceof C0096) {
                        c0067.m1979043B043B043B043B(c0068.m199804230423042304230423(), c0068.m199904230423042304230423(), ((C0096) interfaceC0064M197204540454).m21180454());
                    } else {
                        arrayList.add(C0066.C0068.m199304230423042304230423(c0068, null, null, null, interfaceC0064M197204540454, 7, null));
                    }
                }
            }
            c0067.m1992043B043B(arrayList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0109(C0089 c0089) {
        super(C0058.C0059.f6604630463.m1939045404540454(), null, 2, null);
        Intrinsics.checkNotNullParameter(c0089, "dataManager");
        this.f347045304530453 = c0089;
    }

    /* JADX INFO: renamed from: у04430443у04430443у, reason: contains not printable characters */
    public static int m21570443044304430443() {
        return 1;
    }

    /* JADX INFO: renamed from: уу0443у04430443у, reason: contains not printable characters */
    public static int m2158044304430443() {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    @Override // rrdmyaixwdidvtq.AbstractC0073
    @SuppressLint({"PrivateApi", "MissingPermission"})
    /* JADX INFO: renamed from: Ѥ0464046404640464ѤѤ */
    public Object mo19610464046404640464(Continuation<? super JsonArray> continuation) {
        C0110 c0110;
        if (continuation instanceof C0110) {
            c0110 = (C0110) continuation;
            int i = c0110.f349045304530453;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0110.f349045304530453 = i - Integer.MIN_VALUE;
                if (((f344044304430443 + m21570443044304430443()) * f344044304430443) % f346044304430443 != m2158044304430443()) {
                    f344044304430443 = 74;
                    f346044304430443 = 24;
                }
            } else {
                c0110 = new C0110(continuation);
            }
        } else {
            c0110 = new C0110(continuation);
        }
        Object objM209004230423042304230423 = c0110.f3480453045304530453;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0110.f349045304530453;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM209004230423042304230423);
            C0089 c0089 = this.f347045304530453;
            C0114[] c0114Arr = new C0114[24];
            C0058 c0058 = C0058.f80453045304530453;
            c0114Arr[0] = c0058.m1911042304230423();
            c0114Arr[1] = c0058.m190504230423();
            c0114Arr[2] = c0058.m18960423042304230423();
            c0114Arr[3] = c0058.m19220423();
            c0114Arr[4] = c0058.m190604230423();
            c0114Arr[5] = c0058.m19000423042304230423();
            c0114Arr[6] = c0058.m1897042304230423();
            c0114Arr[7] = c0058.m18950423042304230423();
            c0114Arr[8] = c0058.m191704230423();
            c0114Arr[9] = c0058.m1901042304230423();
            c0114Arr[10] = c0058.m191404230423();
            c0114Arr[11] = c0058.m19080423042304230423();
            c0114Arr[12] = c0058.m1909042304230423();
            int i3 = f344044304430443;
            if (((f3450443044304430443 + i3) * i3) % f346044304430443 != f3430443044304430443) {
                f344044304430443 = 43;
                f3430443044304430443 = 34;
            }
            c0114Arr[13] = c0058.m1903042304230423();
            c0114Arr[14] = c0058.m191904230423();
            c0114Arr[15] = c0058.m1916042304230423();
            c0114Arr[16] = c0058.m189304230423042304230423();
            c0114Arr[17] = c0058.m18940423042304230423();
            c0114Arr[18] = c0058.m19210423();
            c0114Arr[19] = c0058.m191304230423();
            c0114Arr[20] = c0058.m1898042304230423();
            c0114Arr[21] = c0058.m191804230423();
            c0114Arr[22] = c0058.m1902042304230423();
            c0114Arr[23] = c0058.m1910042304230423();
            List<? extends C0114<?>> listListOf = CollectionsKt.listOf(c0114Arr);
            c0110.f349045304530453 = 1;
            objM209004230423042304230423 = c0089.m209004230423042304230423(listListOf, c0110);
            if (objM209004230423042304230423 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM209004230423042304230423);
        }
        return new JsonArray(CollectionsKt.listOf(new C0066((C0076) objM209004230423042304230423).m1977043B043B043B043B(C0111.f351045304530453)));
    }
}
