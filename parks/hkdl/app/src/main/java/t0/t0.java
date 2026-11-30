package t0;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.textclassifier.TextClassification;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.k2;
import r0.TextContextMenuRemoteActionItem;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\u00020\u0006*\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lt0/t0;", "", "<init>", "()V", "Landroid/graphics/drawable/Icon;", "icon", "", "h", "(Landroid/graphics/drawable/Icon;Landroidx/compose/runtime/Composer;I)V", "Landroid/graphics/drawable/Drawable;", "drawable", "g", "(Landroid/graphics/drawable/Drawable;Landroidx/compose/runtime/Composer;I)V", "Lb0/o;", "Landroid/content/Context;", "context", "Lr0/h;", "component", "o", "(Lb0/o;Landroid/content/Context;Lr0/h;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultTextContextMenuDropdownProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/TextContextMenuHelperApi28\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,286:1\n1#2:287\n75#3:288\n1282#4,6:289\n1282#4,6:295\n233#5:301\n57#6:302\n61#6:305\n60#7:303\n70#7:306\n22#8:304\n*S KotlinDebug\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/TextContextMenuHelperApi28\n*L\n269#1:288\n270#1:289,6\n277#1:295,6\n278#1:301\n279#1:302\n279#1:305\n279#1:303\n279#1:306\n279#1:304\n*E\n"})
final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0 f21933a = new t0();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextClassification f21934a;

        a(TextClassification textClassification) {
            this.f21934a = textClassification;
        }

        public final String a(Composer composer, int i6) {
            composer.v(950061013);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(950061013, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:246)");
            }
            String strValueOf = String.valueOf(this.f21934a.getLabel());
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return strValueOf;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<androidx.compose.ui.graphics.i0, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Drawable f21935a;

        b(Drawable drawable) {
            this.f21935a = drawable;
        }

        public final void a(long j6, Composer composer, int i6) {
            if (!composer.g((i6 & 17) != 16, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1123224187, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:247)");
            }
            t0.f21933a.g(this.f21935a, composer, 48);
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
    static final class c implements Function2<Composer, Integer, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RemoteAction f21936a;

        c(RemoteAction remoteAction) {
            this.f21936a = remoteAction;
        }

        public final String a(Composer composer, int i6) {
            composer.v(-1376593684);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1376593684, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:254)");
            }
            String string = this.f21936a.getTitle().toString();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return string;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((Composer) obj, ((Number) obj2).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function3<androidx.compose.ui.graphics.i0, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RemoteAction f21937a;

        d(RemoteAction remoteAction) {
            this.f21937a = remoteAction;
        }

        public final void a(long j6, Composer composer, int i6) {
            if (!composer.g((i6 & 17) != 16, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1261173016, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:257)");
            }
            t0.f21933a.h(this.f21937a.getIcon(), composer, 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a(((androidx.compose.ui.graphics.i0) obj).getValue(), (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    private t0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(final Drawable drawable, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(257732500);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(drawable) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (composerD.g((i7 & 3) != 2, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(257732500, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:274)");
            }
            Modifier modifierR = g3.r(Modifier.INSTANCE, b0.p.f8910a.g());
            boolean zR = composerD.R(drawable);
            Object objO = composerD.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: t0.r0
                    public final Object invoke(Object obj) {
                        return t0.k(drawable, (g2.f) obj);
                    }
                };
                composerD.I(objO);
            }
            androidx.compose.foundation.layout.p.b(androidx.compose.ui.draw.b.b(modifierR, (Function1) objO), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: t0.s0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.l(this.f21927a, drawable, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(final Icon icon, Composer composer, final int i6) {
        int i7;
        d3 d3VarF;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerD = composer.D(2116504409);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(icon) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(this) ? 32 : 16;
        }
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2116504409, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:267)");
            }
            Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            boolean zChanged = composerD.changed(icon) | composerD.changed(context);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = icon.loadDrawable(context);
                composerD.I(objO);
            }
            Drawable drawable = (Drawable) objO;
            if (drawable == null) {
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                d3VarF = composerD.F();
                if (d3VarF == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: t0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return t0.i(this.f21908a, icon, i6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                g(drawable, composerD, i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }
            d3VarF.a(function2);
        }
        composerD.r();
        d3VarF = composerD.F();
        if (d3VarF != null) {
            function2 = new Function2() { // from class: t0.q0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.j(this.f21912a, icon, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            d3VarF.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(t0 t0Var, Icon icon, int i6, Composer composer, int i7) {
        t0Var.h(icon, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(t0 t0Var, Icon icon, int i6, Composer composer, int i7) {
        t0Var.h(icon, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Drawable drawable, g2.f fVar) {
        androidx.compose.ui.graphics.c0 c0VarE = fVar.getDrawContext().e();
        drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (fVar.b() >> 32)), (int) Float.intBitsToFloat((int) (fVar.b() & 4294967295L)));
        drawable.draw(androidx.compose.ui.graphics.c.d(c0VarE));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(t0 t0Var, Drawable drawable, int i6, Composer composer, int i7) {
        t0Var.g(drawable, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Context context, TextClassification textClassification) throws PendingIntent.CanceledException {
        m0.f21897a.a(context, textClassification);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(RemoteAction remoteAction) throws PendingIntent.CanceledException {
        m0.f21897a.b(remoteAction.getActionIntent());
        return Unit.INSTANCE;
    }

    public final void o(b0.o oVar, final Context context, TextContextMenuRemoteActionItem textContextMenuRemoteActionItem) {
        if (context == null) {
            return;
        }
        int index = textContextMenuRemoteActionItem.getIndex();
        final TextClassification textClassification = textContextMenuRemoteActionItem.getTextClassification();
        if (index < 0) {
            a aVar = new a(textClassification);
            Drawable icon = textClassification.getIcon();
            b0.o.f(oVar, aVar, null, false, icon != null ? s1.v.c(-1123224187, true, new b(icon)) : null, new Function0() { // from class: t0.n0
                public final Object invoke() {
                    return t0.p(context, textClassification);
                }
            }, 6, null);
        } else {
            final RemoteAction remoteAction = textClassification.getActions().get(index);
            b0.o.f(oVar, new c(remoteAction), null, false, ((index == 0) || remoteAction.shouldShowIcon()) ? s1.v.c(-1261173016, true, new d(remoteAction)) : null, new Function0() { // from class: t0.o0
                public final Object invoke() {
                    return t0.q(remoteAction);
                }
            }, 6, null);
        }
    }
}
