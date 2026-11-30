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
@SourceDebugExtension({"SMAP\nHoverInteraction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoverInteraction.kt\nandroidx/compose/foundation/interaction/HoverInteractionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,78:1\n1282#2,6:79\n1282#2,6:85\n*S KotlinDebug\n*F\n+ 1 HoverInteraction.kt\nandroidx/compose/foundation/interaction/HoverInteractionKt\n*L\n65#1:79,6\n66#1:85,6\n*E\n"})
public final class i {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.interaction.HoverInteractionKt$collectIsHoveredAsState$1$1", f = "HoverInteraction.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11353o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k f11354p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ b2<Boolean> f11355q;

        /* JADX INFO: renamed from: f0.i$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0149a<T> implements zm0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<g> f11356a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b2<Boolean> f11357b;

            C0149a(List<g> list, b2<Boolean> b2Var) {
                this.f11356a = list;
                this.f11357b = b2Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof g) {
                    this.f11356a.add(jVar);
                } else if (jVar instanceof h) {
                    this.f11356a.remove(((h) jVar).getEnter());
                }
                this.f11357b.setValue(Boxing.boxBoolean(!this.f11356a.isEmpty()));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, b2<Boolean> b2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f11354p = kVar;
            this.f11355q = b2Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f11354p, this.f11355q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f11353o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                zm0.i<j> iVarC = this.f11354p.c();
                C0149a c0149a = new C0149a(arrayList, this.f11355q);
                this.f11353o = 1;
                if (iVarC.collect(c0149a, this) == coroutine_suspended) {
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
            w.Y(1206586544, i6, -1, "androidx.compose.foundation.interaction.collectIsHoveredAsState (HoverInteraction.kt:63)");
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
