package androidx.compose.foundation.text.modifiers;

import android.os.Trace;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.l0;
import androidx.compose.ui.layout.m;
import e2.g;
import e2.h;
import g2.c;
import g3.Placeholder;
import g3.TextLayoutInput;
import g3.TextLayoutResult;
import g3.TextStyle;
import g3.e;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k3.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p004d3.d0;
import p004d3.f0;
import p009o0.i3;
import r3.j;
import u2.c0;
import u2.n;
import u2.o;
import u3.d;
import u3.v;
import w2.c2;
import w2.d2;
import w2.e0;
import w2.h0;
import w2.t;
import w2.u;
import z0.f;
import z0.k;
import z0.s;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001`BÓ\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016\u0012\u001e\b\u0002\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00112\b\u00100\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b3\u0010-J]\u00104\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b4\u00105Ja\u00106\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\u001c\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b6\u00107J-\u0010<\u001a\u00020\r2\u0006\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u0011¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\rH\u0000¢\u0006\u0004\b>\u0010/J\u0013\u0010@\u001a\u00020\r*\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ%\u0010I\u001a\u00020H2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bI\u0010JJ#\u0010L\u001a\u00020H*\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bK\u0010JJ%\u0010Q\u001a\u00020\u00132\u0006\u0010N\u001a\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010P\u001a\u00020\u0013¢\u0006\u0004\bQ\u0010RJ#\u0010S\u001a\u00020\u0013*\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010P\u001a\u00020\u0013H\u0016¢\u0006\u0004\bS\u0010RJ%\u0010U\u001a\u00020\u00132\u0006\u0010N\u001a\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010T\u001a\u00020\u0013¢\u0006\u0004\bU\u0010RJ#\u0010V\u001a\u00020\u0013*\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010T\u001a\u00020\u0013H\u0016¢\u0006\u0004\bV\u0010RJ%\u0010W\u001a\u00020\u00132\u0006\u0010N\u001a\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010P\u001a\u00020\u0013¢\u0006\u0004\bW\u0010RJ#\u0010X\u001a\u00020\u0013*\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010P\u001a\u00020\u0013H\u0016¢\u0006\u0004\bX\u0010RJ%\u0010Y\u001a\u00020\u00132\u0006\u0010N\u001a\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010T\u001a\u00020\u0013¢\u0006\u0004\bY\u0010RJ#\u0010Z\u001a\u00020\u0013*\u00020M2\u0006\u0010E\u001a\u00020O2\u0006\u0010T\u001a\u00020\u0013H\u0016¢\u0006\u0004\bZ\u0010RJ\u0015\u0010]\u001a\u00020\r2\u0006\u0010\\\u001a\u00020[¢\u0006\u0004\b]\u0010^J\u0013\u0010_\u001a\u00020\r*\u00020[H\u0016¢\u0006\u0004\b_\u0010^R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR$\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010iR\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010iR$\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR,\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010gR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010gR*\u0010z\u001a\u0010\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u0013\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bw\u0010x\u0012\u0004\by\u0010/R\u0018\u0010}\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R+\u0010\u0080\u0001\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0~\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010gR+\u0010\u0087\u0001\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u008a\u0001\u001a\u00020(8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0017\u0010\u008d\u0001\u001a\u00020\u00118VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u008e\u0001"}, d2 = {"Landroidx/compose/foundation/text/modifiers/b;", "Landroidx/compose/ui/Modifier$c;", "Lw2/e0;", "Lw2/t;", "Lw2/c2;", "Lg3/e;", "text", "Lg3/z2;", "style", "Lk3/l$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Lg3/u2;", "", "onTextLayout", "Lr3/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Lg3/e$d;", "Lg3/e0;", "placeholders", "Le2/g;", "onPlaceholderLayout", "Lz0/k;", "selectionController", "Landroidx/compose/ui/graphics/l0;", "overrideColor", "Lo0/i3;", "autoSize", "Landroidx/compose/foundation/text/modifiers/b$a;", "onShowTranslation", "<init>", "(Lg3/e;Lg3/z2;Lk3/l$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Lz0/k;Landroidx/compose/ui/graphics/l0;Lo0/i3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lu3/d;", "density", "Lz0/f;", "Z2", "(Lu3/d;)Lz0/f;", "updatedText", "h3", "(Lg3/e;)Z", "a3", "()V", "color", "j3", "(Landroidx/compose/ui/graphics/l0;Lg3/z2;)Z", "l3", "k3", "(Lg3/z2;Ljava/util/List;IIZLk3/l$b;ILo0/i3;)Z", "i3", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lz0/k;Lkotlin/jvm/functions/Function1;)Z", "drawChanged", "textChanged", "layoutChanged", "callbacksChanged", "W2", "(ZZZZ)V", "V2", "Ld3/f0;", "D0", "(Ld3/f0;)V", "Landroidx/compose/ui/layout/m;", "measureScope", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "d3", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure-3p2s80s", "measure", "Lu2/o;", "intrinsicMeasureScope", "Lu2/n;", "height", "g3", "(Lu2/o;Lu2/n;I)I", "minIntrinsicWidth", "width", "f3", "minIntrinsicHeight", "c3", "maxIntrinsicWidth", "b3", "maxIntrinsicHeight", "Lg2/c;", "contentDrawScope", "X2", "(Lg2/c;)V", "j", "a", "Lg3/e;", "b", "Lg3/z2;", "c", "Lk3/l$b;", "d", "Lkotlin/jvm/functions/Function1;", "e", "I", "f", "Z", "g", "h", "i", "Ljava/util/List;", "k", "Lz0/k;", "l", "Landroidx/compose/ui/graphics/l0;", "m", "", "Lu2/a;", "n", "Ljava/util/Map;", "getBaselineCache$annotations", "baselineCache", "o", "Lz0/f;", "_layoutCache", "", "p", "semanticsTextLayoutResult", "q", "Landroidx/compose/foundation/text/modifiers/b$a;", "getTextSubstitution$foundation_release", "()Landroidx/compose/foundation/text/modifiers/b$a;", "setTextSubstitution$foundation_release", "(Landroidx/compose/foundation/text/modifiers/b$a;)V", "textSubstitution", "Y2", "()Lz0/f;", "layoutCache", "q2", "()Z", "shouldAutoInvalidate", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextAnnotatedStringNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,595:1\n1#2:596\n27#3,3:597\n31#3:614\n26#4:600\n26#4:601\n54#5:602\n54#5:604\n59#5:606\n59#5:608\n54#5:610\n59#5:612\n54#5:616\n59#5:618\n85#6:603\n85#6:605\n90#6:607\n90#6:609\n85#6:611\n90#6:613\n85#6:617\n90#6:619\n53#6,3:621\n233#7:615\n33#8:620\n635#9:624\n635#9:625\n*S KotlinDebug\n*F\n+ 1 TextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode\n*L\n424#1:597,3\n424#1:614\n439#1:600\n440#1:601\n451#1:602\n452#1:604\n453#1:606\n454#1:608\n459#1:610\n460#1:612\n535#1:616\n536#1:618\n451#1:603\n452#1:605\n453#1:607\n454#1:609\n459#1:611\n460#1:613\n535#1:617\n536#1:619\n537#1:621,3\n529#1:615\n537#1:620\n559#1:624\n561#1:625\n*E\n"})
public final class b extends Modifier.c implements e0, t, c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private e text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TextStyle style;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private l.b fontFamilyResolver;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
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
    private List<e.Range<Placeholder>> placeholders;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private Function1<? super List<g>, Unit> onPlaceholderLayout;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private k selectionController;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private l0 overrideColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private Function1<? super TextSubstitutionValue, Unit> onShowTranslation;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private Map<u2.a, Integer> baselineCache;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private f _layoutCache;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Function1<? super List<TextLayoutResult>, Boolean> semanticsTextLayoutResult;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private TextSubstitutionValue textSubstitution;

    public /* synthetic */ b(e eVar, TextStyle textStyle, l.b bVar, Function1 function1, int i6, boolean z6, int i7, int i8, List list, Function1 function2, k kVar, l0 l0Var, i3 i3Var, Function1 function3, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, bVar, function1, i6, z6, i7, i8, list, function2, kVar, l0Var, i3Var, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x00af  */
    public static final boolean R2(b bVar, List list) {
        TextLayoutResult textLayoutResultB;
        TextLayoutResult textLayoutResultB2 = bVar.Y2().getLayoutCache();
        if (textLayoutResultB2 != null) {
            e text = textLayoutResultB2.getLayoutInput().getText();
            TextStyle textStyle = bVar.style;
            l0 l0Var = bVar.overrideColor;
            textLayoutResultB = TextLayoutResult.b(textLayoutResultB2, new TextLayoutInput(text, textStyle.L((16609104 & 1) != 0 ? i0.INSTANCE.i() : l0Var != null ? l0Var.a() : i0.INSTANCE.i(), (16609104 & 2) != 0 ? v.INSTANCE.a() : 0L, (16609104 & 4) != 0 ? null : null, (16609104 & 8) != 0 ? null : null, (16609104 & 16) != 0 ? null : null, (16609104 & 32) != 0 ? null : null, (16609104 & 64) != 0 ? null : null, (16609104 & 128) != 0 ? v.INSTANCE.a() : 0L, (16609104 & 256) != 0 ? null : null, (16609104 & 512) != 0 ? null : null, (16609104 & 1024) != 0 ? null : null, (16609104 & 2048) != 0 ? i0.INSTANCE.i() : 0L, (16609104 & 4096) != 0 ? null : null, (16609104 & 8192) != 0 ? null : null, (16609104 & 16384) != 0 ? null : null, (16609104 & 32768) != 0 ? j.INSTANCE.g() : 0, (16609104 & 65536) != 0 ? r3.l.INSTANCE.f() : 0, (16609104 & 131072) != 0 ? v.INSTANCE.a() : 0L, (16609104 & 262144) != 0 ? null : null, (16609104 & 524288) != 0 ? null : null, (16609104 & 1048576) != 0 ? r3.f.INSTANCE.b() : 0, (16609104 & 2097152) != 0 ? r3.e.INSTANCE.c() : 0, (16609104 & 4194304) != 0 ? null : null, (16609104 & 8388608) != 0 ? null : null), textLayoutResultB2.getLayoutInput().g(), textLayoutResultB2.getLayoutInput().getMaxLines(), textLayoutResultB2.getLayoutInput().getSoftWrap(), textLayoutResultB2.getLayoutInput().getOverflow(), textLayoutResultB2.getLayoutInput().getDensity(), textLayoutResultB2.getLayoutInput().getLayoutDirection(), textLayoutResultB2.getLayoutInput().getFontFamilyResolver(), textLayoutResultB2.getLayoutInput().getConstraints(), (DefaultConstructorMarker) null), 0L, 2, null);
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
    public static final boolean S2(b bVar, e eVar) {
        bVar.h3(eVar);
        bVar.a3();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T2(b bVar, boolean z6) {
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
            textSubstitutionValue2.f(z6);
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
        androidx.compose.ui.layout.v.a.J(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private final boolean h3(e updatedText) {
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

    @Override // w2.c2
    public void D0(f0 f0Var) {
        Function1<? super List<TextLayoutResult>, Boolean> function1 = this.semanticsTextLayoutResult;
        if (function1 == null) {
            function1 = new Function1() { // from class: z0.o
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(androidx.compose.foundation.text.modifiers.b.R2(this.f24597a, (List) obj));
                }
            };
            this.semanticsTextLayoutResult = function1;
        }
        d0.t0(f0Var, this.text);
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null) {
            d0.x0(f0Var, textSubstitutionValue.getSubstitution());
            d0.q0(f0Var, textSubstitutionValue.getIsShowingSubstitution());
        }
        d0.z0(f0Var, null, new Function1() { // from class: z0.p
            public final Object invoke(Object obj) {
                return Boolean.valueOf(androidx.compose.foundation.text.modifiers.b.S2(this.f24598a, (g3.e) obj));
            }
        }, 1, null);
        d0.F0(f0Var, null, new Function1() { // from class: z0.q
            public final Object invoke(Object obj) {
                return Boolean.valueOf(androidx.compose.foundation.text.modifiers.b.T2(this.f24599a, ((Boolean) obj).booleanValue()));
            }
        }, 1, null);
        d0.c(f0Var, null, new Function0() { // from class: z0.r
            public final Object invoke() {
                return Boolean.valueOf(androidx.compose.foundation.text.modifiers.b.U2(this.f24600a));
            }
        }, 1, null);
        d0.r(f0Var, null, function1, 1, null);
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

    public final void X2(c contentDrawScope) {
        j(contentDrawScope);
    }

    public final int b3(o intrinsicMeasureScope, n measurable, int width) {
        return maxIntrinsicHeight(intrinsicMeasureScope, measurable, width);
    }

    public final int c3(o intrinsicMeasureScope, n measurable, int height) {
        return maxIntrinsicWidth(intrinsicMeasureScope, measurable, height);
    }

    public final u2.e0 d3(m measureScope, c0 measurable, long constraints) {
        return mo3measure3p2s80s(measureScope, measurable, constraints);
    }

    public final int f3(o intrinsicMeasureScope, n measurable, int width) {
        return minIntrinsicHeight(intrinsicMeasureScope, measurable, width);
    }

    public final int g3(o intrinsicMeasureScope, n measurable, int height) {
        return minIntrinsicWidth(intrinsicMeasureScope, measurable, height);
    }

    public final boolean i3(Function1<? super TextLayoutResult, Unit> onTextLayout, Function1<? super List<g>, Unit> onPlaceholderLayout, k selectionController, Function1<? super TextSubstitutionValue, Unit> onShowTranslation) {
        boolean z6;
        if (this.onTextLayout != onTextLayout) {
            this.onTextLayout = onTextLayout;
            z6 = true;
        } else {
            z6 = false;
        }
        if (this.onPlaceholderLayout != onPlaceholderLayout) {
            this.onPlaceholderLayout = onPlaceholderLayout;
            z6 = true;
        }
        if (!Intrinsics.areEqual(this.selectionController, selectionController)) {
            this.selectionController = selectionController;
            z6 = true;
        }
        if (this.onShowTranslation == onShowTranslation) {
            return z6;
        }
        this.onShowTranslation = onShowTranslation;
        return true;
    }

    @Override // w2.t
    public void j(c cVar) {
        if (getIsAttached()) {
            k kVar = this.selectionController;
            if (kVar != null) {
                kVar.g(cVar);
            }
            androidx.compose.ui.graphics.c0 c0VarE = cVar.getDrawContext().e();
            TextLayoutResult textLayoutResultC = Z2(cVar).c();
            g3.o multiParagraph = textLayoutResultC.getMultiParagraph();
            boolean z6 = true;
            boolean z7 = textLayoutResultC.i() && !r3.v.g(this.overflow, r3.v.INSTANCE.e());
            if (z7) {
                g gVarB = h.b(e2.e.INSTANCE.c(), e2.k.d((((long) Float.floatToRawIntBits((int) (textLayoutResultC.getSize() >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (textLayoutResultC.getSize() & 4294967295L))) & 4294967295L)));
                c0VarE.u();
                androidx.compose.ui.graphics.c0.g(c0VarE, gVarB, 0, 2, null);
            }
            try {
                r3.k kVarB = this.style.B();
                if (kVarB == null) {
                    kVarB = r3.k.INSTANCE.c();
                }
                r3.k kVar2 = kVarB;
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
                    g3.o.M(multiParagraph, c0VarE, a0VarG, this.style.d(), shadow, kVar2, gVar, 0, 64, null);
                } else {
                    l0 l0Var = this.overrideColor;
                    long jA = l0Var != null ? l0Var.a() : i0.INSTANCE.i();
                    if (jA == 16) {
                        jA = this.style.h() != 16 ? this.style.h() : i0.INSTANCE.a();
                    }
                    multiParagraph.J(c0VarE, (32 & 2) != 0 ? i0.INSTANCE.i() : jA, (32 & 4) != 0 ? null : shadow, (32 & 8) != 0 ? null : kVar2, (32 & 16) == 0 ? gVar : null, (32 & 32) != 0 ? g2.f.INSTANCE.a() : 0);
                }
                if (z7) {
                    c0VarE.n();
                }
                TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
                if (!((textSubstitutionValue == null || !textSubstitutionValue.getIsShowingSubstitution()) ? s.a(this.text) : false)) {
                    List<e.Range<Placeholder>> list = this.placeholders;
                    if (list != null && !list.isEmpty()) {
                        z6 = false;
                    }
                    if (z6) {
                        return;
                    }
                }
                cVar.M0();
            } catch (Throwable th) {
                if (z7) {
                    c0VarE.n();
                }
                throw th;
            }
        }
    }

    public final boolean j3(l0 color, TextStyle style) {
        boolean zAreEqual = Intrinsics.areEqual(color, this.overrideColor);
        this.overrideColor = color;
        return (zAreEqual && style.G(this.style)) ? false : true;
    }

    public final boolean k3(TextStyle style, List<e.Range<Placeholder>> placeholders, int minLines, int maxLines, boolean softWrap, l.b fontFamilyResolver, int overflow, i3 autoSize) {
        boolean z6 = !this.style.H(style);
        this.style = style;
        if (!Intrinsics.areEqual(this.placeholders, placeholders)) {
            this.placeholders = placeholders;
            z6 = true;
        }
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
        if (!r3.v.g(this.overflow, overflow)) {
            this.overflow = overflow;
            z6 = true;
        }
        if (Intrinsics.areEqual((Object) null, autoSize)) {
            return z6;
        }
        return true;
    }

    public final boolean l3(e text) {
        boolean zAreEqual = Intrinsics.areEqual(this.text.getText(), text.getText());
        boolean z6 = (zAreEqual && this.text.o(text)) ? false : true;
        if (z6) {
            this.text = text;
        }
        if (!zAreEqual) {
            V2();
        }
        return z6;
    }

    @Override // w2.e0
    public int maxIntrinsicHeight(o oVar, n nVar, int i6) {
        return Z2(oVar).d(i6, oVar.getLayoutDirection());
    }

    @Override // w2.e0
    public int maxIntrinsicWidth(o oVar, n nVar, int i6) {
        return Z2(oVar).i(oVar.getLayoutDirection());
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public u2.e0 mo3measure3p2s80s(m mVar, c0 c0Var, long j6) {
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
                Map<u2.a, Integer> linkedHashMap = this.baselineCache;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>(2);
                }
                linkedHashMap.put(u2.b.a(), Integer.valueOf(Math.round(textLayoutResultC.getFirstBaseline())));
                linkedHashMap.put(u2.b.b(), Integer.valueOf(Math.round(textLayoutResultC.getLastBaseline())));
                this.baselineCache = linkedHashMap;
            }
            Function1<? super List<g>, Unit> function2 = this.onPlaceholderLayout;
            if (function2 != null) {
                function2.invoke(textLayoutResultC.A());
            }
            final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(u3.b.INSTANCE.b((int) (textLayoutResultC.getSize() >> 32), (int) (textLayoutResultC.getSize() >> 32), (int) (textLayoutResultC.getSize() & 4294967295L), (int) (textLayoutResultC.getSize() & 4294967295L)));
            int size = (int) (textLayoutResultC.getSize() >> 32);
            int size2 = (int) (textLayoutResultC.getSize() & 4294967295L);
            Map<u2.a, Integer> map = this.baselineCache;
            Intrinsics.checkNotNull(map);
            return mVar.E1(size, size2, map, new Function1() { // from class: z0.n
                public final Object invoke(Object obj) {
                    return androidx.compose.foundation.text.modifiers.b.e3(vVarN0, (androidx.compose.ui.layout.v.a) obj);
                }
            });
        } finally {
            Trace.endSection();
        }
    }

    @Override // w2.e0
    public int minIntrinsicHeight(o oVar, n nVar, int i6) {
        return Z2(oVar).d(i6, oVar.getLayoutDirection());
    }

    @Override // w2.e0
    public int minIntrinsicWidth(o oVar, n nVar, int i6) {
        return Z2(oVar).j(oVar.getLayoutDirection());
    }

    @Override // androidx.compose.ui.Modifier.c
    /* JADX INFO: renamed from: q2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    private b(e eVar, TextStyle textStyle, l.b bVar, Function1<? super TextLayoutResult, Unit> function1, int i6, boolean z6, int i7, int i8, List<e.Range<Placeholder>> list, Function1<? super List<g>, Unit> function2, k kVar, l0 l0Var, i3 i3Var, Function1<? super TextSubstitutionValue, Unit> function3) {
        this.text = eVar;
        this.style = textStyle;
        this.fontFamilyResolver = bVar;
        this.onTextLayout = function1;
        this.overflow = i6;
        this.softWrap = z6;
        this.maxLines = i7;
        this.minLines = i8;
        this.placeholders = list;
        this.onPlaceholderLayout = function2;
        this.selectionController = kVar;
        this.overrideColor = l0Var;
        this.onShowTranslation = function3;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.modifiers.b$a, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b\u0014\u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/compose/foundation/text/modifiers/b$a;", "", "Lg3/e;", "original", "substitution", "", "isShowingSubstitution", "Lz0/f;", "layoutCache", "<init>", "(Lg3/e;Lg3/e;ZLz0/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lg3/e;", "b", "()Lg3/e;", "c", "g", "(Lg3/e;)V", "Z", "d", "()Z", "f", "(Z)V", "Lz0/f;", "()Lz0/f;", "e", "(Lz0/f;)V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TextSubstitutionValue {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final e original;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private e substitution;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private boolean isShowingSubstitution;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private f layoutCache;

        public TextSubstitutionValue(e eVar, e eVar2, boolean z6, f fVar) {
            this.original = eVar;
            this.substitution = eVar2;
            this.isShowingSubstitution = z6;
            this.layoutCache = fVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final f getLayoutCache() {
            return this.layoutCache;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final e getOriginal() {
            return this.original;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final e getSubstitution() {
            return this.substitution;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIsShowingSubstitution() {
            return this.isShowingSubstitution;
        }

        public final void e(f fVar) {
            this.layoutCache = fVar;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextSubstitutionValue)) {
                return false;
            }
            TextSubstitutionValue textSubstitutionValue = (TextSubstitutionValue) other;
            return Intrinsics.areEqual(this.original, textSubstitutionValue.original) && Intrinsics.areEqual(this.substitution, textSubstitutionValue.substitution) && this.isShowingSubstitution == textSubstitutionValue.isShowingSubstitution && Intrinsics.areEqual(this.layoutCache, textSubstitutionValue.layoutCache);
        }

        public final void f(boolean z6) {
            this.isShowingSubstitution = z6;
        }

        public final void g(e eVar) {
            this.substitution = eVar;
        }

        public int hashCode() {
            int iHashCode = ((((this.original.hashCode() * 31) + this.substitution.hashCode()) * 31) + Boolean.hashCode(this.isShowingSubstitution)) * 31;
            f fVar = this.layoutCache;
            return iHashCode + (fVar == null ? 0 : fVar.hashCode());
        }

        public String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.original) + ", substitution=" + ((Object) this.substitution) + ", isShowingSubstitution=" + this.isShowingSubstitution + ", layoutCache=" + this.layoutCache + ')';
        }

        public /* synthetic */ TextSubstitutionValue(e eVar, e eVar2, boolean z6, f fVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(eVar, eVar2, (i6 & 4) != 0 ? false : z6, (i6 & 8) != 0 ? null : fVar);
        }
    }
}
