package j2;

import apptentive.com.android.feedback.Apptentive;
import be.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0014\u0010\u0006\u001a\u00020\u0005*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u000e\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lfe/b;", "d", "(Ln1/m;I)Lfe/b;", "a", "()Lfe/b;", "", "e", "(Lfe/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbe/j;", "composition", "Lfe/j;", "clipSpec", "", "speed", "c", "(Lbe/j;Lfe/j;F)F", "lottie-compose_release"}, k = 2, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nLottieAnimatable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LottieAnimatable.kt\ncom/airbnb/lottie/compose/LottieAnimatableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,366:1\n1116#2,6:367\n*S KotlinDebug\n*F\n+ 1 LottieAnimatable.kt\ncom/airbnb/lottie/compose/LottieAnimatableKt\n*L\n29#1:367,6\n*E\n"})
public final class d {
    @NotNull
    public static final b a() {
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(j jVar, j jVar2, float f) {
        if (f < 0.0f && jVar == null) {
            return 1.0f;
        }
        if (jVar == null) {
            return 0.0f;
        }
        if (f < 0.0f) {
            if (jVar2 != null) {
                return jVar2.a(jVar);
            }
            return 1.0f;
        }
        if (jVar2 != null) {
            return jVar2.b(jVar);
        }
        return 0.0f;
    }

    @NotNull
    public static final b d(@Nullable m mVar, int i) {
        mVar.L(2024497114);
        if (w.P()) {
            w.Y(2024497114, i, -1, "com.airbnb.lottie.compose.rememberLottieAnimatable (LottieAnimatable.kt:28)");
        }
        mVar.L(-610207850);
        Object objN = mVar.N();
        if (objN == m.a.a()) {
            objN = a();
            mVar.G(objN);
        }
        b bVar = (b) objN;
        mVar.X();
        if (w.P()) {
            w.X();
        }
        mVar.X();
        return bVar;
    }

    @Nullable
    public static final Object e(@NotNull b bVar, @NotNull Continuation<? super Unit> continuation) {
        Object objB = b.a.b(bVar, null, c(bVar.p(), bVar.w(), bVar.m()), 1, false, continuation, 9, null);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }
}
