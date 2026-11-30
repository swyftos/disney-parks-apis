package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u0010\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0015\u001a\u00020\u0013*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\u0013*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J#\u0010\u0019\u001a\u00020\u0013*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u0016J#\u0010\u001a\u001a\u00020\u0013*\u00020\u00112\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 ¨\u0006$"}, d2 = {"Landroidx/compose/foundation/layout/p3;", "Lw2/e0;", "Landroidx/compose/ui/Modifier$c;", "Lu3/h;", "minWidth", "minHeight", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "Lu2/o;", "Lu2/n;", "", "height", "minIntrinsicWidth", "(Lu2/o;Lu2/n;I)I", "maxIntrinsicWidth", "width", "minIntrinsicHeight", "maxIntrinsicHeight", "a", "F", "getMinWidth-D9Ej5fM", "()F", "P2", "(F)V", "b", "getMinHeight-D9Ej5fM", "O2", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/UnspecifiedConstraintsNode\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1134:1\n97#2:1135\n97#2:1146\n97#2:1157\n97#2:1159\n97#2:1161\n97#2:1163\n101#3,10:1136\n101#3,10:1147\n105#3:1158\n105#3:1160\n105#3:1162\n105#3:1164\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/UnspecifiedConstraintsNode\n*L\n1079#1:1135\n1085#1:1146\n1102#1:1157\n1110#1:1159\n1118#1:1161\n1126#1:1163\n1080#1:1136,10\n1086#1:1147,10\n1102#1:1158\n1110#1:1160\n1118#1:1162\n1126#1:1164\n*E\n"})
final class p3 extends Modifier.c implements w2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float minWidth;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float minHeight;

    public /* synthetic */ p3(float f6, float f7, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.R(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public final void O2(float f6) {
        this.minHeight = f6;
    }

    public final void P2(float f6) {
        this.minWidth = f6;
    }

    @Override // w2.e0
    public int maxIntrinsicHeight(u2.o oVar, u2.n nVar, int i6) {
        int iS = nVar.S(i6);
        int iO1 = !Float.isNaN(this.minHeight) ? oVar.o1(this.minHeight) : 0;
        return iS < iO1 ? iO1 : iS;
    }

    @Override // w2.e0
    public int maxIntrinsicWidth(u2.o oVar, u2.n nVar, int i6) {
        int iM0 = nVar.m0(i6);
        int iO1 = !Float.isNaN(this.minWidth) ? oVar.o1(this.minWidth) : 0;
        return iM0 < iO1 ? iO1 : iM0;
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public u2.e0 mo3measure3p2s80s(androidx.compose.ui.layout.m mVar, u2.c0 c0Var, long j6) {
        int iN;
        int iM;
        if (Float.isNaN(this.minWidth) || u3.b.n(j6) != 0) {
            iN = u3.b.n(j6);
        } else {
            int iO1 = mVar.o1(this.minWidth);
            iN = u3.b.l(j6);
            if (iO1 < 0) {
                iO1 = 0;
            }
            if (iO1 <= iN) {
                iN = iO1;
            }
        }
        int iL = u3.b.l(j6);
        if (Float.isNaN(this.minHeight) || u3.b.m(j6) != 0) {
            iM = u3.b.m(j6);
        } else {
            int iO2 = mVar.o1(this.minHeight);
            iM = u3.b.k(j6);
            int i6 = iO2 >= 0 ? iO2 : 0;
            if (i6 <= iM) {
                iM = i6;
            }
        }
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(u3.c.a(iN, iL, iM, u3.b.k(j6)));
        return androidx.compose.ui.layout.m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new Function1() { // from class: androidx.compose.foundation.layout.o3
            public final Object invoke(Object obj) {
                return p3.N2(vVarN0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // w2.e0
    public int minIntrinsicHeight(u2.o oVar, u2.n nVar, int i6) {
        int iA0 = nVar.a0(i6);
        int iO1 = !Float.isNaN(this.minHeight) ? oVar.o1(this.minHeight) : 0;
        return iA0 < iO1 ? iO1 : iA0;
    }

    @Override // w2.e0
    public int minIntrinsicWidth(u2.o oVar, u2.n nVar, int i6) {
        int iK0 = nVar.k0(i6);
        int iO1 = !Float.isNaN(this.minWidth) ? oVar.o1(this.minWidth) : 0;
        return iK0 < iO1 ? iO1 : iK0;
    }

    private p3(float f6, float f7) {
        this.minWidth = f6;
        this.minHeight = f7;
    }
}
