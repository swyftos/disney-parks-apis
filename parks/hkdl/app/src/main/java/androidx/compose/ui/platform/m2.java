package androidx.compose.ui.platform;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\b\u001a\u00020\u0004*\u00020\u00002'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0086@¢\u0006\u0004\b\b\u0010\t\u001aG\u0010\u000e\u001a\u00020\u0004*\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2'\u0010\r\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0082@¢\u0006\u0004\b\u000e\u0010\u000f\"\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/platform/l2;", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/o2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "b", "(Landroidx/compose/ui/platform/l2;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw2/r1;", "Landroidx/compose/ui/platform/b1;", "chainedInterceptor", "session", "c", "(Lw2/r1;Landroidx/compose/ui/platform/b1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lk1/g2;", "a", "Lk1/g2;", "LocalChainedPlatformTextInputInterceptor", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformTextInputModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/PlatformTextInputModifierNodeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,252:1\n1#2:253\n75#3:254\n1282#4,6:255\n*S KotlinDebug\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/PlatformTextInputModifierNodeKt\n*L\n157#1:254\n163#1:255,6\n*E\n"})
public final class m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p008k1.g2<b1> f5820a = p008k1.b0.j(a.f5821a);

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/b1;", "a", "()Landroidx/compose/ui/platform/b1;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function0<b1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f5821a = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b1 invoke() {
            return null;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.platform.PlatformTextInputModifierNodeKt", f = "PlatformTextInputModifierNode.kt", i = {}, l = {136}, m = "establishTextInputSession", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f5822j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f5823k;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f5822j = obj;
            this.f5823k |= Integer.MIN_VALUE;
            return m2.b(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.platform.PlatformTextInputModifierNodeKt", f = "PlatformTextInputModifierNode.kt", i = {}, l = {184, 186}, m = "interceptedTextInputSession", n = {}, s = {})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f5824j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f5825k;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f5824j = obj;
            this.f5825k |= Integer.MIN_VALUE;
            return m2.c(null, null, null, this);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(l2 l2Var, Function2<? super o2, ? super Continuation<?>, ? extends Object> function2, Continuation<?> continuation) throws KotlinNothingValueException {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f5823k;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bVar.f5823k = i6 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f5822j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f5823k;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!l2Var.getNode().getIsAttached()) {
                throw new IllegalArgumentException("establishTextInputSession called from an unattached node");
            }
            w2.r1 r1VarQ = w2.k.q(l2Var);
            b1 b1Var = (b1) w2.k.p(l2Var).getCompositionLocalMap().b(f5820a);
            bVar.f5823k = 1;
            if (c(r1VarQ, b1Var, function2, bVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (r5.D(r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r6.c(r5, r7, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(w2.r1 r1Var, b1 b1Var, Function2<? super o2, ? super Continuation<?>, ? extends Object> function2, Continuation<?> continuation) throws KotlinNothingValueException {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i6 = cVar.f5825k;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                cVar.f5825k = i6 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f5824j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = cVar.f5825k;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            if (b1Var == null) {
                cVar.f5825k = 1;
            } else {
                cVar.f5825k = 2;
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            ResultKt.throwOnFailure(obj);
            throw new KotlinNothingValueException();
        }
        if (i7 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        throw new KotlinNothingValueException();
    }
}
