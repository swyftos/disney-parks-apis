package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001d\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\u000f\u0010\u0001\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0001\u0010\u000fJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&J\u0088\u0001\u00102\u001a\u0004\u0018\u00010\u001d\"\u0004\b\u0001\u0010'2\u0006\u0010!\u001a\u00020(2\u0006\u0010)\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2M\u00100\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110.¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u0016\u0018\u00010*2\b\u00101\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b2\u00103Jx\u00105\u001a\u0004\u0018\u000104\"\u0004\b\u0001\u0010'2\u0006\u0010)\u001a\u00028\u00012\b\u00101\u001a\u0004\u0018\u00010\u001d2M\u00100\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110.¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u0016\u0018\u00010*H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u0002072\b\u0010)\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0016H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0016H\u0016¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u00020\rH\u0001¢\u0006\u0004\b=\u0010\u000fJ\u0017\u0010@\u001a\n\u0018\u00010>j\u0004\u0018\u0001`?H\u0016¢\u0006\u0004\b@\u0010AJ\u0011\u0010B\u001a\u0004\u0018\u00010\u001dH\u0010¢\u0006\u0004\bB\u0010CJ!\u0010E\u001a\u00020\u00162\b\u0010D\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0011\u001a\u00020\u0010H\u0010¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bG\u0010\u0013J\u0017\u0010H\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\bH\u0010IJ\u001f\u0010K\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020J2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bK\u0010LJp\u0010M\u001a\u00020\u0016\"\u0004\b\u0001\u0010'2K\u00100\u001aG\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110.¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00160*2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010-\u001a\u00028\u0001¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u00102\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bQ\u0010RJ\u0011\u0010S\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0004\bS\u0010CJ\u000f\u0010T\u001a\u00020\u0016H\u0000¢\u0006\u0004\bT\u0010;J\u001d\u0010W\u001a\u00020\u00162\f\u0010V\u001a\b\u0012\u0004\u0012\u00028\u00000UH\u0016¢\u0006\u0004\bW\u0010 J<\u0010Y\u001a\u00020\u00162\u0006\u0010-\u001a\u00028\u00002#\u00100\u001a\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0016\u0018\u00010XH\u0016¢\u0006\u0004\bY\u0010ZJp\u0010[\u001a\u00020\u0016\"\b\b\u0001\u0010'*\u00028\u00002\u0006\u0010-\u001a\u00028\u00012M\u00100\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110.¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u0016\u0018\u00010*H\u0016¢\u0006\u0004\b[\u0010\\J#\u0010^\u001a\u00020\u00162\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010]\u001a\u00020\tH\u0016¢\u0006\u0004\b^\u0010_J8\u0010a\u001a\u00020\u00162'\u0010\u001e\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00160Xj\u0002``H\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010c\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020JH\u0000¢\u0006\u0004\bc\u0010dJv\u0010e\u001a\u00020\u0016\"\u0004\b\u0001\u0010'2\u0006\u0010)\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2O\b\u0002\u00100\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110.¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u0016\u0018\u00010*H\u0000¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\u0016H\u0000¢\u0006\u0004\bg\u0010;J|\u0010h\u001a\u0004\u0018\u00010\u001d\"\b\b\u0001\u0010'*\u00028\u00002\u0006\u0010-\u001a\u00028\u00012\b\u00101\u001a\u0004\u0018\u00010\u001d2M\u00100\u001aI\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0013\u0012\u00110.¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u0016\u0018\u00010*H\u0016¢\u0006\u0004\bh\u0010iJ\u0019\u0010k\u001a\u0004\u0018\u00010\u001d2\u0006\u0010j\u001a\u00020\u0010H\u0016¢\u0006\u0004\bk\u0010lJ\u0017\u0010n\u001a\u00020\u00162\u0006\u0010m\u001a\u00020\u001dH\u0016¢\u0006\u0004\bn\u0010 J\u001b\u0010p\u001a\u00020\u0016*\u00020o2\u0006\u0010-\u001a\u00028\u0000H\u0016¢\u0006\u0004\bp\u0010qJ\u001f\u0010r\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010!\u001a\u0004\u0018\u00010\u001dH\u0010¢\u0006\u0004\br\u0010sJ\u001b\u0010t\u001a\u0004\u0018\u00010\u00102\b\u0010!\u001a\u0004\u0018\u00010\u001dH\u0010¢\u0006\u0004\bt\u0010uJ\u000f\u0010w\u001a\u00020vH\u0016¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020vH\u0014¢\u0006\u0004\by\u0010xR \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bt\u0010z\u001a\u0004\b{\u0010|R\u001a\u0010/\u001a\u00020.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\br\u0010}\u001a\u0004\b~\u0010\u007fR\u0018\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u001cR\u0016\u0010\u0083\u0001\u001a\u00020v8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010xR\u0017\u0010!\u001a\u0004\u0018\u00010\u001d8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010CR\u0016\u0010\u0085\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010\u000fR\u0016\u0010\u0086\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010\u000fR\u0016\u0010\u0087\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010\u000fR\u001f\u0010\u008a\u0001\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\r\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004R\u0015\u0010\u008e\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u008d\u00018\u0002X\u0082\u0004R\u0015\u0010\u008f\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u008d\u00018\u0002X\u0082\u0004¨\u0006\u0090\u0001"}, d2 = {"Lkotlinx/coroutines/p;", "T", "Lkotlinx/coroutines/d1;", "Lkotlinx/coroutines/n;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/q3;", "Lkotlin/coroutines/Continuation;", "delegate", "", "resumeMode", "<init>", "(Lkotlin/coroutines/Continuation;I)V", "", "H", "()Z", "", "cause", "n", "(Ljava/lang/Throwable;)Z", "Lbn0/b0;", "segment", "", "m", "(Lbn0/b0;Ljava/lang/Throwable;)V", "V", "Lkotlinx/coroutines/i1;", "D", "()Lkotlinx/coroutines/i1;", "", "handler", "F", "(Ljava/lang/Object;)V", "state", "I", "(Ljava/lang/Object;Ljava/lang/Object;)V", "mode", "q", "(I)V", "R", "Lkotlinx/coroutines/t2;", "proposedUpdate", "Lkotlin/Function3;", "Lkotlin/ParameterName;", com.disney.wdpro.dash.dao.f0.NAME_PROPERTY, "value", "Lkotlin/coroutines/CoroutineContext;", "context", "onCancellation", "idempotent", "S", "(Lkotlinx/coroutines/t2;Ljava/lang/Object;ILkotlin/jvm/functions/Function3;Ljava/lang/Object;)Ljava/lang/Object;", "Lbn0/e0;", "U", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lbn0/e0;", "", "i", "(Ljava/lang/Object;)Ljava/lang/Void;", "p", "()V", "C", "N", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "g", "()Ljava/lang/Object;", "takenState", "b", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "cancel", "K", "(Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/m;", "k", "(Lkotlinx/coroutines/m;Ljava/lang/Throwable;)V", "l", "(Lkotlin/jvm/functions/Function3;Ljava/lang/Throwable;Ljava/lang/Object;)V", "Lkotlinx/coroutines/f2;", "parent", "r", "(Lkotlinx/coroutines/f2;)Ljava/lang/Throwable;", "u", "M", "Lkotlin/Result;", "result", "resumeWith", "Lkotlin/Function1;", "O", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "j", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "index", "a", "(Lbn0/b0;I)V", "Lkotlinx/coroutines/CompletionHandler;", "v", "(Lkotlin/jvm/functions/Function1;)V", "G", "(Lkotlinx/coroutines/m;)V", "Q", "(Ljava/lang/Object;ILkotlin/jvm/functions/Function3;)V", "o", "L", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "exception", "x", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", "t", "Lkotlinx/coroutines/l0;", "E", "(Lkotlinx/coroutines/l0;Ljava/lang/Object;)V", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "d", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "", "toString", "()Ljava/lang/String;", "J", "Lkotlin/coroutines/Continuation;", "c", "()Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "s", "parentHandle", "y", "stateDebugRepresentation", "w", "isActive", "isCompleted", "isCancelled", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "Lkotlinx/atomicfu/AtomicInt;", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nCancellableContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImplKt\n+ 4 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,701:1\n227#1,10:705\n227#1,10:716\n1#2:702\n20#3:703\n20#3:704\n18#3:715\n17#3:726\n18#3,3:727\n17#3:730\n18#3,3:731\n18#3:738\n17#3,4:739\n57#4,2:734\n57#4,2:736\n57#4,2:743\n*S KotlinDebug\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CancellableContinuationImpl\n*L\n239#1:705,10\n244#1:716,10\n69#1:703\n155#1:704\n242#1:715\n271#1:726\n272#1:727,3\n281#1:730\n282#1:731,3\n387#1:738\n390#1:739,4\n323#1:734,2\n333#1:736,2\n614#1:743,2\n*E\n"})
public class p<T> extends d1<T> implements n<T>, CoroutineStackFrame, q3 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(p.class, "_decisionAndIndex$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "_state$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(p.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Continuation<T> delegate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final CoroutineContext context;

    /* JADX WARN: Multi-variable type inference failed */
    public p(@NotNull Continuation<? super T> continuation, int i) {
        super(i);
        this.delegate = continuation;
        this.context = continuation.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = d.a;
    }

    private final i1 D() {
        f2 f2Var = (f2) getContext().get(f2.INSTANCE);
        if (f2Var == null) {
            return null;
        }
        i1 i1VarO = j2.o(f2Var, false, new t(this), 1, null);
        androidx.concurrent.futures.b.a(h, this, (Object) null, i1VarO);
        return i1VarO;
    }

    private final void F(Object handler) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof d) {
                if (androidx.concurrent.futures.b.a(g, this, obj, handler)) {
                    return;
                }
            } else if ((obj instanceof m) || (obj instanceof bn0.b0)) {
                I(handler, obj);
            } else {
                if (obj instanceof c0) {
                    c0 c0Var = (c0) obj;
                    if (!c0Var.c()) {
                        I(handler, obj);
                    }
                    if (obj instanceof s) {
                        Throwable th = c0Var.cause;
                        if (handler instanceof m) {
                            k((m) handler, th);
                            return;
                        } else {
                            Intrinsics.checkNotNull(handler, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m((bn0.b0) handler, th);
                            return;
                        }
                    }
                    return;
                }
                if (obj instanceof CompletedContinuation) {
                    CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                    if (completedContinuation.cancelHandler != null) {
                        I(handler, obj);
                    }
                    if (handler instanceof bn0.b0) {
                        return;
                    }
                    Intrinsics.checkNotNull(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    m mVar = (m) handler;
                    if (completedContinuation.c()) {
                        k(mVar, completedContinuation.cancelCause);
                        return;
                    } else {
                        if (androidx.concurrent.futures.b.a(g, this, obj, CompletedContinuation.b(completedContinuation, null, mVar, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (handler instanceof bn0.b0) {
                        return;
                    }
                    Intrinsics.checkNotNull(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (androidx.concurrent.futures.b.a(g, this, obj, new CompletedContinuation(obj, (m) handler, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    private final boolean H() {
        if (!e1.c(this.resumeMode)) {
            return false;
        }
        Continuation<T> continuation = this.delegate;
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((bn0.i) continuation).n();
    }

    private final void I(Object handler, Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler + ", already has " + state).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(Function1 function1, Throwable th, Object obj, CoroutineContext coroutineContext) {
        function1.invoke(th);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static /* synthetic */ void R(p pVar, Object obj, int i, Function3 function3, int i2, Object obj2) throws KotlinNothingValueException {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i2 & 4) != 0) {
            function3 = null;
        }
        pVar.Q(obj, i, function3);
    }

    private final <R> Object S(t2 state, R proposedUpdate, int resumeMode, Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation, Object idempotent) {
        if (proposedUpdate instanceof c0) {
            return proposedUpdate;
        }
        if ((e1.b(resumeMode) || idempotent != null) && !(onCancellation == null && !(state instanceof m) && idempotent == null)) {
            return new CompletedContinuation(proposedUpdate, state instanceof m ? (m) state : null, onCancellation, idempotent, null, 16, null);
        }
        return proposedUpdate;
    }

    private final boolean T() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f.compareAndSet(this, i, 1073741824 + (536870911 & i)));
        return true;
    }

    private final <R> bn0.e0 U(R proposedUpdate, Object idempotent, Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof t2)) {
                Object obj2 = idempotent;
                if ((obj instanceof CompletedContinuation) && obj2 != null && ((CompletedContinuation) obj).idempotentResume == obj2) {
                    return q.a;
                }
                return null;
            }
            p<T> pVar = this;
            R r = proposedUpdate;
            Object obj3 = idempotent;
            Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3 = onCancellation;
            if (androidx.concurrent.futures.b.a(g, pVar, obj, pVar.S((t2) obj, r, this.resumeMode, function3, obj3))) {
                pVar.p();
                return q.a;
            }
            this = pVar;
            proposedUpdate = r;
            onCancellation = function3;
            idempotent = obj3;
        }
    }

    private final boolean V() {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f.compareAndSet(this, i, 536870912 + (536870911 & i)));
        return true;
    }

    private final Void i(Object proposedUpdate) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + proposedUpdate).toString());
    }

    private final void m(bn0.b0<?> segment, Throwable cause) {
        int i = f.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            segment.s(i, cause, getContext());
        } catch (Throwable th) {
            CoroutineContext.a(getContext(), new d0("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    private final boolean n(Throwable cause) {
        if (!H()) {
            return false;
        }
        Continuation<T> continuation = this.delegate;
        Intrinsics.checkNotNull(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((bn0.i) continuation).o(cause);
    }

    private final void p() {
        if (H()) {
            return;
        }
        o();
    }

    private final void q(int mode) {
        if (T()) {
            return;
        }
        e1.a(this, mode);
    }

    private final i1 s() {
        return (i1) h.get(this);
    }

    private final String y() {
        Object objW = w();
        if (objW instanceof t2) {
            return "Active";
        }
        return objW instanceof s ? "Cancelled" : "Completed";
    }

    public void C() {
        i1 i1VarD = D();
        if (i1VarD != null && isCompleted()) {
            i1VarD.dispose();
            h.set(this, s2.a);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // kotlinx.coroutines.n
    public void E(@NotNull l0 l0Var, T t) throws KotlinNothingValueException {
        Continuation<T> continuation = this.delegate;
        bn0.i iVar = continuation instanceof bn0.i ? (bn0.i) continuation : null;
        R(this, t, (iVar != null ? iVar.dispatcher : null) == l0Var ? 4 : this.resumeMode, null, 4, null);
    }

    public final void G(@NotNull m handler) {
        F(handler);
    }

    @NotNull
    protected String J() {
        return "CancellableContinuation";
    }

    public final void K(@NotNull Throwable cause) {
        if (n(cause)) {
            return;
        }
        cancel(cause);
        p();
    }

    @Override // kotlinx.coroutines.n
    @Nullable
    public <R extends T> Object L(R value, @Nullable Object idempotent, @Nullable Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
        return U(value, idempotent, onCancellation);
    }

    public final void M() {
        Throwable thQ;
        Continuation<T> continuation = this.delegate;
        bn0.i iVar = continuation instanceof bn0.i ? (bn0.i) continuation : null;
        if (iVar == null || (thQ = iVar.q(this)) == null) {
            return;
        }
        o();
        cancel(thQ);
    }

    @JvmName(name = "resetStateReusable")
    public final boolean N() {
        Object obj = g.get(this);
        if ((obj instanceof CompletedContinuation) && ((CompletedContinuation) obj).idempotentResume != null) {
            o();
            return false;
        }
        f.set(this, 536870911);
        g.set(this, d.a);
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public void O(T value, @Nullable final Function1<? super Throwable, Unit> onCancellation) throws KotlinNothingValueException {
        Q(value, this.resumeMode, onCancellation != null ? new Function3() { // from class: kotlinx.coroutines.o
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return p.P(onCancellation, (Throwable) obj, obj2, (CoroutineContext) obj3);
            }
        } : null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final <R> void Q(R proposedUpdate, int resumeMode, @Nullable Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) throws KotlinNothingValueException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof t2)) {
                p<T> pVar = this;
                R r = proposedUpdate;
                Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3 = onCancellation;
                if (obj instanceof s) {
                    s sVar = (s) obj;
                    if (sVar.e()) {
                        if (function3 != null) {
                            pVar.l(function3, sVar.cause, r);
                            return;
                        }
                        return;
                    }
                }
                pVar.i(r);
                throw new KotlinNothingValueException();
            }
            p<T> pVar2 = this;
            R r2 = proposedUpdate;
            int i = resumeMode;
            Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function4 = onCancellation;
            if (androidx.concurrent.futures.b.a(g, pVar2, obj, pVar2.S((t2) obj, r2, i, function4, null))) {
                pVar2.p();
                pVar2.q(i);
                return;
            } else {
                this = pVar2;
                proposedUpdate = r2;
                resumeMode = i;
                onCancellation = function4;
            }
        }
    }

    @Override // kotlinx.coroutines.q3
    public void a(@NotNull bn0.b0<?> segment, int index) {
        int i;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
        do {
            i = atomicIntegerFieldUpdater.get(this);
            if ((i & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, ((i >> 29) << 29) + index));
        F(segment);
    }

    @Override // kotlinx.coroutines.d1
    public void b(@Nullable Object takenState, @NotNull Throwable cause) {
        Throwable th;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof t2) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof c0) {
                return;
            }
            if (obj instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                if (completedContinuation.c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th2 = cause;
                th = th2;
                if (androidx.concurrent.futures.b.a(g, this, obj, CompletedContinuation.b(completedContinuation, null, null, null, null, th2, 15, null))) {
                    completedContinuation.d(this, th);
                    return;
                }
            } else {
                th = cause;
                if (androidx.concurrent.futures.b.a(g, this, obj, new CompletedContinuation(obj, null, null, null, th, 14, null))) {
                    return;
                }
            }
            cause = th;
        }
    }

    @Override // kotlinx.coroutines.d1
    @NotNull
    public final Continuation<T> c() {
        return this.delegate;
    }

    @Override // kotlinx.coroutines.n
    public boolean cancel(@Nullable Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof t2)) {
                return false;
            }
        } while (!androidx.concurrent.futures.b.a(g, this, obj, new s(this, cause, (obj instanceof m) || (obj instanceof bn0.b0))));
        t2 t2Var = (t2) obj;
        if (t2Var instanceof m) {
            k((m) obj, cause);
        } else if (t2Var instanceof bn0.b0) {
            m((bn0.b0) obj, cause);
        }
        p();
        q(this.resumeMode);
        return true;
    }

    @Override // kotlinx.coroutines.d1
    @Nullable
    public Throwable d(@Nullable Object state) {
        Throwable thD = super.d(state);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.d1
    public <T> T e(@Nullable Object state) {
        return state instanceof CompletedContinuation ? (T) ((CompletedContinuation) state).result : state;
    }

    @Override // kotlinx.coroutines.d1
    @Nullable
    public Object g() {
        return w();
    }

    @Nullable
    public CoroutineStackFrame getCallerFrame() {
        CoroutineStackFrame coroutineStackFrame = this.delegate;
        if (coroutineStackFrame instanceof CoroutineStackFrame) {
            return coroutineStackFrame;
        }
        return null;
    }

    @NotNull
    public CoroutineContext getContext() {
        return this.context;
    }

    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.n
    public boolean isActive() {
        return w() instanceof t2;
    }

    @Override // kotlinx.coroutines.n
    public boolean isCancelled() {
        return w() instanceof s;
    }

    @Override // kotlinx.coroutines.n
    public boolean isCompleted() {
        return !(w() instanceof t2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // kotlinx.coroutines.n
    public <R extends T> void j(R value, @Nullable Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) throws KotlinNothingValueException {
        Q(value, this.resumeMode, onCancellation);
    }

    public final void k(@NotNull m handler, @Nullable Throwable cause) {
        try {
            handler.b(cause);
        } catch (Throwable th) {
            CoroutineContext.a(getContext(), new d0("Exception in invokeOnCancellation handler for " + this, th));
        }
    }

    public final <R> void l(@NotNull Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation, @NotNull Throwable cause, R value) {
        try {
            onCancellation.invoke(cause, value, getContext());
        } catch (Throwable th) {
            CoroutineContext.a(getContext(), new d0("Exception in resume onCancellation handler for " + this, th));
        }
    }

    public final void o() {
        i1 i1VarS = s();
        if (i1VarS == null) {
            return;
        }
        i1VarS.dispose();
        h.set(this, s2.a);
    }

    @NotNull
    public Throwable r(@NotNull f2 parent) {
        return parent.getCancellationException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public void resumeWith(@NotNull Object result) throws KotlinNothingValueException {
        R(this, e0.c(result, this), this.resumeMode, null, 4, null);
    }

    @Override // kotlinx.coroutines.n
    public void t(@NotNull Object token) {
        q(this.resumeMode);
    }

    @NotNull
    public String toString() {
        return J() + '(' + Continuation.c(this.delegate) + "){" + y() + "}@" + Continuation.b(this);
    }

    @PublishedApi
    @Nullable
    public final Object u() throws Throwable {
        f2 f2Var;
        boolean zH = H();
        if (V()) {
            if (s() == null) {
                D();
            }
            if (zH) {
                M();
            }
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        if (zH) {
            M();
        }
        Object objW = w();
        if (objW instanceof c0) {
            throw ((c0) objW).cause;
        }
        if (!e1.b(this.resumeMode) || (f2Var = (f2) getContext().get(f2.INSTANCE)) == null || f2Var.isActive()) {
            return e(objW);
        }
        CancellationException cancellationException = f2Var.getCancellationException();
        b(objW, cancellationException);
        throw cancellationException;
    }

    @Override // kotlinx.coroutines.n
    public void v(@NotNull Function1<? super Throwable, Unit> handler) {
        r.c(this, new m.a(handler));
    }

    @Nullable
    public final Object w() {
        return g.get(this);
    }

    @Override // kotlinx.coroutines.n
    @Nullable
    public Object x(@NotNull Throwable exception) {
        return U(new c0(exception, false, 2, null), null, null);
    }
}
