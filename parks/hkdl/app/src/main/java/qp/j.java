package qp;

import android.os.Bundle;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.h0;
import com.disney.wdpro.httpclient.i0;
import java.util.List;
import js.a0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import mv.o;
import qt.m;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 a2\u00020\u0001:\u0001bJ\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u0018J\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u0018J\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u0018J\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u0018J\u001d\u0010 \u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\u0018J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010\u0018J\r\u0010&\u001a\u00020\b¢\u0006\u0004\b&\u0010\u0018J\r\u0010'\u001a\u00020\b¢\u0006\u0004\b'\u0010\u0018J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0014¢\u0006\u0004\b+\u0010\u0016J\u001d\u0010.\u001a\u00020\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u0010\u0018J\u001f\u00101\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b1\u0010!J\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0018J/\u00107\u001a\u00020\b2\u0006\u00104\u001a\u0002032\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b7\u00108R\u0014\u00109\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00030J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010$R\u0016\u0010V\u001a\u00020T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010$R\"\u0010X\u001a\u00020W8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006c"}, d2 = {"Lqp/j;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/m0;", "Lsp/a;", "b0", "()Landroidx/lifecycle/m0;", "Landroid/os/Bundle;", "outState", "", "h0", "(Landroid/os/Bundle;)V", "savedInstanceState", "g0", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "o0", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "state", "x0", "(Lsp/a;)V", "", "s0", "()Ljava/lang/String;", "v0", "()V", "w0", "j0", "r0", "a0", "t0", "facilityId", "confirmationNumber", "W", "(Ljava/lang/String;Ljava/lang/String;)V", "y0", "(Ljava/lang/String;)V", "Z", "Y", "X", "f0", "Lhq/b;", "d0", "()Lhq/b;", "c0", "Lkotlin/Function0;", "block", "i0", "(Lkotlin/jvm/functions/Function0;)V", "e0", "u0", "l0", "Llq/a;", "errorType", "errorTypeId", HKDLProfileWebServices.WEB_MESSAGE_PARAM_ERROR_DESCRIPTION, "m0", "(Llq/a;Ljava/lang/String;Ljava/lang/String;)V", "checkInSession", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lqt/m;", "syncFacilityManager", "Lqt/m;", "Ljs/a0;", "mealPeriodRepository", "Ljs/a0;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/commons/n;", "appConfiguration", "Lcom/disney/wdpro/commons/n;", "Laq/a;", "activityStateLiveData", "Laq/a;", "Lsp/b;", "checkInStep", "Lsp/b;", "getCheckInStep", "()Lsp/b;", "p0", "(Lsp/b;)V", "", "isFirstCallToSubmitService", "isFirstCallToCancelWalkUpService", "", "lastUserInteractionMillis", "J", "getLastUserInteractionMillis$dinecheckin_release", "()J", "q0", "(J)V", "Lyq/a;", "walkUpResponse", "Lyq/a;", "Companion", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j extends r1 {
    private final aq.a<sp.a> activityStateLiveData;
    private final n appConfiguration;
    private final AuthenticationManager authenticationManager;
    private final CheckInSession checkInSession;
    private sp.b checkInStep;
    private boolean isFirstCallToCancelWalkUpService;
    private boolean isFirstCallToSubmitService;
    private long lastUserInteractionMillis;
    private final a0 mealPeriodRepository;
    private final m syncFacilityManager;
    private final x time;
    private yq.a walkUpResponse;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$cancelWalkUp$1", f = "DineCheckInActivityViewModel.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $confirmationNumber;
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$confirmationNumber = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j.this.new b(this.$facilityId, this.$confirmationNumber, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            j jVar;
            sp.a.f fVar;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    j.O(j.this);
                    gq.d.a(j.this.appConfiguration);
                    wq.a aVar = wq.a.MOBILE_APP;
                    this.label = 1;
                    throw null;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                j.this.x0(sp.a.C0127a.INSTANCE);
                jVar = j.this;
                fVar = new sp.a.f(false);
                jVar.x0(fVar);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    if (j.this.isFirstCallToCancelWalkUpService) {
                        j.this.isFirstCallToCancelWalkUpService = false;
                        j.I(j.this);
                        throw null;
                    }
                    j.this.x0(new sp.a.c(th));
                    jVar = j.this;
                    fVar = new sp.a.f(false);
                } catch (Throwable th2) {
                    j.this.x0(new sp.a.f(false));
                    throw th2;
                }
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$fetchMealPeriod$1", f = "DineCheckInActivityViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j.this.new c(continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            List<MealPeriod> list;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<MealPeriod> listA = j.this.mealPeriodRepository.a(j.this.checkInSession.s().getId(), j.this.time.h());
            ln0.g gVar = listA instanceof ln0.g ? (ln0.g) listA : null;
            if (gVar != null && gVar.z0() && (list = listA) != null && !list.isEmpty()) {
                CheckInSession checkInSession = j.this.checkInSession;
                String mealType = ((MealPeriod) ((ln0.g) listA).get(0)).getMealType();
                Intrinsics.checkNotNullExpressionValue(mealType, "getMealType(...)");
                checkInSession.f0(mealType);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$submitWalkUp$1", f = "DineCheckInActivityViewModel.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            h0 h0Var;
            List<h0.a> errors;
            h0.a aVar;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    j jVar = j.this;
                    j.O(jVar);
                    j.this.checkInSession.a(mv.b.a(j.this.authenticationManager));
                    this.L$0 = jVar;
                    this.label = 1;
                    throw null;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j jVar2 = (j) this.L$0;
                ResultKt.throwOnFailure(obj);
                jVar2.walkUpResponse = (yq.a) obj;
                if (j.this.walkUpResponse != null) {
                    j.L(j.this);
                    yq.a unused = j.this.walkUpResponse;
                    throw null;
                }
                j.L(j.this);
                h.a(null, null, null, 3, null);
                j.n0(j.this, lq.a.Unknown, null, null, 6, null);
                j.this.x0(new sp.a.f(false));
                return Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    i0 i0Var = th instanceof i0 ? th : null;
                    String strC = (i0Var == null || (h0Var = (h0) i0Var.b()) == null || (errors = h0Var.getErrors()) == null || (aVar = (h0.a) CollectionsKt.first(errors)) == null) ? null : aVar.c();
                    j.this.m0(lq.a.SubmitWalkUp, strC, o.a(th));
                    if (!j.this.isFirstCallToSubmitService) {
                        j.I(j.this);
                        throw null;
                    }
                    if (Intrinsics.areEqual(strC, "WAIT_TIMES_CAPACITY_ERROR")) {
                        j.I(j.this);
                        throw null;
                    }
                    if (Intrinsics.areEqual(strC, "WAIT_TIMES_LOCATION_CLOSED")) {
                        j.I(j.this);
                        throw null;
                    }
                    j.this.isFirstCallToSubmitService = false;
                    j.I(j.this);
                    throw null;
                } catch (Throwable th2) {
                    j.this.x0(new sp.a.f(false));
                    throw th2;
                }
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.DineCheckInActivityViewModel$trackAnalyticsActionCancel$1", f = "DineCheckInActivityViewModel.kt", i = {}, l = {396}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $confirmationNumber;
        final /* synthetic */ String $facilityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, String str2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$facilityId = str;
            this.$confirmationNumber = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j.this.new e(this.$facilityId, this.$confirmationNumber, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    j.O(j.this);
                    mv.b.a(j.this.authenticationManager);
                    Boxing.boxBoolean(true);
                    this.label = 1;
                    throw null;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                m.e eVarJ = j.this.syncFacilityManager.j(this.$facilityId);
                CollectionsKt.emptyList();
                if (eVarJ.isSuccess()) {
                    Intrinsics.checkNotNullExpressionValue(j.this.mealPeriodRepository.a(this.$facilityId, j.this.time.h()), "findByFacilityIdAndDateTime(...)");
                }
                j.K(j.this);
                throw null;
            } catch (Throwable unused) {
                return Unit.INSTANCE;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final /* synthetic */ vp.a I(j jVar) {
        jVar.getClass();
        return null;
    }

    public static final /* synthetic */ pp.a K(j jVar) {
        jVar.getClass();
        return null;
    }

    public static final /* synthetic */ h L(j jVar) {
        jVar.getClass();
        return null;
    }

    public static final /* synthetic */ com.disney.wdpro.dinecheckin.service.manager.a O(j jVar) {
        jVar.getClass();
        return null;
    }

    private final void e0() {
        String completionDeepLink = this.checkInSession.getCompletionDeepLink();
        if (completionDeepLink != null && completionDeepLink.length() != 0) {
            throw null;
        }
    }

    private final void i0(Function0<Unit> block) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(j jVar) {
        jVar.activityStateLiveData.setValue(sp.a.g.INSTANCE);
        return Unit.INSTANCE;
    }

    private final void l0() {
        new lq.b.a(null, null, this.checkInSession.p(), Integer.valueOf(this.checkInSession.l()), this.checkInSession.getQuestionnaireType().name(), Boolean.valueOf(this.checkInSession.S()), 3, null);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(lq.a errorType, String errorTypeId, String errorDescription) {
        String strP = this.checkInSession.p();
        int iL = this.checkInSession.l();
        new lq.b.C0097b(null, null, errorType, errorDescription, strP, Integer.valueOf(iL), this.checkInSession.getQuestionnaireType().name(), this.checkInSession.S(), errorTypeId, 3, null);
        throw null;
    }

    static /* synthetic */ void n0(j jVar, lq.a aVar, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        jVar.m0(aVar, str, str2);
    }

    private final void u0(String facilityId, String confirmationNumber) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new e(facilityId, confirmationNumber, null), 3, (Object) null);
    }

    public final void W(String facilityId, String confirmationNumber) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        x0(new sp.a.f(true));
        u0(gq.k.a(facilityId, Facility.FacilityDataType.DINING), confirmationNumber);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new b(facilityId, confirmationNumber, null), 3, (Object) null);
    }

    public final void X() {
        this.checkInSession.b();
        d0();
        throw null;
    }

    public final void Y() {
        X();
        e0();
    }

    public final void Z() {
        this.checkInSession.b();
        throw null;
    }

    public final void a0() {
        kotlinx.coroutines.i.d(s1.a(this), g1.b(), (r0) null, new c(null), 2, (Object) null);
    }

    public final m0<sp.a> b0() {
        return this.activityStateLiveData;
    }

    public final String c0() {
        return this.checkInSession.r();
    }

    public final hq.b d0() {
        return this.checkInSession.getQuestionnaireType();
    }

    public final void f0() {
        throw null;
    }

    public final void g0(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        this.lastUserInteractionMillis = savedInstanceState.getLong("LAST_INTERACTION_TIME_KEY");
    }

    public final void h0(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putLong("LAST_INTERACTION_TIME_KEY", this.lastUserInteractionMillis);
    }

    public final void j0() {
        i0(new Function0() { // from class: qp.i
            public final Object invoke() {
                return j.k0(this.a);
            }
        });
    }

    public final void o0(CheckInSession source) {
        Intrinsics.checkNotNullParameter(source, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        this.checkInSession.c(source);
    }

    public final void p0(sp.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.checkInStep = bVar;
    }

    public final void q0(long j) {
        this.lastUserInteractionMillis = j;
    }

    public final void r0() {
        this.checkInSession.w();
        throw null;
    }

    public final String s0() {
        throw null;
    }

    public final void t0() {
        x0(new sp.a.f(true));
        l0();
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new d(null), 3, (Object) null);
    }

    public final void v0() {
        throw null;
    }

    public final void w0() {
        throw null;
    }

    public final void x0(sp.a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.activityStateLiveData.setValue(state);
    }

    public final void y0(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        throw null;
    }
}
