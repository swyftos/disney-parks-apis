package com.disney.wdpro.park.contentsquare;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import javax.inject.Singleton;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ-\u0010\u0015\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/park/contentsquare/a;", "Lkm/b;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/contentsquare/k;", "screenMappingsProvider", "Lcom/disney/wdpro/park/contentsquare/h;", "enablementPolicy", "Lcom/disney/wdpro/park/contentsquare/c;", "sdk", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/park/contentsquare/k;Lcom/disney/wdpro/park/contentsquare/h;Lcom/disney/wdpro/park/contentsquare/c;)V", "", "init", "()V", "onLogin", "onLogout", "", "screenKey", "dynamicScreenKey", "dynamicScreenId", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "Lcom/disney/wdpro/park/contentsquare/k;", "Lcom/disney/wdpro/park/contentsquare/h;", "Lcom/disney/wdpro/park/contentsquare/c;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "getScope$park_lib_release", "()Lkotlinx/coroutines/p0;", "setScope$park_lib_release", "(Lkotlinx/coroutines/p0;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isEnabled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements km.b {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final h enablementPolicy;

    @NotNull
    private final AtomicBoolean isEnabled;

    @NotNull
    private p0 scope;

    @NotNull
    private final k screenMappingsProvider;

    @NotNull
    private final c sdk;

    /* JADX INFO: renamed from: com.disney.wdpro.park.contentsquare.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.contentsquare.ContentSquareScreenReporter$init$1", f = "ContentSquareScreenReporter.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0004a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C0004a(Continuation<? super C0004a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0004a(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                h hVar = a.this.enablementPolicy;
                this.label = 1;
                obj = hVar.a(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            a.this.isEnabled.getAndSet(zBooleanValue);
            if (zBooleanValue) {
                a.this.sdk.a(a.this.context);
                a.this.sdk.c();
            } else {
                a.this.sdk.stopTracking();
                a.this.sdk.d();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public a(@NotNull Context context, @NotNull k kVar, @NotNull h hVar, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kVar, "screenMappingsProvider");
        Intrinsics.checkNotNullParameter(hVar, "enablementPolicy");
        Intrinsics.checkNotNullParameter(cVar, "sdk");
        this.context = context;
        this.screenMappingsProvider = kVar;
        this.enablementPolicy = hVar;
        this.sdk = cVar;
        this.scope = q0.a(g1.b().plus(b3.b((f2) null, 1, (Object) null)));
        this.isEnabled = new AtomicBoolean(false);
    }

    public void a(@Nullable String screenKey, @Nullable String dynamicScreenKey, @Nullable String dynamicScreenId) {
        if (this.isEnabled.get()) {
            String strA = null;
            if (dynamicScreenKey != null && dynamicScreenId != null) {
                String strA2 = this.screenMappingsProvider.a(dynamicScreenKey);
                if (strA2 != null) {
                    strA = StringsKt.replace$default(strA2, "{{id}}", dynamicScreenId, false, 4, (Object) null);
                }
            } else if (screenKey != null) {
                strA = this.screenMappingsProvider.a(screenKey);
            }
            if (strA != null) {
                this.sdk.send(strA);
            }
        }
    }

    public void init() {
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new C0004a(null), 3, (Object) null);
    }

    public void onLogin() {
        init();
    }

    public void onLogout() {
        init();
    }
}
