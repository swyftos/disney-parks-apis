package rk0;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.c0;
import po0.i;
import po0.j;
import po0.j0;
import po0.k;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0001\rB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00140\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lrk0/e;", "", "Lkotlinx/coroutines/p0;", "scope", "Lpo0/i;", "Lsi0/c;", "flow", "<init>", "(Lkotlinx/coroutines/p0;Lpo0/i;)V", "", "d", "()V", "f", "a", "Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "b", "Lkotlinx/coroutines/f2;", "timeoutJob", "Lpo0/c0;", "Lrk0/e$a;", "c", "Lpo0/c0;", "timeoutFlow", "Lpo0/i;", "e", "()Lpo0/i;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNetworkIndicatorManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/NetworkIndicatorManager\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n49#2:60\n51#2:64\n46#3:61\n51#3:63\n105#4:62\n1#5:65\n*S KotlinDebug\n*F\n+ 1 NetworkIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/NetworkIndicatorManager\n*L\n35#1:60\n35#1:64\n35#1:61\n35#1:63\n35#1:62\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final p0 scope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private f2 timeoutJob;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final c0<a> timeoutFlow;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final i<a> flow;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lrk0/e$a;", "", "<init>", "(Ljava/lang/String;I)V", OfficeOpenXMLExtended.SECURITY_NONE, "Connected", "Disconnected", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum a {
        None,
        Connected,
        Disconnected;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[si0.c.values().length];
            try {
                iArr[si0.c.Offline.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[si0.c.Connected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[si0.c.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lsi0/c;", "it", "", "<anonymous>", "(Lsi0/c;)Z"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.NetworkIndicatorManager$flow$1", f = "NetworkIndicatorManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<si0.c, Continuation<? super Boolean>, Object> {
        int o;
        /* synthetic */ Object p;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(si0.c cVar, Continuation<? super Boolean> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(continuation);
            cVar.p = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((si0.c) this.p) == si0.c.Connected);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class d implements i<a> {
        final /* synthetic */ i a;
        final /* synthetic */ e b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 NetworkIndicatorManager.kt\ncom/salesforce/android/smi/ui/internal/common/domain/NetworkIndicatorManager\n*L\n1#1,49:1\n50#2:50\n36#3,13:51\n*E\n"})
        public static final class a<T> implements j {
            final /* synthetic */ j a;
            final /* synthetic */ e b;

            /* JADX INFO: renamed from: rk0.e$d$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.NetworkIndicatorManager$special$$inlined$map$1$2", f = "NetworkIndicatorManager.kt", i = {}, l = {JPAKEParticipant.STATE_KEY_CALCULATED}, m = "emit", n = {}, s = {}, v = 1)
            public static final class C0040a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0040a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(j jVar, e eVar) {
                this.a = jVar;
                this.b = eVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) throws NoWhenBranchMatchedException {
                C0040a c0040a;
                a aVar;
                if (continuation instanceof C0040a) {
                    c0040a = (C0040a) continuation;
                    int i = c0040a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0040a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0040a = new C0040a(continuation);
                    }
                } else {
                    c0040a = new C0040a(continuation);
                }
                Object obj2 = c0040a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0040a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    j jVar = this.a;
                    int i3 = b.a[((si0.c) obj).ordinal()];
                    if (i3 == 1) {
                        this.b.d();
                        aVar = a.Disconnected;
                    } else if (i3 == 2) {
                        this.b.f();
                        aVar = a.Connected;
                    } else {
                        if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        aVar = a.None;
                    }
                    c0040a.p = 1;
                    if (jVar.emit(aVar, c0040a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public d(i iVar, e eVar) {
            this.a = iVar;
            this.b = eVar;
        }

        public Object collect(j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: rk0.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.NetworkIndicatorManager$startTimeout$1", f = "NetworkIndicatorManager.kt", i = {}, l = {25, 26}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0041e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;

        C0041e(Continuation<? super C0041e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e.this.new C0041e(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
        
            if (r6.emit(r1, r5) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.o = 1;
                if (z0.b(3000L, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            c0 c0Var = e.this.timeoutFlow;
            a aVar = a.None;
            this.o = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public e(@NotNull p0 p0Var, @NotNull i<? extends si0.c> iVar) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        Intrinsics.checkNotNullParameter(iVar, "flow");
        this.scope = p0Var;
        i iVarB = j0.b(0, 0, (oo0.a) null, 7, (Object) null);
        this.timeoutFlow = iVarB;
        this.flow = k.S(new i[]{new d(k.v(iVar, new c(null)), this), iVarB});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        f2 f2Var = this.timeoutJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            Unit unit = Unit.INSTANCE;
        }
        this.timeoutJob = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        d();
        this.timeoutJob = kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new C0041e(null), 3, (Object) null);
    }

    @NotNull
    public final i<a> e() {
        return this.flow;
    }
}
