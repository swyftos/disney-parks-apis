package z0;

import android.os.Trace;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.l0;
import g3.TextLayoutResult;
import g3.TextStyle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.d0;
import p004d3.f0;
import w2.c2;
import w2.d2;
import w2.e0;
import w2.h0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001EBS\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010!J\u001f\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b&\u0010\u001eJ=\u0010'\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b'\u0010(J%\u0010,\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r¢\u0006\u0004\b,\u0010-J\u0013\u0010/\u001a\u00020\u001f*\u00020.H\u0016¢\u0006\u0004\b/\u00100J#\u00109\u001a\u000206*\u0002012\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J#\u0010<\u001a\u00020\u000f*\u00020\u00162\u0006\u00103\u001a\u00020:2\u0006\u0010;\u001a\u00020\u000fH\u0016¢\u0006\u0004\b<\u0010=J#\u0010?\u001a\u00020\u000f*\u00020\u00162\u0006\u00103\u001a\u00020:2\u0006\u0010>\u001a\u00020\u000fH\u0016¢\u0006\u0004\b?\u0010=J#\u0010@\u001a\u00020\u000f*\u00020\u00162\u0006\u00103\u001a\u00020:2\u0006\u0010;\u001a\u00020\u000fH\u0016¢\u0006\u0004\b@\u0010=J#\u0010A\u001a\u00020\u000f*\u00020\u00162\u0006\u00103\u001a\u00020:2\u0006\u0010>\u001a\u00020\u000fH\u0016¢\u0006\u0004\bA\u0010=J\u0013\u0010C\u001a\u00020\u001f*\u00020BH\u0016¢\u0006\u0004\bC\u0010DR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010LR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010LR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR*\u0010X\u001a\u0010\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\u000f\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bU\u0010V\u0012\u0004\bW\u0010!R\u0018\u0010Z\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010YR*\u0010`\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020]0\\\u0012\u0004\u0012\u00020\r\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010\u001bR\u0014\u0010i\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010h¨\u0006j"}, d2 = {"Lz0/y;", "Landroidx/compose/ui/Modifier$c;", "Lw2/e0;", "Lw2/t;", "Lw2/c2;", "", "text", "Lg3/z2;", "style", "Lk3/l$b;", "fontFamilyResolver", "Lr3/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "Landroidx/compose/ui/graphics/l0;", "overrideColor", "<init>", "(Ljava/lang/String;Lg3/z2;Lk3/l$b;IZIILandroidx/compose/ui/graphics/l0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lu2/o;", "Lz0/g;", "Y2", "(Lu2/o;)Lz0/g;", "Z2", "()Lz0/g;", "updatedText", "c3", "(Ljava/lang/String;)Z", "", "V2", "()V", "a3", "color", "d3", "(Landroidx/compose/ui/graphics/l0;Lg3/z2;)Z", "f3", "e3", "(Lg3/z2;IIZLk3/l$b;I)Z", "drawChanged", "textChanged", "layoutChanged", "W2", "(ZZZ)V", "Ld3/f0;", "D0", "(Ld3/f0;)V", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "Lu2/n;", "height", "minIntrinsicWidth", "(Lu2/o;Lu2/n;I)I", "width", "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "Lg2/c;", "j", "(Lg2/c;)V", "a", "Ljava/lang/String;", "b", "Lg3/z2;", "c", "Lk3/l$b;", "d", "I", "e", "Z", "f", "g", "h", "Landroidx/compose/ui/graphics/l0;", "", "Lu2/a;", "i", "Ljava/util/Map;", "getBaselineCache$annotations", "baselineCache", "Lz0/g;", "_layoutCache", "Lkotlin/Function1;", "", "Lg3/u2;", "k", "Lkotlin/jvm/functions/Function1;", "semanticsTextLayoutResult", "Lz0/y$a;", "l", "Lz0/y$a;", "textSubstitution", "X2", "layoutCache", "q2", "()Z", "shouldAutoInvalidate", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextStringSimpleNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextStringSimpleNode.kt\nandroidx/compose/foundation/text/modifiers/TextStringSimpleNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 8 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 9 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,476:1\n1#2:477\n27#3,3:478\n31#3:495\n26#4:481\n26#4:482\n54#5:483\n54#5:485\n59#5:487\n59#5:489\n54#5:491\n59#5:493\n54#5:502\n59#5:504\n85#6:484\n85#6:486\n90#6:488\n90#6:490\n85#6:492\n90#6:494\n85#6:503\n90#6:505\n109#7,5:496\n233#8:501\n635#9:506\n635#9:507\n*S KotlinDebug\n*F\n+ 1 TextStringSimpleNode.kt\nandroidx/compose/foundation/text/modifiers/TextStringSimpleNode\n*L\n354#1:478,3\n354#1:495\n371#1:481\n372#1:482\n379#1:483\n380#1:485\n381#1:487\n382#1:489\n386#1:491\n386#1:493\n430#1:502\n431#1:504\n379#1:484\n380#1:486\n381#1:488\n382#1:490\n386#1:492\n386#1:494\n430#1:503\n431#1:505\n423#1:496,5\n427#1:501\n453#1:506\n455#1:507\n*E\n"})
public final class y extends Modifier.c implements e0, w2.t, c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TextStyle style;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private k3.l.b fontFamilyResolver;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int overflow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean softWrap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int maxLines;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int minLines;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private l0 overrideColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Map<u2.a, Integer> baselineCache;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private g _layoutCache;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Function1<? super List<TextLayoutResult>, Boolean> semanticsTextLayoutResult;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private TextSubstitution textSubstitution;

    public /* synthetic */ y(String str, TextStyle textStyle, k3.l.b bVar, int i6, boolean z6, int i7, int i8, l0 l0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, textStyle, bVar, i6, z6, i7, i8, l0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R2(y yVar, List list) {
        g gVarX2 = yVar.X2();
        TextStyle textStyle = yVar.style;
        l0 l0Var = yVar.overrideColor;
        TextLayoutResult textLayoutResultP = gVarX2.p(textStyle.L((16609104 & 1) != 0 ? i0.INSTANCE.i() : l0Var != null ? l0Var.a() : i0.INSTANCE.i(), (16609104 & 2) != 0 ? u3.v.INSTANCE.a() : 0L, (16609104 & 4) != 0 ? null : null, (16609104 & 8) != 0 ? null : null, (16609104 & 16) != 0 ? null : null, (16609104 & 32) != 0 ? null : null, (16609104 & 64) != 0 ? null : null, (16609104 & 128) != 0 ? u3.v.INSTANCE.a() : 0L, (16609104 & 256) != 0 ? null : null, (16609104 & 512) != 0 ? null : null, (16609104 & 1024) != 0 ? null : null, (16609104 & 2048) != 0 ? i0.INSTANCE.i() : 0L, (16609104 & 4096) != 0 ? null : null, (16609104 & 8192) != 0 ? null : null, (16609104 & 16384) != 0 ? null : null, (16609104 & 32768) != 0 ? r3.j.INSTANCE.g() : 0, (16609104 & 65536) != 0 ? r3.l.INSTANCE.f() : 0, (16609104 & 131072) != 0 ? u3.v.INSTANCE.a() : 0L, (16609104 & 262144) != 0 ? null : null, (16609104 & 524288) != 0 ? null : null, (16609104 & 1048576) != 0 ? r3.f.INSTANCE.b() : 0, (16609104 & 2097152) != 0 ? r3.e.INSTANCE.c() : 0, (16609104 & 4194304) != 0 ? null : null, (16609104 & 8388608) != 0 ? null : null));
        if (textLayoutResultP != null) {
            list.add(textLayoutResultP);
        } else {
            textLayoutResultP = null;
        }
        return textLayoutResultP != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S2(y yVar, g3.e eVar) {
        yVar.c3(eVar.getText());
        yVar.a3();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T2(y yVar, boolean z6) {
        TextSubstitution textSubstitution = yVar.textSubstitution;
        if (textSubstitution == null) {
            return false;
        }
        if (textSubstitution != null) {
            textSubstitution.e(z6);
        }
        yVar.a3();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean U2(y yVar) {
        yVar.V2();
        yVar.a3();
        return true;
    }

    private final void V2() {
        this.textSubstitution = null;
    }

    private final g X2() {
        if (this._layoutCache == null) {
            this._layoutCache = new g(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, null);
        }
        g gVar = this._layoutCache;
        Intrinsics.checkNotNull(gVar);
        return gVar;
    }

    private final g Y2(u2.o oVar) {
        g gVarZ2 = Z2();
        gVarZ2.n(oVar);
        return gVarZ2;
    }

    @JvmName(name = "getLayoutCacheOrSubstitute")
    private final g Z2() {
        g layoutCache;
        TextSubstitution textSubstitution = this.textSubstitution;
        if (textSubstitution != null) {
            if (!textSubstitution.getIsShowingSubstitution()) {
                textSubstitution = null;
            }
            if (textSubstitution != null && (layoutCache = textSubstitution.getLayoutCache()) != null) {
                return layoutCache;
            }
        }
        return X2();
    }

    private final void a3() {
        d2.b(this);
        h0.b(this);
        w2.u.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b3(androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.J(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private final boolean c3(String updatedText) {
        TextSubstitution textSubstitution = this.textSubstitution;
        if (textSubstitution != null) {
            if (Intrinsics.areEqual(updatedText, textSubstitution.getSubstitution())) {
                return false;
            }
            textSubstitution.f(updatedText);
            g layoutCache = textSubstitution.getLayoutCache();
            if (layoutCache == null) {
                return false;
            }
            layoutCache.q(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines);
            return true;
        }
        TextSubstitution textSubstitution2 = new TextSubstitution(this.text, updatedText, false, null, 12, null);
        g gVar = new g(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, null);
        gVar.n(X2().getDensity());
        textSubstitution2.d(gVar);
        this.textSubstitution = textSubstitution2;
        return true;
    }

    @Override // w2.c2
    public void D0(f0 f0Var) {
        Function1<? super List<TextLayoutResult>, Boolean> function1 = this.semanticsTextLayoutResult;
        if (function1 == null) {
            function1 = new Function1() { // from class: z0.t
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(y.R2(this.f24601a, (List) obj));
                }
            };
            this.semanticsTextLayoutResult = function1;
        }
        d0.t0(f0Var, new g3.e(this.text, null, 2, null));
        TextSubstitution textSubstitution = this.textSubstitution;
        if (textSubstitution != null) {
            d0.q0(f0Var, textSubstitution.getIsShowingSubstitution());
            d0.x0(f0Var, new g3.e(textSubstitution.getSubstitution(), null, 2, null));
        }
        d0.z0(f0Var, null, new Function1() { // from class: z0.u
            public final Object invoke(Object obj) {
                return Boolean.valueOf(y.S2(this.f24602a, (g3.e) obj));
            }
        }, 1, null);
        d0.F0(f0Var, null, new Function1() { // from class: z0.v
            public final Object invoke(Object obj) {
                return Boolean.valueOf(y.T2(this.f24603a, ((Boolean) obj).booleanValue()));
            }
        }, 1, null);
        d0.c(f0Var, null, new Function0() { // from class: z0.w
            public final Object invoke() {
                return Boolean.valueOf(y.U2(this.f24604a));
            }
        }, 1, null);
        d0.r(f0Var, null, function1, 1, null);
    }

    public final void W2(boolean drawChanged, boolean textChanged, boolean layoutChanged) {
        if (textChanged || layoutChanged) {
            X2().q(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines);
        }
        if (getIsAttached()) {
            if (textChanged || (drawChanged && this.semanticsTextLayoutResult != null)) {
                d2.b(this);
            }
            if (textChanged || layoutChanged) {
                h0.b(this);
                w2.u.a(this);
            }
            if (drawChanged) {
                w2.u.a(this);
            }
        }
    }

    public final boolean d3(l0 color, TextStyle style) {
        boolean zAreEqual = Intrinsics.areEqual(color, this.overrideColor);
        this.overrideColor = color;
        return (zAreEqual && style.G(this.style)) ? false : true;
    }

    public final boolean e3(TextStyle style, int minLines, int maxLines, boolean softWrap, k3.l.b fontFamilyResolver, int overflow) {
        boolean z6 = !this.style.H(style);
        this.style = style;
        if (this.minLines != minLines) {
            this.minLines = minLines;
            z6 = true;
        }
        if (this.maxLines != maxLines) {
            this.maxLines = maxLines;
            z6 = true;
        }
        if (this.softWrap != softWrap) {
            this.softWrap = softWrap;
            z6 = true;
        }
        if (!Intrinsics.areEqual(this.fontFamilyResolver, fontFamilyResolver)) {
            this.fontFamilyResolver = fontFamilyResolver;
            z6 = true;
        }
        if (r3.v.g(this.overflow, overflow)) {
            return z6;
        }
        this.overflow = overflow;
        return true;
    }

    public final boolean f3(String text) {
        if (Intrinsics.areEqual(this.text, text)) {
            return false;
        }
        this.text = text;
        V2();
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // w2.t
    public void j(g2.c cVar) throws KotlinNothingValueException {
        if (getIsAttached()) {
            g gVarZ2 = Z2();
            g3.w paragraph = gVarZ2.getParagraph();
            if (paragraph == null) {
                f0.e.b("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this._layoutCache + ", textSubstitution=" + this.textSubstitution + ')');
                throw new KotlinNothingValueException();
            }
            c0 c0VarE = cVar.getDrawContext().e();
            boolean didOverflow = gVarZ2.getDidOverflow();
            if (didOverflow) {
                float layoutSize = (int) (gVarZ2.getLayoutSize() >> 32);
                float layoutSize2 = (int) (gVarZ2.getLayoutSize() & 4294967295L);
                c0VarE.u();
                c0.q(c0VarE, 0.0f, 0.0f, layoutSize, layoutSize2, 0, 16, null);
            }
            try {
                r3.k kVarB = this.style.B();
                if (kVarB == null) {
                    kVarB = r3.k.INSTANCE.c();
                }
                r3.k kVar = kVarB;
                Shadow shadowX = this.style.x();
                if (shadowX == null) {
                    shadowX = Shadow.INSTANCE.a();
                }
                Shadow shadow = shadowX;
                g2.g gVarI = this.style.i();
                if (gVarI == null) {
                    gVarI = g2.j.f15662a;
                }
                g2.g gVar = gVarI;
                a0 a0VarG = this.style.g();
                if (a0VarG != null) {
                    g3.w.o(paragraph, c0VarE, a0VarG, this.style.d(), shadow, kVar, gVar, 0, 64, null);
                } else {
                    l0 l0Var = this.overrideColor;
                    long jA = l0Var != null ? l0Var.a() : i0.INSTANCE.i();
                    if (jA == 16) {
                        jA = this.style.h() != 16 ? this.style.h() : i0.INSTANCE.a();
                    }
                    g3.w.u(paragraph, c0VarE, jA, shadow, kVar, gVar, 0, 32, null);
                }
            } finally {
                if (didOverflow) {
                    c0VarE.n();
                }
            }
        }
    }

    @Override // w2.e0
    public int maxIntrinsicHeight(u2.o oVar, u2.n nVar, int i6) {
        return Y2(oVar).f(i6, oVar.getLayoutDirection());
    }

    @Override // w2.e0
    public int maxIntrinsicWidth(u2.o oVar, u2.n nVar, int i6) {
        return Y2(oVar).j(oVar.getLayoutDirection());
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public u2.e0 mo3measure3p2s80s(androidx.compose.ui.layout.m mVar, u2.c0 c0Var, long j6) {
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            g gVarY2 = Y2(mVar);
            boolean zH = gVarY2.h(j6, mVar.getLayoutDirection());
            gVarY2.d();
            g3.w paragraph = gVarY2.getParagraph();
            Intrinsics.checkNotNull(paragraph);
            long layoutSize = gVarY2.getLayoutSize();
            if (zH) {
                h0.a(this);
                Map map = this.baselineCache;
                if (map == null) {
                    map = new HashMap(2);
                    this.baselineCache = map;
                }
                map.put(u2.b.a(), Integer.valueOf(Math.round(paragraph.g())));
                map.put(u2.b.b(), Integer.valueOf(Math.round(paragraph.z())));
            }
            int i6 = (int) (layoutSize >> 32);
            int i7 = (int) (layoutSize & 4294967295L);
            final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(u3.b.INSTANCE.b(i6, i6, i7, i7));
            Map<u2.a, Integer> map2 = this.baselineCache;
            Intrinsics.checkNotNull(map2);
            return mVar.E1(i6, i7, map2, new Function1() { // from class: z0.x
                public final Object invoke(Object obj) {
                    return y.b3(vVarN0, (androidx.compose.ui.layout.v.a) obj);
                }
            });
        } finally {
            Trace.endSection();
        }
    }

    @Override // w2.e0
    public int minIntrinsicHeight(u2.o oVar, u2.n nVar, int i6) {
        return Y2(oVar).f(i6, oVar.getLayoutDirection());
    }

    @Override // w2.e0
    public int minIntrinsicWidth(u2.o oVar, u2.n nVar, int i6) {
        return Y2(oVar).k(oVar.getLayoutDirection());
    }

    @Override // androidx.compose.ui.Modifier.c
    /* JADX INFO: renamed from: q2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    private y(String str, TextStyle textStyle, k3.l.b bVar, int i6, boolean z6, int i7, int i8, l0 l0Var) {
        this.text = str;
        this.style = textStyle;
        this.fontFamilyResolver = bVar;
        this.overflow = i6;
        this.softWrap = z6;
        this.maxLines = i7;
        this.minLines = i8;
        this.overrideColor = l0Var;
    }

    /* JADX INFO: renamed from: z0.y$a, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0013\u0010 \"\u0004\b\u001e\u0010!¨\u0006\""}, d2 = {"Lz0/y$a;", "", "", "original", "substitution", "", "isShowingSubstitution", "Lz0/g;", "layoutCache", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLz0/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getOriginal", "b", "f", "(Ljava/lang/String;)V", "c", "Z", "()Z", "e", "(Z)V", "d", "Lz0/g;", "()Lz0/g;", "(Lz0/g;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TextSubstitution {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String original;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private String substitution;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private boolean isShowingSubstitution;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private g layoutCache;

        public TextSubstitution(String str, String str2, boolean z6, g gVar) {
            this.original = str;
            this.substitution = str2;
            this.isShowingSubstitution = z6;
            this.layoutCache = gVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final g getLayoutCache() {
            return this.layoutCache;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSubstitution() {
            return this.substitution;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsShowingSubstitution() {
            return this.isShowingSubstitution;
        }

        public final void d(g gVar) {
            this.layoutCache = gVar;
        }

        public final void e(boolean z6) {
            this.isShowingSubstitution = z6;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextSubstitution)) {
                return false;
            }
            TextSubstitution textSubstitution = (TextSubstitution) other;
            return Intrinsics.areEqual(this.original, textSubstitution.original) && Intrinsics.areEqual(this.substitution, textSubstitution.substitution) && this.isShowingSubstitution == textSubstitution.isShowingSubstitution && Intrinsics.areEqual(this.layoutCache, textSubstitution.layoutCache);
        }

        public final void f(String str) {
            this.substitution = str;
        }

        public int hashCode() {
            int iHashCode = ((((this.original.hashCode() * 31) + this.substitution.hashCode()) * 31) + Boolean.hashCode(this.isShowingSubstitution)) * 31;
            g gVar = this.layoutCache;
            return iHashCode + (gVar == null ? 0 : gVar.hashCode());
        }

        public String toString() {
            return "TextSubstitution(layoutCache=" + this.layoutCache + ", isShowingSubstitution=" + this.isShowingSubstitution + ')';
        }

        public /* synthetic */ TextSubstitution(String str, String str2, boolean z6, g gVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i6 & 4) != 0 ? false : z6, (i6 & 8) != 0 ? null : gVar);
        }
    }
}
