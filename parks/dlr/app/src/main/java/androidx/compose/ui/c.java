package androidx.compose.ui;

import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.y1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import p008n1.m;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aE\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0019\b\u0002\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u00042\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0001¢\u0006\u0002\b\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\u000b\u001a\u00020\u0000*\u00020\t2\u0006\u0010\n\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\r\u001a\u00020\u0000*\u00020\t2\u0006\u0010\n\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\f\u001a\u001b\u0010\u000e\u001a\u00020\u0000*\u00020\t2\u0006\u0010\n\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/e;", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/y1;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "factory", "b", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/e;", "Ln1/m;", "modifier", "e", "(Ln1/m;Landroidx/compose/ui/e;)Landroidx/compose/ui/e;", "d", "f", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c {

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/e$b;", "it", "", "a", "(Landroidx/compose/ui/e$b;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<e.b, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f4913l = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(e.b bVar) {
            return Boolean.valueOf(!(bVar instanceof androidx.compose.ui.b));
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/e;", "acc", "Landroidx/compose/ui/e$b;", "element", "a", "(Landroidx/compose/ui/e;Landroidx/compose/ui/e$b;)Landroidx/compose/ui/e;"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function2<e, e.b, e> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ m f4914l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(m mVar) {
            super(2);
            this.f4914l = mVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e invoke(e eVar, e.b bVar) {
            boolean z5 = bVar instanceof androidx.compose.ui.b;
            e eVarD = bVar;
            if (z5) {
                Function3<e, m, Integer, e> function3J = ((androidx.compose.ui.b) bVar).j();
                Intrinsics.checkNotNull(function3J, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                eVarD = c.d(this.f4914l, (e) ((Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function3J, 3)).invoke(e.INSTANCE, this.f4914l, 0));
            }
            return eVar.then(eVarD);
        }
    }

    @NotNull
    public static final e b(@NotNull e eVar, @NotNull Function1<? super y1, Unit> function1, @NotNull Function3<? super e, ? super m, ? super Integer, ? extends e> function3) {
        return eVar.then(new androidx.compose.ui.b(function1, function3));
    }

    public static /* synthetic */ e c(e eVar, Function1 function1, Function3 function3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            function1 = w1.a();
        }
        return b(eVar, function1, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e d(m mVar, e eVar) {
        if (eVar.all(a.f4913l)) {
            return eVar;
        }
        mVar.L(1219399079);
        e eVar2 = (e) eVar.foldIn(e.INSTANCE, new b(mVar));
        mVar.X();
        return eVar2;
    }

    @JvmName(name = "materializeModifier")
    @NotNull
    public static final e e(@NotNull m mVar, @NotNull e eVar) {
        mVar.s(439770924);
        e eVarD = d(mVar, eVar);
        mVar.q();
        return eVarD;
    }

    @NotNull
    public static final e f(@NotNull m mVar, @NotNull e eVar) {
        return eVar == e.INSTANCE ? eVar : e(mVar, new CompositionLocalMapInjectionElement(mVar.f()).then(eVar));
    }
}
