package ei;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.Base64;
import com.baidu.mapsdkplatform.comapi.d;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import d3.a0;
import d3.l;
import d3.n;
import d3.o;
import d3.p;
import d3.v;
import e2.b;
import e2.g;
import e2.k;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import si.e;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00062\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0012\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u001a\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001c¨\u0006\u001d"}, d2 = {"Lei/a;", "", "Ldi/a;", "composeTreeWalker", "<init>", "(Ldi/a;)V", "Ldi/d;", "rootLayoutNode", "", "clipToParent", "Lkotlin/Function1;", "Landroid/graphics/Rect;", "", "bitmapProvider", "Lsi/e;", d.a, "(Ldi/d;ZLkotlin/jvm/functions/Function1;)Lsi/e;", "node", "nodeBounds", "a", "(Ldi/d;Lkotlin/jvm/functions/Function1;Landroid/graphics/Rect;)Ljava/lang/String;", "Ld3/v;", "nodeNullable", "Lii/a;", "classNameResolver", "Lsi/e$a;", "b", "(Ld3/v;Lii/a;)Lsi/e$a;", "Ldi/a;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewNodeProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewNodeProcessor.kt\ncom/contentsquare/android/compose/analytics/ViewNodeProcessor\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,181:1\n90#2,6:182\n*S KotlinDebug\n*F\n+ 1 ViewNodeProcessor.kt\ncom/contentsquare/android/compose/analytics/ViewNodeProcessor\n*L\n132#1:182,6\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e2.a composeTreeWalker;

    /* JADX INFO: renamed from: ei.a$a, reason: collision with other inner class name */
    @SourceDebugExtension({"SMAP\nViewNodeProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewNodeProcessor.kt\ncom/contentsquare/android/compose/analytics/ViewNodeProcessor$process$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,181:1\n2624#2,3:182\n*S KotlinDebug\n*F\n+ 1 ViewNodeProcessor.kt\ncom/contentsquare/android/compose/analytics/ViewNodeProcessor$process$1\n*L\n83#1:182,3\n*E\n"})
    public static final class C0165a implements b<e> {
        public final /* synthetic */ Function1<Rect, String> a;
        public final /* synthetic */ a b;
        public final /* synthetic */ Ref.ObjectRef<e> c;

        /* JADX WARN: Multi-variable type inference failed */
        public C0165a(Function1<? super Rect, String> function1, a aVar, Ref.ObjectRef<e> objectRef) {
            this.a = function1;
            this.b = aVar;
            this.c = objectRef;
        }

        @Override // e2.b
        public final e a(e eVar, e2.d dVar, g gVar, g gVar2, String str, int i, float f) {
            String str2;
            boolean z;
            List<e> listG;
            o oVarP;
            String strA;
            o oVarP2;
            e eVar2 = eVar;
            Intrinsics.checkNotNullParameter(dVar, "node");
            Intrinsics.checkNotNullParameter(gVar, "bounds");
            Intrinsics.checkNotNullParameter(gVar2, "<anonymous parameter 3>");
            Intrinsics.checkNotNullParameter(str, "nodeName");
            v vVarG = dVar.g();
            Rect rect = new Rect(MathKt.roundToInt(gVar.i()), MathKt.roundToInt(gVar.l()), MathKt.roundToInt(gVar.j()), MathKt.roundToInt(gVar.e()));
            float fM = this.a != null ? dVar.m() : 1.0f;
            Integer numB = dVar.b();
            String strO = numB != null ? ej.g.o(numB.intValue()) : null;
            if (this.a == null || strO != null) {
                str2 = null;
            } else {
                if (dVar.getChildren().isEmpty()) {
                    strA = (String) this.a.invoke(rect);
                } else {
                    strA = ((vVarG == null || (oVarP2 = vVarG.p()) == null || !oVarP2.f(n.a.u())) && vVarG != null && (oVarP = vVarG.p()) != null && oVarP.f(a0.a.D())) ? (String) this.a.invoke(rect) : this.b.a(dVar, this.a, rect);
                }
                str2 = strA;
            }
            if (strO == null || !StringsKt.startsWith$default(strO, "#00", false, 2, (Object) null)) {
                z = false;
            } else {
                List<e2.d> children = dVar.getChildren();
                if (!(children instanceof Collection) || !children.isEmpty()) {
                    Iterator<T> it = children.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!((e2.d) it.next()).getBounds().q()) {
                                z = false;
                            }
                        }
                    }
                }
                z = true;
            }
            if (strO == null) {
                strO = "#00FFFFFF";
            }
            e eVar3 = new e(String.valueOf(dVar.n().v()), str, eVar2, rect, dVar.h(), dVar.isVisible(), i, fM, strO, str2, null, a.c(this.b, vVarG, null, 2, null), dVar.k(), z, dVar.f(), dVar.c(), BmLocated.HALF_TOP, null);
            Ref.ObjectRef<e> objectRef = this.c;
            if (objectRef.element == null) {
                objectRef.element = eVar3;
                return eVar3;
            }
            if (eVar2 != null && (listG = eVar2.g()) != null) {
                listG.add(eVar3);
            }
            return eVar3;
        }
    }

    public a(e2.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "composeTreeWalker");
        this.composeTreeWalker = aVar;
    }

    public static /* synthetic */ e.a c(a aVar, v vVar, d3.a aVar2, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar2 = new d3.b();
        }
        return aVar.b(vVar, aVar2);
    }

    public final String a(e2.d node, Function1<? super Rect, String> bitmapProvider, Rect nodeBounds) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(bitmapProvider, "bitmapProvider");
        Intrinsics.checkNotNullParameter(nodeBounds, "nodeBounds");
        long jK = node.getBounds().k();
        if (k.k(jK)) {
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) k.i(jK), (int) k.g(jK), Bitmap.Config.ARGB_8888);
            if (node.l(new Canvas(bitmapCreateBitmap))) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            }
        } catch (Exception unused) {
        }
        return (String) bitmapProvider.invoke(nodeBounds);
    }

    public final e.a b(v nodeNullable, d3.a classNameResolver) {
        Intrinsics.checkNotNullParameter(classNameResolver, "classNameResolver");
        if (nodeNullable == null) {
            return e.a.b.a;
        }
        o oVarP = nodeNullable.p();
        a0 a0Var = a0.a;
        l lVar = (l) p.a(oVarP, a0Var.O());
        o oVarP2 = nodeNullable.p();
        n nVar = n.a;
        d3.a aVar = (d3.a) p.a(oVarP2, nVar.u());
        Function2 function2 = aVar != null ? (Function2) aVar.a() : null;
        if (lVar == null || function2 == null) {
            return e.a.b.a;
        }
        boolean zE = d3.v.e(nodeNullable.r().w(), classNameResolver);
        d3.b bVar = (d3.b) p.a(nodeNullable.p(), a0Var.a());
        int iMax = Math.max(bVar != null ? bVar.a() : 0, zE ? 1 : 0);
        d3.a aVar2 = (d3.a) p.a(nodeNullable.p(), nVar.w());
        return (iMax <= 0 || (aVar2 != null ? (Function1) aVar2.a() : null) == null) ? e.a.C0247a.a : new e.a.c(iMax);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final e d(e2.d rootLayoutNode, boolean clipToParent, Function1<? super Rect, String> bitmapProvider) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(rootLayoutNode, "rootLayoutNode");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        e2.a.f(this.composeTreeWalker, rootLayoutNode, clipToParent, false, 0L, new C0165a(bitmapProvider, this, objectRef), 12, null);
        return (e) objectRef.element;
    }

    public /* synthetic */ a(e2.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new e2.a() : aVar);
    }
}
