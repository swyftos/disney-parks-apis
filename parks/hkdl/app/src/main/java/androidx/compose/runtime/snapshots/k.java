package androidx.compose.runtime.snapshots;

import androidx.collection.h1;
import androidx.collection.p0;
import androidx.collection.t0;
import androidx.collection.u0;
import androidx.collection.y0;
import androidx.compose.runtime.d0;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import p008k1.b2;
import p008k1.k0;
import p008k1.l3;
import s1.j0;
import v1.a0;
import v1.z;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001*B0\u0012'\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001c\u001a\u00020\u001b\"\b\b\u0000\u0010\u0019*\u00020\u00012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJA\u0010!\u001a\u00020\u0004\"\b\b\u0000\u0010\u0019*\u00020\u00012\u0006\u0010\u001e\u001a\u00028\u00002\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0001¢\u0006\u0004\b#\u0010$J0\u0010&\u001a\u00020\u00042!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u000b0\u0002¢\u0006\u0004\b&\u0010\nJ\r\u0010'\u001a\u00020\u0004¢\u0006\u0004\b'\u0010\u000fJ\r\u0010(\u001a\u00020\u0004¢\u0006\u0004\b(\u0010\u000fJ\r\u0010)\u001a\u00020\u0004¢\u0006\u0004\b)\u0010\u000fR5\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R(\u00100\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010,j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001`-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R,\u00107\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0010\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u0004048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00106R \u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010+R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001b0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010;R\u0018\u0010?\u001a\u00060\u0001j\u0002`=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010AR\u0016\u0010C\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00102R\u0018\u0010E\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010DR\u0016\u0010H\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010G¨\u0006I"}, d2 = {"Landroidx/compose/runtime/snapshots/k;", "", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", "name", "callback", "onChangedExecutor", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "i", "()Z", "o", "()V", "", "set", "d", "(Ljava/util/Set;)V", "m", "()Ljava/util/Set;", "", "n", "()Ljava/lang/Void;", "T", "onChanged", "Landroidx/compose/runtime/snapshots/k$a;", "j", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/k$a;", "scope", "onValueChangedForScope", "block", "k", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "g", "(Ljava/lang/Object;)V", "predicate", "h", "q", "r", "f", "a", "Lkotlin/jvm/functions/Function1;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/internal/AtomicReference;", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "pendingChanges", "c", "Z", "sendingNotifications", "Lkotlin/Function2;", "Landroidx/compose/runtime/snapshots/g;", "Lkotlin/jvm/functions/Function2;", "applyObserver", "e", "readObserver", "Lm1/c;", "Lm1/c;", "observedScopeMaps", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "observedScopeMapsLock", "Lv1/c;", "Lv1/c;", "applyUnsubscribe", "isPaused", "Landroidx/compose/runtime/snapshots/k$a;", "currentMap", "", "J", "currentMapThreadId", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotStateObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n*L\n1#1,601:1\n183#1:611\n184#1:621\n187#1:652\n188#1:669\n187#1:670\n188#1:687\n183#1:688\n184#1:698\n1107#2:602\n1085#2,2:603\n25#3,5:605\n33#3:610\n33#3:612\n33#3:622\n33#3:631\n33#3:647\n33#3:653\n33#3:671\n33#3:689\n33#3:708\n33#3:717\n424#4,8:613\n424#4,8:623\n742#4,15:632\n742#4,15:654\n742#4,15:672\n424#4,8:690\n348#4,7:699\n643#4,2:706\n424#4,8:709\n34#5,4:648\n*S KotlinDebug\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver\n*L\n71#1:611\n71#1:621\n282#1:652\n282#1:669\n293#1:670\n293#1:687\n320#1:688\n320#1:698\n174#1:602\n174#1:603,2\n175#1:605,5\n65#1:610\n71#1:612\n183#1:622\n187#1:631\n226#1:647\n282#1:653\n293#1:671\n320#1:689\n85#1:708\n165#1:717\n71#1:613,8\n183#1:623,8\n187#1:632,15\n282#1:654,15\n293#1:672,15\n320#1:690,8\n331#1:699,7\n334#1:706,2\n89#1:709,8\n233#1:648,4\n*E\n"})
public final class k {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f4773l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Function1<Function0<Unit>, Unit> onChangedExecutor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean sendingNotifications;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private v1.c applyUnsubscribe;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean isPaused;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private a currentMap;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<Object> pendingChanges = new AtomicReference<>(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Function2<Set<? extends Object>, g, Unit> applyObserver = new Function2() { // from class: v1.t
        public final Object invoke(Object obj, Object obj2) {
            return androidx.compose.runtime.snapshots.k.e(this.f22295a, (Set) obj, (androidx.compose.runtime.snapshots.g) obj2);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Function1<Object, Unit> readObserver = new Function1() { // from class: v1.u
        public final Object invoke(Object obj) {
            return androidx.compose.runtime.snapshots.k.l(this.f22296a, obj);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final m1.c<a> observedScopeMaps = new m1.c<>(new a[16], 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Object observedScopeMapsLock = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long currentMapThreadId = -1;

    @Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J5\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0011J7\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0001¢\u0006\u0004\b\u001a\u0010\u0011J0\u0010\u001f\u001a\u00020\u00032!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u001d0\u0002¢\u0006\u0004\b\u001f\u0010\u0006J\r\u0010 \u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0003¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u00020\u001d2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010$¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u00032\n\u0010)\u001a\u0006\u0012\u0002\b\u00030(¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0003¢\u0006\u0004\b,\u0010#R#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00103R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00105R \u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00107R&\u0010:\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00107R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010<R\u001e\u0010@\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030(0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010?R\u0017\u0010E\u001a\u00020A8\u0006¢\u0006\f\n\u0004\b\u0018\u0010B\u001a\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00105R$\u0010G\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\b\u0012\u0006\u0012\u0002\b\u00030(068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00107R<\u0010K\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030(\u0012\u0006\u0012\u0004\u0018\u00010\u00010Hj\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030(\u0012\u0006\u0012\u0004\u0018\u00010\u0001`I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010J¨\u0006L"}, d2 = {"Landroidx/compose/runtime/snapshots/k$a;", "", "Lkotlin/Function1;", "", "onChanged", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "value", "", "currentToken", "currentScope", "Landroidx/collection/p0;", "recordedValues", "l", "(Ljava/lang/Object;ILjava/lang/Object;Landroidx/collection/p0;)V", "scope", "d", "(Ljava/lang/Object;)V", "m", "(Ljava/lang/Object;Ljava/lang/Object;)V", "k", "readObserver", "Lkotlin/Function0;", "block", "i", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "e", "Lkotlin/ParameterName;", "name", "", "predicate", "n", "g", "()Z", "c", "()V", "", "changes", "j", "(Ljava/util/Set;)Z", "Landroidx/compose/runtime/h;", "derivedState", "o", "(Landroidx/compose/runtime/h;)V", "h", "a", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/Object;", "Landroidx/collection/p0;", "currentScopeReads", "I", "Lm1/g;", "Landroidx/collection/t0;", "valueToScopes", "Landroidx/collection/t0;", "scopeToValues", "Landroidx/collection/u0;", "Landroidx/collection/u0;", "invalidated", "Lm1/c;", "Lm1/c;", "statesToReread", "Lk1/k0;", "Lk1/k0;", "getDerivedStateObserver", "()Lk1/k0;", "derivedStateObserver", "deriveStateScopeCount", "dependencyToDerivedStates", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "recordedDerivedStateValues", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnapshotStateObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n+ 6 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 8 ObjectIntMap.kt\nandroidx/collection/MutableObjectIntMap\n+ 9 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 10 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 11 ScatterSetWrapper.kt\nandroidx/compose/runtime/collection/ScatterSetWrapperKt\n+ 12 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 13 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 14 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 15 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,601:1\n1107#2:602\n1085#2,2:603\n403#3,3:605\n367#3,6:608\n377#3,3:615\n380#3,2:619\n383#3,6:622\n406#3:628\n367#3,6:640\n377#3,3:647\n380#3,2:651\n383#3,6:657\n395#3,4:664\n367#3,6:668\n377#3,3:675\n380#3,9:679\n399#3:688\n395#3,4:704\n367#3,6:708\n377#3,3:715\n380#3,9:719\n399#3:728\n1399#4:614\n1270#4:618\n1399#4:646\n1270#4:650\n1399#4:674\n1270#4:678\n1399#4:696\n1270#4:700\n1399#4:714\n1270#4:718\n1399#4:752\n1270#4:756\n1399#4:776\n1270#4:780\n1399#4:799\n1270#4:803\n1399#4:842\n1270#4:846\n1399#4:878\n1270#4:882\n1399#4:916\n1270#4:920\n1399#4:939\n1270#4:943\n1399#4:982\n1270#4:986\n1399#4:1018\n1270#4:1022\n1399#4:1064\n1270#4:1068\n1399#4:1093\n1270#4:1097\n57#5:621\n57#5:629\n57#5:759\n390#6,6:630\n396#6,2:637\n44#7:636\n519#7:1039\n424#7,8:1040\n775#8:639\n777#8,4:653\n781#8:663\n842#9:689\n844#9:703\n845#9,3:729\n848#9:738\n329#10,6:690\n339#10,3:697\n342#10,2:701\n345#10,6:732\n41#11,3:739\n46#11:904\n48#11:1038\n231#12,3:742\n200#12,7:745\n211#12,3:753\n214#12,2:757\n231#12,3:766\n200#12,7:769\n211#12,3:777\n214#12,2:781\n231#12,3:789\n200#12,7:792\n211#12,3:800\n214#12,9:804\n234#12:813\n217#12,6:818\n234#12:824\n231#12,3:832\n200#12,7:835\n211#12,3:843\n214#12,9:847\n234#12:856\n231#12,3:868\n200#12,7:871\n211#12,3:879\n214#12,9:883\n234#12:892\n217#12,6:897\n234#12:903\n231#12,3:906\n200#12,7:909\n211#12,3:917\n214#12,2:921\n231#12,3:929\n200#12,7:932\n211#12,3:940\n214#12,9:944\n234#12:953\n217#12,6:958\n234#12:964\n231#12,3:972\n200#12,7:975\n211#12,3:983\n214#12,9:987\n234#12:996\n231#12,3:1008\n200#12,7:1011\n211#12,3:1019\n214#12,9:1023\n234#12:1032\n231#12,3:1054\n200#12,7:1057\n211#12,3:1065\n214#12,2:1069\n217#12,6:1072\n234#12:1078\n231#12,3:1083\n200#12,7:1086\n211#12,3:1094\n214#12,9:1098\n234#12:1107\n67#13,6:760\n67#13,6:783\n75#13,4:814\n75#13:825\n67#13,6:826\n75#13,4:857\n78#13:861\n67#13,6:862\n75#13,4:893\n67#13,6:923\n75#13,4:954\n75#13:965\n67#13,6:966\n75#13,4:997\n78#13:1001\n67#13,6:1002\n75#13,4:1033\n67#13,6:1048\n75#13,4:1079\n1863#14:905\n1864#14:1037\n1#15:1071\n*S KotlinDebug\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap\n*L\n369#1:602\n369#1:603,2\n435#1:605,3\n435#1:608,6\n435#1:615,3\n435#1:619,2\n435#1:622,6\n435#1:628\n476#1:640,6\n476#1:647,3\n476#1:651,2\n476#1:657,6\n488#1:664,4\n488#1:668,6\n488#1:675,3\n488#1:679,9\n488#1:688\n496#1:704,4\n496#1:708,6\n496#1:715,3\n496#1:719,9\n496#1:728\n435#1:614\n435#1:618\n476#1:646\n476#1:650\n488#1:674\n488#1:678\n493#1:696\n493#1:700\n496#1:714\n496#1:718\n533#1:752\n533#1:756\n540#1:776\n540#1:780\n552#1:799\n552#1:803\n552#1:842\n552#1:846\n563#1:878\n563#1:882\n540#1:916\n540#1:920\n552#1:939\n552#1:943\n552#1:982\n552#1:986\n563#1:1018\n563#1:1022\n581#1:1064\n581#1:1068\n596#1:1093\n596#1:1097\n437#1:621\n445#1:629\n534#1:759\n463#1:630,6\n463#1:637,2\n463#1:636\n569#1:1039\n570#1:1040,8\n476#1:639\n476#1:653,4\n476#1:663\n493#1:689\n493#1:703\n493#1:729,3\n493#1:738\n493#1:690,6\n493#1:697,3\n493#1:701,2\n493#1:732,6\n533#1:739,3\n533#1:904\n533#1:1038\n533#1:742,3\n533#1:745,7\n533#1:753,3\n533#1:757,2\n540#1:766,3\n540#1:769,7\n540#1:777,3\n540#1:781,2\n552#1:789,3\n552#1:792,7\n552#1:800,3\n552#1:804,9\n552#1:813\n540#1:818,6\n540#1:824\n552#1:832,3\n552#1:835,7\n552#1:843,3\n552#1:847,9\n552#1:856\n563#1:868,3\n563#1:871,7\n563#1:879,3\n563#1:883,9\n563#1:892\n533#1:897,6\n533#1:903\n540#1:906,3\n540#1:909,7\n540#1:917,3\n540#1:921,2\n552#1:929,3\n552#1:932,7\n552#1:940,3\n552#1:944,9\n552#1:953\n540#1:958,6\n540#1:964\n552#1:972,3\n552#1:975,7\n552#1:983,3\n552#1:987,9\n552#1:996\n563#1:1008,3\n563#1:1011,7\n563#1:1019,3\n563#1:1023,9\n563#1:1032\n581#1:1054,3\n581#1:1057,7\n581#1:1065,3\n581#1:1069,2\n581#1:1072,6\n581#1:1078\n596#1:1083,3\n596#1:1086,7\n596#1:1094,3\n596#1:1098,9\n596#1:1107\n540#1:760,6\n552#1:783,6\n552#1:814,4\n540#1:825\n552#1:826,6\n552#1:857,4\n540#1:861\n563#1:862,6\n563#1:893,4\n552#1:923,6\n552#1:954,4\n540#1:965\n552#1:966,6\n552#1:997,4\n540#1:1001\n563#1:1002,6\n563#1:1033,4\n581#1:1048,6\n581#1:1079,4\n533#1:905\n533#1:1037\n*E\n"})
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Function1<Object, Unit> onChanged;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private Object currentScope;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private p0<Object> currentScopeReads;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private int deriveStateScopeCount;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private int currentToken = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final t0<Object, Object> valueToScopes = m1.g.d(null, 1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final t0<Object, p0<Object>> scopeToValues = new t0<>(0, 1, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final u0<Object> invalidated = new u0<>(0, 1, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final m1.c<androidx.compose.runtime.h<?>> statesToReread = new m1.c<>(new androidx.compose.runtime.h[16], 0);

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final k0 derivedStateObserver = new C0058a();

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private final t0<Object, Object> dependencyToDerivedStates = m1.g.d(null, 1, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private final HashMap<androidx.compose.runtime.h<?>, Object> recordedDerivedStateValues = new HashMap<>();

        /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.k$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/runtime/snapshots/k$a$a", "Lk1/k0;", "Landroidx/compose/runtime/h;", "derivedState", "", "b", "(Landroidx/compose/runtime/h;)V", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0058a implements k0 {
            C0058a() {
            }

            @Override // p008k1.k0
            public void a(androidx.compose.runtime.h<?> derivedState) {
                a.this.deriveStateScopeCount--;
            }

            @Override // p008k1.k0
            public void b(androidx.compose.runtime.h<?> derivedState) {
                a.this.deriveStateScopeCount++;
            }
        }

        public a(Function1<Object, Unit> function1) {
            this.onChanged = function1;
        }

        private final void d(Object scope) {
            int i6 = this.currentToken;
            p0<Object> p0Var = this.currentScopeReads;
            if (p0Var == null) {
                return;
            }
            long[] jArr = p0Var.metadata;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i7 = 0;
            while (true) {
                long j6 = jArr[i7];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    for (int i9 = 0; i9 < i8; i9++) {
                        if ((255 & j6) < 128) {
                            int i10 = (i7 << 3) + i9;
                            Object obj = p0Var.keys[i10];
                            boolean z6 = p0Var.values[i10] != i6;
                            if (z6) {
                                m(scope, obj);
                            }
                            if (z6) {
                                p0Var.s(i10);
                            }
                        }
                        j6 >>= 8;
                    }
                    if (i8 != 8) {
                        return;
                    }
                }
                if (i7 == length) {
                    return;
                } else {
                    i7++;
                }
            }
        }

        private final void l(Object value, int currentToken, Object currentScope, p0<Object> recordedValues) {
            int i6;
            int i7;
            int i8;
            if (this.deriveStateScopeCount > 0) {
                return;
            }
            int iQ = recordedValues.q(value, currentToken, -1);
            int i9 = 2;
            if (!(value instanceof androidx.compose.runtime.h) || iQ == currentToken) {
                i6 = 2;
                i7 = -1;
            } else {
                androidx.compose.runtime.h.a aVarZ = ((androidx.compose.runtime.h) value).z();
                this.recordedDerivedStateValues.put(value, aVarZ.a());
                y0<z> y0VarB = aVarZ.b();
                t0<Object, Object> t0Var = this.dependencyToDerivedStates;
                m1.g.h(t0Var, value);
                Object[] objArr = y0VarB.keys;
                long[] jArr = y0VarB.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j6 = jArr[i10];
                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            int i12 = 0;
                            while (i12 < i11) {
                                if ((j6 & 255) < 128) {
                                    i8 = i9;
                                    z zVar = (z) objArr[(i10 << 3) + i12];
                                    if (zVar instanceof a0) {
                                        ((a0) zVar).D(e.a(i8));
                                    }
                                    m1.g.a(t0Var, zVar, value);
                                } else {
                                    i8 = i9;
                                }
                                j6 >>= 8;
                                i12++;
                                i9 = i8;
                            }
                            i6 = i9;
                            if (i11 != 8) {
                                break;
                            }
                        } else {
                            i6 = i9;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i10++;
                        i9 = i6;
                    }
                } else {
                    i6 = 2;
                }
                i7 = -1;
            }
            if (iQ == i7) {
                if (value instanceof a0) {
                    ((a0) value).D(e.a(i6));
                }
                m1.g.a(this.valueToScopes, value, currentScope);
            }
        }

        private final void m(Object scope, Object value) {
            m1.g.g(this.valueToScopes, value, scope);
            if (!(value instanceof androidx.compose.runtime.h) || m1.g.e(this.valueToScopes, value)) {
                return;
            }
            m1.g.h(this.dependencyToDerivedStates, value);
            this.recordedDerivedStateValues.remove(value);
        }

        public final void c() {
            m1.g.b(this.valueToScopes);
            this.scopeToValues.k();
            m1.g.b(this.dependencyToDerivedStates);
            this.recordedDerivedStateValues.clear();
        }

        public final void e(Object scope) {
            p0<Object> p0VarU = this.scopeToValues.u(scope);
            if (p0VarU == null) {
                return;
            }
            Object[] objArr = p0VarU.keys;
            int[] iArr = p0VarU.values;
            long[] jArr = p0VarU.metadata;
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
                            int i9 = (i6 << 3) + i8;
                            Object obj = objArr[i9];
                            int i10 = iArr[i9];
                            m(scope, obj);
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

        public final Function1<Object, Unit> f() {
            return this.onChanged;
        }

        public final boolean g() {
            return this.scopeToValues.i();
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0042 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:15:0x0044 A[LOOP:0: B:5:0x000f->B:15:0x0044, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:19:0x0047 A[EDGE_INSN: B:19:0x0047->B:16:0x0047 BREAK  A[LOOP:0: B:5:0x000f->B:15:0x0044], SYNTHETIC] */
        public final void h() {
            u0<Object> u0Var = this.invalidated;
            Function1<Object, Unit> function1 = this.onChanged;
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
                                function1.invoke(objArr[(i6 << 3) + i8]);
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

        public final void i(Object scope, Function1<Object, Unit> readObserver, Function0<Unit> block) {
            Object obj = this.currentScope;
            p0<Object> p0Var = this.currentScopeReads;
            int i6 = this.currentToken;
            this.currentScope = scope;
            this.currentScopeReads = this.scopeToValues.e(scope);
            if (this.currentToken == -1) {
                this.currentToken = Long.hashCode(j.M().getSnapshotId());
            }
            k0 k0Var = this.derivedStateObserver;
            m1.c<k0> cVarC = d0.c();
            try {
                cVarC.c(k0Var);
                g.INSTANCE.g(readObserver, null, block);
                cVarC.u(cVarC.getSize() - 1);
                Object obj2 = this.currentScope;
                Intrinsics.checkNotNull(obj2);
                d(obj2);
                this.currentScope = obj;
                this.currentScopeReads = p0Var;
                this.currentToken = i6;
            } catch (Throwable th) {
                cVarC.u(cVarC.getSize() - 1);
                throw th;
            }
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0245  */
        /* JADX WARN: Code duplicated, block: B:122:0x02a8 A[DONT_INVERT, PHI: r11
  0x02a8: PHI (r11v52 boolean) = (r11v51 boolean), (r11v53 boolean) binds: [B:113:0x0280, B:121:0x02a6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:123:0x02aa A[LOOP:6: B:112:0x0276->B:123:0x02aa, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:181:0x0403 A[PHI: r13
  0x0403: PHI (r13v7 boolean) = (r13v6 boolean), (r13v8 boolean) binds: [B:172:0x03d6, B:180:0x0401] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:184:0x0409 A[LOOP:14: B:171:0x03c9->B:184:0x0409, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:186:0x0415  */
        /* JADX WARN: Code duplicated, block: B:220:0x04cb A[DONT_INVERT, PHI: r11
  0x04cb: PHI (r11v15 boolean) = (r11v14 boolean), (r11v16 boolean) binds: [B:211:0x04a3, B:219:0x04c9] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:221:0x04cd A[LOOP:18: B:210:0x0499->B:221:0x04cd, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:225:0x04dd  */
        /* JADX WARN: Code duplicated, block: B:265:0x0162 A[EDGE_INSN: B:265:0x0162->B:61:0x0162 BREAK  A[LOOP:4: B:46:0x010c->B:58:0x0148], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:270:0x02b1 A[EDGE_INSN: B:270:0x02b1->B:125:0x02b1 BREAK  A[LOOP:6: B:112:0x0276->B:123:0x02aa], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:275:0x023c A[EDGE_INSN: B:275:0x023c->B:100:0x023c BREAK  A[LOOP:8: B:87:0x0201->B:98:0x0235], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:289:0x0417 A[EDGE_INSN: B:289:0x0417->B:187:0x0417 BREAK  A[LOOP:14: B:171:0x03c9->B:184:0x0409], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:297:0x04d4 A[EDGE_INSN: B:297:0x04d4->B:223:0x04d4 BREAK  A[LOOP:18: B:210:0x0499->B:221:0x04cd], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x0146 A[DONT_INVERT, PHI: r37
  0x0146: PHI (r37v5 boolean) = (r37v4 boolean), (r37v6 boolean) binds: [B:47:0x011a, B:56:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:58:0x0148 A[LOOP:4: B:46:0x010c->B:58:0x0148, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:60:0x015c  */
        /* JADX WARN: Code duplicated, block: B:97:0x0233 A[DONT_INVERT, PHI: r11
  0x0233: PHI (r11v63 boolean) = (r11v62 boolean), (r11v64 boolean) binds: [B:88:0x020b, B:96:0x0231] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:98:0x0235 A[LOOP:8: B:87:0x0201->B:98:0x0235, LOOP_END] */
        public final boolean j(Set<? extends Object> changes) {
            boolean z6;
            Iterator it;
            t0<Object, Object> t0Var;
            Object objE;
            long[] jArr;
            Object[] objArr;
            Iterator it2;
            t0<Object, Object> t0Var2;
            long[] jArr2;
            Object[] objArr2;
            long j6;
            long[] jArr3;
            Object[] objArr3;
            String str;
            int i6;
            Object[] objArr4;
            String str2;
            int i7;
            int i8;
            long j7;
            int i9;
            int i10;
            Object obj;
            Object obj2;
            String str3;
            Object obj3;
            int i11;
            long j8;
            int i12;
            t0<Object, Object> t0Var3 = this.dependencyToDerivedStates;
            HashMap<androidx.compose.runtime.h<?>, Object> map = this.recordedDerivedStateValues;
            t0<Object, Object> t0Var4 = this.valueToScopes;
            u0<Object> u0Var = this.invalidated;
            String str4 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
            int i13 = 8;
            if (changes instanceof m1.e) {
                h1 h1VarC = ((m1.e) changes).c();
                Object[] objArr5 = h1VarC.elements;
                long[] jArr4 = h1VarC.metadata;
                int length = jArr4.length - 2;
                if (length >= 0) {
                    int i14 = 0;
                    z6 = false;
                    while (true) {
                        long j9 = jArr4[i14];
                        if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i15 = 8 - ((~(i14 - length)) >>> 31);
                            int i16 = 0;
                            while (i16 < i15) {
                                if ((j9 & 255) < 128) {
                                    int i17 = i13;
                                    Object obj4 = objArr5[(i14 << 3) + i16];
                                    if (obj4 instanceof a0) {
                                        objArr4 = objArr5;
                                        if (!((a0) obj4).C(e.a(2))) {
                                            str2 = str4;
                                            i7 = length;
                                            i8 = i14;
                                            j7 = j9;
                                            i9 = i15;
                                        }
                                        i10 = 8;
                                    } else {
                                        objArr4 = objArr5;
                                    }
                                    if (m1.g.e(t0Var3, obj4)) {
                                        Object objE2 = t0Var3.e(obj4);
                                        if (objE2 == null) {
                                            str2 = str4;
                                            obj2 = obj4;
                                            i7 = length;
                                            i8 = i14;
                                            j7 = j9;
                                            i9 = i15;
                                        } else if (objE2 instanceof u0) {
                                            u0 u0Var2 = (u0) objE2;
                                            Object[] objArr6 = u0Var2.elements;
                                            long[] jArr5 = u0Var2.metadata;
                                            int length2 = jArr5.length - 2;
                                            if (length2 >= 0) {
                                                j7 = j9;
                                                int i18 = 0;
                                                boolean z7 = z6;
                                                while (true) {
                                                    long j10 = jArr5[i18];
                                                    i7 = length;
                                                    i8 = i14;
                                                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                                        int i20 = 0;
                                                        while (i20 < i19) {
                                                            if ((j10 & 255) < 128) {
                                                                i11 = i20;
                                                                androidx.compose.runtime.h<?> hVar = (androidx.compose.runtime.h) objArr6[(i18 << 3) + i20];
                                                                Intrinsics.checkNotNull(hVar, str4);
                                                                j8 = j10;
                                                                Object obj5 = map.get(hVar);
                                                                l3<?> l3VarB = hVar.b();
                                                                if (l3VarB == null) {
                                                                    l3VarB = d0.q();
                                                                }
                                                                boolean z8 = z7;
                                                                if (l3VarB.a(hVar.z().a(), obj5)) {
                                                                    str3 = str4;
                                                                    obj3 = obj4;
                                                                    i12 = i15;
                                                                    this.statesToReread.c(hVar);
                                                                    z7 = z8;
                                                                } else {
                                                                    Object objE3 = t0Var4.e(hVar);
                                                                    if (objE3 == null) {
                                                                        str3 = str4;
                                                                        obj3 = obj4;
                                                                        i12 = i15;
                                                                        z7 = z8;
                                                                    } else if (objE3 instanceof u0) {
                                                                        u0 u0Var3 = (u0) objE3;
                                                                        Object[] objArr7 = u0Var3.elements;
                                                                        long[] jArr6 = u0Var3.metadata;
                                                                        int length3 = jArr6.length - 2;
                                                                        if (length3 >= 0) {
                                                                            i12 = i15;
                                                                            int i21 = 0;
                                                                            while (true) {
                                                                                long j11 = jArr6[i21];
                                                                                str3 = str4;
                                                                                obj3 = obj4;
                                                                                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                                    if (i21 != length3) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    i21++;
                                                                                    str4 = str3;
                                                                                    obj4 = obj3;
                                                                                    i17 = 8;
                                                                                } else {
                                                                                    int i22 = 8 - ((~(i21 - length3)) >>> 31);
                                                                                    for (int i23 = 0; i23 < i22; i23++) {
                                                                                        if ((j11 & 255) < 128) {
                                                                                            u0Var.h(objArr7[(i21 << 3) + i23]);
                                                                                            z8 = true;
                                                                                        }
                                                                                        j11 >>= i17;
                                                                                    }
                                                                                    if (i22 != i17) {
                                                                                        break;
                                                                                    }
                                                                                    if (i21 != length3) {
                                                                                        break;
                                                                                    }
                                                                                    i21++;
                                                                                    str4 = str3;
                                                                                    obj4 = obj3;
                                                                                    i17 = 8;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            str3 = str4;
                                                                            obj3 = obj4;
                                                                            i12 = i15;
                                                                        }
                                                                        z7 = z8;
                                                                    } else {
                                                                        str3 = str4;
                                                                        obj3 = obj4;
                                                                        i12 = i15;
                                                                        u0Var.h(objE3);
                                                                        z7 = true;
                                                                    }
                                                                    Unit unit = Unit.INSTANCE;
                                                                }
                                                            } else {
                                                                str3 = str4;
                                                                obj3 = obj4;
                                                                i11 = i20;
                                                                j8 = j10;
                                                                i12 = i15;
                                                            }
                                                            j10 = j8 >> 8;
                                                            i20 = i11 + 1;
                                                            i17 = 8;
                                                            i15 = i12;
                                                            str4 = str3;
                                                            obj4 = obj3;
                                                        }
                                                        str2 = str4;
                                                        obj2 = obj4;
                                                        boolean z9 = z7;
                                                        i9 = i15;
                                                        if (i19 != i17) {
                                                            z6 = z9;
                                                            break;
                                                        }
                                                        z7 = z9;
                                                    } else {
                                                        str2 = str4;
                                                        obj2 = obj4;
                                                        i9 = i15;
                                                    }
                                                    if (i18 == length2) {
                                                        z6 = z7;
                                                        break;
                                                    }
                                                    i18++;
                                                    length = i7;
                                                    i14 = i8;
                                                    i15 = i9;
                                                    str4 = str2;
                                                    obj4 = obj2;
                                                    i17 = 8;
                                                }
                                            } else {
                                                str2 = str4;
                                                obj2 = obj4;
                                                i7 = length;
                                                i8 = i14;
                                                j7 = j9;
                                                i9 = i15;
                                            }
                                        } else {
                                            str2 = str4;
                                            obj2 = obj4;
                                            i7 = length;
                                            i8 = i14;
                                            j7 = j9;
                                            i9 = i15;
                                            androidx.compose.runtime.h<?> hVar2 = (androidx.compose.runtime.h) objE2;
                                            Object obj6 = map.get(hVar2);
                                            l3<?> l3VarB2 = hVar2.b();
                                            if (l3VarB2 == null) {
                                                l3VarB2 = d0.q();
                                            }
                                            if (l3VarB2.a(hVar2.z().a(), obj6)) {
                                                this.statesToReread.c(hVar2);
                                            } else {
                                                Object objE4 = t0Var4.e(hVar2);
                                                if (objE4 != null) {
                                                    if (objE4 instanceof u0) {
                                                        u0 u0Var4 = (u0) objE4;
                                                        Object[] objArr8 = u0Var4.elements;
                                                        long[] jArr7 = u0Var4.metadata;
                                                        int length4 = jArr7.length - 2;
                                                        if (length4 >= 0) {
                                                            int i24 = 0;
                                                            while (true) {
                                                                long j12 = jArr7[i24];
                                                                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                    if (i24 != length4) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i24++;
                                                                } else {
                                                                    int i25 = 8 - ((~(i24 - length4)) >>> 31);
                                                                    for (int i26 = 0; i26 < i25; i26++) {
                                                                        if ((j12 & 255) < 128) {
                                                                            u0Var.h(objArr8[(i24 << 3) + i26]);
                                                                            z6 = true;
                                                                        }
                                                                        j12 >>= 8;
                                                                    }
                                                                    if (i25 != 8) {
                                                                        break;
                                                                    }
                                                                    if (i24 != length4) {
                                                                        break;
                                                                    }
                                                                    i24++;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        u0Var.h(objE4);
                                                        z6 = true;
                                                    }
                                                }
                                                Unit unit2 = Unit.INSTANCE;
                                            }
                                        }
                                        obj = obj2;
                                    } else {
                                        str2 = str4;
                                        i7 = length;
                                        i8 = i14;
                                        j7 = j9;
                                        i9 = i15;
                                        obj = obj4;
                                    }
                                    Object objE5 = t0Var4.e(obj);
                                    if (objE5 != null) {
                                        if (objE5 instanceof u0) {
                                            u0 u0Var5 = (u0) objE5;
                                            Object[] objArr9 = u0Var5.elements;
                                            long[] jArr8 = u0Var5.metadata;
                                            int length5 = jArr8.length - 2;
                                            if (length5 >= 0) {
                                                int i27 = 0;
                                                while (true) {
                                                    long j13 = jArr8[i27];
                                                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i27 != length5) {
                                                            break;
                                                            break;
                                                        }
                                                        i27++;
                                                    } else {
                                                        int i28 = 8 - ((~(i27 - length5)) >>> 31);
                                                        for (int i29 = 0; i29 < i28; i29++) {
                                                            if ((j13 & 255) < 128) {
                                                                u0Var.h(objArr9[(i27 << 3) + i29]);
                                                                z6 = true;
                                                            }
                                                            j13 >>= 8;
                                                        }
                                                        if (i28 != 8) {
                                                            break;
                                                        }
                                                        if (i27 != length5) {
                                                            break;
                                                        }
                                                        i27++;
                                                    }
                                                }
                                            }
                                        } else {
                                            u0Var.h(objE5);
                                            z6 = true;
                                        }
                                    }
                                    i10 = 8;
                                } else {
                                    objArr4 = objArr5;
                                    str2 = str4;
                                    i7 = length;
                                    i8 = i14;
                                    j7 = j9;
                                    i9 = i15;
                                    i10 = i13;
                                }
                                j9 = j7 >> i10;
                                i16++;
                                objArr5 = objArr4;
                                i13 = i10;
                                jArr4 = jArr4;
                                length = i7;
                                i14 = i8;
                                i15 = i9;
                                str4 = str2;
                            }
                            jArr3 = jArr4;
                            objArr3 = objArr5;
                            str = str4;
                            int i30 = length;
                            int i31 = i14;
                            if (i15 != i13) {
                                break;
                            }
                            length = i30;
                            i6 = i31;
                        } else {
                            jArr3 = jArr4;
                            objArr3 = objArr5;
                            str = str4;
                            i6 = i14;
                        }
                        if (i6 == length) {
                            break;
                        }
                        i14 = i6 + 1;
                        objArr5 = objArr3;
                        jArr4 = jArr3;
                        str4 = str;
                        i13 = 8;
                    }
                } else {
                    z6 = false;
                }
            } else {
                Iterator it3 = changes.iterator();
                z6 = false;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    if (!(next instanceof a0) || ((a0) next).C(e.a(2))) {
                        if (!m1.g.e(t0Var3, next) || (objE = t0Var3.e(next)) == null) {
                            it = it3;
                            t0Var = t0Var3;
                        } else if (objE instanceof u0) {
                            u0 u0Var6 = (u0) objE;
                            Object[] objArr10 = u0Var6.elements;
                            long[] jArr9 = u0Var6.metadata;
                            int length6 = jArr9.length - 2;
                            if (length6 >= 0) {
                                int i32 = 0;
                                while (true) {
                                    long j14 = jArr9[i32];
                                    if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i33 = 8 - ((~(i32 - length6)) >>> 31);
                                        int i34 = 0;
                                        while (i34 < i33) {
                                            if ((j14 & 255) < 128) {
                                                it2 = it3;
                                                androidx.compose.runtime.h<?> hVar3 = (androidx.compose.runtime.h) objArr10[(i32 << 3) + i34];
                                                t0Var2 = t0Var3;
                                                Intrinsics.checkNotNull(hVar3, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                                Object obj7 = map.get(hVar3);
                                                l3<?> l3VarB3 = hVar3.b();
                                                if (l3VarB3 == null) {
                                                    l3VarB3 = d0.q();
                                                }
                                                jArr2 = jArr9;
                                                objArr2 = objArr10;
                                                if (l3VarB3.a(hVar3.z().a(), obj7)) {
                                                    j6 = j14;
                                                    this.statesToReread.c(hVar3);
                                                } else {
                                                    Object objE6 = t0Var4.e(hVar3);
                                                    if (objE6 == null) {
                                                        j6 = j14;
                                                    } else if (objE6 instanceof u0) {
                                                        u0 u0Var7 = (u0) objE6;
                                                        Object[] objArr11 = u0Var7.elements;
                                                        long[] jArr10 = u0Var7.metadata;
                                                        int length7 = jArr10.length - 2;
                                                        if (length7 >= 0) {
                                                            int i35 = 0;
                                                            while (true) {
                                                                long j15 = jArr10[i35];
                                                                j6 = j14;
                                                                boolean z10 = z6;
                                                                if ((((~j15) << 7) & j15 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                    z6 = z10;
                                                                    if (i35 != length7) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i35++;
                                                                    j14 = j6;
                                                                } else {
                                                                    int i36 = 8 - ((~(i35 - length7)) >>> 31);
                                                                    int i37 = 0;
                                                                    while (i37 < i36) {
                                                                        if ((j15 & 255) < 128) {
                                                                            u0Var.h(objArr11[(i35 << 3) + i37]);
                                                                            z10 = true;
                                                                        }
                                                                        i37++;
                                                                        j15 >>= 8;
                                                                    }
                                                                    if (i36 != 8) {
                                                                        z6 = z10;
                                                                        break;
                                                                    }
                                                                    z6 = z10;
                                                                    if (i35 != length7) {
                                                                        break;
                                                                    }
                                                                    i35++;
                                                                    j14 = j6;
                                                                }
                                                            }
                                                        } else {
                                                            j6 = j14;
                                                        }
                                                    } else {
                                                        j6 = j14;
                                                        u0Var.h(objE6);
                                                        z6 = true;
                                                    }
                                                    Unit unit3 = Unit.INSTANCE;
                                                }
                                            } else {
                                                it2 = it3;
                                                t0Var2 = t0Var3;
                                                jArr2 = jArr9;
                                                objArr2 = objArr10;
                                                j6 = j14;
                                            }
                                            j14 = j6 >> 8;
                                            i34++;
                                            it3 = it2;
                                            t0Var3 = t0Var2;
                                            jArr9 = jArr2;
                                            objArr10 = objArr2;
                                        }
                                        it = it3;
                                        t0Var = t0Var3;
                                        jArr = jArr9;
                                        objArr = objArr10;
                                        if (i33 != 8) {
                                            break;
                                        }
                                    } else {
                                        it = it3;
                                        t0Var = t0Var3;
                                        jArr = jArr9;
                                        objArr = objArr10;
                                    }
                                    if (i32 == length6) {
                                        break;
                                    }
                                    i32++;
                                    it3 = it;
                                    t0Var3 = t0Var;
                                    jArr9 = jArr;
                                    objArr10 = objArr;
                                }
                            } else {
                                it = it3;
                                t0Var = t0Var3;
                            }
                        } else {
                            it = it3;
                            t0Var = t0Var3;
                            androidx.compose.runtime.h<?> hVar4 = (androidx.compose.runtime.h) objE;
                            Object obj8 = map.get(hVar4);
                            l3<?> l3VarB4 = hVar4.b();
                            if (l3VarB4 == null) {
                                l3VarB4 = d0.q();
                            }
                            if (l3VarB4.a(hVar4.z().a(), obj8)) {
                                this.statesToReread.c(hVar4);
                            } else {
                                Object objE7 = t0Var4.e(hVar4);
                                if (objE7 != null) {
                                    if (objE7 instanceof u0) {
                                        u0 u0Var8 = (u0) objE7;
                                        Object[] objArr12 = u0Var8.elements;
                                        long[] jArr11 = u0Var8.metadata;
                                        int length8 = jArr11.length - 2;
                                        if (length8 >= 0) {
                                            int i38 = 0;
                                            while (true) {
                                                long j16 = jArr11[i38];
                                                if ((((~j16) << 7) & j16 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                    if (i38 != length8) {
                                                        break;
                                                        break;
                                                    }
                                                    i38++;
                                                } else {
                                                    int i39 = 8 - ((~(i38 - length8)) >>> 31);
                                                    for (int i40 = 0; i40 < i39; i40++) {
                                                        if ((j16 & 255) < 128) {
                                                            u0Var.h(objArr12[(i38 << 3) + i40]);
                                                            z6 = true;
                                                        }
                                                        j16 >>= 8;
                                                    }
                                                    if (i39 != 8) {
                                                        break;
                                                    }
                                                    if (i38 != length8) {
                                                        break;
                                                    }
                                                    i38++;
                                                }
                                            }
                                        }
                                    } else {
                                        u0Var.h(objE7);
                                        z6 = true;
                                    }
                                }
                                Unit unit4 = Unit.INSTANCE;
                            }
                        }
                        Object objE8 = t0Var4.e(next);
                        if (objE8 != null) {
                            if (objE8 instanceof u0) {
                                u0 u0Var9 = (u0) objE8;
                                Object[] objArr13 = u0Var9.elements;
                                long[] jArr12 = u0Var9.metadata;
                                int length9 = jArr12.length - 2;
                                if (length9 >= 0) {
                                    int i41 = 0;
                                    while (true) {
                                        long j17 = jArr12[i41];
                                        if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i42 = 8 - ((~(i41 - length9)) >>> 31);
                                            for (int i43 = 0; i43 < i42; i43++) {
                                                if ((j17 & 255) < 128) {
                                                    u0Var.h(objArr13[(i41 << 3) + i43]);
                                                    z6 = true;
                                                }
                                                j17 >>= 8;
                                            }
                                            if (i42 != 8) {
                                                break;
                                            }
                                        }
                                        if (i41 == length9) {
                                            break;
                                        }
                                        i41++;
                                    }
                                }
                            } else {
                                u0Var.h(objE8);
                                z6 = true;
                            }
                        }
                        it3 = it;
                        t0Var3 = t0Var;
                    } else {
                        it = it3;
                        t0Var = t0Var3;
                    }
                    it3 = it;
                    t0Var3 = t0Var;
                }
            }
            if (this.statesToReread.getSize() != 0) {
                m1.c<androidx.compose.runtime.h<?>> cVar = this.statesToReread;
                androidx.compose.runtime.h<?>[] hVarArr = cVar.content;
                int size = cVar.getSize();
                for (int i44 = 0; i44 < size; i44++) {
                    o(hVarArr[i44]);
                }
                this.statesToReread.i();
            }
            return z6;
        }

        public final void k(Object value) {
            Object obj = this.currentScope;
            Intrinsics.checkNotNull(obj);
            int i6 = this.currentToken;
            p0<Object> p0Var = this.currentScopeReads;
            if (p0Var == null) {
                p0Var = new p0<>(0, 1, null);
                this.currentScopeReads = p0Var;
                this.scopeToValues.x(obj, p0Var);
                Unit unit = Unit.INSTANCE;
            }
            l(value, i6, obj, p0Var);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x009d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x009f A[LOOP:2: B:16:0x0066->B:28:0x009f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:49:0x00ac A[EDGE_INSN: B:49:0x00ac->B:30:0x00ac BREAK  A[LOOP:2: B:16:0x0066->B:28:0x009f], SYNTHETIC] */
        public final void n(Function1<Object, Boolean> predicate) {
            long[] jArr;
            long[] jArr2;
            long j6;
            char c7;
            long j7;
            int i6;
            t0<Object, p0<Object>> t0Var = this.scopeToValues;
            long[] jArr3 = t0Var.metadata;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i7 = 0;
            while (true) {
                long j8 = jArr3[i7];
                char c8 = 7;
                long j9 = -9187201950435737472L;
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i8 = 8;
                    int i9 = 8 - ((~(i7 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j8 & 255) < 128) {
                            int i11 = (i7 << 3) + i10;
                            c7 = c8;
                            Object obj = t0Var.keys[i11];
                            j7 = j9;
                            p0 p0Var = (p0) t0Var.values[i11];
                            Boolean bool = (Boolean) predicate.invoke(obj);
                            if (bool.booleanValue()) {
                                Object[] objArr = p0Var.keys;
                                int[] iArr = p0Var.values;
                                long[] jArr4 = p0Var.metadata;
                                int i12 = i8;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    jArr2 = jArr3;
                                    j6 = j8;
                                    int i13 = 0;
                                    while (true) {
                                        long j10 = jArr4[i13];
                                        long[] jArr5 = jArr4;
                                        if ((((~j10) << c7) & j10 & j7) != j7) {
                                            int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                            for (int i15 = 0; i15 < i14; i15++) {
                                                if ((j10 & 255) < 128) {
                                                    int i16 = (i13 << 3) + i15;
                                                    Object obj2 = objArr[i16];
                                                    int i17 = iArr[i16];
                                                    m(obj, obj2);
                                                }
                                                j10 >>= i12;
                                            }
                                            if (i14 != i12) {
                                                break;
                                            }
                                            if (i13 != length2) {
                                                break;
                                            }
                                            i13++;
                                            jArr4 = jArr5;
                                            i12 = 8;
                                        } else if (i13 != length2) {
                                            break;
                                            break;
                                        } else {
                                            i13++;
                                            jArr4 = jArr5;
                                            i12 = 8;
                                        }
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j6 = j8;
                                }
                            } else {
                                jArr2 = jArr3;
                                j6 = j8;
                            }
                            if (bool.booleanValue()) {
                                t0Var.v(i11);
                            }
                            i6 = 8;
                        } else {
                            jArr2 = jArr3;
                            j6 = j8;
                            c7 = c8;
                            j7 = j9;
                            i6 = i8;
                        }
                        i10++;
                        i8 = i6;
                        j8 = j6 >> i6;
                        c8 = c7;
                        j9 = j7;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i9 != i8) {
                        return;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i7 == length) {
                    return;
                }
                i7++;
                jArr3 = jArr;
            }
        }

        public final void o(androidx.compose.runtime.h<?> derivedState) {
            long[] jArr;
            p0<Object> p0Var;
            t0<Object, p0<Object>> t0Var = this.scopeToValues;
            int iHashCode = Long.hashCode(j.M().getSnapshotId());
            Object objE = this.valueToScopes.e(derivedState);
            if (objE == null) {
                return;
            }
            if (!(objE instanceof u0)) {
                p0<Object> p0VarE = t0Var.e(objE);
                if (p0VarE == null) {
                    p0VarE = new p0<>(0, 1, null);
                    t0Var.x(objE, p0VarE);
                    Unit unit = Unit.INSTANCE;
                }
                l(derivedState, iHashCode, objE, p0VarE);
                return;
            }
            u0 u0Var = (u0) objE;
            Object[] objArr = u0Var.elements;
            long[] jArr2 = u0Var.metadata;
            int length = jArr2.length - 2;
            if (length < 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                long j6 = jArr2[i6];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8;
                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j6 & 255) < 128) {
                            Object obj = objArr[(i6 << 3) + i9];
                            p0<Object> p0VarE2 = t0Var.e(obj);
                            if (p0VarE2 == null) {
                                p0Var = new p0<>(0, 1, null);
                                t0Var.x(obj, p0Var);
                                Unit unit2 = Unit.INSTANCE;
                            } else {
                                p0Var = p0VarE2;
                            }
                            l(derivedState, iHashCode, obj, p0Var);
                        }
                        j6 >>= i7;
                        i9++;
                        i7 = i7;
                        jArr2 = jArr2;
                    }
                    jArr = jArr2;
                    if (i8 != i7) {
                        return;
                    }
                } else {
                    jArr = jArr2;
                }
                if (i6 == length) {
                    return;
                }
                i6++;
                jArr2 = jArr;
            }
        }
    }

    public k(Function1<? super Function0<Unit>, Unit> function1) {
        this.onChangedExecutor = function1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void d(Set<? extends Object> set) throws KotlinNothingValueException {
        Object obj;
        List listPlus;
        do {
            obj = this.pendingChanges.get();
            if (obj == null) {
                listPlus = set;
            } else if (obj instanceof Set) {
                listPlus = CollectionsKt.listOf(new Set[]{obj, set});
            } else {
                if (!(obj instanceof List)) {
                    n();
                    throw new KotlinNothingValueException();
                }
                listPlus = CollectionsKt.plus((Collection) obj, CollectionsKt.listOf(set));
            }
        } while (!androidx.camera.view.i.a(this.pendingChanges, obj, listPlus));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final Unit e(k kVar, Set set, g gVar) throws KotlinNothingValueException {
        kVar.d(set);
        if (kVar.i()) {
            kVar.o();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final boolean i() throws KotlinNothingValueException {
        boolean z6;
        synchronized (this.observedScopeMapsLock) {
            z6 = this.sendingNotifications;
        }
        if (z6) {
            return false;
        }
        boolean z7 = false;
        while (true) {
            Set<? extends Object> setM = m();
            if (setM == null) {
                return z7;
            }
            synchronized (this.observedScopeMapsLock) {
                try {
                    m1.c<a> cVar = this.observedScopeMaps;
                    a[] aVarArr = cVar.content;
                    int size = cVar.getSize();
                    for (int i6 = 0; i6 < size; i6++) {
                        z7 = aVarArr[i6].j(setM) || z7;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final <T> a j(Function1<? super T, Unit> onChanged) {
        a aVar;
        m1.c<a> cVar = this.observedScopeMaps;
        a[] aVarArr = cVar.content;
        int size = cVar.getSize();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                aVar = null;
                break;
            }
            aVar = aVarArr[i6];
            if (aVar.f() == onChanged) {
                break;
            }
            i6++;
        }
        a aVar2 = aVar;
        if (aVar2 != null) {
            return aVar2;
        }
        Intrinsics.checkNotNull(onChanged, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
        a aVar3 = new a((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onChanged, 1));
        this.observedScopeMaps.c(aVar3);
        return aVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(k kVar, Object obj) {
        if (!kVar.isPaused) {
            synchronized (kVar.observedScopeMapsLock) {
                a aVar = kVar.currentMap;
                Intrinsics.checkNotNull(aVar);
                aVar.k(obj);
                Unit unit = Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final Set<Object> m() throws KotlinNothingValueException {
        Object obj;
        Object objSubList;
        Set<Object> set;
        do {
            obj = this.pendingChanges.get();
            objSubList = null;
            if (obj == null) {
                return null;
            }
            if (obj instanceof Set) {
                set = (Set) obj;
            } else {
                if (!(obj instanceof List)) {
                    n();
                    throw new KotlinNothingValueException();
                }
                List list = (List) obj;
                Set<Object> set2 = (Set) list.get(0);
                if (list.size() == 2) {
                    objSubList = list.get(1);
                } else if (list.size() > 2) {
                    objSubList = list.subList(1, list.size());
                }
                set = set2;
            }
        } while (!androidx.camera.view.i.a(this.pendingChanges, obj, objSubList));
        return set;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final Void n() throws KotlinNothingValueException {
        androidx.compose.runtime.d.w("Unexpected notification");
        throw new KotlinNothingValueException();
    }

    private final void o() {
        this.onChangedExecutor.invoke(new Function0() { // from class: v1.v
            public final Object invoke() {
                return androidx.compose.runtime.snapshots.k.p(this.f22297a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(k kVar) {
        do {
            synchronized (kVar.observedScopeMapsLock) {
                try {
                    if (!kVar.sendingNotifications) {
                        kVar.sendingNotifications = true;
                        try {
                            m1.c<a> cVar = kVar.observedScopeMaps;
                            a[] aVarArr = cVar.content;
                            int size = cVar.getSize();
                            for (int i6 = 0; i6 < size; i6++) {
                                aVarArr[i6].h();
                            }
                            kVar.sendingNotifications = false;
                        } catch (Throwable th) {
                            kVar.sendingNotifications = false;
                            throw th;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (kVar.i());
        return Unit.INSTANCE;
    }

    public final void f() {
        synchronized (this.observedScopeMapsLock) {
            try {
                m1.c<a> cVar = this.observedScopeMaps;
                a[] aVarArr = cVar.content;
                int size = cVar.getSize();
                for (int i6 = 0; i6 < size; i6++) {
                    aVarArr[i6].c();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(Object scope) {
        synchronized (this.observedScopeMapsLock) {
            try {
                m1.c<a> cVar = this.observedScopeMaps;
                int size = cVar.getSize();
                int i6 = 0;
                for (int i7 = 0; i7 < size; i7++) {
                    a aVar = cVar.content[i7];
                    aVar.e(scope);
                    if (!aVar.g()) {
                        i6++;
                    } else if (i6 > 0) {
                        a[] aVarArr = cVar.content;
                        aVarArr[i7 - i6] = aVarArr[i7];
                    }
                }
                int i8 = size - i6;
                ArraysKt.fill(cVar.content, (Object) null, i8, size);
                cVar.z(i8);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(Function1<Object, Boolean> predicate) {
        synchronized (this.observedScopeMapsLock) {
            try {
                m1.c<a> cVar = this.observedScopeMaps;
                int size = cVar.getSize();
                int i6 = 0;
                for (int i7 = 0; i7 < size; i7++) {
                    a aVar = cVar.content[i7];
                    aVar.n(predicate);
                    if (!aVar.g()) {
                        i6++;
                    } else if (i6 > 0) {
                        a[] aVarArr = cVar.content;
                        aVarArr[i7 - i6] = aVarArr[i7];
                    }
                }
                int i8 = size - i6;
                ArraysKt.fill(cVar.content, (Object) null, i8, size);
                cVar.z(i8);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <T> void k(T scope, Function1<? super T, Unit> onValueChangedForScope, Function0<Unit> block) {
        a aVarJ;
        synchronized (this.observedScopeMapsLock) {
            aVarJ = j(onValueChangedForScope);
        }
        boolean z6 = this.isPaused;
        a aVar = this.currentMap;
        long j6 = this.currentMapThreadId;
        if (j6 != -1) {
            if (!(j6 == j0.a())) {
                b2.a("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j6 + "), currentThread={id=" + j0.a() + ", name=" + j0.b() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            }
        }
        try {
            this.isPaused = false;
            this.currentMap = aVarJ;
            this.currentMapThreadId = j0.a();
            aVarJ.i(scope, this.readObserver, block);
        } finally {
            this.currentMap = aVar;
            this.isPaused = z6;
            this.currentMapThreadId = j6;
        }
    }

    public final void q() {
        this.applyUnsubscribe = g.INSTANCE.h(this.applyObserver);
    }

    public final void r() {
        v1.c cVar = this.applyUnsubscribe;
        if (cVar != null) {
            cVar.dispose();
        }
    }
}
