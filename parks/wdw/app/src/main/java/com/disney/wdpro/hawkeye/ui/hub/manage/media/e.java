package com.disney.wdpro.hawkeye.ui.hub.manage.media;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJJ\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042'\u0010\u0011\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r¢\u0006\u0002\b\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00120\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/e;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;", "<init>", "()V", "Lkotlinx/coroutines/p0;", "coroutineScope", "", "debounceTime", "", "c", "(Lkotlinx/coroutines/p0;Ljava/lang/Long;)V", "", "tag", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/f2;", "a", "(Ljava/lang/String;Lkotlinx/coroutines/p0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/f2;", "", "jobMap", "Ljava/util/Map;", "Lkotlin/Function1;", "removeJobOnCompletion", "Lkotlin/jvm/functions/Function1;", "internalScope", "Lkotlinx/coroutines/p0;", "Ljava/lang/Long;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMASingleCoroutineJobManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MASingleCoroutineJobManager.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/MAStringMapSingleCoroutineJobManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
public final class e implements b {
    public static final int $stable = 8;

    @Nullable
    private Long debounceTime;

    @Nullable
    private p0 internalScope;

    @NotNull
    private final Map<String, f2> jobMap = new LinkedHashMap();

    @NotNull
    private final Function1<String, f2> removeJobOnCompletion = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.d
        public final Object invoke(Object obj) {
            return e.i(this.a, (String) obj);
        }
    };

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.MAStringMapSingleCoroutineJobManager$launchWithId$1$2", f = "MASingleCoroutineJobManager.kt", i = {0, 0, 0, 1}, l = {62, 63}, m = "invokeSuspend", n = {"$this$launch", "it", "$i$a$-let-MAStringMapSingleCoroutineJobManager$launchWithId$1$2$2", "$this$launch"}, s = {"L$0", "J$0", "I$0", "L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nMASingleCoroutineJobManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MASingleCoroutineJobManager.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/MAStringMapSingleCoroutineJobManager$launchWithId$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<p0, Continuation<? super Unit>, Object> $block;
        int I$0;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = e.this.new a(this.$block, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
        
            if (r10.invoke(r0, r9) == r1) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Long l = e.this.debounceTime;
            if (l != null) {
                if (l.longValue() <= 0) {
                    l = null;
                }
                if (l != null) {
                    long jLongValue = l.longValue();
                    this.L$0 = p0Var;
                    this.J$0 = jLongValue;
                    this.I$0 = 0;
                    this.label = 1;
                    if (z0.b(jLongValue, this) != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
            Function2<p0, Continuation<? super Unit>, Object> function2 = this.$block;
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(e eVar, String str, Throwable th) {
        eVar.removeJobOnCompletion.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f2 i(e eVar, String str) {
        f2 f2VarRemove;
        Intrinsics.checkNotNullParameter(str, "tag");
        synchronized (eVar.jobMap) {
            f2VarRemove = eVar.jobMap.remove(str);
        }
        return f2VarRemove;
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.media.b
    @NotNull
    public f2 a(@NotNull final String tag, @Nullable p0 coroutineScope, @NotNull Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> block) {
        f2 f2VarD;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (this.jobMap) {
            try {
                f2 f2Var = this.jobMap.get(tag);
                if (f2Var != null && f2Var.isActive()) {
                    f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                }
                if (coroutineScope == null) {
                    coroutineScope = this.internalScope;
                }
                if (coroutineScope != null) {
                    f2VarD = i.d(coroutineScope, (CoroutineContext) null, (r0) null, new a(block, null), 3, (Object) null);
                    if (f2VarD != null) {
                        this.jobMap.put(tag, f2VarD);
                        f2VarD.invokeOnCompletion(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.c
                            public final Object invoke(Object obj) {
                                return e.h(this.a, tag, (Throwable) obj);
                            }
                        });
                    }
                }
                throw new b.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return f2VarD;
    }

    @Override // com.disney.wdpro.hawkeye.ui.hub.manage.media.b
    public void c(@NotNull p0 coroutineScope, @Nullable Long debounceTime) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.internalScope = coroutineScope;
        this.debounceTime = debounceTime;
    }
}
