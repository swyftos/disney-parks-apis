package j2;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import apptentive.com.android.feedback.Apptentive;
import be.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe.l;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001au\u0010\u0011\u001a\u00020\u00102\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014²\u0006\u000e\u0010\u0013\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, d2 = {"Lbe/j;", "composition", "", "isPlaying", "restartOnPlay", "reverseOnRepeat", "Lfe/j;", "clipSpec", "", "speed", "", "iterations", "Lfe/i;", "cancellationBehavior", "ignoreSystemAnimatorScale", "useCompositionFrameRate", "Lfe/h;", "c", "(Lbe/j;ZZZLfe/j;FILfe/i;ZZLn1/m;II)Lfe/h;", "wasPlaying", "lottie-compose_release"}, k = 2, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nanimateLottieCompositionAsState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 animateLottieCompositionAsState.kt\ncom/airbnb/lottie/compose/AnimateLottieCompositionAsStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,93:1\n1#2:94\n1116#3,6:95\n74#4:101\n81#5:102\n107#5,2:103\n*S KotlinDebug\n*F\n+ 1 animateLottieCompositionAsState.kt\ncom/airbnb/lottie/compose/AnimateLottieCompositionAsStateKt\n*L\n60#1:95,6\n63#1:101\n60#1:102\n60#1:103,2\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: fe.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE})
    @DebugMetadata(c = "com.airbnb.lottie.compose.AnimateLottieCompositionAsStateKt$animateLottieCompositionAsState$3", f = "animateLottieCompositionAsState.kt", i = {}, l = {73, 78}, m = "invokeSuspend", n = {}, s = {})
    static final class C0040a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ boolean p;
        final /* synthetic */ boolean q;
        final /* synthetic */ b r;
        final /* synthetic */ j s;
        final /* synthetic */ int t;
        final /* synthetic */ boolean u;
        final /* synthetic */ float v;
        final /* synthetic */ j w;
        final /* synthetic */ i x;
        final /* synthetic */ boolean y;
        final /* synthetic */ b2<Boolean> z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0040a(boolean z, boolean z2, b bVar, j jVar, int i, boolean z3, float f, j jVar2, i iVar, boolean z4, b2<Boolean> b2Var, Continuation<? super C0040a> continuation) {
            super(2, continuation);
            this.p = z;
            this.q = z2;
            this.r = bVar;
            this.s = jVar;
            this.t = i;
            this.u = z3;
            this.v = f;
            this.w = jVar2;
            this.x = iVar;
            this.y = z4;
            this.z = b2Var;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C0040a(this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
        
            if (fe.b.a.a(r0, r2, 0, r3, r4, r5, r6, r7, false, r9, false, r11, r16, 514, null) == r15) goto L25;
         */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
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
            if (this.p && !a.d(this.z) && this.q) {
                b bVar = this.r;
                this.o = 1;
                if (d.e(bVar, this) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
            a.e(this.z, this.p);
            if (!this.p) {
                return Unit.INSTANCE;
            }
            b bVar2 = this.r;
            j jVar = this.s;
            int i2 = this.t;
            boolean z = this.u;
            float f = this.v;
            j jVar2 = this.w;
            float fO = bVar2.o();
            i iVar = this.x;
            boolean z2 = this.y;
            this.o = 2;
        }

        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final h c(@Nullable j jVar, boolean z, boolean z2, boolean z3, @Nullable j jVar2, float f, int i, @Nullable i iVar, boolean z4, boolean z5, @Nullable m mVar, int i2, int i3) {
        mVar.L(683659508);
        boolean z6 = (i3 & 2) != 0 ? true : z;
        boolean z7 = (i3 & 4) != 0 ? true : z2;
        boolean z8 = (i3 & 8) != 0 ? false : z3;
        j jVar3 = (i3 & 16) != 0 ? null : jVar2;
        float f2 = (i3 & 32) != 0 ? 1.0f : f;
        int i4 = (i3 & 64) != 0 ? 1 : i;
        i iVar2 = (i3 & 128) != 0 ? i.Immediately : iVar;
        boolean z9 = (i3 & 256) != 0 ? false : z4;
        boolean z10 = (i3 & 512) != 0 ? false : z5;
        if (w.P()) {
            w.Y(683659508, i2, -1, "com.airbnb.lottie.compose.animateLottieCompositionAsState (animateLottieCompositionAsState.kt:54)");
        }
        if (i4 <= 0) {
            throw new IllegalArgumentException(("Iterations must be a positive number (" + i4 + ").").toString());
        }
        if (Float.isInfinite(f2) || Float.isNaN(f2)) {
            throw new IllegalArgumentException(("Speed must be a finite number. It is " + f2 + ".").toString());
        }
        b bVarD = d.d(mVar, 0);
        mVar.L(-180606964);
        Object objN = mVar.N();
        if (objN == m.a.a()) {
            objN = j4.i(Boolean.valueOf(z6), (i4) null, 2, (Object) null);
            mVar.G(objN);
        }
        b2 b2Var = (b2) objN;
        mVar.X();
        mVar.L(-180606834);
        if (!z9) {
            f2 /= l.f((Context) mVar.l(AndroidCompositionLocals_androidKt.g()));
        }
        float f3 = f2;
        mVar.X();
        z0.h(new Object[]{jVar, Boolean.valueOf(z6), jVar3, Float.valueOf(f3), Integer.valueOf(i4)}, new C0040a(z6, z7, bVarD, jVar, i4, z8, f3, jVar3, iVar2, z10, b2Var, null), mVar, 72);
        if (w.P()) {
            w.X();
        }
        mVar.X();
        return bVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }
}
