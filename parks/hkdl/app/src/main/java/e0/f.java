package e0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.k0;
import com.baidu.location.BDLocation;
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
@SourceDebugExtension({"SMAP\nFocusInteraction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusInteraction.kt\nandroidx/compose/foundation/interaction/FocusInteractionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,78:1\n1282#2,6:79\n1282#2,6:85\n*S KotlinDebug\n*F\n+ 1 FocusInteraction.kt\nandroidx/compose/foundation/interaction/FocusInteractionKt\n*L\n65#1:79,6\n66#1:85,6\n*E\n"})
public final class f {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.interaction.FocusInteractionKt$collectIsFocusedAsState$1$1", f = "FocusInteraction.kt", i = {}, l = {BDLocation.TypeOffLineLocationNetworkFail}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12011j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ k f12012k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ o1<Boolean> f12013l;

        /* JADX INFO: renamed from: e0.f$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0171a<T> implements ln0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<d> f12014a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o1<Boolean> f12015b;

            C0171a(List<d> list, o1<Boolean> o1Var) {
                this.f12014a = list;
                this.f12015b = o1Var;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof d) {
                    this.f12014a.add(jVar);
                } else if (jVar instanceof e) {
                    this.f12014a.remove(((e) jVar).getFocus());
                }
                this.f12015b.setValue(Boxing.boxBoolean(!this.f12014a.isEmpty()));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, o1<Boolean> o1Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f12012k = kVar;
            this.f12013l = o1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f12012k, this.f12013l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f12011j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                ln0.i<j> iVarC = this.f12012k.c();
                C0171a c0171a = new C0171a(arrayList, this.f12013l);
                this.f12011j = 1;
                if (iVarC.collect(c0171a, this) == coroutine_suspended) {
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
            androidx.compose.runtime.d.Y(-1805515472, i6, -1, "androidx.compose.foundation.interaction.collectIsFocusedAsState (FocusInteraction.kt:63)");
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
