package pv;

import android.content.Context;
import android.location.Location;
import com.newrelic.agent.android.NewRelic;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lpv/t;", "Lqm/o;", "Landroid/content/Context;", "appContext", "", "newRelicToken", "appVersion", "buildInfo", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lb30/k;", "geofencePolygonVerticesProviderImpl", "", "sessionAttributes", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/l0;Lcom/disney/wdpro/commons/monitor/l;Lb30/k;Ljava/util/Map;)V", "key", "value", "", "setAttribute", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/commons/monitor/l;", "Lb30/k;", "Lkotlinx/coroutines/p0;", "localScope", "Lkotlinx/coroutines/p0;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class t extends qm.o {
    private final b30.k geofencePolygonVerticesProviderImpl;
    private final p0 localScope;
    private final com.disney.wdpro.commons.monitor.l locationMonitor;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hkdl.HKDLNewRelicCrashHelper$setAttribute$2", f = "HKDLNewRelicCrashHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<String> $attValue;
        final /* synthetic */ String $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Ref.ObjectRef<String> objectRef, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$attValue = objectRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$key, this.$attValue, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NewRelic.setAttribute(this.$key, (String) this.$attValue.element);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context, String str, String str2, String str3, l0 l0Var, com.disney.wdpro.commons.monitor.l lVar, b30.k kVar, Map<String, String> map) {
        super(context, str, str2, str3, l0Var, map);
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(str, "newRelicToken");
        Intrinsics.checkNotNullParameter(str2, "appVersion");
        Intrinsics.checkNotNullParameter(str3, "buildInfo");
        Intrinsics.checkNotNullParameter(l0Var, "ioDispatcher");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(kVar, "geofencePolygonVerticesProviderImpl");
        Intrinsics.checkNotNullParameter(map, "sessionAttributes");
        this.locationMonitor = lVar;
        this.geofencePolygonVerticesProviderImpl = kVar;
        this.localScope = q0.a(l0Var);
    }

    @Override // qm.n
    public void setAttribute(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = value;
        if (Intrinsics.areEqual(key, "wifiLat") || Intrinsics.areEqual(key, "wifiLong")) {
            b30.k kVar = this.geofencePolygonVerticesProviderImpl;
            Location locationB = this.locationMonitor.b(true);
            Intrinsics.checkNotNullExpressionValue(locationB, "getLastKnownLocation(...)");
            Location locationA = kVar.a(locationB);
            if (Intrinsics.areEqual(key, "wifiLat")) {
                value = String.valueOf(locationA != null ? Double.valueOf(locationA.getLatitude()) : null);
            } else if (Intrinsics.areEqual(key, "wifiLong")) {
                value = String.valueOf(locationA != null ? Double.valueOf(locationA.getLongitude()) : null);
            }
            objectRef.element = value;
        }
        kotlinx.coroutines.i.d(this.localScope, (CoroutineContext) null, (r0) null, new a(key, objectRef, null), 3, (Object) null);
    }
}
