package androidx.coroutines;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import h9.r;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.v1;
import l9.n;
import l9.o;
import l9.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q9.b;
import r9.c;
import s9.j;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0014\b&\u0018\u0000 ·\u00012\u00020\u0001:\f¸\u0001¹\u0001º\u0001»\u0001¼\u0001½\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0082\b¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0003J#\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0007¢\u0006\u0004\b\u0013\u0010\u0016J#\u0010\u001b\u001a\u00020\t2\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u0018\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b!\u0010\"J1\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'2\u001a\u0010&\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020%0\u0011\u0012\u0004\u0012\u00020%0$H\u0017¢\u0006\u0004\b)\u0010*J1\u0010+\u001a\b\u0012\u0004\u0012\u00020(0'2\u001a\u0010&\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020%0\u0015\u0012\u0004\u0012\u00020%0$H\u0017¢\u0006\u0004\b+\u0010*J\u0017\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u001cH\u0015¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0015¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H$¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0007¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u000208H\u0007¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u000208H\u0000¢\u0006\u0004\b;\u0010:J)\u0010=\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0011\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110'0$H\u0015¢\u0006\u0004\b=\u0010>J)\u0010?\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150'0$H\u0015¢\u0006\u0004\b?\u0010>J\u001d\u0010A\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020%0\u00110@H\u0017¢\u0006\u0004\bA\u0010BJ\u001d\u0010C\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020%0\u00150@H\u0017¢\u0006\u0004\bC\u0010BJ\u000f\u0010D\u001a\u00020\tH'¢\u0006\u0004\bD\u0010\u0003J+\u0010J\u001a\u00020\t2\u0006\u0010F\u001a\u00020E2\u0012\u0010I\u001a\n\u0012\u0006\b\u0001\u0012\u00020H0G\"\u00020HH\u0005¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\tH\u0016¢\u0006\u0004\bL\u0010\u0003J\u000f\u0010M\u001a\u00020\tH\u0017¢\u0006\u0004\bM\u0010\u0003J\u000f\u0010N\u001a\u00020\tH\u0017¢\u0006\u0004\bN\u0010\u0003JB\u0010U\u001a\u00028\u0000\"\u0004\b\u0000\u0010O2\u0006\u0010P\u001a\u00020E2\"\u0010T\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020R\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000S\u0012\u0006\u0012\u0004\u0018\u00010\u00010QH\u0087@¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020EH\u0007¢\u0006\u0004\bW\u0010XJ+\u0010Y\u001a\u00020[2\u0006\u0010Y\u001a\u00020H2\u0012\u0010Z\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010GH\u0016¢\u0006\u0004\bY\u0010\\J#\u0010Y\u001a\u00020[2\u0006\u0010Y\u001a\u00020]2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010^H\u0017¢\u0006\u0004\bY\u0010`J\u0017\u0010c\u001a\u00020b2\u0006\u0010a\u001a\u00020HH\u0016¢\u0006\u0004\bc\u0010dJ\u000f\u0010e\u001a\u00020\tH\u0017¢\u0006\u0004\be\u0010\u0003J\u000f\u0010f\u001a\u00020\tH\u0017¢\u0006\u0004\bf\u0010\u0003J\u000f\u0010g\u001a\u00020\tH\u0017¢\u0006\u0004\bg\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020hH\u0016¢\u0006\u0004\b\u000f\u0010iJ#\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010j2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000kH\u0016¢\u0006\u0004\b\u000f\u0010lJ\u0017\u0010o\u001a\u00020\t2\u0006\u0010n\u001a\u00020mH\u0015¢\u0006\u0004\bo\u0010pJ\u0017\u0010o\u001a\u00020\t2\u0006\u0010r\u001a\u00020qH\u0005¢\u0006\u0004\bo\u0010sJ\u000f\u0010t\u001a\u00020EH\u0016¢\u0006\u0004\bt\u0010XR\u001e\u0010u\u001a\u0004\u0018\u00010m8\u0004@\u0004X\u0085\u000e¢\u0006\f\n\u0004\bu\u0010v\u0012\u0004\bw\u0010\u0003R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010xR\u0016\u0010y\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010{\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010~\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0080\u0001\u001a\u00020}8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u007fR\u0019\u0010\u0081\u0001\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u0083\u0001\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R \u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0019\u0010\u008a\u0001\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R)\u0010\u008d\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008c\u0001\u0018\u00010'8\u0004@\u0004X\u0085\u000e¢\u0006\u000f\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u0012\u0005\b\u008f\u0001\u0010\u0003R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R#\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u0002080\u0093\u00018G¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R(\u0010\u0099\u0001\u001a\u0013\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015\u0012\u0004\u0012\u00020\u00010\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R(\u0010\u009b\u0001\u001a\u00020E8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u009b\u0001\u0010\u008b\u0001\u001a\u0005\b\u009c\u0001\u0010X\"\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010\u009f\u0001\u001a\u00020E8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010XR\u0016\u0010¢\u0001\u001a\u0004\u0018\u00010H8G¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001R\u0017\u0010¥\u0001\u001a\u00020}8VX\u0096\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u0017\u0010§\u0001\u001a\u00020}8VX\u0096\u0004¢\u0006\b\u001a\u0006\b¦\u0001\u0010¤\u0001R\u0016\u0010\u0006\u001a\u00020\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001R\u0015\u0010\u00ad\u0001\u001a\u00030ª\u00018G¢\u0006\b\u001a\u0006\b«\u0001\u0010¬\u0001R\u0016\u0010¯\u0001\u001a\u0002028VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b®\u0001\u00104R0\u0010±\u0001\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150'0$8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b°\u0001\u0010>R\u0016\u0010²\u0001\u001a\u00020E8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b²\u0001\u0010XR\u0016\u0010´\u0001\u001a\u00020E8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010XR\u0016\u0010¶\u0001\u001a\u00020E8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010X¨\u0006¾\u0001"}, d2 = {"Landroidx/room/f0;", "", "<init>", "()V", "Lr9/d;", "T", "openHelper", "unwrapOpenHelper", "(Lr9/d;)Lr9/d;", "", "onClosed", "internalBeginTransaction", "internalEndTransaction", "Lkotlin/Function0;", "body", "runInTransaction", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Ljava/lang/Class;", "klass", "getTypeConverter", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "kclass", "converter", "addTypeConverter$room_runtime", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)V", "addTypeConverter", "Landroidx/room/f;", "configuration", "init", "(Landroidx/room/f;)V", "Landroidx/room/a0;", "createConnectionManager$room_runtime", "(Landroidx/room/f;)Landroidx/room/a0;", "createConnectionManager", "", "Li9/a;", "autoMigrationSpecs", "", "Li9/b;", "getAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "createAutoMigrations", "config", "createOpenHelper", "(Landroidx/room/f;)Lr9/d;", "Landroidx/room/n0;", "createOpenDelegate", "()Landroidx/room/n0;", "Landroidx/room/r;", "createInvalidationTracker", "()Landroidx/room/r;", "Lkotlinx/coroutines/p0;", "getCoroutineScope", "()Lkotlinx/coroutines/p0;", "Lkotlin/coroutines/CoroutineContext;", "getQueryContext", "()Lkotlin/coroutines/CoroutineContext;", "getTransactionContext$room_runtime", "getTransactionContext", "getRequiredTypeConverters", "()Ljava/util/Map;", "getRequiredTypeConverterClasses", "", "getRequiredAutoMigrationSpecs", "()Ljava/util/Set;", "getRequiredAutoMigrationSpecClasses", "clearAllTables", "", "hasForeignKeys", "", "", "tableNames", "performClear", "(Z[Ljava/lang/String;)V", "close", "assertNotMainThread", "assertNotSuspendingTransaction", "R", "isReadOnly", "Lkotlin/Function2;", "Landroidx/room/a1;", "Lkotlin/coroutines/Continuation;", "block", "useConnection", "(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "inCompatibilityMode", "()Z", "query", "args", "Landroid/database/Cursor;", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Lr9/f;", "Landroid/os/CancellationSignal;", "signal", "(Lr9/f;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "sql", "Lr9/g;", "compileStatement", "(Ljava/lang/String;)Lr9/g;", "beginTransaction", "endTransaction", "setTransactionSuccessful", "Ljava/lang/Runnable;", "(Ljava/lang/Runnable;)V", "V", "Ljava/util/concurrent/Callable;", "(Ljava/util/concurrent/Callable;)Ljava/lang/Object;", "Lr9/c;", "db", "internalInitInvalidationTracker", "(Lr9/c;)V", "Lq9/b;", "connection", "(Lq9/b;)V", "inTransaction", "mDatabase", "Lr9/c;", "getMDatabase$annotations", "Landroidx/room/f;", "coroutineScope", "Lkotlinx/coroutines/p0;", "transactionContext", "Lkotlin/coroutines/CoroutineContext;", "Ljava/util/concurrent/Executor;", "internalQueryExecutor", "Ljava/util/concurrent/Executor;", "internalTransactionExecutor", "connectionManager", "Landroidx/room/a0;", "internalTracker", "Landroidx/room/r;", "Lg9/a;", "closeBarrier", "Lg9/a;", "getCloseBarrier$room_runtime", "()Lg9/a;", "allowMainThreadQueries", "Z", "Landroidx/room/f0$b;", "mCallbacks", "Ljava/util/List;", "getMCallbacks$annotations", "Ll9/b;", "autoCloser", "Ll9/b;", "Ljava/lang/ThreadLocal;", "suspendingTransactionContext", "Ljava/lang/ThreadLocal;", "getSuspendingTransactionContext", "()Ljava/lang/ThreadLocal;", "", "typeConverters", "Ljava/util/Map;", "useTempTrackingTable", "getUseTempTrackingTable$room_runtime", "setUseTempTrackingTable$room_runtime", "(Z)V", "isThreadInSuspendingTransaction", "getPath", "()Ljava/lang/String;", "path", "getQueryExecutor", "()Ljava/util/concurrent/Executor;", "queryExecutor", "getTransactionExecutor", "transactionExecutor", "getOpenHelper", "()Lr9/d;", "Lq9/c;", "getDriver", "()Lq9/c;", "driver", "getInvalidationTracker", "invalidationTracker", "getRequiredTypeConverterClassesMap$room_runtime", "requiredTypeConverterClassesMap", "isOpen", "isOpenInternal$room_runtime", "isOpenInternal", "isMainThread$room_runtime", "isMainThread", "Companion", "d", "a", "e", "b", "f", "c", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoomDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2191:1\n379#1,15:2193\n379#1,15:2208\n1#2:2192\n480#3:2223\n426#3:2224\n1252#4,4:2225\n1193#4,2:2229\n1267#4,2:2231\n1563#4:2233\n1634#4,3:2234\n1270#4:2237\n1563#4:2238\n1634#4,3:2239\n*S KotlinDebug\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase\n*L\n287#1:2193,15\n291#1:2208,15\n364#1:2223\n364#1:2224\n364#1:2225,4\n474#1:2229,2\n474#1:2231,2\n475#1:2233\n475#1:2234,3\n474#1:2237\n502#1:2238\n502#1:2239,3\n*E\n"})
public abstract class f0 {
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;

    @Nullable
    private l9.b autoCloser;
    private androidx.coroutines.f configuration;
    private a0 connectionManager;
    private kotlinx.coroutines.p0 coroutineScope;
    private Executor internalQueryExecutor;
    private r internalTracker;
    private Executor internalTransactionExecutor;

    @JvmField
    @Nullable
    protected List<? extends b> mCallbacks;

    @JvmField
    @Nullable
    protected volatile c mDatabase;
    private CoroutineContext transactionContext;

    @NotNull
    private final g9.a closeBarrier = new g9.a(new g(this));

    @NotNull
    private final ThreadLocal<CoroutineContext> suspendingTransactionContext = new ThreadLocal<>();

    @NotNull
    private final Map<KClass<?>, Object> typeConverters = new LinkedHashMap();
    private boolean useTempTrackingTable = true;

    @Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B)\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010\"\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0017¢\u0006\u0004\b\u001b\u0010\u0016J\u001b\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001fJ\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010%\u001a\u00020\u0003H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00028\u0000H\u0016¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010,R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010-R\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020!008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00101R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0003008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00104R\u0018\u00106\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00104R\u0018\u00108\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00107R\u0016\u0010:\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001c\u0010S\u001a\b\u0012\u0004\u0012\u00020P0O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020P0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010RR\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020V008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u00101R\u0016\u0010Z\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u00109R\u0016\u0010\\\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u00109R\u0016\u0010^\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u00109R\u0018\u0010`\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010-R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u001e\u0010i\u001a\n\u0012\u0004\u0012\u00020f\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010q\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010s\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u00109¨\u0006t"}, d2 = {"Landroidx/room/f0$a;", "Landroidx/room/f0;", "T", "", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "klass", "", "name", "<init>", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V", "Lr9/d$c;", "factory", "i", "(Lr9/d$c;)Landroidx/room/f0$a;", "", "Li9/b;", "migrations", "b", "([Li9/b;)Landroidx/room/f0$a;", "d", "()Landroidx/room/f0$a;", "Ljava/util/concurrent/Executor;", "executor", "j", "(Ljava/util/concurrent/Executor;)Landroidx/room/f0$a;", "f", "", "dropAllTables", "g", "(Z)Landroidx/room/f0$a;", "h", "Landroidx/room/f0$b;", "callback", "a", "(Landroidx/room/f0$b;)Landroidx/room/f0$a;", "typeConverter", "c", "(Ljava/lang/Object;)Landroidx/room/f0$a;", "e", "()Landroidx/room/f0;", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/KClass;", "Landroid/content/Context;", "Ljava/lang/String;", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "", "Ljava/util/List;", "callbacks", "typeConverters", "Ljava/util/concurrent/Executor;", "queryExecutor", "transactionExecutor", "Lr9/d$c;", "supportOpenHelperFactory", "Z", "allowMainThreadQueries", "Landroidx/room/f0$d;", "k", "Landroidx/room/f0$d;", "journalMode", "Landroid/content/Intent;", "l", "Landroid/content/Intent;", "multiInstanceInvalidationIntent", "", "m", "J", "autoCloseTimeout", "Ljava/util/concurrent/TimeUnit;", "n", "Ljava/util/concurrent/TimeUnit;", "autoCloseTimeUnit", "Landroidx/room/f0$e;", "o", "Landroidx/room/f0$e;", "migrationContainer", "", "", "p", "Ljava/util/Set;", "migrationsNotRequiredFrom", "q", "migrationStartAndEndVersions", "Li9/a;", "r", "autoMigrationSpecs", "s", "requireMigration", "t", "allowDestructiveMigrationOnDowngrade", "u", "allowDestructiveMigrationForAllTables", "v", "copyFromAssetPath", "Ljava/io/File;", "w", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "x", "Ljava/util/concurrent/Callable;", "copyFromInputStream", "Lq9/c;", "y", "Lq9/c;", "driver", "Lkotlin/coroutines/CoroutineContext;", "z", "Lkotlin/coroutines/CoroutineContext;", "queryCoroutineContext", "A", "inMemoryTrackingTableMode", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRoomDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2191:1\n1#2:2192\n*E\n"})
    public static class a<T extends f0> {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata */
        private boolean inMemoryTrackingTableMode;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final KClass<T> klass;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final Context context;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private final String name;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        private final Function0<T> factory;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        private final List<b> callbacks;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        private final List<Object> typeConverters;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @Nullable
        private Executor queryExecutor;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @Nullable
        private Executor transactionExecutor;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @Nullable
        private r9.d.c supportOpenHelperFactory;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private boolean allowMainThreadQueries;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @NotNull
        private d journalMode;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @Nullable
        private Intent multiInstanceInvalidationIntent;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private long autoCloseTimeout;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @Nullable
        private TimeUnit autoCloseTimeUnit;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @NotNull
        private final e migrationContainer;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        @NotNull
        private Set<Integer> migrationsNotRequiredFrom;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        @NotNull
        private final Set<Integer> migrationStartAndEndVersions;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        @NotNull
        private final List<i9.a> autoMigrationSpecs;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        private boolean requireMigration;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        private boolean allowDestructiveMigrationOnDowngrade;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        private boolean allowDestructiveMigrationForAllTables;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        @Nullable
        private String copyFromAssetPath;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        @Nullable
        private File copyFromFile;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        @Nullable
        private Callable<InputStream> copyFromInputStream;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        @Nullable
        private q9.c driver;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        @Nullable
        private CoroutineContext queryCoroutineContext;

        public a(@NotNull Context context, @NotNull Class<T> cls, @Nullable String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(cls, "klass");
            this.callbacks = new ArrayList();
            this.typeConverters = new ArrayList();
            this.journalMode = d.AUTOMATIC;
            this.autoCloseTimeout = -1L;
            this.migrationContainer = new e();
            this.migrationsNotRequiredFrom = new LinkedHashSet();
            this.migrationStartAndEndVersions = new LinkedHashSet();
            this.autoMigrationSpecs = new ArrayList();
            this.requireMigration = true;
            this.inMemoryTrackingTableMode = true;
            this.klass = JvmClassMappingKt.getKotlinClass(cls);
            this.context = context;
            this.name = str;
            this.factory = null;
        }

        @NotNull
        public a<T> a(@NotNull b callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.callbacks.add(callback);
            return this;
        }

        @NotNull
        public a<T> b(@NotNull i9.b... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            for (i9.b bVar : migrations) {
                this.migrationStartAndEndVersions.add(Integer.valueOf(bVar.startVersion));
                this.migrationStartAndEndVersions.add(Integer.valueOf(bVar.endVersion));
            }
            this.migrationContainer.b((i9.b[]) Arrays.copyOf(migrations, migrations.length));
            return this;
        }

        @NotNull
        public a<T> c(@NotNull Object typeConverter) {
            Intrinsics.checkNotNullParameter(typeConverter, "typeConverter");
            this.typeConverters.add(typeConverter);
            return this;
        }

        @NotNull
        public a<T> d() {
            this.allowMainThreadQueries = true;
            return this;
        }

        @NotNull
        public T e() {
            r9.d.c pVar;
            r9.d.c cVar;
            T t;
            Executor executor = this.queryExecutor;
            if (executor == null && this.transactionExecutor == null) {
                Executor executorG = o.c.g();
                this.transactionExecutor = executorG;
                this.queryExecutor = executorG;
            } else if (executor != null && this.transactionExecutor == null) {
                this.transactionExecutor = executor;
            } else if (executor == null) {
                this.queryExecutor = this.transactionExecutor;
            }
            g0.c(this.migrationStartAndEndVersions, this.migrationsNotRequiredFrom);
            q9.c cVar2 = this.driver;
            if (cVar2 == null && this.supportOpenHelperFactory == null) {
                pVar = new j();
            } else if (cVar2 == null) {
                pVar = this.supportOpenHelperFactory;
            } else {
                if (this.supportOpenHelperFactory != null) {
                    throw new IllegalArgumentException("A RoomDatabase cannot be configured with both a SQLiteDriver and a SupportOpenHelper.Factory.");
                }
                pVar = null;
            }
            boolean z = this.autoCloseTimeout > 0;
            boolean z2 = (this.copyFromAssetPath == null && this.copyFromFile == null && this.copyFromInputStream == null) ? false : true;
            if (pVar != null) {
                if (z) {
                    if (this.name == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j = this.autoCloseTimeout;
                    TimeUnit timeUnit = this.autoCloseTimeUnit;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    pVar = new n(pVar, new l9.b(j, timeUnit, null, 4, null));
                }
                if (z2) {
                    if (this.name == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    String str = this.copyFromAssetPath;
                    int i = str == null ? 0 : 1;
                    File file = this.copyFromFile;
                    int i2 = file == null ? 0 : 1;
                    Callable<InputStream> callable = this.copyFromInputStream;
                    if (i + i2 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    pVar = new p(str, file, callable, pVar);
                }
                cVar = pVar;
            } else {
                cVar = null;
            }
            if (cVar == null) {
                if (z) {
                    throw new IllegalArgumentException("Auto Closing Database is not supported when an SQLiteDriver is configured.");
                }
                if (z2) {
                    throw new IllegalArgumentException("Pre-Package Database is not supported when an SQLiteDriver is configured.");
                }
            }
            Context context = this.context;
            String str2 = this.name;
            e eVar = this.migrationContainer;
            List<b> list = this.callbacks;
            boolean z3 = this.allowMainThreadQueries;
            d dVarResolve$room_runtime = this.journalMode.resolve$room_runtime(context);
            Executor executor2 = this.queryExecutor;
            if (executor2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor3 = this.transactionExecutor;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            androidx.coroutines.f fVar = new androidx.coroutines.f(context, str2, cVar, eVar, list, z3, dVarResolve$room_runtime, executor2, executor3, this.multiInstanceInvalidationIntent, this.requireMigration, this.allowDestructiveMigrationOnDowngrade, this.migrationsNotRequiredFrom, this.copyFromAssetPath, this.copyFromFile, this.copyFromInputStream, null, this.typeConverters, this.autoMigrationSpecs, this.allowDestructiveMigrationForAllTables, this.driver, this.queryCoroutineContext);
            fVar.f(this.inMemoryTrackingTableMode);
            Function0<T> function0 = this.factory;
            if (function0 == null || (t = (T) function0.invoke()) == null) {
                t = (T) m9.h.b(JvmClassMappingKt.getJavaClass(this.klass), null, 2, null);
            }
            t.init(fVar);
            return t;
        }

        @Deprecated(message = "Replace by overloaded version with parameter to indicate if all tables should be dropped or not.", replaceWith = @ReplaceWith(expression = "fallbackToDestructiveMigration(false)", imports = {}))
        @NotNull
        public a<T> f() {
            this.requireMigration = false;
            this.allowDestructiveMigrationOnDowngrade = true;
            return this;
        }

        @NotNull
        public final a<T> g(boolean dropAllTables) {
            this.requireMigration = false;
            this.allowDestructiveMigrationOnDowngrade = true;
            this.allowDestructiveMigrationForAllTables = dropAllTables;
            return this;
        }

        @NotNull
        public final a<T> h(boolean dropAllTables) {
            this.requireMigration = true;
            this.allowDestructiveMigrationOnDowngrade = true;
            this.allowDestructiveMigrationForAllTables = dropAllTables;
            return this;
        }

        @NotNull
        public a<T> i(@Nullable r9.d.c factory) {
            this.supportOpenHelperFactory = factory;
            return this;
        }

        @NotNull
        public a<T> j(@NotNull Executor executor) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            if (this.queryCoroutineContext != null) {
                throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
            }
            this.queryExecutor = executor;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Landroidx/room/f0$b;", "", "<init>", "()V", "Lr9/c;", "db", "", "b", "(Lr9/c;)V", "Lq9/b;", "connection", "a", "(Lq9/b;)V", "d", "c", "f", "e", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class b {
        public void a(@NotNull q9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (connection instanceof t9.a) {
                b(((t9.a) connection).getDb());
            }
        }

        public void b(@NotNull c db) {
            Intrinsics.checkNotNullParameter(db, "db");
        }

        public void c(@NotNull q9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (connection instanceof t9.a) {
                d(((t9.a) connection).getDb());
            }
        }

        public void d(@NotNull c db) {
            Intrinsics.checkNotNullParameter(db, "db");
        }

        public void e(@NotNull q9.b connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (connection instanceof t9.a) {
                f(((t9.a) connection).getDb());
            }
        }

        public void f(@NotNull c db) {
            Intrinsics.checkNotNullParameter(db, "db");
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Landroidx/room/f0$d;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "context", "resolve$room_runtime", "(Landroid/content/Context;)Landroidx/room/f0$d;", "resolve", "AUTOMATIC", "TRUNCATE", "WRITE_AHEAD_LOGGING", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum d {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final d resolve$room_runtime(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00132\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\u001e\u001a\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001d\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\"\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001d\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u000eH\u0000¢\u0006\u0004\b \u0010\u001fR,\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#¨\u0006$"}, d2 = {"Landroidx/room/f0$e;", "", "<init>", "()V", "", "Li9/b;", "migrations", "", "b", "([Li9/b;)V", "migration", "a", "(Li9/b;)V", "", "", "e", "()Ljava/util/Map;", "start", "end", "", "d", "(II)Ljava/util/List;", "startVersion", "endVersion", "", "c", "(II)Z", "migrationStart", "Lkotlin/Pair;", "", "g", "(I)Lkotlin/Pair;", "f", "", "Ljava/util/TreeMap;", "Ljava/util/Map;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRoomDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase$MigrationContainer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,2191:1\n13472#2,2:2192\n1869#3,2:2194\n384#4,7:2196\n*S KotlinDebug\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase$MigrationContainer\n*L\n1830#1:2192,2\n1840#1:2194,2\n1853#1:2196,7\n*E\n"})
    public static class e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final Map<Integer, TreeMap<Integer, i9.b>> migrations = new LinkedHashMap();

        public final void a(@NotNull i9.b migration) {
            Intrinsics.checkNotNullParameter(migration, "migration");
            int i = migration.startVersion;
            int i2 = migration.endVersion;
            Map<Integer, TreeMap<Integer, i9.b>> map = this.migrations;
            Integer numValueOf = Integer.valueOf(i);
            TreeMap<Integer, i9.b> treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                map.put(numValueOf, treeMap);
            }
            TreeMap<Integer, i9.b> treeMap2 = treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i2))) {
                Objects.toString(treeMap2.get(Integer.valueOf(i2)));
                migration.toString();
            }
            treeMap2.put(Integer.valueOf(i2), migration);
        }

        public void b(@NotNull i9.b... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            for (i9.b bVar : migrations) {
                a(bVar);
            }
        }

        public final boolean c(int startVersion, int endVersion) {
            return m9.j.a(this, startVersion, endVersion);
        }

        @Nullable
        public List<i9.b> d(int start, int end) {
            return m9.j.b(this, start, end);
        }

        @NotNull
        public Map<Integer, Map<Integer, i9.b>> e() {
            return this.migrations;
        }

        @Nullable
        public final Pair<Map<Integer, i9.b>, Iterable<Integer>> f(int migrationStart) {
            TreeMap<Integer, i9.b> treeMap = this.migrations.get(Integer.valueOf(migrationStart));
            if (treeMap == null) {
                return null;
            }
            return TuplesKt.to(treeMap, treeMap.descendingKeySet());
        }

        @Nullable
        public final Pair<Map<Integer, i9.b>, Iterable<Integer>> g(int migrationStart) {
            TreeMap<Integer, i9.b> treeMap = this.migrations.get(Integer.valueOf(migrationStart));
            if (treeMap == null) {
                return null;
            }
            return TuplesKt.to(treeMap, treeMap.keySet());
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/room/f0$f;", "", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class f {
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        g(Object obj) {
            super(0, obj, f0.class, "onClosed", "onClosed()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m4invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m4invoke() {
            ((f0) ((CallableReference) this).receiver).onClosed();
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class h extends FunctionReferenceImpl implements Function2<Function1<? super Continuation<? super Object>, ? extends Object>, Continuation<? super Object>, Object>, SuspendFunction {
        h(Object obj) {
            super(2, obj, i0.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<Object> continuation) {
            return g0.a((f0) ((CallableReference) this).receiver, function1, continuation);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class i extends FunctionReferenceImpl implements Function2<Function1<? super Continuation<? super Object>, ? extends Object>, Continuation<? super Object>, Object>, SuspendFunction {
        i(Object obj) {
            super(2, obj, i0.class, "compatTransactionCoroutineExecute", "compatTransactionCoroutineExecute(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<Object> continuation) {
            return g0.a((f0) ((CallableReference) this).receiver, function1, continuation);
        }
    }

    /* JADX INFO: renamed from: androidx.room.f0$j, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.RoomDatabase$performClear$1", f = "RoomDatabase.android.kt", i = {}, l = {531}, m = "invokeSuspend", n = {}, s = {})
    static final class p0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ boolean q;
        final /* synthetic */ String[] r;

        /* JADX INFO: renamed from: androidx.room.f0$j$a */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/room/a1;", "connection", "", "<anonymous>", "(Landroidx/room/a1;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.RoomDatabase$performClear$1$1", f = "RoomDatabase.android.kt", i = {0, 1, 2, 3, 4}, l = {532, 533, 535, 541, 542, 543}, m = "invokeSuspend", n = {"connection", "connection", "connection", "connection", "connection"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"})
        static final class a extends SuspendLambda implements Function2<a1, Continuation<? super Unit>, Object> {
            int o;
            /* synthetic */ Object p;
            final /* synthetic */ f0 q;
            final /* synthetic */ boolean r;
            final /* synthetic */ String[] s;

            /* JADX INFO: renamed from: androidx.room.f0$j$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/room/z0;", "", "<anonymous>", "(Landroidx/room/z0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.room.RoomDatabase$performClear$1$1$1", f = "RoomDatabase.android.kt", i = {0, 1, 1}, l = {537, 539}, m = "invokeSuspend", n = {"$this$withTransaction", "$this$withTransaction", "$this$forEach$iv"}, s = {"L$0", "L$0", "L$1"})
            @SourceDebugExtension({"SMAP\nRoomDatabase.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase$performClear$1$1$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,2191:1\n13472#2,2:2192\n*S KotlinDebug\n*F\n+ 1 RoomDatabase.android.kt\nandroidx/room/RoomDatabase$performClear$1$1$1\n*L\n539#1:2192,2\n*E\n"})
            static final class C0045a extends SuspendLambda implements Function2<z0<Unit>, Continuation<? super Unit>, Object> {
                Object o;
                int p;
                int q;
                int r;
                private /* synthetic */ Object s;
                final /* synthetic */ boolean t;
                final /* synthetic */ String[] u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0045a(boolean z, String[] strArr, Continuation<? super C0045a> continuation) {
                    super(2, continuation);
                    this.t = z;
                    this.u = strArr;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(z0<Unit> z0Var, Continuation<? super Unit> continuation) {
                    return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0045a c0045a = new C0045a(this.t, this.u, continuation);
                    c0045a.s = obj;
                    return c0045a;
                }

                /* JADX WARN: Code duplicated, block: B:17:0x0051  */
                /* JADX WARN: Code duplicated, block: B:21:0x007c  */
                /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
                
                    if (androidx.coroutines.c1.b(r1, "PRAGMA defer_foreign_keys = TRUE", r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:18:0x0077, code lost:
                
                    if (androidx.coroutines.c1.b(r6, r10, r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x0079, code lost:
                
                    return r0;
                 */
                /* JADX WARN: Instruction removed from duplicated block: B:17:0x0051, please report this as an issue */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0077 -> B:20:0x007a). Please report as a decompilation issue!!! */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    z0 z0Var;
                    z0 z0Var2;
                    int length;
                    int i;
                    String[] strArr;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = this.r;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            z0Var = (z0) this.s;
                            ResultKt.throwOnFailure(obj);
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            length = this.q;
                            i = this.p;
                            strArr = (String[]) this.o;
                            z0Var2 = (z0) this.s;
                            ResultKt.throwOnFailure(obj);
                        }
                        i++;
                        if (i < length) {
                            return Unit.INSTANCE;
                        }
                        String str = "DELETE FROM `" + strArr[i] + '`';
                        this.s = z0Var2;
                        this.o = strArr;
                        this.p = i;
                        this.q = length;
                        this.r = 2;
                    } else {
                        ResultKt.throwOnFailure(obj);
                        z0Var = (z0) this.s;
                        if (this.t) {
                            this.s = z0Var;
                            this.r = 1;
                        }
                    }
                    String[] strArr2 = this.u;
                    z0Var2 = z0Var;
                    length = strArr2.length;
                    i = 0;
                    strArr = strArr2;
                    if (i < length) {
                        return Unit.INSTANCE;
                    }
                    String str2 = "DELETE FROM `" + strArr[i] + '`';
                    this.s = z0Var2;
                    this.o = strArr;
                    this.p = i;
                    this.q = length;
                    this.r = 2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f0 f0Var, boolean z, String[] strArr, Continuation<? super a> continuation) {
                super(2, continuation);
                this.q = f0Var;
                this.r = z;
                this.s = strArr;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(a1 a1Var, Continuation<? super Unit> continuation) {
                return create(a1Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.q, this.r, this.s, continuation);
                aVar.p = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:18:0x005f  */
            /* JADX WARN: Code duplicated, block: B:21:0x0071 A[PHI: r1
  0x0071: PHI (r1v7 androidx.room.a1) = (r1v4 androidx.room.a1), (r1v4 androidx.room.a1), (r1v9 androidx.room.a1) binds: [B:17:0x005d, B:19:0x006e, B:10:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:24:0x0088 A[PHI: r1
  0x0088: PHI (r1v10 androidx.room.a1) = (r1v7 androidx.room.a1), (r1v12 androidx.room.a1) binds: [B:22:0x0085, B:9:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:27:0x0094 A[PHI: r1 r8
  0x0094: PHI (r1v13 androidx.room.a1) = (r1v10 androidx.room.a1), (r1v15 androidx.room.a1) binds: [B:25:0x0091, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r8v14 java.lang.Object) = (r8v13 java.lang.Object), (r8v0 java.lang.Object) binds: [B:25:0x0091, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:29:0x009c  */
            /* JADX WARN: Code duplicated, block: B:32:0x00aa A[PHI: r1
  0x00aa: PHI (r1v16 androidx.room.a1) = (r1v13 androidx.room.a1), (r1v18 androidx.room.a1) binds: [B:30:0x00a7, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x00b5, code lost:
            
                if (androidx.coroutines.c1.b(r1, "VACUUM", r7) == r0) goto L34;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                a1 a1Var;
                r invalidationTracker;
                a1.a aVar;
                C0045a c0045a;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.o) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        a1 a1Var2 = (a1) this.p;
                        this.p = a1Var2;
                        this.o = 1;
                        Object objD = a1Var2.d(this);
                        if (objD != coroutine_suspended) {
                            a1Var = a1Var2;
                            obj = objD;
                            if (((Boolean) obj).booleanValue()) {
                                aVar = a1.a.IMMEDIATE;
                                c0045a = new C0045a(this.r, this.s, null);
                                this.p = a1Var;
                                this.o = 3;
                                if (a1Var.c(aVar, c0045a, this) != coroutine_suspended) {
                                    this.p = a1Var;
                                    this.o = 4;
                                    obj = a1Var.d(this);
                                    if (obj != coroutine_suspended) {
                                        if (!((Boolean) obj).booleanValue()) {
                                            this.p = a1Var;
                                            this.o = 5;
                                            if (c1.b(a1Var, "PRAGMA wal_checkpoint(FULL)", this) != coroutine_suspended) {
                                                this.p = null;
                                                this.o = 6;
                                            }
                                            break;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            } else {
                                invalidationTracker = this.q.getInvalidationTracker();
                                this.p = a1Var;
                                this.o = 2;
                                if (invalidationTracker.F(this) != coroutine_suspended) {
                                    aVar = a1.a.IMMEDIATE;
                                    c0045a = new C0045a(this.r, this.s, null);
                                    this.p = a1Var;
                                    this.o = 3;
                                    if (a1Var.c(aVar, c0045a, this) != coroutine_suspended) {
                                        this.p = a1Var;
                                        this.o = 4;
                                        obj = a1Var.d(this);
                                        if (obj != coroutine_suspended) {
                                            if (!((Boolean) obj).booleanValue()) {
                                                this.p = a1Var;
                                                this.o = 5;
                                                if (c1.b(a1Var, "PRAGMA wal_checkpoint(FULL)", this) != coroutine_suspended) {
                                                    this.p = null;
                                                    this.o = 6;
                                                }
                                                break;
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        a1Var = (a1) this.p;
                        ResultKt.throwOnFailure(obj);
                        if (((Boolean) obj).booleanValue()) {
                            invalidationTracker = this.q.getInvalidationTracker();
                            this.p = a1Var;
                            this.o = 2;
                            if (invalidationTracker.F(this) != coroutine_suspended) {
                                aVar = a1.a.IMMEDIATE;
                                c0045a = new C0045a(this.r, this.s, null);
                                this.p = a1Var;
                                this.o = 3;
                                if (a1Var.c(aVar, c0045a, this) != coroutine_suspended) {
                                    this.p = a1Var;
                                    this.o = 4;
                                    obj = a1Var.d(this);
                                    if (obj != coroutine_suspended) {
                                        if (!((Boolean) obj).booleanValue()) {
                                            this.p = a1Var;
                                            this.o = 5;
                                            if (c1.b(a1Var, "PRAGMA wal_checkpoint(FULL)", this) != coroutine_suspended) {
                                                this.p = null;
                                                this.o = 6;
                                            }
                                            break;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                        } else {
                            aVar = a1.a.IMMEDIATE;
                            c0045a = new C0045a(this.r, this.s, null);
                            this.p = a1Var;
                            this.o = 3;
                            if (a1Var.c(aVar, c0045a, this) != coroutine_suspended) {
                                this.p = a1Var;
                                this.o = 4;
                                obj = a1Var.d(this);
                                if (obj != coroutine_suspended) {
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.p = a1Var;
                                        this.o = 5;
                                        if (c1.b(a1Var, "PRAGMA wal_checkpoint(FULL)", this) != coroutine_suspended) {
                                            this.p = null;
                                            this.o = 6;
                                        }
                                        break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 2:
                        a1Var = (a1) this.p;
                        ResultKt.throwOnFailure(obj);
                        aVar = a1.a.IMMEDIATE;
                        c0045a = new C0045a(this.r, this.s, null);
                        this.p = a1Var;
                        this.o = 3;
                        if (a1Var.c(aVar, c0045a, this) != coroutine_suspended) {
                            this.p = a1Var;
                            this.o = 4;
                            obj = a1Var.d(this);
                            if (obj != coroutine_suspended) {
                                if (!((Boolean) obj).booleanValue()) {
                                    this.p = a1Var;
                                    this.o = 5;
                                    if (c1.b(a1Var, "PRAGMA wal_checkpoint(FULL)", this) != coroutine_suspended) {
                                        this.p = null;
                                        this.o = 6;
                                    }
                                    break;
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutine_suspended;
                    case 3:
                        a1Var = (a1) this.p;
                        ResultKt.throwOnFailure(obj);
                        this.p = a1Var;
                        this.o = 4;
                        obj = a1Var.d(this);
                        if (obj != coroutine_suspended) {
                            if (!((Boolean) obj).booleanValue()) {
                                this.p = a1Var;
                                this.o = 5;
                                if (c1.b(a1Var, "PRAGMA wal_checkpoint(FULL)", this) != coroutine_suspended) {
                                    this.p = null;
                                    this.o = 6;
                                }
                                break;
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 4:
                        a1Var = (a1) this.p;
                        ResultKt.throwOnFailure(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            this.p = a1Var;
                            this.o = 5;
                            if (c1.b(a1Var, "PRAGMA wal_checkpoint(FULL)", this) != coroutine_suspended) {
                                this.p = null;
                                this.o = 6;
                                break;
                            }
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 5:
                        a1Var = (a1) this.p;
                        ResultKt.throwOnFailure(obj);
                        this.p = null;
                        this.o = 6;
                        break;
                    case 6:
                        ResultKt.throwOnFailure(obj);
                        this.q.getInvalidationTracker().z();
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p0(boolean z, String[] strArr, Continuation<? super p0> continuation) {
            super(2, continuation);
            this.q = z;
            this.r = strArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f0.this.new p0(this.q, this.r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a0 a0Var = f0.this.connectionManager;
                if (a0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
                    a0Var = null;
                }
                a aVar = new a(f0.this, this.q, this.r, null);
                this.o = 1;
                if (a0Var.K(false, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r9.d createConnectionManager$lambda$2(f0 f0Var, androidx.coroutines.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "config");
        return f0Var.createOpenHelper(fVar);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "This property is always null and will be removed in a future version.")
    protected static /* synthetic */ void getMCallbacks$annotations() {
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "This property is always null and will be removed in a future version.")
    protected static /* synthetic */ void getMDatabase$annotations() {
    }

    private final void internalBeginTransaction() {
        assertNotMainThread();
        c writableDatabase = getOpenHelper().getWritableDatabase();
        if (!writableDatabase.p()) {
            getInvalidationTracker().G();
        }
        if (writableDatabase.a2()) {
            writableDatabase.z();
        } else {
            writableDatabase.beginTransaction();
        }
    }

    private final void internalEndTransaction() {
        getOpenHelper().getWritableDatabase().g1();
        if (inTransaction()) {
            return;
        }
        getInvalidationTracker().A();
    }

    private final boolean isThreadInSuspendingTransaction() {
        CoroutineContext coroutineContext = this.suspendingTransactionContext.get();
        return (coroutineContext != null ? (w0) coroutineContext.get(w0.INSTANCE) : null) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClosed() {
        kotlinx.coroutines.p0 p0Var = this.coroutineScope;
        a0 a0Var = null;
        if (p0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
            p0Var = null;
        }
        q0.f(p0Var, (CancellationException) null, 1, (Object) null);
        getInvalidationTracker().E();
        a0 a0Var2 = this.connectionManager;
        if (a0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
        } else {
            a0Var = a0Var2;
        }
        a0Var.F();
    }

    public static /* synthetic */ Cursor query$default(f0 f0Var, r9.f fVar, CancellationSignal cancellationSignal, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i2 & 2) != 0) {
            cancellationSignal = null;
        }
        return f0Var.query(fVar, cancellationSignal);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runInTransaction$lambda$10(Runnable runnable) {
        runnable.run();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object runInTransaction$lambda$12(Function0 function0, q9.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "it");
        return function0.invoke();
    }

    private final /* synthetic */ <T extends r9.d> T unwrapOpenHelper(r9.d openHelper) {
        if (openHelper == null) {
            return null;
        }
        while (true) {
            Intrinsics.reifiedOperationMarker(3, "T");
            if (openHelper != null) {
                return (T) openHelper;
            }
            if (!(openHelper instanceof androidx.coroutines.g)) {
                return null;
            }
            openHelper = (T) ((androidx.coroutines.g) openHelper).getDelegate();
        }
    }

    public final void addTypeConverter$room_runtime(@NotNull KClass<?> kclass, @NotNull Object converter) {
        Intrinsics.checkNotNullParameter(kclass, "kclass");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.typeConverters.put(kclass, converter);
    }

    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && isMainThread$room_runtime()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (inCompatibilityMode() && !inTransaction() && isThreadInSuspendingTransaction()) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated(message = "beginTransaction() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void beginTransaction() {
        assertNotMainThread();
        internalBeginTransaction();
    }

    public abstract void clearAllTables();

    public void close() {
        this.closeBarrier.b();
    }

    @NotNull
    public r9.g compileStatement(@NotNull String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().C1(sql);
    }

    @NotNull
    public List<i9.b> createAutoMigrations(@NotNull Map<KClass<? extends i9.a>, ? extends i9.a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(autoMigrationSpecs.size()));
        Iterator<T> it = autoMigrationSpecs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(JvmClassMappingKt.getJavaClass((KClass) entry.getKey()), entry.getValue());
        }
        return getAutoMigrations(linkedHashMap);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    public final a0 createConnectionManager$room_runtime(@NotNull androidx.coroutines.f configuration) {
        m0 m0Var;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        try {
            n0 n0VarCreateOpenDelegate = createOpenDelegate();
            Intrinsics.checkNotNull(n0VarCreateOpenDelegate, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            m0Var = (m0) n0VarCreateOpenDelegate;
        } catch (NotImplementedError unused) {
            m0Var = null;
        }
        return m0Var == null ? new a0(configuration, (Function1<? super androidx.coroutines.f, ? extends r9.d>) new Function1() { // from class: androidx.room.c0
            public final Object invoke(Object obj) {
                return f0.createConnectionManager$lambda$2(this.a, (f) obj);
            }
        }, new h(this)) : new a0(configuration, m0Var, new i(this));
    }

    @NotNull
    protected abstract r createInvalidationTracker();

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    protected n0 createOpenDelegate() throws NotImplementedError {
        throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @Deprecated(message = "No longer implemented by generated")
    @NotNull
    protected r9.d createOpenHelper(@NotNull androidx.coroutines.f config) throws NotImplementedError {
        Intrinsics.checkNotNullParameter(config, "config");
        throw new NotImplementedError((String) null, 1, (DefaultConstructorMarker) null);
    }

    @Deprecated(message = "endTransaction() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void endTransaction() {
        internalEndTransaction();
    }

    @Deprecated(message = "No longer implemented by generated")
    @JvmSuppressWildcards
    @NotNull
    public List<i9.b> getAutoMigrations(@NotNull Map<Class<? extends i9.a>, i9.a> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return CollectionsKt.emptyList();
    }

    @NotNull
    /* JADX INFO: renamed from: getCloseBarrier$room_runtime, reason: from getter */
    public final g9.a getCloseBarrier() {
        return this.closeBarrier;
    }

    @NotNull
    public final kotlinx.coroutines.p0 getCoroutineScope() {
        kotlinx.coroutines.p0 p0Var = this.coroutineScope;
        if (p0Var != null) {
            return p0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
        return null;
    }

    @NotNull
    public final q9.c getDriver() {
        androidx.coroutines.f fVar = this.configuration;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configuration");
            fVar = null;
        }
        q9.c cVar = fVar.sqliteDriver;
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalStateException("No SQLiteDriver was configured with Room.");
    }

    @NotNull
    public r getInvalidationTracker() {
        r rVar = this.internalTracker;
        if (rVar != null) {
            return rVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("internalTracker");
        return null;
    }

    @NotNull
    public r9.d getOpenHelper() {
        a0 a0Var = this.connectionManager;
        if (a0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            a0Var = null;
        }
        r9.d dVarG = a0Var.getSupportOpenHelper();
        if (dVarG != null) {
            return dVarG;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    @Nullable
    public final String getPath() {
        androidx.coroutines.f fVar = this.configuration;
        androidx.coroutines.f fVar2 = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configuration");
            fVar = null;
        }
        String str = fVar.name;
        if (str == null) {
            return null;
        }
        androidx.coroutines.f fVar3 = this.configuration;
        if (fVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("configuration");
        } else {
            fVar2 = fVar3;
        }
        return fVar2.context.getDatabasePath(str).getPath();
    }

    @NotNull
    public final CoroutineContext getQueryContext() {
        kotlinx.coroutines.p0 p0Var = this.coroutineScope;
        if (p0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
            p0Var = null;
        }
        return p0Var.getCoroutineContext();
    }

    @NotNull
    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("internalQueryExecutor");
        return null;
    }

    @NotNull
    public Set<KClass<? extends i9.a>> getRequiredAutoMigrationSpecClasses() {
        Set<Class<? extends i9.a>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(requiredAutoMigrationSpecs, 10));
        Iterator<T> it = requiredAutoMigrationSpecs.iterator();
        while (it.hasNext()) {
            arrayList.add(JvmClassMappingKt.getKotlinClass((Class) it.next()));
        }
        return CollectionsKt.toSet(arrayList);
    }

    @Deprecated(message = "No longer implemented by generated")
    @NotNull
    public Set<Class<? extends i9.a>> getRequiredAutoMigrationSpecs() {
        return SetsKt.emptySet();
    }

    @NotNull
    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        Set<Map.Entry<Class<?>, List<Class<?>>>> setEntrySet = getRequiredTypeConverters().entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            KClass kotlinClass = JvmClassMappingKt.getKotlinClass(cls);
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(JvmClassMappingKt.getKotlinClass((Class) it2.next()));
            }
            Pair pair = TuplesKt.to(kotlinClass, arrayList);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    @NotNull
    public final Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClassesMap$room_runtime() {
        return getRequiredTypeConverterClasses();
    }

    @NotNull
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return MapsKt.emptyMap();
    }

    @NotNull
    public final ThreadLocal<CoroutineContext> getSuspendingTransactionContext() {
        return this.suspendingTransactionContext;
    }

    @NotNull
    public final CoroutineContext getTransactionContext$room_runtime() {
        CoroutineContext coroutineContext = this.transactionContext;
        if (coroutineContext != null) {
            return coroutineContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transactionContext");
        return null;
    }

    @NotNull
    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("internalTransactionExecutor");
        return null;
    }

    @Deprecated(message = "No longer called by generated implementation")
    @Nullable
    public <T> T getTypeConverter(@NotNull Class<T> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        return (T) this.typeConverters.get(JvmClassMappingKt.getKotlinClass(klass));
    }

    /* JADX INFO: renamed from: getUseTempTrackingTable$room_runtime, reason: from getter */
    public final boolean getUseTempTrackingTable() {
        return this.useTempTrackingTable;
    }

    public final boolean inCompatibilityMode() {
        a0 a0Var = this.connectionManager;
        if (a0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            a0Var = null;
        }
        return a0Var.getSupportOpenHelper() != null;
    }

    public boolean inTransaction() {
        return isOpenInternal$room_runtime() && getOpenHelper().getWritableDatabase().p();
    }

    public void init(@NotNull androidx.coroutines.f configuration) {
        CoroutineContext coroutineContext;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.configuration = configuration;
        this.useTempTrackingTable = configuration.getUseTempTrackingTable();
        this.connectionManager = createConnectionManager$room_runtime(configuration);
        this.internalTracker = createInvalidationTracker();
        g0.b(this, configuration);
        g0.d(this, configuration);
        CoroutineContext coroutineContext2 = configuration.queryCoroutineContext;
        kotlinx.coroutines.p0 p0Var = null;
        if (coroutineContext2 != null) {
            l0 l0Var = coroutineContext2.get(ContinuationInterceptor.Key);
            Intrinsics.checkNotNull(l0Var, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            l0 l0Var2 = l0Var;
            Executor executorA = v1.a(l0Var2);
            this.internalQueryExecutor = executorA;
            if (executorA == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalQueryExecutor");
                executorA = null;
            }
            this.internalTransactionExecutor = new y0(executorA);
            this.coroutineScope = q0.a(configuration.queryCoroutineContext.plus(b3.a(configuration.queryCoroutineContext.get(f2.f0))));
            if (inCompatibilityMode()) {
                kotlinx.coroutines.p0 p0Var2 = this.coroutineScope;
                if (p0Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
                    p0Var2 = null;
                }
                coroutineContext = p0Var2.getCoroutineContext().plus(l0Var2.limitedParallelism(1));
            } else {
                kotlinx.coroutines.p0 p0Var3 = this.coroutineScope;
                if (p0Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
                    p0Var3 = null;
                }
                coroutineContext = p0Var3.getCoroutineContext();
            }
            this.transactionContext = coroutineContext;
        } else {
            this.internalQueryExecutor = configuration.queryExecutor;
            this.internalTransactionExecutor = new y0(configuration.transactionExecutor);
            Executor executor = this.internalQueryExecutor;
            if (executor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalQueryExecutor");
                executor = null;
            }
            kotlinx.coroutines.p0 p0VarA = q0.a(v1.b(executor).plus(b3.b((f2) null, 1, (Object) null)));
            this.coroutineScope = p0VarA;
            if (p0VarA == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
                p0VarA = null;
            }
            CoroutineContext coroutineContext3 = p0VarA.getCoroutineContext();
            Executor executor2 = this.internalTransactionExecutor;
            if (executor2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalTransactionExecutor");
                executor2 = null;
            }
            this.transactionContext = coroutineContext3.plus(v1.b(executor2));
        }
        this.allowMainThreadQueries = configuration.allowMainThreadQueries;
        a0 a0Var = this.connectionManager;
        if (a0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            a0Var = null;
        }
        r9.d dVarG = a0Var.getSupportOpenHelper();
        if (dVarG != null) {
            while (!(dVarG instanceof o)) {
                if (!(dVarG instanceof androidx.coroutines.g)) {
                    dVarG = null;
                    break;
                }
                dVarG = ((androidx.coroutines.g) dVarG).getDelegate();
            }
        } else {
            dVarG = null;
            break;
        }
        o oVar = (o) dVarG;
        if (oVar != null) {
            oVar.c(configuration);
        }
        a0 a0Var2 = this.connectionManager;
        if (a0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            a0Var2 = null;
        }
        r9.d dVarG2 = a0Var2.getSupportOpenHelper();
        if (dVarG2 != null) {
            while (!(dVarG2 instanceof l9.i)) {
                if (!(dVarG2 instanceof androidx.coroutines.g)) {
                    dVarG2 = null;
                    break;
                }
                dVarG2 = ((androidx.coroutines.g) dVarG2).getDelegate();
            }
        } else {
            dVarG2 = null;
            break;
        }
        l9.i iVar = (l9.i) dVarG2;
        if (iVar != null) {
            this.autoCloser = iVar.getAutoCloser();
            l9.b bVarB = iVar.getAutoCloser();
            kotlinx.coroutines.p0 p0Var4 = this.coroutineScope;
            if (p0Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
            } else {
                p0Var = p0Var4;
            }
            bVarB.k(p0Var);
            getInvalidationTracker().D(iVar.getAutoCloser());
        }
        if (configuration.multiInstanceInvalidationServiceIntent != null) {
            if (configuration.name == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            getInvalidationTracker().r(configuration.context, configuration.name, configuration.multiInstanceInvalidationServiceIntent);
        }
    }

    @Deprecated(message = "No longer called by generated")
    protected void internalInitInvalidationTracker(@NotNull c db) {
        Intrinsics.checkNotNullParameter(db, "db");
        internalInitInvalidationTracker(new t9.a(db));
    }

    public final boolean isMainThread$room_runtime() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        l9.b bVar = this.autoCloser;
        if (bVar != null) {
            return bVar.m();
        }
        a0 a0Var = this.connectionManager;
        if (a0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            a0Var = null;
        }
        return a0Var.J();
    }

    public final boolean isOpenInternal$room_runtime() {
        l9.b bVar = this.autoCloser;
        if (bVar != null) {
            c cVarI = bVar.getDelegateDatabase();
            if (cVarI != null) {
                return cVarI.isOpen();
            }
            return false;
        }
        a0 a0Var = this.connectionManager;
        if (a0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            a0Var = null;
        }
        return a0Var.J();
    }

    protected final void performClear(boolean hasForeignKeys, @NotNull String... tableNames) {
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        r.a(new p0(hasForeignKeys, tableNames, null));
    }

    @JvmOverloads
    @NotNull
    public final Cursor query(@NotNull r9.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "query");
        return query$default(this, fVar, null, 2, null);
    }

    public void runInTransaction(@NotNull final Runnable body) {
        Intrinsics.checkNotNullParameter(body, "body");
        runInTransaction(new Function0() { // from class: androidx.room.b0
            public final Object invoke() {
                return f0.runInTransaction$lambda$10(body);
            }
        });
    }

    @Deprecated(message = "setTransactionSuccessful() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void setTransactionSuccessful() {
        getOpenHelper().getWritableDatabase().Y0();
    }

    public final void setUseTempTrackingTable$room_runtime(boolean z) {
        this.useTempTrackingTable = z;
    }

    @Nullable
    public final <R> Object useConnection(boolean z, @NotNull Function2<? super a1, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        a0 a0Var = this.connectionManager;
        if (a0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            a0Var = null;
        }
        return a0Var.K(z, function2, continuation);
    }

    @NotNull
    public final <T> T getTypeConverter(@NotNull KClass<T> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        T t = (T) this.typeConverters.get(klass);
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of androidx.room.RoomDatabase.getTypeConverter");
        return t;
    }

    protected final void internalInitInvalidationTracker(@NotNull q9.b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        getInvalidationTracker().s(connection);
    }

    @NotNull
    public Cursor query(@NotNull String query, @Nullable Object[] args) {
        Intrinsics.checkNotNullParameter(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().L1(new r9.a(query, args));
    }

    public <V> V runInTransaction(@NotNull final Callable<V> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return (V) runInTransaction(new Function0() { // from class: androidx.room.d0
            public final Object invoke() {
                return body.call();
            }
        });
    }

    private final <T> T runInTransaction(final Function0<? extends T> body) {
        if (inCompatibilityMode()) {
            beginTransaction();
            try {
                T t = (T) body.invoke();
                setTransactionSuccessful();
                return t;
            } finally {
                endTransaction();
            }
        }
        return (T) m9.c.e(this, false, true, new Function1() { // from class: androidx.room.e0
            public final Object invoke(Object obj) {
                return f0.runInTransaction$lambda$12(body, (b) obj);
            }
        });
    }

    @JvmOverloads
    @NotNull
    public Cursor query(@NotNull r9.f query, @Nullable CancellationSignal signal) {
        Intrinsics.checkNotNullParameter(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (signal != null) {
            return getOpenHelper().getWritableDatabase().J1(query, signal);
        }
        return getOpenHelper().getWritableDatabase().L1(query);
    }
}
