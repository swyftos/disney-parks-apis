package e0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.k0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import p008k1.Function0;
import p008k1.n3;
import p008k1.o1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Le0/k;", "Lk1/n3;", "", "a", "(Le0/k;Landroidx/compose/runtime/Composer;I)Lk1/n3;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPressInteraction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PressInteraction.kt\nandroidx/compose/foundation/interaction/PressInteractionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,96:1\n1282#2,6:97\n1282#2,6:103\n*S KotlinDebug\n*F\n+ 1 PressInteraction.kt\nandroidx/compose/foundation/interaction/PressInteractionKt\n*L\n82#1:97,6\n83#1:103,6\n*E\n"})
public final class p {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1", f = "PressInteraction.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12026j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ k f12027k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ o1<Boolean> f12028l;

        /* JADX INFO: renamed from: e0.p$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0173a<T> implements ln0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<o.b> f12029a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o1<Boolean> f12030b;

            C0173a(List<o.b> list, o1<Boolean> o1Var) {
                this.f12029a = list;
                this.f12030b = o1Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof o.b) {
                    this.f12029a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f12029a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f12029a.remove(((o.a) jVar).getPress());
                }
                this.f12030b.setValue(Boxing.boxBoolean(!this.f12029a.isEmpty()));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, o1<Boolean> o1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f12027k = kVar;
            this.f12028l = o1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f12027k, this.f12028l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12026j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                ln0.i<j> iVarC = this.f12027k.c();
                C0173a c0173a = new C0173a(arrayList, this.f12028l);
                this.f12026j = 1;
                if (iVarC.collect(c0173a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final n3<Boolean> a(k kVar, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1692965168, i6, -1, "androidx.compose.foundation.interaction.collectIsPressedAsState (PressInteraction.kt:80)");
        }
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            objO = k0.d(Boolean.FALSE, null, 2, null);
            composer.I(objO);
        }
        o1 o1Var = (o1) objO;
        int i7 = i6 & 14;
        boolean z6 = ((i7 ^ 6) > 4 && composer.changed(kVar)) || (i6 & 6) == 4;
        Object objO2 = composer.O();
        if (z6 || objO2 == companion.a()) {
            objO2 = new a(kVar, o1Var, null);
            composer.I(objO2);
        }
        Function0.g(kVar, (Function2) objO2, composer, i7);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return o1Var;
    }
}
