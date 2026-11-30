package u0;

import android.content.Context;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.j4;
import p008n1.v4;
import p008n1.w3;
import s0.TextContextMenuData;
import s0.TextContextMenuItem;
import s0.TextContextMenuRemoteActionItem;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u001a\u001a\u00020\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 ²\u0006\f\u0010\u0013\u001a\u00020\u00128\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "content", "u", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Lw0/c;", "z", "(Ln1/m;I)Lw0/c;", "Ls0/g;", "session", "Lw0/i;", "dataProvider", "Lx2/r;", "anchorLayoutCoordinates", "q", "(Ls0/g;Lw0/i;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Ls0/c;", "data", "j", "(Ls0/g;Ls0/c;Ln1/m;I)V", "", "resId", "Landroidx/compose/ui/graphics/i0;", "tint", "n", "(IJLn1/m;I)V", "Landroidx/compose/ui/window/r;", "a", "Landroidx/compose/ui/window/r;", "DefaultPopupProperties", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultTextContextMenuDropdownProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/DefaultTextContextMenuDropdownProvider_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,286:1\n1282#2,6:287\n1282#2,6:293\n1282#2,6:300\n1282#2,6:307\n1282#2,3:313\n1285#2,3:317\n75#3:299\n75#3:306\n640#4:316\n35#5,5:320\n*S KotlinDebug\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/DefaultTextContextMenuDropdownProvider_androidKt\n*L\n112#1:287,6\n122#1:293,6\n141#1:300,6\n170#1:307,6\n178#1:313,3\n178#1:317,3\n137#1:299\n168#1:306\n178#1:316\n142#1:320,5\n*E\n"})
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final androidx.compose.ui.window.r f21974a = new androidx.compose.ui.window.r(true, false, false, false, 14, (DefaultConstructorMarker) null);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<p008n1.m, Integer, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s0.b f21975a;

        a(s0.b bVar) {
            this.f21975a = bVar;
        }

        public final String a(p008n1.m mVar, int i6) {
            mVar.s(666084174);
            if (p008n1.w.P()) {
                p008n1.w.Y(666084174, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:145)");
            }
            String label = ((TextContextMenuItem) this.f21975a).getLabel();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return label;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((p008n1.m) obj, ((Number) obj2).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<androidx.compose.ui.graphics.i0, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s0.b f21976a;

        b(s0.b bVar) {
            this.f21976a = bVar;
        }

        public final void a(long j6, p008n1.m mVar, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= mVar.x(j6) ? 4 : 2;
            }
            if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1930700965, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:150)");
            }
            c0.n(((TextContextMenuItem) this.f21976a).getLeadingIcon(), j6, mVar, (i6 << 3) & 112);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a(((androidx.compose.ui.graphics.i0) obj).getValue(), (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDefaultTextContextMenuDropdownProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/DefaultTextContextMenuDropdownProvider_androidKt$OpenContextMenu$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,286:1\n1282#2,6:287\n85#3:293\n*S KotlinDebug\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/DefaultTextContextMenuDropdownProvider_androidKt$OpenContextMenu$2\n*L\n125#1:287,6\n125#1:293\n*E\n"})
    static final class c implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w0.i f21977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s0.g f21978b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        /* synthetic */ class a extends FunctionReferenceImpl implements Function0<TextContextMenuData> {
            a(Object obj) {
                super(0, obj, w0.i.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0);
            }

            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final TextContextMenuData invoke() {
                return ((w0.i) ((CallableReference) this).receiver).X();
            }
        }

        c(w0.i iVar, s0.g gVar) {
            this.f21977a = iVar;
            this.f21978b = gVar;
        }

        private static final TextContextMenuData b(v4<TextContextMenuData> v4Var) {
            return v4Var.getValue();
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1315155414, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.OpenContextMenu.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:124)");
            }
            boolean zChanged = mVar.changed(this.f21977a);
            w0.i iVar = this.f21977a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = j4.d(new a(iVar));
                mVar.G(objN);
            }
            c0.j(this.f21978b, b((v4) objN), mVar, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(final s0.g gVar, final TextContextMenuData textContextMenuData, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(1904307118);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? mVarA.changed(gVar) : mVarA.P(gVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(textContextMenuData) ? 32 : 16;
        }
        boolean z5 = false;
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(1904307118, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:133)");
            }
            mVarA.s(-1009462744);
            final Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            mVarA.q();
            boolean zP = mVarA.P(textContextMenuData);
            if ((i7 & 14) == 4 || ((i7 & 8) != 0 && mVarA.P(gVar))) {
                z5 = true;
            }
            boolean zP2 = zP | z5 | mVarA.P(context);
            Object objN = mVarA.N();
            if (zP2 || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: u0.z
                    public final Object invoke(Object obj) {
                        return c0.k(textContextMenuData, context, gVar, (c0.o) obj);
                    }
                };
                mVarA.G(objN);
            }
            c0.y.i(null, null, (Function1) objN, mVarA, 0, 3);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: u0.a0
                public final Object invoke(Object obj, Object obj2) {
                    return c0.m(gVar, textContextMenuData, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(TextContextMenuData textContextMenuData, Context context, final s0.g gVar, c0.o oVar) {
        c0.o oVar2;
        List<s0.b> listB = textContextMenuData.b();
        int size = listB.size();
        int i6 = 0;
        while (i6 < size) {
            final s0.b bVar = listB.get(i6);
            if (bVar instanceof TextContextMenuItem) {
                oVar2 = oVar;
                c0.o.f(oVar2, new a(bVar), null, false, ((TextContextMenuItem) bVar).getLeadingIcon() == 0 ? null : v1.v.c(-1930700965, true, new b(bVar)), new Function0() { // from class: u0.b0
                    public final Object invoke() {
                        return c0.l(bVar, gVar);
                    }
                }, 6, null);
            } else {
                oVar2 = oVar;
                if (bVar instanceof TextContextMenuRemoteActionItem) {
                    t0.f22071a.o(oVar2, context, (TextContextMenuRemoteActionItem) bVar);
                } else if (bVar instanceof s0.f) {
                    oVar2.g();
                }
            }
            i6++;
            oVar = oVar2;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(s0.b bVar, s0.g gVar) {
        ((TextContextMenuItem) bVar).d().invoke(gVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(s0.g gVar, TextContextMenuData textContextMenuData, int i6, p008n1.m mVar, int i7) {
        j(gVar, textContextMenuData, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(final int i6, final long j6, p008n1.m mVar, final int i7) {
        int i8;
        w3 w3VarC;
        Function2<? super p008n1.m, ? super Integer, Unit> function2;
        p008n1.m mVarA = mVar.A(-1240244237);
        if ((i7 & 6) == 0) {
            i8 = (mVarA.w(i6) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= mVarA.x(j6) ? 32 : 16;
        }
        if (mVarA.e((i8 & 19) != 18, i8 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-1240244237, i8, -1, "androidx.compose.foundation.text.contextmenu.internal.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:166)");
            }
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            boolean zChanged = ((i8 & 14) == 4) | mVarA.changed(context);
            Object objN = mVarA.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = Integer.valueOf(context.obtainStyledAttributes(new int[]{i6}).getResourceId(0, -1));
                mVarA.G(objN);
            }
            int iIntValue = ((Number) objN).intValue();
            if (iIntValue == -1) {
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                w3VarC = mVarA.C();
                if (w3VarC == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: u0.t
                        public final Object invoke(Object obj, Object obj2) {
                            return c0.o(i6, j6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                l2.d dVarC = e3.d.c(iIntValue, mVarA, 0);
                boolean z5 = (i8 & 112) == 32;
                Object objN2 = mVarA.N();
                if (z5 || objN2 == p008n1.m.INSTANCE.a()) {
                    objN2 = j6 == 16 ? null : androidx.compose.ui.graphics.j0.Companion.b(androidx.compose.ui.graphics.j0.INSTANCE, j6, 0, 2, null);
                    mVarA.G(objN2);
                }
                androidx.compose.foundation.layout.q.b(androidx.compose.ui.draw.d.b(i3.r(androidx.compose.ui.e.INSTANCE, c0.p.f8602a.g()), dVarC, false, null, x2.h.INSTANCE.e(), 0.0f, (androidx.compose.ui.graphics.j0) objN2, 22, null), mVarA, 0);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            }
            w3VarC.a(function2);
        }
        mVarA.n();
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            function2 = new Function2() { // from class: u0.u
                public final Object invoke(Object obj, Object obj2) {
                    return c0.p(i6, j6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            };
            w3VarC.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(int i6, long j6, int i7, p008n1.m mVar, int i8) {
        n(i6, j6, mVar, b3.a(i7 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(int i6, long j6, int i7, p008n1.m mVar, int i8) {
        n(i6, j6, mVar, b3.a(i7 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(final s0.g gVar, final w0.i iVar, final Function0<? extends x2.r> function0, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-2040393164);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? mVarA.changed(gVar) : mVarA.P(gVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? mVarA.changed(iVar) : mVarA.P(iVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function0) ? 256 : 128;
        }
        boolean z5 = false;
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-2040393164, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.OpenContextMenu (DefaultTextContextMenuDropdownProvider.android.kt:109)");
            }
            boolean z6 = (i7 & 112) == 32 || ((i7 & 64) != 0 && mVarA.changed(iVar));
            Object objN = mVarA.N();
            if (z6 || objN == p008n1.m.INSTANCE.a()) {
                objN = new e0(new c0.l(new Function0() { // from class: u0.w
                    public final Object invoke() {
                        return c0.r(iVar, function0);
                    }
                }, (Function2) null, 2, (DefaultConstructorMarker) null));
                mVarA.G(objN);
            }
            e0 e0Var = (e0) objN;
            if ((i7 & 14) == 4 || ((i7 & 8) != 0 && mVarA.P(gVar))) {
                z5 = true;
            }
            Object objN2 = mVarA.N();
            if (z5 || objN2 == p008n1.m.INSTANCE.a()) {
                objN2 = new Function0() { // from class: u0.x
                    public final Object invoke() {
                        return c0.s(gVar);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.window.b.a(e0Var, (Function0) objN2, f21974a, v1.v.e(1315155414, true, new c(iVar, gVar), mVarA, 54), mVarA, 3456, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: u0.y
                public final Object invoke(Object obj, Object obj2) {
                    return c0.t(gVar, iVar, function0, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x3.n r(w0.i iVar, Function0 function0) {
        return x3.n.c(x3.o.d(iVar.l0((x2.r) function0.invoke())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(s0.g gVar) {
        gVar.close();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(s0.g gVar, w0.i iVar, Function0 function0, int i6, p008n1.m mVar, int i7) {
        q(gVar, iVar, function0, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void u(@NotNull androidx.compose.ui.e eVar, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        final androidx.compose.ui.e eVar2;
        final Function2<? super p008n1.m, ? super Integer, Unit> function3;
        p008n1.m mVarA = mVar.A(1392105195);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function2) ? 32 : 16;
        }
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(1392105195, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:85)");
            }
            eVar2 = eVar;
            function3 = function2;
            w0.h.c(eVar2, w0.m.e(), s.f22058a.b(), function3, mVarA, (i7 & 14) | 432 | ((i7 << 6) & 7168));
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            eVar2 = eVar;
            function3 = function2;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: u0.v
                public final Object invoke(Object obj, Object obj2) {
                    return c0.v(eVar2, function3, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(androidx.compose.ui.e eVar, Function2 function2, int i6, p008n1.m mVar, int i7) {
        u(eVar, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    @NotNull
    public static final w0.c z(@Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(1197778906, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.defaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:98)");
        }
        w0.c cVarI = w0.h.i(s.f22058a.a(), mVar, 6);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return cVarI;
    }
}
