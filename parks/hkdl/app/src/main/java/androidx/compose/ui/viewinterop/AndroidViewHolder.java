package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.g2;
import androidx.compose.ui.platform.s3;
import androidx.core.view.a0;
import androidx.core.view.b0;
import androidx.core.view.c0;
import androidx.core.view.f1;
import androidx.core.view.k1;
import androidx.core.view.q0;
import androidx.p001lifecycle.e0;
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
import kotlinx.coroutines.r0;
import p004d3.f0;
import p004d3.u;
import p008k1.t;
import q2.l0;
import u2.d0;
import u2.s;
import u3.y;
import u3.z;
import w2.j0;
import w2.r1;
import w2.s1;
import w2.t1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u0000 t2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\u007fB9\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ\u001f\u0010!\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nH\u0014¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u001a¢\u0006\u0004\b#\u0010\u001cJ7\u0010*\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010)\u001a\u00020\nH\u0014¢\u0006\u0004\b*\u0010+J\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020$H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u001aH\u0014¢\u0006\u0004\b2\u0010\u001cJ\u000f\u00103\u001a\u00020\u001aH\u0014¢\u0006\u0004\b3\u0010\u001cJ%\u00109\u001a\u0004\u0018\u0001082\b\u00105\u001a\u0004\u0018\u0001042\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u000eH\u0016¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u001a¢\u0006\u0004\b?\u0010\u001cJ\u0017\u0010A\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\nH\u0014¢\u0006\u0004\bA\u0010BJ\u0019\u0010E\u001a\u00020$2\b\u0010D\u001a\u0004\u0018\u00010CH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020$H\u0016¢\u0006\u0004\bG\u0010HJ/\u0010K\u001a\u00020$2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\n2\u0006\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\nH\u0016¢\u0006\u0004\bM\u0010NJ/\u0010O\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\n2\u0006\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\bO\u0010PJ\u001f\u0010Q\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\bQ\u0010RJG\u0010X\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020\n2\u0006\u0010T\u001a\u00020\n2\u0006\u0010U\u001a\u00020\n2\u0006\u0010V\u001a\u00020\n2\u0006\u0010J\u001a\u00020\n2\u0006\u0010W\u001a\u000204H\u0016¢\u0006\u0004\bX\u0010YJ?\u0010Z\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020\n2\u0006\u0010T\u001a\u00020\n2\u0006\u0010U\u001a\u00020\n2\u0006\u0010V\u001a\u00020\n2\u0006\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\bZ\u0010[J7\u0010&\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010\\\u001a\u00020\n2\u0006\u0010]\u001a\u00020\n2\u0006\u0010W\u001a\u0002042\u0006\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010^J/\u0010b\u001a\u00020$2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010`\u001a\u00020_2\u0006\u0010a\u001a\u00020_2\u0006\u0010W\u001a\u00020$H\u0016¢\u0006\u0004\bb\u0010cJ'\u0010d\u001a\u00020$2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010`\u001a\u00020_2\u0006\u0010a\u001a\u00020_H\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020$H\u0016¢\u0006\u0004\bf\u0010HJ\u001f\u0010)\u001a\u00020h2\u0006\u0010g\u001a\u00020\u000e2\u0006\u0010i\u001a\u00020hH\u0016¢\u0006\u0004\b)\u0010jJ'\u0010n\u001a\u00020\n2\u0006\u0010k\u001a\u00020\n2\u0006\u0010l\u001a\u00020\n2\u0006\u0010m\u001a\u00020\nH\u0002¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020h2\u0006\u0010i\u001a\u00020hH\u0002¢\u0006\u0004\bp\u0010qJ\u0017\u0010t\u001a\u00020r2\u0006\u0010s\u001a\u00020rH\u0002¢\u0006\u0004\bt\u0010uJ3\u0010{\u001a\u00020v*\u00020v2\u0006\u0010w\u001a\u00020\n2\u0006\u0010x\u001a\u00020\n2\u0006\u0010y\u001a\u00020\n2\u0006\u0010z\u001a\u00020\nH\u0002¢\u0006\u0004\b{\u0010|R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010}R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010~R\u0019\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\u000e\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0005\b\u0081\u0001\u0010\u0016R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R@\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0084\u00012\u000e\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0084\u00018\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u008e\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010\u008d\u0001R@\u0010\u0092\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0084\u00012\u000e\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0084\u00018\u0006@DX\u0086\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0087\u0001\u001a\u0006\b\u0090\u0001\u0010\u0089\u0001\"\u0006\b\u0091\u0001\u0010\u008b\u0001R?\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0084\u00012\u000e\u0010\u0085\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0084\u00018\u0006@DX\u0086\u000e¢\u0006\u0017\n\u0005\bO\u0010\u0087\u0001\u001a\u0006\b\u0093\u0001\u0010\u0089\u0001\"\u0006\b\u0094\u0001\u0010\u008b\u0001R3\u0010\u009c\u0001\u001a\u00030\u0096\u00012\b\u0010\u0085\u0001\u001a\u00030\u0096\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\bQ\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R8\u0010£\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u0096\u0001\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u009d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bZ\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R4\u0010«\u0001\u001a\u00030¤\u00012\b\u0010\u0085\u0001\u001a\u00030¤\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R8\u0010®\u0001\u001a\u0012\u0012\u0005\u0012\u00030¤\u0001\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u009d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b&\u0010\u009e\u0001\u001a\u0006\b¬\u0001\u0010 \u0001\"\u0006\b\u00ad\u0001\u0010¢\u0001R8\u0010¶\u0001\u001a\u0005\u0018\u00010¯\u00012\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010¯\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R7\u0010½\u0001\u001a\u0005\u0018\u00010·\u00012\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010·\u00018\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b\u001b\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R\u0016\u0010¿\u0001\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bX\u0010¾\u0001R\u0019\u0010Â\u0001\u001a\u00030À\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bK\u0010Á\u0001R\u001a\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001d\u0010Å\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0084\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b(\u0010\u0087\u0001R\u001e\u0010Ç\u0001\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010\u0087\u0001R7\u0010Ê\u0001\u001a\u0011\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u009d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b'\u0010\u009e\u0001\u001a\u0006\bÈ\u0001\u0010 \u0001\"\u0006\bÉ\u0001\u0010¢\u0001R\u0016\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010¾\u0001R\u0017\u0010Ì\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010}R\u0018\u0010Î\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÍ\u0001\u0010}R\u0018\u0010Ò\u0001\u001a\u00030Ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u0019\u0010Ô\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010\u008d\u0001R\u001c\u0010Ù\u0001\u001a\u00030Õ\u00018\u0006¢\u0006\u000f\n\u0005\b{\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R\u0016\u0010Û\u0001\u001a\u00020$8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÚ\u0001\u0010HR\u0018\u0010ß\u0001\u001a\u00030Ü\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÝ\u0001\u0010Þ\u0001¨\u0006à\u0001"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroid/view/ViewGroup;", "Landroidx/core/view/a0;", "Lk1/h;", "Lw2/s1;", "Landroidx/core/view/c0;", "Landroid/content/Context;", "context", "Lk1/t;", "parentContext", "", "compositeKeyHash", "Lp2/b;", "dispatcher", "Landroid/view/View;", "view", "Lw2/r1;", "owner", "<init>", "(Landroid/content/Context;Lk1/t;ILp2/b;Landroid/view/View;Lw2/r1;)V", "Landroidx/compose/ui/viewinterop/InteropView;", "getInteropView", "()Landroid/view/View;", "", "getAccessibilityClassName", "()Ljava/lang/CharSequence;", "", "n", "()V", "f", "a", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "F", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/view/ViewGroup$LayoutParams;", "getLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "disallowIntercept", "requestDisallowInterceptTouchEvent", "(Z)V", "onAttachedToWindow", "onDetachedFromWindow", "", "location", "Landroid/graphics/Rect;", "dirty", "Landroid/view/ViewParent;", "invalidateChildInParent", "([ILandroid/graphics/Rect;)Landroid/view/ViewParent;", "child", "target", "onDescendantInvalidated", "(Landroid/view/View;Landroid/view/View;)V", "C", "visibility", "onWindowVisibilityChanged", "(I)V", "Landroid/graphics/Region;", "region", "gatherTransparentRegion", "(Landroid/graphics/Region;)Z", "shouldDelayChildPressedState", "()Z", "axes", "type", "p", "(Landroid/view/View;Landroid/view/View;II)Z", "getNestedScrollAxes", "()I", "h", "(Landroid/view/View;Landroid/view/View;II)V", "i", "(Landroid/view/View;I)V", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "consumed", "o", "(Landroid/view/View;IIIII[I)V", "j", "(Landroid/view/View;IIIII)V", "dx", "dy", "(Landroid/view/View;II[II)V", "", "velocityX", "velocityY", "onNestedFling", "(Landroid/view/View;FFZ)Z", "onNestedPreFling", "(Landroid/view/View;FF)Z", "isNestedScrollingEnabled", "v", "Landroidx/core/view/k1;", "insets", "(Landroid/view/View;Landroidx/core/view/k1;)Landroidx/core/view/k1;", "min", "max", "preferred", "E", "(III)I", "B", "(Landroidx/core/view/k1;)Landroidx/core/view/k1;", "Landroidx/core/view/f1$a;", "bounds", "A", "(Landroidx/core/view/f1$a;)Landroidx/core/view/f1$a;", "Li4/e;", "left", "top", "right", "bottom", "z", "(Li4/e;IIII)Li4/e;", "I", "Lp2/b;", "c", "Landroid/view/View;", "getView", "d", "Lw2/r1;", "Lkotlin/Function0;", "value", "e", "Lkotlin/jvm/functions/Function0;", "getUpdate", "()Lkotlin/jvm/functions/Function0;", "setUpdate", "(Lkotlin/jvm/functions/Function0;)V", "update", "Z", "hasUpdateBlock", "g", "getReset", "setReset", "reset", "getRelease", "setRelease", "release", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "modifier", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getOnModifierChanged$ui_release", "()Lkotlin/jvm/functions/Function1;", "setOnModifierChanged$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "onModifierChanged", "Lu3/d;", "k", "Lu3/d;", "getDensity", "()Lu3/d;", "setDensity", "(Lu3/d;)V", "density", "getOnDensityChanged$ui_release", "setOnDensityChanged$ui_release", "onDensityChanged", "Landroidx/lifecycle/e0;", "m", "Landroidx/lifecycle/e0;", "getLifecycleOwner", "()Landroidx/lifecycle/e0;", "setLifecycleOwner", "(Landroidx/lifecycle/e0;)V", "lifecycleOwner", "Lg9/j;", "Lg9/j;", "getSavedStateRegistryOwner", "()Lg9/j;", "setSavedStateRegistryOwner", "(Lg9/j;)V", "savedStateRegistryOwner", "[I", "position", "Lu3/r;", "J", "size", "q", "Landroidx/core/view/k1;", "runUpdate", "s", "runInvalidate", "getOnRequestDisallowInterceptTouchEvent$ui_release", "setOnRequestDisallowInterceptTouchEvent$ui_release", "onRequestDisallowInterceptTouchEvent", "u", "lastWidthMeasureSpec", "w", "lastHeightMeasureSpec", "Landroidx/core/view/b0;", "x", "Landroidx/core/view/b0;", "nestedScrollingParentHelper", "y", "isDrawing", "Lw2/j0;", "Lw2/j0;", "getLayoutNode", "()Lw2/j0;", "layoutNode", "q0", "isValidOwnerScope", "Lw2/t1;", "getSnapshotObserver", "()Lw2/t1;", "snapshotObserver", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidViewHolder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,715:1\n655#1,6:753\n661#1,2:760\n663#1:768\n664#1:779\n665#1,7:784\n655#1,6:791\n661#1,2:798\n663#1:806\n664#1:817\n665#1,7:822\n1#2:716\n57#3,4:717\n30#4:721\n30#4:725\n30#4:735\n30#4:739\n30#4:743\n30#4:780\n30#4:818\n30#4:843\n53#5,3:722\n53#5,3:726\n60#5:730\n70#5:733\n53#5,3:736\n53#5,3:740\n53#5,3:744\n60#5:748\n70#5:751\n85#5:764\n90#5:767\n53#5,3:781\n85#5:802\n90#5:805\n53#5,3:819\n85#5:833\n90#5:836\n85#5:839\n90#5:842\n53#5,3:844\n65#6:729\n69#6:732\n65#6:747\n69#6:750\n22#7:731\n22#7:734\n22#7:749\n22#7:752\n105#8:759\n105#8:797\n105#8:829\n105#8:830\n105#8:847\n105#8:848\n105#8:849\n105#8:850\n105#8:851\n105#8:852\n61#9:762\n54#9:763\n63#9:765\n59#9:766\n54#9,10:769\n61#9:800\n54#9:801\n63#9:803\n59#9:804\n54#9,10:807\n61#9:831\n54#9:832\n63#9:834\n59#9:835\n61#9:837\n54#9:838\n63#9:840\n59#9:841\n*S KotlinDebug\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder\n*L\n646#1:753,6\n646#1:760,2\n646#1:768\n646#1:779\n646#1:784,7\n650#1:791,6\n650#1:798,2\n650#1:806\n650#1:817\n650#1:822,7\n198#1:717,4\n572#1:721\n573#1:725\n590#1:735\n591#1:739\n600#1:743\n646#1:780\n650#1:818\n664#1:843\n572#1:722,3\n573#1:726,3\n576#1:730\n577#1:733\n590#1:736,3\n591#1:740,3\n600#1:744,3\n603#1:748\n604#1:751\n646#1:764\n646#1:767\n646#1:781,3\n650#1:802\n650#1:805\n650#1:819,3\n662#1:833\n662#1:836\n663#1:839\n663#1:842\n664#1:844,3\n576#1:729\n577#1:732\n603#1:747\n604#1:750\n576#1:731\n577#1:734\n603#1:749\n604#1:752\n646#1:759\n650#1:797\n660#1:829\n661#1:830\n665#1:847\n666#1:848\n677#1:849\n678#1:850\n679#1:851\n680#1:852\n646#1:762\n646#1:763\n646#1:765\n646#1:766\n646#1:769,10\n650#1:800\n650#1:801\n650#1:803\n650#1:804\n650#1:807,10\n662#1:831\n662#1:832\n662#1:834\n662#1:835\n663#1:837\n663#1:838\n663#1:840\n663#1:841\n*E\n"})
public class AndroidViewHolder extends ViewGroup implements a0, p008k1.h, s1, c0 {
    public static final int B = 8;
    private static final Function1<AndroidViewHolder, Unit> C = b.f6088a;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int compositeKeyHash;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p2.b dispatcher;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final View view;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final r1 owner;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Function0<Unit> update;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean hasUpdateBlock;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Function0<Unit> reset;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Function0<Unit> release;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Modifier modifier;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private Function1<? super Modifier, Unit> onModifierChanged;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private u3.d density;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private Function1<? super u3.d, Unit> onDensityChanged;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private e0 lifecycleOwner;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private g9.j savedStateRegistryOwner;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int[] position;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long size;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private k1 insets;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Function0<Unit> runUpdate;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final Function0<Unit> runInvalidate;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private Function1<? super Boolean, Unit> onRequestDisallowInterceptTouchEvent;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final int[] location;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int lastWidthMeasureSpec;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int lastHeightMeasureSpec;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final b0 nestedScrollingParentHelper;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean isDrawing;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final j0 layoutNode;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/ui/viewinterop/AndroidViewHolder$a", "Landroidx/core/view/f1$b;", "Landroidx/core/view/f1;", "animation", "Landroidx/core/view/f1$a;", "bounds", "f", "(Landroidx/core/view/f1;Landroidx/core/view/f1$a;)Landroidx/core/view/f1$a;", "Landroidx/core/view/k1;", "insets", "", "runningAnimations", "e", "(Landroidx/core/view/k1;Ljava/util/List;)Landroidx/core/view/k1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends f1.b {
        a() {
            super(1);
        }

        @Override // androidx.core.view.f1.b
        public k1 e(k1 insets, List<f1> runningAnimations) {
            return AndroidViewHolder.this.B(insets);
        }

        @Override // androidx.core.view.f1.b
        public f1.a f(f1 animation, f1.a bounds) {
            return AndroidViewHolder.this.A(bounds);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "it", "", "b", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<AndroidViewHolder, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f6088a = new b();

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
            handler.post(new Runnable() { // from class: androidx.compose.ui.viewinterop.b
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

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/Modifier;", "it", "", "a", "(Landroidx/compose/ui/Modifier;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function1<Modifier, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j0 f6089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Modifier f6090b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(j0 j0Var, Modifier modifier) {
            super(1);
            this.f6089a = j0Var;
            this.f6090b = modifier;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final void a(Modifier modifier) throws KotlinNothingValueException {
            this.f6089a.h(modifier.then(this.f6090b));
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws KotlinNothingValueException {
            a((Modifier) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu3/d;", "it", "", "a", "(Lu3/d;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function1<u3.d, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j0 f6091a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(j0 j0Var) {
            super(1);
            this.f6091a = j0Var;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final void a(u3.d dVar) throws KotlinNothingValueException {
            this.f6091a.d(dVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws KotlinNothingValueException {
            a((u3.d) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lw2/r1;", "owner", "", "a", "(Lw2/r1;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function1<r1, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0 f6093b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(j0 j0Var) {
            super(1);
            this.f6093b = j0Var;
        }

        public final void a(r1 r1Var) {
            AndroidComposeView androidComposeView = r1Var instanceof AndroidComposeView ? (AndroidComposeView) r1Var : null;
            if (androidComposeView != null) {
                androidComposeView.n0(AndroidViewHolder.this, this.f6093b);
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

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lw2/r1;", "owner", "", "a", "(Lw2/r1;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends Lambda implements Function1<r1, Unit> {
        g() {
            super(1);
        }

        public final void a(r1 r1Var) {
            if (y1.h.isViewFocusFixEnabled && AndroidViewHolder.this.hasFocus()) {
                r1Var.getFocusOwner().w(true);
            }
            AndroidComposeView androidComposeView = r1Var instanceof AndroidComposeView ? (AndroidComposeView) r1Var : null;
            if (androidComposeView != null) {
                androidComposeView.S0(AndroidViewHolder.this);
            }
            AndroidViewHolder.this.removeAllViewsInLayout();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((r1) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J)\u0010\u000f\u001a\u00020\u000e*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0015\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J)\u0010\u0016\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0002*\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0014¨\u0006\u0018"}, d2 = {"androidx/compose/ui/viewinterop/AndroidViewHolder$h", "Lu2/d0;", "", "height", "d", "(I)I", "width", "a", "Landroidx/compose/ui/layout/m;", "", "Lu2/c0;", "measurables", "Lu3/b;", "constraints", "Lu2/e0;", "e", "(Landroidx/compose/ui/layout/m;Ljava/util/List;J)Lu2/e0;", "Lu2/o;", "Lu2/n;", "c", "(Lu2/o;Ljava/util/List;I)I", "f", "j", "b", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class h implements d0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0 f6096b;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends Lambda implements Function1<v.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f6097a = new a();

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

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AndroidViewHolder f6098a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j0 f6099b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(AndroidViewHolder androidViewHolder, j0 j0Var) {
                super(1);
                this.f6098a = androidViewHolder;
                this.f6099b = j0Var;
            }

            public final void a(v.a aVar) {
                c.f(this.f6098a, this.f6099b);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((v.a) obj);
                return Unit.INSTANCE;
            }
        }

        h(j0 j0Var) {
            this.f6096b = j0Var;
        }

        private final int a(int width) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            ViewGroup.LayoutParams layoutParams = androidViewHolder.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams);
            androidViewHolder.measure(androidViewHolder.E(0, width, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
            return AndroidViewHolder.this.getMeasuredHeight();
        }

        private final int d(int height) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            AndroidViewHolder androidViewHolder2 = AndroidViewHolder.this;
            ViewGroup.LayoutParams layoutParams = androidViewHolder2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams);
            androidViewHolder.measure(iMakeMeasureSpec, androidViewHolder2.E(0, height, layoutParams.height));
            return AndroidViewHolder.this.getMeasuredWidth();
        }

        @Override // u2.d0
        public int b(u2.o oVar, List<? extends u2.n> list, int i6) {
            return a(i6);
        }

        @Override // u2.d0
        public int c(u2.o oVar, List<? extends u2.n> list, int i6) {
            return d(i6);
        }

        @Override // u2.d0
        public u2.e0 e(androidx.compose.ui.layout.m mVar, List<? extends u2.c0> list, long j6) {
            if (AndroidViewHolder.this.getChildCount() == 0) {
                return androidx.compose.ui.layout.m.q1(mVar, u3.b.n(j6), u3.b.m(j6), null, a.f6097a, 4, null);
            }
            if (u3.b.n(j6) != 0) {
                AndroidViewHolder.this.getChildAt(0).setMinimumWidth(u3.b.n(j6));
            }
            if (u3.b.m(j6) != 0) {
                AndroidViewHolder.this.getChildAt(0).setMinimumHeight(u3.b.m(j6));
            }
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            int iN = u3.b.n(j6);
            int iL = u3.b.l(j6);
            ViewGroup.LayoutParams layoutParams = AndroidViewHolder.this.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams);
            int iE = androidViewHolder.E(iN, iL, layoutParams.width);
            AndroidViewHolder androidViewHolder2 = AndroidViewHolder.this;
            int iM = u3.b.m(j6);
            int iK = u3.b.k(j6);
            ViewGroup.LayoutParams layoutParams2 = AndroidViewHolder.this.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2);
            androidViewHolder.measure(iE, androidViewHolder2.E(iM, iK, layoutParams2.height));
            return androidx.compose.ui.layout.m.q1(mVar, AndroidViewHolder.this.getMeasuredWidth(), AndroidViewHolder.this.getMeasuredHeight(), null, new b(AndroidViewHolder.this, this.f6096b), 4, null);
        }

        @Override // u2.d0
        public int f(u2.o oVar, List<? extends u2.n> list, int i6) {
            return d(i6);
        }

        @Override // u2.d0
        public int j(u2.o oVar, List<? extends u2.n> list, int i6) {
            return a(i6);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ld3/f0;", "", "invoke", "(Ld3/f0;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class i extends Lambda implements Function1<f0, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f6100a = new i();

        i() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((f0) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(f0 f0Var) {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg2/f;", "", "a", "(Lg2/f;)V"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidViewHolder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder$layoutNode$1$coreModifier$2\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,715:1\n233#2:716\n*S KotlinDebug\n*F\n+ 1 AndroidViewHolder.android.kt\nandroidx/compose/ui/viewinterop/AndroidViewHolder$layoutNode$1$coreModifier$2\n*L\n377#1:716\n*E\n"})
    static final class j extends Lambda implements Function1<g2.f, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0 f6102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AndroidViewHolder f6103c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(j0 j0Var, AndroidViewHolder androidViewHolder) {
            super(1);
            this.f6102b = j0Var;
            this.f6103c = androidViewHolder;
        }

        public final void a(g2.f fVar) {
            AndroidViewHolder androidViewHolder = AndroidViewHolder.this;
            j0 j0Var = this.f6102b;
            AndroidViewHolder androidViewHolder2 = this.f6103c;
            androidx.compose.ui.graphics.c0 c0VarE = fVar.getDrawContext().e();
            if (androidViewHolder.getView().getVisibility() != 8) {
                androidViewHolder.isDrawing = true;
                r1 owner = j0Var.getOwner();
                AndroidComposeView androidComposeView = owner instanceof AndroidComposeView ? (AndroidComposeView) owner : null;
                if (androidComposeView != null) {
                    androidComposeView.w0(androidViewHolder2, androidx.compose.ui.graphics.c.d(c0VarE));
                }
                androidViewHolder.isDrawing = false;
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((g2.f) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu2/r;", "it", "", "a", "(Lu2/r;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends Lambda implements Function1<u2.r, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0 f6105b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(j0 j0Var) {
            super(1);
            this.f6105b = j0Var;
        }

        public final void a(u2.r rVar) {
            WindowInsets windowInsetsD;
            c.f(AndroidViewHolder.this, this.f6105b);
            AndroidViewHolder.this.owner.e(AndroidViewHolder.this);
            int i6 = AndroidViewHolder.this.position[0];
            int i7 = AndroidViewHolder.this.position[1];
            AndroidViewHolder.this.getView().getLocationOnScreen(AndroidViewHolder.this.position);
            long j6 = AndroidViewHolder.this.size;
            AndroidViewHolder.this.size = rVar.a();
            k1 k1Var = AndroidViewHolder.this.insets;
            if (k1Var != null) {
                if ((i6 == AndroidViewHolder.this.position[0] && i7 == AndroidViewHolder.this.position[1] && u3.r.e(j6, AndroidViewHolder.this.size)) || (windowInsetsD = AndroidViewHolder.this.B(k1Var).D()) == null) {
                    return;
                }
                AndroidViewHolder.this.getView().dispatchApplyWindowInsets(windowInsetsD);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((u2.r) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1", f = "AndroidViewHolder.android.kt", i = {}, l = {617, 619}, m = "invokeSuspend", n = {}, s = {})
    static final class l extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f6106j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f6107k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ AndroidViewHolder f6108l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f6109m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(boolean z6, AndroidViewHolder androidViewHolder, long j6, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f6107k = z6;
            this.f6108l = androidViewHolder;
            this.f6109m = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.f6107k, this.f6108l, this.f6109m, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
        
            if (r11 == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
        
            if (r11 == r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f6106j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f6107k) {
                    p2.b bVar = this.f6108l.dispatcher;
                    long j6 = this.f6109m;
                    long jA = y.INSTANCE.a();
                    this.f6106j = 2;
                    obj = bVar.a(j6, jA, this);
                } else {
                    p2.b bVar2 = this.f6108l.dispatcher;
                    long jA2 = y.INSTANCE.a();
                    long j7 = this.f6109m;
                    this.f6106j = 1;
                    obj = bVar2.a(jA2, j7, this);
                }
                return coroutine_suspended;
            }
            if (i6 == 1) {
                ResultKt.throwOnFailure(obj);
                ((y) obj).getPackedValue();
            } else {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((y) obj).getPackedValue();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1", f = "AndroidViewHolder.android.kt", i = {}, l = {628}, m = "invokeSuspend", n = {}, s = {})
    static final class m extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f6110j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f6112l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(long j6, Continuation<? super m> continuation) {
            super(2, continuation);
            this.f6112l = j6;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidViewHolder.this.new m(this.f6112l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f6110j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p2.b bVar = AndroidViewHolder.this.dispatcher;
                long j6 = this.f6112l;
                this.f6110j = 1;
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final n f6113a = new n();

        n() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m35invoke() {
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m35invoke();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class o extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final o f6114a = new o();

        o() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m36invoke() {
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m36invoke();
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
            m37invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m37invoke() throws KotlinNothingValueException {
            AndroidViewHolder.this.getLayoutNode().O0();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class q extends Lambda implements Function0<Unit> {
        q() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m38invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m38invoke() {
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r f6117a = new r();

        r() {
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public AndroidViewHolder(Context context, t tVar, int i6, p2.b bVar, View view, r1 r1Var) throws KotlinNothingValueException {
        super(context);
        this.compositeKeyHash = i6;
        this.dispatcher = bVar;
        this.view = view;
        this.owner = r1Var;
        if (tVar != null) {
            s3.i(this, tVar);
        }
        setSaveFromParentEnabled(false);
        addView(view);
        q0.G0(this, new a());
        q0.y0(this, this);
        this.update = r.f6117a;
        this.reset = o.f6114a;
        this.release = n.f6113a;
        Modifier.Companion companion = Modifier.INSTANCE;
        this.modifier = companion;
        this.density = u3.f.b(1.0f, 0.0f, 2, null);
        this.position = new int[2];
        this.size = u3.r.INSTANCE.a();
        this.runUpdate = new q();
        this.runInvalidate = new p();
        this.location = new int[2];
        this.lastWidthMeasureSpec = Integer.MIN_VALUE;
        this.lastHeightMeasureSpec = Integer.MIN_VALUE;
        this.nestedScrollingParentHelper = new b0(this);
        j0 j0Var = new j0(false, 0, 3, null);
        j0Var.Q1(this);
        Modifier modifierA = androidx.compose.ui.layout.o.a(androidx.compose.ui.draw.b.b(l0.a(u.e(androidx.compose.ui.input.nestedscroll.a.a(companion, c.f6126a, bVar), true, i.f6100a), this), new j(j0Var, this)), new k(j0Var));
        j0Var.e(i6);
        j0Var.h(this.modifier.then(modifierA));
        this.onModifierChanged = new d(j0Var, modifierA);
        j0Var.d(this.density);
        this.onDensityChanged = new e(j0Var);
        j0Var.W1(new f(j0Var));
        j0Var.X1(new g());
        j0Var.k(new h(j0Var));
        this.layoutNode = j0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f1.a A(f1.a bounds) {
        w2.f1 f1VarX = this.layoutNode.X();
        if (f1VarX.t()) {
            long jD = u3.o.d(s.e(f1VarX));
            int i6 = u3.n.i(jD);
            if (i6 < 0) {
                i6 = 0;
            }
            int iJ = u3.n.j(jD);
            int i7 = iJ < 0 ? 0 : iJ;
            long jA = s.d(f1VarX).a();
            int i8 = (int) (jA >> 32);
            int i9 = (int) (jA & 4294967295L);
            long jA2 = f1VarX.a();
            long jD2 = u3.o.d(f1VarX.O(e2.e.e((4294967295L & ((long) Float.floatToRawIntBits((int) (jA2 & 4294967295L)))) | (((long) Float.floatToRawIntBits((int) (jA2 >> 32))) << 32))));
            int i10 = i8 - u3.n.i(jD2);
            if (i10 < 0) {
                i10 = 0;
            }
            int iJ2 = i9 - u3.n.j(jD2);
            int i11 = iJ2 >= 0 ? iJ2 : 0;
            if (i6 != 0 || i7 != 0 || i10 != 0 || i11 != 0) {
                int i12 = i6;
                int i13 = i10;
                return new f1.a(z(bounds.a(), i12, i7, i13, i11), z(bounds.b(), i12, i7, i13, i11));
            }
        }
        return bounds;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k1 B(k1 insets) {
        if (insets.n()) {
            w2.f1 f1VarX = this.layoutNode.X();
            if (f1VarX.t()) {
                long jD = u3.o.d(s.e(f1VarX));
                int i6 = u3.n.i(jD);
                if (i6 < 0) {
                    i6 = 0;
                }
                int iJ = u3.n.j(jD);
                if (iJ < 0) {
                    iJ = 0;
                }
                long jA = s.d(f1VarX).a();
                int i7 = (int) (jA >> 32);
                int i8 = (int) (jA & 4294967295L);
                long jA2 = f1VarX.a();
                long jD2 = u3.o.d(f1VarX.O(e2.e.e((4294967295L & ((long) Float.floatToRawIntBits((int) (jA2 & 4294967295L)))) | (((long) Float.floatToRawIntBits((int) (jA2 >> 32))) << 32))));
                int i9 = i7 - u3.n.i(jD2);
                if (i9 < 0) {
                    i9 = 0;
                }
                int iJ2 = i8 - u3.n.j(jD2);
                int i10 = iJ2 >= 0 ? iJ2 : 0;
                if (i6 != 0 || iJ != 0 || i9 != 0 || i10 != 0) {
                    return insets.p(i6, iJ, i9, i10);
                }
            }
        }
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(Function0 function0) {
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int E(int min, int max, int preferred) {
        if (preferred >= 0 || min == max) {
            return View.MeasureSpec.makeMeasureSpec(RangesKt.coerceIn(preferred, min, max), 1073741824);
        }
        if (preferred != -2 || max == Integer.MAX_VALUE) {
            return (preferred != -1 || max == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final t1 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            t2.a.b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return this.owner.getSnapshotObserver();
    }

    private final i4.e z(i4.e eVar, int i6, int i7, int i8, int i9) {
        int i10 = eVar.f17353a - i6;
        if (i10 < 0) {
            i10 = 0;
        }
        int i11 = eVar.f17354b - i7;
        if (i11 < 0) {
            i11 = 0;
        }
        int i12 = eVar.f17355c - i8;
        if (i12 < 0) {
            i12 = 0;
        }
        int i13 = eVar.f17356d - i9;
        return i4.e.c(i10, i11, i12, i13 >= 0 ? i13 : 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void C() throws KotlinNothingValueException {
        if (!this.isDrawing) {
            this.layoutNode.O0();
            return;
        }
        View view = this.view;
        final Function0<Unit> function0 = this.runInvalidate;
        view.postOnAnimation(new Runnable() { // from class: androidx.compose.ui.viewinterop.a
            @Override // java.lang.Runnable
            public final void run() {
                AndroidViewHolder.D(function0);
            }
        });
    }

    public final void F() {
        int i6;
        int i7 = this.lastWidthMeasureSpec;
        if (i7 == Integer.MIN_VALUE || (i6 = this.lastHeightMeasureSpec) == Integer.MIN_VALUE) {
            return;
        }
        measure(i7, i6);
    }

    @Override // p008k1.h
    public void a() {
        this.release.invoke();
    }

    @Override // androidx.core.view.c0
    public k1 b(View v6, k1 insets) {
        this.insets = new k1(insets);
        return B(insets);
    }

    @Override // p008k1.h
    public void f() {
        this.reset.invoke();
        removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean gatherTransparentRegion(Region region) {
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
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final u3.d getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: getInteropView, reason: from getter */
    public final View getView() {
        return this.view;
    }

    public final j0 getLayoutNode() {
        return this.layoutNode;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final e0 getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.nestedScrollingParentHelper.a();
    }

    public final Function1<u3.d, Unit> getOnDensityChanged$ui_release() {
        return this.onDensityChanged;
    }

    public final Function1<Modifier, Unit> getOnModifierChanged$ui_release() {
        return this.onModifierChanged;
    }

    public final Function1<Boolean, Unit> getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.onRequestDisallowInterceptTouchEvent;
    }

    public final Function0<Unit> getRelease() {
        return this.release;
    }

    public final Function0<Unit> getReset() {
        return this.reset;
    }

    public final g9.j getSavedStateRegistryOwner() {
        return this.savedStateRegistryOwner;
    }

    public final Function0<Unit> getUpdate() {
        return this.update;
    }

    public final View getView() {
        return this.view;
    }

    @Override // androidx.core.view.z
    public void h(View child, View target, int axes, int type) {
        this.nestedScrollingParentHelper.c(child, target, axes, type);
    }

    @Override // androidx.core.view.z
    public void i(View target, int type) {
        this.nestedScrollingParentHelper.e(target, type);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] location, Rect dirty) throws KotlinNothingValueException {
        super.invalidateChildInParent(location, dirty);
        C();
        return null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.view.isNestedScrollingEnabled();
    }

    @Override // androidx.core.view.z
    public void j(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type) {
        if (isNestedScrollingEnabled()) {
            p2.b bVar = this.dispatcher;
            float fG = c.g(dxConsumed);
            long jE = e2.e.e((((long) Float.floatToRawIntBits(c.g(dyConsumed))) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32));
            float fG2 = c.g(dxUnconsumed);
            bVar.b(jE, e2.e.e((((long) Float.floatToRawIntBits(c.g(dyUnconsumed))) & 4294967295L) | (Float.floatToRawIntBits(fG2) << 32)), c.i(type));
        }
    }

    @Override // androidx.core.view.z
    public void l(View target, int dx, int dy, int[] consumed, int type) {
        if (isNestedScrollingEnabled()) {
            p2.b bVar = this.dispatcher;
            float fG = c.g(dx);
            long jD = bVar.d(e2.e.e((((long) Float.floatToRawIntBits(c.g(dy))) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32)), c.i(type));
            consumed[0] = g2.b(Float.intBitsToFloat((int) (jD >> 32)));
            consumed[1] = g2.b(Float.intBitsToFloat((int) (jD & 4294967295L)));
        }
    }

    @Override // p008k1.h
    public void n() {
        if (this.view.getParent() != this) {
            addView(this.view);
        } else {
            this.reset.invoke();
        }
    }

    @Override // androidx.core.view.a0
    public void o(View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type, int[] consumed) {
        if (isNestedScrollingEnabled()) {
            p2.b bVar = this.dispatcher;
            float fG = c.g(dxConsumed);
            long jE = e2.e.e((((long) Float.floatToRawIntBits(c.g(dyConsumed))) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32));
            float fG2 = c.g(dxUnconsumed);
            long jB = bVar.b(jE, e2.e.e((((long) Float.floatToRawIntBits(c.g(dyUnconsumed))) & 4294967295L) | (Float.floatToRawIntBits(fG2) << 32)), c.i(type));
            consumed[0] = g2.b(Float.intBitsToFloat((int) (jB >> 32)));
            consumed[1] = g2.b(Float.intBitsToFloat((int) (jB & 4294967295L)));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.runUpdate.invoke();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View child, View target) throws KotlinNothingValueException {
        super.onDescendantInvalidated(child, target);
        C();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l6, int t6, int r6, int b7) {
        this.view.layout(0, 0, r6 - l6, b7 - t6);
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
    public boolean onNestedFling(View target, float velocityX, float velocityY, boolean consumed) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.i.d(this.dispatcher.e(), (CoroutineContext) null, (r0) null, new l(consumed, this, z.a(c.h(velocityX), c.h(velocityY)), null), 3, (Object) null);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View target, float velocityX, float velocityY) {
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        kotlinx.coroutines.i.d(this.dispatcher.e(), (CoroutineContext) null, (r0) null, new m(z.a(c.h(velocityX), c.h(velocityY)), null), 3, (Object) null);
        return false;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
    }

    @Override // androidx.core.view.z
    public boolean p(View child, View target, int axes, int type) {
        return ((axes & 2) == 0 && (axes & 1) == 0) ? false : true;
    }

    @Override // w2.s1
    public boolean q0() {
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

    public final void setDensity(u3.d dVar) {
        if (dVar != this.density) {
            this.density = dVar;
            Function1<? super u3.d, Unit> function1 = this.onDensityChanged;
            if (function1 != null) {
                function1.invoke(dVar);
            }
        }
    }

    public final void setLifecycleOwner(e0 e0Var) {
        if (e0Var != this.lifecycleOwner) {
            this.lifecycleOwner = e0Var;
            androidx.p001lifecycle.View.b(this, e0Var);
        }
    }

    public final void setModifier(Modifier modifier) {
        if (modifier != this.modifier) {
            this.modifier = modifier;
            Function1<? super Modifier, Unit> function1 = this.onModifierChanged;
            if (function1 != null) {
                function1.invoke(modifier);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(Function1<? super u3.d, Unit> function1) {
        this.onDensityChanged = function1;
    }

    public final void setOnModifierChanged$ui_release(Function1<? super Modifier, Unit> function1) {
        this.onModifierChanged = function1;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(Function1<? super Boolean, Unit> function1) {
        this.onRequestDisallowInterceptTouchEvent = function1;
    }

    protected final void setRelease(Function0<Unit> function0) {
        this.release = function0;
    }

    protected final void setReset(Function0<Unit> function0) {
        this.reset = function0;
    }

    public final void setSavedStateRegistryOwner(g9.j jVar) {
        if (jVar != this.savedStateRegistryOwner) {
            this.savedStateRegistryOwner = jVar;
            g9.n.b(this, jVar);
        }
    }

    protected final void setUpdate(Function0<Unit> function0) {
        this.update = function0;
        this.hasUpdateBlock = true;
        this.runUpdate.invoke();
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }
}
