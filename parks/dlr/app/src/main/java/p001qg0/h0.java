package p001qg0;

import androidx.compose.ui.platform.x1;
import bp0.d;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import n1.m;
import n1.w;
import n1.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vo0.c;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "content", "", "lookupLinks", "Lto0/a;", "flavour", "Lbp0/d;", "parser", "Lqg0/l0;", "referenceLinkHandler", "immediate", "Lqg0/g0;", "a", "(Ljava/lang/String;ZLto0/a;Lbp0/d;Lqg0/l0;ZLn1/m;II)Lqg0/g0;", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownState.kt\ncom/mikepenz/markdown/model/MarkdownStateKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,178:1\n75#2:179\n1247#3,6:180\n1247#3,6:186\n*S KotlinDebug\n*F\n+ 1 MarkdownState.kt\ncom/mikepenz/markdown/model/MarkdownStateKt\n*L\n38#1:179\n47#1:180,6\n51#1:186,6\n*E\n"})
public final class h0 {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.mikepenz.markdown.model.MarkdownStateKt$rememberMarkdownState$1$1", f = "MarkdownState.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ g0 p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g0 g0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = g0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                g0 g0Var = this.p;
                this.o = 1;
                if (g0Var.b(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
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
    public static final g0 a(@NotNull String str, boolean z, @Nullable to0.a aVar, @Nullable d dVar, @Nullable l0 l0Var, boolean z2, @Nullable m mVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "content");
        mVar.s(1739610778);
        if ((i2 & 2) != 0) {
            z = true;
        }
        boolean z3 = z;
        to0.a cVar = (i2 & 4) != 0 ? new c(false, false, false, 7, (DefaultConstructorMarker) null) : aVar;
        if ((i2 & 8) != 0) {
            dVar = new d(cVar);
        }
        d dVar2 = dVar;
        if ((i2 & 16) != 0) {
            l0Var = new m0();
        }
        l0 l0Var2 = l0Var;
        boolean zBooleanValue = (i2 & 32) != 0 ? ((Boolean) mVar.l(x1.a())).booleanValue() : z2;
        if (w.P()) {
            w.Y(1739610778, i, -1, "com.mikepenz.markdown.model.rememberMarkdownState (MarkdownState.kt:38)");
        }
        Input input = new Input(str, z3, cVar, dVar2, l0Var2);
        mVar.s(5004770);
        boolean zChanged = mVar.changed(input);
        Object objN = mVar.N();
        if (zChanged || objN == m.a.a()) {
            objN = new g0(input);
            mVar.G(objN);
        }
        g0 g0Var = (g0) objN;
        mVar.q();
        if (zBooleanValue) {
            g0Var.c();
        } else {
            mVar.s(5004770);
            boolean zChanged2 = mVar.changed(g0Var);
            Object objN2 = mVar.N();
            if (zChanged2 || objN2 == m.a.a()) {
                objN2 = new a(g0Var, null);
                mVar.G(objN2);
            }
            mVar.q();
            z0.g(g0Var, (Function2) objN2, mVar, 0);
        }
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return g0Var;
    }
}
