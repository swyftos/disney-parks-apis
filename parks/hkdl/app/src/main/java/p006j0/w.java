package p006j0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p008k1.d3;
import p008k1.k2;
import s1.v;
import u1.k;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lj0/x;", "itemProvider", "Lj0/v1;", "Lu1/k;", "saveableStateHolder", "", "index", "", "key", "", "b", "(Lj0/x;Ljava/lang/Object;ILjava/lang/Object;Landroidx/compose/runtime/Composer;I)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class w {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f17533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f17534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f17535c;

        a(x xVar, int i6, Object obj) {
            this.f17533a = xVar;
            this.f17534b = i6;
            this.f17535c = obj;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(980966366, i6, -1, "androidx.compose.foundation.lazy.layout.SkippableItem.<anonymous> (LazyLayoutItemContentFactory.kt:126)");
            }
            this.f17533a.g(this.f17534b, this.f17535c, composer, 0);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(final x xVar, final Object obj, final int i6, final Object obj2, Composer composer, final int i7) {
        int i8;
        Composer composerD = composer.D(1439843069);
        if ((i7 & 6) == 0) {
            i8 = (composerD.changed(xVar) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= composerD.changed(obj) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i8 |= composerD.z(i6) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i8 |= composerD.changed(obj2) ? 2048 : 1024;
        }
        if (composerD.g((i8 & 1171) != 1170, i8 & 1)) {
            if (d.P()) {
                d.Y(1439843069, i8, -1, "androidx.compose.foundation.lazy.layout.SkippableItem (LazyLayoutItemContentFactory.kt:124)");
            }
            ((k) obj).e(obj2, v.e(980966366, true, new a(xVar, i6, obj2), composerD, 54), composerD, 48);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: j0.v
                public final Object invoke(Object obj3, Object obj4) {
                    return w.c(xVar, obj, i6, obj2, i7, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(x xVar, Object obj, int i6, Object obj2, int i7, Composer composer, int i8) {
        b(xVar, obj, i6, obj2, composer, k2.a(i7 | 1));
        return Unit.INSTANCE;
    }
}
