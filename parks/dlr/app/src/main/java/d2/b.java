package d2;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.LongSparseArray;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.collection.j0;
import androidx.collection.r;
import androidx.collection.s;
import androidx.collection.t0;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.s2;
import androidx.compose.ui.platform.t2;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import j3.TextLayoutInput;
import j3.TextLayoutResult;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.AccessibilityAction;
import p002g3.a0;
import p002g3.f0;
import p002g3.n;
import p002g3.o;
import p002g3.p;
import p002g3.v;
import p002g3.x;
import p002g3.z;
import ym0.j;
import z2.r1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 /2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003\\bXB\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\rJ\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\rJ\u001d\u0010#\u001a\u0004\u0018\u00010\"*\u00020\u000e2\u0006\u0010!\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010$J-\u0010'\u001a\u00020\u000b*\u00020\u000e2\u0018\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0%H\u0002¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u00192\b\u0010*\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u0019H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000bH\u0002¢\u0006\u0004\b/\u0010\rJ\u001f\u00101\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u000eH\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000eH\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u000eH\u0002¢\u0006\u0004\b5\u00104J\u000f\u00106\u001a\u00020\u000bH\u0002¢\u0006\u0004\b6\u0010\rJ\u000f\u00107\u001a\u00020\u000bH\u0002¢\u0006\u0004\b7\u0010\rJ\u000f\u00108\u001a\u00020\u000bH\u0002¢\u0006\u0004\b8\u0010\rJ\u0017\u0010;\u001a\u00020\u000b2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u000b2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b=\u0010<J\u0017\u0010@\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bB\u0010AJ\u0010\u0010C\u001a\u00020\u000bH\u0080@¢\u0006\u0004\bC\u0010DJ\u000f\u0010:\u001a\u00020\u000bH\u0000¢\u0006\u0004\b:\u0010\rJ\u000f\u0010E\u001a\u00020\u000bH\u0000¢\u0006\u0004\bE\u0010\rJ\u000f\u0010F\u001a\u00020\u000bH\u0000¢\u0006\u0004\bF\u0010\rJ\u000f\u0010G\u001a\u00020\u000bH\u0000¢\u0006\u0004\bG\u0010\rJ\u000f\u0010H\u001a\u00020\u000bH\u0000¢\u0006\u0004\bH\u0010\rJ/\u0010P\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020K2\u000e\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0MH\u0001¢\u0006\u0004\bP\u0010QJ'\u0010V\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\u00002\u000e\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010T0SH\u0001¢\u0006\u0004\bV\u0010WR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R*\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR*\u0010i\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bb\u0010c\u0012\u0004\bh\u0010\r\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020k0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010lR\u0016\u0010p\u001a\u00020n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010oR\u0016\u0010s\u001a\u00020q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010rR\u0016\u0010v\u001a\u00020t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010uR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020\u000b0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010xR\u001a\u0010\u007f\u001a\u00020z8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R-\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148@@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b'\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0005\b\u0083\u0001\u0010\u0018R\u0018\u0010\u0085\u0001\u001a\u00020n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010oR\u001f\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020\u00100\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bZ\u0010\u0087\u0001R\u0018\u0010\u008a\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b7\u0010\u0089\u0001R\u0018\u0010\u008c\u0001\u001a\u00020t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010uR\u0018\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0017\u0010\u0092\u0001\u001a\u00020t8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u0091\u0001¨\u0006\u0093\u0001"}, d2 = {"Ld2/b;", "Ld2/i;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/compose/ui/platform/AndroidComposeView;", "view", "Lkotlin/Function0;", "Lc3/b;", "onContentCaptureSession", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function0;)V", "", "z", "()V", "Lg3/v;", "newNode", "Landroidx/compose/ui/platform/s2;", "oldNode", "y", "(Lg3/v;Landroidx/compose/ui/platform/s2;)V", "Landroidx/collection/r;", "Lg3/x;", "newSemanticsNodes", "g", "(Landroidx/collection/r;)V", "", "id", "", "newText", "A", "(ILjava/lang/String;)V", "F", "q", "index", "Lc3/d;", "C", "(Lg3/v;I)Lc3/d;", "Lkotlin/Function2;", "action", "j", "(Lg3/v;Lkotlin/jvm/functions/Function2;)V", "virtualId", "viewStructure", "e", "(ILc3/d;)V", "f", "(I)V", "p", "node", "D", "(ILg3/v;)V", "E", "(Lg3/v;)V", "G", "B", "m", "h", "Landroid/view/View;", "v", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "Landroidx/lifecycle/e0;", "owner", "onStart", "(Landroidx/lifecycle/e0;)V", "onStop", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "w", "t", "r", "", "virtualIds", "", "supportedFormats", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "s", "([J[ILjava/util/function/Consumer;)V", "contentCaptureManager", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", "response", "x", "(Ld2/b;Landroid/util/LongSparseArray;)V", "a", "Landroidx/compose/ui/platform/AndroidComposeView;", "l", "()Landroidx/compose/ui/platform/AndroidComposeView;", "b", "Lkotlin/jvm/functions/Function0;", "getOnContentCaptureSession", "()Lkotlin/jvm/functions/Function0;", "setOnContentCaptureSession", "(Lkotlin/jvm/functions/Function0;)V", "c", "Lc3/b;", "getContentCaptureSession$ui_release", "()Lc3/b;", "setContentCaptureSession$ui_release", "(Lc3/b;)V", "getContentCaptureSession$ui_release$annotations", "contentCaptureSession", "", "Ld2/g;", "Ljava/util/List;", "bufferedEvents", "", "J", "SendRecurringContentCaptureEventsIntervalMillis", "Ld2/b$b;", "Ld2/b$b;", "translateStatus", "", "Z", "currentSemanticsNodesInvalidated", "Lym0/g;", "Lym0/g;", "boundsUpdateChannel", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "getHandler$ui_release", "()Landroid/os/Handler;", "handler", "Landroidx/collection/r;", "k", "()Landroidx/collection/r;", "setCurrentSemanticsNodes$ui_release", "currentSemanticsNodes", "currentSemanticsNodesSnapshotTimestampMillis", "Landroidx/collection/j0;", "Landroidx/collection/j0;", "previousSemanticsNodes", "Landroidx/compose/ui/platform/s2;", "previousSemanticsRoot", "n", "checkingForSemanticsChanges", "Ljava/lang/Runnable;", "o", "Ljava/lang/Runnable;", "contentCaptureChangeChecker", "()Z", "isEnabled", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidContentCaptureManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager\n+ 2 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 7 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 8 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,665:1\n405#1,4:813\n409#1,5:818\n390#2,3:666\n354#2,6:669\n364#2,3:676\n367#2,2:680\n425#2:682\n370#2,6:683\n393#2:689\n425#2:693\n425#2:694\n390#2,3:701\n354#2,6:704\n364#2,3:711\n367#2,2:715\n370#2,6:770\n393#2:776\n382#2,4:782\n354#2,6:786\n364#2,3:793\n367#2,9:797\n386#2:806\n425#2:817\n397#2,3:833\n354#2,6:836\n364#2,3:843\n367#2,9:847\n400#2:856\n397#2,3:857\n354#2,6:860\n364#2,3:867\n367#2,9:871\n400#2:880\n397#2,3:881\n354#2,6:884\n364#2,3:891\n367#2,9:895\n400#2:904\n1399#3:675\n1270#3:679\n1399#3:710\n1270#3:714\n1399#3:731\n1270#3:735\n1399#3:755\n1270#3:759\n1399#3:792\n1270#3:796\n1399#3:842\n1270#3:846\n1399#3:866\n1270#3:870\n1399#3:890\n1270#3:894\n35#4,3:690\n39#4:700\n35#4,5:823\n35#4,5:828\n78#5,5:695\n78#5,5:717\n78#5,5:777\n365#6,3:722\n329#6,6:725\n339#6,3:732\n342#6,9:736\n368#6:745\n365#6,3:746\n329#6,6:749\n339#6,3:756\n342#6,9:760\n368#6:769\n57#7,6:807\n27#8,3:905\n27#8,5:908\n31#8:913\n*S KotlinDebug\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager\n*L\n397#1:813,4\n397#1:818,5\n225#1:666,3\n225#1:669,6\n225#1:676,3\n225#1:680,2\n226#1:682\n225#1:683,6\n225#1:689\n244#1:693\n245#1:694\n260#1:701,3\n260#1:704,6\n260#1:711,3\n260#1:715,2\n260#1:770,6\n260#1:776\n315#1:782,4\n315#1:786,6\n315#1:793,3\n315#1:797,9\n315#1:806\n398#1:817\n522#1:833,3\n522#1:836,6\n522#1:843,3\n522#1:847,9\n522#1:856\n531#1:857,3\n531#1:860,6\n531#1:867,3\n531#1:871,9\n531#1:880\n540#1:881,3\n540#1:884,6\n540#1:891,3\n540#1:895,9\n540#1:904\n225#1:675\n225#1:679\n260#1:710\n260#1:714\n271#1:731\n271#1:735\n281#1:755\n281#1:759\n315#1:792\n315#1:796\n522#1:842\n522#1:846\n531#1:866\n531#1:870\n540#1:890\n540#1:894\n242#1:690,3\n242#1:700\n451#1:823,5\n486#1:828,5\n248#1:695,5\n265#1:717,5\n308#1:777,5\n271#1:722,3\n271#1:725,6\n271#1:732,3\n271#1:736,9\n271#1:745\n281#1:746,3\n281#1:749,6\n281#1:756,3\n281#1:760,9\n281#1:769\n389#1:807,6\n134#1:905,3\n143#1:908,5\n134#1:913\n*E\n"})
public final class b implements i, DefaultLifecycleObserver, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f11012q = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final AndroidComposeView view;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function0<? extends c3.b> onContentCaptureSession;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private c3.b contentCaptureSession;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long currentSemanticsNodesSnapshotTimestampMillis;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private s2 previousSemanticsRoot;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean checkingForSemanticsChanges;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<ContentCaptureEvent> bufferedEvents = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long SendRecurringContentCaptureEventsIntervalMillis = 100;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private EnumC0143b translateStatus = EnumC0143b.SHOW_ORIGINAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean currentSemanticsNodesInvalidated = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ym0.g<Unit> boundsUpdateChannel = j.b(1, (ym0.a) null, (Function1) null, 6, (Object) null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private r<x> currentSemanticsNodes = s.b();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private j0<s2> previousSemanticsNodes = s.c();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Runnable contentCaptureChangeChecker = new Runnable() { // from class: d2.a
        @Override // java.lang.Runnable
        public final void run() {
            b.i(this.f11010a);
        }
    };

    /* JADX INFO: renamed from: d2.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Ld2/b$b;", "", "<init>", "(Ljava/lang/String;I)V", "SHOW_ORIGINAL", "SHOW_TRANSLATED", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private enum EnumC0143b {
        SHOW_ORIGINAL,
        SHOW_TRANSLATED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<EnumC0143b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u000b¨\u0006\u0016"}, d2 = {"Ld2/b$c;", "", "<init>", "()V", "Ld2/b;", "contentCaptureManager", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", "response", "", "b", "(Ld2/b;Landroid/util/LongSparseArray;)V", "", "virtualIds", "", "supportedFormats", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "c", "(Ld2/b;[J[ILjava/util/function/Consumer;)V", "d", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidContentCaptureManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager$ViewTranslationHelperMethods\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,665:1\n13437#2,2:666\n*S KotlinDebug\n*F\n+ 1 AndroidContentCaptureManager.android.kt\nandroidx/compose/ui/contentcapture/AndroidContentCaptureManager$ViewTranslationHelperMethods\n*L\n559#1:666,2\n*E\n"})
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final c f11028a = new c();

        private c() {
        }

        private final void b(b contentCaptureManager, LongSparseArray<ViewTranslationResponse> response) {
            TranslationResponseValue value;
            CharSequence text;
            x xVarB;
            v vVarB;
            AccessibilityAction accessibilityAction;
            Function1 function1A;
            int size = response.size();
            for (int i6 = 0; i6 < size; i6++) {
                long jKeyAt = response.keyAt(i6);
                ViewTranslationResponse viewTranslationResponseA = d2.e.a(response.get(jKeyAt));
                if (viewTranslationResponseA != null && (value = viewTranslationResponseA.getValue("android:text")) != null && (text = value.getText()) != null && (xVarB = contentCaptureManager.k().b((int) jKeyAt)) != null && (vVarB = xVarB.getSemanticsNode()) != null && (accessibilityAction = (AccessibilityAction) p.a(vVarB.getUnmergedConfig(), n.f11672a.A())) != null && (function1A = accessibilityAction.a()) != null) {
                    List list = null;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(b bVar, LongSparseArray longSparseArray) {
            f11028a.b(bVar, longSparseArray);
        }

        public final void c(@NotNull b contentCaptureManager, @NotNull long[] virtualIds, @NotNull int[] supportedFormats, @NotNull Consumer<ViewTranslationRequest> requestsCollector) {
            v vVarB;
            String strE;
            for (long j6 : virtualIds) {
                x xVarB = contentCaptureManager.k().b((int) j6);
                if (xVarB != null && (vVarB = xVarB.getSemanticsNode()) != null) {
                    d2.d.a();
                    ViewTranslationRequest.Builder builderA = d2.c.a(contentCaptureManager.getView().getAutofillId(), vVarB.getId());
                    List list = (List) p.a(vVarB.getUnmergedConfig(), a0.f11569a.J());
                    if (list != null && (strE = z3.b.e(list, "\n", null, null, 0, null, null, 62, null)) != null) {
                        List list2 = null;
                        builderA.setValue("android:text", TranslationRequestValue.forText(new j3.e(strE, list2, 2, list2)));
                        requestsCollector.accept(builderA.build());
                    }
                }
            }
        }

        public final void d(@NotNull final b contentCaptureManager, @NotNull final LongSparseArray<ViewTranslationResponse> response) {
            if (Build.VERSION.SDK_INT < 31) {
                return;
            }
            if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                b(contentCaptureManager, response);
            } else {
                contentCaptureManager.getView().post(new Runnable() { // from class: d2.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.c.e(contentCaptureManager, response);
                    }
                });
            }
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11029a;

        static {
            int[] iArr = new int[h.values().length];
            try {
                iArr[h.VIEW_APPEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h.VIEW_DISAPPEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f11029a = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.contentcapture.AndroidContentCaptureManager", f = "AndroidContentCaptureManager.android.kt", i = {}, l = {187, 196}, m = "boundsUpdatesEventLoop$ui_release", n = {}, s = {})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11030o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f11031p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f11033r;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11031p = obj;
            this.f11033r |= androidx.customview.widget.a.INVALID_ID;
            return b.this.d(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "index", "Lg3/v;", "child", "", "a", "(ILg3/v;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function2<Integer, v, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ s2 f11034l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ b f11035p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(s2 s2Var, b bVar) {
            super(2);
            this.f11034l = s2Var;
            this.f11035p = bVar;
        }

        public final void a(int i6, v vVar) {
            if (this.f11034l.getChildren().a(vVar.getId())) {
                return;
            }
            this.f11035p.D(i6, vVar);
            this.f11035p.q();
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) obj).intValue(), (v) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "i", "Lg3/v;", "child", "", "a", "(ILg3/v;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends Lambda implements Function2<Integer, v, Unit> {
        g() {
            super(2);
        }

        public final void a(int i6, v vVar) {
            b.this.D(i6, vVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) obj).intValue(), (v) obj2);
            return Unit.INSTANCE;
        }
    }

    public b(@NotNull AndroidComposeView androidComposeView, @NotNull Function0<? extends c3.b> function0) {
        this.view = androidComposeView;
        this.onContentCaptureSession = function0;
        this.previousSemanticsRoot = new s2(androidComposeView.getSemanticsOwner().d(), s.b());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void A(int id, String newText) throws KotlinNothingValueException {
        c3.b bVar = this.contentCaptureSession;
        if (bVar == null) {
            return;
        }
        AutofillId autofillIdB = bVar.b(id);
        if (autofillIdB != null) {
            bVar.f(autofillIdB, newText);
        } else {
            w2.a.c("Invalid content capture ID");
            throw new KotlinNothingValueException();
        }
    }

    private final void B() {
        AccessibilityAction accessibilityAction;
        Function1 function1A;
        r<x> rVarK = k();
        Object[] objArr = rVarK.values;
        long[] jArr = rVarK.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j6 = jArr[i6];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j6) < 128) {
                        o oVarY = ((x) objArr[(i6 << 3) + i8]).getSemanticsNode().getUnmergedConfig();
                        if (Intrinsics.areEqual(p.a(oVarY, a0.f11569a.v()), Boolean.FALSE) && (accessibilityAction = (AccessibilityAction) p.a(oVarY, n.f11672a.B())) != null && (function1A = accessibilityAction.a()) != null) {
                        }
                    }
                    j6 >>= 8;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length) {
                return;
            } else {
                i6++;
            }
        }
    }

    private final c3.d C(v vVar, int i6) {
        c3.a aVarA;
        AutofillId autofillIdA;
        String strE;
        c3.b bVar = this.contentCaptureSession;
        if (bVar == null || (aVarA = c3.c.a(this.view)) == null) {
            return null;
        }
        v vVarT = vVar.t();
        if (vVarT != null) {
            autofillIdA = bVar.b(vVarT.getId());
            if (autofillIdA == null) {
                return null;
            }
        } else {
            autofillIdA = aVarA.a();
        }
        c3.d dVarC = bVar.c(autofillIdA, vVar.getId());
        if (dVarC == null) {
            return null;
        }
        o oVarY = vVar.getUnmergedConfig();
        a0 a0Var = a0.f11569a;
        if (oVarY.g(a0Var.B())) {
            return null;
        }
        Bundle bundleA = dVarC.a();
        if (bundleA != null) {
            bundleA.putLong("android.view.contentcapture.EventTimestamp", this.currentSemanticsNodesSnapshotTimestampMillis);
            bundleA.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i6);
        }
        String str = (String) p.a(oVarY, a0Var.I());
        if (str != null) {
            dVarC.e(vVar.getId(), null, null, str);
        }
        if (((Boolean) p.a(oVarY, a0Var.w())) != null) {
            dVarC.b("android.widget.ViewGroup");
        }
        List list = (List) p.a(oVarY, a0Var.J());
        if (list != null) {
            dVarC.b("android.widget.TextView");
            dVarC.f(z3.b.e(list, "\n", null, null, 0, null, null, 62, null));
        }
        j3.e eVar = (j3.e) p.a(oVarY, a0Var.g());
        if (eVar != null) {
            dVarC.b("android.widget.EditText");
            dVarC.f(eVar);
        }
        List list2 = (List) p.a(oVarY, a0Var.d());
        if (list2 != null) {
            dVarC.c(z3.b.e(list2, "\n", null, null, 0, null, null, 62, null));
        }
        p002g3.j jVar = (p002g3.j) p.a(oVarY, a0Var.D());
        if (jVar != null && (strE = t2.e(jVar.getValue())) != null) {
            dVarC.b(strE);
        }
        TextLayoutResult b3VarC = t2.c(oVarY);
        if (b3VarC != null) {
            TextLayoutInput a3VarL = b3VarC.getLayoutInput();
            dVarC.g(x3.v.h(a3VarL.getStyle().l()) * a3VarL.getDensity().getDensity() * a3VarL.getDensity().getFontScale(), 0, 0, 0);
        }
        h2.g gVarJ = vVar.j();
        dVarC.d((int) gVarJ.getLeft(), (int) gVarJ.getTop(), 0, 0, (int) (gVarJ.getRight() - gVarJ.getLeft()), (int) (gVarJ.getBottom() - gVarJ.getTop()));
        return dVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(int index, v node) {
        if (o()) {
            G(node);
            e(node.getId(), C(node, index));
            j(node, new g());
        }
    }

    private final void E(v node) {
        if (o()) {
            f(node.getId());
            List<v> listV = node.v();
            int size = listV.size();
            for (int i6 = 0; i6 < size; i6++) {
                E(listV.get(i6));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005f A[LOOP:0: B:5:0x0017->B:15:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[EDGE_INSN: B:19:0x0062->B:16:0x0062 BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005f], SYNTHETIC] */
    private final void F() {
        this.previousSemanticsNodes.g();
        r<x> rVarK = k();
        int[] iArr = rVarK.keys;
        Object[] objArr = rVarK.values;
        long[] jArr = rVarK.metadata;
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
                            int i9 = (i6 << 3) + i8;
                            this.previousSemanticsNodes.r(iArr[i9], new s2(((x) objArr[i9]).getSemanticsNode(), k()));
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
        this.previousSemanticsRoot = new s2(this.view.getSemanticsOwner().d(), k());
    }

    private final void G(v node) {
        AccessibilityAction accessibilityAction;
        Function1 function1A;
        Function1 function1A2;
        o oVarY = node.getUnmergedConfig();
        Boolean bool = (Boolean) p.a(oVarY, a0.f11569a.v());
        if (this.translateStatus == EnumC0143b.SHOW_ORIGINAL && Intrinsics.areEqual(bool, Boolean.TRUE)) {
            AccessibilityAction accessibilityAction2 = (AccessibilityAction) p.a(oVarY, n.f11672a.B());
            if (accessibilityAction2 == null || (function1A2 = accessibilityAction2.a()) == null) {
                return;
            }
            return;
        }
        if (this.translateStatus != EnumC0143b.SHOW_TRANSLATED || !Intrinsics.areEqual(bool, Boolean.FALSE) || (accessibilityAction = (AccessibilityAction) p.a(oVarY, n.f11672a.B())) == null || (function1A = accessibilityAction.a()) == null) {
            return;
        }
    }

    private final void e(int virtualId, c3.d viewStructure) {
        if (viewStructure == null) {
            return;
        }
        this.bufferedEvents.add(new ContentCaptureEvent(virtualId, this.currentSemanticsNodesSnapshotTimestampMillis, h.VIEW_APPEAR, viewStructure));
    }

    private final void f(int virtualId) {
        this.bufferedEvents.add(new ContentCaptureEvent(virtualId, this.currentSemanticsNodesSnapshotTimestampMillis, h.VIEW_DISAPPEAR, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void g(r<x> newSemanticsNodes) throws KotlinNothingValueException {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j6;
        char c6;
        long j7;
        int i6;
        v vVar;
        int i7;
        v vVar2;
        long j8;
        int i8;
        long[] jArr3;
        r<x> rVar = newSemanticsNodes;
        int[] iArr3 = rVar.keys;
        long[] jArr4 = rVar.metadata;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i9 = 0;
        while (true) {
            long j9 = jArr4[i9];
            char c7 = 7;
            long j10 = -9187201950435737472L;
            if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8;
                int i11 = 8 - ((~(i9 - length)) >>> 31);
                int i12 = 0;
                while (i12 < i11) {
                    if ((j9 & 255) < 128) {
                        int i13 = iArr3[(i9 << 3) + i12];
                        c6 = c7;
                        s2 s2VarB = this.previousSemanticsNodes.b(i13);
                        x xVarB = rVar.b(i13);
                        v vVarB = xVarB != null ? xVarB.getSemanticsNode() : null;
                        if (vVarB == null) {
                            w2.a.c("no value for specified key");
                            throw new KotlinNothingValueException();
                        }
                        if (s2VarB == null) {
                            t0<f0<?>, Object> t0VarO = vVarB.getUnmergedConfig().o();
                            j7 = j10;
                            Object[] objArr = t0VarO.keys;
                            long[] jArr5 = t0VarO.metadata;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                int i14 = 0;
                                int i15 = i10;
                                while (true) {
                                    long j11 = jArr5[i14];
                                    iArr2 = iArr3;
                                    if ((((~j11) << c6) & j11 & j7) != j7) {
                                        int i16 = 8 - ((~(i14 - length2)) >>> 31);
                                        int i17 = 0;
                                        while (i17 < i16) {
                                            if ((j11 & 255) < 128) {
                                                i8 = i17;
                                                f0 f0Var = (f0) objArr[(i14 << 3) + i17];
                                                a0 a0Var = a0.f11569a;
                                                jArr3 = jArr4;
                                                if (Intrinsics.areEqual(f0Var, a0Var.J())) {
                                                    List list = (List) p.a(vVarB.getUnmergedConfig(), a0Var.J());
                                                    A(vVarB.getId(), String.valueOf(list != null ? (j3.e) CollectionsKt.firstOrNull(list) : null));
                                                }
                                            } else {
                                                i8 = i17;
                                                jArr3 = jArr4;
                                            }
                                            j11 >>= i15;
                                            i17 = i8 + 1;
                                            jArr4 = jArr3;
                                        }
                                        jArr2 = jArr4;
                                        if (i16 != i15) {
                                            break;
                                        }
                                    } else {
                                        jArr2 = jArr4;
                                    }
                                    if (i14 == length2) {
                                        break;
                                    }
                                    i14++;
                                    iArr3 = iArr2;
                                    jArr4 = jArr2;
                                    i15 = 8;
                                }
                            } else {
                                iArr2 = iArr3;
                                jArr2 = jArr4;
                            }
                        } else {
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            j7 = j10;
                            t0<f0<?>, Object> t0VarO2 = vVarB.getUnmergedConfig().o();
                            Object[] objArr2 = t0VarO2.keys;
                            long[] jArr6 = t0VarO2.metadata;
                            int length3 = jArr6.length - 2;
                            if (length3 >= 0) {
                                int i18 = 0;
                                while (true) {
                                    long j12 = jArr6[i18];
                                    long[] jArr7 = jArr6;
                                    Object[] objArr3 = objArr2;
                                    if ((((~j12) << c6) & j12 & j7) != j7) {
                                        int i19 = 8 - ((~(i18 - length3)) >>> 31);
                                        int i20 = 0;
                                        while (i20 < i19) {
                                            if ((j12 & 255) < 128) {
                                                i7 = i20;
                                                f0 f0Var2 = (f0) objArr3[(i18 << 3) + i20];
                                                a0 a0Var2 = a0.f11569a;
                                                vVar2 = vVarB;
                                                if (Intrinsics.areEqual(f0Var2, a0Var2.J())) {
                                                    List list2 = (List) p.a(s2VarB.getUnmergedConfig(), a0Var2.J());
                                                    j3.e eVar = list2 != null ? (j3.e) CollectionsKt.firstOrNull(list2) : null;
                                                    j8 = j9;
                                                    List list3 = (List) p.a(vVar2.getUnmergedConfig(), a0Var2.J());
                                                    j3.e eVar2 = list3 != null ? (j3.e) CollectionsKt.firstOrNull(list3) : null;
                                                    if (!Intrinsics.areEqual(eVar, eVar2)) {
                                                        A(vVar2.getId(), String.valueOf(eVar2));
                                                    }
                                                }
                                                j12 >>= 8;
                                                i20 = i7 + 1;
                                                vVarB = vVar2;
                                                j9 = j8;
                                            } else {
                                                i7 = i20;
                                                vVar2 = vVarB;
                                            }
                                            j8 = j9;
                                            j12 >>= 8;
                                            i20 = i7 + 1;
                                            vVarB = vVar2;
                                            j9 = j8;
                                        }
                                        vVar = vVarB;
                                        j6 = j9;
                                        if (i19 != 8) {
                                            break;
                                        }
                                    } else {
                                        vVar = vVarB;
                                        j6 = j9;
                                    }
                                    if (i18 == length3) {
                                        break;
                                    }
                                    i18++;
                                    objArr2 = objArr3;
                                    jArr6 = jArr7;
                                    vVarB = vVar;
                                    j9 = j6;
                                }
                            }
                            i6 = 8;
                        }
                        j6 = j9;
                        i6 = 8;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr4;
                        j6 = j9;
                        c6 = c7;
                        j7 = j10;
                        i6 = i10;
                    }
                    j9 = j6 >> i6;
                    i12++;
                    rVar = newSemanticsNodes;
                    i10 = i6;
                    c7 = c6;
                    j10 = j7;
                    iArr3 = iArr2;
                    jArr4 = jArr2;
                }
                iArr = iArr3;
                jArr = jArr4;
                if (i11 != i10) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr4;
            }
            if (i9 == length) {
                return;
            }
            i9++;
            rVar = newSemanticsNodes;
            iArr3 = iArr;
            jArr4 = jArr;
        }
    }

    private final void h() {
        AccessibilityAction accessibilityAction;
        Function0 function0A;
        r<x> rVarK = k();
        Object[] objArr = rVarK.values;
        long[] jArr = rVarK.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j6 = jArr[i6];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j6) < 128) {
                        o oVarY = ((x) objArr[(i6 << 3) + i8]).getSemanticsNode().getUnmergedConfig();
                        if (p.a(oVarY, a0.f11569a.v()) != null && (accessibilityAction = (AccessibilityAction) p.a(oVarY, n.f11672a.a())) != null && (function0A = accessibilityAction.a()) != null) {
                        }
                    }
                    j6 >>= 8;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length) {
                return;
            } else {
                i6++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(b bVar) {
        if (bVar.o()) {
            Trace.beginSection("ContentCapture:changeChecker");
            try {
                r1.p(bVar.view, false, 1, null);
                bVar.z();
                Trace.beginSection("ContentCapture:sendAppearEvents");
                try {
                    bVar.y(bVar.view.getSemanticsOwner().d(), bVar.previousSemanticsRoot);
                    Unit unit = Unit.INSTANCE;
                    Trace.endSection();
                    bVar.g(bVar.k());
                    bVar.F();
                    bVar.checkingForSemanticsChanges = false;
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    private final void j(v vVar, Function2<? super Integer, ? super v, Unit> function2) {
        List<v> listV = vVar.v();
        int size = listV.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            v vVar2 = listV.get(i7);
            if (k().a(vVar2.getId())) {
                function2.invoke(Integer.valueOf(i6), vVar2);
                i6++;
            }
        }
    }

    private final void m() {
        AccessibilityAction accessibilityAction;
        Function1 function1A;
        r<x> rVarK = k();
        Object[] objArr = rVarK.values;
        long[] jArr = rVarK.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j6 = jArr[i6];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j6) < 128) {
                        o oVarY = ((x) objArr[(i6 << 3) + i8]).getSemanticsNode().getUnmergedConfig();
                        if (Intrinsics.areEqual(p.a(oVarY, a0.f11569a.v()), Boolean.TRUE) && (accessibilityAction = (AccessibilityAction) p.a(oVarY, n.f11672a.B())) != null && (function1A = accessibilityAction.a()) != null) {
                        }
                    }
                    j6 >>= 8;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length) {
                return;
            } else {
                i6++;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void p() throws NoWhenBranchMatchedException {
        c3.b bVar = this.contentCaptureSession;
        if (bVar == null || this.bufferedEvents.isEmpty()) {
            return;
        }
        List<ContentCaptureEvent> list = this.bufferedEvents;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ContentCaptureEvent contentCaptureEvent = list.get(i6);
            int i7 = d.f11029a[contentCaptureEvent.getType().ordinal()];
            if (i7 == 1) {
                c3.d structureCompat = contentCaptureEvent.getStructureCompat();
                if (structureCompat != null) {
                    bVar.d(structureCompat.h());
                }
            } else {
                if (i7 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                AutofillId autofillIdB = bVar.b(contentCaptureEvent.getId());
                if (autofillIdB != null) {
                    bVar.e(autofillIdB);
                }
            }
        }
        bVar.a();
        this.bufferedEvents.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q() {
        this.boundsUpdateChannel.e(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void y(v newNode, s2 oldNode) throws KotlinNothingValueException {
        j(newNode, new f(oldNode, this));
        List<v> listV = newNode.v();
        int size = listV.size();
        for (int i6 = 0; i6 < size; i6++) {
            v vVar = listV.get(i6);
            if (k().a(vVar.getId()) && this.previousSemanticsNodes.a(vVar.getId())) {
                s2 s2VarB = this.previousSemanticsNodes.b(vVar.getId());
                if (s2VarB == null) {
                    w2.a.c("node not present in pruned tree before this change");
                    throw new KotlinNothingValueException();
                }
                y(vVar, s2VarB);
            }
        }
    }

    private final void z() {
        j0<s2> j0Var = this.previousSemanticsNodes;
        int[] iArr = j0Var.keys;
        long[] jArr = j0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j6 = jArr[i6];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j6) < 128) {
                        int i9 = iArr[(i6 << 3) + i8];
                        if (!k().a(i9)) {
                            f(i9);
                            q();
                        }
                    }
                    j6 >>= 8;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length) {
                return;
            } else {
                i6++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
    
        if (kotlinx.coroutines.z0.b(r5, r0) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0083 -> B:13:0x002f). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(@NotNull Continuation<? super Unit> continuation) {
        e eVar;
        ym0.i it;
        ym0.i iVar;
        Object objB;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i6 = eVar.f11033r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                eVar.f11033r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object obj = eVar.f11031p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = eVar.f11033r;
        if (i7 == 0) {
            ResultKt.throwOnFailure(obj);
            it = this.boundsUpdateChannel.iterator();
            eVar.f11030o = it;
            eVar.f11033r = 1;
            objB = it.b(eVar);
            if (objB != coroutine_suspended) {
                iVar = it;
                obj = objB;
                if (!((Boolean) obj).booleanValue()) {
                    return Unit.INSTANCE;
                }
                iVar.next();
                if (o()) {
                    p();
                }
                if (!this.checkingForSemanticsChanges) {
                    this.checkingForSemanticsChanges = true;
                    this.handler.post(this.contentCaptureChangeChecker);
                }
                long j6 = this.SendRecurringContentCaptureEventsIntervalMillis;
                eVar.f11030o = iVar;
                eVar.f11033r = 2;
            }
            return coroutine_suspended;
        }
        if (i7 == 1) {
            iVar = (ym0.i) eVar.f11030o;
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            iVar.next();
            if (o()) {
                p();
            }
            if (!this.checkingForSemanticsChanges) {
                this.checkingForSemanticsChanges = true;
                this.handler.post(this.contentCaptureChangeChecker);
            }
            long j7 = this.SendRecurringContentCaptureEventsIntervalMillis;
            eVar.f11030o = iVar;
            eVar.f11033r = 2;
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iVar = (ym0.i) eVar.f11030o;
            ResultKt.throwOnFailure(obj);
        }
        it = iVar;
        eVar.f11030o = it;
        eVar.f11033r = 1;
        objB = it.b(eVar);
        if (objB != coroutine_suspended) {
            iVar = it;
            obj = objB;
            if (!((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            iVar.next();
            if (o()) {
                p();
            }
            if (!this.checkingForSemanticsChanges) {
                this.checkingForSemanticsChanges = true;
                this.handler.post(this.contentCaptureChangeChecker);
            }
            long j8 = this.SendRecurringContentCaptureEventsIntervalMillis;
            eVar.f11030o = iVar;
            eVar.f11033r = 2;
        }
        return coroutine_suspended;
    }

    @NotNull
    public final r<x> k() {
        if (this.currentSemanticsNodesInvalidated) {
            this.currentSemanticsNodesInvalidated = false;
            this.currentSemanticsNodes = z.a(this.view.getSemanticsOwner(), -1);
            this.currentSemanticsNodesSnapshotTimestampMillis = System.currentTimeMillis();
        }
        return this.currentSemanticsNodes;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final AndroidComposeView getView() {
        return this.view;
    }

    public final boolean o() {
        return i.INSTANCE.a() && this.contentCaptureSession != null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onStart(@NotNull e0 owner) throws NoWhenBranchMatchedException {
        this.contentCaptureSession = (c3.b) this.onContentCaptureSession.invoke();
        D(-1, this.view.getSemanticsOwner().d());
        p();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onStop(@NotNull e0 owner) throws NoWhenBranchMatchedException {
        E(this.view.getSemanticsOwner().d());
        p();
        this.contentCaptureSession = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NotNull View v5) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NotNull View v5) {
        this.handler.removeCallbacks(this.contentCaptureChangeChecker);
        this.contentCaptureSession = null;
    }

    public final void r() {
        this.translateStatus = EnumC0143b.SHOW_ORIGINAL;
        h();
    }

    public final void s(@NotNull long[] virtualIds, @NotNull int[] supportedFormats, @NotNull Consumer<ViewTranslationRequest> requestsCollector) {
        c.f11028a.c(this, virtualIds, supportedFormats, requestsCollector);
    }

    public final void t() {
        this.translateStatus = EnumC0143b.SHOW_ORIGINAL;
        m();
    }

    public final void u() {
        this.currentSemanticsNodesInvalidated = true;
        if (o()) {
            q();
        }
    }

    public final void v() {
        this.currentSemanticsNodesInvalidated = true;
        if (!o() || this.checkingForSemanticsChanges) {
            return;
        }
        this.checkingForSemanticsChanges = true;
        this.handler.post(this.contentCaptureChangeChecker);
    }

    public final void w() {
        this.translateStatus = EnumC0143b.SHOW_TRANSLATED;
        B();
    }

    public final void x(@NotNull b contentCaptureManager, @NotNull LongSparseArray<ViewTranslationResponse> response) {
        c.f11028a.d(contentCaptureManager, response);
    }
}
