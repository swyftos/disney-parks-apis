package t0;

import android.content.Context;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.baidu.location.LocationConst;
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
import p008k1.d3;
import p008k1.k2;
import p008k1.n3;
import r0.TextContextMenuData;
import r0.TextContextMenuItem;
import r0.TextContextMenuRemoteActionItem;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u001a\u001a\u00020\u00032\b\b\u0001\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 ²\u0006\f\u0010\u0013\u001a\u00020\u00128\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "content", "u", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Lv0/c;", "z", "(Landroidx/compose/runtime/Composer;I)Lv0/c;", "Lr0/g;", "session", "Lv0/i;", "dataProvider", "Lu2/r;", "anchorLayoutCoordinates", "q", "(Lr0/g;Lv0/i;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Lr0/c;", "data", "j", "(Lr0/g;Lr0/c;Landroidx/compose/runtime/Composer;I)V", "", "resId", "Landroidx/compose/ui/graphics/i0;", "tint", "n", "(IJLandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/window/r;", "a", "Landroidx/compose/ui/window/r;", "DefaultPopupProperties", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultTextContextMenuDropdownProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/DefaultTextContextMenuDropdownProvider_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,286:1\n1282#2,6:287\n1282#2,6:293\n1282#2,6:300\n1282#2,6:307\n1282#2,3:313\n1285#2,3:317\n75#3:299\n75#3:306\n640#4:316\n35#5,5:320\n*S KotlinDebug\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/DefaultTextContextMenuDropdownProvider_androidKt\n*L\n112#1:287,6\n122#1:293,6\n141#1:300,6\n170#1:307,6\n178#1:313,3\n178#1:317,3\n137#1:299\n168#1:306\n178#1:316\n142#1:320,5\n*E\n"})
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.compose.ui.window.r f21836a = new androidx.compose.ui.window.r(true, false, false, false, 14, (DefaultConstructorMarker) null);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r0.b f21837a;

        a(r0.b bVar) {
            this.f21837a = bVar;
        }

        public final String a(Composer composer, int i6) {
            composer.v(666084174);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(666084174, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:145)");
            }
            String label = ((TextContextMenuItem) this.f21837a).getLabel();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return label;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<androidx.compose.ui.graphics.i0, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r0.b f21838a;

        b(r0.b bVar) {
            this.f21838a = bVar;
        }

        public final void a(long j6, Composer composer, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= composer.A(j6) ? 4 : 2;
            }
            if (!composer.g((i6 & 19) != 18, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1930700965, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:150)");
            }
            c0.n(((TextContextMenuItem) this.f21838a).getLeadingIcon(), j6, composer, (i6 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a(((androidx.compose.ui.graphics.i0) obj).getValue(), (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDefaultTextContextMenuDropdownProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/DefaultTextContextMenuDropdownProvider_androidKt$OpenContextMenu$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,286:1\n1282#2,6:287\n85#3:293\n*S KotlinDebug\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/DefaultTextContextMenuDropdownProvider_androidKt$OpenContextMenu$2\n*L\n125#1:287,6\n125#1:293\n*E\n"})
    static final class c implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v0.i f21839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r0.g f21840b;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        /* synthetic */ class a extends FunctionReferenceImpl implements Function0<TextContextMenuData> {
            a(Object obj) {
                super(0, obj, v0.i.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TextContextMenuData invoke() {
                return ((v0.i) ((CallableReference) this).receiver).S();
            }
        }

        c(v0.i iVar, r0.g gVar) {
            this.f21839a = iVar;
            this.f21840b = gVar;
        }

        private static final TextContextMenuData b(n3<TextContextMenuData> n3Var) {
            return n3Var.getValue();
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1315155414, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.OpenContextMenu.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:124)");
            }
            boolean zChanged = composer.changed(this.f21839a);
            v0.i iVar = this.f21839a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = androidx.compose.runtime.d0.e(new a(iVar));
                composer.I(objO);
            }
            c0.j(this.f21840b, b((n3) objO), composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(final r0.g gVar, final TextContextMenuData textContextMenuData, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(1904307118);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? composerD.changed(gVar) : composerD.R(gVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(textContextMenuData) ? 32 : 16;
        }
        boolean z6 = false;
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1904307118, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:133)");
            }
            composerD.v(-1009462744);
            final Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            composerD.t();
            boolean zR = composerD.R(textContextMenuData);
            if ((i7 & 14) == 4 || ((i7 & 8) != 0 && composerD.R(gVar))) {
                z6 = true;
            }
            boolean zR2 = zR | z6 | composerD.R(context);
            Object objO = composerD.O();
            if (zR2 || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: t0.z
                    public final Object invoke(Object obj) {
                        return c0.k(textContextMenuData, context, gVar, (b0.o) obj);
                    }
                };
                composerD.I(objO);
            }
            b0.y.i(null, null, (Function1) objO, composerD, 0, 3);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: t0.a0
                public final Object invoke(Object obj, Object obj2) {
                    return c0.m(gVar, textContextMenuData, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(TextContextMenuData textContextMenuData, Context context, final r0.g gVar, b0.o oVar) {
        b0.o oVar2;
        List<r0.b> listB = textContextMenuData.b();
        int size = listB.size();
        int i6 = 0;
        while (i6 < size) {
            final r0.b bVar = listB.get(i6);
            if (bVar instanceof TextContextMenuItem) {
                oVar2 = oVar;
                b0.o.f(oVar2, new a(bVar), null, false, ((TextContextMenuItem) bVar).getLeadingIcon() == 0 ? null : s1.v.c(-1930700965, true, new b(bVar)), new Function0() { // from class: t0.b0
                    public final Object invoke() {
                        return c0.l(bVar, gVar);
                    }
                }, 6, null);
            } else {
                oVar2 = oVar;
                if (bVar instanceof TextContextMenuRemoteActionItem) {
                    t0.f21933a.o(oVar2, context, (TextContextMenuRemoteActionItem) bVar);
                } else if (bVar instanceof r0.f) {
                    oVar2.g();
                }
            }
            i6++;
            oVar = oVar2;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(r0.b bVar, r0.g gVar) {
        ((TextContextMenuItem) bVar).d().invoke(gVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(r0.g gVar, TextContextMenuData textContextMenuData, int i6, Composer composer, int i7) {
        j(gVar, textContextMenuData, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(final int i6, final long j6, Composer composer, final int i7) {
        int i8;
        d3 d3VarF;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerD = composer.D(-1240244237);
        if ((i7 & 6) == 0) {
            i8 = (composerD.z(i6) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= composerD.A(j6) ? 32 : 16;
        }
        if (composerD.g((i8 & 19) != 18, i8 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1240244237, i8, -1, "androidx.compose.foundation.text.contextmenu.internal.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:166)");
            }
            Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            boolean zChanged = ((i8 & 14) == 4) | composerD.changed(context);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = Integer.valueOf(context.obtainStyledAttributes(new int[]{i6}).getResourceId(0, -1));
                composerD.I(objO);
            }
            int iIntValue = ((Number) objO).intValue();
            if (iIntValue == -1) {
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                d3VarF = composerD.F();
                if (d3VarF == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: t0.t
                        public final Object invoke(Object obj, Object obj2) {
                            return c0.o(i6, j6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                i2.d dVarC = b3.d.c(iIntValue, composerD, 0);
                boolean z6 = (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32;
                Object objO2 = composerD.O();
                if (z6 || objO2 == Composer.INSTANCE.a()) {
                    objO2 = j6 == 16 ? null : androidx.compose.ui.graphics.j0.Companion.b(androidx.compose.ui.graphics.j0.INSTANCE, j6, 0, 2, null);
                    composerD.I(objO2);
                }
                androidx.compose.foundation.layout.p.b(androidx.compose.ui.draw.d.b(g3.r(Modifier.INSTANCE, b0.p.f8910a.g()), dVarC, false, null, u2.h.INSTANCE.e(), 0.0f, (androidx.compose.ui.graphics.j0) objO2, 22, null), composerD, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }
            d3VarF.a(function2);
        }
        composerD.r();
        d3VarF = composerD.F();
        if (d3VarF != null) {
            function2 = new Function2() { // from class: t0.u
                public final Object invoke(Object obj, Object obj2) {
                    return c0.p(i6, j6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            d3VarF.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(int i6, long j6, int i7, Composer composer, int i8) {
        n(i6, j6, composer, k2.a(i7 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(int i6, long j6, int i7, Composer composer, int i8) {
        n(i6, j6, composer, k2.a(i7 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(final r0.g gVar, final v0.i iVar, final Function0<? extends u2.r> function0, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-2040393164);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? composerD.changed(gVar) : composerD.R(gVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? composerD.changed(iVar) : composerD.R(iVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function0) ? 256 : 128;
        }
        boolean z6 = false;
        if (composerD.g((i7 & 147) != 146, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2040393164, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.OpenContextMenu (DefaultTextContextMenuDropdownProvider.android.kt:109)");
            }
            boolean z7 = (i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32 || ((i7 & 64) != 0 && composerD.changed(iVar));
            Object objO = composerD.O();
            if (z7 || objO == Composer.INSTANCE.a()) {
                objO = new e0(new b0.l(new Function0() { // from class: t0.w
                    public final Object invoke() {
                        return c0.r(iVar, function0);
                    }
                }, (Function2) null, 2, (DefaultConstructorMarker) null));
                composerD.I(objO);
            }
            e0 e0Var = (e0) objO;
            if ((i7 & 14) == 4 || ((i7 & 8) != 0 && composerD.R(gVar))) {
                z6 = true;
            }
            Object objO2 = composerD.O();
            if (z6 || objO2 == Composer.INSTANCE.a()) {
                objO2 = new Function0() { // from class: t0.x
                    public final Object invoke() {
                        return c0.s(gVar);
                    }
                };
                composerD.I(objO2);
            }
            androidx.compose.ui.window.b.a(e0Var, (Function0) objO2, f21836a, s1.v.e(1315155414, true, new c(iVar, gVar), composerD, 54), composerD, 3456, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: t0.y
                public final Object invoke(Object obj, Object obj2) {
                    return c0.t(gVar, iVar, function0, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.n r(v0.i iVar, Function0 function0) {
        return u3.n.c(u3.o.d(iVar.N((u2.r) function0.invoke())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(r0.g gVar) {
        gVar.close();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(r0.g gVar, v0.i iVar, Function0 function0, int i6, Composer composer, int i7) {
        q(gVar, iVar, function0, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void u(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        final Modifier modifier2;
        final Function2<? super Composer, ? super Integer, Unit> function3;
        Composer composerD = composer.D(1392105195);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function2) ? 32 : 16;
        }
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1392105195, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:85)");
            }
            modifier2 = modifier;
            function3 = function2;
            v0.h.c(modifier2, v0.m.e(), s.f21920a.b(), function3, composerD, (i7 & 14) | 432 | ((i7 << 6) & 7168));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            modifier2 = modifier;
            function3 = function2;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: t0.v
                public final Object invoke(Object obj, Object obj2) {
                    return c0.v(modifier2, function3, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(Modifier modifier, Function2 function2, int i6, Composer composer, int i7) {
        u(modifier, function2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final v0.c z(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1197778906, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.defaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:98)");
        }
        v0.c cVarI = v0.h.i(s.f21920a.a(), composer, 6);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return cVarI;
    }
}
