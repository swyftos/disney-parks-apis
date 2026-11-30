package f0;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.Function0;
import p008n1.b2;
import p008n1.q4;
import p008n1.v4;
import p008n1.w;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lf0/k;", "Ln1/v4;", "", "a", "(Lf0/k;Ln1/m;I)Ln1/v4;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPressInteraction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PressInteraction.kt\nandroidx/compose/foundation/interaction/PressInteractionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,96:1\n1282#2,6:97\n1282#2,6:103\n*S KotlinDebug\n*F\n+ 1 PressInteraction.kt\nandroidx/compose/foundation/interaction/PressInteractionKt\n*L\n82#1:97,6\n83#1:103,6\n*E\n"})
public final class p {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1$1", f = "PressInteraction.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11362o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k f11363p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ b2<Boolean> f11364q;

        /* JADX INFO: renamed from: f0.p$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0150a<T> implements zm0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<o.b> f11365a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b2<Boolean> f11366b;

            C0150a(List<o.b> list, b2<Boolean> b2Var) {
                this.f11365a = list;
                this.f11366b = b2Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof o.b) {
                    this.f11365a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f11365a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f11365a.remove(((o.a) jVar).getPress());
                }
                this.f11366b.setValue(Boxing.boxBoolean(!this.f11365a.isEmpty()));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, b2<Boolean> b2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f11363p = kVar;
            this.f11364q = b2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f11363p, this.f11364q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11362o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                zm0.i<j> iVarC = this.f11363p.c();
                C0150a c0150a = new C0150a(arrayList, this.f11364q);
                this.f11362o = 1;
                if (iVarC.collect(c0150a, this) == coroutine_suspended) {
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

    @NotNull
    public static final v4<Boolean> a(@NotNull k kVar, @Nullable p008n1.m mVar, int i6) {
        if (w.P()) {
            w.Y(-1692965168, i6, -1, "androidx.compose.foundation.interaction.collectIsPressedAsState (PressInteraction.kt:80)");
        }
        Object objN = mVar.N();
        p008n1.m.Companion companion = p008n1.m.INSTANCE;
        if (objN == companion.a()) {
            objN = q4.d(Boolean.FALSE, null, 2, null);
            mVar.G(objN);
        }
        b2 b2Var = (b2) objN;
        int i7 = i6 & 14;
        boolean z5 = ((i7 ^ 6) > 4 && mVar.changed(kVar)) || (i6 & 6) == 4;
        Object objN2 = mVar.N();
        if (z5 || objN2 == companion.a()) {
            objN2 = new a(kVar, b2Var, null);
            mVar.G(objN2);
        }
        Function0.g(kVar, (Function2) objN2, mVar, i7);
        if (w.P()) {
            w.X();
        }
        return b2Var;
    }
}
