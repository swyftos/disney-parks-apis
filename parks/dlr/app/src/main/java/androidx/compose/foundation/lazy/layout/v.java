package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import androidx.compose.foundation.j0;
import androidx.compose.ui.layout.g0;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005k0.o1;
import p005k0.p1;
import p005k0.q1;
import p005k0.r1;
import p005k0.t1;
import p005k0.x;
import p008n1.x3;
import z2.j2;
import z2.k2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001:\u0001\"B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJH\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u0015¢\u0006\u0002\b\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\n*\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010(R(\u0010/\u001a\u00020\u00138\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010(\u0012\u0004\b.\u0010\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00060"}, d2 = {"Landroidx/compose/foundation/lazy/layout/v;", "", "Lk0/u;", "itemContentFactory", "Landroidx/compose/ui/layout/g0;", "subcomposeLayoutState", "Lk0/r1;", "executor", "<init>", "(Lk0/u;Landroidx/compose/ui/layout/g0;Lk0/r1;)V", "", "g", "()V", "", "index", "Lx3/b;", "constraints", "Lk0/o1;", "prefetchMetrics", "", "isHighPriority", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/layout/j$c;", "Lkotlin/ExtensionFunctionType;", "onItemPremeasured", "Landroidx/compose/foundation/lazy/layout/j$b;", "h", "(IJLk0/o1;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/j$b;", "Lk0/p1;", "request", "e", "(Lk0/r1;Lk0/p1;Z)V", "d", "(ILk0/o1;)Lk0/p1;", "a", "Lk0/u;", "b", "Landroidx/compose/ui/layout/g0;", "c", "Lk0/r1;", "Z", "isStateActive", "f", "()Z", "setShouldPauseBetweenPrecompositionAndPremeasure$foundation_release", "(Z)V", "getShouldPauseBetweenPrecompositionAndPremeasure$foundation_release$annotations", "shouldPauseBetweenPrecompositionAndPremeasure", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p005k0.u itemContentFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g0 subcomposeLayoutState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final r1 executor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isStateActive = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean shouldPauseBetweenPrecompositionAndPremeasure;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0083\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u00017B<\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0019\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fBF\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0019\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0013\u0010 \u001a\u00020\u0016*\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J-\u0010'\u001a\u00020\u000b*\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J!\u0010)\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010\u001dJ\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u001bJ\u0019\u0010/\u001a\f\u0018\u00010-R\u00060\u0000R\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u0010\u001dJ\u000f\u00102\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u0010\u001dJ\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u00020\u0004H\u0016¢\u0006\u0004\b5\u00106J\u0013\u00107\u001a\u00020\u0016*\u00020\u001fH\u0016¢\u0006\u0004\b7\u0010!J\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010@R'\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\b\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010MR\u0016\u0010O\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010MR\u0016\u0010P\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010MR\u0018\u0010S\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010T\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010MR \u0010V\u001a\f\u0018\u00010-R\u00060\u0000R\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010UR\u0016\u0010W\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010MR\u0016\u0010\u0019\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010XR\u0016\u0010Z\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010XR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010XR\u0016\u0010]\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010MR\u0014\u0010_\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010^R\u0014\u0010`\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010=¨\u0006a"}, d2 = {"Landroidx/compose/foundation/lazy/layout/v$a;", "Landroidx/compose/foundation/lazy/layout/j$b;", "Lk0/p1;", "Landroidx/compose/foundation/lazy/layout/j$c;", "", "index", "Lk0/o1;", "prefetchMetrics", "Lk0/t1;", "priorityPrefetchScheduler", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "onItemPremeasured", "<init>", "(Landroidx/compose/foundation/lazy/layout/v;ILk0/o1;Lk0/t1;Lkotlin/jvm/functions/Function1;)V", "Lx3/b;", "constraints", "(Landroidx/compose/foundation/lazy/layout/v;IJLk0/o1;Lk0/t1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "available", "average", "", "t", "(JJ)Z", "availableTimeNanos", "q", "(J)V", "u", "()V", "h", "Lk0/q1;", "i", "(Lk0/q1;)Z", "", "key", "contentType", "Lk0/c;", "averages", "o", "(Lk0/q1;Ljava/lang/Object;Ljava/lang/Object;Lk0/c;)V", "m", "(Ljava/lang/Object;Ljava/lang/Object;)V", "l", "n", "Landroidx/compose/foundation/lazy/layout/v$a$a;", "Landroidx/compose/foundation/lazy/layout/v;", "r", "()Landroidx/compose/foundation/lazy/layout/v$a$a;", "cancel", "d", "placeableIndex", "Lx3/r;", "c", "(I)J", "a", "", "toString", "()Ljava/lang/String;", "I", "j", "()I", "b", "Lk0/o1;", "Lk0/t1;", "Lkotlin/jvm/functions/Function1;", "e", "Lx3/b;", "premeasureConstraints", "Landroidx/compose/ui/layout/g0$b;", "f", "Landroidx/compose/ui/layout/g0$b;", "precomposeHandle", "Landroidx/compose/ui/layout/g0$a;", "g", "Landroidx/compose/ui/layout/g0$a;", "pausedPrecomposition", "Z", "isMeasured", "isCanceled", "isApplied", "k", "Ljava/lang/Object;", "keyUsedForComposition", "hasResolvedNestedPrefetches", "Landroidx/compose/foundation/lazy/layout/v$a$a;", "nestedPrefetchController", "isUrgent", "J", "p", "elapsedTimeNanos", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "startTime", "pauseRequested", "()Z", "isComposed", "placeablesCount", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyLayoutPrefetchState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,982:1\n27#2,5:983\n27#2,5:988\n27#2,5:993\n27#2,5:998\n27#2,5:1003\n27#2,5:1008\n97#3,4:1013\n97#3,4:1018\n97#3,4:1022\n109#3,5:1026\n109#3,5:1031\n1#4:1017\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl\n*L\n605#1:983,5\n654#1:988,5\n660#1:993,5\n674#1:998,5\n687#1:1003,5\n718#1:1008,5\n795#1:1013,4\n810#1:1018,4\n814#1:1022,4\n817#1:1026,5\n827#1:1031,5\n*E\n"})
    final class a implements j.b, p1, j.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int index;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final o1 prefetchMetrics;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private final t1 priorityPrefetchScheduler;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private final Function1<j.c, Unit> onItemPremeasured;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private x3.b premeasureConstraints;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private g0.b precomposeHandle;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private g0.a pausedPrecomposition;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private boolean isMeasured;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private boolean isCanceled;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private boolean isApplied;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private Object keyUsedForComposition;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private boolean hasResolvedNestedPrefetches;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private C0038a nestedPrefetchController;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private boolean isUrgent;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private long availableTimeNanos;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private long elapsedTimeNanos;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private long startTime;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private boolean pauseRequested;

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.v$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\"\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\"\u0010\u001e\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c\"\u0004\b\u001a\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/lazy/layout/v$a$a;", "", "", "Landroidx/compose/foundation/lazy/layout/j;", "states", "<init>", "(Landroidx/compose/foundation/lazy/layout/v$a;Ljava/util/List;)V", "Lk0/q1;", "", "nestedPrefetchCount", "", "isUrgent", "c", "(Lk0/q1;IZ)Z", "a", "()I", "b", "Ljava/util/List;", "", "Lk0/p1;", "[Ljava/util/List;", "requestsByState", "I", "stateIndex", "d", "requestIndex", "e", "Z", "()Z", "(Z)V", "executedNestedPrefetch", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nLazyLayoutPrefetchState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,982:1\n97#2,4:983\n51#2,4:987\n27#3,3:991\n31#3:999\n27#3,5:1000\n35#4,5:994\n35#4,5:1005\n35#4,5:1010\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController\n*L\n857#1:983,4\n869#1:987,4\n876#1:991,3\n876#1:999\n881#1:1000,5\n877#1:994,5\n924#1:1005,5\n933#1:1010,5\n*E\n"})
        private final class C0038a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            @NotNull
            private final List<j> states;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            @NotNull
            private final List<p1>[] requestsByState;

            /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
            private int stateIndex;

            /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
            private int requestIndex;

            /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
            private boolean executedNestedPrefetch;

            public C0038a(List<j> list) {
                this.states = list;
                this.requestsByState = new List[list.size()];
                if (list.isEmpty()) {
                    g0.e.a("NestedPrefetchController shouldn't be created with no states");
                }
            }

            public final int a() {
                List<j> list = this.states;
                int size = list.size();
                int iMin = Integer.MAX_VALUE;
                for (int i6 = 0; i6 < size; i6++) {
                    iMin = Math.min(iMin, list.get(i6).getIdealNestedPrefetchCount());
                }
                if (iMin == Integer.MAX_VALUE) {
                    return 0;
                }
                return iMin;
            }

            public final int b() {
                List<j> list = this.states;
                int size = list.size();
                int iMin = Integer.MAX_VALUE;
                for (int i6 = 0; i6 < size; i6++) {
                    iMin = Math.min(iMin, list.get(i6).getLastNumberOfNestedPrefetchItems());
                }
                if (iMin == Integer.MAX_VALUE) {
                    return 0;
                }
                return iMin;
            }

            public final boolean c(@NotNull q1 q1Var, int i6, boolean z5) {
                if (this.stateIndex >= this.states.size()) {
                    return false;
                }
                if (a.this.isCanceled) {
                    g0.e.c("Should not execute nested prefetch on canceled request");
                }
                if (j0.isAutomaticNestedPrefetchEnabled) {
                    Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                    try {
                        List<j> list = this.states;
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            list.get(i7).l(i6);
                        }
                        Unit unit = Unit.INSTANCE;
                        Trace.endSection();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                Trace.beginSection("compose:lazy:prefetch:nested");
                while (this.stateIndex < this.states.size()) {
                    try {
                        if (this.requestsByState[this.stateIndex] == null) {
                            if (q1Var.a() <= 0) {
                                Trace.endSection();
                                return true;
                            }
                            List<p1>[] listArr = this.requestsByState;
                            int i8 = this.stateIndex;
                            listArr[i8] = this.states.get(i8).b();
                        }
                        List<p1> list2 = this.requestsByState[this.stateIndex];
                        Intrinsics.checkNotNull(list2);
                        while (this.requestIndex < list2.size()) {
                            p1 p1Var = list2.get(this.requestIndex);
                            if (z5) {
                                a aVar = p1Var instanceof a ? (a) p1Var : null;
                                if (aVar != null) {
                                    aVar.d();
                                }
                            }
                            this.executedNestedPrefetch = true;
                            if (p1Var.a(q1Var)) {
                                Trace.endSection();
                                return true;
                            }
                            this.requestIndex++;
                        }
                        this.requestIndex = 0;
                        this.stateIndex++;
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                Trace.endSection();
                return false;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final boolean getExecutedNestedPrefetch() {
                return this.executedNestedPrefetch;
            }

            public final void e(boolean z5) {
                this.executedNestedPrefetch = z5;
            }
        }

        public /* synthetic */ a(v vVar, int i6, long j6, o1 o1Var, t1 t1Var, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
            this(vVar, i6, j6, o1Var, t1Var, function1);
        }

        private final void h() {
            g0.a aVar = this.pausedPrecomposition;
            if (aVar != null) {
                aVar.cancel();
            }
            this.pausedPrecomposition = null;
            g0.b bVar = this.precomposeHandle;
            if (bVar != null) {
                bVar.dispose();
            }
            this.precomposeHandle = null;
            this.nestedPrefetchController = null;
        }

        private final boolean i(q1 q1Var) {
            z3.a.a("compose:lazy:prefetch:execute:item", getIndex());
            x xVar = (x) v.this.itemContentFactory.d().invoke();
            if (!this.isCanceled) {
                int itemCount = xVar.getItemCount();
                int index = getIndex();
                if (index >= 0 && index < itemCount) {
                    Object objC = xVar.c(getIndex());
                    Object obj = this.keyUsedForComposition;
                    if (obj != null && !Intrinsics.areEqual(objC, obj)) {
                        h();
                        return false;
                    }
                    Object objE = xVar.e(getIndex());
                    p005k0.c cVarA = this.prefetchMetrics.a(objE);
                    boolean zK = k();
                    q(q1Var.a());
                    if (!k()) {
                        if (j0.isPausableCompositionInPrefetchEnabled) {
                            if (t(this.availableTimeNanos, cVarA.getResumeTimeNanos() + cVarA.getPauseTimeNanos())) {
                                Trace.beginSection("compose:lazy:prefetch:compose");
                                try {
                                    o(q1Var, objC, objE, cVarA);
                                    Unit unit = Unit.INSTANCE;
                                    Trace.endSection();
                                } catch (Throwable th) {
                                    Trace.endSection();
                                    throw th;
                                }
                            }
                        } else if (t(this.availableTimeNanos, cVarA.getCompositionTimeNanos())) {
                            Trace.beginSection("compose:lazy:prefetch:compose");
                            try {
                                m(objC, objE);
                                Unit unit2 = Unit.INSTANCE;
                                Trace.endSection();
                                u();
                                cVarA.k(this.elapsedTimeNanos);
                            } catch (Throwable th2) {
                                Trace.endSection();
                                throw th2;
                            }
                        }
                        if (!k()) {
                            return true;
                        }
                    }
                    if (this.pausedPrecomposition != null) {
                        if (!t(this.availableTimeNanos, cVarA.getApplyTimeNanos())) {
                            return true;
                        }
                        Trace.beginSection("compose:lazy:prefetch:apply");
                        try {
                            l();
                            Unit unit3 = Unit.INSTANCE;
                            Trace.endSection();
                            u();
                            cVarA.j(this.elapsedTimeNanos);
                        } catch (Throwable th3) {
                            Trace.endSection();
                            throw th3;
                        }
                    }
                    if (!this.hasResolvedNestedPrefetches) {
                        if (this.availableTimeNanos <= 0) {
                            return true;
                        }
                        Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                        try {
                            this.nestedPrefetchController = r();
                            this.hasResolvedNestedPrefetches = true;
                            Unit unit4 = Unit.INSTANCE;
                            Trace.endSection();
                        } catch (Throwable th4) {
                            Trace.endSection();
                            throw th4;
                        }
                    }
                    C0038a c0038a = this.nestedPrefetchController;
                    if (c0038a != null ? c0038a.c(q1Var, cVarA.getNestedPrefetchCount(), this.isUrgent) : false) {
                        return true;
                    }
                    C0038a c0038a2 = this.nestedPrefetchController;
                    if (c0038a2 != null && c0038a2.getExecutedNestedPrefetch()) {
                        u();
                        z3.a.a("compose:lazy:prefetch:execute:item", getIndex());
                        C0038a c0038a3 = this.nestedPrefetchController;
                        if (c0038a3 != null) {
                            c0038a3.e(false);
                        }
                    }
                    x3.b bVar = this.premeasureConstraints;
                    if (!this.isMeasured && bVar != null) {
                        if ((v.this.getShouldPauseBetweenPrecompositionAndPremeasure() && !zK) || !t(this.availableTimeNanos, cVarA.getMeasureTimeNanos())) {
                            return true;
                        }
                        Trace.beginSection("compose:lazy:prefetch:measure");
                        try {
                            n(bVar.getValue());
                            Unit unit5 = Unit.INSTANCE;
                            Trace.endSection();
                            u();
                            cVarA.l(this.elapsedTimeNanos);
                            Function1<j.c, Unit> function1 = this.onItemPremeasured;
                            if (function1 != null) {
                                function1.invoke(this);
                            }
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                    C0038a c0038a4 = this.nestedPrefetchController;
                    if (j0.isAutomaticNestedPrefetchEnabled && this.isMeasured && this.hasResolvedNestedPrefetches && c0038a4 != null) {
                        int iA = c0038a4.a();
                        cVarA.m(iA);
                        if (c0038a4.b() < iA) {
                            cVarA.c();
                        }
                    }
                    return false;
                }
            }
            h();
            return false;
        }

        private final boolean k() {
            g0.a aVar;
            return this.isApplied || ((aVar = this.pausedPrecomposition) != null && aVar.getIsComplete());
        }

        private final void l() {
            g0.a aVar = this.pausedPrecomposition;
            if (aVar == null) {
                throw new IllegalArgumentException("Nothing to apply!");
            }
            this.precomposeHandle = aVar.apply();
            this.pausedPrecomposition = null;
            this.isApplied = true;
        }

        private final void m(Object key, Object contentType) {
            if (!(this.precomposeHandle == null)) {
                g0.e.a("Request was already composed!");
            }
            Function2<p008n1.m, Integer, Unit> function2B = v.this.itemContentFactory.b(getIndex(), key, contentType);
            this.keyUsedForComposition = key;
            this.precomposeHandle = v.this.subcomposeLayoutState.j(key, function2B);
            this.isApplied = true;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        private final void n(long constraints) throws KotlinNothingValueException {
            if (this.isCanceled) {
                g0.e.a("Callers should check whether the request is still valid before calling performMeasure()");
            }
            if (this.isMeasured) {
                g0.e.a("Request was already measured!");
            }
            this.isMeasured = true;
            g0.b bVar = this.precomposeHandle;
            if (bVar == null) {
                g0.e.b("performComposition() must be called before performMeasure()");
                throw new KotlinNothingValueException();
            }
            int iB = bVar.b();
            for (int i6 = 0; i6 < iB; i6++) {
                bVar.d(i6, constraints);
            }
        }

        private final void o(q1 q1Var, Object obj, Object obj2, final p005k0.c cVar) {
            g0.a aVarD = this.pausedPrecomposition;
            if (aVarD == null) {
                v vVar = v.this;
                aVarD = vVar.subcomposeLayoutState.d(obj, vVar.itemContentFactory.b(getIndex(), obj, obj2));
                this.pausedPrecomposition = aVarD;
                this.keyUsedForComposition = obj;
            }
            this.pauseRequested = false;
            while (!aVarD.getIsComplete() && !this.pauseRequested) {
                aVarD.b(new x3() { // from class: androidx.compose.foundation.lazy.layout.u
                    @Override // p008n1.x3
                    public final boolean a() {
                        return v.a.p(this.f4150a, cVar);
                    }
                });
            }
            u();
            if (this.pauseRequested) {
                cVar.n(this.elapsedTimeNanos);
            } else {
                cVar.o(this.elapsedTimeNanos);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean p(a aVar, p005k0.c cVar) {
            if (!aVar.pauseRequested) {
                aVar.u();
                cVar.o(aVar.elapsedTimeNanos);
                aVar.pauseRequested = !aVar.t(aVar.availableTimeNanos, cVar.getResumeTimeNanos() + cVar.getPauseTimeNanos());
            }
            return aVar.pauseRequested;
        }

        private final void q(long availableTimeNanos) {
            this.availableTimeNanos = availableTimeNanos;
            this.startTime = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
            this.elapsedTimeNanos = 0L;
            z3.a.a("compose:lazy:prefetch:available_time_nanos", availableTimeNanos);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        private final C0038a r() throws KotlinNothingValueException {
            g0.b bVar = this.precomposeHandle;
            if (bVar == null) {
                g0.e.b("Should precompose before resolving nested prefetch states");
                throw new KotlinNothingValueException();
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            bVar.a("androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", new Function1() { // from class: androidx.compose.foundation.lazy.layout.t
                public final Object invoke(Object obj) {
                    return v.a.s(objectRef, (k2) obj);
                }
            });
            List list = (List) objectRef.element;
            if (list != null) {
                return new C0038a(list);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j2 s(Ref.ObjectRef objectRef, k2 k2Var) {
            Intrinsics.checkNotNull(k2Var, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
            j jVarM2 = ((w) k2Var).getPrefetchState();
            List listMutableListOf = (List) objectRef.element;
            if (listMutableListOf != null) {
                listMutableListOf.add(jVarM2);
            } else {
                listMutableListOf = CollectionsKt.mutableListOf(new j[]{jVarM2});
            }
            objectRef.element = listMutableListOf;
            return j2.SkipSubtreeAndContinueTraversal;
        }

        private final boolean t(long available, long average) {
            if (this.isUrgent) {
                average = 0;
            }
            return available > average;
        }

        private final void u() {
            long j6 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
            long j7 = Duration.getInWholeNanoseconds-impl(TimeSource.Monotonic.ValueTimeMark.minus-6eNON_k(j6, this.startTime));
            this.elapsedTimeNanos = j7;
            long j8 = this.availableTimeNanos - j7;
            this.availableTimeNanos = j8;
            this.startTime = j6;
            z3.a.a("compose:lazy:prefetch:available_time_nanos", j8);
        }

        @Override // p005k0.p1
        public boolean a(@NotNull q1 q1Var) {
            boolean zI;
            if (!v.this.isStateActive) {
                return false;
            }
            if (this.isUrgent) {
                Trace.beginSection("compose:lazy:prefetch:execute:urgent");
                try {
                    zI = i(q1Var);
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } else {
                zI = i(q1Var);
            }
            z3.a.a("compose:lazy:prefetch:execute:item", -1L);
            return zI;
        }

        @Override // androidx.compose.foundation.lazy.layout.j.c
        public int b() {
            g0.b bVar = this.precomposeHandle;
            if (bVar != null) {
                return bVar.b();
            }
            return 0;
        }

        @Override // androidx.compose.foundation.lazy.layout.j.c
        public long c(int placeableIndex) {
            g0.b bVar = this.precomposeHandle;
            return bVar != null ? bVar.c(placeableIndex) : x3.r.INSTANCE.a();
        }

        @Override // androidx.compose.foundation.lazy.layout.j.b
        public void cancel() {
            if (this.isCanceled) {
                return;
            }
            this.isCanceled = true;
            h();
        }

        @Override // androidx.compose.foundation.lazy.layout.j.b
        public void d() {
            this.isUrgent = true;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public int getIndex() {
            return this.index;
        }

        @NotNull
        public String toString() {
            return "HandleAndRequestImpl { index = " + getIndex() + ", constraints = " + this.premeasureConstraints + ", isComposed = " + k() + ", isMeasured = " + this.isMeasured + ", isCanceled = " + this.isCanceled + " }";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull int i6, @Nullable o1 o1Var, @Nullable t1 t1Var, Function1<? super j.c, Unit> function1) {
            this.index = i6;
            this.prefetchMetrics = o1Var;
            this.priorityPrefetchScheduler = t1Var;
            this.onItemPremeasured = function1;
            this.startTime = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
        }

        private a(v vVar, int i6, long j6, o1 o1Var, t1 t1Var, Function1<? super j.c, Unit> function1) {
            this(i6, o1Var, t1Var, function1);
            this.premeasureConstraints = x3.b.a(j6);
        }
    }

    public v(@NotNull p005k0.u uVar, @NotNull g0 g0Var, @NotNull r1 r1Var) {
        this.itemContentFactory = uVar;
        this.subcomposeLayoutState = g0Var;
        this.executor = r1Var;
    }

    @NotNull
    public final p1 d(int index, @NotNull o1 prefetchMetrics) {
        r1 r1Var = this.executor;
        return new a(index, prefetchMetrics, r1Var instanceof t1 ? (t1) r1Var : null, null);
    }

    public final void e(@NotNull r1 r1Var, @NotNull p1 p1Var, boolean z5) {
        if (!(r1Var instanceof t1)) {
            r1Var.a(p1Var);
        } else if (z5) {
            ((t1) r1Var).c(p1Var);
        } else {
            ((t1) r1Var).b(p1Var);
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShouldPauseBetweenPrecompositionAndPremeasure() {
        return this.shouldPauseBetweenPrecompositionAndPremeasure;
    }

    public final void g() {
        this.isStateActive = false;
    }

    @NotNull
    public final j.b h(int index, long constraints, @NotNull o1 prefetchMetrics, boolean isHighPriority, @Nullable Function1<? super j.c, Unit> onItemPremeasured) {
        r1 r1Var = this.executor;
        a aVar = new a(this, index, constraints, prefetchMetrics, r1Var instanceof t1 ? (t1) r1Var : null, onItemPremeasured, null);
        e(this.executor, aVar, isHighPriority);
        z3.a.a("compose:lazy:schedule_prefetch:index", index);
        return aVar;
    }
}
