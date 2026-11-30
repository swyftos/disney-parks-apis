package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case;

import com.coroutines.InMobileRootLogCallback;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.h0;
import po0.k;
import qt.e;
import qt.f;
import qt.g;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ8\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J(\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010 \u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b \u0010!JB\u0010$\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\nH\u0086B¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/b;", "", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lfv/c;", "connectionReporter", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/c;Lfv/c;Lcom/disney/wdpro/analytics/o;)V", "", "vid", uy.c.GUEST_ID, "Lzt/b;", "device", "Lkotlinx/coroutines/p0;", "coroutineScope", "", "connectionTimeOutInMillis", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/a;", "d", "(Ljava/lang/String;Ljava/lang/String;Lzt/b;Lkotlinx/coroutines/p0;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lyt/a;", "mbpHub", "h", "(Ljava/lang/String;Ljava/lang/String;Lyt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqt/g;", "obtainedStatus", "g", "(Lqt/g;Lyt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceStatus", "", "f", "(Ljava/lang/String;Ljava/lang/String;Lqt/g;)V", "hub", "scope", "e", "(Ljava/lang/String;Lzt/b;Lyt/a;JLkotlinx/coroutines/p0;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lfv/c;", "Lcom/disney/wdpro/analytics/o;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMBPlusConnectionUsecase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMBPlusConnectionUsecase.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/HawkeyeMBPlusConnectionUsecase\n+ 2 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n38#2,2:182\n1#3:184\n*S KotlinDebug\n*F\n+ 1 HawkeyeMBPlusConnectionUsecase.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/HawkeyeMBPlusConnectionUsecase\n*L\n139#1:182,2\n*E\n"})
public final class b {
    public static final int $stable = 8;

    @NotNull
    private final fv.c connectionReporter;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headlessApi;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.HawkeyeMBPlusConnectionUsecase", f = "HawkeyeMBPlusConnectionUsecase.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {InMobileRootLogCallback.f6004420442, 86}, m = "connectToDevice", n = {"vid", uy.c.GUEST_ID, "device", "coroutineScope", "connectionTimeOutInMillis", "vid", uy.c.GUEST_ID, "device", "coroutineScope", "connectionResult", "connectionTimeOutInMillis"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0"}, v = 1)
    static final class a extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.d(null, null, null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.HawkeyeMBPlusConnectionUsecase", f = "HawkeyeMBPlusConnectionUsecase.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4}, l = {53, 54, 57, 58, 65}, m = "invoke", n = {"vid", "device", "hub", "scope", uy.c.GUEST_ID, "connectionTimeOutInMillis", "vid", "device", "hub", "scope", uy.c.GUEST_ID, "connectionStatus", "connectionTimeOutInMillis", "vid", "device", "hub", "scope", uy.c.GUEST_ID, "connectionStatus", "handshakeStage", "connectionTimeOutInMillis", "vid", "device", "hub", "scope", uy.c.GUEST_ID, "connectionStatus", "handshakeStage", "connectionTimeOutInMillis", "vid", "device", "hub", "scope", uy.c.GUEST_ID, "connectionTimeOutInMillis"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0"}, v = 1)
    static final class C0063b extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C0063b(Continuation<? super C0063b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.e(null, null, null, 0L, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.HawkeyeMBPlusConnectionUsecase", f = "HawkeyeMBPlusConnectionUsecase.kt", i = {0, 0}, l = {138}, m = "sanitizeBatteryStatus", n = {"obtainedStatus", "mbpHub"}, s = {"L$0", "L$1"}, v = 1)
    static final class c extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.g(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.HawkeyeMBPlusConnectionUsecase", f = "HawkeyeMBPlusConnectionUsecase.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {107, 110}, m = "updateMagicBandPlusInformation", n = {"vid", uy.c.GUEST_ID, "mbpHub", "vid", uy.c.GUEST_ID, "mbpHub", "currentDeviceStatusResult", "obtainedStatus"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class d extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.h(null, null, null, this);
        }
    }

    @Inject
    public b(@NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull fv.c cVar2, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(cVar, "headlessApi");
        Intrinsics.checkNotNullParameter(cVar2, "connectionReporter");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.headlessApi = cVar;
        this.connectionReporter = cVar2;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object d(String str, String str2, zt.b bVar, p0 p0Var, long j, Continuation<? super com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a> continuation) throws NoWhenBranchMatchedException {
        a aVar;
        String str3;
        zt.b bVar2;
        long j2;
        Object obj;
        p0 p0Var2;
        String str4 = str;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.label = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        a aVar2 = aVar;
        Object obj2 = aVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            this.connectionReporter.d(str4);
            com.disney.wdpro.hawkeye.headless.api.c cVar = this.headlessApi;
            aVar2.L$0 = str4;
            str3 = str2;
            aVar2.L$1 = str3;
            aVar2.L$2 = SpillingKt.nullOutSpilledVariable(bVar);
            aVar2.L$3 = SpillingKt.nullOutSpilledVariable(p0Var);
            aVar2.J$0 = j;
            aVar2.label = 1;
            Object objI = com.disney.wdpro.hawkeye.headless.api.c.i(cVar, p0Var, bVar, j, (zt.a) null, aVar2, 8, (Object) null);
            if (objI != coroutine_suspended) {
                bVar2 = bVar;
                j2 = j;
                obj = objI;
                p0Var2 = p0Var;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
            return obj2;
        }
        long j3 = aVar2.J$0;
        p0 p0Var3 = (p0) aVar2.L$3;
        bVar2 = (zt.b) aVar2.L$2;
        String str5 = (String) aVar2.L$1;
        String str6 = (String) aVar2.L$0;
        ResultKt.throwOnFailure(obj2);
        p0Var2 = p0Var3;
        obj = obj2;
        str3 = str5;
        str4 = str6;
        j2 = j3;
        Result.Success successA = ct.a.a((ju.a) obj);
        if (!(successA instanceof Result.Success)) {
            if (!(successA instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            fv.c cVar2 = this.connectionReporter;
            Result.Failure failure = (Result.Failure) successA;
            String message = failure.getException().getMessage();
            if (message == null) {
                message = "";
            }
            cVar2.b(str4, message);
            return new com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a.NotConnected(str4, failure.getException());
        }
        this.connectionReporter.e(str4);
        yt.a aVar3 = (yt.a) successA.getData();
        aVar2.L$0 = SpillingKt.nullOutSpilledVariable(str4);
        aVar2.L$1 = SpillingKt.nullOutSpilledVariable(str3);
        aVar2.L$2 = SpillingKt.nullOutSpilledVariable(bVar2);
        aVar2.L$3 = SpillingKt.nullOutSpilledVariable(p0Var2);
        aVar2.L$4 = SpillingKt.nullOutSpilledVariable(successA);
        aVar2.J$0 = j2;
        aVar2.label = 2;
        Object objH = h(str4, str3, aVar3, aVar2);
        return objH == coroutine_suspended ? coroutine_suspended : objH;
    }

    private final void f(String vid, String guestId, g deviceStatus) {
        this.connectionReporter.c(vid, guestId, deviceStatus != null ? new hv.a(String.valueOf(deviceStatus.c().a()), deviceStatus.f().b(), deviceStatus.f().c(), deviceStatus.f().a(), Boolean.valueOf(deviceStatus.c().b()), Boolean.valueOf(deviceStatus.d().d()), Boolean.valueOf(deviceStatus.d().h()), Boolean.valueOf(deviceStatus.e().a()), Boolean.valueOf(deviceStatus.d().e()), String.valueOf(deviceStatus.e().b()), Boolean.valueOf(deviceStatus.d().c()), Boolean.valueOf(deviceStatus.d().g()), Boolean.valueOf(deviceStatus.d().f())) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(g gVar, yt.a aVar, Continuation<? super g> continuation) {
        c cVar;
        g gVarB;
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
        Object objU = cVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objU);
            if (gVar.c().a() != 0) {
                return gVar;
            }
            com.disney.wdpro.hawkeye.headless.api.c cVar2 = this.headlessApi;
            cVar.L$0 = gVar;
            cVar.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
            cVar.label = 1;
            objU = cVar2.u(aVar, cVar);
            if (objU == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gVar = (g) cVar.L$0;
            ResultKt.throwOnFailure(objU);
        }
        g gVar2 = gVar;
        ju.a.a aVar2 = (ju.a) objU;
        if (aVar2 instanceof ju.a.a) {
            this.crashHelper.recordHandledException(new Exception(aVar2.a()));
        }
        e eVar = (e) ju.b.a(aVar2);
        if (eVar != null) {
            if (eVar.a() == 0) {
                eVar = null;
            }
            e eVar2 = eVar;
            if (eVar2 != null && (gVarB = g.b(gVar2, (String) null, eVar2, (g.b) null, (f) null, (g.a) null, 29, (Object) null)) != null) {
                return gVarB;
            }
        }
        return gVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, String str2, yt.a aVar, Continuation<? super com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a> continuation) throws NoWhenBranchMatchedException {
        d dVar;
        String str3;
        yt.a aVar2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.label = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objQ = dVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objQ);
            com.disney.wdpro.hawkeye.headless.api.c cVar = this.headlessApi;
            dVar.L$0 = str;
            dVar.L$1 = str2;
            dVar.L$2 = aVar;
            dVar.label = 1;
            objQ = cVar.q(aVar, dVar);
            if (objQ != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            aVar = (yt.a) dVar.L$2;
            str2 = (String) dVar.L$1;
            str = (String) dVar.L$0;
            ResultKt.throwOnFailure(objQ);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar2 = (yt.a) dVar.L$2;
            str2 = (String) dVar.L$1;
            str3 = (String) dVar.L$0;
            ResultKt.throwOnFailure(objQ);
        }
        g gVar = (g) objQ;
        Objects.toString(gVar);
        f(str3, str2, gVar);
        return new com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a.Connected(str3, aVar2, gVar);
        Result.Success successA = ct.a.a((ju.a) objQ);
        if (!(successA instanceof Result.Success)) {
            if (!(successA instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            Result.Failure failure = (Result.Failure) successA;
            Objects.toString(failure.getException());
            return new com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a.NotConnected(str, failure.getException());
        }
        g gVar2 = (g) successA.getData();
        dVar.L$0 = str;
        dVar.L$1 = str2;
        dVar.L$2 = aVar;
        dVar.L$3 = SpillingKt.nullOutSpilledVariable(successA);
        dVar.L$4 = SpillingKt.nullOutSpilledVariable(gVar2);
        dVar.label = 2;
        objQ = g(gVar2, aVar, dVar);
        if (objQ != coroutine_suspended) {
            yt.a aVar3 = aVar;
            str3 = str;
            aVar2 = aVar3;
            g gVar3 = (g) objQ;
            Objects.toString(gVar3);
            f(str3, str2, gVar3);
            return new com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a.Connected(str3, aVar2, gVar3);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:41:0x0138  */
    /* JADX WARN: Code duplicated, block: B:44:0x017b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Nullable
    public final Object e(@NotNull String str, @NotNull zt.b bVar, @Nullable yt.a aVar, long j, @NotNull p0 p0Var, @NotNull String str2, @NotNull Continuation<? super com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a> continuation) throws NoWhenBranchMatchedException {
        C0063b c0063b;
        p0 p0Var2;
        String str3;
        zt.b bVar2;
        String str4;
        long j2;
        yt.a aVar2;
        bu.a aVar3;
        p0 p0Var3;
        String str5;
        com.disney.wdpro.hawkeye.headless.agt.c cVar;
        Object objD;
        yt.a aVar4 = aVar;
        if (continuation instanceof C0063b) {
            c0063b = (C0063b) continuation;
            int i = c0063b.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0063b.label = i - Integer.MIN_VALUE;
            } else {
                c0063b = new C0063b(continuation);
            }
        } else {
            c0063b = new C0063b(continuation);
        }
        C0063b c0063b2 = c0063b;
        Object objB = c0063b2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0063b2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            if (aVar4 != null) {
                h0 h0VarB = aVar4.b();
                c0063b2.L$0 = str;
                c0063b2.L$1 = bVar;
                c0063b2.L$2 = aVar4;
                p0Var2 = p0Var;
                c0063b2.L$3 = p0Var2;
                str3 = str2;
                c0063b2.L$4 = str3;
                c0063b2.J$0 = j;
                c0063b2.label = 1;
                objB = k.B(h0VarB, c0063b2);
                if (objB != coroutine_suspended) {
                    bVar2 = bVar;
                    str4 = str;
                    j2 = j;
                }
            } else {
                c0063b2.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c0063b2.L$1 = SpillingKt.nullOutSpilledVariable(bVar);
                c0063b2.L$2 = SpillingKt.nullOutSpilledVariable(aVar4);
                c0063b2.L$3 = SpillingKt.nullOutSpilledVariable(p0Var);
                c0063b2.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                c0063b2.J$0 = j;
                c0063b2.label = 5;
                Object objD2 = d(str, str2, bVar, p0Var, j, c0063b2);
                if (objD2 != coroutine_suspended) {
                    return objD2;
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            j2 = c0063b2.J$0;
            String str6 = (String) c0063b2.L$4;
            p0 p0Var4 = (p0) c0063b2.L$3;
            yt.a aVar5 = (yt.a) c0063b2.L$2;
            bVar2 = (zt.b) c0063b2.L$1;
            str4 = (String) c0063b2.L$0;
            ResultKt.throwOnFailure(objB);
            str3 = str6;
            p0Var2 = p0Var4;
            aVar4 = aVar5;
        } else {
            if (i2 != 2) {
                if (i2 == 3 || i2 == 4) {
                } else if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objB);
                return objB;
            }
            j2 = c0063b2.J$0;
            aVar3 = (bu.a) c0063b2.L$5;
            str5 = (String) c0063b2.L$4;
            p0Var3 = (p0) c0063b2.L$3;
            aVar2 = (yt.a) c0063b2.L$2;
            bVar2 = (zt.b) c0063b2.L$1;
            str4 = (String) c0063b2.L$0;
            ResultKt.throwOnFailure(objB);
        }
        cVar = (com.disney.wdpro.hawkeye.headless.agt.c) objB;
        Objects.toString(aVar3);
        Objects.toString(cVar);
        if (Intrinsics.areEqual(aVar3, bu.a.a.INSTANCE) || cVar != com.disney.wdpro.hawkeye.headless.agt.c.READY) {
            c0063b2.L$0 = SpillingKt.nullOutSpilledVariable(str4);
            c0063b2.L$1 = SpillingKt.nullOutSpilledVariable(bVar2);
            c0063b2.L$2 = SpillingKt.nullOutSpilledVariable(aVar2);
            c0063b2.L$3 = SpillingKt.nullOutSpilledVariable(p0Var3);
            c0063b2.L$4 = SpillingKt.nullOutSpilledVariable(str5);
            c0063b2.L$5 = SpillingKt.nullOutSpilledVariable(aVar3);
            c0063b2.L$6 = SpillingKt.nullOutSpilledVariable(cVar);
            c0063b2.J$0 = j2;
            c0063b2.label = 4;
            zt.b bVar3 = bVar2;
            String str7 = str4;
            objD = d(str7, str5, bVar3, p0Var3, j2, c0063b2);
            if (objD != coroutine_suspended) {
                return objD;
            }
        } else {
            c0063b2.L$0 = SpillingKt.nullOutSpilledVariable(str4);
            c0063b2.L$1 = SpillingKt.nullOutSpilledVariable(bVar2);
            c0063b2.L$2 = SpillingKt.nullOutSpilledVariable(aVar2);
            c0063b2.L$3 = SpillingKt.nullOutSpilledVariable(p0Var3);
            c0063b2.L$4 = SpillingKt.nullOutSpilledVariable(str5);
            c0063b2.L$5 = SpillingKt.nullOutSpilledVariable(aVar3);
            c0063b2.L$6 = SpillingKt.nullOutSpilledVariable(cVar);
            c0063b2.J$0 = j2;
            c0063b2.label = 3;
            Object objH = h(str4, str5, aVar2, c0063b2);
            if (objH != coroutine_suspended) {
                return objH;
            }
        }
        return coroutine_suspended;
        bu.a aVar6 = (bu.a) objB;
        h0 h0VarA = aVar4.a();
        c0063b2.L$0 = str4;
        c0063b2.L$1 = bVar2;
        c0063b2.L$2 = aVar4;
        c0063b2.L$3 = p0Var2;
        c0063b2.L$4 = str3;
        c0063b2.L$5 = aVar6;
        c0063b2.J$0 = j2;
        c0063b2.label = 2;
        Object objB2 = k.B(h0VarA, c0063b2);
        if (objB2 != coroutine_suspended) {
            aVar2 = aVar4;
            aVar3 = aVar6;
            objB = objB2;
            p0Var3 = p0Var2;
            str5 = str3;
            cVar = (com.disney.wdpro.hawkeye.headless.agt.c) objB;
            Objects.toString(aVar3);
            Objects.toString(cVar);
            if (Intrinsics.areEqual(aVar3, bu.a.a.INSTANCE)) {
                c0063b2.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                c0063b2.L$1 = SpillingKt.nullOutSpilledVariable(bVar2);
                c0063b2.L$2 = SpillingKt.nullOutSpilledVariable(aVar2);
                c0063b2.L$3 = SpillingKt.nullOutSpilledVariable(p0Var3);
                c0063b2.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                c0063b2.L$5 = SpillingKt.nullOutSpilledVariable(aVar3);
                c0063b2.L$6 = SpillingKt.nullOutSpilledVariable(cVar);
                c0063b2.J$0 = j2;
                c0063b2.label = 4;
                zt.b bVar4 = bVar2;
                String str8 = str4;
                objD = d(str8, str5, bVar4, p0Var3, j2, c0063b2);
                if (objD != coroutine_suspended) {
                    return objD;
                }
            } else {
                c0063b2.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                c0063b2.L$1 = SpillingKt.nullOutSpilledVariable(bVar2);
                c0063b2.L$2 = SpillingKt.nullOutSpilledVariable(aVar2);
                c0063b2.L$3 = SpillingKt.nullOutSpilledVariable(p0Var3);
                c0063b2.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                c0063b2.L$5 = SpillingKt.nullOutSpilledVariable(aVar3);
                c0063b2.L$6 = SpillingKt.nullOutSpilledVariable(cVar);
                c0063b2.J$0 = j2;
                c0063b2.label = 4;
                zt.b bVar5 = bVar2;
                String str9 = str4;
                objD = d(str9, str5, bVar5, p0Var3, j2, c0063b2);
                if (objD != coroutine_suspended) {
                    return objD;
                }
            }
        }
        return coroutine_suspended;
    }
}
