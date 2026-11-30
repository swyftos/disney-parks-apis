package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0014\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0019\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ#\u0010\u001d\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ#\u0010\u001e\u001a\u00020\u0017*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010 \u001a\u0004\b,\u0010\"\"\u0004\b-\u0010$R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0018\u00107\u001a\u00020\u000f*\u0002048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Landroidx/compose/foundation/layout/i3;", "Lw2/e0;", "Landroidx/compose/ui/Modifier$c;", "Lu3/h;", "minWidth", "minHeight", "maxWidth", "maxHeight", "", "enforceIncoming", "<init>", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "Lu2/o;", "Lu2/n;", "", "height", "minIntrinsicWidth", "(Lu2/o;Lu2/n;I)I", "width", "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "a", "F", "getMinWidth-D9Ej5fM", "()F", "T2", "(F)V", "b", "getMinHeight-D9Ej5fM", "S2", "c", "getMaxWidth-D9Ej5fM", "R2", "d", "getMaxHeight-D9Ej5fM", "Q2", "e", "Z", "getEnforceIncoming", "()Z", "P2", "(Z)V", "Lu3/d;", "N2", "(Lu3/d;)J", "targetConstraints", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeNode\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1134:1\n97#2:1135\n97#2:1137\n97#2:1139\n97#2:1150\n97#2:1161\n97#2:1163\n97#2:1165\n97#2:1167\n105#3:1136\n105#3:1138\n101#3,10:1140\n101#3,10:1151\n110#3:1162\n105#3:1164\n110#3:1166\n105#3:1168\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeNode\n*L\n789#1:1135\n795#1:1137\n801#1:1139\n809#1:1150\n834#1:1161\n840#1:1163\n846#1:1165\n852#1:1167\n790#1:1136\n796#1:1138\n802#1:1140,10\n810#1:1151,10\n837#1:1162\n843#1:1164\n849#1:1166\n855#1:1168\n*E\n"})
final class i3 extends Modifier.c implements w2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float minWidth;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float minHeight;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float maxWidth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float maxHeight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean enforceIncoming;

    public /* synthetic */ i3(float f6, float f7, float f8, float f9, boolean z6, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9, z6);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    private final long N2(u3.d dVar) {
        int iO1;
        int iO2;
        int iO3;
        int i6 = 0;
        if (Float.isNaN(this.maxWidth)) {
            iO1 = Integer.MAX_VALUE;
        } else {
            iO1 = dVar.o1(this.maxWidth);
            if (iO1 < 0) {
                iO1 = 0;
            }
        }
        if (Float.isNaN(this.maxHeight)) {
            iO2 = Integer.MAX_VALUE;
        } else {
            iO2 = dVar.o1(this.maxHeight);
            if (iO2 < 0) {
                iO2 = 0;
            }
        }
        if (Float.isNaN(this.minWidth)) {
            iO3 = 0;
        } else {
            iO3 = dVar.o1(this.minWidth);
            if (iO3 < 0) {
                iO3 = 0;
            }
            if (iO3 > iO1) {
                iO3 = iO1;
            }
            if (iO3 == Integer.MAX_VALUE) {
                iO3 = 0;
            }
        }
        if (!Float.isNaN(this.minHeight)) {
            int iO4 = dVar.o1(this.minHeight);
            if (iO4 < 0) {
                iO4 = 0;
            }
            if (iO4 > iO2) {
                iO4 = iO2;
            }
            if (iO4 != Integer.MAX_VALUE) {
                i6 = iO4;
            }
        }
        return u3.c.a(iO3, iO1, i6, iO2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O2(androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.R(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public final void P2(boolean z6) {
        this.enforceIncoming = z6;
    }

    public final void Q2(float f6) {
        this.maxHeight = f6;
    }

    public final void R2(float f6) {
        this.maxWidth = f6;
    }

    public final void S2(float f6) {
        this.minHeight = f6;
    }

    public final void T2(float f6) {
        this.minWidth = f6;
    }

    @Override // w2.e0
    public int maxIntrinsicHeight(u2.o oVar, u2.n nVar, int i6) {
        long jN2 = N2(oVar);
        if (u3.b.i(jN2)) {
            return u3.b.k(jN2);
        }
        if (!this.enforceIncoming) {
            i6 = u3.c.g(jN2, i6);
        }
        return u3.c.f(jN2, nVar.S(i6));
    }

    @Override // w2.e0
    public int maxIntrinsicWidth(u2.o oVar, u2.n nVar, int i6) {
        long jN2 = N2(oVar);
        if (u3.b.j(jN2)) {
            return u3.b.l(jN2);
        }
        if (!this.enforceIncoming) {
            i6 = u3.c.f(jN2, i6);
        }
        return u3.c.g(jN2, nVar.m0(i6));
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public u2.e0 mo3measure3p2s80s(androidx.compose.ui.layout.m mVar, u2.c0 c0Var, long j6) {
        int iN;
        int iL;
        int iM;
        int iK;
        long jA;
        long jN2 = N2(mVar);
        if (this.enforceIncoming) {
            jA = u3.c.e(j6, jN2);
        } else {
            if (Float.isNaN(this.minWidth)) {
                iN = u3.b.n(j6);
                int iL2 = u3.b.l(jN2);
                if (iN > iL2) {
                    iN = iL2;
                }
            } else {
                iN = u3.b.n(jN2);
            }
            if (Float.isNaN(this.maxWidth)) {
                iL = u3.b.l(j6);
                int iN2 = u3.b.n(jN2);
                if (iL < iN2) {
                    iL = iN2;
                }
            } else {
                iL = u3.b.l(jN2);
            }
            if (Float.isNaN(this.minHeight)) {
                iM = u3.b.m(j6);
                int iK2 = u3.b.k(jN2);
                if (iM > iK2) {
                    iM = iK2;
                }
            } else {
                iM = u3.b.m(jN2);
            }
            if (Float.isNaN(this.maxHeight)) {
                iK = u3.b.k(j6);
                int iM2 = u3.b.m(jN2);
                if (iK < iM2) {
                    iK = iM2;
                }
            } else {
                iK = u3.b.k(jN2);
            }
            jA = u3.c.a(iN, iL, iM, iK);
        }
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(jA);
        return androidx.compose.ui.layout.m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new Function1() { // from class: androidx.compose.foundation.layout.h3
            public final Object invoke(Object obj) {
                return i3.O2(vVarN0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // w2.e0
    public int minIntrinsicHeight(u2.o oVar, u2.n nVar, int i6) {
        long jN2 = N2(oVar);
        if (u3.b.i(jN2)) {
            return u3.b.k(jN2);
        }
        if (!this.enforceIncoming) {
            i6 = u3.c.g(jN2, i6);
        }
        return u3.c.f(jN2, nVar.a0(i6));
    }

    @Override // w2.e0
    public int minIntrinsicWidth(u2.o oVar, u2.n nVar, int i6) {
        long jN2 = N2(oVar);
        if (u3.b.j(jN2)) {
            return u3.b.l(jN2);
        }
        if (!this.enforceIncoming) {
            i6 = u3.c.f(jN2, i6);
        }
        return u3.c.g(jN2, nVar.k0(i6));
    }

    private i3(float f6, float f7, float f8, float f9, boolean z6) {
        this.minWidth = f6;
        this.minHeight = f7;
        this.maxWidth = f8;
        this.maxHeight = f9;
        this.enforceIncoming = z6;
    }
}
