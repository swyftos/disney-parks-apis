package androidx.compose.foundation.text.modifiers;

import a1.f;
import a1.k;
import a1.s;
import android.os.Trace;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.l0;
import androidx.core.app.NotificationCompat;
import h2.g;
import h2.h;
import j2.c;
import j3.Placeholder;
import j3.TextLayoutInput;
import j3.TextLayoutResult;
import j3.TextStyle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.d0;
import p002g3.g0;
import p009p0.i3;
import u3.j;
import u3.l;
import x2.c0;
import x2.n;
import x2.o;
import x3.d;
import x3.v;
import z2.c2;
import z2.d2;
import z2.e0;
import z2.h0;
import z2.t;
import z2.u;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001`BÓ\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016\u0012\u001e\b\u0002\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00112\b\u00100\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b3\u0010-J]\u00104\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b4\u00105Ja\u00106\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\u001c\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b6\u00107J-\u0010<\u001a\u00020\r2\u0006\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u0011¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\rH\u0000¢\u0006\u0004\b>\u0010/J\u0013\u0010@\u001a\u00020\r*\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ%\u0010I\u001a\u00020H2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bI\u0010JJ#\u0010L\u001a\u00020H*\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bK\u0010JJ%\u0010Q\u001a\u00020\u00132\u0006\u0010N\u001a\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010P\u001a\u00020\u0013¢\u0006\u0004\bQ\u0010RJ#\u0010S\u001a\u00020\u0013*\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010P\u001a\u00020\u0013H\u0016¢\u0006\u0004\bS\u0010RJ%\u0010U\u001a\u00020\u00132\u0006\u0010N\u001a\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010T\u001a\u00020\u0013¢\u0006\u0004\bU\u0010RJ#\u0010V\u001a\u00020\u0013*\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010T\u001a\u00020\u0013H\u0016¢\u0006\u0004\bV\u0010RJ%\u0010W\u001a\u00020\u00132\u0006\u0010N\u001a\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010P\u001a\u00020\u0013¢\u0006\u0004\bW\u0010RJ#\u0010X\u001a\u00020\u0013*\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010P\u001a\u00020\u0013H\u0016¢\u0006\u0004\bX\u0010RJ%\u0010Y\u001a\u00020\u00132\u0006\u0010N\u001a\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010T\u001a\u00020\u0013¢\u0006\u0004\bY\u0010RJ#\u0010Z\u001a\u00020\u0013*\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010T\u001a\u00020\u0013H\u0016¢\u0006\u0004\bZ\u0010RJ\u0015\u0010]\u001a\u00020\r2\u0006\u0010\\\u001a\u00020[¢\u0006\u0004\b]\u0010^J\u0013\u0010_\u001a\u00020\r*\u00020[H\u0016¢\u0006\u0004\b_\u0010^R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR$\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010iR\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010iR$\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR,\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010gR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010gR*\u0010{\u001a\u0010\u0012\u0004\u0012\u00020w\u0012\u0004\u0012\u00020\u0013\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bx\u0010y\u0012\u0004\bz\u0010/R\u0018\u0010~\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R,\u0010\u0081\u0001\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u007f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010gR*\u0010\u0087\u0001\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b_\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u008a\u0001\u001a\u00020(8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0017\u0010\u008d\u0001\u001a\u00020\u00118VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u008e\u0001"}, d2 = {"Landroidx/compose/foundation/text/modifiers/b;", "Landroidx/compose/ui/e$c;", "Lz2/e0;", "Lz2/t;", "Lz2/c2;", "Lj3/e;", "text", "Lj3/g3;", "style", "Ln3/m$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Lj3/b3;", "", "onTextLayout", "Lu3/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Lj3/e$d;", "Lj3/j0;", "placeholders", "Lh2/g;", "onPlaceholderLayout", "La1/k;", "selectionController", "Landroidx/compose/ui/graphics/l0;", "overrideColor", "Lp0/i3;", "autoSize", "Landroidx/compose/foundation/text/modifiers/b$a;", "onShowTranslation", "<init>", "(Lj3/e;Lj3/g3;Ln3/m$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;La1/k;Landroidx/compose/ui/graphics/l0;Lp0/i3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lx3/d;", "density", "La1/f;", "Z2", "(Lx3/d;)La1/f;", "updatedText", "h3", "(Lj3/e;)Z", "a3", "()V", "color", "j3", "(Landroidx/compose/ui/graphics/l0;Lj3/g3;)Z", "l3", "k3", "(Lj3/g3;Ljava/util/List;IIZLn3/m$b;ILp0/i3;)Z", "i3", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;La1/k;Lkotlin/jvm/functions/Function1;)Z", "drawChanged", "textChanged", "layoutChanged", "callbacksChanged", "W2", "(ZZZZ)V", "V2", "Lg3/g0;", "C0", "(Lg3/g0;)V", "Landroidx/compose/ui/layout/m;", "measureScope", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "d3", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure-3p2s80s", "measure", "Lx2/o;", "intrinsicMeasureScope", "Lx2/n;", "height", "g3", "(Lx2/o;Lx2/n;I)I", "minIntrinsicWidth", "width", "f3", "minIntrinsicHeight", "c3", "maxIntrinsicWidth", "b3", "maxIntrinsicHeight", "Lj2/c;", "contentDrawScope", "X2", "(Lj2/c;)V", "q", "a", "Lj3/e;", "b", "Lj3/g3;", "c", "Ln3/m$b;", "d", "Lkotlin/jvm/functions/Function1;", "e", "I", "f", "Z", "g", "h", "i", "Ljava/util/List;", "j", "k", "La1/k;", "l", "Landroidx/compose/ui/graphics/l0;", "m", "", "Lx2/a;", "n", "Ljava/util/Map;", "getBaselineCache$annotations", "baselineCache", "o", "La1/f;", "_layoutCache", "", "p", "semanticsTextLayoutResult", "Landroidx/compose/foundation/text/modifiers/b$a;", "getTextSubstitution$foundation_release", "()Landroidx/compose/foundation/text/modifiers/b$a;", "setTextSubstitution$foundation_release", "(Landroidx/compose/foundation/text/modifiers/b$a;)V", "textSubstitution", "Y2", "()La1/f;", "layoutCache", "q2", "()Z", "shouldAutoInvalidate", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextAnnotatedStringNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,595:1\n1#2:596\n27#3,3:597\n31#3:614\n26#4:600\n26#4:601\n54#5:602\n54#5:604\n59#5:606\n59#5:608\n54#5:610\n59#5:612\n54#5:616\n59#5:618\n85#6:603\n85#6:605\n90#6:607\n90#6:609\n85#6:611\n90#6:613\n85#6:617\n90#6:619\n53#6,3:621\n233#7:615\n33#8:620\n635#9:624\n635#9:625\n*S KotlinDebug\n*F\n+ 1 TextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode\n*L\n424#1:597,3\n424#1:614\n439#1:600\n440#1:601\n451#1:602\n452#1:604\n453#1:606\n454#1:608\n459#1:610\n460#1:612\n535#1:616\n536#1:618\n451#1:603\n452#1:605\n453#1:607\n454#1:609\n459#1:611\n460#1:613\n535#1:617\n536#1:619\n537#1:621,3\n529#1:615\n537#1:620\n559#1:624\n561#1:625\n*E\n"})
public final class b extends e.c implements e0, t, c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private j3.e text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private TextStyle style;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private m.b fontFamilyResolver;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super TextLayoutResult, Unit> onTextLayout;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int overflow;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean softWrap;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int maxLines;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int minLines;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private List<j3.e.Range<Placeholder>> placeholders;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super List<g>, Unit> onPlaceholderLayout;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private k selectionController;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private l0 overrideColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super TextSubstitutionValue, Unit> onShowTranslation;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Map<x2.a, Integer> baselineCache;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f _layoutCache;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super List<TextLayoutResult>, Boolean> semanticsTextLayoutResult;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private TextSubstitutionValue textSubstitution;

    public /* synthetic */ b(j3.e eVar, TextStyle textStyle, m.b bVar, Function1 function1, int i6, boolean z5, int i7, int i8, List list, Function1 function2, k kVar, l0 l0Var, i3 i3Var, Function1 function3, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, bVar, function1, i6, z5, i7, i8, list, function2, kVar, l0Var, i3Var, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x00af  */
    public static final boolean R2(b bVar, List list) {
        TextLayoutResult textLayoutResultB;
        TextLayoutResult textLayoutResultB2 = bVar.Y2().getLayoutCache();
        if (textLayoutResultB2 != null) {
            j3.e text = textLayoutResultB2.getLayoutInput().getText();
            TextStyle textStyle = bVar.style;
            l0 l0Var = bVar.overrideColor;
            textLayoutResultB = TextLayoutResult.b(textLayoutResultB2, new TextLayoutInput(text, textStyle.L((16609105 & 1) != 0 ? i0.INSTANCE.j() : l0Var != null ? l0Var.a() : i0.INSTANCE.j(), (16609105 & 2) != 0 ? v.INSTANCE.a() : 0L, (16609105 & 4) != 0 ? null : null, (16609105 & 8) != 0 ? null : null, (16609105 & 16) != 0 ? null : null, (16609105 & 32) != 0 ? null : null, (16609105 & 64) != 0 ? null : null, (16609105 & 128) != 0 ? v.INSTANCE.a() : 0L, (16609105 & 256) != 0 ? null : null, (16609105 & 512) != 0 ? null : null, (16609105 & 1024) != 0 ? null : null, (16609105 & 2048) != 0 ? i0.INSTANCE.j() : 0L, (16609105 & NotificationCompat.FLAG_BUBBLE) != 0 ? null : null, (16609105 & 8192) != 0 ? null : null, (16609105 & 16384) != 0 ? null : null, (16609105 & 32768) != 0 ? j.INSTANCE.g() : 0, (16609105 & 65536) != 0 ? l.INSTANCE.f() : 0, (16609105 & 131072) != 0 ? v.INSTANCE.a() : 0L, (16609105 & 262144) != 0 ? null : null, (16609105 & 524288) != 0 ? null : null, (16609105 & 1048576) != 0 ? u3.f.INSTANCE.b() : 0, (16609105 & 2097152) != 0 ? u3.e.INSTANCE.c() : 0, (16609105 & 4194304) != 0 ? null : null, (16609105 & 8388608) != 0 ? null : null), textLayoutResultB2.getLayoutInput().g(), textLayoutResultB2.getLayoutInput().getMaxLines(), textLayoutResultB2.getLayoutInput().getSoftWrap(), textLayoutResultB2.getLayoutInput().getOverflow(), textLayoutResultB2.getLayoutInput().getDensity(), textLayoutResultB2.getLayoutInput().getLayoutDirection(), textLayoutResultB2.getLayoutInput().getFontFamilyResolver(), textLayoutResultB2.getLayoutInput().getConstraints(), (DefaultConstructorMarker) null), 0L, 2, null);
            if (textLayoutResultB != null) {
                list.add(textLayoutResultB);
            } else {
                textLayoutResultB = null;
            }
        } else {
            textLayoutResultB = null;
        }
        return textLayoutResultB != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S2(b bVar, j3.e eVar) {
        bVar.h3(eVar);
        bVar.a3();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T2(b bVar, boolean z5) {
        TextSubstitutionValue textSubstitutionValue = bVar.textSubstitution;
        if (textSubstitutionValue == null) {
            return false;
        }
        Function1<? super TextSubstitutionValue, Unit> function1 = bVar.onShowTranslation;
        if (function1 != null) {
            Intrinsics.checkNotNull(textSubstitutionValue);
            function1.invoke(textSubstitutionValue);
        }
        TextSubstitutionValue textSubstitutionValue2 = bVar.textSubstitution;
        if (textSubstitutionValue2 != null) {
            textSubstitutionValue2.f(z5);
        }
        bVar.a3();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean U2(b bVar) {
        bVar.V2();
        bVar.a3();
        return true;
    }

    private final f Y2() {
        if (this._layoutCache == null) {
            this._layoutCache = new f(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, null, null);
        }
        f fVar = this._layoutCache;
        Intrinsics.checkNotNull(fVar);
        return fVar;
    }

    private final f Z2(d density) {
        f layoutCache;
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null && textSubstitutionValue.getIsShowingSubstitution() && (layoutCache = textSubstitutionValue.getLayoutCache()) != null) {
            layoutCache.m(density);
            return layoutCache;
        }
        f fVarY2 = Y2();
        fVarY2.m(density);
        return fVarY2;
    }

    private final void a3() {
        d2.b(this);
        h0.b(this);
        u.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e3(androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.K(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private final boolean h3(j3.e updatedText) {
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null) {
            if (Intrinsics.areEqual(updatedText, textSubstitutionValue.getSubstitution())) {
                return false;
            }
            textSubstitutionValue.g(updatedText);
            f layoutCache = textSubstitutionValue.getLayoutCache();
            if (layoutCache == null) {
                return false;
            }
            layoutCache.q(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, CollectionsKt.emptyList(), null);
            return true;
        }
        TextSubstitutionValue textSubstitutionValue2 = new TextSubstitutionValue(this.text, updatedText, false, null, 12, null);
        f fVar = new f(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, CollectionsKt.emptyList(), null, null);
        fVar.m(Y2().getDensity());
        textSubstitutionValue2.e(fVar);
        this.textSubstitution = textSubstitutionValue2;
        return true;
    }

    @Override // z2.c2
    public void C0(@NotNull g0 g0Var) {
        Function1<? super List<TextLayoutResult>, Boolean> function1 = this.semanticsTextLayoutResult;
        if (function1 == null) {
            function1 = new Function1() { // from class: a1.o
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(androidx.compose.foundation.text.modifiers.b.R2(this.f564a, (List) obj));
                }
            };
            this.semanticsTextLayoutResult = function1;
        }
        d0.x0(g0Var, this.text);
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null) {
            d0.B0(g0Var, textSubstitutionValue.getSubstitution());
            d0.u0(g0Var, textSubstitutionValue.getIsShowingSubstitution());
        }
        d0.D0(g0Var, null, new Function1() { // from class: a1.p
            public final Object invoke(Object obj) {
                return Boolean.valueOf(androidx.compose.foundation.text.modifiers.b.S2(this.f565a, (j3.e) obj));
            }
        }, 1, null);
        d0.J0(g0Var, null, new Function1() { // from class: a1.q
            public final Object invoke(Object obj) {
                return Boolean.valueOf(androidx.compose.foundation.text.modifiers.b.T2(this.f566a, ((Boolean) obj).booleanValue()));
            }
        }, 1, null);
        d0.c(g0Var, null, new Function0() { // from class: a1.r
            public final Object invoke() {
                return Boolean.valueOf(androidx.compose.foundation.text.modifiers.b.U2(this.f567a));
            }
        }, 1, null);
        d0.t(g0Var, null, function1, 1, null);
    }

    public final void V2() {
        this.textSubstitution = null;
    }

    public final void W2(boolean drawChanged, boolean textChanged, boolean layoutChanged, boolean callbacksChanged) {
        if (textChanged || layoutChanged || callbacksChanged) {
            Y2().q(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, null);
        }
        if (getIsAttached()) {
            if (textChanged || (drawChanged && this.semanticsTextLayoutResult != null)) {
                d2.b(this);
            }
            if (textChanged || layoutChanged || callbacksChanged) {
                h0.b(this);
                u.a(this);
            }
            if (drawChanged) {
                u.a(this);
            }
        }
    }

    public final void X2(@NotNull c contentDrawScope) {
        q(contentDrawScope);
    }

    public final int b3(@NotNull o intrinsicMeasureScope, @NotNull n measurable, int width) {
        return maxIntrinsicHeight(intrinsicMeasureScope, measurable, width);
    }

    public final int c3(@NotNull o intrinsicMeasureScope, @NotNull n measurable, int height) {
        return maxIntrinsicWidth(intrinsicMeasureScope, measurable, height);
    }

    @NotNull
    public final x2.e0 d3(@NotNull androidx.compose.ui.layout.m measureScope, @NotNull c0 measurable, long constraints) {
        return mo0measure3p2s80s(measureScope, measurable, constraints);
    }

    public final int f3(@NotNull o intrinsicMeasureScope, @NotNull n measurable, int width) {
        return minIntrinsicHeight(intrinsicMeasureScope, measurable, width);
    }

    public final int g3(@NotNull o intrinsicMeasureScope, @NotNull n measurable, int height) {
        return minIntrinsicWidth(intrinsicMeasureScope, measurable, height);
    }

    public final boolean i3(@Nullable Function1<? super TextLayoutResult, Unit> onTextLayout, @Nullable Function1<? super List<g>, Unit> onPlaceholderLayout, @Nullable k selectionController, @Nullable Function1<? super TextSubstitutionValue, Unit> onShowTranslation) {
        boolean z5;
        if (this.onTextLayout != onTextLayout) {
            this.onTextLayout = onTextLayout;
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.onPlaceholderLayout != onPlaceholderLayout) {
            this.onPlaceholderLayout = onPlaceholderLayout;
            z5 = true;
        }
        if (!Intrinsics.areEqual(this.selectionController, selectionController)) {
            this.selectionController = selectionController;
            z5 = true;
        }
        if (this.onShowTranslation == onShowTranslation) {
            return z5;
        }
        this.onShowTranslation = onShowTranslation;
        return true;
    }

    public final boolean j3(@Nullable l0 color, @NotNull TextStyle style) {
        boolean zAreEqual = Intrinsics.areEqual(color, this.overrideColor);
        this.overrideColor = color;
        return (zAreEqual && style.G(this.style)) ? false : true;
    }

    public final boolean k3(@NotNull TextStyle style, @Nullable List<j3.e.Range<Placeholder>> placeholders, int minLines, int maxLines, boolean softWrap, @NotNull m.b fontFamilyResolver, int overflow, @Nullable i3 autoSize) {
        boolean z5 = !this.style.H(style);
        this.style = style;
        if (!Intrinsics.areEqual(this.placeholders, placeholders)) {
            this.placeholders = placeholders;
            z5 = true;
        }
        if (this.minLines != minLines) {
            this.minLines = minLines;
            z5 = true;
        }
        if (this.maxLines != maxLines) {
            this.maxLines = maxLines;
            z5 = true;
        }
        if (this.softWrap != softWrap) {
            this.softWrap = softWrap;
            z5 = true;
        }
        if (!Intrinsics.areEqual(this.fontFamilyResolver, fontFamilyResolver)) {
            this.fontFamilyResolver = fontFamilyResolver;
            z5 = true;
        }
        if (!u3.v.g(this.overflow, overflow)) {
            this.overflow = overflow;
            z5 = true;
        }
        if (Intrinsics.areEqual((Object) null, autoSize)) {
            return z5;
        }
        return true;
    }

    public final boolean l3(@NotNull j3.e text) {
        boolean zAreEqual = Intrinsics.areEqual(this.text.getText(), text.getText());
        boolean z5 = (zAreEqual && this.text.o(text)) ? false : true;
        if (z5) {
            this.text = text;
        }
        if (!zAreEqual) {
            V2();
        }
        return z5;
    }

    @Override // z2.e0
    public int maxIntrinsicHeight(@NotNull o oVar, @NotNull n nVar, int i6) {
        return Z2(oVar).d(i6, oVar.getLayoutDirection());
    }

    @Override // z2.e0
    public int maxIntrinsicWidth(@NotNull o oVar, @NotNull n nVar, int i6) {
        return Z2(oVar).i(oVar.getLayoutDirection());
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull c0 c0Var, long j6) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            f fVarZ2 = Z2(mVar);
            boolean zF = fVarZ2.f(j6, mVar.getLayoutDirection());
            TextLayoutResult textLayoutResultC = fVarZ2.c();
            textLayoutResultC.getMultiParagraph().getIntrinsics().c();
            if (zF) {
                h0.a(this);
                Function1<? super TextLayoutResult, Unit> function1 = this.onTextLayout;
                if (function1 != null) {
                    function1.invoke(textLayoutResultC);
                }
                k kVar = this.selectionController;
                if (kVar != null) {
                    kVar.m(textLayoutResultC);
                }
                Map<x2.a, Integer> linkedHashMap = this.baselineCache;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>(2);
                }
                linkedHashMap.put(x2.b.a(), Integer.valueOf(Math.round(textLayoutResultC.getFirstBaseline())));
                linkedHashMap.put(x2.b.b(), Integer.valueOf(Math.round(textLayoutResultC.getLastBaseline())));
                this.baselineCache = linkedHashMap;
            }
            Function1<? super List<g>, Unit> function2 = this.onPlaceholderLayout;
            if (function2 != null) {
                function2.invoke(textLayoutResultC.A());
            }
            final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(x3.b.INSTANCE.b((int) (textLayoutResultC.getSize() >> 32), (int) (textLayoutResultC.getSize() >> 32), (int) (textLayoutResultC.getSize() & 4294967295L), (int) (textLayoutResultC.getSize() & 4294967295L)));
            int size = (int) (textLayoutResultC.getSize() >> 32);
            int size2 = (int) (textLayoutResultC.getSize() & 4294967295L);
            Map<x2.a, Integer> map = this.baselineCache;
            Intrinsics.checkNotNull(map);
            return mVar.E1(size, size2, map, new Function1() { // from class: a1.n
                public final Object invoke(Object obj) {
                    return androidx.compose.foundation.text.modifiers.b.e3(vVarU0, (androidx.compose.ui.layout.v.a) obj);
                }
            });
        } finally {
            Trace.endSection();
        }
    }

    @Override // z2.e0
    public int minIntrinsicHeight(@NotNull o oVar, @NotNull n nVar, int i6) {
        return Z2(oVar).d(i6, oVar.getLayoutDirection());
    }

    @Override // z2.e0
    public int minIntrinsicWidth(@NotNull o oVar, @NotNull n nVar, int i6) {
        return Z2(oVar).j(oVar.getLayoutDirection());
    }

    @Override // z2.t
    public void q(@NotNull c cVar) {
        if (getIsAttached()) {
            k kVar = this.selectionController;
            if (kVar != null) {
                kVar.g(cVar);
            }
            androidx.compose.ui.graphics.c0 c0VarD = cVar.getDrawContext().d();
            TextLayoutResult textLayoutResultC = Z2(cVar).c();
            j3.t multiParagraph = textLayoutResultC.getMultiParagraph();
            boolean z5 = true;
            boolean z6 = textLayoutResultC.i() && !u3.v.g(this.overflow, u3.v.INSTANCE.e());
            if (z6) {
                g gVarC = h.c(h2.e.INSTANCE.c(), h2.k.d((((long) Float.floatToRawIntBits((int) (textLayoutResultC.getSize() >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (textLayoutResultC.getSize() & 4294967295L))) & 4294967295L)));
                c0VarD.u();
                androidx.compose.ui.graphics.c0.g(c0VarD, gVarC, 0, 2, null);
            }
            try {
                u3.k kVarB = this.style.B();
                if (kVarB == null) {
                    kVarB = u3.k.INSTANCE.c();
                }
                u3.k kVar2 = kVarB;
                Shadow shadowX = this.style.x();
                if (shadowX == null) {
                    shadowX = Shadow.INSTANCE.a();
                }
                Shadow shadow = shadowX;
                j2.g gVarI = this.style.i();
                if (gVarI == null) {
                    gVarI = j2.j.f16865a;
                }
                j2.g gVar = gVarI;
                a0 a0VarG = this.style.g();
                if (a0VarG != null) {
                    j3.t.M(multiParagraph, c0VarD, a0VarG, this.style.d(), shadow, kVar2, gVar, 0, 64, null);
                } else {
                    l0 l0Var = this.overrideColor;
                    long jA = l0Var != null ? l0Var.a() : i0.INSTANCE.j();
                    if (jA == 16) {
                        jA = this.style.h() != 16 ? this.style.h() : i0.INSTANCE.a();
                    }
                    multiParagraph.J(c0VarD, (32 & 2) != 0 ? i0.INSTANCE.j() : jA, (32 & 4) != 0 ? null : shadow, (32 & 8) != 0 ? null : kVar2, (32 & 16) == 0 ? gVar : null, (32 & 32) != 0 ? j2.f.INSTANCE.a() : 0);
                }
                if (z6) {
                    c0VarD.o();
                }
                TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
                if (!((textSubstitutionValue == null || !textSubstitutionValue.getIsShowingSubstitution()) ? s.a(this.text) : false)) {
                    List<j3.e.Range<Placeholder>> list = this.placeholders;
                    if (list != null && !list.isEmpty()) {
                        z5 = false;
                    }
                    if (z5) {
                        return;
                    }
                }
                cVar.O0();
            } catch (Throwable th) {
                if (z6) {
                    c0VarD.o();
                }
                throw th;
            }
        }
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    private b(j3.e eVar, TextStyle textStyle, m.b bVar, Function1<? super TextLayoutResult, Unit> function1, int i6, boolean z5, int i7, int i8, List<j3.e.Range<Placeholder>> list, Function1<? super List<g>, Unit> function2, k kVar, l0 l0Var, i3 i3Var, Function1<? super TextSubstitutionValue, Unit> function3) {
        this.text = eVar;
        this.style = textStyle;
        this.fontFamilyResolver = bVar;
        this.onTextLayout = function1;
        this.overflow = i6;
        this.softWrap = z5;
        this.maxLines = i7;
        this.minLines = i8;
        this.placeholders = list;
        this.onPlaceholderLayout = function2;
        this.selectionController = kVar;
        this.overrideColor = l0Var;
        this.onShowTranslation = function3;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.modifiers.b$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b\u0014\u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/compose/foundation/text/modifiers/b$a;", "", "Lj3/e;", "original", "substitution", "", "isShowingSubstitution", "La1/f;", "layoutCache", "<init>", "(Lj3/e;Lj3/e;ZLa1/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lj3/e;", "b", "()Lj3/e;", "c", "g", "(Lj3/e;)V", "Z", "d", "()Z", "f", "(Z)V", "La1/f;", "()La1/f;", "e", "(La1/f;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TextSubstitutionValue {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        @NotNull
        private final j3.e original;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        @NotNull
        private j3.e substitution;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private boolean isShowingSubstitution;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        @Nullable
        private f layoutCache;

        public TextSubstitutionValue(@NotNull j3.e eVar, @NotNull j3.e eVar2, boolean z5, @Nullable f fVar) {
            this.original = eVar;
            this.substitution = eVar2;
            this.isShowingSubstitution = z5;
            this.layoutCache = fVar;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final f getLayoutCache() {
            return this.layoutCache;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final j3.e getOriginal() {
            return this.original;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final j3.e getSubstitution() {
            return this.substitution;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIsShowingSubstitution() {
            return this.isShowingSubstitution;
        }

        public final void e(@Nullable f fVar) {
            this.layoutCache = fVar;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextSubstitutionValue)) {
                return false;
            }
            TextSubstitutionValue textSubstitutionValue = (TextSubstitutionValue) other;
            return Intrinsics.areEqual(this.original, textSubstitutionValue.original) && Intrinsics.areEqual(this.substitution, textSubstitutionValue.substitution) && this.isShowingSubstitution == textSubstitutionValue.isShowingSubstitution && Intrinsics.areEqual(this.layoutCache, textSubstitutionValue.layoutCache);
        }

        public final void f(boolean z5) {
            this.isShowingSubstitution = z5;
        }

        public final void g(@NotNull j3.e eVar) {
            this.substitution = eVar;
        }

        public int hashCode() {
            int iHashCode = ((((this.original.hashCode() * 31) + this.substitution.hashCode()) * 31) + Boolean.hashCode(this.isShowingSubstitution)) * 31;
            f fVar = this.layoutCache;
            return iHashCode + (fVar == null ? 0 : fVar.hashCode());
        }

        @NotNull
        public String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.original) + ", substitution=" + ((Object) this.substitution) + ", isShowingSubstitution=" + this.isShowingSubstitution + ", layoutCache=" + this.layoutCache + ')';
        }

        public /* synthetic */ TextSubstitutionValue(j3.e eVar, j3.e eVar2, boolean z5, f fVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(eVar, eVar2, (i6 & 4) != 0 ? false : z5, (i6 & 8) != 0 ? null : fVar);
        }
    }
}
