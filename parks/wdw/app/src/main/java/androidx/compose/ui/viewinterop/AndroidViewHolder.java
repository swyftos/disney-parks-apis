package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.i2;
import androidx.compose.ui.platform.u3;
import androidx.core.view.b0;
import androidx.core.view.c0;
import androidx.core.view.d0;
import androidx.core.view.g1;
import androidx.core.view.l1;
import androidx.core.view.r0;
import androidx.lifecycle.e0;
import androidx.lifecycle.y1;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.g0;
import p002g3.u;
import p008n1.y;
import t2.l0;
import x2.s;
import x3.z;
import z2.f1;
import z2.j0;
import z2.r1;
import z2.s1;
import z2.t1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u0000 à\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001}B9\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u001f\u0010!\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nH\u0014¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u001a¢\u0006\u0004\b#\u0010\u001cJ7\u0010)\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0014¢\u0006\u0004\b)\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020$H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u001aH\u0014¢\u0006\u0004\b1\u0010\u001cJ\u000f\u00102\u001a\u00020\u001aH\u0014¢\u0006\u0004\b2\u0010\u001cJ%\u00108\u001a\u0004\u0018\u0001072\b\u00104\u001a\u0004\u0018\u0001032\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010<\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000eH\u0016¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u001a¢\u0006\u0004\b>\u0010\u001cJ\u0017\u0010@\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\nH\u0014¢\u0006\u0004\b@\u0010AJ\u0019\u0010D\u001a\u00020$2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020$H\u0016¢\u0006\u0004\bF\u0010GJ/\u0010J\u001a\u00020$2\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u00020\nH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\nH\u0016¢\u0006\u0004\bL\u0010MJ/\u0010N\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u00020\nH\u0016¢\u0006\u0004\bN\u0010OJ\u001f\u0010P\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\nH\u0016¢\u0006\u0004\bP\u0010QJG\u0010W\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020\n2\u0006\u0010S\u001a\u00020\n2\u0006\u0010T\u001a\u00020\n2\u0006\u0010U\u001a\u00020\n2\u0006\u0010I\u001a\u00020\n2\u0006\u0010V\u001a\u000203H\u0016¢\u0006\u0004\bW\u0010XJ?\u0010W\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020\n2\u0006\u0010S\u001a\u00020\n2\u0006\u0010T\u001a\u00020\n2\u0006\u0010U\u001a\u00020\n2\u0006\u0010I\u001a\u00020\nH\u0016¢\u0006\u0004\bW\u0010YJ7\u0010\\\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010Z\u001a\u00020\n2\u0006\u0010[\u001a\u00020\n2\u0006\u0010V\u001a\u0002032\u0006\u0010I\u001a\u00020\nH\u0016¢\u0006\u0004\b\\\u0010]J/\u0010a\u001a\u00020$2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020^2\u0006\u0010`\u001a\u00020^2\u0006\u0010V\u001a\u00020$H\u0016¢\u0006\u0004\ba\u0010bJ'\u0010c\u001a\u00020$2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020^2\u0006\u0010`\u001a\u00020^H\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020$H\u0016¢\u0006\u0004\be\u0010GJ\u001f\u0010i\u001a\u00020g2\u0006\u0010f\u001a\u00020\u000e2\u0006\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bi\u0010jJ'\u0010n\u001a\u00020\n2\u0006\u0010k\u001a\u00020\n2\u0006\u0010l\u001a\u00020\n2\u0006\u0010m\u001a\u00020\nH\u0002¢\u0006\u0004\bn\u0010oJ\u0017\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u00020gH\u0002¢\u0006\u0004\bf\u0010pJ\u0017\u0010s\u001a\u00020q2\u0006\u0010r\u001a\u00020qH\u0002¢\u0006\u0004\bs\u0010tJ3\u0010'\u001a\u00020u*\u00020u2\u0006\u0010v\u001a\u00020\n2\u0006\u0010w\u001a\u00020\n2\u0006\u0010x\u001a\u00020\n2\u0006\u0010y\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010zR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010{R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010|R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b}\u0010~\u001a\u0004\b\u007f\u0010\u0016R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R@\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0082\u00012\u000e\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0082\u00018\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0019\u0010\u008d\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R?\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0082\u00012\u000e\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0082\u00018\u0006@DX\u0086\u000e¢\u0006\u0017\n\u0005\b\u001d\u0010\u0085\u0001\u001a\u0006\b\u008e\u0001\u0010\u0087\u0001\"\u0006\b\u008f\u0001\u0010\u0089\u0001R@\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0082\u00012\u000e\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0082\u00018\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0085\u0001\u001a\u0006\b\u0092\u0001\u0010\u0087\u0001\"\u0006\b\u0093\u0001\u0010\u0089\u0001R4\u0010\u009c\u0001\u001a\u00030\u0095\u00012\b\u0010\u0083\u0001\u001a\u00030\u0095\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R9\u0010¤\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u0095\u0001\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u009d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R4\u0010¬\u0001\u001a\u00030¥\u00012\b\u0010\u0083\u0001\u001a\u00030¥\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R8\u0010¯\u0001\u001a\u0012\u0012\u0005\u0012\u00030¥\u0001\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u009d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b&\u0010\u009f\u0001\u001a\u0006\b\u00ad\u0001\u0010¡\u0001\"\u0006\b®\u0001\u0010£\u0001R8\u0010·\u0001\u001a\u0005\u0018\u00010°\u00012\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010°\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R8\u0010¿\u0001\u001a\u0005\u0018\u00010¸\u00012\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010¸\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R\u0016\u0010Á\u0001\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010À\u0001R\u001a\u0010Å\u0001\u001a\u00030Â\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001a\u0010h\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u001d\u0010È\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0082\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010\u0085\u0001R\u001e\u0010Ê\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010\u0085\u0001R7\u0010Í\u0001\u001a\u0011\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u009d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b'\u0010\u009f\u0001\u001a\u0006\bË\u0001\u0010¡\u0001\"\u0006\bÌ\u0001\u0010£\u0001R\u0015\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bs\u0010À\u0001R\u0017\u0010Î\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010{R\u0017\u0010Ï\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010{R\u0018\u0010Ó\u0001\u001a\u00030Ð\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u0018\u0010Ô\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bn\u0010\u008c\u0001R\u001c\u0010Ù\u0001\u001a\u00030Õ\u00018\u0006¢\u0006\u000f\n\u0005\b#\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R\u0016\u0010Û\u0001\u001a\u00020$8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÚ\u0001\u0010GR\u0018\u0010ß\u0001\u001a\u00030Ü\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÝ\u0001\u0010Þ\u0001¨\u0006á\u0001"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroid/view/ViewGroup;", "Landroidx/core/view/b0;", "Ln1/i;", "Lz2/s1;", "Landroidx/core/view/d0;", "Landroid/content/Context;", "context", "Ln1/y;", "parentContext", "", "compositeKeyHash", "Ls2/b;", "dispatcher", "Landroid/view/View;", "view", "Lz2/r1;", "owner", "<init>", "(Landroid/content/Context;Ln1/y;ILs2/b;Landroid/view/View;Lz2/r1;)V", "Landroidx/compose/ui/viewinterop/InteropView;", "getInteropView", "()Landroid/view/View;", "", "getAccessibilityClassName", "()Ljava/lang/CharSequence;", "", "o", "()V", "g", "b", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "z", "", "changed", "l", "t", "r", "onLayout", "(ZIIII)V", "Landroid/view/ViewGroup$LayoutParams;", "getLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "disallowIntercept", "requestDisallowInterceptTouchEvent", "(Z)V", "onAttachedToWindow", "onDetachedFromWindow", "", "location", "Landroid/graphics/Rect;", "dirty", "Landroid/view/ViewParent;", "invalidateChildInParent", "([ILandroid/graphics/Rect;)Landroid/view/ViewParent;", "child", "target", "onDescendantInvalidated", "(Landroid/view/View;Landroid/view/View;)V", "w", "visibility", "onWindowVisibilityChanged", "(I)V", "Landroid/graphics/Region;", "region", "gatherTransparentRegion", "(Landroid/graphics/Region;)Z", "shouldDelayChildPressedState", "()Z", "axes", "type", "onStartNestedScroll", "(Landroid/view/View;Landroid/view/View;II)Z", "getNestedScrollAxes", "()I", "onNestedScrollAccepted", "(Landroid/view/View;Landroid/view/View;II)V", "onStopNestedScroll", "(Landroid/view/View;I)V", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "consumed", "onNestedScroll", "(Landroid/view/View;IIIII[I)V", "(Landroid/view/View;IIIII)V", "dx", "dy", "onNestedPreScroll", "(Landroid/view/View;II[II)V", "", "velocityX", "velocityY", "onNestedFling", "(Landroid/view/View;FFZ)Z", "onNestedPreFling", "(Landroid/view/View;FF)Z", "isNestedScrollingEnabled", "v", "Landroidx/core/view/l1;", "insets", "a", "(Landroid/view/View;Landroidx/core/view/l1;)Landroidx/core/view/l1;", "min", "max", "preferred", "y", "(III)I", "(Landroidx/core/view/l1;)Landroidx/core/view/l1;", "Landroidx/core/view/g1$a;", "bounds", "u", "(Landroidx/core/view/g1$a;)Landroidx/core/view/g1$a;", "Lm4/e;", "left", "top", "right", "bottom", "(Lm4/e;IIII)Lm4/e;", "I", "Ls2/b;", "c", "Landroid/view/View;", "getView", "d", "Lz2/r1;", "Lkotlin/Function0;", "value", "e", "Lkotlin/jvm/functions/Function0;", "getUpdate", "()Lkotlin/jvm/functions/Function0;", "setUpdate", "(Lkotlin/jvm/functions/Function0;)V", "update", "f", "Z", "hasUpdateBlock", "getReset", "setReset", "reset", "h", "getRelease", "setRelease", "release", "Landroidx/compose/ui/e;", "i", "Landroidx/compose/ui/e;", "getModifier", "()Landroidx/compose/ui/e;", "setModifier", "(Landroidx/compose/ui/e;)V", "modifier", "Lkotlin/Function1;", "j", "Lkotlin/jvm/functions/Function1;", "getOnModifierChanged$ui_release", "()Lkotlin/jvm/functions/Function1;", "setOnModifierChanged$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "onModifierChanged", "Lx3/d;", "k", "Lx3/d;", "getDensity", "()Lx3/d;", "setDensity", "(Lx3/d;)V", "density", "getOnDensityChanged$ui_release", "setOnDensityChanged$ui_release", "onDensityChanged", "Landroidx/lifecycle/e0;", "m", "Landroidx/lifecycle/e0;", "getLifecycleOwner", "()Landroidx/lifecycle/e0;", "setLifecycleOwner", "(Landroidx/lifecycle/e0;)V", "lifecycleOwner", "Ln9/j;", "n", "Ln9/j;", "getSavedStateRegistryOwner", "()Ln9/j;", "setSavedStateRegistryOwner", "(Ln9/j;)V", "savedStateRegistryOwner", "[I", "position", "Lx3/r;", "p", "J", "size", "q", "Landroidx/core/view/l1;", "runUpdate", "s", "runInvalidate", "getOnRequestDisallowInterceptTouchEvent$ui_release", "setOnRequestDisallowInterceptTouchEvent$ui_release", "onRequestDisallowInterceptTouchEvent", "lastWidthMeasureSpec", "lastHeightMeasureSpec", "Landroidx/core/view/c0;", "x", "Landroidx/core/view/c0;", "nestedScrollingParentHelper", "isDrawing", "Lz2/j0;", "Lz2/j0;", "getLayoutNode", "()Lz2/j0;", "layoutNode", "p0", "isValidOwnerScope", "Lz2/t1;", "getSnapshotObserver", "()Lz2/t1;", "snapshotObserver", "A", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidViewHolder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,715:1\n655#1,6:753\n661#1,2:760\n663#1:768\n664#1:779\n665#1,7:784\n655#1,6:791\n661#1,2:798\n663#1:806\n664#1:817\n665#1,7:822\n1#2:716\n57#3,4:717\n30#4:721\n30#4:725\n30#4:735\n30#4:739\n30#4:743\n30#4:780\n30#4:818\n30#4:843\n53#5,3:722\n53#5,3:726\n60#5:730\n70#5:733\n53#5,3:736\n53#5,3:740\n53#5,3:744\n60#5:748\n70#5:751\n85#5:764\n90#5:767\n53#5,3:781\n85#5:802\n90#5:805\n53#5,3:819\n85#5:833\n90#5:836\n85#5:839\n90#5:842\n53#5,3:844\n65#6:729\n69#6:732\n65#6:747\n69#6:750\n22#7:731\n22#7:734\n22#7:749\n22#7:752\n105#8:759\n105#8:797\n105#8:829\n105#8:830\n105#8:847\n105#8:848\n105#8:849\n105#8:850\n105#8:851\n105#8:852\n61#9:762\n54#9:763\n63#9:765\n59#9:766\n54#9,10:769\n61#9:800\n54#9:801\n63#9:803\n59#9:804\n54#9,10:807\n61#9:831\n54#9:832\n63#9:834\n59#9:835\n61#9:837\n54#9:838\n63#9:840\n59#9:841\n*S KotlinDebug\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder\n*L\n646#1:753,6\n646#1:760,2\n646#1:768\n646#1:779\n646#1:784,7\n650#1:791,6\n650#1:798,2\n650#1:806\n650#1:817\n650#1:822,7\n198#1:717,4\n572#1:721\n573#1:725\n590#1:735\n591#1:739\n600#1:743\n646#1:780\n650#1:818\n664#1:843\n572#1:722,3\n573#1:726,3\n576#1:730\n577#1:733\n590#1:736,3\n591#1:740,3\n600#1:744,3\n603#1:748\n604#1:751\n646#1:764\n646#1:767\n646#1:781,3\n650#1:802\n650#1:805\n650#1:819,3\n662#1:833\n662#1:836\n663#1:839\n663#1:842\n664#1:844,3\n576#1:729\n577#1:732\n603#1:747\n604#1:750\n576#1:731\n577#1:734\n603#1:749\n604#1:752\n646#1:759\n650#1:797\n660#1:829\n661#1:830\n665#1:847\n666#1:848\n677#1:849\n678#1:850\n679#1:851\n680#1:852\n646#1:762\n646#1:763\n646#1:765\n646#1:766\n646#1:769,10\n650#1:800\n650#1:801\n650#1:803\n650#1:804\n650#1:807,10\n662#1:831\n662#1:832\n662#1:834\n662#1:835\n663#1:837\n663#1:838\n663#1:840\n663#1:841\n*E\n"})
public class AndroidViewHolder extends ViewGroup implements b0, p008n1.i, s1, d0 {
    public static final int B = 8;

    @NotNull
    private static final Function1<AndroidViewHolder, Unit> C = b.f6141l;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int compositeKeyHash;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s2.b dispatcher;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final View view;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r1 owner;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function0<Unit> update;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean hasUpdateBlock;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function0<Unit> reset;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function0<Unit> release;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private androidx.compose.ui.e modifier;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super androidx.compose.ui.e, Unit> onModifierChanged;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private x3.d density;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super x3.d, Unit> onDensityChanged;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private e0 lifecycleOwner;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private n9.j savedStateRegistryOwner;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final int[] position;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private l1 insets;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<Unit> runUpdate;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<Unit> runInvalidate;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super Boolean, Unit> onRequestDisallowInterceptTouchEvent;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final int[] location;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int lastWidthMeasureSpec;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int lastHeightMeasureSpec;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final c0 nestedScrollingParentHelper;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean isDrawing;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0 layoutNode;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/ui/viewinterop/AndroidViewHolder$a", "Landroidx/core/view/g1$b;", "Landroidx/core/view/g1;", "animation", "Landroidx/core/view/g1$a;", "bounds", "f", "(Landroidx/core/view/g1;Landroidx/core/view/g1$a;)Landroidx/core/view/g1$a;", "Landroidx/core/view/l1;", "insets", "", "runningAnimations", "e", "(Landroidx/core/view/l1;Ljava/util/List;)Landroidx/core/view/l1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends g1.b {
        a() {
            super(1);
        }

        @Override // androidx.core.view.g1.b
        public l1 e(l1 insets, List<g1> runningAnimations) {
            return AndroidViewHolder.this.v(insets);
        }

        @Override // androidx.core.view.g1.b
        public g1.a f(g1 animation, g1.a bounds) {
            return AndroidViewHolder.this.u(bounds);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "it", "", "b", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<AndroidViewHolder, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f6141l = new b();

        b() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Function0 function0) {
            function0.invoke();
        }

        public final void b(AndroidViewHolder androidViewHolder) {
            Handler handler = androidViewHolder.getHandler();
            final Function0 function0 = androidViewHolder.runUpdate;
            handler.post(new Runnable() { // from class: androidx.compose.ui.viewinterop.m
                @Override // java.lang.Runnable
                public final void run() {
                    AndroidViewHolder.b.c(function0);
                }
            });
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((AndroidViewHolder) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/e;", "it", "", "a", "(Landroidx/compose/ui/e;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function1<androidx.compose.ui.e, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ j0 f6142l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f6143p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(j0 j0Var, androidx.compose.ui.e eVar) {
            super(1);
            this.f6142l = j0Var;
            this.f6143p = eVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final void a(androidx.compose.ui.e eVar) throws KotlinNothingValueException {
            this.f6142l.i(eVar.then(this.f6143p));
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws KotlinNothingValueException {
            a((androidx.compose.ui.e) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx3/d;", "it", "", "a", "(Lx3/d;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function1<x3.d, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ j0 f6144l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(j0 j0Var) {
            super(1);
            this.f6144l = j0Var;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final void a(x3.d dVar) throws KotlinNothingValueException {
            this.f6144l.a(dVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws KotlinNothingValueException {
            a((x3.d) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/r1;", "owner", "", "a", "(Lz2/r1;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function1<r1, Unit> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j0 f6146p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(j0 j0Var) {
            super(1);
            this.f6146p = j0Var;
        }

        public final void a(r1 r1Var) {
            AndroidComposeView androidComposeView = r1Var instanceof AndroidComposeView ? (AndroidComposeView) r1Var : null;
            if (androidComposeView != null) {
                androidComposeView.p0(AndroidViewHolder.this, this.f6146p);
            }
            ViewParent parent = AndroidViewHolder.this.getView().getParent();
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            if (parent != androidViewHolder) {
                androidViewHolder.addView(androidViewHolder.getView());
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((r1) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/r1;", "owner", "", "a", "(Lz2/r1;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends Lambda implements Function1<r1, Unit> {
        g() {
            super(1);
        }

        public final void a(r1 r1Var) {
            if (b2.h.isViewFocusFixEnabled && AndroidViewHolder.this.hasFocus()) {
                r1Var.getFocusOwner().w(true);
            }
            AndroidComposeView androidComposeView = r1Var instanceof AndroidComposeView ? (AndroidComposeView) r1Var : null;
            if (androidComposeView != null) {
                androidComposeView.U0(AndroidViewHolder.this);
            }
            AndroidViewHolder.this.removeAllViewsInLayout();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((r1) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J)\u0010\u000f\u001a\u00020\u000e*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0015\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J)\u0010\u0016\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"androidx/compose/ui/viewinterop/AndroidViewHolder$h", "Lx2/d0;", "", "height", "b", "(I)I", "width", "a", "Landroidx/compose/ui/layout/m;", "", "Lx2/c0;", "measurables", "Lx3/b;", "constraints", "Lx2/e0;", "c", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lx2/e0;", "Lx2/o;", "Lx2/n;", "j", "(Lx2/o;Ljava/util/List;I)I", "d", "i", "k", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class h implements x2.d0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0 f6149b;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<v.a, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public static final a f6150l = new a();

            a() {
                super(1);
            }

            public final void a(v.a aVar) {
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((v.a) obj);
                return Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class b extends Lambda implements Function1<v.a, Unit> {

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ AndroidViewHolder f6151l;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ j0 f6152p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(AndroidViewHolder androidViewHolder, j0 j0Var) {
                super(1);
                this.f6151l = androidViewHolder;
                this.f6152p = j0Var;
            }

            public final void a(v.a aVar) {
                androidx.compose.ui.viewinterop.n.f(this.f6151l, this.f6152p);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((v.a) obj);
                return Unit.INSTANCE;
            }
        }

        h(j0 j0Var) {
            this.f6149b = j0Var;
        }

        private final int a(int width) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            ViewGroup.LayoutParams layoutParams = androidViewHolder.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams);
            androidViewHolder.measure(androidViewHolder.y(0, width, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
            return AndroidViewHolder.this.getMeasuredHeight();
        }

        private final int b(int height) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            AndroidViewHolder androidViewHolder2 = AndroidViewHolder.this;
            ViewGroup.LayoutParams layoutParams = androidViewHolder2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams);
            androidViewHolder.measure(iMakeMeasureSpec, androidViewHolder2.y(0, height, layoutParams.height));
            return AndroidViewHolder.this.getMeasuredWidth();
        }

        @Override // x2.d0
        public x2.e0 c(androidx.compose.ui.layout.m mVar, List<? extends x2.c0> list, long j6) {
            if (AndroidViewHolder.this.getChildCount() == 0) {
                return androidx.compose.ui.layout.m.s1(mVar, x3.b.n(j6), x3.b.m(j6), null, a.f6150l, 4, null);
            }
            if (x3.b.n(j6) != 0) {
                AndroidViewHolder.this.getChildAt(0).setMinimumWidth(x3.b.n(j6));
            }
            if (x3.b.m(j6) != 0) {
                AndroidViewHolder.this.getChildAt(0).setMinimumHeight(x3.b.m(j6));
            }
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            int iN = x3.b.n(j6);
            int iL = x3.b.l(j6);
            ViewGroup.LayoutParams layoutParams = AndroidViewHolder.this.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams);
            int iY = androidViewHolder.y(iN, iL, layoutParams.width);
            AndroidViewHolder androidViewHolder2 = AndroidViewHolder.this;
            int iM = x3.b.m(j6);
            int iK = x3.b.k(j6);
            ViewGroup.LayoutParams layoutParams2 = AndroidViewHolder.this.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2);
            androidViewHolder.measure(iY, androidViewHolder2.y(iM, iK, layoutParams2.height));
            return androidx.compose.ui.layout.m.s1(mVar, AndroidViewHolder.this.getMeasuredWidth(), AndroidViewHolder.this.getMeasuredHeight(), null, new b(AndroidViewHolder.this, this.f6149b), 4, null);
        }

        @Override // x2.d0
        public int d(x2.o oVar, List<? extends x2.n> list, int i6) {
            return b(i6);
        }

        @Override // x2.d0
        public int i(x2.o oVar, List<? extends x2.n> list, int i6) {
            return a(i6);
        }

        @Override // x2.d0
        public int j(x2.o oVar, List<? extends x2.n> list, int i6) {
            return b(i6);
        }

        @Override // x2.d0
        public int k(x2.o oVar, List<? extends x2.n> list, int i6) {
            return a(i6);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg3/g0;", "", "invoke", "(Lg3/g0;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function1<g0, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final i f6153l = new i();

        i() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((g0) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(g0 g0Var) {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lj2/f;", "", "a", "(Lj2/f;)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidViewHolder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder$layoutNode$1$coreModifier$2\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,715:1\n233#2:716\n*S KotlinDebug\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder$layoutNode$1$coreModifier$2\n*L\n377#1:716\n*E\n"})
    static final class j extends Lambda implements Function1<j2.f, Unit> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j0 f6155p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ AndroidViewHolder f6156q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(j0 j0Var, AndroidViewHolder androidViewHolder) {
            super(1);
            this.f6155p = j0Var;
            this.f6156q = androidViewHolder;
        }

        public final void a(j2.f fVar) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            j0 j0Var = this.f6155p;
            AndroidViewHolder androidViewHolder2 = this.f6156q;
            androidx.compose.ui.graphics.c0 c0VarD = fVar.getDrawContext().d();
            if (androidViewHolder.getView().getVisibility() != 8) {
                androidViewHolder.isDrawing = true;
                r1 owner = j0Var.getOwner();
                AndroidComposeView androidComposeView = owner instanceof AndroidComposeView ? (AndroidComposeView) owner : null;
                if (androidComposeView != null) {
                    androidComposeView.y0(androidViewHolder2, androidx.compose.ui.graphics.c.d(c0VarD));
                }
                androidViewHolder.isDrawing = false;
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j2.f) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lx2/r;", "it", "", "a", "(Lx2/r;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends Lambda implements Function1<x2.r, Unit> {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ j0 f6158p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(j0 j0Var) {
            super(1);
            this.f6158p = j0Var;
        }

        public final void a(x2.r rVar) {
            WindowInsets windowInsetsE;
            androidx.compose.ui.viewinterop.n.f(AndroidViewHolder.this, this.f6158p);
            AndroidViewHolder.this.owner.d(AndroidViewHolder.this);
            int i6 = AndroidViewHolder.this.position[0];
            int i7 = AndroidViewHolder.this.position[1];
            AndroidViewHolder.this.getView().getLocationOnScreen(AndroidViewHolder.this.position);
            long j6 = AndroidViewHolder.this.size;
            AndroidViewHolder.this.size = rVar.a();
            l1 l1Var = AndroidViewHolder.this.insets;
            if (l1Var != null) {
                if ((i6 == AndroidViewHolder.this.position[0] && i7 == AndroidViewHolder.this.position[1] && x3.r.e(j6, AndroidViewHolder.this.size)) || (windowInsetsE = AndroidViewHolder.this.v(l1Var).E()) == null) {
                    return;
                }
                AndroidViewHolder.this.getView().dispatchApplyWindowInsets(windowInsetsE);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((x2.r) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1", f = "AndroidViewHolder.android.kt", i = {}, l = {617, 619}, m = "invokeSuspend", n = {}, s = {})
    static final class l extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f6159o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f6160p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ AndroidViewHolder f6161q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f6162r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(boolean z5, AndroidViewHolder androidViewHolder, long j6, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f6160p = z5;
            this.f6161q = androidViewHolder;
            this.f6162r = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f6160p, this.f6161q, this.f6162r, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
        
            if (r11 == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
        
            if (r11 == r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.f6159o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r11)
                goto L5c
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L1a:
                kotlin.ResultKt.throwOnFailure(r11)
                goto L3d
            L1e:
                kotlin.ResultKt.throwOnFailure(r11)
                boolean r11 = r10.f6160p
                if (r11 != 0) goto L43
                androidx.compose.ui.viewinterop.AndroidViewHolder r11 = r10.f6161q
                s2.b r4 = androidx.compose.ui.viewinterop.AndroidViewHolder.d(r11)
                x3.y$a r11 = x3.y.INSTANCE
                long r5 = r11.a()
                long r7 = r10.f6162r
                r10.f6159o = r3
                r9 = r10
                java.lang.Object r11 = r4.a(r5, r7, r9)
                if (r11 != r0) goto L3d
                goto L5b
            L3d:
                x3.y r11 = (x3.y) r11
                r11.getPackedValue()
                goto L61
            L43:
                r6 = r10
                androidx.compose.ui.viewinterop.AndroidViewHolder r10 = r6.f6161q
                s2.b r1 = androidx.compose.ui.viewinterop.AndroidViewHolder.d(r10)
                r10 = r2
                long r2 = r6.f6162r
                x3.y$a r11 = x3.y.INSTANCE
                long r4 = r11.a()
                r6.f6159o = r10
                java.lang.Object r11 = r1.a(r2, r4, r6)
                if (r11 != r0) goto L5c
            L5b:
                return r0
            L5c:
                x3.y r11 = (x3.y) r11
                r11.getPackedValue()
            L61:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.viewinterop.AndroidViewHolder.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1", f = "AndroidViewHolder.android.kt", i = {}, l = {628}, m = "invokeSuspend", n = {}, s = {})
    static final class m extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f6163o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f6165q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(long j6, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f6165q = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidViewHolder.this.new m(this.f6165q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f6163o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                s2.b bVar = AndroidViewHolder.this.dispatcher;
                long j6 = this.f6165q;
                this.f6163o = 1;
                if (bVar.c(j6, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class n extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final n f6166l = new n();

        n() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m39invoke() {
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m39invoke();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class o extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final o f6167l = new o();

        o() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m40invoke() {
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m40invoke();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class p extends Lambda implements Function0<Unit> {
        p() {
            super(0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public /* bridge */ /* synthetic */ Object invoke() throws KotlinNothingValueException {
            m41invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m41invoke() throws KotlinNothingValueException {
            AndroidViewHolder.this.getLayoutNode().O0();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class q extends Lambda implements Function0<Unit> {
        q() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m42invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m42invoke() {
            if (AndroidViewHolder.this.hasUpdateBlock && AndroidViewHolder.this.isAttachedToWindow()) {
                ViewParent parent = AndroidViewHolder.this.getView().getParent();
                AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
                if (parent == androidViewHolder) {
                    androidViewHolder.getSnapshotObserver().i(AndroidViewHolder.this, AndroidViewHolder.C, AndroidViewHolder.this.getUpdate());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class r extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final r f6170l = new r();

        r() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m43invoke() {
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m43invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public AndroidViewHolder(@NotNull Context context, @Nullable y yVar, int i6, @NotNull s2.b bVar, @NotNull View view, @NotNull r1 r1Var) throws KotlinNothingValueException {
        super(context);
        this.compositeKeyHash = i6;
        this.dispatcher = bVar;
        this.view = view;
        this.owner = r1Var;
        if (yVar != null) {
            u3.i(this, yVar);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        r0.J0(this, new a());
        r0.A0(this, this);
        this.update = r.f6170l;
        this.reset = o.f6167l;
        this.release = n.f6166l;
        androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
        this.modifier = companion;
        this.density = x3.f.b(1.0f, 0.0f, 2, null);
        this.position = new int[2];
        this.size = x3.r.INSTANCE.a();
        this.runUpdate = new q();
        this.runInvalidate = new p();
        this.location = new int[2];
        this.lastWidthMeasureSpec = androidx.customview.widget.a.INVALID_ID;
        this.lastHeightMeasureSpec = androidx.customview.widget.a.INVALID_ID;
        this.nestedScrollingParentHelper = new c0(this);
        j0 j0Var = new j0(false, 0, 3, null);
        j0Var.Q1(this);
        androidx.compose.ui.e eVarA = androidx.compose.ui.layout.o.a(androidx.compose.ui.draw.b.b(l0.a(u.e(androidx.compose.ui.input.nestedscroll.a.a(companion, androidx.compose.ui.viewinterop.n.f6199a, bVar), true, i.f6153l), this), new j(j0Var, this)), new k(j0Var));
        j0Var.f(i6);
        j0Var.i(this.modifier.then(eVarA));
        this.onModifierChanged = new d(j0Var, eVarA);
        j0Var.a(this.density);
        this.onDensityChanged = new e(j0Var);
        j0Var.W1(new f(j0Var));
        j0Var.X1(new g());
        j0Var.k(new h(j0Var));
        this.layoutNode = j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final t1 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            w2.a.b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return this.owner.getSnapshotObserver();
    }

    private final m4.e t(m4.e eVar, int i6, int i7, int i8, int i9) {
        int i10 = eVar.f18721a - i6;
        if (i10 < 0) {
            i10 = 0;
        }
        int i11 = eVar.f18722b - i7;
        if (i11 < 0) {
            i11 = 0;
        }
        int i12 = eVar.f18723c - i8;
        if (i12 < 0) {
            i12 = 0;
        }
        int i13 = eVar.f18724d - i9;
        return m4.e.c(i10, i11, i12, i13 >= 0 ? i13 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g1.a u(g1.a bounds) {
        f1 f1VarX = this.layoutNode.X();
        if (f1VarX.t()) {
            long jD = x3.o.d(s.e(f1VarX));
            int i6 = x3.n.i(jD);
            if (i6 < 0) {
                i6 = 0;
            }
            int iJ = x3.n.j(jD);
            int i7 = iJ < 0 ? 0 : iJ;
            long jA = s.d(f1VarX).a();
            int i8 = (int) (jA >> 32);
            int i9 = (int) (jA & 4294967295L);
            long jA2 = f1VarX.a();
            long jD2 = x3.o.d(f1VarX.R(h2.e.e((4294967295L & ((long) Float.floatToRawIntBits((int) (jA2 & 4294967295L)))) | (((long) Float.floatToRawIntBits((int) (jA2 >> 32))) << 32))));
            int i10 = i8 - x3.n.i(jD2);
            if (i10 < 0) {
                i10 = 0;
            }
            int iJ2 = i9 - x3.n.j(jD2);
            int i11 = iJ2 >= 0 ? iJ2 : 0;
            if (i6 != 0 || i7 != 0 || i10 != 0 || i11 != 0) {
                int i12 = i6;
                int i13 = i10;
                return new g1.a(t(bounds.a(), i12, i7, i13, i11), t(bounds.b(), i12, i7, i13, i11));
            }
        }
        return bounds;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l1 v(l1 insets) {
        if (insets.o()) {
            f1 f1VarX = this.layoutNode.X();
            if (f1VarX.t()) {
                long jD = x3.o.d(s.e(f1VarX));
                int i6 = x3.n.i(jD);
                if (i6 < 0) {
                    i6 = 0;
                }
                int iJ = x3.n.j(jD);
                if (iJ < 0) {
                    iJ = 0;
                }
                long jA = s.d(f1VarX).a();
                int i7 = (int) (jA >> 32);
                int i8 = (int) (jA & 4294967295L);
                long jA2 = f1VarX.a();
                long jD2 = x3.o.d(f1VarX.R(h2.e.e((4294967295L & ((long) Float.floatToRawIntBits((int) (jA2 & 4294967295L)))) | (((long) Float.floatToRawIntBits((int) (jA2 >> 32))) << 32))));
                int i9 = i7 - x3.n.i(jD2);
                if (i9 < 0) {
                    i9 = 0;
                }
                int iJ2 = i8 - x3.n.j(jD2);
                int i10 = iJ2 >= 0 ? iJ2 : 0;
                if (i6 != 0 || iJ != 0 || i9 != 0 || i10 != 0) {
                    return insets.q(i6, iJ, i9, i10);
                }
            }
        }
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(Function0 function0) {
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int y(int min, int max, int preferred) {
        if (preferred >= 0 || min == max) {
            return View.MeasureSpec.makeMeasureSpec(RangesKt.coerceIn(preferred, min, max), 1073741824);
        }
        if (preferred != -2 || max == Integer.MAX_VALUE) {
            return (preferred != -1 || max == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(max, androidx.customview.widget.a.INVALID_ID);
    }

    @Override // androidx.core.view.d0
    @NotNull
    public l1 a(@NotNull View v5, @NotNull l1 insets) {
        this.insets = new l1(insets);
        return v(insets);
    }

    @Override // p008n1.i
    public void b() {
        this.release.invoke();
    }

    @Override // p008n1.i
    public void g() {
        this.reset.invoke();
        removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean gatherTransparentRegion(@Nullable Region region) {
        if (region == null) {
            return true;
        }
        getLocationInWindow(this.location);
        int[] iArr = this.location;
        int i6 = iArr[0];
        region.op(i6, iArr[1], i6 + getWidth(), this.location[1] + getHeight(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    @NotNull
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    @NotNull
    public final x3.d getDensity() {
        return this.density;
    }

    @Nullable
    /* JADX INFO: renamed from: getInteropView, reason: from getter */
    public final View getView() {
        return this.view;
    }

    @NotNull
    public final j0 getLayoutNode() {
        return this.layoutNode;
    }

    @Override // android.view.View
    @Nullable
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    @Nullable
    public final e0 getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    @NotNull
    public final androidx.compose.ui.e getModifier() {
        return this.modifier;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.nestedScrollingParentHelper.a();
    }

    @Nullable
    public final Function1<x3.d, Unit> getOnDensityChanged$ui_release() {
        return this.onDensityChanged;
    }

    @Nullable
    public final Function1<androidx.compose.ui.e, Unit> getOnModifierChanged$ui_release() {
        return this.onModifierChanged;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.onRequestDisallowInterceptTouchEvent;
    }

    @NotNull
    public final Function0<Unit> getRelease() {
        return this.release;
    }

    @NotNull
    public final Function0<Unit> getReset() {
        return this.reset;
    }

    @Nullable
    public final n9.j getSavedStateRegistryOwner() {
        return this.savedStateRegistryOwner;
    }

    @NotNull
    public final Function0<Unit> getUpdate() {
        return this.update;
    }

    @NotNull
    public final View getView() {
        return this.view;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // android.view.ViewGroup, android.view.ViewParent
    @Nullable
    public ViewParent invalidateChildInParent(@Nullable int[] location, @Nullable Rect dirty) throws KotlinNothingValueException {
        super.invalidateChildInParent(location, dirty);
        w();
        return null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.view.isNestedScrollingEnabled();
    }

    @Override // p008n1.i
    public void o() {
        if (this.view.getParent() != this) {
            addView(this.view);
        } else {
            this.reset.invoke();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.runUpdate.invoke();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(@NotNull View child, @NotNull View target) throws KotlinNothingValueException {
        super.onDescendantInvalidated(child, target);
        w();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l6, int t5, int r6, int b6) {
        this.view.layout(0, 0, r6 - l6, b6 - t5);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getSize(heightMeasureSpec));
            return;
        }
        if (this.view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        this.view.measure(widthMeasureSpec, heightMeasureSpec);
        setMeasuredDimension(this.view.getMeasuredWidth(), this.view.getMeasuredHeight());
        this.lastWidthMeasureSpec = widthMeasureSpec;
        this.lastHeightMeasureSpec = heightMeasureSpec;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NotNull View target, float velocityX, float velocityY, boolean consumed) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.i.d(this.dispatcher.e(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new l(consumed, this, z.a(androidx.compose.ui.viewinterop.n.h(velocityX), androidx.compose.ui.viewinterop.n.h(velocityY)), null), 3, (Object) null);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NotNull View target, float velocityX, float velocityY) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.i.d(this.dispatcher.e(), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new m(z.a(androidx.compose.ui.viewinterop.n.h(velocityX), androidx.compose.ui.viewinterop.n.h(velocityY)), null), 3, (Object) null);
        return false;
    }

    @Override // androidx.core.view.a0
    public void onNestedPreScroll(@NotNull View target, int dx, int dy, @NotNull int[] consumed, int type) {
        if (isNestedScrollingEnabled()) {
            s2.b bVar = this.dispatcher;
            float fG = androidx.compose.ui.viewinterop.n.g(dx);
            long jD = bVar.d(h2.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.viewinterop.n.g(dy))) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32)), androidx.compose.ui.viewinterop.n.i(type));
            consumed[0] = i2.f(Float.intBitsToFloat((int) (jD >> 32)));
            consumed[1] = i2.f(Float.intBitsToFloat((int) (jD & 4294967295L)));
        }
    }

    @Override // androidx.core.view.b0
    public void onNestedScroll(@NotNull View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type, @NotNull int[] consumed) {
        if (isNestedScrollingEnabled()) {
            s2.b bVar = this.dispatcher;
            float fG = androidx.compose.ui.viewinterop.n.g(dxConsumed);
            long jE = h2.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.viewinterop.n.g(dyConsumed))) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32));
            float fG2 = androidx.compose.ui.viewinterop.n.g(dxUnconsumed);
            long jB = bVar.b(jE, h2.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.viewinterop.n.g(dyUnconsumed))) & 4294967295L) | (Float.floatToRawIntBits(fG2) << 32)), androidx.compose.ui.viewinterop.n.i(type));
            consumed[0] = i2.f(Float.intBitsToFloat((int) (jB >> 32)));
            consumed[1] = i2.f(Float.intBitsToFloat((int) (jB & 4294967295L)));
        }
    }

    @Override // androidx.core.view.a0
    public void onNestedScrollAccepted(@NotNull View child, @NotNull View target, int axes, int type) {
        this.nestedScrollingParentHelper.c(child, target, axes, type);
    }

    @Override // androidx.core.view.a0
    public boolean onStartNestedScroll(@NotNull View child, @NotNull View target, int axes, int type) {
        return ((axes & 2) == 0 && (axes & 1) == 0) ? false : true;
    }

    @Override // androidx.core.view.a0
    public void onStopNestedScroll(@NotNull View target, int type) {
        this.nestedScrollingParentHelper.e(target, type);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
    }

    @Override // z2.s1
    public boolean p0() {
        return isAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        Function1<? super Boolean, Unit> function1 = this.onRequestDisallowInterceptTouchEvent;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(disallowIntercept));
        }
        super.requestDisallowInterceptTouchEvent(disallowIntercept);
    }

    public final void setDensity(@NotNull x3.d dVar) {
        if (dVar != this.density) {
            this.density = dVar;
            Function1<? super x3.d, Unit> function1 = this.onDensityChanged;
            if (function1 != null) {
                function1.invoke(dVar);
            }
        }
    }

    public final void setLifecycleOwner(@Nullable e0 e0Var) {
        if (e0Var != this.lifecycleOwner) {
            this.lifecycleOwner = e0Var;
            y1.b(this, e0Var);
        }
    }

    public final void setModifier(@NotNull androidx.compose.ui.e eVar) {
        if (eVar != this.modifier) {
            this.modifier = eVar;
            Function1<? super androidx.compose.ui.e, Unit> function1 = this.onModifierChanged;
            if (function1 != null) {
                function1.invoke(eVar);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(@Nullable Function1<? super x3.d, Unit> function1) {
        this.onDensityChanged = function1;
    }

    public final void setOnModifierChanged$ui_release(@Nullable Function1<? super androidx.compose.ui.e, Unit> function1) {
        this.onModifierChanged = function1;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onRequestDisallowInterceptTouchEvent = function1;
    }

    protected final void setRelease(@NotNull Function0<Unit> function0) {
        this.release = function0;
    }

    protected final void setReset(@NotNull Function0<Unit> function0) {
        this.reset = function0;
    }

    public final void setSavedStateRegistryOwner(@Nullable n9.j jVar) {
        if (jVar != this.savedStateRegistryOwner) {
            this.savedStateRegistryOwner = jVar;
            n9.n.b(this, jVar);
        }
    }

    protected final void setUpdate(@NotNull Function0<Unit> function0) {
        this.update = function0;
        this.hasUpdateBlock = true;
        this.runUpdate.invoke();
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void w() throws KotlinNothingValueException {
        if (!this.isDrawing) {
            this.layoutNode.O0();
            return;
        }
        View view = this.view;
        final Function0<Unit> function0 = this.runInvalidate;
        view.postOnAnimation(new Runnable() { // from class: androidx.compose.ui.viewinterop.l
            @Override // java.lang.Runnable
            public final void run() {
                AndroidViewHolder.x(function0);
            }
        });
    }

    public final void z() {
        int i6;
        int i7 = this.lastWidthMeasureSpec;
        if (i7 == Integer.MIN_VALUE || (i6 = this.lastHeightMeasureSpec) == Integer.MIN_VALUE) {
            return;
        }
        measure(i7, i6);
    }

    @Override // androidx.core.view.a0
    public void onNestedScroll(@NotNull View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        if (isNestedScrollingEnabled()) {
            s2.b bVar = this.dispatcher;
            float fG = androidx.compose.ui.viewinterop.n.g(dxConsumed);
            long jE = h2.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.viewinterop.n.g(dyConsumed))) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32));
            float fG2 = androidx.compose.ui.viewinterop.n.g(dxUnconsumed);
            bVar.b(jE, h2.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.viewinterop.n.g(dyUnconsumed))) & 4294967295L) | (Float.floatToRawIntBits(fG2) << 32)), androidx.compose.ui.viewinterop.n.i(type));
        }
    }
}
