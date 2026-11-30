package k2;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.RectF;
import android.os.Build;
import androidx.collection.u0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.g1;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.i1;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.m;
import androidx.compose.ui.graphics.r1;
import androidx.compose.ui.graphics.x;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.n;
import x3.r;
import x3.s;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u009a\u00012\u00020\u0001:\u0001BB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\n*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u000eJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\u000eJ\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010\u000eJ\u000f\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010\u000eJ>\u00100\u001a\u00020\n2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010\t\u001a\u00020\b2\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0-¢\u0006\u0002\b.¢\u0006\u0004\b0\u00101J!\u00105\u001a\u00020\n2\u0006\u00103\u001a\u0002022\b\u00104\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\nH\u0000¢\u0006\u0004\b7\u0010\u000eJ\u000f\u00108\u001a\u00020\nH\u0000¢\u0006\u0004\b8\u0010\u000eJ\u0015\u00109\u001a\u00020\n2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b9\u0010:J+\u0010?\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020;2\b\b\u0002\u0010\t\u001a\u00020<2\b\b\u0002\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J!\u0010A\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020;2\b\b\u0002\u0010\t\u001a\u00020<¢\u0006\u0004\bA\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR'\u0010K\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0-¢\u0006\u0002\b.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010JR%\u0010L\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0-¢\u0006\u0002\b.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010MR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010?R\u0016\u0010Q\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010(R\u0016\u0010R\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u0016\u0010T\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u00100R\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0016\u0010_\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010?R\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010j\u001a\u00020h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u00107R\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR$\u0010s\u001a\u00020O2\u0006\u0010o\u001a\u00020O8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bp\u0010?\u001a\u0004\bq\u0010rR*\u0010\u0007\u001a\u00020\u00062\u0006\u0010o\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010(\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR*\u0010\t\u001a\u00020\b2\u0006\u0010o\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010(\u001a\u0004\bz\u0010v\"\u0004\b{\u0010xR*\u0010~\u001a\u00020;2\u0006\u0010o\u001a\u00020;8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b|\u0010(\u001a\u0004\be\u0010v\"\u0004\b}\u0010xR3\u0010\u0082\u0001\u001a\u00020O2\u0006\u0010o\u001a\u00020O8\u0006@FX\u0086\u000e¢\u0006\u001a\n\u0004\bz\u0010?\u0012\u0005\b\u0081\u0001\u0010\u000e\u001a\u0004\bY\u0010r\"\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bu\u0010\u0083\u0001R*\u0010\u0089\u0001\u001a\u00030\u0085\u00012\u0007\u0010o\u001a\u00030\u0085\u00018F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b^\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R(\u0010\u008d\u0001\u001a\u00020=2\u0006\u0010o\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bS\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R*\u0010\u0090\u0001\u001a\u00030\u008e\u00012\u0007\u0010o\u001a\u00030\u008e\u00018F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bV\u0010\u0086\u0001\"\u0006\b\u008f\u0001\u0010\u0088\u0001R.\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0091\u00012\t\u0010o\u001a\u0005\u0018\u00010\u0091\u00018F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b\\\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R(\u0010\u0097\u0001\u001a\u00020=2\u0006\u0010o\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bt\u0010\u008a\u0001\"\u0006\b\u0096\u0001\u0010\u008c\u0001R(\u0010\u0099\u0001\u001a\u00020=2\u0006\u0010o\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\by\u0010\u008a\u0001\"\u0006\b\u0098\u0001\u0010\u008c\u0001R)\u0010\u009c\u0001\u001a\u00020=2\u0006\u0010o\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009a\u0001\u0010\u008a\u0001\"\u0006\b\u009b\u0001\u0010\u008c\u0001R)\u0010\u009f\u0001\u001a\u00020=2\u0006\u0010o\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009d\u0001\u0010\u008a\u0001\"\u0006\b\u009e\u0001\u0010\u008c\u0001R(\u0010¡\u0001\u001a\u00020=2\u0006\u0010o\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b|\u0010\u008a\u0001\"\u0006\b \u0001\u0010\u008c\u0001R(\u0010£\u0001\u001a\u00020=2\u0006\u0010o\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bi\u0010\u008a\u0001\"\u0006\b¢\u0001\u0010\u008c\u0001R(\u0010¥\u0001\u001a\u00020=2\u0006\u0010o\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bl\u0010\u008a\u0001\"\u0006\b¤\u0001\u0010\u008c\u0001R(\u0010§\u0001\u001a\u00020=2\u0006\u0010o\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bp\u0010\u008a\u0001\"\u0006\b¦\u0001\u0010\u008c\u0001R)\u0010ª\u0001\u001a\u00020=2\u0006\u0010o\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¨\u0001\u0010\u008a\u0001\"\u0006\b©\u0001\u0010\u008c\u0001R/\u0010°\u0001\u001a\u0005\u0018\u00010«\u00012\t\u0010o\u001a\u0005\u0018\u00010«\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R\u0013\u0010²\u0001\u001a\u00020U8F¢\u0006\u0007\u001a\u0005\ba\u0010±\u0001R)\u0010¶\u0001\u001a\u00030³\u00012\u0007\u0010o\u001a\u00030³\u00018F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b´\u0001\u0010v\"\u0005\bµ\u0001\u0010xR)\u0010¹\u0001\u001a\u00030³\u00012\u0007\u0010o\u001a\u00030³\u00018F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b·\u0001\u0010v\"\u0005\b¸\u0001\u0010x¨\u0006º\u0001"}, d2 = {"Lk2/c;", "", "Lk2/d;", "impl", "<init>", "(Lk2/d;)V", "Lx3/n;", "topLeft", "Lx3/r;", "size", "", "T", "(JJ)V", "G", "()V", "Lj2/f;", "i", "(Lj2/f;)V", "graphicsLayer", "d", "(Lk2/c;)V", "Landroid/graphics/Canvas;", "androidCanvas", "i0", "(Landroid/graphics/Canvas;)V", "H", "D", "E", "Landroid/graphics/RectF;", "C", "()Landroid/graphics/RectF;", "e", "Landroidx/compose/ui/graphics/k1;", "path", "Landroid/graphics/Outline;", "j0", "(Landroidx/compose/ui/graphics/k1;)Landroid/graphics/Outline;", "B", "()Landroid/graphics/Outline;", "f", "J", "Lx3/d;", "density", "Lx3/t;", "layoutDirection", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "F", "(Lx3/d;Lx3/t;JLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/c0;", "canvas", "parentLayer", "h", "(Landroidx/compose/ui/graphics/c0;Lk2/c;)V", "I", "g", "R", "(Landroidx/compose/ui/graphics/k1;)V", "Lh2/e;", "Lh2/k;", "", "cornerRadius", "Z", "(JJF)V", "U", "a", "Lk2/d;", "getImpl$ui_graphics_release", "()Lk2/d;", "b", "Lx3/d;", "c", "Lx3/t;", "Lkotlin/jvm/functions/Function1;", "drawBlock", "clipDrawBlock", "Landroid/graphics/Outline;", "androidOutline", "", "outlineDirty", "roundRectOutlineTopLeft", "roundRectOutlineSize", "j", "roundRectCornerRadius", "Landroidx/compose/ui/graphics/g1;", "k", "Landroidx/compose/ui/graphics/g1;", "internalOutline", "l", "Landroidx/compose/ui/graphics/k1;", "outlinePath", "m", "roundRectClipPath", "n", "usePathForClip", "Lj2/a;", "o", "Lj2/a;", "softwareDrawScope", "Landroidx/compose/ui/graphics/i1;", "p", "Landroidx/compose/ui/graphics/i1;", "softwareLayerPaint", "", "q", "parentLayerUsages", "Lk2/a;", "r", "Lk2/a;", "childDependenciesTracker", "value", "s", "A", "()Z", "isReleased", "t", "x", "()J", "f0", "(J)V", "u", "w", "d0", "v", "S", "pivotOffset", "O", "(Z)V", "getClip$annotations", "clip", "Landroid/graphics/RectF;", "pathBounds", "Lk2/b;", "()I", "Q", "(I)V", "compositingStrategy", "()F", "K", "(F)V", "alpha", "Landroidx/compose/ui/graphics/x;", "M", "blendMode", "Landroidx/compose/ui/graphics/j0;", "()Landroidx/compose/ui/graphics/j0;", "P", "(Landroidx/compose/ui/graphics/j0;)V", "colorFilter", "a0", "scaleX", "b0", "scaleY", "y", "g0", "translationX", "z", "h0", "translationY", "c0", "shadowElevation", "W", "rotationX", "X", "rotationY", "Y", "rotationZ", "getCameraDistance", "N", "cameraDistance", "Landroidx/compose/ui/graphics/r1;", "getRenderEffect", "()Landroidx/compose/ui/graphics/r1;", "V", "(Landroidx/compose/ui/graphics/r1;)V", "renderEffect", "()Landroidx/compose/ui/graphics/g1;", "outline", "Landroidx/compose/ui/graphics/i0;", "getAmbientShadowColor-0d7_KjU", "L", "ambientShadowColor", "getSpotShadowColor-0d7_KjU", "e0", "spotShadowColor", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidGraphicsLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidGraphicsLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayer\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 ChildLayerDependenciesTracker.kt\nandroidx/compose/ui/graphics/layer/ChildLayerDependenciesTracker\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 10 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 11 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 14 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 15 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n*L\n1#1,1010:1\n635#1,6:1101\n641#1,3:1108\n639#1,7:1111\n635#1,6:1182\n641#1,3:1189\n639#1,7:1192\n141#2:1011\n141#2:1107\n141#2:1142\n141#2:1188\n44#3,6:1012\n50#3,14:1019\n64#3,4:1058\n104#3,6:1148\n110#3,3:1179\n1#4:1018\n1#4:1066\n231#5,3:1033\n200#5,7:1036\n211#5,3:1044\n214#5,9:1048\n234#5:1057\n231#5,3:1154\n200#5,7:1157\n211#5,3:1165\n214#5,9:1169\n234#5:1178\n1399#6:1043\n1270#6:1047\n1399#6:1164\n1270#6:1168\n54#7:1062\n59#7:1064\n85#8:1063\n90#8:1065\n80#8:1100\n60#8:1119\n70#8:1126\n60#8:1133\n70#8:1138\n60#8:1200\n70#8:1203\n60#8:1206\n70#8:1209\n53#8,3:1212\n305#9,26:1067\n36#10,5:1093\n36#10,5:1143\n26#11:1098\n22#11,5:1120\n22#11,5:1127\n22#11:1134\n26#11:1136\n22#11:1139\n26#11:1141\n22#11:1201\n22#11:1204\n22#11:1207\n22#11:1210\n30#12:1099\n65#13:1118\n69#13:1125\n65#13:1132\n69#13:1137\n65#13:1199\n69#13:1202\n57#14:1135\n61#14:1140\n57#14:1205\n61#14:1208\n33#15:1211\n*S KotlinDebug\n*F\n+ 1 AndroidGraphicsLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayer\n*L\n615#1:1101,6\n615#1:1108,3\n615#1:1111,7\n737#1:1182,6\n737#1:1189,3\n737#1:1192,7\n148#1:1011\n615#1:1107\n640#1:1142\n737#1:1188\n435#1:1012,6\n435#1:1019,14\n435#1:1058,4\n701#1:1148,6\n701#1:1179,3\n435#1:1018\n435#1:1033,3\n435#1:1036,7\n435#1:1044,3\n435#1:1048,9\n435#1:1057\n701#1:1154,3\n701#1:1157,7\n701#1:1165,3\n701#1:1169,9\n701#1:1178\n435#1:1043\n435#1:1047\n701#1:1164\n701#1:1168\n451#1:1062\n452#1:1064\n451#1:1063\n452#1:1065\n600#1:1100\n617#1:1119\n618#1:1126\n620#1:1133\n622#1:1138\n738#1:1200\n739#1:1203\n740#1:1206\n741#1:1209\n745#1:1212,3\n553#1:1067,26\n595#1:1093,5\n658#1:1143,5\n600#1:1098\n617#1:1120,5\n618#1:1127,5\n620#1:1134\n620#1:1136\n622#1:1139\n622#1:1141\n738#1:1201\n739#1:1204\n740#1:1207\n741#1:1210\n600#1:1099\n617#1:1118\n618#1:1125\n620#1:1132\n622#1:1137\n738#1:1199\n739#1:1202\n620#1:1135\n622#1:1140\n740#1:1205\n741#1:1208\n745#1:1211\n*E\n"})
public final class c {

    @NotNull
    private static final g A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final boolean f17490z;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d impl;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Outline androidOutline;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long roundRectOutlineTopLeft;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long roundRectOutlineSize;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private float roundRectCornerRadius;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private g1 internalOutline;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private k1 outlinePath;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private k1 roundRectClipPath;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean usePathForClip;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j2.a softwareDrawScope;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private i1 softwareLayerPaint;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int parentLayerUsages;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a childDependenciesTracker;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean isReleased;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private long topLeft;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private long pivotOffset;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean clip;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private RectF pathBounds;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private x3.d density = j2.e.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private t layoutDirection = t.Ltr;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function1<? super j2.f, Unit> drawBlock = C0218c.f17516l;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<j2.f, Unit> clipDrawBlock = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean outlineDirty = true;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lj2/f;", "", "a", "(Lj2/f;)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidGraphicsLayer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidGraphicsLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayer$clipDrawBlock$1\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,1010:1\n221#2,5:1011\n249#2,14:1016\n*S KotlinDebug\n*F\n+ 1 AndroidGraphicsLayer.android.kt\nandroidx/compose/ui/graphics/layer/GraphicsLayer$clipDrawBlock$1\n*L\n66#1:1011,5\n66#1:1016,14\n*E\n"})
    static final class b extends Lambda implements Function1<j2.f, Unit> {
        b() {
            super(1);
        }

        public final void a(j2.f fVar) {
            k1 k1Var = c.this.outlinePath;
            if (!c.this.usePathForClip || !c.this.getClip() || k1Var == null) {
                c.this.i(fVar);
                return;
            }
            c cVar = c.this;
            int iB = h0.INSTANCE.b();
            j2.d drawContext = fVar.getDrawContext();
            long jB = drawContext.b();
            drawContext.d().u();
            try {
                drawContext.getTransform().e(k1Var, iB);
                cVar.i(fVar);
            } finally {
                drawContext.d().o();
                drawContext.e(jB);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j2.f) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: k2.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lj2/f;", "", "a", "(Lj2/f;)V"}, k = 3, mv = {2, 0, 0})
    static final class C0218c extends Lambda implements Function1<j2.f, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final C0218c f17516l = new C0218c();

        C0218c() {
            super(1);
        }

        public final void a(j2.f fVar) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j2.f) obj);
            return Unit.INSTANCE;
        }
    }

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        boolean zAreEqual = Intrinsics.areEqual(lowerCase, "robolectric");
        f17490z = zAreEqual;
        A = zAreEqual ? h.f17546a : i.f17547a;
    }

    public c(@NotNull d dVar) {
        this.impl = dVar;
        h2.e.Companion companion = h2.e.INSTANCE;
        this.roundRectOutlineTopLeft = companion.c();
        this.roundRectOutlineSize = h2.k.INSTANCE.a();
        this.childDependenciesTracker = new a();
        dVar.i(false);
        this.topLeft = n.INSTANCE.b();
        this.size = r.INSTANCE.a();
        this.pivotOffset = companion.b();
    }

    private final Outline B() {
        Outline outline = this.androidOutline;
        if (outline != null) {
            return outline;
        }
        Outline outline2 = new Outline();
        this.androidOutline = outline2;
        return outline2;
    }

    private final RectF C() {
        RectF rectF = this.pathBounds;
        if (rectF != null) {
            return rectF;
        }
        RectF rectF2 = new RectF();
        this.pathBounds = rectF2;
        return rectF2;
    }

    private final void D() {
        this.parentLayerUsages++;
    }

    private final void E() {
        this.parentLayerUsages--;
        f();
    }

    private final void G() {
        this.impl.q(this.density, this.layoutDirection, this, this.clipDrawBlock);
    }

    private final void H() {
        if (this.impl.p()) {
            return;
        }
        try {
            G();
        } catch (Throwable unused) {
        }
    }

    private final void J() {
        this.internalOutline = null;
        this.outlinePath = null;
        this.roundRectOutlineSize = h2.k.INSTANCE.a();
        this.roundRectOutlineTopLeft = h2.e.INSTANCE.c();
        this.roundRectCornerRadius = 0.0f;
        this.outlineDirty = true;
        this.usePathForClip = false;
    }

    private final void T(long topLeft, long size) {
        this.impl.M(n.i(topLeft), n.j(topLeft), size);
    }

    private final void d(c graphicsLayer) {
        if (this.childDependenciesTracker.i(graphicsLayer)) {
            graphicsLayer.D();
        }
    }

    private final void d0(long j6) {
        if (r.e(this.size, j6)) {
            return;
        }
        this.size = j6;
        T(this.topLeft, j6);
        if (this.roundRectOutlineSize == 9205357640488583168L) {
            this.outlineDirty = true;
            e();
        }
    }

    private final void e() {
        if (this.outlineDirty) {
            Outline outline = null;
            if (this.clip || v() > 0.0f) {
                k1 k1Var = this.outlinePath;
                if (k1Var != null) {
                    RectF rectFC = C();
                    if (!(k1Var instanceof androidx.compose.ui.graphics.n)) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    ((androidx.compose.ui.graphics.n) k1Var).getInternalPath().computeBounds(rectFC, false);
                    Outline outlineJ0 = j0(k1Var);
                    if (outlineJ0 != null) {
                        outlineJ0.setAlpha(j());
                        outline = outlineJ0;
                    }
                    this.impl.E(outline, r.c((4294967295L & ((long) Math.round(rectFC.height()))) | (((long) Math.round(rectFC.width())) << 32)));
                    if (this.usePathForClip && this.clip) {
                        this.impl.i(false);
                        this.impl.K();
                    } else {
                        this.impl.i(this.clip);
                    }
                } else {
                    this.impl.i(this.clip);
                    h2.k.INSTANCE.b();
                    Outline outlineB = B();
                    long jD = s.d(this.size);
                    long j6 = this.roundRectOutlineTopLeft;
                    long j7 = this.roundRectOutlineSize;
                    long j8 = j7 == 9205357640488583168L ? jD : j7;
                    int i6 = (int) (j6 >> 32);
                    int i7 = (int) (j6 & 4294967295L);
                    outlineB.setRoundRect(Math.round(Float.intBitsToFloat(i6)), Math.round(Float.intBitsToFloat(i7)), Math.round(Float.intBitsToFloat(i6) + Float.intBitsToFloat((int) (j8 >> 32))), Math.round(Float.intBitsToFloat(i7) + Float.intBitsToFloat((int) (j8 & 4294967295L))), this.roundRectCornerRadius);
                    outlineB.setAlpha(j());
                    this.impl.E(outlineB, s.c(j8));
                }
            } else {
                this.impl.i(false);
                this.impl.E(null, r.INSTANCE.a());
            }
        }
        this.outlineDirty = false;
    }

    private final void f() {
        if (this.isReleased && this.parentLayerUsages == 0) {
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x008b A[LOOP:0: B:20:0x0054->B:30:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008e A[EDGE_INSN: B:34:0x008e->B:31:0x008e BREAK  A[LOOP:0: B:20:0x0054->B:30:0x008b], SYNTHETIC] */
    public final void i(j2.f fVar) {
        a aVar = this.childDependenciesTracker;
        aVar.oldDependency = aVar.dependency;
        u0 u0Var = aVar.dependenciesSet;
        if (u0Var != null && u0Var.e()) {
            u0 u0VarB = aVar.oldDependenciesSet;
            if (u0VarB == null) {
                u0VarB = androidx.collection.i1.b();
                aVar.oldDependenciesSet = u0VarB;
            }
            u0VarB.i(u0Var);
            u0Var.m();
        }
        aVar.trackingInProgress = true;
        this.drawBlock.invoke(fVar);
        aVar.trackingInProgress = false;
        c cVar = aVar.oldDependency;
        if (cVar != null) {
            cVar.E();
        }
        u0 u0Var2 = aVar.oldDependenciesSet;
        if (u0Var2 == null || !u0Var2.e()) {
            return;
        }
        Object[] objArr = u0Var2.elements;
        long[] jArr = u0Var2.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j6 = jArr[i6];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i6 != length) {
                        break;
                        break;
                    }
                    i6++;
                } else {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((255 & j6) < 128) {
                            ((c) objArr[(i6 << 3) + i8]).E();
                        }
                        j6 >>= 8;
                    }
                    if (i7 != 8) {
                        break;
                    } else if (i6 != length) {
                        break;
                    } else {
                        i6++;
                    }
                }
            }
        }
        u0Var2.m();
    }

    private final void i0(Canvas androidCanvas) {
        Canvas canvas;
        float fI = n.i(this.topLeft);
        float fJ = n.j(this.topLeft);
        float fI2 = n.i(this.topLeft) + ((int) (this.size >> 32));
        float fJ2 = n.j(this.topLeft) + ((int) (this.size & 4294967295L));
        float fJ3 = j();
        j0 j0VarM = m();
        int iK = k();
        if (fJ3 < 1.0f || !x.G(iK, x.INSTANCE.B()) || j0VarM != null || k2.b.e(n(), k2.b.INSTANCE.c())) {
            i1 i1VarA = this.softwareLayerPaint;
            if (i1VarA == null) {
                i1VarA = m.a();
                this.softwareLayerPaint = i1VarA;
            }
            i1VarA.c(fJ3);
            i1VarA.d(iK);
            i1VarA.e(j0VarM);
            canvas = androidCanvas;
            canvas.saveLayer(fI, fJ, fI2, fJ2, i1VarA.getInternalPaint());
        } else {
            androidCanvas.save();
            canvas = androidCanvas;
        }
        canvas.translate(fI, fJ);
        canvas.concat(this.impl.v());
    }

    private final Outline j0(k1 path) {
        int i6 = Build.VERSION.SDK_INT;
        Outline outlineB = B();
        if (i6 >= 30) {
            j.f17548a.a(outlineB, path);
        } else {
            if (!(path instanceof androidx.compose.ui.graphics.n)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outlineB.setConvexPath(((androidx.compose.ui.graphics.n) path).getInternalPath());
        }
        this.usePathForClip = !outlineB.canClip();
        this.outlinePath = path;
        return outlineB;
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final boolean getIsReleased() {
        return this.isReleased;
    }

    public final void F(@NotNull x3.d density, @NotNull t layoutDirection, long size, @NotNull Function1<? super j2.f, Unit> block) {
        d0(size);
        this.density = density;
        this.layoutDirection = layoutDirection;
        this.drawBlock = block;
        this.impl.O(true);
        G();
    }

    public final void I() {
        if (this.isReleased) {
            return;
        }
        this.isReleased = true;
        f();
    }

    public final void K(float f6) {
        if (this.impl.getAlpha() == f6) {
            return;
        }
        this.impl.c(f6);
    }

    public final void L(long j6) {
        if (i0.s(j6, this.impl.getAmbientShadowColor())) {
            return;
        }
        this.impl.y(j6);
    }

    public final void M(int i6) {
        if (x.G(this.impl.getBlendMode(), i6)) {
            return;
        }
        this.impl.d(i6);
    }

    public final void N(float f6) {
        if (this.impl.getCameraDistance() == f6) {
            return;
        }
        this.impl.k(f6);
    }

    public final void O(boolean z5) {
        if (this.clip != z5) {
            this.clip = z5;
            this.outlineDirty = true;
            e();
        }
    }

    public final void P(@Nullable j0 j0Var) {
        if (Intrinsics.areEqual(this.impl.getColorFilter(), j0Var)) {
            return;
        }
        this.impl.e(j0Var);
    }

    public final void Q(int i6) {
        if (k2.b.e(this.impl.getCompositingStrategy(), i6)) {
            return;
        }
        this.impl.Q(i6);
    }

    public final void R(@NotNull k1 path) {
        J();
        this.outlinePath = path;
        e();
    }

    public final void S(long j6) {
        if (h2.e.j(this.pivotOffset, j6)) {
            return;
        }
        this.pivotOffset = j6;
        this.impl.P(j6);
    }

    public final void U(long topLeft, long size) {
        Z(topLeft, size, 0.0f);
    }

    public final void V(@Nullable r1 r1Var) {
        this.impl.j();
        if (Intrinsics.areEqual((Object) null, r1Var)) {
            return;
        }
        this.impl.A(r1Var);
    }

    public final void W(float f6) {
        if (this.impl.getRotationX() == f6) {
            return;
        }
        this.impl.l(f6);
    }

    public final void X(float f6) {
        if (this.impl.getRotationY() == f6) {
            return;
        }
        this.impl.m(f6);
    }

    public final void Y(float f6) {
        if (this.impl.getRotationZ() == f6) {
            return;
        }
        this.impl.o(f6);
    }

    public final void Z(long topLeft, long size, float cornerRadius) {
        if (h2.e.j(this.roundRectOutlineTopLeft, topLeft) && h2.k.h(this.roundRectOutlineSize, size) && this.roundRectCornerRadius == cornerRadius && this.outlinePath == null) {
            return;
        }
        J();
        this.roundRectOutlineTopLeft = topLeft;
        this.roundRectOutlineSize = size;
        this.roundRectCornerRadius = cornerRadius;
        e();
    }

    public final void a0(float f6) {
        if (this.impl.getScaleX() == f6) {
            return;
        }
        this.impl.z(f6);
    }

    public final void b0(float f6) {
        if (this.impl.getScaleY() == f6) {
            return;
        }
        this.impl.D(f6);
    }

    public final void c0(float f6) {
        if (this.impl.getShadowElevation() == f6) {
            return;
        }
        this.impl.n(f6);
        this.outlineDirty = true;
        e();
    }

    public final void e0(long j6) {
        if (i0.s(j6, this.impl.getSpotShadowColor())) {
            return;
        }
        this.impl.B(j6);
    }

    public final void f0(long j6) {
        if (n.h(this.topLeft, j6)) {
            return;
        }
        this.topLeft = j6;
        T(j6, this.size);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[LOOP:0: B:10:0x0020->B:20:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x005a A[EDGE_INSN: B:25:0x005a->B:21:0x005a BREAK  A[LOOP:0: B:10:0x0020->B:20:0x0057], SYNTHETIC] */
    public final void g() {
        a aVar = this.childDependenciesTracker;
        c cVar = aVar.dependency;
        if (cVar != null) {
            cVar.E();
            aVar.dependency = null;
        }
        u0 u0Var = aVar.dependenciesSet;
        if (u0Var != null) {
            Object[] objArr = u0Var.elements;
            long[] jArr = u0Var.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                while (true) {
                    long j6 = jArr[i6];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i6 != length) {
                            break;
                            break;
                        }
                        i6++;
                    } else {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((255 & j6) < 128) {
                                ((c) objArr[(i6 << 3) + i8]).E();
                            }
                            j6 >>= 8;
                        }
                        if (i7 != 8) {
                            break;
                        } else if (i6 != length) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
            u0Var.m();
        }
        this.impl.K();
    }

    public final void g0(float f6) {
        if (this.impl.getTranslationX() == f6) {
            return;
        }
        this.impl.G(f6);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h(@NotNull c0 canvas, @Nullable c parentLayer) throws NoWhenBranchMatchedException {
        if (this.isReleased) {
            return;
        }
        e();
        H();
        boolean z5 = v() > 0.0f;
        if (z5) {
            canvas.q();
        }
        Canvas canvasD = androidx.compose.ui.graphics.c.d(canvas);
        boolean zIsHardwareAccelerated = canvasD.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            i0(canvasD);
        }
        boolean z6 = !zIsHardwareAccelerated && this.clip;
        if (z6) {
            canvas.u();
            g1 g1VarO = o();
            if (g1VarO instanceof g1.b) {
                c0.g(canvas, ((g1.b) g1VarO).getRect(), 0, 2, null);
            } else if (g1VarO instanceof g1.c) {
                k1 k1VarA = this.roundRectClipPath;
                if (k1VarA != null) {
                    k1VarA.f();
                } else {
                    k1VarA = androidx.compose.ui.graphics.s.a();
                    this.roundRectClipPath = k1VarA;
                }
                k1.r(k1VarA, ((g1.c) g1VarO).getRoundRect(), null, 2, null);
                c0.p(canvas, k1VarA, 0, 2, null);
            } else {
                if (!(g1VarO instanceof g1.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                c0.p(canvas, ((g1.a) g1VarO).getPath(), 0, 2, null);
            }
        }
        if (parentLayer != null) {
            parentLayer.d(this);
        }
        if (androidx.compose.ui.graphics.c.d(canvas).isHardwareAccelerated() || this.impl.x()) {
            this.impl.J(canvas);
        } else {
            j2.a aVar = this.softwareDrawScope;
            if (aVar == null) {
                aVar = new j2.a();
                this.softwareDrawScope = aVar;
            }
            x3.d dVar = this.density;
            t tVar = this.layoutDirection;
            long jD = s.d(this.size);
            x3.d density = aVar.getDrawContext().getDensity();
            t layoutDirection = aVar.getDrawContext().getLayoutDirection();
            c0 c0VarD = aVar.getDrawContext().d();
            long jB = aVar.getDrawContext().b();
            c graphicsLayer = aVar.getDrawContext().getGraphicsLayer();
            j2.d drawContext = aVar.getDrawContext();
            drawContext.a(dVar);
            drawContext.c(tVar);
            drawContext.i(canvas);
            drawContext.e(jD);
            drawContext.g(this);
            canvas.u();
            try {
                i(aVar);
                canvas.o();
                j2.d drawContext2 = aVar.getDrawContext();
                drawContext2.a(density);
                drawContext2.c(layoutDirection);
                drawContext2.i(c0VarD);
                drawContext2.e(jB);
                drawContext2.g(graphicsLayer);
            } catch (Throwable th) {
                canvas.o();
                j2.d drawContext3 = aVar.getDrawContext();
                drawContext3.a(density);
                drawContext3.c(layoutDirection);
                drawContext3.i(c0VarD);
                drawContext3.e(jB);
                drawContext3.g(graphicsLayer);
                throw th;
            }
        }
        if (z6) {
            canvas.o();
        }
        if (z5) {
            canvas.j();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasD.restore();
    }

    public final void h0(float f6) {
        if (this.impl.getTranslationY() == f6) {
            return;
        }
        this.impl.f(f6);
    }

    public final float j() {
        return this.impl.getAlpha();
    }

    public final int k() {
        return this.impl.getBlendMode();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    @Nullable
    public final j0 m() {
        return this.impl.getColorFilter();
    }

    public final int n() {
        return this.impl.getCompositingStrategy();
    }

    @NotNull
    public final g1 o() {
        g1 bVar;
        g1 g1Var = this.internalOutline;
        k1 k1Var = this.outlinePath;
        if (g1Var != null) {
            return g1Var;
        }
        if (k1Var != null) {
            g1.a aVar = new g1.a(k1Var);
            this.internalOutline = aVar;
            return aVar;
        }
        long jD = s.d(this.size);
        long j6 = this.roundRectOutlineTopLeft;
        long j7 = this.roundRectOutlineSize;
        if (j7 != 9205357640488583168L) {
            jD = j7;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j6 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j6 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jD >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = fIntBitsToFloat2 + Float.intBitsToFloat((int) (jD & 4294967295L));
        float f6 = this.roundRectCornerRadius;
        if (f6 > 0.0f) {
            bVar = new g1.c(h2.j.e(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, h2.a.b((((long) Float.floatToRawIntBits(f6)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f6))))));
        } else {
            bVar = new g1.b(new h2.g(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.internalOutline = bVar;
        return bVar;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final long getPivotOffset() {
        return this.pivotOffset;
    }

    public final float q() {
        return this.impl.getRotationX();
    }

    public final float r() {
        return this.impl.getRotationY();
    }

    public final float s() {
        return this.impl.getRotationZ();
    }

    public final float t() {
        return this.impl.getScaleX();
    }

    public final float u() {
        return this.impl.getScaleY();
    }

    public final float v() {
        return this.impl.getShadowElevation();
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final long getTopLeft() {
        return this.topLeft;
    }

    public final float y() {
        return this.impl.getTranslationX();
    }

    public final float z() {
        return this.impl.getTranslationY();
    }
}
