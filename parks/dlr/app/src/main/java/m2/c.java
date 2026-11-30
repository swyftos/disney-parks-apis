package m2;

import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.e1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u001d\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0006*\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010,\u001a\u00020&2\u0006\u0010'\u001a\u00020&8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R$\u00101\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R6\u00109\u001a\b\u0012\u0004\u0012\u000203022\f\u0010'\u001a\b\u0012\u0004\u0012\u000203028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010$\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0016\u0010:\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010)R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R0\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0018\u00010?8\u0010@\u0010X\u0090\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010@\u001a\u0004\b\u001f\u0010A\"\u0004\b(\u0010BR \u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010@R*\u0010I\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010E\u001a\u0004\bF\u0010\u001d\"\u0004\bG\u0010HR*\u0010P\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR*\u0010S\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010K\u001a\u0004\bQ\u0010M\"\u0004\bR\u0010OR*\u0010V\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010K\u001a\u0004\bT\u0010M\"\u0004\bU\u0010OR*\u0010Y\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010K\u001a\u0004\bW\u0010M\"\u0004\bX\u0010OR*\u0010\\\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010K\u001a\u0004\bZ\u0010M\"\u0004\b[\u0010OR*\u0010_\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010K\u001a\u0004\b]\u0010M\"\u0004\b^\u0010OR*\u0010b\u001a\u00020J2\u0006\u0010'\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010K\u001a\u0004\b`\u0010M\"\u0004\ba\u0010OR\u0016\u0010c\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010)R\u0014\u0010d\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010+R\u0011\u0010f\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b4\u0010e¨\u0006g"}, d2 = {"Lm2/c;", "Lm2/l;", "<init>", "()V", "Landroidx/compose/ui/graphics/a0;", "brush", "", "l", "(Landroidx/compose/ui/graphics/a0;)V", "Landroidx/compose/ui/graphics/i0;", "color", "m", "(J)V", "node", "n", "(Lm2/l;)V", "k", "x", "y", "", "index", "instance", "i", "(ILm2/l;)V", "Lj2/f;", "a", "(Lj2/f;)V", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/graphics/e1;", "b", "[F", "groupMatrix", "", "c", "Ljava/util/List;", "children", "", "value", "d", "Z", "j", "()Z", "isTintable", "e", "J", "g", "()J", "tintColor", "", "Lm2/h;", "f", "getClipPathData", "()Ljava/util/List;", "o", "(Ljava/util/List;)V", "clipPathData", "isClipPathDirty", "Landroidx/compose/ui/graphics/k1;", "h", "Landroidx/compose/ui/graphics/k1;", "clipPath", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "invalidateListener", "wrappedListener", "Ljava/lang/String;", "getName", "p", "(Ljava/lang/String;)V", "name", "", "F", "getRotation", "()F", "s", "(F)V", "rotation", "getPivotX", "q", "pivotX", "getPivotY", "r", "pivotY", "getScaleX", "t", "scaleX", "getScaleY", "u", "scaleY", "getTranslationX", "v", "translationX", "getTranslationY", "w", "translationY", "isMatrixDirty", "willClipPath", "()I", "numChildren", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/GroupComponent\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,645:1\n635#2:646\n640#2:647\n249#3,8:648\n257#3:657\n259#3,4:663\n1#4:656\n35#5,5:658\n35#5,5:667\n*S KotlinDebug\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/GroupComponent\n*L\n409#1:646\n410#1:647\n608#1:648,8\n608#1:657\n608#1:663,4\n615#1:658,5\n621#1:667,5\n*E\n"})
public final class c extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private float[] groupMatrix;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<l> children;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isTintable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long tintColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private List<? extends h> clipPathData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isClipPathDirty;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private k1 clipPath;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super l, Unit> invalidateListener;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<l, Unit> wrappedListener;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private String name;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private float rotation;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private float pivotX;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private float pivotY;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private float scaleX;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private float scaleY;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float translationX;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean isMatrixDirty;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lm2/l;", "node", "", "a", "(Lm2/l;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<l, Unit> {
        a() {
            super(1);
        }

        public final void a(l lVar) {
            c.this.n(lVar);
            Function1<l, Unit> function1B = c.this.b();
            if (function1B != null) {
                function1B.invoke(lVar);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((l) obj);
            return Unit.INSTANCE;
        }
    }

    public c() {
        super(null);
        this.children = new ArrayList();
        this.isTintable = true;
        this.tintColor = i0.INSTANCE.j();
        this.clipPathData = o.d();
        this.isClipPathDirty = true;
        this.wrappedListener = new a();
        this.name = "";
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.isMatrixDirty = true;
    }

    private final boolean h() {
        return !this.clipPathData.isEmpty();
    }

    private final void k() {
        this.isTintable = false;
        this.tintColor = i0.INSTANCE.j();
    }

    private final void l(a0 brush) {
        if (this.isTintable && brush != null) {
            if (brush instanceof SolidColor) {
                m(((SolidColor) brush).getValue());
            } else {
                k();
            }
        }
    }

    private final void m(long color) {
        if (this.isTintable && color != 16) {
            long j6 = this.tintColor;
            if (j6 == 16) {
                this.tintColor = color;
            } else {
                if (o.e(j6, color)) {
                    return;
                }
                k();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(l node) {
        if (node instanceof g) {
            g gVar = (g) node;
            l(gVar.getFill());
            l(gVar.getStroke());
        } else if (node instanceof c) {
            c cVar = (c) node;
            if (cVar.isTintable && this.isTintable) {
                m(cVar.tintColor);
            } else {
                k();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void x() throws NoWhenBranchMatchedException {
        if (h()) {
            k1 k1VarA = this.clipPath;
            if (k1VarA == null) {
                k1VarA = androidx.compose.ui.graphics.s.a();
                this.clipPath = k1VarA;
            }
            k.c(this.clipPathData, k1VarA);
        }
    }

    private final void y() {
        float[] fArrC = this.groupMatrix;
        if (fArrC == null) {
            fArrC = e1.c(null, 1, null);
            this.groupMatrix = fArrC;
        } else {
            e1.i(fArrC);
        }
        float[] fArr = fArrC;
        e1.q(fArr, this.pivotX + this.translationX, this.pivotY + this.translationY, 0.0f, 4, null);
        e1.l(fArr, this.rotation);
        e1.m(fArr, this.scaleX, this.scaleY, 1.0f);
        e1.q(fArr, -this.pivotX, -this.pivotY, 0.0f, 4, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // m2.l
    public void a(@NotNull j2.f fVar) throws NoWhenBranchMatchedException {
        if (this.isMatrixDirty) {
            y();
            this.isMatrixDirty = false;
        }
        if (this.isClipPathDirty) {
            x();
            this.isClipPathDirty = false;
        }
        j2.d drawContext = fVar.getDrawContext();
        long jB = drawContext.b();
        drawContext.d().u();
        try {
            j2.h transform = drawContext.getTransform();
            float[] fArr = this.groupMatrix;
            if (fArr != null) {
                transform.a(e1.a(fArr).getValues());
            }
            k1 k1Var = this.clipPath;
            if (h() && k1Var != null) {
                j2.h.g(transform, k1Var, 0, 2, null);
            }
            List<l> list = this.children;
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                list.get(i6).a(fVar);
            }
        } finally {
            drawContext.d().o();
            drawContext.e(jB);
        }
    }

    @Override // m2.l
    @Nullable
    public Function1<l, Unit> b() {
        return this.invalidateListener;
    }

    @Override // m2.l
    public void d(@Nullable Function1<? super l, Unit> function1) {
        this.invalidateListener = function1;
    }

    public final int f() {
        return this.children.size();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getTintColor() {
        return this.tintColor;
    }

    public final void i(int index, @NotNull l instance) {
        if (index < f()) {
            this.children.set(index, instance);
        } else {
            this.children.add(instance);
        }
        n(instance);
        instance.d(this.wrappedListener);
        c();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsTintable() {
        return this.isTintable;
    }

    public final void o(@NotNull List<? extends h> list) {
        this.clipPathData = list;
        this.isClipPathDirty = true;
        c();
    }

    public final void p(@NotNull String str) {
        this.name = str;
        c();
    }

    public final void q(float f6) {
        this.pivotX = f6;
        this.isMatrixDirty = true;
        c();
    }

    public final void r(float f6) {
        this.pivotY = f6;
        this.isMatrixDirty = true;
        c();
    }

    public final void s(float f6) {
        this.rotation = f6;
        this.isMatrixDirty = true;
        c();
    }

    public final void t(float f6) {
        this.scaleX = f6;
        this.isMatrixDirty = true;
        c();
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("VGroup: ");
        sb.append(this.name);
        List<l> list = this.children;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            l lVar = list.get(i6);
            sb.append("\t");
            sb.append(lVar.toString());
            sb.append("\n");
        }
        return sb.toString();
    }

    public final void u(float f6) {
        this.scaleY = f6;
        this.isMatrixDirty = true;
        c();
    }

    public final void v(float f6) {
        this.translationX = f6;
        this.isMatrixDirty = true;
        c();
    }

    public final void w(float f6) {
        this.translationY = f6;
        this.isMatrixDirty = true;
        c();
    }
}
