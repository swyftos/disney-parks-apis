package com.contentsquare.android.sdk;

import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nAppLifeCycleAgent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppLifeCycleAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/AppLifeCycleAgent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1#2:92\n1855#3,2:93\n*S KotlinDebug\n*F\n+ 1 AppLifeCycleAgent.kt\ncom/contentsquare/android/internal/core/telemetry/agent/AppLifeCycleAgent\n*L\n56#1:93,2\n*E\n"})
public final class D implements InterfaceC0132a7 {

    @NotNull
    public final F a;

    @NotNull
    public final C0182f7 b;

    @NotNull
    public final CoroutineScope c;
    public boolean d;

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.AppLifeCycleAgent", f = "AppLifeCycleAgent.kt", i = {0}, l = {53, 55}, m = "collect", n = {"this"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {
        public D a;
        public /* synthetic */ Object b;
        public int d;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return D.this.b(this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.AppLifeCycleAgent$reset$1", f = "AppLifeCycleAgent.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return D.this.new b(continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return D.this.new b((Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                C0182f7 c0182f7 = D.this.b;
                this.a = 1;
                if (c0182f7.clear() == coroutine_suspended) {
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

    @DebugMetadata(c = "com.contentsquare.android.internal.core.telemetry.agent.AppLifeCycleAgent", f = "AppLifeCycleAgent.kt", i = {0}, l = {74}, m = "stop", n = {"this"}, s = {"L$0"})
    public static final class c extends ContinuationImpl {
        public D a;
        public /* synthetic */ Object b;
        public int d;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return D.this.a(this);
        }
    }

    public D(F f, C0182f7 c0182f7) {
        CoroutineDispatcher io = Dispatchers.getIO();
        Intrinsics.checkNotNullParameter(f, "appEventCollector");
        Intrinsics.checkNotNullParameter(c0182f7, "eventStorage");
        Intrinsics.checkNotNullParameter(io, "dispatcher");
        this.a = f;
        this.b = c0182f7;
        this.c = CoroutineScopeKt.CoroutineScope(io);
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @NotNull
    public final int a() {
        return this.d ? 1 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b A[LOOP:0: B:25:0x0065->B:27:0x006b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @Nullable
    public final Object b(@NotNull Continuation<? super JSONObject> continuation) {
        a aVar;
        JSONObject jSONObject;
        Iterator it;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        if (i2 != 0) {
            if (i2 == 1) {
                this = aVar.a;
                ResultKt.throwOnFailure(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            jSONObject = new JSONObject();
            it = ((List) objA).iterator();
            while (it.hasNext()) {
                ((com.contentsquare.android.internal.core.telemetry.event.a) it.next()).a(jSONObject);
            }
            return jSONObject;
        }
        ResultKt.throwOnFailure(objA);
        if (this.d) {
            aVar.a = this;
            aVar.d = 1;
            if (a(aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0182f7 c0182f7 = this.b;
        aVar.a = null;
        aVar.d = 2;
        objA = c0182f7.a(aVar);
        if (objA == coroutine_suspended) {
            return coroutine_suspended;
        }
        jSONObject = new JSONObject();
        it = ((List) objA).iterator();
        while (it.hasNext()) {
            ((com.contentsquare.android.internal.core.telemetry.event.a) it.next()).a(jSONObject);
        }
        return jSONObject;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    public final void c() {
        BuildersKt.launch$default(this.c, (CoroutineContext) null, (CoroutineStart) null, new b(null), 3, (Object) null);
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    public final void start() {
        if (this.d || !C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.TELEMETRY_LIFECYCLE)) {
            return;
        }
        this.d = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @Nullable
    public final Object a(@NotNull Continuation<? super Unit> continuation) {
        c cVar;
        Object objA;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.d = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.d) {
                F f = this.a;
                List<? extends com.contentsquare.android.internal.core.telemetry.event.a> list = CollectionsKt.toList(f.b.values());
                f.b.clear();
                cVar.a = this;
                cVar.d = 1;
                if (list.isEmpty() || (objA = this.b.a(list, (Continuation<? super Unit>) cVar)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objA = Unit.INSTANCE;
                }
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = cVar.a;
        ResultKt.throwOnFailure(obj);
        this.d = false;
        return Unit.INSTANCE;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0132a7
    @NotNull
    public final EnumC0194h b() {
        return EnumC0194h.APP_EVENT;
    }
}
