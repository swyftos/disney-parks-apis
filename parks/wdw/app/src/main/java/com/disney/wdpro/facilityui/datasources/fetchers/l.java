package com.disney.wdpro.facilityui.datasources.fetchers;

import androidx.lifecycle.n0;
import androidx.lifecycle.q1;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.PinsAdapter;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.facilityui.util.m0;
import com.squareup.otto.Bus;
import java.util.Arrays;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/fetchers/l;", "", "Lcom/disney/wdpro/facilityui/manager/p;", "facilityManager", "Lcom/squareup/otto/Bus;", "bus", "<init>", "(Lcom/disney/wdpro/facilityui/manager/p;Lcom/squareup/otto/Bus;)V", "", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "facilityDataTypes", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/event/g;", "e", "([Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;)Landroidx/lifecycle/m0;", "", "facilityId", "f", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/manager/p;", "Lcom/squareup/otto/Bus;", "Lcom/disney/wdpro/facilityui/util/m0;", "schedulesLiveData", "Lcom/disney/wdpro/facilityui/util/m0;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG;

    @NotNull
    private final Bus bus;

    @NotNull
    private final p facilityManager;

    @NotNull
    private final m0 schedulesLiveData;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.datasources.fetchers.l$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/fetchers/l$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return l.TAG;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/lifecycle/n0;", "Lcom/disney/wdpro/facilityui/event/g;", "kotlin.jvm.PlatformType", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.fetchers.SchedulesFetcher$fetchSchedules$1", f = "SchedulesFetcher.kt", i = {0}, l = {PinsAdapter.ITEM_YOUR_PIN_HEADER}, m = "invokeSuspend", n = {"$this$liveData"}, s = {"L$0"}, v = 1)
    static final class b extends SuspendLambda implements Function2<n0<com.disney.wdpro.facilityui.event.g>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Facility.FacilityDataType[] $facilityDataTypes;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Facility.FacilityDataType[] facilityDataTypeArr, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$facilityDataTypes = facilityDataTypeArr;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<com.disney.wdpro.facilityui.event.g> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = l.this.new b(this.$facilityDataTypes, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p pVar = l.this.facilityManager;
                String strA = l.INSTANCE.a();
                Facility.FacilityDataType[] facilityDataTypeArr = this.$facilityDataTypes;
                pVar.o(strA, (Facility.FacilityDataType[]) Arrays.copyOf(facilityDataTypeArr, facilityDataTypeArr.length));
                m0 m0Var = l.this.schedulesLiveData;
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.label = 1;
                if (n0Var.a(m0Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/n0;", "Lcom/disney/wdpro/facilityui/event/g;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.fetchers.SchedulesFetcher$fetchTodaySchedules$1", f = "SchedulesFetcher.kt", i = {0, 0}, l = {41}, m = "invokeSuspend", n = {"$this$liveData", "schedulesEventSubscriber"}, s = {"L$0", "L$1"}, v = 1)
    static final class c extends SuspendLambda implements Function2<n0<com.disney.wdpro.facilityui.event.g>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $facilityId;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$facilityId = str;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<com.disney.wdpro.facilityui.event.g> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = l.this.new c(this.$facilityId, continuation);
            cVar.L$0 = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                m0 m0Var = new m0(l.this.bus);
                l.this.facilityManager.t(this.$facilityId);
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.L$1 = SpillingKt.nullOutSpilledVariable(m0Var);
                this.label = 1;
                if (n0Var.a(m0Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    static {
        String simpleName = l.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    @Inject
    public l(@NotNull p pVar, @NotNull Bus bus) {
        Intrinsics.checkNotNullParameter(pVar, "facilityManager");
        Intrinsics.checkNotNullParameter(bus, "bus");
        this.facilityManager = pVar;
        this.bus = bus;
        this.schedulesLiveData = new m0(bus);
    }

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.g> e(@NotNull Facility.FacilityDataType... facilityDataTypes) {
        Intrinsics.checkNotNullParameter(facilityDataTypes, "facilityDataTypes");
        return q1.e(androidx.lifecycle.i.c((CoroutineContext) null, 0L, new b(facilityDataTypes, null), 3, (Object) null));
    }

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.facilityui.event.g> f(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return androidx.lifecycle.i.c((CoroutineContext) null, 0L, new c(facilityId, null), 3, (Object) null);
    }
}
