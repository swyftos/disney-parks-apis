package p005k0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p008n1.b3;
import p008n1.m;
import p008n1.w3;
import v1.v;
import x1.k;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lk0/x;", "itemProvider", "Lk0/v1;", "Lx1/k;", "saveableStateHolder", "", "index", "", "key", "", "b", "(Lk0/x;Ljava/lang/Object;ILjava/lang/Object;Ln1/m;I)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class w {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f17407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f17408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f17409c;

        a(x xVar, int i6, Object obj) {
            this.f17407a = xVar;
            this.f17408b = i6;
            this.f17409c = obj;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(980966366, i6, -1, "androidx.compose.foundation.lazy.layout.SkippableItem.<anonymous> (LazyLayoutItemContentFactory.kt:126)");
            }
            this.f17407a.g(this.f17408b, this.f17409c, mVar, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(final x xVar, final Object obj, final int i6, final Object obj2, m mVar, final int i7) {
        int i8;
        m mVarA = mVar.A(1439843069);
        if ((i7 & 6) == 0) {
            i8 = (mVarA.changed(xVar) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= mVarA.changed(obj) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i8 |= mVarA.w(i6) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i8 |= mVarA.changed(obj2) ? 2048 : 1024;
        }
        if (mVarA.e((i8 & 1171) != 1170, i8 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(1439843069, i8, -1, "androidx.compose.foundation.lazy.layout.SkippableItem (LazyLayoutItemContentFactory.kt:124)");
            }
            ((k) obj).c(obj2, v.e(980966366, true, new a(xVar, i6, obj2), mVarA, 54), mVarA, 48);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: k0.v
                public final Object invoke(Object obj3, Object obj4) {
                    return w.c(xVar, obj, i6, obj2, i7, (m) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(x xVar, Object obj, int i6, Object obj2, int i7, m mVar, int i8) {
        b(xVar, obj, i6, obj2, mVar, b3.a(i7 | 1));
        return Unit.INSTANCE;
    }
}
