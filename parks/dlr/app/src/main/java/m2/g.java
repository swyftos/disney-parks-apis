package m2;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.n1;
import j2.Stroke;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0013\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u0012R.\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010#\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R6\u0010+\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u00103\u001a\u00020,2\u0006\u0010\r\u001a\u00020,8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R*\u00107\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001e\u001a\u0004\b5\u0010 \"\u0004\b6\u0010\"R*\u0010:\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b8\u0010 \"\u0004\b9\u0010\"R.\u0010<\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0016\u001a\u0004\b4\u0010\u0018\"\u0004\b;\u0010\u001aR*\u0010@\u001a\u00020=2\u0006\u0010\r\u001a\u00020=8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010.\u001a\u0004\b>\u00100\"\u0004\b?\u00102R*\u0010D\u001a\u00020A2\u0006\u0010\r\u001a\u00020A8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010.\u001a\u0004\bB\u00100\"\u0004\bC\u00102R*\u0010G\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001e\u001a\u0004\bE\u0010 \"\u0004\bF\u0010\"R*\u0010J\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010\u001e\u001a\u0004\bH\u0010 \"\u0004\bI\u0010\"R*\u0010M\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001e\u001a\u0004\bK\u0010 \"\u0004\bL\u0010\"R*\u0010P\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010\u001e\u001a\u0004\bN\u0010 \"\u0004\bO\u0010\"R\u0016\u0010S\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010RR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010RR\u0016\u0010U\u001a\u00020Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010RR\u0018\u0010X\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010WR\u0014\u0010[\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010ZR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ZR\u001b\u0010`\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010^\u001a\u0004\b-\u0010_¨\u0006a"}, d2 = {"Lm2/g;", "Lm2/l;", "<init>", "()V", "", "v", "w", "Lj2/f;", "a", "(Lj2/f;)V", "", "toString", "()Ljava/lang/String;", "value", "b", "Ljava/lang/String;", "getName", "j", "(Ljava/lang/String;)V", "name", "Landroidx/compose/ui/graphics/a0;", "c", "Landroidx/compose/ui/graphics/a0;", "e", "()Landroidx/compose/ui/graphics/a0;", "h", "(Landroidx/compose/ui/graphics/a0;)V", "fill", "", "d", "F", "getFillAlpha", "()F", "i", "(F)V", "fillAlpha", "", "Lm2/h;", "Ljava/util/List;", "getPathData", "()Ljava/util/List;", "k", "(Ljava/util/List;)V", "pathData", "Landroidx/compose/ui/graphics/m1;", "f", "I", "getPathFillType-Rg-k1Os", "()I", "l", "(I)V", "pathFillType", "g", "getStrokeAlpha", "n", "strokeAlpha", "getStrokeLineWidth", "r", "strokeLineWidth", "m", "stroke", "Landroidx/compose/ui/graphics/z1;", "getStrokeLineCap-KaPHkGw", "o", "strokeLineCap", "Landroidx/compose/ui/graphics/a2;", "getStrokeLineJoin-LxFBmk8", "p", "strokeLineJoin", "getStrokeLineMiter", "q", "strokeLineMiter", "getTrimPathStart", "u", "trimPathStart", "getTrimPathEnd", "s", "trimPathEnd", "getTrimPathOffset", "t", "trimPathOffset", "", "Z", "isPathDirty", "isStrokeDirty", "isTrimPathDirty", "Lj2/k;", "Lj2/k;", "strokeStyle", "Landroidx/compose/ui/graphics/k1;", "Landroidx/compose/ui/graphics/k1;", "path", "renderPath", "Landroidx/compose/ui/graphics/n1;", "Lkotlin/Lazy;", "()Landroidx/compose/ui/graphics/n1;", "pathMeasure", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/PathComponent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,645:1\n1#2:646\n*E\n"})
public final class g extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private a0 fill;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float fillAlpha;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private List<? extends h> pathData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int pathFillType;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float strokeAlpha;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private float strokeLineWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private a0 stroke;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int strokeLineCap;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int strokeLineJoin;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private float strokeLineMiter;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private float trimPathStart;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private float trimPathEnd;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private float trimPathOffset;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean isPathDirty;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isStrokeDirty;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean isTrimPathDirty;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Stroke strokeStyle;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k1 path;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private k1 renderPath;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Lazy pathMeasure;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/graphics/n1;", "f", "()Landroidx/compose/ui/graphics/n1;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function0<n1> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f19205l = new a();

        a() {
            super(0);
        }

        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final n1 invoke() {
            return androidx.compose.ui.graphics.r.a();
        }
    }

    public g() {
        super(null);
        this.name = "";
        this.fillAlpha = 1.0f;
        this.pathData = o.d();
        this.pathFillType = o.a();
        this.strokeAlpha = 1.0f;
        this.strokeLineCap = o.b();
        this.strokeLineJoin = o.c();
        this.strokeLineMiter = 4.0f;
        this.trimPathEnd = 1.0f;
        this.isPathDirty = true;
        this.isStrokeDirty = true;
        k1 k1VarA = androidx.compose.ui.graphics.s.a();
        this.path = k1VarA;
        this.renderPath = k1VarA;
        this.pathMeasure = LazyKt.lazy(LazyThreadSafetyMode.NONE, a.f19205l);
    }

    private final n1 f() {
        return (n1) this.pathMeasure.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void v() throws NoWhenBranchMatchedException {
        k.c(this.pathData, this.path);
        w();
    }

    private final void w() {
        if (this.trimPathStart == 0.0f && this.trimPathEnd == 1.0f) {
            this.renderPath = this.path;
            return;
        }
        if (Intrinsics.areEqual(this.renderPath, this.path)) {
            this.renderPath = androidx.compose.ui.graphics.s.a();
        } else {
            int iK = this.renderPath.k();
            this.renderPath.f();
            this.renderPath.q(iK);
        }
        f().b(this.path, false);
        float length = f().getLength();
        float f6 = this.trimPathStart;
        float f7 = this.trimPathOffset;
        float f8 = ((f6 + f7) % 1.0f) * length;
        float f9 = ((this.trimPathEnd + f7) % 1.0f) * length;
        if (f8 <= f9) {
            f().a(f8, f9, this.renderPath, true);
        } else {
            f().a(f8, length, this.renderPath, true);
            f().a(0.0f, f9, this.renderPath, true);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // m2.l
    public void a(@NotNull j2.f fVar) throws NoWhenBranchMatchedException {
        Stroke stroke;
        if (this.isPathDirty) {
            v();
        } else if (this.isTrimPathDirty) {
            w();
        }
        this.isPathDirty = false;
        this.isTrimPathDirty = false;
        a0 a0Var = this.fill;
        if (a0Var != null) {
            j2.f.a1(fVar, this.renderPath, a0Var, this.fillAlpha, null, null, 0, 56, null);
        }
        a0 a0Var2 = this.stroke;
        if (a0Var2 != null) {
            Stroke stroke2 = this.strokeStyle;
            if (this.isStrokeDirty || stroke2 == null) {
                Stroke stroke3 = new Stroke(this.strokeLineWidth, this.strokeLineMiter, this.strokeLineCap, this.strokeLineJoin, null, 16, null);
                this.strokeStyle = stroke3;
                this.isStrokeDirty = false;
                stroke = stroke3;
            } else {
                stroke = stroke2;
            }
            j2.f.a1(fVar, this.renderPath, a0Var2, this.strokeAlpha, stroke, null, 0, 48, null);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final a0 getFill() {
        return this.fill;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final a0 getStroke() {
        return this.stroke;
    }

    public final void h(@Nullable a0 a0Var) {
        this.fill = a0Var;
        c();
    }

    public final void i(float f6) {
        this.fillAlpha = f6;
        c();
    }

    public final void j(@NotNull String str) {
        this.name = str;
        c();
    }

    public final void k(@NotNull List<? extends h> list) {
        this.pathData = list;
        this.isPathDirty = true;
        c();
    }

    public final void l(int i6) {
        this.pathFillType = i6;
        this.renderPath.q(i6);
        c();
    }

    public final void m(@Nullable a0 a0Var) {
        this.stroke = a0Var;
        c();
    }

    public final void n(float f6) {
        this.strokeAlpha = f6;
        c();
    }

    public final void o(int i6) {
        this.strokeLineCap = i6;
        this.isStrokeDirty = true;
        c();
    }

    public final void p(int i6) {
        this.strokeLineJoin = i6;
        this.isStrokeDirty = true;
        c();
    }

    public final void q(float f6) {
        this.strokeLineMiter = f6;
        this.isStrokeDirty = true;
        c();
    }

    public final void r(float f6) {
        this.strokeLineWidth = f6;
        this.isStrokeDirty = true;
        c();
    }

    public final void s(float f6) {
        this.trimPathEnd = f6;
        this.isTrimPathDirty = true;
        c();
    }

    public final void t(float f6) {
        this.trimPathOffset = f6;
        this.isTrimPathDirty = true;
        c();
    }

    @NotNull
    public String toString() {
        return this.path.toString();
    }

    public final void u(float f6) {
        this.trimPathStart = f6;
        this.isTrimPathDirty = true;
        c();
    }
}
