package u0;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.textclassifier.TextClassification;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.w3;
import s0.TextContextMenuRemoteActionItem;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\u00020\u0006*\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lu0/t0;", "", "<init>", "()V", "Landroid/graphics/drawable/Icon;", "icon", "", "h", "(Landroid/graphics/drawable/Icon;Ln1/m;I)V", "Landroid/graphics/drawable/Drawable;", "drawable", "g", "(Landroid/graphics/drawable/Drawable;Ln1/m;I)V", "Lc0/o;", "Landroid/content/Context;", "context", "Ls0/h;", "component", "o", "(Lc0/o;Landroid/content/Context;Ls0/h;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultTextContextMenuDropdownProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/TextContextMenuHelperApi28\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,286:1\n1#2:287\n75#3:288\n1282#4,6:289\n1282#4,6:295\n233#5:301\n57#6:302\n61#6:305\n60#7:303\n70#7:306\n22#8:304\n*S KotlinDebug\n*F\n+ 1 DefaultTextContextMenuDropdownProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/TextContextMenuHelperApi28\n*L\n269#1:288\n270#1:289,6\n277#1:295,6\n278#1:301\n279#1:302\n279#1:305\n279#1:303\n279#1:306\n279#1:304\n*E\n"})
final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final t0 f22071a = new t0();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<p008n1.m, Integer, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextClassification f22072a;

        a(TextClassification textClassification) {
            this.f22072a = textClassification;
        }

        public final String a(p008n1.m mVar, int i6) {
            mVar.s(950061013);
            if (p008n1.w.P()) {
                p008n1.w.Y(950061013, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:246)");
            }
            String strValueOf = String.valueOf(this.f22072a.getLabel());
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return strValueOf;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((p008n1.m) obj, ((Number) obj2).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<androidx.compose.ui.graphics.i0, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Drawable f22073a;

        b(Drawable drawable) {
            this.f22073a = drawable;
        }

        public final void a(long j6, p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 17) != 16, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1123224187, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:247)");
            }
            t0.f22071a.g(this.f22073a, mVar, 48);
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
    static final class c implements Function2<p008n1.m, Integer, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RemoteAction f22074a;

        c(RemoteAction remoteAction) {
            this.f22074a = remoteAction;
        }

        public final String a(p008n1.m mVar, int i6) {
            mVar.s(-1376593684);
            if (p008n1.w.P()) {
                p008n1.w.Y(-1376593684, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:254)");
            }
            String string = this.f22074a.getTitle().toString();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return string;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((p008n1.m) obj, ((Number) obj2).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function3<androidx.compose.ui.graphics.i0, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RemoteAction f22075a;

        d(RemoteAction remoteAction) {
            this.f22075a = remoteAction;
        }

        public final void a(long j6, p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 17) != 16, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1261173016, i6, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:257)");
            }
            t0.f22071a.h(this.f22075a.getIcon(), mVar, 48);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a(((androidx.compose.ui.graphics.i0) obj).getValue(), (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    private t0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(final Drawable drawable, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(257732500);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(drawable) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (mVarA.e((i7 & 3) != 2, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(257732500, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:274)");
            }
            androidx.compose.ui.e eVarR = i3.r(androidx.compose.ui.e.INSTANCE, c0.p.f8602a.g());
            boolean zP = mVarA.P(drawable);
            Object objN = mVarA.N();
            if (zP || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: u0.r0
                    public final Object invoke(Object obj) {
                        return t0.k(drawable, (j2.f) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.foundation.layout.q.b(androidx.compose.ui.draw.b.b(eVarR, (Function1) objN), mVarA, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: u0.s0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.l(this.f22065a, drawable, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(final Icon icon, p008n1.m mVar, final int i6) {
        int i7;
        w3 w3VarC;
        Function2<? super p008n1.m, ? super Integer, Unit> function2;
        p008n1.m mVarA = mVar.A(2116504409);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(icon) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(this) ? 32 : 16;
        }
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(2116504409, i7, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:267)");
            }
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            boolean zChanged = mVarA.changed(icon) | mVarA.changed(context);
            Object objN = mVarA.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = icon.loadDrawable(context);
                mVarA.G(objN);
            }
            Drawable drawable = (Drawable) objN;
            if (drawable == null) {
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                w3VarC = mVarA.C();
                if (w3VarC == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: u0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return t0.i(this.f22046a, icon, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                g(drawable, mVarA, i7 & 112);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            }
            w3VarC.a(function2);
        }
        mVarA.n();
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            function2 = new Function2() { // from class: u0.q0
                public final Object invoke(Object obj, Object obj2) {
                    return t0.j(this.f22050a, icon, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            };
            w3VarC.a(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(t0 t0Var, Icon icon, int i6, p008n1.m mVar, int i7) {
        t0Var.h(icon, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(t0 t0Var, Icon icon, int i6, p008n1.m mVar, int i7) {
        t0Var.h(icon, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(Drawable drawable, j2.f fVar) {
        androidx.compose.ui.graphics.c0 c0VarD = fVar.getDrawContext().d();
        drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (fVar.b() >> 32)), (int) Float.intBitsToFloat((int) (fVar.b() & 4294967295L)));
        drawable.draw(androidx.compose.ui.graphics.c.d(c0VarD));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(t0 t0Var, Drawable drawable, int i6, p008n1.m mVar, int i7) {
        t0Var.g(drawable, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Context context, TextClassification textClassification) throws PendingIntent.CanceledException {
        m0.f22035a.a(context, textClassification);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(RemoteAction remoteAction) throws PendingIntent.CanceledException {
        m0.f22035a.b(remoteAction.getActionIntent());
        return Unit.INSTANCE;
    }

    public final void o(@NotNull c0.o oVar, @Nullable final Context context, @NotNull TextContextMenuRemoteActionItem textContextMenuRemoteActionItem) {
        if (context == null) {
            return;
        }
        int index = textContextMenuRemoteActionItem.getIndex();
        final TextClassification textClassification = textContextMenuRemoteActionItem.getTextClassification();
        if (index < 0) {
            a aVar = new a(textClassification);
            Drawable icon = textClassification.getIcon();
            c0.o.f(oVar, aVar, null, false, icon != null ? v1.v.c(-1123224187, true, new b(icon)) : null, new Function0() { // from class: u0.n0
                public final Object invoke() {
                    return t0.p(context, textClassification);
                }
            }, 6, null);
        } else {
            final RemoteAction remoteAction = textClassification.getActions().get(index);
            c0.o.f(oVar, new c(remoteAction), null, false, ((index == 0) || remoteAction.shouldShowIcon()) ? v1.v.c(-1261173016, true, new d(remoteAction)) : null, new Function0() { // from class: u0.o0
                public final Object invoke() {
                    return t0.q(remoteAction);
                }
            }, 6, null);
        }
    }
}
