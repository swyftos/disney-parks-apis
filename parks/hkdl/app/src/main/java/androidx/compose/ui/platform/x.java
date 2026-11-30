package androidx.compose.ui.platform;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import g3.TextLayoutResult;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p004d3.AccessibilityAction;
import p004d3.CustomAccessibilityAction;
import p004d3.ProgressBarRangeInfo;
import p004d3.ScrollAxisRange;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 \u0091\u00012\u00020\u0001:\nÅ\u0001Ï\u0001É\u0001µ\u0001¼\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\u000f\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010!\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u0004\u0018\u00010&*\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b)\u0010$J\u0017\u0010*\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010+J=\u00102\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010/H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\t2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u0002042\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000bH\u0003¢\u0006\u0004\b8\u00109J?\u0010?\u001a\u0002042\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010:\u001a\u0004\u0018\u00010\u000b2\b\u0010;\u001a\u0004\u0018\u00010\u000b2\b\u0010<\u001a\u0004\u0018\u00010\u000b2\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\bA\u0010+J)\u0010E\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020\u000b2\b\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bE\u0010FJ1\u0010H\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010G\u001a\u0002002\b\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bH\u0010IJ#\u0010N\u001a\u0004\u0018\u00010M2\b\u0010J\u001a\u0004\u0018\u00010\u001e2\u0006\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bN\u0010OJ\u001b\u0010R\u001a\u00020Q*\u00020P2\u0006\u0010\u0019\u001a\u00020\u001eH\u0002¢\u0006\u0004\bR\u0010SJ\u0015\u0010T\u001a\u0004\u0018\u00010\u001a*\u00020QH\u0002¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\u0004\u0018\u00010V*\u00020QH\u0002¢\u0006\u0004\bW\u0010XJ\u0015\u0010Z\u001a\u0004\u0018\u00010Y*\u00020QH\u0002¢\u0006\u0004\bZ\u0010[J\u0013\u0010\\\u001a\u00020\u001a*\u00020KH\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b^\u0010_J/\u0010b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010`*\u00020=2\b\u0010>\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010a\u001a\u00020\u000bH\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010f\u001a\u00020 2\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020 2\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bh\u0010gJ\u001f\u0010k\u001a\u00020 2\u0006\u0010e\u001a\u00020d2\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020 H\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020 H\u0002¢\u0006\u0004\bo\u0010nJ\u001d\u0010q\u001a\u00020 2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\bq\u0010rJ%\u0010v\u001a\u00020\t2\u0006\u0010s\u001a\u00020\u000b2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020t0/H\u0002¢\u0006\u0004\bv\u0010wJ\u0017\u0010y\u001a\u00020 2\u0006\u0010x\u001a\u00020tH\u0002¢\u0006\u0004\by\u0010zJ)\u0010}\u001a\u00020 2\u0006\u0010{\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000b2\b\u0010|\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b}\u0010~J$\u0010\u0082\u0001\u001a\u00020 2\u0006\u0010\u007f\u001a\u00020\u001e2\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001a\u0010\u0084\u0001\u001a\u00020\u000b2\u0006\u0010s\u001a\u00020\u000bH\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J5\u0010\u0089\u0001\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001e2\u0007\u0010\u0086\u0001\u001a\u00020\u000b2\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\tH\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0019\u0010\u008b\u0001\u001a\u00020 2\u0006\u0010{\u001a\u00020\u000bH\u0002¢\u0006\u0005\b\u008b\u0001\u0010_J5\u0010\u008f\u0001\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001e2\u0007\u0010\u008c\u0001\u001a\u00020\u000b2\u0007\u0010\u008d\u0001\u001a\u00020\u000b2\u0007\u0010\u008e\u0001\u001a\u00020\tH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001a\u0010\u0091\u0001\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001eH\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001a\u0010\u0093\u0001\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001eH\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0092\u0001J\u001a\u0010\u0094\u0001\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001eH\u0002¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J(\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0096\u00012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001e2\u0007\u0010\u0086\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001e\u0010\u0099\u0001\u001a\u0004\u0018\u0001002\b\u0010\u0019\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0019\u0010\u009c\u0001\u001a\u0004\u0018\u00010%*\u00030\u009b\u0001H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J*\u0010\u009e\u0001\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001b\u0010¡\u0001\u001a\u00020\t2\u0007\u00105\u001a\u00030 \u0001H\u0000¢\u0006\u0006\b¡\u0001\u0010¢\u0001J&\u0010¦\u0001\u001a\u00020\u000b2\b\u0010¤\u0001\u001a\u00030£\u00012\b\u0010¥\u0001\u001a\u00030£\u0001H\u0001¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001d\u0010«\u0001\u001a\u00030ª\u00012\b\u0010©\u0001\u001a\u00030¨\u0001H\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0011\u0010\u00ad\u0001\u001a\u00020 H\u0000¢\u0006\u0005\b\u00ad\u0001\u0010nJ\u0013\u0010®\u0001\u001a\u00020 H\u0080@¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u0019\u0010°\u0001\u001a\u00020 2\u0006\u0010e\u001a\u00020dH\u0000¢\u0006\u0005\b°\u0001\u0010gR\u001b\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001R.\u0010º\u0001\u001a\u00020\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\u001d\n\u0005\bµ\u0001\u0010\u0015\u0012\u0005\b¹\u0001\u0010n\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0005\b¸\u0001\u0010_R=\u0010Ã\u0001\u001a\u000f\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\t0»\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\b¼\u0001\u0010½\u0001\u0012\u0005\bÂ\u0001\u0010n\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Ç\u0001\u001a\u00030Ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R1\u0010Í\u0001\u001a\u00020\t2\u0007\u0010È\u0001\u001a\u00020\t8\u0000@@X\u0080\u000e¢\u0006\u0017\n\u0006\bÉ\u0001\u0010¦\u0001\u001a\u0005\bÊ\u0001\u0010\u0012\"\u0006\bË\u0001\u0010Ì\u0001R)\u0010Ô\u0001\u001a\u00030Î\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bÏ\u0001\u0010R\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R\u0018\u0010Ø\u0001\u001a\u00030Õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0018\u0010Ü\u0001\u001a\u00030Ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001RE\u0010â\u0001\u001a.\u0012\u000f\u0012\r ß\u0001*\u0005\u0018\u00010Þ\u00010Þ\u0001 ß\u0001*\u0015\u0012\u000f\u0012\r ß\u0001*\u0005\u0018\u00010Þ\u00010Þ\u0001\u0018\u00010/0Ý\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R+\u0010é\u0001\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bã\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0006\bç\u0001\u0010è\u0001R\u0018\u0010í\u0001\u001a\u00030ê\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R\u001e\u0010ñ\u0001\u001a\u00070î\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ð\u0001R\u0018\u0010ó\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bò\u0001\u0010\u0015R\u0018\u0010õ\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bô\u0001\u0010\u0015R\u001b\u0010ø\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u001b\u0010ú\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010÷\u0001R\u0019\u0010ü\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010¦\u0001R\u001f\u0010\u0081\u0002\u001a\n\u0012\u0005\u0012\u00030þ\u00010ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0080\u0002R\u001f\u0010\u0083\u0002\u001a\n\u0012\u0005\u0012\u00030þ\u00010ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0080\u0002R'\u0010\u0087\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020=0\u0084\u00020\u0084\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0086\u0002R'\u0010\u008a\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020=0\u0088\u00020\u0084\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u0086\u0002R\u0018\u0010\u008c\u0002\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0002\u0010\u0015R\u001b\u0010\u008f\u0002\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R\u001e\u0010\u0092\u0002\u001a\t\u0012\u0004\u0012\u00020d0\u0090\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010\u0091\u0002R\u001e\u0010\u0095\u0002\u001a\t\u0012\u0004\u0012\u00020 0\u0093\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010\u0094\u0002R\u0019\u0010\u0097\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0002\u0010¦\u0001R\u001b\u0010\u009a\u0002\u001a\u0005\u0018\u00010\u0098\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bH\u0010\u0099\u0002R%\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068B@\u0002X\u0082\u000e¢\u0006\u000f\n\u0005\b\u001b\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0019\u0010\u009f\u0002\u001a\u00020i8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010\u009e\u0002R*\u0010¦\u0002\u001a\u00030 \u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010¡\u0002\u001a\u0006\b¢\u0002\u0010£\u0002\"\u0006\b¤\u0002\u0010¥\u0002R(\u0010¨\u0002\u001a\u00030 \u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\u000f\u0010¡\u0002\u001a\u0005\b`\u0010£\u0002\"\u0006\b§\u0002\u0010¥\u0002R\u001e\u0010¬\u0002\u001a\u0002008\u0000X\u0080D¢\u0006\u000f\n\u0005\bm\u0010©\u0002\u001a\u0006\bª\u0002\u0010«\u0002R\u001e\u0010®\u0002\u001a\u0002008\u0000X\u0080D¢\u0006\u000f\n\u0005\bA\u0010©\u0002\u001a\u0006\b\u00ad\u0002\u0010«\u0002R\u0017\u0010±\u0002\u001a\u00030¯\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b8\u0010°\u0002R \u0010²\u0002\u001a\n\u0012\u0005\u0012\u00030\u0080\u00010ý\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0015\u0010\u0080\u0002R\u0019\u0010´\u0002\u001a\u00030\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bR\u0010³\u0002R\u0018\u0010µ\u0002\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b?\u0010¦\u0001R\u0018\u0010¶\u0002\u001a\u00030 \u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¡\u0002R\u0017\u0010¹\u0002\u001a\u00030·\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010¸\u0002R\u001e\u0010»\u0002\u001a\t\u0012\u0004\u0012\u00020t0Ý\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0002\u0010á\u0001R$\u0010¼\u0002\u001a\u000f\u0012\u0004\u0012\u00020t\u0012\u0004\u0012\u00020 0»\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010½\u0001R\u0016\u0010¾\u0002\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b½\u0002\u0010\u0012R\u0016\u0010À\u0002\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b¿\u0002\u0010\u0012¨\u0006Á\u0002"}, d2 = {"Landroidx/compose/ui/platform/x;", "Landroidx/core/view/a;", "Landroidx/compose/ui/platform/AndroidComposeView;", "view", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "Landroidx/collection/r;", "Ld3/x;", "currentSemanticsNodes", "", "vertical", "", "direction", "Le2/e;", "position", "E", "(Landroidx/collection/r;ZIJ)Z", "d0", "()Z", "virtualViewId", "Lu4/j;", "I", "(I)Lu4/j;", "M", "()Lu4/j;", "node", "Landroid/graphics/Rect;", "B", "(Ld3/x;)Landroid/graphics/Rect;", "info", "Ld3/v;", "semanticsNode", "", "l0", "(ILu4/j;Ld3/v;)V", "D0", "(Ld3/v;Lu4/j;)V", "Lg3/e;", "Landroid/text/SpannableString;", "L0", "(Lg3/e;)Landroid/text/SpannableString;", "F0", "a0", "(I)Z", "p0", "eventType", "contentChangeType", "", "", "contentDescription", "v0", "(IILjava/lang/Integer;Ljava/util/List;)Z", "Landroid/view/accessibility/AccessibilityEvent;", "event", "u0", "(Landroid/view/accessibility/AccessibilityEvent;)Z", "H", "(II)Landroid/view/accessibility/AccessibilityEvent;", "fromIndex", "toIndex", "itemCount", "", "text", "K", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;", "G", "action", "Landroid/os/Bundle;", "arguments", "i0", "(IILandroid/os/Bundle;)Z", "extraDataKey", "A", "(ILu4/j;Ljava/lang/String;Landroid/os/Bundle;)V", "textNode", "Le2/g;", "bounds", "Landroid/graphics/RectF;", "K0", "(Ld3/v;Le2/g;)Landroid/graphics/RectF;", "Landroidx/compose/ui/graphics/x1;", "Landroidx/compose/ui/graphics/g1;", "J", "(Landroidx/compose/ui/graphics/x1;Ld3/v;)Landroidx/compose/ui/graphics/g1;", "G0", "(Landroidx/compose/ui/graphics/g1;)Landroid/graphics/Rect;", "", "I0", "(Landroidx/compose/ui/graphics/g1;)[F", "Landroid/graphics/Region;", "J0", "(Landroidx/compose/ui/graphics/g1;)Landroid/graphics/Region;", "H0", "(Le2/g;)Landroid/graphics/Rect;", "P0", "(I)V", "T", "size", "O0", "(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;", "Lw2/j0;", "layoutNode", "f0", "(Lw2/j0;)V", "B0", "Landroidx/collection/k0;", "subtreeChangedSemanticsNodesIds", "A0", "(Lw2/j0;Landroidx/collection/k0;)V", "F", "()V", "Q0", "newSemanticsNodes", "z0", "(Landroidx/collection/r;)V", "id", "Landroidx/compose/ui/platform/p2;", "oldScrollObservationScopes", "o0", "(ILjava/util/List;)Z", "scrollObservationScope", "q0", "(Landroidx/compose/ui/platform/p2;)V", "semanticsNodeId", "title", "x0", "(IILjava/lang/String;)V", "newNode", "Landroidx/compose/ui/platform/q2;", "oldNode", "t0", "(Ld3/v;Landroidx/compose/ui/platform/q2;)V", "s0", "(I)I", "granularity", "forward", "extendSelection", "N0", "(Ld3/v;IZZ)Z", "y0", "start", "end", "traversalMode", "C0", "(Ld3/v;IIZ)Z", "P", "(Ld3/v;)I", "O", "b0", "(Ld3/v;)Z", "Landroidx/compose/ui/platform/f;", "W", "(Ld3/v;I)Landroidx/compose/ui/platform/f;", "V", "(Ld3/v;)Ljava/lang/String;", "Ld3/o;", "X", "(Ld3/o;)Lg3/e;", "D", "(ZIJ)Z", "Landroid/view/MotionEvent;", "L", "(Landroid/view/MotionEvent;)Z", "", "x", "y", "Z", "(FF)I", "Landroid/view/View;", "host", "Lu4/k;", "getAccessibilityNodeProvider", "(Landroid/view/View;)Lu4/k;", "h0", "C", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g0", "a", "Landroidx/compose/ui/platform/AndroidComposeView;", "Y", "()Landroidx/compose/ui/platform/AndroidComposeView;", "b", "getHoveredVirtualViewId$ui_release", "()I", "setHoveredVirtualViewId$ui_release", "getHoveredVirtualViewId$ui_release$annotations", "hoveredVirtualViewId", "Lkotlin/Function1;", "c", "Lkotlin/jvm/functions/Function1;", "getOnSendAccessibilityEvent$ui_release", "()Lkotlin/jvm/functions/Function1;", "setOnSendAccessibilityEvent$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "getOnSendAccessibilityEvent$ui_release$annotations", "onSendAccessibilityEvent", "Landroid/view/accessibility/AccessibilityManager;", "d", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "value", "e", "getAccessibilityForceEnabledForTesting$ui_release", "setAccessibilityForceEnabledForTesting$ui_release", "(Z)V", "accessibilityForceEnabledForTesting", "", "f", "getSendRecurringAccessibilityEventsIntervalMillis$ui_release", "()J", "E0", "(J)V", "SendRecurringAccessibilityEventsIntervalMillis", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "g", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "enabledStateListener", "Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;", "h", "Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;", "touchExplorationStateListener", "", "Landroid/accessibilityservice/AccessibilityServiceInfo;", "kotlin.jvm.PlatformType", "i", "Ljava/util/List;", "enabledServices", "j", "Ljava/lang/Boolean;", "getRequestFromAccessibilityToolForTesting$ui_release", "()Ljava/lang/Boolean;", "setRequestFromAccessibilityToolForTesting$ui_release", "(Ljava/lang/Boolean;)V", "requestFromAccessibilityToolForTesting", "Landroid/os/Handler;", "k", "Landroid/os/Handler;", "handler", "Landroidx/compose/ui/platform/x$e;", "l", "Landroidx/compose/ui/platform/x$e;", "nodeProvider", "m", "accessibilityFocusedVirtualViewId", "n", "focusedVirtualViewId", "o", "Lu4/j;", "currentlyAccessibilityFocusedANI", "p", "currentlyFocusedANI", "q", "sendingFocusAffectingEvent", "Landroidx/collection/j0;", "Ld3/l;", "r", "Landroidx/collection/j0;", "pendingHorizontalScrollEvents", "s", "pendingVerticalScrollEvents", "Landroidx/collection/m1;", "t", "Landroidx/collection/m1;", "actionIdToLabel", "Landroidx/collection/p0;", "u", "labelToActionId", "v", "accessibilityCursorPosition", "w", "Ljava/lang/Integer;", "previousTraversedNode", "Landroidx/collection/b;", "Landroidx/collection/b;", "subtreeChangedLayoutNodes", "Lkn0/g;", "Lkn0/g;", "boundsUpdateChannel", "z", "currentSemanticsNodesInvalidated", "Landroidx/compose/ui/platform/x$f;", "Landroidx/compose/ui/platform/x$f;", "pendingTextTraversedEvent", "Landroidx/collection/r;", "Q", "()Landroidx/collection/r;", "Landroidx/collection/k0;", "paneDisplayed", "Landroidx/collection/h0;", "Landroidx/collection/h0;", "U", "()Landroidx/collection/h0;", "setIdToBeforeMap$ui_release", "(Landroidx/collection/h0;)V", "idToBeforeMap", "setIdToAfterMap$ui_release", "idToAfterMap", "Ljava/lang/String;", "S", "()Ljava/lang/String;", "ExtraDataTestTraversalBeforeVal", "R", "ExtraDataTestTraversalAfterVal", "Lo3/v;", "Lo3/v;", "urlSpanCache", "previousSemanticsNodes", "Landroidx/compose/ui/platform/q2;", "previousSemanticsRoot", "checkingForSemanticsChanges", "drawingOrder", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "semanticsChangeChecker", "N", "scrollObservationScopes", "scheduleScrollEventIfNeededLambda", "e0", "isTouchExplorationEnabled", "c0", "isEnabled", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidComposeViewAccessibilityDelegateCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 10 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 IntList.kt\nandroidx/collection/IntList\n+ 13 IntList.kt\nandroidx/collection/IntListKt\n+ 14 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 15 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 16 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 17 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 18 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 19 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 20 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 21 IntSet.kt\nandroidx/collection/IntSet\n+ 22 ScatterMap.kt\nandroidx/collection/ScatterMap\n*L\n1#1,3354:1\n111#2,2:3355\n65#2:3394\n69#2:3397\n65#2:3400\n69#2:3403\n65#2:3506\n69#2:3509\n65#2:3512\n69#2:3515\n397#3,3:3357\n354#3,6:3360\n364#3,3:3367\n367#3,9:3371\n400#3:3380\n425#3:3409\n382#3,4:3594\n354#3,6:3598\n364#3,3:3605\n367#3,9:3609\n386#3:3618\n390#3,3:3619\n354#3,6:3622\n364#3,3:3629\n367#3,2:3633\n370#3,6:3674\n393#3:3680\n425#3:3684\n425#3:3715\n1399#4:3366\n1270#4:3370\n1399#4:3421\n1270#4:3425\n1399#4:3483\n1270#4:3487\n1399#4:3579\n1270#4:3583\n1399#4:3604\n1270#4:3608\n1399#4:3628\n1270#4:3632\n1399#4:3650\n1270#4:3654\n1399#4:3697\n1270#4:3701\n78#5,5:3381\n78#5,5:3635\n30#6:3386\n30#6:3390\n30#6:3498\n30#6:3502\n30#6:3547\n53#7,3:3387\n53#7,3:3391\n60#7:3395\n70#7:3398\n60#7:3401\n70#7:3404\n60#7:3461\n70#7:3464\n53#7,3:3499\n53#7,3:3503\n60#7:3507\n70#7:3510\n60#7:3513\n70#7:3516\n60#7:3519\n70#7:3522\n60#7:3525\n70#7:3528\n60#7:3531\n70#7:3534\n60#7:3537\n70#7:3540\n53#7,3:3548\n22#8:3396\n22#8:3399\n22#8:3402\n22#8:3405\n22#8:3462\n22#8:3465\n22#8:3508\n22#8:3511\n22#8:3514\n22#8:3517\n22#8:3520\n22#8:3523\n22#8:3526\n22#8:3529\n22#8:3532\n22#8:3535\n22#8:3538\n22#8:3541\n35#9,3:3406\n39#9:3410\n35#9,3:3445\n39#9:3449\n71#9,5:3450\n71#9,5:3455\n35#9,5:3466\n35#9,5:3657\n35#9,5:3662\n35#9,3:3681\n39#9:3685\n35#9,3:3712\n39#9:3716\n231#10,3:3411\n200#10,7:3414\n211#10,3:3422\n214#10,2:3426\n217#10,6:3429\n234#10:3435\n231#10,3:3473\n200#10,7:3476\n211#10,3:3484\n214#10,9:3488\n234#10:3497\n1#11:3428\n65#12:3436\n65#12:3437\n237#12,6:3439\n905#13:3438\n438#14:3448\n57#15:3460\n61#15:3463\n37#16,2:3471\n48#17:3518\n53#17:3521\n48#17:3524\n53#17:3527\n48#17:3530\n53#17:3533\n48#17:3536\n53#17:3539\n36#18,5:3542\n90#19:3551\n90#19:3552\n27#20,5:3553\n27#20,5:3558\n27#20,5:3563\n27#20,5:3717\n27#20,5:3722\n255#21,4:3568\n225#21,7:3572\n236#21,3:3580\n239#21,9:3584\n259#21:3593\n255#21,4:3686\n225#21,7:3690\n236#21,3:3698\n239#21,9:3702\n259#21:3711\n357#22,4:3640\n329#22,6:3644\n339#22,3:3651\n342#22,2:3655\n345#22,6:3667\n361#22:3673\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat\n*L\n436#1:3355,2\n559#1:3394\n560#1:3397\n561#1:3400\n562#1:3403\n1869#1:3506\n1870#1:3509\n1871#1:3512\n1872#1:3515\n445#1:3357,3\n445#1:3360,6\n445#1:3367,3\n445#1:3371,9\n445#1:3380\n622#1:3409\n2267#1:3594,4\n2267#1:3598,6\n2267#1:3605,3\n2267#1:3609,9\n2267#1:3618\n2290#1:3619,3\n2290#1:3622,6\n2290#1:3629,3\n2290#1:3633,2\n2290#1:3674,6\n2290#1:3680\n2758#1:3684\n2777#1:3715\n445#1:3366\n445#1:3370\n888#1:3421\n888#1:3425\n1830#1:3483\n1830#1:3487\n2249#1:3579\n2249#1:3583\n2267#1:3604\n2267#1:3608\n2290#1:3628\n2290#1:3632\n2301#1:3650\n2301#1:3654\n2768#1:3697\n2768#1:3701\n515#1:3381,5\n2295#1:3635,5\n553#1:3386\n555#1:3390\n1863#1:3498\n1865#1:3502\n1976#1:3547\n553#1:3387,3\n555#1:3391,3\n559#1:3395\n560#1:3398\n561#1:3401\n562#1:3404\n1477#1:3461\n1512#1:3464\n1863#1:3499,3\n1865#1:3503,3\n1869#1:3507\n1870#1:3510\n1871#1:3513\n1872#1:3516\n1892#1:3519\n1893#1:3522\n1894#1:3525\n1895#1:3528\n1896#1:3531\n1897#1:3534\n1898#1:3537\n1899#1:3540\n1976#1:3548,3\n559#1:3396\n560#1:3399\n561#1:3402\n562#1:3405\n1477#1:3462\n1512#1:3465\n1869#1:3508\n1870#1:3511\n1871#1:3514\n1872#1:3517\n1892#1:3520\n1893#1:3523\n1894#1:3526\n1895#1:3529\n1896#1:3532\n1897#1:3535\n1898#1:3538\n1899#1:3541\n621#1:3406,3\n621#1:3410\n1054#1:3445,3\n1054#1:3449\n1065#1:3450,5\n1072#1:3455,5\n1712#1:3466,5\n2576#1:3657,5\n2578#1:3662,5\n2757#1:3681,3\n2757#1:3685\n2775#1:3712,3\n2775#1:3716\n888#1:3411,3\n888#1:3414,7\n888#1:3422,3\n888#1:3426,2\n888#1:3429,6\n888#1:3435\n1830#1:3473,3\n1830#1:3476,7\n1830#1:3484,3\n1830#1:3488,9\n1830#1:3497\n1034#1:3436\n1037#1:3437\n1051#1:3439,6\n1050#1:3438\n1055#1:3448\n1477#1:3460\n1512#1:3463\n1774#1:3471,2\n1892#1:3518\n1893#1:3521\n1894#1:3524\n1895#1:3527\n1896#1:3530\n1897#1:3533\n1898#1:3536\n1899#1:3539\n1906#1:3542,5\n1991#1:3551\n2205#1:3552\n2231#1:3553,5\n2240#1:3558,5\n2243#1:3563,5\n2071#1:3717,5\n2072#1:3722,5\n2249#1:3568,4\n2249#1:3572,7\n2249#1:3580,3\n2249#1:3584,9\n2249#1:3593\n2768#1:3686,4\n2768#1:3690,7\n2768#1:3698,3\n2768#1:3702,9\n2768#1:3711\n2301#1:3640,4\n2301#1:3644,6\n2301#1:3651,3\n2301#1:3655,2\n2301#1:3667,6\n2301#1:3673\n*E\n"})
public final class x extends androidx.core.view.a {
    public static final int Q = 8;
    private static final androidx.collection.p R = androidx.collection.q.c(y1.l.f23772a, y1.l.f23773b, y1.l.f23784m, y1.l.f23795x, y1.l.A, y1.l.B, y1.l.C, y1.l.D, y1.l.E, y1.l.F, y1.l.f23774c, y1.l.f23775d, y1.l.f23776e, y1.l.f23777f, y1.l.f23778g, y1.l.f23779h, y1.l.f23780i, y1.l.f23781j, y1.l.f23782k, y1.l.f23783l, y1.l.f23785n, y1.l.f23786o, y1.l.f23787p, y1.l.f23788q, y1.l.f23789r, y1.l.f23790s, y1.l.f23791t, y1.l.f23792u, y1.l.f23793v, y1.l.f23794w, y1.l.f23796y, y1.l.f23797z);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private f pendingTextTraversedEvent;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private androidx.collection.r<p004d3.x> currentSemanticsNodes;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private androidx.collection.k0 paneDisplayed;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private androidx.collection.h0 idToBeforeMap;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private androidx.collection.h0 idToAfterMap;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final String ExtraDataTestTraversalBeforeVal;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final String ExtraDataTestTraversalAfterVal;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final o3.v urlSpanCache;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private androidx.collection.j0<q2> previousSemanticsNodes;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private q2 previousSemanticsRoot;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private boolean checkingForSemanticsChanges;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final androidx.collection.h0 drawingOrder;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final Runnable semanticsChangeChecker;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final List<p2> scrollObservationScopes;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final Function1<p2, Unit> scheduleScrollEventIfNeededLambda;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AndroidComposeView view;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int hoveredVirtualViewId = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Function1<? super AccessibilityEvent, Boolean> onSendAccessibilityEvent = new h();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AccessibilityManager accessibilityManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean accessibilityForceEnabledForTesting;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long SendRecurringAccessibilityEventsIntervalMillis;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final AccessibilityManager.AccessibilityStateChangeListener enabledStateListener;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private List<AccessibilityServiceInfo> enabledServices;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private Boolean requestFromAccessibilityToolForTesting;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private e nodeProvider;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int accessibilityFocusedVirtualViewId;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int focusedVirtualViewId;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private u4.j currentlyAccessibilityFocusedANI;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private u4.j currentlyFocusedANI;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean sendingFocusAffectingEvent;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final androidx.collection.j0<ScrollAxisRange> pendingHorizontalScrollEvents;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final androidx.collection.j0<ScrollAxisRange> pendingVerticalScrollEvents;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private androidx.collection.m1<androidx.collection.m1<CharSequence>> actionIdToLabel;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private androidx.collection.m1<androidx.collection.p0<CharSequence>> labelToActionId;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int accessibilityCursorPosition;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private Integer previousTraversedNode;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final androidx.collection.b<w2.j0> subtreeChangedLayoutNodes;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final kn0.g<Unit> boundsUpdateChannel;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean currentSemanticsNodesInvalidated;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/ui/platform/x$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AccessibilityManager accessibilityManager = x.this.accessibilityManager;
            x xVar = x.this;
            xVar.enabledServices = xVar.accessibilityManager.getEnabledAccessibilityServiceList(-1);
            accessibilityManager.addAccessibilityStateChangeListener(xVar.enabledStateListener);
            accessibilityManager.addTouchExplorationStateChangeListener(xVar.touchExplorationStateListener);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            x.this.handler.removeCallbacks(x.this.semanticsChangeChecker);
            AccessibilityManager accessibilityManager = x.this.accessibilityManager;
            x xVar = x.this;
            accessibilityManager.removeAccessibilityStateChangeListener(xVar.enabledStateListener);
            accessibilityManager.removeTouchExplorationStateChangeListener(xVar.touchExplorationStateListener);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/x$b;", "", "<init>", "()V", "Lu4/j;", "info", "Ld3/v;", "semanticsNode", "", "a", "(Lu4/j;Ld3/v;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f6005a = new b();

        private b() {
        }

        @JvmStatic
        public static final void a(u4.j info, p004d3.v semanticsNode) {
            AccessibilityAction accessibilityAction;
            if (!y.n(semanticsNode) || (accessibilityAction = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), p004d3.n.f11821a.x())) == null) {
                return;
            }
            info.b(new u4.j.a(R.id.accessibilityActionSetProgress, accessibilityAction.getLabel()));
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/x$c;", "", "<init>", "()V", "Lu4/j;", "info", "Ld3/v;", "semanticsNode", "", "a", "(Lu4/j;Ld3/v;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f6006a = new c();

        private c() {
        }

        @JvmStatic
        public static final void a(u4.j info, p004d3.v semanticsNode) {
            p004d3.j jVar = (p004d3.j) p004d3.p.a(semanticsNode.getUnmergedConfig(), p004d3.a0.f11719a.D());
            if (y.n(semanticsNode)) {
                if (jVar == null ? false : p004d3.j.m(jVar.getValue(), p004d3.j.INSTANCE.b())) {
                    return;
                }
                p004d3.o unmergedConfig = semanticsNode.getUnmergedConfig();
                p004d3.n nVar = p004d3.n.f11821a;
                AccessibilityAction accessibilityAction = (AccessibilityAction) p004d3.p.a(unmergedConfig, nVar.r());
                if (accessibilityAction != null) {
                    info.b(new u4.j.a(R.id.accessibilityActionPageUp, accessibilityAction.getLabel()));
                }
                AccessibilityAction accessibilityAction2 = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), nVar.o());
                if (accessibilityAction2 != null) {
                    info.b(new u4.j.a(R.id.accessibilityActionPageDown, accessibilityAction2.getLabel()));
                }
                AccessibilityAction accessibilityAction3 = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), nVar.p());
                if (accessibilityAction3 != null) {
                    info.b(new u4.j.a(R.id.accessibilityActionPageLeft, accessibilityAction3.getLabel()));
                }
                AccessibilityAction accessibilityAction4 = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), nVar.q());
                if (accessibilityAction4 != null) {
                    info.b(new u4.j.a(R.id.accessibilityActionPageRight, accessibilityAction4.getLabel()));
                }
            }
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/platform/x$e;", "Lu4/k;", "<init>", "(Landroidx/compose/ui/platform/x;)V", "", "virtualViewId", "Lu4/j;", "b", "(I)Lu4/j;", "action", "Landroid/os/Bundle;", "arguments", "", "f", "(IILandroid/os/Bundle;)Z", "info", "", "extraDataKey", "", "a", "(ILu4/j;Ljava/lang/String;Landroid/os/Bundle;)V", "focus", "d", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class e extends u4.k {
        public e() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // u4.k
        public void a(int virtualViewId, u4.j info, String extraDataKey, Bundle arguments) throws NoWhenBranchMatchedException {
            x.this.A(virtualViewId, info, extraDataKey, arguments);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // u4.k
        public u4.j b(int virtualViewId) throws NoWhenBranchMatchedException, KotlinNothingValueException {
            u4.j jVarI = x.this.I(virtualViewId);
            x xVar = x.this;
            if (xVar.sendingFocusAffectingEvent) {
                if (virtualViewId == xVar.accessibilityFocusedVirtualViewId) {
                    xVar.currentlyAccessibilityFocusedANI = jVarI;
                }
                if (virtualViewId == xVar.focusedVirtualViewId) {
                    xVar.currentlyFocusedANI = jVarI;
                }
            }
            return jVarI;
        }

        @Override // u4.k
        public u4.j d(int focus) {
            if (focus == 1) {
                if (x.this.focusedVirtualViewId == Integer.MIN_VALUE) {
                    return null;
                }
                return b(x.this.focusedVirtualViewId);
            }
            if (focus == 2) {
                return b(x.this.accessibilityFocusedVirtualViewId);
            }
            throw new IllegalArgumentException("Unknown focus type: " + focus);
        }

        @Override // u4.k
        public boolean f(int virtualViewId, int action, Bundle arguments) {
            return x.this.i0(virtualViewId, action, arguments);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/platform/x$f;", "", "Ld3/v;", "node", "", "action", "granularity", "fromIndex", "toIndex", "", "traverseTime", "<init>", "(Ld3/v;IIIIJ)V", "a", "Ld3/v;", "d", "()Ld3/v;", "b", "I", "()I", "c", "e", "f", "J", "()J", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final p004d3.v node;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int action;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int granularity;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final int fromIndex;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final int toIndex;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final long traverseTime;

        public f(p004d3.v vVar, int i6, int i7, int i8, int i9, long j6) {
            this.node = vVar;
            this.action = i6;
            this.granularity = i7;
            this.fromIndex = i8;
            this.toIndex = i9;
            this.traverseTime = j6;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getFromIndex() {
            return this.fromIndex;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getGranularity() {
            return this.granularity;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final p004d3.v getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getToIndex() {
            return this.toIndex;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final long getTraverseTime() {
            return this.traverseTime;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat", f = "AndroidComposeViewAccessibilityDelegateCompat.android.kt", i = {0, 1}, l = {2096, 2131}, m = "boundsUpdatesEventLoop$ui_release", n = {"subtreeChangedSemanticsNodesIds", "subtreeChangedSemanticsNodesIds"}, s = {"L$0", "L$0"})
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f6014j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f6015k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f6016l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f6018n;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f6016l = obj;
            this.f6018n |= Integer.MIN_VALUE;
            return x.this.C(this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/accessibility/AccessibilityEvent;", "it", "", "a", "(Landroid/view/accessibility/AccessibilityEvent;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class h extends Lambda implements Function1<AccessibilityEvent, Boolean> {
        h() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(AccessibilityEvent accessibilityEvent) {
            return Boolean.valueOf(x.this.getView().getParent().requestSendAccessibilityEvent(x.this.getView(), accessibilityEvent));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class i extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p2 f6020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x f6021b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(p2 p2Var, x xVar) {
            super(0);
            this.f6020a = p2Var;
            this.f6021b = xVar;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m33invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m33invoke() {
            p004d3.v semanticsNode;
            w2.j0 layoutNode;
            ScrollAxisRange horizontalScrollAxisRange = this.f6020a.getHorizontalScrollAxisRange();
            ScrollAxisRange verticalScrollAxisRange = this.f6020a.getVerticalScrollAxisRange();
            Float oldXValue = this.f6020a.getOldXValue();
            Float oldYValue = this.f6020a.getOldYValue();
            float fFloatValue = (horizontalScrollAxisRange == null || oldXValue == null) ? 0.0f : ((Number) horizontalScrollAxisRange.c().invoke()).floatValue() - oldXValue.floatValue();
            float fFloatValue2 = (verticalScrollAxisRange == null || oldYValue == null) ? 0.0f : ((Number) verticalScrollAxisRange.c().invoke()).floatValue() - oldYValue.floatValue();
            if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                int iS0 = this.f6021b.s0(this.f6020a.getSemanticsNodeId());
                p004d3.x xVar = (p004d3.x) this.f6021b.Q().b(this.f6021b.accessibilityFocusedVirtualViewId);
                if (xVar != null) {
                    x xVar2 = this.f6021b;
                    try {
                        u4.j jVar = xVar2.currentlyAccessibilityFocusedANI;
                        if (jVar != null) {
                            jVar.l0(xVar2.B(xVar));
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (IllegalStateException unused) {
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                p004d3.x xVar3 = (p004d3.x) this.f6021b.Q().b(this.f6021b.focusedVirtualViewId);
                if (xVar3 != null) {
                    x xVar4 = this.f6021b;
                    try {
                        u4.j jVar2 = xVar4.currentlyFocusedANI;
                        if (jVar2 != null) {
                            jVar2.l0(xVar4.B(xVar3));
                            Unit unit3 = Unit.INSTANCE;
                        }
                    } catch (IllegalStateException unused2) {
                        Unit unit4 = Unit.INSTANCE;
                    }
                }
                this.f6021b.getView().invalidate();
                p004d3.x xVar5 = (p004d3.x) this.f6021b.Q().b(iS0);
                if (xVar5 != null && (semanticsNode = xVar5.getSemanticsNode()) != null && (layoutNode = semanticsNode.getLayoutNode()) != null) {
                    x xVar6 = this.f6021b;
                    if (horizontalScrollAxisRange != null) {
                        xVar6.pendingHorizontalScrollEvents.r(iS0, horizontalScrollAxisRange);
                    }
                    if (verticalScrollAxisRange != null) {
                        xVar6.pendingVerticalScrollEvents.r(iS0, verticalScrollAxisRange);
                    }
                    xVar6.f0(layoutNode);
                }
            }
            if (horizontalScrollAxisRange != null) {
                this.f6020a.g((Float) horizontalScrollAxisRange.c().invoke());
            }
            if (verticalScrollAxisRange != null) {
                this.f6020a.h((Float) verticalScrollAxisRange.c().invoke());
            }
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/p2;", "it", "", "a", "(Landroidx/compose/ui/platform/p2;)V"}, k = 3, mv = {2, 0, 0})
    static final class j extends Lambda implements Function1<p2, Unit> {
        j() {
            super(1);
        }

        public final void a(p2 p2Var) {
            x.this.q0(p2Var);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((p2) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lw2/j0;", "it", "", "a", "(Lw2/j0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class k extends Lambda implements Function1<w2.j0, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f6023a = new k();

        k() {
            super(1);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(w2.j0 j0Var) throws KotlinNothingValueException {
            p004d3.o oVarB = j0Var.b();
            boolean z6 = false;
            if (oVarB != null && oVarB.getIsMergingSemanticsOfDescendants()) {
                z6 = true;
            }
            return Boolean.valueOf(z6);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lw2/j0;", "it", "", "a", "(Lw2/j0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nAndroidComposeViewAccessibilityDelegateCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$semanticsNode$1\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,3354:1\n90#2:3355\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$semanticsNode$1\n*L\n2206#1:3355\n*E\n"})
    static final class l extends Lambda implements Function1<w2.j0, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f6024a = new l();

        l() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(w2.j0 j0Var) {
            return Boolean.valueOf(j0Var.getNodes().q(w2.h1.a(8)));
        }
    }

    public x(AndroidComposeView androidComposeView) {
        this.view = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.accessibilityManager = accessibilityManager;
        this.SendRecurringAccessibilityEventsIntervalMillis = 100L;
        this.enabledStateListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: androidx.compose.ui.platform.u
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z6) {
                x.N(this.f5959a, z6);
            }
        };
        this.touchExplorationStateListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: androidx.compose.ui.platform.v
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z6) {
                x.M0(this.f5969a, z6);
            }
        };
        this.enabledServices = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.handler = new Handler(Looper.getMainLooper());
        this.nodeProvider = new e();
        this.accessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
        this.focusedVirtualViewId = Integer.MIN_VALUE;
        this.pendingHorizontalScrollEvents = new androidx.collection.j0<>(0, 1, null);
        this.pendingVerticalScrollEvents = new androidx.collection.j0<>(0, 1, null);
        this.actionIdToLabel = new androidx.collection.m1<>(0, 1, null);
        this.labelToActionId = new androidx.collection.m1<>(0, 1, null);
        this.accessibilityCursorPosition = -1;
        this.subtreeChangedLayoutNodes = new androidx.collection.b<>(0, 1, null);
        this.boundsUpdateChannel = kn0.j.b(1, (kn0.a) null, (Function1) null, 6, (Object) null);
        this.currentSemanticsNodesInvalidated = true;
        this.currentSemanticsNodes = androidx.collection.s.b();
        this.paneDisplayed = new androidx.collection.k0(0, 1, null);
        this.idToBeforeMap = new androidx.collection.h0(0, 1, null);
        this.idToAfterMap = new androidx.collection.h0(0, 1, null);
        this.ExtraDataTestTraversalBeforeVal = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.ExtraDataTestTraversalAfterVal = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.urlSpanCache = new o3.v();
        this.previousSemanticsNodes = androidx.collection.s.c();
        this.previousSemanticsRoot = new q2(androidComposeView.getSemanticsOwner().d(), androidx.collection.s.b());
        this.drawingOrder = androidx.collection.n.a();
        androidComposeView.addOnAttachStateChangeListener(new a());
        this.semanticsChangeChecker = new Runnable() { // from class: androidx.compose.ui.platform.w
            @Override // java.lang.Runnable
            public final void run() {
                x.r0(this.f5972a);
            }
        };
        this.scrollObservationScopes = new ArrayList();
        this.scheduleScrollEventIfNeededLambda = new j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void A(int virtualViewId, u4.j info, String extraDataKey, Bundle arguments) throws NoWhenBranchMatchedException {
        p004d3.v semanticsNode;
        Region regionJ0;
        float[] fArrI0;
        Rect rectG0;
        TextLayoutResult textLayoutResultC;
        p004d3.x xVarB = Q().b(virtualViewId);
        if (xVarB == null || (semanticsNode = xVarB.getSemanticsNode()) == null) {
            return;
        }
        String strV = V(semanticsNode);
        if (Intrinsics.areEqual(extraDataKey, this.ExtraDataTestTraversalBeforeVal)) {
            int iE = this.idToBeforeMap.e(virtualViewId, -1);
            if (iE != -1) {
                info.x().putInt(extraDataKey, iE);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(extraDataKey, this.ExtraDataTestTraversalAfterVal)) {
            int iE2 = this.idToAfterMap.e(virtualViewId, -1);
            if (iE2 != -1) {
                info.x().putInt(extraDataKey, iE2);
                return;
            }
            return;
        }
        if (semanticsNode.getUnmergedConfig().f(p004d3.n.f11821a.i()) && arguments != null && Intrinsics.areEqual(extraDataKey, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i6 = arguments.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i7 = arguments.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i7 <= 0 || i6 < 0) {
                return;
            }
            if (i6 < (strV != null ? strV.length() : Integer.MAX_VALUE) && (textLayoutResultC = r2.c(semanticsNode.getUnmergedConfig())) != null) {
                ArrayList arrayList = new ArrayList();
                for (int i8 = 0; i8 < i7; i8++) {
                    int i9 = i6 + i8;
                    if (i9 >= textLayoutResultC.getLayoutInput().getText().length()) {
                        arrayList.add(null);
                    } else {
                        arrayList.add(K0(semanticsNode, textLayoutResultC.d(i9)));
                    }
                }
                info.x().putParcelableArray(extraDataKey, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
            return;
        }
        p004d3.o unmergedConfig = semanticsNode.getUnmergedConfig();
        p004d3.a0 a0Var = p004d3.a0.f11719a;
        if (unmergedConfig.f(a0Var.I()) && arguments != null && Intrinsics.areEqual(extraDataKey, "androidx.compose.ui.semantics.testTag")) {
            String str = (String) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var.I());
            if (str != null) {
                info.x().putCharSequence(extraDataKey, str);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(extraDataKey, "androidx.compose.ui.semantics.id")) {
            info.x().putInt(extraDataKey, semanticsNode.getId());
            return;
        }
        if (Intrinsics.areEqual(extraDataKey, "androidx.compose.ui.semantics.shapeType")) {
            androidx.compose.ui.graphics.x1 x1Var = (androidx.compose.ui.graphics.x1) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var.G());
            if (x1Var != null) {
                androidx.compose.ui.graphics.g1 g1VarJ = J(x1Var, semanticsNode);
                if (g1VarJ instanceof androidx.compose.ui.graphics.g1.b) {
                    info.x().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    info.x().putParcelable("androidx.compose.ui.semantics.shapeRect", G0(g1VarJ));
                    return;
                } else if (g1VarJ instanceof androidx.compose.ui.graphics.g1.c) {
                    info.x().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    info.x().putParcelable("androidx.compose.ui.semantics.shapeRect", G0(g1VarJ));
                    info.x().putFloatArray("androidx.compose.ui.semantics.shapeCorners", I0(g1VarJ));
                    return;
                } else {
                    if (!(g1VarJ instanceof androidx.compose.ui.graphics.g1.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    info.x().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    info.x().putParcelable("androidx.compose.ui.semantics.shapeRegion", J0(g1VarJ));
                    return;
                }
            }
            return;
        }
        if (Intrinsics.areEqual(extraDataKey, "androidx.compose.ui.semantics.shapeRect")) {
            androidx.compose.ui.graphics.x1 x1Var2 = (androidx.compose.ui.graphics.x1) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var.G());
            if (x1Var2 == null || (rectG0 = G0(J(x1Var2, semanticsNode))) == null) {
                return;
            }
            info.x().putParcelable("androidx.compose.ui.semantics.shapeRect", rectG0);
            return;
        }
        if (Intrinsics.areEqual(extraDataKey, "androidx.compose.ui.semantics.shapeCorners")) {
            androidx.compose.ui.graphics.x1 x1Var3 = (androidx.compose.ui.graphics.x1) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var.G());
            if (x1Var3 == null || (fArrI0 = I0(J(x1Var3, semanticsNode))) == null) {
                return;
            }
            info.x().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrI0);
            return;
        }
        if (Intrinsics.areEqual(extraDataKey, "androidx.compose.ui.semantics.shapeRegion")) {
            androidx.compose.ui.graphics.x1 x1Var4 = (androidx.compose.ui.graphics.x1) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var.G());
            if (x1Var4 == null || (regionJ0 = J0(J(x1Var4, semanticsNode))) == null) {
                return;
            }
            info.x().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionJ0);
            return;
        }
        androidx.collection.h1<p004d3.e0<?>> h1VarJ = semanticsNode.getUnmergedConfig().j();
        if (h1VarJ == null) {
            return;
        }
        Object[] objArr = h1VarJ.elements;
        long[] jArr = h1VarJ.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j6 = jArr[i10];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j6) < 128) {
                        p004d3.e0 e0Var = (p004d3.e0) objArr[(i10 << 3) + i12];
                        String accessibilityExtraKey = e0Var.getAccessibilityExtraKey();
                        if (Intrinsics.areEqual(accessibilityExtraKey, extraDataKey)) {
                            Object objA = p004d3.p.a(semanticsNode.getUnmergedConfig(), e0Var);
                            if (objA instanceof Serializable) {
                                info.x().putSerializable(accessibilityExtraKey, (Serializable) objA);
                            } else {
                                if (!(objA instanceof Parcelable)) {
                                    throw new IllegalStateException("Accessibility extra values must be either Serializable or Parcelable.");
                                }
                                info.x().putParcelable(accessibilityExtraKey, (Parcelable) objA);
                            }
                        } else {
                            continue;
                        }
                    }
                    j6 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final void A0(w2.j0 layoutNode, androidx.collection.k0 subtreeChangedSemanticsNodesIds) {
        p004d3.o oVarB;
        w2.j0 j0VarP;
        if (layoutNode.t() && !this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            if (!layoutNode.getNodes().q(w2.h1.a(8))) {
                layoutNode = y.p(layoutNode, l.f6024a);
            }
            if (layoutNode == null || (oVarB = layoutNode.b()) == null) {
                return;
            }
            if (!oVarB.getIsMergingSemanticsOfDescendants() && (j0VarP = y.p(layoutNode, k.f6023a)) != null) {
                layoutNode = j0VarP;
            }
            int semanticsId = layoutNode.getSemanticsId();
            if (subtreeChangedSemanticsNodesIds.g(semanticsId)) {
                w0(this, s0(semanticsId), 2048, 1, null, 8, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect B(p004d3.x node) {
        u3.p adjustedBounds = node.getAdjustedBounds();
        AndroidComposeView androidComposeView = this.view;
        float left = adjustedBounds.getLeft();
        long jX = androidComposeView.x(e2.e.e((((long) Float.floatToRawIntBits(adjustedBounds.getTop())) & 4294967295L) | (Float.floatToRawIntBits(left) << 32)));
        long jX2 = this.view.x(e2.e.e((((long) Float.floatToRawIntBits(adjustedBounds.getRight())) << 32) | (((long) Float.floatToRawIntBits(adjustedBounds.getBottom())) & 4294967295L)));
        int i6 = (int) (jX >> 32);
        int i7 = (int) (jX2 >> 32);
        int i8 = (int) (jX & 4294967295L);
        int i9 = (int) (jX2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7))), (int) Math.floor(Math.min(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9))));
    }

    private final void B0(w2.j0 layoutNode) {
        if (layoutNode.t() && !this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            int semanticsId = layoutNode.getSemanticsId();
            ScrollAxisRange scrollAxisRangeB = this.pendingHorizontalScrollEvents.b(semanticsId);
            ScrollAxisRange scrollAxisRangeB2 = this.pendingVerticalScrollEvents.b(semanticsId);
            if (scrollAxisRangeB == null && scrollAxisRangeB2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventH = H(semanticsId, 4096);
            if (scrollAxisRangeB != null) {
                accessibilityEventH.setScrollX((int) ((Number) scrollAxisRangeB.c().invoke()).floatValue());
                accessibilityEventH.setMaxScrollX((int) ((Number) scrollAxisRangeB.a().invoke()).floatValue());
            }
            if (scrollAxisRangeB2 != null) {
                accessibilityEventH.setScrollY((int) ((Number) scrollAxisRangeB2.c().invoke()).floatValue());
                accessibilityEventH.setMaxScrollY((int) ((Number) scrollAxisRangeB2.a().invoke()).floatValue());
            }
            u0(accessibilityEventH);
        }
    }

    private final boolean C0(p004d3.v node, int start, int end, boolean traversalMode) {
        String strV;
        p004d3.o unmergedConfig = node.getUnmergedConfig();
        p004d3.n nVar = p004d3.n.f11821a;
        if (unmergedConfig.f(nVar.y()) && y.n(node)) {
            Function3 function3A = ((AccessibilityAction) node.getUnmergedConfig().i(nVar.y())).a();
            if (function3A != null) {
                return ((Boolean) function3A.invoke(Integer.valueOf(start), Integer.valueOf(end), Boolean.valueOf(traversalMode))).booleanValue();
            }
            return false;
        }
        if ((start == end && end == this.accessibilityCursorPosition) || (strV = V(node)) == null) {
            return false;
        }
        if (start < 0 || start != end || end > strV.length()) {
            start = -1;
        }
        this.accessibilityCursorPosition = start;
        boolean z6 = strV.length() > 0;
        u0(K(s0(node.getId()), z6 ? Integer.valueOf(this.accessibilityCursorPosition) : null, z6 ? Integer.valueOf(this.accessibilityCursorPosition) : null, z6 ? Integer.valueOf(strV.length()) : null, strV));
        y0(node.getId());
        return true;
    }

    private final void D0(p004d3.v node, u4.j info) {
        p004d3.o unmergedConfig = node.getUnmergedConfig();
        p004d3.a0 a0Var = p004d3.a0.f11719a;
        if (unmergedConfig.f(a0Var.h())) {
            info.t0(true);
            info.y0((CharSequence) p004d3.p.a(node.getUnmergedConfig(), a0Var.h()));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    private final boolean E(androidx.collection.r<p004d3.x> currentSemanticsNodes, boolean vertical, int direction, long position) throws NoWhenBranchMatchedException {
        p004d3.e0<ScrollAxisRange> e0VarL;
        ScrollAxisRange scrollAxisRange;
        if (e2.e.j(position, e2.e.INSTANCE.b()) || (((9223372034707292159L & position) + 36028792732385279L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        if (vertical) {
            e0VarL = p004d3.a0.f11719a.O();
        } else {
            if (vertical) {
                throw new NoWhenBranchMatchedException();
            }
            e0VarL = p004d3.a0.f11719a.l();
        }
        Object[] objArr = currentSemanticsNodes.values;
        long[] jArr = currentSemanticsNodes.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i6 = 0;
        boolean z6 = false;
        while (true) {
            long j6 = jArr[i6];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((j6 & 255) < 128) {
                        p004d3.x xVar = (p004d3.x) objArr[(i6 << 3) + i8];
                        if (u3.q.c(xVar.getAdjustedBounds()).b(position) && (scrollAxisRange = (ScrollAxisRange) p004d3.p.a(xVar.getSemanticsNode().getUnmergedConfig(), e0VarL)) != null) {
                            int i9 = scrollAxisRange.getReverseScrolling() ? -direction : direction;
                            if (direction == 0 && scrollAxisRange.getReverseScrolling()) {
                                i9 = -1;
                            }
                            if (i9 < 0) {
                                if (((Number) scrollAxisRange.c().invoke()).floatValue() > 0.0f) {
                                    z6 = true;
                                }
                            } else if (((Number) scrollAxisRange.c().invoke()).floatValue() < ((Number) scrollAxisRange.a().invoke()).floatValue()) {
                                z6 = true;
                            }
                        }
                    }
                    j6 >>= 8;
                }
                if (i7 != 8) {
                    return z6;
                }
            }
            if (i6 == length) {
                return z6;
            }
            i6++;
        }
    }

    private final void F() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (c0()) {
                t0(this.view.getSemanticsOwner().d(), this.previousSemanticsRoot);
            }
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                z0(Q());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    Q0();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    private final void F0(p004d3.v node, u4.j info) {
        g3.e eVarS = y.s(node);
        info.X0(eVarS != null ? L0(eVarS) : null);
    }

    private final boolean G(int virtualViewId) {
        if (!a0(virtualViewId)) {
            return false;
        }
        this.accessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
        this.currentlyAccessibilityFocusedANI = null;
        this.view.invalidate();
        w0(this, virtualViewId, 65536, null, null, 12, null);
        return true;
    }

    private final Rect G0(androidx.compose.ui.graphics.g1 g1Var) {
        if ((g1Var instanceof androidx.compose.ui.graphics.g1.b) || (g1Var instanceof androidx.compose.ui.graphics.g1.c)) {
            return H0(g1Var.getRect());
        }
        return null;
    }

    private final AccessibilityEvent H(int virtualViewId, int eventType) {
        p004d3.x xVarB;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(eventType);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        accessibilityEventObtain.setPackageName(this.view.getContext().getPackageName());
        accessibilityEventObtain.setSource(this.view, virtualViewId);
        if (c0() && (xVarB = Q().b(virtualViewId)) != null) {
            p004d3.o unmergedConfig = xVarB.getSemanticsNode().getUnmergedConfig();
            p004d3.a0 a0Var = p004d3.a0.f11719a;
            accessibilityEventObtain.setPassword(unmergedConfig.f(a0Var.B()));
            u4.b.b(accessibilityEventObtain, Intrinsics.areEqual(p004d3.p.a(xVarB.getSemanticsNode().getUnmergedConfig(), a0Var.u()), Boolean.TRUE));
        }
        return accessibilityEventObtain;
    }

    private final Rect H0(e2.g gVar) {
        return new Rect((int) gVar.getLeft(), (int) gVar.getTop(), (int) gVar.getRight(), (int) gVar.getBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final u4.j I(int virtualViewId) throws NoWhenBranchMatchedException, KotlinNothingValueException {
        p004d3.x xVarB;
        androidx.p001lifecycle.e0 lifecycleOwner;
        androidx.p001lifecycle.u lifecycle;
        AndroidComposeView.b viewTreeOwners = this.view.getViewTreeOwners();
        if (((viewTreeOwners == null || (lifecycleOwner = viewTreeOwners.getLifecycleOwner()) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) ? null : lifecycle.getCom.baidu.location.LocationConst.HDYawConst.KEY_HD_YAW_STATE java.lang.String()) != androidx.lifecycle.u.b.DESTROYED && (xVarB = Q().b(virtualViewId)) != null) {
            p004d3.v semanticsNode = xVarB.getSemanticsNode();
            boolean zAreEqual = Intrinsics.areEqual(p004d3.p.a(semanticsNode.p(), p004d3.a0.f11719a.u()), Boolean.TRUE);
            if (zAreEqual && !d0()) {
                return null;
            }
            u4.j jVarA0 = u4.j.a0();
            jVarA0.g0(zAreEqual);
            if (virtualViewId == -1) {
                ViewParent parentForAccessibility = this.view.getParentForAccessibility();
                jVarA0.M0(parentForAccessibility instanceof View ? (View) parentForAccessibility : null);
            } else {
                p004d3.v vVarT = semanticsNode.t();
                Integer numValueOf = vVarT != null ? Integer.valueOf(vVarT.getId()) : null;
                if (numValueOf == null) {
                    t2.a.c("semanticsNode " + virtualViewId + " has null parent");
                    throw new KotlinNothingValueException();
                }
                int iIntValue = numValueOf.intValue();
                jVarA0.N0(this.view, iIntValue != this.view.getSemanticsOwner().d().getId() ? iIntValue : -1);
            }
            jVarA0.V0(this.view, virtualViewId);
            jVarA0.l0(B(xVarB));
            l0(virtualViewId, jVarA0, semanticsNode);
            return jVarA0;
        }
        return M();
    }

    private final float[] I0(androidx.compose.ui.graphics.g1 g1Var) {
        if (!(g1Var instanceof androidx.compose.ui.graphics.g1.c)) {
            return null;
        }
        androidx.compose.ui.graphics.g1.c cVar = (androidx.compose.ui.graphics.g1.c) g1Var;
        return new float[]{Float.intBitsToFloat((int) (cVar.getRoundRect().getTopLeftCornerRadius() >> 32)), Float.intBitsToFloat((int) (cVar.getRoundRect().getTopLeftCornerRadius() & 4294967295L)), Float.intBitsToFloat((int) (cVar.getRoundRect().getTopRightCornerRadius() >> 32)), Float.intBitsToFloat((int) (cVar.getRoundRect().getTopRightCornerRadius() & 4294967295L)), Float.intBitsToFloat((int) (cVar.getRoundRect().getBottomRightCornerRadius() >> 32)), Float.intBitsToFloat((int) (cVar.getRoundRect().getBottomRightCornerRadius() & 4294967295L)), Float.intBitsToFloat((int) (cVar.getRoundRect().getBottomLeftCornerRadius() >> 32)), Float.intBitsToFloat((int) (cVar.getRoundRect().getBottomLeftCornerRadius() & 4294967295L))};
    }

    private final androidx.compose.ui.graphics.g1 J(androidx.compose.ui.graphics.x1 x1Var, p004d3.v vVar) {
        return x1Var.a(u3.s.d(vVar.w()), vVar.r().getLayoutDirection(), this.view.getDensity());
    }

    private final Region J0(androidx.compose.ui.graphics.g1 g1Var) {
        if (!(g1Var instanceof androidx.compose.ui.graphics.g1.a)) {
            return null;
        }
        androidx.compose.ui.graphics.g1.a aVar = (androidx.compose.ui.graphics.g1.a) g1Var;
        Region region = new Region(H0(aVar.getRect()));
        Region region2 = new Region();
        androidx.compose.ui.graphics.k1 path = aVar.getPath();
        if (!(path instanceof androidx.compose.ui.graphics.n)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        region2.setPath(((androidx.compose.ui.graphics.n) path).getInternalPath(), region);
        return region2;
    }

    private final AccessibilityEvent K(int virtualViewId, Integer fromIndex, Integer toIndex, Integer itemCount, CharSequence text) {
        AccessibilityEvent accessibilityEventH = H(virtualViewId, 8192);
        if (fromIndex != null) {
            accessibilityEventH.setFromIndex(fromIndex.intValue());
        }
        if (toIndex != null) {
            accessibilityEventH.setToIndex(toIndex.intValue());
        }
        if (itemCount != null) {
            accessibilityEventH.setItemCount(itemCount.intValue());
        }
        if (text != null) {
            accessibilityEventH.getText().add(text);
        }
        return accessibilityEventH;
    }

    private final RectF K0(p004d3.v textNode, e2.g bounds) {
        if (textNode == null) {
            return null;
        }
        e2.g gVarT = bounds.t(textNode.u());
        e2.g gVarK = textNode.k();
        e2.g gVarP = gVarT.r(gVarK) ? gVarT.p(gVarK) : null;
        if (gVarP == null) {
            return null;
        }
        AndroidComposeView androidComposeView = this.view;
        float left = gVarP.getLeft();
        long jX = androidComposeView.x(e2.e.e((((long) Float.floatToRawIntBits(gVarP.getTop())) & 4294967295L) | (((long) Float.floatToRawIntBits(left)) << 32)));
        AndroidComposeView androidComposeView2 = this.view;
        float right = gVarP.getRight();
        long jX2 = androidComposeView2.x(e2.e.e((((long) Float.floatToRawIntBits(gVarP.getBottom())) & 4294967295L) | (((long) Float.floatToRawIntBits(right)) << 32)));
        int i6 = (int) (jX >> 32);
        int i7 = (int) (jX2 >> 32);
        int i8 = (int) (jX & 4294967295L);
        int i9 = (int) (jX2 & 4294967295L);
        return new RectF(Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.min(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)), Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.max(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
    }

    private final SpannableString L0(g3.e eVar) {
        return (SpannableString) O0(o3.a.b(eVar, this.view.getDensity(), this.view.getFontFamilyResolver(), this.urlSpanCache), 100000);
    }

    private final u4.j M() {
        if (this.accessibilityManager.isEnabled()) {
            return null;
        }
        return u4.j.a0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(x xVar, boolean z6) {
        xVar.enabledServices = xVar.accessibilityManager.getEnabledAccessibilityServiceList(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(x xVar, boolean z6) {
        xVar.enabledServices = z6 ? xVar.accessibilityManager.getEnabledAccessibilityServiceList(-1) : CollectionsKt.emptyList();
    }

    private final boolean N0(p004d3.v node, int granularity, boolean forward, boolean extendSelection) {
        int iP;
        int i6;
        int id = node.getId();
        Integer num = this.previousTraversedNode;
        if (num == null || id != num.intValue()) {
            this.accessibilityCursorPosition = -1;
            this.previousTraversedNode = Integer.valueOf(node.getId());
        }
        String strV = V(node);
        boolean z6 = false;
        if (strV != null && strV.length() != 0) {
            androidx.compose.ui.platform.f fVarW = W(node, granularity);
            if (fVarW == null) {
                return false;
            }
            int iO = O(node);
            if (iO == -1) {
                iO = forward ? 0 : strV.length();
            }
            int[] iArrA = forward ? fVarW.a(iO) : fVarW.b(iO);
            if (iArrA == null) {
                return false;
            }
            int i7 = iArrA[0];
            z6 = true;
            int i8 = iArrA[1];
            if (extendSelection && b0(node)) {
                iP = P(node);
                if (iP == -1) {
                    iP = forward ? i7 : i8;
                }
                i6 = forward ? i8 : i7;
            } else {
                iP = forward ? i8 : i7;
                i6 = iP;
            }
            this.pendingTextTraversedEvent = new f(node, forward ? 256 : 512, granularity, i7, i8, SystemClock.uptimeMillis());
            C0(node, iP, i6, true);
        }
        return z6;
    }

    private final int O(p004d3.v node) {
        p004d3.o unmergedConfig = node.getUnmergedConfig();
        p004d3.a0 a0Var = p004d3.a0.f11719a;
        return (unmergedConfig.f(a0Var.d()) || !node.getUnmergedConfig().f(a0Var.K())) ? this.accessibilityCursorPosition : g3.x2.i(((g3.x2) node.getUnmergedConfig().i(a0Var.K())).getPackedValue());
    }

    private final <T extends CharSequence> T O0(T text, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("size should be greater than 0");
        }
        if (text == null || text.length() == 0 || text.length() <= size) {
            return text;
        }
        int i6 = size - 1;
        if (Character.isHighSurrogate(text.charAt(i6)) && Character.isLowSurrogate(text.charAt(size))) {
            size = i6;
        }
        T t6 = (T) text.subSequence(0, size);
        Intrinsics.checkNotNull(t6, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return t6;
    }

    private final int P(p004d3.v node) {
        p004d3.o unmergedConfig = node.getUnmergedConfig();
        p004d3.a0 a0Var = p004d3.a0.f11719a;
        return (unmergedConfig.f(a0Var.d()) || !node.getUnmergedConfig().f(a0Var.K())) ? this.accessibilityCursorPosition : g3.x2.n(((g3.x2) node.getUnmergedConfig().i(a0Var.K())).getPackedValue());
    }

    private final void P0(int virtualViewId) {
        int i6 = this.hoveredVirtualViewId;
        if (i6 == virtualViewId) {
            return;
        }
        this.hoveredVirtualViewId = virtualViewId;
        w0(this, virtualViewId, 128, null, null, 12, null);
        w0(this, i6, 256, null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.collection.r<p004d3.x> Q() {
        if (this.currentSemanticsNodesInvalidated) {
            this.currentSemanticsNodesInvalidated = false;
            this.currentSemanticsNodes = p004d3.z.a(this.view.getSemanticsOwner(), -1);
            if (c0()) {
                y.w(this.currentSemanticsNodes, this.idToBeforeMap, this.idToAfterMap, this.view.getContext().getResources());
            }
        }
        return this.currentSemanticsNodes;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0150 A[LOOP:2: B:39:0x00da->B:54:0x0150, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0159 A[EDGE_INSN: B:64:0x0159->B:55:0x0159 BREAK  A[LOOP:2: B:39:0x00da->B:54:0x0150], SYNTHETIC] */
    private final void Q0() {
        long j6;
        long j7;
        long j8;
        long j9;
        p004d3.o unmergedConfig;
        androidx.collection.k0 k0Var = new androidx.collection.k0(0, 1, null);
        androidx.collection.k0 k0Var2 = this.paneDisplayed;
        int[] iArr = k0Var2.elements;
        long[] jArr = k0Var2.metadata;
        int length = jArr.length - 2;
        long j10 = 128;
        long j11 = 255;
        char c7 = 7;
        long j12 = -9187201950435737472L;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j13 = jArr[i6];
                int[] iArr2 = iArr;
                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j13 & j11) < j10) {
                            j8 = j10;
                            int i9 = iArr2[(i6 << 3) + i8];
                            p004d3.x xVarB = Q().b(i9);
                            p004d3.v semanticsNode = xVarB != null ? xVarB.getSemanticsNode() : null;
                            if (semanticsNode != null) {
                                j9 = j11;
                                if (!semanticsNode.getUnmergedConfig().f(p004d3.a0.f11719a.A())) {
                                }
                            } else {
                                j9 = j11;
                            }
                            k0Var.g(i9);
                            q2 q2VarB = this.previousSemanticsNodes.b(i9);
                            x0(i9, 32, (q2VarB == null || (unmergedConfig = q2VarB.getUnmergedConfig()) == null) ? null : (String) p004d3.p.a(unmergedConfig, p004d3.a0.f11719a.A()));
                        } else {
                            j8 = j10;
                            j9 = j11;
                        }
                        j13 >>= 8;
                        i8++;
                        j10 = j8;
                        j11 = j9;
                    }
                    j6 = j10;
                    j7 = j11;
                    if (i7 != 8) {
                        break;
                    }
                } else {
                    j6 = j10;
                    j7 = j11;
                }
                if (i6 == length) {
                    break;
                }
                i6++;
                iArr = iArr2;
                j10 = j6;
                j11 = j7;
            }
        } else {
            j6 = 128;
            j7 = 255;
        }
        this.paneDisplayed.t(k0Var);
        this.previousSemanticsNodes.g();
        androidx.collection.r<p004d3.x> rVarQ = Q();
        int[] iArr3 = rVarQ.keys;
        Object[] objArr = rVarQ.values;
        long[] jArr2 = rVarQ.metadata;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i10 = 0;
            while (true) {
                long j14 = jArr2[i10];
                if ((((~j14) << c7) & j14 & j12) != j12) {
                    int i11 = 8 - ((~(i10 - length2)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((j14 & j7) < j6) {
                            int i13 = (i10 << 3) + i12;
                            int i14 = iArr3[i13];
                            p004d3.x xVar = (p004d3.x) objArr[i13];
                            p004d3.o unmergedConfig2 = xVar.getSemanticsNode().getUnmergedConfig();
                            p004d3.a0 a0Var = p004d3.a0.f11719a;
                            if (unmergedConfig2.f(a0Var.A()) && this.paneDisplayed.g(i14)) {
                                x0(i14, 16, (String) xVar.getSemanticsNode().getUnmergedConfig().i(a0Var.A()));
                            }
                            this.previousSemanticsNodes.r(i14, new q2(xVar.getSemanticsNode(), Q()));
                        }
                        j14 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 != length2) {
                        break;
                    }
                    i10++;
                    c7 = 7;
                    j12 = -9187201950435737472L;
                } else if (i10 != length2) {
                    break;
                    break;
                } else {
                    i10++;
                    c7 = 7;
                    j12 = -9187201950435737472L;
                }
            }
        }
        this.previousSemanticsRoot = new q2(this.view.getSemanticsOwner().d(), Q());
    }

    private final String V(p004d3.v node) {
        g3.e eVar;
        if (node == null) {
            return null;
        }
        p004d3.o unmergedConfig = node.getUnmergedConfig();
        p004d3.a0 a0Var = p004d3.a0.f11719a;
        if (unmergedConfig.f(a0Var.d())) {
            return w3.b.e((List) node.getUnmergedConfig().i(a0Var.d()), ",", null, null, 0, null, null, 62, null);
        }
        if (node.getUnmergedConfig().f(a0Var.g())) {
            g3.e eVarX = X(node.getUnmergedConfig());
            if (eVarX != null) {
                return eVarX.getText();
            }
            return null;
        }
        List list = (List) p004d3.p.a(node.getUnmergedConfig(), a0Var.J());
        if (list == null || (eVar = (g3.e) CollectionsKt.firstOrNull(list)) == null) {
            return null;
        }
        return eVar.getText();
    }

    private final androidx.compose.ui.platform.f W(p004d3.v node, int granularity) {
        String strV;
        TextLayoutResult textLayoutResultC;
        if (node == null || (strV = V(node)) == null || strV.length() == 0) {
            return null;
        }
        if (granularity == 1) {
            androidx.compose.ui.platform.b bVarA = androidx.compose.ui.platform.b.INSTANCE.a(this.view.getContext().getResources().getConfiguration().locale);
            bVarA.e(strV);
            return bVarA;
        }
        if (granularity == 2) {
            androidx.compose.ui.platform.g gVarA = androidx.compose.ui.platform.g.INSTANCE.a(this.view.getContext().getResources().getConfiguration().locale);
            gVarA.e(strV);
            return gVarA;
        }
        if (granularity != 4) {
            if (granularity == 8) {
                androidx.compose.ui.platform.e eVarA = androidx.compose.ui.platform.e.INSTANCE.a();
                eVarA.e(strV);
                return eVarA;
            }
            if (granularity != 16) {
                return null;
            }
        }
        if (!node.getUnmergedConfig().f(p004d3.n.f11821a.i()) || (textLayoutResultC = r2.c(node.getUnmergedConfig())) == null) {
            return null;
        }
        if (granularity == 4) {
            androidx.compose.ui.platform.c cVarA = androidx.compose.ui.platform.c.INSTANCE.a();
            cVarA.j(strV, textLayoutResultC);
            return cVarA;
        }
        d dVarA = d.INSTANCE.a();
        dVarA.j(strV, textLayoutResultC, node);
        return dVarA;
    }

    private final g3.e X(p004d3.o oVar) {
        return (g3.e) p004d3.p.a(oVar, p004d3.a0.f11719a.g());
    }

    private final boolean a0(int virtualViewId) {
        return this.accessibilityFocusedVirtualViewId == virtualViewId;
    }

    private final boolean b0(p004d3.v node) {
        p004d3.o unmergedConfig = node.getUnmergedConfig();
        p004d3.a0 a0Var = p004d3.a0.f11719a;
        return !unmergedConfig.f(a0Var.d()) && node.getUnmergedConfig().f(a0Var.g());
    }

    private final boolean d0() {
        Boolean bool = this.requestFromAccessibilityToolForTesting;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return true;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return false;
        }
        return u4.c.a(this.accessibilityManager);
    }

    private final boolean e0() {
        if (this.accessibilityForceEnabledForTesting) {
            return true;
        }
        return this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0(w2.j0 layoutNode) {
        if (this.subtreeChangedLayoutNodes.add(layoutNode)) {
            this.boundsUpdateChannel.d(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x01d3 -> B:102:0x01d4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:102:0x01d4
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final boolean i0(int r19, int r20, android.os.Bundle r21) {
        /*
            Method dump skipped, instruction units count: 1994
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x.i0(int, int, android.os.Bundle):boolean");
    }

    private static final boolean j0(ScrollAxisRange scrollAxisRange, float f6) {
        if (f6 >= 0.0f || ((Number) scrollAxisRange.c().invoke()).floatValue() <= 0.0f) {
            return f6 > 0.0f && ((Number) scrollAxisRange.c().invoke()).floatValue() < ((Number) scrollAxisRange.a().invoke()).floatValue();
        }
        return true;
    }

    private static final float k0(float f6, float f7) {
        if (Math.signum(f6) == Math.signum(f7)) {
            return Math.abs(f6) < Math.abs(f7) ? f6 : f7;
        }
        return 0.0f;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:134:0x0383  */
    /* JADX WARN: Code duplicated, block: B:237:0x05df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:238:0x05e1 A[LOOP:2: B:223:0x0595->B:238:0x05e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:360:0x05e6 A[EDGE_INSN: B:360:0x05e6->B:239:0x05e6 BREAK  A[LOOP:2: B:223:0x0595->B:238:0x05e1], SYNTHETIC] */
    private final void l0(int virtualViewId, u4.j info, p004d3.v semanticsNode) throws NoWhenBranchMatchedException {
        View viewD;
        String accessibilityExtraKey;
        boolean z6;
        int iE;
        boolean zBooleanValue;
        p004d3.v semanticsNode2;
        p004d3.o oVarP;
        Resources resources = this.view.getContext().getResources();
        info.o0("android.view.View");
        p004d3.o unmergedConfig = semanticsNode.getUnmergedConfig();
        p004d3.a0 a0Var = p004d3.a0.f11719a;
        if (unmergedConfig.f(a0Var.g())) {
            info.o0("android.widget.EditText");
        }
        if (semanticsNode.getUnmergedConfig().f(a0Var.J())) {
            info.o0("android.widget.TextView");
        }
        p004d3.j jVar = (p004d3.j) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var.D());
        if (jVar != null) {
            jVar.getValue();
            if (semanticsNode.getIsFake() || semanticsNode.v().isEmpty()) {
                p004d3.j.Companion companion = p004d3.j.INSTANCE;
                if (p004d3.j.m(jVar.getValue(), companion.h())) {
                    info.Q0(resources.getString(y1.m.f23814q));
                } else if (p004d3.j.m(jVar.getValue(), companion.g())) {
                    info.Q0(resources.getString(y1.m.f23813p));
                } else {
                    String strE = r2.e(jVar.getValue());
                    if (!p004d3.j.m(jVar.getValue(), companion.e()) || semanticsNode.C() || semanticsNode.getUnmergedConfig().getIsMergingSemanticsOfDescendants()) {
                        info.o0(strE);
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        info.K0(this.view.getContext().getPackageName());
        info.E0(p004d3.z.d(semanticsNode));
        boolean zD0 = d0();
        List<p004d3.v> listV = semanticsNode.v();
        int size = listV.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            p004d3.v vVar = listV.get(i7);
            if (Q().a(vVar.getId())) {
                AndroidViewHolder androidViewHolder = this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(vVar.getLayoutNode());
                if (vVar.getId() != -1) {
                    if (androidViewHolder != null) {
                        info.c(androidViewHolder);
                    } else {
                        p004d3.x xVarB = Q().b(vVar.getId());
                        boolean zAreEqual = (xVarB == null || (semanticsNode2 = xVarB.getSemanticsNode()) == null || (oVarP = semanticsNode2.p()) == null) ? false : Intrinsics.areEqual(p004d3.p.a(oVarP, p004d3.a0.f11719a.u()), Boolean.TRUE);
                        if (zD0 || !zAreEqual) {
                            info.d(this.view, vVar.getId());
                        }
                    }
                    this.drawingOrder.p(vVar.getId(), i6);
                    i6++;
                }
            }
        }
        boolean z7 = true;
        if (virtualViewId == this.accessibilityFocusedVirtualViewId) {
            info.h0(true);
            info.b(u4.j.a.f22207l);
        } else {
            info.h0(false);
            info.b(u4.j.a.f22206k);
        }
        F0(semanticsNode, info);
        D0(semanticsNode, info);
        info.W0(y.r(semanticsNode, resources));
        info.m0(y.q(semanticsNode));
        p004d3.o unmergedConfig2 = semanticsNode.getUnmergedConfig();
        p004d3.a0 a0Var2 = p004d3.a0.f11719a;
        f3.a aVar = (f3.a) p004d3.p.a(unmergedConfig2, a0Var2.M());
        if (aVar != null) {
            if (aVar == f3.a.On) {
                info.n0(true);
            } else if (aVar == f3.a.Off) {
                info.n0(false);
            }
            Unit unit2 = Unit.INSTANCE;
        }
        Boolean bool = (Boolean) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var2.F());
        if (bool != null) {
            boolean zBooleanValue2 = bool.booleanValue();
            if (jVar == null ? false : p004d3.j.m(jVar.getValue(), p004d3.j.INSTANCE.h())) {
                info.T0(zBooleanValue2);
            } else {
                info.n0(zBooleanValue2);
            }
            Unit unit3 = Unit.INSTANCE;
        }
        if (!semanticsNode.getUnmergedConfig().getIsMergingSemanticsOfDescendants() || semanticsNode.v().isEmpty()) {
            List list = (List) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var2.d());
            info.s0(list != null ? (String) CollectionsKt.firstOrNull(list) : null);
        }
        String str = (String) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var2.I());
        if (str != null) {
            p004d3.v vVarT = semanticsNode;
            while (true) {
                if (vVarT == null) {
                    zBooleanValue = false;
                    break;
                }
                p004d3.o unmergedConfig3 = vVarT.getUnmergedConfig();
                p004d3.b0 b0Var = p004d3.b0.f11761a;
                if (unmergedConfig3.f(b0Var.b())) {
                    zBooleanValue = ((Boolean) vVarT.getUnmergedConfig().i(b0Var.b())).booleanValue();
                    break;
                }
                vVarT = vVarT.t();
            }
            if (zBooleanValue) {
                info.d1(str);
            }
        }
        p004d3.o unmergedConfig4 = semanticsNode.getUnmergedConfig();
        p004d3.a0 a0Var3 = p004d3.a0.f11719a;
        if (((Unit) p004d3.p.a(unmergedConfig4, a0Var3.j())) != null) {
            info.C0(true);
            Unit unit4 = Unit.INSTANCE;
        }
        if (virtualViewId != -1 && (iE = this.drawingOrder.e(semanticsNode.getId(), -1)) != -1) {
            info.v0(iE);
            Unit unit5 = Unit.INSTANCE;
        }
        info.O0(semanticsNode.getUnmergedConfig().f(a0Var3.B()));
        info.w0(semanticsNode.getUnmergedConfig().f(a0Var3.s()));
        Integer num = (Integer) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var3.z());
        info.I0(num != null ? num.intValue() : -1);
        info.x0(y.n(semanticsNode));
        info.z0(semanticsNode.getUnmergedConfig().f(a0Var3.i()));
        if (info.P()) {
            info.A0(((Boolean) semanticsNode.getUnmergedConfig().i(a0Var3.i())).booleanValue());
            if (info.Q()) {
                info.a(2);
                this.focusedVirtualViewId = virtualViewId;
            } else {
                info.a(1);
            }
        }
        info.e1(!p004d3.z.c(semanticsNode));
        p004d3.g gVar = (p004d3.g) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var3.y());
        if (gVar != null) {
            int value = gVar.getValue();
            p004d3.g.Companion companion2 = p004d3.g.INSTANCE;
            info.G0((!p004d3.g.f(value, companion2.b()) && p004d3.g.f(value, companion2.a())) ? 2 : 1);
            Unit unit6 = Unit.INSTANCE;
        }
        info.p0(false);
        p004d3.o unmergedConfig5 = semanticsNode.getUnmergedConfig();
        p004d3.n nVar = p004d3.n.f11821a;
        AccessibilityAction accessibilityAction = (AccessibilityAction) p004d3.p.a(unmergedConfig5, nVar.l());
        if (accessibilityAction != null) {
            boolean zAreEqual2 = Intrinsics.areEqual(p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var3.F()), Boolean.TRUE);
            p004d3.j.Companion companion3 = p004d3.j.INSTANCE;
            if (jVar == null ? false : p004d3.j.m(jVar.getValue(), companion3.h())) {
                z6 = true;
            } else if (jVar == null ? false : p004d3.j.m(jVar.getValue(), companion3.f())) {
                z6 = true;
            } else {
                z6 = false;
            }
            info.p0(!z6 || (z6 && !zAreEqual2));
            if (y.n(semanticsNode) && info.L()) {
                info.b(new u4.j.a(16, accessibilityAction.getLabel()));
            }
            Unit unit7 = Unit.INSTANCE;
        }
        info.H0(false);
        AccessibilityAction accessibilityAction2 = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), nVar.n());
        if (accessibilityAction2 != null) {
            info.H0(true);
            if (y.n(semanticsNode)) {
                info.b(new u4.j.a(32, accessibilityAction2.getLabel()));
            }
            Unit unit8 = Unit.INSTANCE;
        }
        AccessibilityAction accessibilityAction3 = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), nVar.c());
        if (accessibilityAction3 != null) {
            info.b(new u4.j.a(16384, accessibilityAction3.getLabel()));
            Unit unit9 = Unit.INSTANCE;
        }
        if (y.n(semanticsNode)) {
            AccessibilityAction accessibilityAction4 = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), nVar.z());
            if (accessibilityAction4 != null) {
                info.b(new u4.j.a(2097152, accessibilityAction4.getLabel()));
                Unit unit10 = Unit.INSTANCE;
            }
            AccessibilityAction accessibilityAction5 = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), nVar.m());
            if (accessibilityAction5 != null) {
                info.b(new u4.j.a(R.id.accessibilityActionImeEnter, accessibilityAction5.getLabel()));
                Unit unit11 = Unit.INSTANCE;
            }
            AccessibilityAction accessibilityAction6 = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), nVar.e());
            if (accessibilityAction6 != null) {
                info.b(new u4.j.a(65536, accessibilityAction6.getLabel()));
                Unit unit12 = Unit.INSTANCE;
            }
            AccessibilityAction accessibilityAction7 = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), nVar.s());
            if (accessibilityAction7 != null) {
                if (info.Q() && this.view.getClipboardManager().b()) {
                    info.b(new u4.j.a(32768, accessibilityAction7.getLabel()));
                }
                Unit unit13 = Unit.INSTANCE;
            }
        }
        String strV = V(semanticsNode);
        if (!(strV == null || strV.length() == 0)) {
            info.Y0(P(semanticsNode), O(semanticsNode));
            AccessibilityAction accessibilityAction8 = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), nVar.y());
            info.b(new u4.j.a(131072, accessibilityAction8 != null ? accessibilityAction8.getLabel() : null));
            info.a(256);
            info.a(512);
            info.J0(11);
            List list2 = (List) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var3.d());
            if ((list2 == null || list2.isEmpty()) && semanticsNode.getUnmergedConfig().f(nVar.i()) && !y.o(semanticsNode)) {
                info.J0(info.z() | 20);
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("androidx.compose.ui.semantics.id");
        CharSequence charSequenceD = info.D();
        if (!(charSequenceD == null || charSequenceD.length() == 0) && semanticsNode.getUnmergedConfig().f(nVar.i())) {
            arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
        }
        if (semanticsNode.getUnmergedConfig().f(a0Var3.I())) {
            arrayList.add("androidx.compose.ui.semantics.testTag");
        }
        if (semanticsNode.getUnmergedConfig().f(a0Var3.G())) {
            arrayList.add("androidx.compose.ui.semantics.shapeType");
            arrayList.add("androidx.compose.ui.semantics.shapeRect");
            arrayList.add("androidx.compose.ui.semantics.shapeCorners");
            arrayList.add("androidx.compose.ui.semantics.shapeRegion");
        }
        androidx.collection.h1<p004d3.e0<?>> h1VarJ = semanticsNode.getUnmergedConfig().j();
        if (h1VarJ != null) {
            Object[] objArr = h1VarJ.elements;
            long[] jArr = h1VarJ.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i8 = 0;
                while (true) {
                    long j6 = jArr[i8];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i9 = 8 - ((~(i8 - length)) >>> 31);
                        int i10 = 0;
                        while (i10 < i9) {
                            if (((j6 & 255) < 128 ? z7 : false) && (accessibilityExtraKey = ((p004d3.e0) objArr[(i8 << 3) + i10]).getAccessibilityExtraKey()) != null) {
                                arrayList.add(accessibilityExtraKey);
                                Unit unit14 = Unit.INSTANCE;
                            }
                            j6 >>= 8;
                            i10++;
                            z7 = true;
                        }
                        if (i9 != 8) {
                            break;
                        }
                        if (i8 != length) {
                            break;
                        }
                        i8++;
                        z7 = true;
                    } else if (i8 != length) {
                        break;
                        break;
                    } else {
                        i8++;
                        z7 = true;
                    }
                }
            }
            Unit unit15 = Unit.INSTANCE;
        }
        info.i0(arrayList);
        p004d3.o unmergedConfig6 = semanticsNode.getUnmergedConfig();
        p004d3.a0 a0Var4 = p004d3.a0.f11719a;
        ProgressBarRangeInfo progressBarRangeInfo = (ProgressBarRangeInfo) p004d3.p.a(unmergedConfig6, a0Var4.C());
        if (progressBarRangeInfo != null) {
            p004d3.o unmergedConfig7 = semanticsNode.getUnmergedConfig();
            p004d3.n nVar2 = p004d3.n.f11821a;
            if (unmergedConfig7.f(nVar2.x())) {
                info.o0("android.widget.SeekBar");
            } else {
                info.o0("android.widget.ProgressBar");
            }
            if (progressBarRangeInfo != ProgressBarRangeInfo.INSTANCE.a()) {
                info.P0(u4.j.i.a(1, ((Number) progressBarRangeInfo.c().getStart()).floatValue(), ((Number) progressBarRangeInfo.c().getEndInclusive()).floatValue(), progressBarRangeInfo.getCurrent()));
            }
            if (semanticsNode.getUnmergedConfig().f(nVar2.x()) && y.n(semanticsNode)) {
                if (progressBarRangeInfo.getCurrent() < RangesKt.coerceAtLeast(((Number) progressBarRangeInfo.c().getEndInclusive()).floatValue(), ((Number) progressBarRangeInfo.c().getStart()).floatValue())) {
                    info.b(u4.j.a.f22212q);
                }
                if (progressBarRangeInfo.getCurrent() > RangesKt.coerceAtMost(((Number) progressBarRangeInfo.c().getStart()).floatValue(), ((Number) progressBarRangeInfo.c().getEndInclusive()).floatValue())) {
                    info.b(u4.j.a.f22213r);
                }
            }
        }
        b.a(info, semanticsNode);
        x2.a.d(semanticsNode, info);
        x2.a.e(semanticsNode, info);
        ScrollAxisRange scrollAxisRange = (ScrollAxisRange) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var4.l());
        p004d3.o unmergedConfig8 = semanticsNode.getUnmergedConfig();
        p004d3.n nVar3 = p004d3.n.f11821a;
        AccessibilityAction accessibilityAction9 = (AccessibilityAction) p004d3.p.a(unmergedConfig8, nVar3.u());
        if (scrollAxisRange != null && accessibilityAction9 != null) {
            if (!x2.a.b(semanticsNode)) {
                info.o0("android.widget.HorizontalScrollView");
            }
            if (((Number) scrollAxisRange.a().invoke()).floatValue() > 0.0f) {
                info.S0(true);
            }
            if (y.n(semanticsNode)) {
                if (n0(scrollAxisRange)) {
                    info.b(u4.j.a.f22212q);
                    info.b(!y.t(semanticsNode) ? u4.j.a.F : u4.j.a.D);
                }
                if (m0(scrollAxisRange)) {
                    info.b(u4.j.a.f22213r);
                    info.b(!y.t(semanticsNode) ? u4.j.a.D : u4.j.a.F);
                }
            }
        }
        ScrollAxisRange scrollAxisRange2 = (ScrollAxisRange) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var4.O());
        if (scrollAxisRange2 != null && accessibilityAction9 != null) {
            if (!x2.a.b(semanticsNode)) {
                info.o0("android.widget.ScrollView");
            }
            if (((Number) scrollAxisRange2.a().invoke()).floatValue() > 0.0f) {
                info.S0(true);
            }
            if (y.n(semanticsNode)) {
                if (n0(scrollAxisRange2)) {
                    info.b(u4.j.a.f22212q);
                    info.b(u4.j.a.E);
                }
                if (m0(scrollAxisRange2)) {
                    info.b(u4.j.a.f22213r);
                    info.b(u4.j.a.C);
                }
            }
        }
        c.a(info, semanticsNode);
        info.L0((CharSequence) p004d3.p.a(semanticsNode.getUnmergedConfig(), a0Var4.A()));
        if (y.n(semanticsNode)) {
            AccessibilityAction accessibilityAction10 = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), nVar3.g());
            if (accessibilityAction10 != null) {
                info.b(new u4.j.a(262144, accessibilityAction10.getLabel()));
                Unit unit16 = Unit.INSTANCE;
            }
            AccessibilityAction accessibilityAction11 = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), nVar3.b());
            if (accessibilityAction11 != null) {
                info.b(new u4.j.a(524288, accessibilityAction11.getLabel()));
                Unit unit17 = Unit.INSTANCE;
            }
            AccessibilityAction accessibilityAction12 = (AccessibilityAction) p004d3.p.a(semanticsNode.getUnmergedConfig(), nVar3.f());
            if (accessibilityAction12 != null) {
                info.b(new u4.j.a(1048576, accessibilityAction12.getLabel()));
                Unit unit18 = Unit.INSTANCE;
            }
            if (semanticsNode.getUnmergedConfig().f(nVar3.d())) {
                List list3 = (List) semanticsNode.getUnmergedConfig().i(nVar3.d());
                int size2 = list3.size();
                androidx.collection.p pVar = R;
                if (size2 >= pVar._size) {
                    throw new IllegalStateException("Can't have more than " + pVar._size + " custom actions for one widget");
                }
                androidx.collection.m1<CharSequence> m1Var = new androidx.collection.m1<>(0, 1, null);
                androidx.collection.p0<CharSequence> p0VarB = androidx.collection.z0.b();
                if (this.labelToActionId.d(virtualViewId)) {
                    androidx.collection.p0<CharSequence> p0VarE = this.labelToActionId.e(virtualViewId);
                    androidx.collection.i0 i0Var = new androidx.collection.i0(0, 1, null);
                    int[] iArr = pVar.content;
                    int i11 = pVar._size;
                    for (int i12 = 0; i12 < i11; i12++) {
                        i0Var.k(iArr[i12]);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size3 = list3.size();
                    for (int i13 = 0; i13 < size3; i13++) {
                        CustomAccessibilityAction customAccessibilityAction = (CustomAccessibilityAction) list3.get(i13);
                        Intrinsics.checkNotNull(p0VarE);
                        if (p0VarE.a(customAccessibilityAction.getLabel())) {
                            int iC = p0VarE.c(customAccessibilityAction.getLabel());
                            m1Var.m(iC, customAccessibilityAction.getLabel());
                            p0VarB.u(customAccessibilityAction.getLabel(), iC);
                            i0Var.o(iC);
                            info.b(new u4.j.a(iC, customAccessibilityAction.getLabel()));
                            Unit unit19 = Unit.INSTANCE;
                        } else {
                            arrayList2.add(customAccessibilityAction);
                        }
                    }
                    int size4 = arrayList2.size();
                    for (int i14 = 0; i14 < size4; i14++) {
                        CustomAccessibilityAction customAccessibilityAction2 = (CustomAccessibilityAction) arrayList2.get(i14);
                        int iE2 = i0Var.e(i14);
                        m1Var.m(iE2, customAccessibilityAction2.getLabel());
                        p0VarB.u(customAccessibilityAction2.getLabel(), iE2);
                        info.b(new u4.j.a(iE2, customAccessibilityAction2.getLabel()));
                    }
                } else {
                    int size5 = list3.size();
                    for (int i15 = 0; i15 < size5; i15++) {
                        CustomAccessibilityAction customAccessibilityAction3 = (CustomAccessibilityAction) list3.get(i15);
                        int iE3 = R.e(i15);
                        m1Var.m(iE3, customAccessibilityAction3.getLabel());
                        p0VarB.u(customAccessibilityAction3.getLabel(), iE3);
                        info.b(new u4.j.a(iE3, customAccessibilityAction3.getLabel()));
                    }
                }
                this.actionIdToLabel.m(virtualViewId, m1Var);
                this.labelToActionId.m(virtualViewId, p0VarB);
            }
        }
        info.R0(y.u(semanticsNode, resources));
        int iE4 = this.idToBeforeMap.e(virtualViewId, -1);
        if (iE4 != -1) {
            View viewD2 = r2.d(this.view.getAndroidViewsHandler$ui_release(), iE4);
            if (viewD2 != null) {
                info.b1(viewD2);
            } else {
                info.c1(this.view, iE4);
            }
            A(virtualViewId, info, this.ExtraDataTestTraversalBeforeVal, null);
        }
        int iE5 = this.idToAfterMap.e(virtualViewId, -1);
        if (iE5 != -1 && (viewD = r2.d(this.view.getAndroidViewsHandler$ui_release(), iE5)) != null) {
            info.Z0(viewD);
            A(virtualViewId, info, this.ExtraDataTestTraversalAfterVal, null);
        }
        String str2 = (String) p004d3.p.a(semanticsNode.getUnmergedConfig(), p004d3.b0.f11761a.a());
        if (str2 != null) {
            info.o0(str2);
            Unit unit20 = Unit.INSTANCE;
        }
    }

    private static final boolean m0(ScrollAxisRange scrollAxisRange) {
        if (((Number) scrollAxisRange.c().invoke()).floatValue() <= 0.0f || scrollAxisRange.getReverseScrolling()) {
            return ((Number) scrollAxisRange.c().invoke()).floatValue() < ((Number) scrollAxisRange.a().invoke()).floatValue() && scrollAxisRange.getReverseScrolling();
        }
        return true;
    }

    private static final boolean n0(ScrollAxisRange scrollAxisRange) {
        if (((Number) scrollAxisRange.c().invoke()).floatValue() >= ((Number) scrollAxisRange.a().invoke()).floatValue() || scrollAxisRange.getReverseScrolling()) {
            return ((Number) scrollAxisRange.c().invoke()).floatValue() > 0.0f && scrollAxisRange.getReverseScrolling();
        }
        return true;
    }

    private final boolean o0(int id, List<p2> oldScrollObservationScopes) {
        boolean z6;
        p2 p2VarA = r2.a(oldScrollObservationScopes, id);
        if (p2VarA != null) {
            z6 = false;
        } else {
            p2 p2Var = new p2(id, this.scrollObservationScopes, null, null, null, null);
            z6 = true;
            p2VarA = p2Var;
        }
        this.scrollObservationScopes.add(p2VarA);
        return z6;
    }

    private final boolean p0(int virtualViewId) {
        if (!e0() || a0(virtualViewId)) {
            return false;
        }
        int i6 = this.accessibilityFocusedVirtualViewId;
        if (i6 != Integer.MIN_VALUE) {
            w0(this, i6, 65536, null, null, 12, null);
        }
        this.accessibilityFocusedVirtualViewId = virtualViewId;
        this.view.invalidate();
        w0(this, virtualViewId, 32768, null, null, 12, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0(p2 scrollObservationScope) {
        if (scrollObservationScope.q0()) {
            this.view.getSnapshotObserver().i(scrollObservationScope, this.scheduleScrollEventIfNeededLambda, new i(scrollObservationScope, this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(x xVar) {
        Trace.beginSection("measureAndLayout");
        try {
            w2.r1.q(xVar.view, false, 1, null);
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
            Trace.beginSection("checkForSemanticsChanges");
            try {
                xVar.F();
                Trace.endSection();
                xVar.checkingForSemanticsChanges = false;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int s0(int id) {
        if (id == this.view.getSemanticsOwner().d().getId()) {
            return -1;
        }
        return id;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0097 A[LOOP:1: B:15:0x0057->B:28:0x0097, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x009a A[EDGE_INSN: B:44:0x009a->B:29:0x009a BREAK  A[LOOP:1: B:15:0x0057->B:28:0x0097], SYNTHETIC] */
    private final void t0(p004d3.v newNode, q2 oldNode) {
        androidx.collection.k0 k0VarB = androidx.collection.u.b();
        List<p004d3.v> listV = newNode.v();
        int size = listV.size();
        for (int i6 = 0; i6 < size; i6++) {
            p004d3.v vVar = listV.get(i6);
            if (Q().a(vVar.getId())) {
                if (!oldNode.getChildren().a(vVar.getId())) {
                    f0(newNode.getLayoutNode());
                    return;
                }
                k0VarB.g(vVar.getId());
            }
        }
        androidx.collection.k0 children = oldNode.getChildren();
        int[] iArr = children.elements;
        long[] jArr = children.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j6 = jArr[i7];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i7 != length) {
                        break;
                        break;
                    }
                    i7++;
                } else {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    for (int i9 = 0; i9 < i8; i9++) {
                        if ((255 & j6) < 128 && !k0VarB.a(iArr[(i7 << 3) + i9])) {
                            f0(newNode.getLayoutNode());
                            return;
                        }
                        j6 >>= 8;
                    }
                    if (i8 != 8) {
                        break;
                    } else if (i7 != length) {
                        break;
                    } else {
                        i7++;
                    }
                }
            }
        }
        List<p004d3.v> listV2 = newNode.v();
        int size2 = listV2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            p004d3.v vVar2 = listV2.get(i10);
            q2 q2VarB = this.previousSemanticsNodes.b(vVar2.getId());
            if (q2VarB != null && Q().a(vVar2.getId())) {
                t0(vVar2, q2VarB);
            }
        }
    }

    private final boolean u0(AccessibilityEvent event) {
        if (!c0()) {
            return false;
        }
        if (event.getEventType() == 2048 || event.getEventType() == 32768) {
            this.sendingFocusAffectingEvent = true;
        }
        try {
            return ((Boolean) this.onSendAccessibilityEvent.invoke(event)).booleanValue();
        } finally {
            this.sendingFocusAffectingEvent = false;
        }
    }

    private final boolean v0(int virtualViewId, int eventType, Integer contentChangeType, List<String> contentDescription) {
        if (virtualViewId == Integer.MIN_VALUE || !c0()) {
            return false;
        }
        AccessibilityEvent accessibilityEventH = H(virtualViewId, eventType);
        if (contentChangeType != null) {
            accessibilityEventH.setContentChangeTypes(contentChangeType.intValue());
        }
        if (contentDescription != null) {
            accessibilityEventH.setContentDescription(w3.b.e(contentDescription, ",", null, null, 0, null, null, 62, null));
        }
        return u0(accessibilityEventH);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean w0(x xVar, int i6, int i7, Integer num, List list, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            num = null;
        }
        if ((i8 & 8) != 0) {
            list = null;
        }
        return xVar.v0(i6, i7, num, list);
    }

    private final void x0(int semanticsNodeId, int contentChangeType, String title) {
        AccessibilityEvent accessibilityEventH = H(s0(semanticsNodeId), 32);
        accessibilityEventH.setContentChangeTypes(contentChangeType);
        if (title != null) {
            accessibilityEventH.getText().add(title);
        }
        u0(accessibilityEventH);
    }

    private final void y0(int semanticsNodeId) {
        f fVar = this.pendingTextTraversedEvent;
        if (fVar != null) {
            if (semanticsNodeId != fVar.getNode().getId()) {
                return;
            }
            if (SystemClock.uptimeMillis() - fVar.getTraverseTime() <= 1000) {
                AccessibilityEvent accessibilityEventH = H(s0(fVar.getNode().getId()), 131072);
                accessibilityEventH.setFromIndex(fVar.getFromIndex());
                accessibilityEventH.setToIndex(fVar.getToIndex());
                accessibilityEventH.setAction(fVar.getAction());
                accessibilityEventH.setMovementGranularity(fVar.getGranularity());
                accessibilityEventH.getText().add(V(fVar.getNode()));
                u0(accessibilityEventH);
            }
        }
        this.pendingTextTraversedEvent = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:169:0x052f  */
    /*  JADX ERROR: NullPointerException in pass: ProcessVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getUseList()" because "ssaVar" is null
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:93)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    private final void z0(androidx.collection.r<p004d3.x> r53) throws kotlin.KotlinNothingValueException {
        /*
            Method dump skipped, instruction units count: 1737
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x.z0(androidx.collection.r):void");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007d A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[Catch: all -> 0x0036, LOOP:0: B:33:0x0084->B:34:0x0086, LOOP_END, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c2, code lost:
    
        if (kotlinx.coroutines.z0.b(r7, r0) == r1) goto L40;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00c2 -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(Continuation<? super Unit> continuation) {
        g gVar;
        androidx.collection.k0 k0Var;
        kn0.i it;
        androidx.collection.k0 k0Var2;
        int size;
        int i6;
        Object objA;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i7 = gVar.f6018n;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                gVar.f6018n = i7 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object obj = gVar.f6016l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = gVar.f6018n;
        try {
            if (i8 == 0) {
                ResultKt.throwOnFailure(obj);
                k0Var = new androidx.collection.k0(0, 1, null);
                it = this.boundsUpdateChannel.iterator();
                gVar.f6014j = k0Var;
                gVar.f6015k = it;
                gVar.f6018n = 1;
                objA = it.a(gVar);
                if (objA == coroutine_suspended) {
                    k0Var2 = k0Var;
                    obj = objA;
                    if (!((Boolean) obj).booleanValue()) {
                        this.subtreeChangedLayoutNodes.clear();
                        return Unit.INSTANCE;
                    }
                    it.next();
                    if (c0()) {
                        size = this.subtreeChangedLayoutNodes.size();
                        for (i6 = 0; i6 < size; i6++) {
                            w2.j0 j0VarO = this.subtreeChangedLayoutNodes.o(i6);
                            A0(j0VarO, k0Var2);
                            B0(j0VarO);
                        }
                        k0Var2.i();
                        if (!this.checkingForSemanticsChanges) {
                            this.checkingForSemanticsChanges = true;
                            this.handler.post(this.semanticsChangeChecker);
                        }
                    }
                    this.subtreeChangedLayoutNodes.clear();
                    this.pendingHorizontalScrollEvents.g();
                    this.pendingVerticalScrollEvents.g();
                    long j6 = this.SendRecurringAccessibilityEventsIntervalMillis;
                    gVar.f6014j = k0Var2;
                    gVar.f6015k = it;
                    gVar.f6018n = 2;
                }
                return coroutine_suspended;
            }
            if (i8 == 1) {
                it = (kn0.i) gVar.f6015k;
                k0Var2 = (androidx.collection.k0) gVar.f6014j;
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) obj).booleanValue()) {
                    this.subtreeChangedLayoutNodes.clear();
                    return Unit.INSTANCE;
                }
                it.next();
                if (c0()) {
                    size = this.subtreeChangedLayoutNodes.size();
                    while (i6 < size) {
                        w2.j0 j0VarO2 = this.subtreeChangedLayoutNodes.o(i6);
                        A0(j0VarO2, k0Var2);
                        B0(j0VarO2);
                    }
                    k0Var2.i();
                    if (!this.checkingForSemanticsChanges) {
                        this.checkingForSemanticsChanges = true;
                        this.handler.post(this.semanticsChangeChecker);
                    }
                }
                this.subtreeChangedLayoutNodes.clear();
                this.pendingHorizontalScrollEvents.g();
                this.pendingVerticalScrollEvents.g();
                long j7 = this.SendRecurringAccessibilityEventsIntervalMillis;
                gVar.f6014j = k0Var2;
                gVar.f6015k = it;
                gVar.f6018n = 2;
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (kn0.i) gVar.f6015k;
                k0Var2 = (androidx.collection.k0) gVar.f6014j;
                ResultKt.throwOnFailure(obj);
            }
            k0Var = k0Var2;
            gVar.f6014j = k0Var;
            gVar.f6015k = it;
            gVar.f6018n = 1;
            objA = it.a(gVar);
            if (objA == coroutine_suspended) {
                k0Var2 = k0Var;
                obj = objA;
                if (!((Boolean) obj).booleanValue()) {
                    this.subtreeChangedLayoutNodes.clear();
                    return Unit.INSTANCE;
                }
                it.next();
                if (c0()) {
                    size = this.subtreeChangedLayoutNodes.size();
                    while (i6 < size) {
                        w2.j0 j0VarO3 = this.subtreeChangedLayoutNodes.o(i6);
                        A0(j0VarO3, k0Var2);
                        B0(j0VarO3);
                    }
                    k0Var2.i();
                    if (!this.checkingForSemanticsChanges) {
                        this.checkingForSemanticsChanges = true;
                        this.handler.post(this.semanticsChangeChecker);
                    }
                }
                this.subtreeChangedLayoutNodes.clear();
                this.pendingHorizontalScrollEvents.g();
                this.pendingVerticalScrollEvents.g();
                long j8 = this.SendRecurringAccessibilityEventsIntervalMillis;
                gVar.f6014j = k0Var2;
                gVar.f6015k = it;
                gVar.f6018n = 2;
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            this.subtreeChangedLayoutNodes.clear();
            throw th;
        }
    }

    public final boolean D(boolean vertical, int direction, long position) {
        if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return E(Q(), vertical, direction, position);
        }
        return false;
    }

    public final void E0(long j6) {
        this.SendRecurringAccessibilityEventsIntervalMillis = j6;
    }

    public final boolean L(MotionEvent event) {
        if (!e0()) {
            return false;
        }
        int action = event.getAction();
        if (action == 7 || action == 9) {
            int iZ = Z(event.getX(), event.getY());
            boolean zDispatchGenericMotionEvent = this.view.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(event);
            P0(iZ);
            if (iZ == Integer.MIN_VALUE) {
                return zDispatchGenericMotionEvent;
            }
            return true;
        }
        if (action != 10) {
            return false;
        }
        if (this.hoveredVirtualViewId == Integer.MIN_VALUE) {
            return this.view.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(event);
        }
        P0(Integer.MIN_VALUE);
        return true;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final String getExtraDataTestTraversalAfterVal() {
        return this.ExtraDataTestTraversalAfterVal;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final String getExtraDataTestTraversalBeforeVal() {
        return this.ExtraDataTestTraversalBeforeVal;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final androidx.collection.h0 getIdToAfterMap() {
        return this.idToAfterMap;
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final androidx.collection.h0 getIdToBeforeMap() {
        return this.idToBeforeMap;
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public final AndroidComposeView getView() {
        return this.view;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final int Z(float x6, float y6) throws KotlinNothingValueException {
        int iS0;
        w2.r1.q(this.view, false, 1, null);
        w2.w wVar = new w2.w();
        w2.j0.M0(this.view.getRoot(), e2.e.e((((long) Float.floatToRawIntBits(y6)) & 4294967295L) | (Float.floatToRawIntBits(x6) << 32)), wVar, 0, false, 12, null);
        int lastIndex = CollectionsKt.getLastIndex(wVar);
        while (true) {
            iS0 = Integer.MIN_VALUE;
            if (-1 >= lastIndex) {
                break;
            }
            w2.j0 j0VarP = w2.k.p(wVar.get(lastIndex));
            if (this.view.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(j0VarP) != null) {
                return Integer.MIN_VALUE;
            }
            if (j0VarP.getNodes().q(w2.h1.a(8))) {
                iS0 = s0(j0VarP.getSemanticsId());
                p004d3.v vVarA = p004d3.w.a(j0VarP, false);
                if (p004d3.z.d(vVarA) && !vVarA.p().f(p004d3.a0.f11719a.x())) {
                    break;
                }
            }
            lastIndex--;
        }
        return iS0;
    }

    public final boolean c0() {
        if (this.accessibilityForceEnabledForTesting) {
            return true;
        }
        return this.accessibilityManager.isEnabled() && !this.enabledServices.isEmpty();
    }

    public final void g0(w2.j0 layoutNode) {
        this.currentSemanticsNodesInvalidated = true;
        if (c0()) {
            f0(layoutNode);
        }
    }

    @Override // androidx.core.view.a
    public u4.k getAccessibilityNodeProvider(View host) {
        return this.nodeProvider;
    }

    public final void h0() {
        this.currentSemanticsNodesInvalidated = true;
        if (!c0() || this.checkingForSemanticsChanges) {
            return;
        }
        this.checkingForSemanticsChanges = true;
        this.handler.post(this.semanticsChangeChecker);
    }
}
