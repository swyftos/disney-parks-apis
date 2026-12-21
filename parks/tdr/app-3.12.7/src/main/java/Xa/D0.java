package Xa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.C5826e;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0005i§\u0001\u0098\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u0014*\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010!J\u0019\u0010&\u001a\u00020%2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b4\u00105J\u001b\u00106\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b6\u00103J\u0019\u00107\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\u0017H\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b9\u0010:J%\u0010;\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b;\u0010<J#\u0010=\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b=\u0010>J*\u0010A\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010@\u001a\u00020?2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082\u0010¢\u0006\u0004\bA\u0010BJ)\u0010D\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010C\u001a\u00020?2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u0004\u0018\u00010?*\u00020FH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020I2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bJ\u0010KJ\u0012\u0010L\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\bL\u00101J\u0019\u0010N\u001a\u00020\u00142\b\u0010M\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\u0004¢\u0006\u0004\bP\u0010/J\u000f\u0010Q\u001a\u00020\u0014H\u0014¢\u0006\u0004\bQ\u0010RJ\u0011\u0010U\u001a\u00060Sj\u0002`T¢\u0006\u0004\bU\u0010VJ#\u0010X\u001a\u00060Sj\u0002`T*\u00020\u000f2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010IH\u0004¢\u0006\u0004\bX\u0010YJ'\u0010^\u001a\u00020]2\u0018\u0010\\\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140Zj\u0002`[¢\u0006\u0004\b^\u0010_J7\u0010b\u001a\u00020]2\u0006\u0010`\u001a\u00020\u00042\u0006\u0010a\u001a\u00020\u00042\u0018\u0010\\\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140Zj\u0002`[¢\u0006\u0004\bb\u0010cJ\u001f\u0010e\u001a\u00020]2\u0006\u0010a\u001a\u00020\u00042\u0006\u0010d\u001a\u00020+H\u0000¢\u0006\u0004\be\u0010fJ\u0010\u0010g\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bg\u00101J\u0017\u0010h\u001a\u00020\u00142\u0006\u0010d\u001a\u00020+H\u0000¢\u0006\u0004\bh\u0010-J\u001f\u0010i\u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0018\u00010Sj\u0004\u0018\u0001`TH\u0016¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020IH\u0014¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bm\u0010nJ\u0015\u0010p\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u0003¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\br\u0010#J\u0017\u0010s\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bs\u0010#J\u0019\u0010t\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bt\u0010uJ\u0013\u0010v\u001a\u00060Sj\u0002`TH\u0016¢\u0006\u0004\bv\u0010VJ\u0019\u0010w\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bw\u0010uJ\u001b\u0010x\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bx\u00103J\u0015\u0010z\u001a\u00020y2\u0006\u0010@\u001a\u00020\u0002¢\u0006\u0004\bz\u0010{J\u0017\u0010}\u001a\u00020\u00142\u0006\u0010|\u001a\u00020\u000fH\u0010¢\u0006\u0004\b}\u0010nJ\u0019\u0010~\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b~\u0010nJ\u0017\u0010\u007f\u001a\u00020\u00042\u0006\u0010|\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u007f\u0010#J\u001c\u0010\u0080\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0082\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0082\u0001\u0010\u0081\u0001J\u0011\u0010\u0083\u0001\u001a\u00020IH\u0016¢\u0006\u0005\b\u0083\u0001\u0010lJ\u0011\u0010\u0084\u0001\u001a\u00020IH\u0007¢\u0006\u0005\b\u0084\u0001\u0010lJ\u0011\u0010\u0085\u0001\u001a\u00020IH\u0010¢\u0006\u0005\b\u0085\u0001\u0010lJ\u0014\u0010\u0086\u0001\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0014\u0010\u0088\u0001\u001a\u0004\u0018\u00010\nH\u0084@¢\u0006\u0005\b\u0088\u0001\u00101R\u001e\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u00105R\u0019\u0010\u008e\u0001\u001a\u0007\u0012\u0002\b\u00030\u008b\u00018F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R.\u0010\u0094\u0001\u001a\u0004\u0018\u00010y2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010y8@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010M\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0087\u0001R\u0016\u0010\u0099\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010/R\u0013\u0010\u009b\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010/R\u0013\u0010\u009d\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010/R\u0016\u0010\u009f\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010/R\u0016\u0010¡\u0001\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b \u0001\u0010/R\u0016\u0010£\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b¢\u0001\u0010/R\u0015\u0010¥\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\n0¤\u00018\u0002X\u0082\u0004R\u0015\u0010¦\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010y0¤\u00018\u0002X\u0082\u0004¨\u0006¨\u0001"}, d2 = {"LXa/D0;", "LXa/y0;", "LXa/w;", "LXa/M0;", "", "active", "<init>", "(Z)V", "LXa/D0$c;", "state", "", "proposedUpdate", "J", "(LXa/D0$c;Ljava/lang/Object;)Ljava/lang/Object;", "", "", "exceptions", "N", "(LXa/D0$c;Ljava/util/List;)Ljava/lang/Throwable;", "rootCause", "Lza/G;", "s", "(Ljava/lang/Throwable;Ljava/util/List;)V", "LXa/u0;", "update", "E0", "(LXa/u0;Ljava/lang/Object;)Z", "E", "(LXa/u0;Ljava/lang/Object;)V", "LXa/I0;", "list", "cause", "p0", "(LXa/I0;Ljava/lang/Throwable;)V", "A", "(Ljava/lang/Throwable;)Z", "q0", "", "z0", "(Ljava/lang/Object;)I", "LXa/h0;", "v0", "(LXa/h0;)V", "LXa/C0;", "w0", "(LXa/C0;)V", "i0", "()Z", "j0", "(LCa/e;)Ljava/lang/Object;", "z", "(Ljava/lang/Object;)Ljava/lang/Object;", "G", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "k0", "Q", "(LXa/u0;)LXa/I0;", "F0", "(LXa/u0;Ljava/lang/Throwable;)Z", "I0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "J0", "(LXa/u0;Ljava/lang/Object;)Ljava/lang/Object;", "LXa/v;", "child", "K0", "(LXa/D0$c;LXa/v;Ljava/lang/Object;)Z", "lastChild", "F", "(LXa/D0$c;LXa/v;Ljava/lang/Object;)V", "Lcb/n;", "o0", "(Lcb/n;)LXa/v;", "", "A0", "(Ljava/lang/Object;)Ljava/lang/String;", "v", "parent", "e0", "(LXa/y0;)V", "start", "u0", "()V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "D", "()Ljava/util/concurrent/CancellationException;", "message", "B0", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "LXa/e0;", "K", "(LKa/l;)LXa/e0;", "onCancelling", "invokeImmediately", "t0", "(ZZLKa/l;)LXa/e0;", "node", "f0", "(ZLXa/C0;)LXa/e0;", "H0", "x0", "c", "(Ljava/util/concurrent/CancellationException;)V", "B", "()Ljava/lang/String;", "y", "(Ljava/lang/Throwable;)V", "parentJob", "N0", "(LXa/M0;)V", "C", "w", "x", "(Ljava/lang/Object;)Z", "c0", "l0", "m0", "LXa/u;", "U", "(LXa/w;)LXa/u;", "exception", "d0", "r0", "b0", "s0", "(Ljava/lang/Object;)V", "t", "toString", "D0", "n0", "L", "()Ljava/lang/Object;", "u", "M", "exceptionOrNull", "LCa/i$c;", "getKey", "()LCa/i$c;", "key", "value", "V", "()LXa/u;", "y0", "(LXa/u;)V", "parentHandle", "T", "()LXa/y0;", "Y", "a", "isActive", "h", "isCompleted", "g0", "isCancelled", "P", "onCancelComplete", "h0", "isScopedCoroutine", "O", "handlesException", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "b", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class D0 implements InterfaceC2085y0, InterfaceC2080w, M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13346a = AtomicReferenceFieldUpdater.newUpdater(D0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f13347b = AtomicReferenceFieldUpdater.newUpdater(D0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LXa/D0$a;", "T", "LXa/p;", "LCa/e;", "delegate", "LXa/D0;", "job", "<init>", "(LCa/e;LXa/D0;)V", "LXa/y0;", "parent", "", "y", "(LXa/y0;)Ljava/lang/Throwable;", "", "M", "()Ljava/lang/String;", "i", "LXa/D0;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a<T> extends C2067p<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private final D0 job;

        public a(Ca.e<? super T> eVar, D0 d10) {
            super(eVar, 1);
            this.job = d10;
        }

        @Override // Xa.C2067p
        protected String M() {
            return "AwaitContinuation";
        }

        @Override // Xa.C2067p
        public Throwable y(InterfaceC2085y0 parent) {
            Throwable thF;
            Object objY = this.job.Y();
            if (!(objY instanceof c) || (thF = ((c) objY).f()) == null) {
                return objY instanceof C ? ((C) objY).cause : parent.D();
            }
            return thF;
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"LXa/D0$b;", "LXa/C0;", "LXa/D0;", "parent", "LXa/D0$c;", "state", "LXa/v;", "child", "", "proposedUpdate", "<init>", "(LXa/D0;LXa/D0$c;LXa/v;Ljava/lang/Object;)V", "", "cause", "Lza/G;", "x", "(Ljava/lang/Throwable;)V", "e", "LXa/D0;", "f", "LXa/D0$c;", "g", "LXa/v;", "h", "Ljava/lang/Object;", "", "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b extends C0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final D0 parent;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final c state;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final C2078v child;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private final Object proposedUpdate;

        public b(D0 d10, c cVar, C2078v c2078v, Object obj) {
            this.parent = d10;
            this.state = cVar;
            this.child = c2078v;
            this.proposedUpdate = obj;
        }

        @Override // Xa.C0
        public boolean w() {
            return false;
        }

        @Override // Xa.C0
        public void x(Throwable cause) {
            this.parent.F(this.state, this.child, this.proposedUpdate);
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\b0\fj\b\u0012\u0004\u0012\u00020\b`\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR(\u0010$\u001a\u0004\u0018\u00010\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u0017R\u0011\u0010-\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b,\u0010&R\u0011\u0010/\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010&R\u0014\u00100\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010&R\u000b\u00102\u001a\u0002018\u0002X\u0082\u0004R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b038\u0002X\u0082\u0004R\u0013\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001038\u0002X\u0082\u0004¨\u00066"}, d2 = {"LXa/D0$c;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "LXa/u0;", "LXa/I0;", "list", "", "isCompleting", "", "rootCause", "<init>", "(LXa/I0;ZLjava/lang/Throwable;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "()Ljava/util/ArrayList;", "proposedException", "", "m", "(Ljava/lang/Throwable;)Ljava/util/List;", "exception", "Lza/G;", "b", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "a", "LXa/I0;", "c", "()LXa/I0;", "value", "e", "()Ljava/lang/Object;", "o", "(Ljava/lang/Object;)V", "exceptionsHolder", "k", "()Z", "n", "(Z)V", "f", "()Ljava/lang/Throwable;", "p", "l", "isSealed", "j", "isCancelling", "isActive", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleting", "Lkotlinx/atomicfu/AtomicRef;", "_rootCause", "_exceptionsHolder", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c implements InterfaceC2077u0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f13353b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f13354c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f13355d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final I0 list;

        public c(I0 i10, boolean z10, Throwable th) {
            this.list = i10;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        private final ArrayList<Throwable> d() {
            return new ArrayList<>(4);
        }

        private final Object e() {
            return f13355d.get(this);
        }

        private final void o(Object obj) {
            f13355d.set(this, obj);
        }

        @Override // Xa.InterfaceC2077u0
        /* JADX INFO: renamed from: a */
        public boolean getIsActive() {
            return f() == null;
        }

        public final void b(Throwable exception) {
            Throwable thF = f();
            if (thF == null) {
                p(exception);
                return;
            }
            if (exception == thF) {
                return;
            }
            Object objE = e();
            if (objE == null) {
                o(exception);
                return;
            }
            if (objE instanceof Throwable) {
                if (exception == objE) {
                    return;
                }
                ArrayList<Throwable> arrayListD = d();
                arrayListD.add(objE);
                arrayListD.add(exception);
                o(arrayListD);
                return;
            }
            if (objE instanceof ArrayList) {
                ((ArrayList) objE).add(exception);
                return;
            }
            throw new IllegalStateException(("State is " + objE).toString());
        }

        @Override // Xa.InterfaceC2077u0
        /* JADX INFO: renamed from: c, reason: from getter */
        public I0 getList() {
            return this.list;
        }

        public final Throwable f() {
            return (Throwable) f13354c.get(this);
        }

        public final boolean j() {
            return f() != null;
        }

        public final boolean k() {
            return f13353b.get(this) == 1;
        }

        public final boolean l() {
            return e() == E0.f13361e;
        }

        public final List<Throwable> m(Throwable proposedException) {
            ArrayList<Throwable> arrayListD;
            Object objE = e();
            if (objE == null) {
                arrayListD = d();
            } else if (objE instanceof Throwable) {
                ArrayList<Throwable> arrayListD2 = d();
                arrayListD2.add(objE);
                arrayListD = arrayListD2;
            } else {
                if (!(objE instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objE).toString());
                }
                arrayListD = (ArrayList) objE;
            }
            Throwable thF = f();
            if (thF != null) {
                arrayListD.add(0, thF);
            }
            if (proposedException != null && !C4448t.a(proposedException, thF)) {
                arrayListD.add(proposedException);
            }
            o(E0.f13361e);
            return arrayListD;
        }

        public final void n(boolean z10) {
            f13353b.set(this, z10 ? 1 : 0);
        }

        public final void p(Throwable th) {
            f13354c.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + j() + ", completing=" + k() + ", rootCause=" + f() + ", exceptions=" + e() + ", list=" + getList() + ']';
        }
    }

    public D0(boolean z10) {
        this._state$volatile = z10 ? E0.f13363g : E0.f13362f;
    }

    private final boolean A(Throwable cause) {
        if (h0()) {
            return true;
        }
        boolean z10 = cause instanceof CancellationException;
        InterfaceC2076u interfaceC2076uV = V();
        if (interfaceC2076uV == null || interfaceC2076uV == K0.f13370a) {
            return z10;
        }
        return interfaceC2076uV.b(cause) || z10;
    }

    private final String A0(Object state) {
        if (!(state instanceof c)) {
            if (state instanceof InterfaceC2077u0) {
                return ((InterfaceC2077u0) state).getIsActive() ? "Active" : "New";
            }
            return state instanceof C ? "Cancelled" : "Completed";
        }
        c cVar = (c) state;
        if (cVar.j()) {
            return "Cancelling";
        }
        return cVar.k() ? "Completing" : "Active";
    }

    public static /* synthetic */ CancellationException C0(D0 d10, Throwable th, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        return d10.B0(th, str);
    }

    private final void E(InterfaceC2077u0 state, Object update) throws Throwable {
        InterfaceC2076u interfaceC2076uV = V();
        if (interfaceC2076uV != null) {
            interfaceC2076uV.g();
            y0(K0.f13370a);
        }
        C c10 = update instanceof C ? (C) update : null;
        Throwable th = c10 != null ? c10.cause : null;
        if (!(state instanceof C0)) {
            I0 list = state.getList();
            if (list != null) {
                q0(list, th);
                return;
            }
            return;
        }
        try {
            ((C0) state).x(th);
        } catch (Throwable th2) {
            d0(new CompletionHandlerException("Exception in completion handler " + state + " for " + this, th2));
        }
    }

    private final boolean E0(InterfaceC2077u0 state, Object update) throws Throwable {
        if (!androidx.concurrent.futures.b.a(f13346a, this, state, E0.g(update))) {
            return false;
        }
        r0(null);
        s0(update);
        E(state, update);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(c state, C2078v lastChild, Object proposedUpdate) {
        C2078v c2078vO0 = o0(lastChild);
        if (c2078vO0 == null || !K0(state, c2078vO0, proposedUpdate)) {
            state.getList().h(2);
            C2078v c2078vO1 = o0(lastChild);
            if (c2078vO1 == null || !K0(state, c2078vO1, proposedUpdate)) {
                t(J(state, proposedUpdate));
            }
        }
    }

    private final boolean F0(InterfaceC2077u0 state, Throwable rootCause) throws Throwable {
        I0 i0Q = Q(state);
        if (i0Q == null) {
            return false;
        }
        if (!androidx.concurrent.futures.b.a(f13346a, this, state, new c(i0Q, false, rootCause))) {
            return false;
        }
        p0(i0Q, rootCause);
        return true;
    }

    private final Throwable G(Object cause) {
        if (cause == null ? true : cause instanceof Throwable) {
            Throwable th = (Throwable) cause;
            return th == null ? new JobCancellationException(B(), null, this) : th;
        }
        C4448t.d(cause, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((M0) cause).c0();
    }

    private final Object I0(Object state, Object proposedUpdate) {
        if (!(state instanceof InterfaceC2077u0)) {
            return E0.f13357a;
        }
        if ((!(state instanceof C2052h0) && !(state instanceof C0)) || (state instanceof C2078v) || (proposedUpdate instanceof C)) {
            return J0((InterfaceC2077u0) state, proposedUpdate);
        }
        return E0((InterfaceC2077u0) state, proposedUpdate) ? proposedUpdate : E0.f13359c;
    }

    private final Object J(c state, Object proposedUpdate) throws Throwable {
        boolean zJ;
        Throwable thN;
        C c10 = proposedUpdate instanceof C ? (C) proposedUpdate : null;
        Throwable th = c10 != null ? c10.cause : null;
        synchronized (state) {
            zJ = state.j();
            List<Throwable> listM = state.m(th);
            thN = N(state, listM);
            if (thN != null) {
                s(thN, listM);
            }
        }
        if (thN != null && thN != th) {
            proposedUpdate = new C(thN, false, 2, null);
        }
        if (thN != null && (A(thN) || b0(thN))) {
            C4448t.d(proposedUpdate, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((C) proposedUpdate).c();
        }
        if (!zJ) {
            r0(thN);
        }
        s0(proposedUpdate);
        androidx.concurrent.futures.b.a(f13346a, this, state, E0.g(proposedUpdate));
        E(state, proposedUpdate);
        return proposedUpdate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private final Object J0(InterfaceC2077u0 state, Object proposedUpdate) throws Throwable {
        I0 i0Q = Q(state);
        if (i0Q == null) {
            return E0.f13359c;
        }
        c cVar = state instanceof c ? (c) state : null;
        if (cVar == null) {
            cVar = new c(i0Q, false, null);
        }
        p144kotlin.jvm.internal.N n10 = new p144kotlin.jvm.internal.N();
        synchronized (cVar) {
            if (cVar.k()) {
                return E0.f13357a;
            }
            cVar.n(true);
            if (cVar != state && !androidx.concurrent.futures.b.a(f13346a, this, state, cVar)) {
                return E0.f13359c;
            }
            boolean zJ = cVar.j();
            C c10 = proposedUpdate instanceof C ? (C) proposedUpdate : null;
            if (c10 != null) {
                cVar.b(c10.cause);
            }
            ?? F10 = zJ ? 0 : cVar.f();
            n10.f47257a = F10;
            p337za.G g10 = p337za.G.f62060a;
            if (F10 != 0) {
                p0(i0Q, F10);
            }
            C2078v c2078vO0 = o0(i0Q);
            if (c2078vO0 != null && K0(cVar, c2078vO0, proposedUpdate)) {
                return E0.f13358b;
            }
            i0Q.h(2);
            C2078v c2078vO1 = o0(i0Q);
            return (c2078vO1 == null || !K0(cVar, c2078vO1, proposedUpdate)) ? J(cVar, proposedUpdate) : E0.f13358b;
        }
    }

    private final boolean K0(c state, C2078v child, Object proposedUpdate) {
        while (A0.i(child.childJob, false, new b(this, state, child, proposedUpdate)) == K0.f13370a) {
            child = o0(child);
            if (child == null) {
                return false;
            }
        }
        return true;
    }

    private final Throwable M(Object obj) {
        C c10 = obj instanceof C ? (C) obj : null;
        if (c10 != null) {
            return c10.cause;
        }
        return null;
    }

    private final Throwable N(c state, List<? extends Throwable> exceptions) {
        Object next;
        Object obj = null;
        if (exceptions.isEmpty()) {
            if (state.j()) {
                return new JobCancellationException(B(), null, this);
            }
            return null;
        }
        Iterator<T> it = exceptions.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = exceptions.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            for (Object obj2 : exceptions) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    private final I0 Q(InterfaceC2077u0 state) {
        I0 list = state.getList();
        if (list != null) {
            return list;
        }
        if (state instanceof C2052h0) {
            return new I0();
        }
        if (state instanceof C0) {
            w0((C0) state);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + state).toString());
    }

    private final boolean i0() {
        Object objY;
        do {
            objY = Y();
            if (!(objY instanceof InterfaceC2077u0)) {
                return false;
            }
        } while (z0(objY) < 0);
        return true;
    }

    private final Object j0(Ca.e<? super p337za.G> eVar) {
        C2067p c2067p = new C2067p(Da.b.c(eVar), 1);
        c2067p.G();
        r.a(c2067p, B0.j(this, false, new O0(c2067p), 1, null));
        Object objA = c2067p.A();
        if (objA == Da.b.f()) {
            p144kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objA == Da.b.f() ? objA : p337za.G.f62060a;
    }

    private final Object k0(Object cause) throws Throwable {
        Throwable thG = null;
        while (true) {
            Object objY = Y();
            if (objY instanceof c) {
                synchronized (objY) {
                    if (((c) objY).l()) {
                        return E0.f13360d;
                    }
                    boolean zJ = ((c) objY).j();
                    if (cause != null || !zJ) {
                        if (thG == null) {
                            thG = G(cause);
                        }
                        ((c) objY).b(thG);
                    }
                    Throwable thF = zJ ? null : ((c) objY).f();
                    if (thF != null) {
                        p0(((c) objY).getList(), thF);
                    }
                    return E0.f13357a;
                }
            }
            if (!(objY instanceof InterfaceC2077u0)) {
                return E0.f13360d;
            }
            if (thG == null) {
                thG = G(cause);
            }
            InterfaceC2077u0 interfaceC2077u0 = (InterfaceC2077u0) objY;
            if (!interfaceC2077u0.getIsActive()) {
                Object objI0 = I0(objY, new C(thG, false, 2, null));
                if (objI0 == E0.f13357a) {
                    throw new IllegalStateException(("Cannot happen in " + objY).toString());
                }
                if (objI0 != E0.f13359c) {
                    return objI0;
                }
            } else if (F0(interfaceC2077u0, thG)) {
                return E0.f13357a;
            }
        }
    }

    private final C2078v o0(p039cb.n nVar) {
        while (nVar.r()) {
            nVar = nVar.n();
        }
        while (true) {
            nVar = nVar.m();
            if (!nVar.r()) {
                if (nVar instanceof C2078v) {
                    return (C2078v) nVar;
                }
                if (nVar instanceof I0) {
                    return null;
                }
            }
        }
    }

    private final void p0(I0 list, Throwable cause) throws Throwable {
        r0(cause);
        list.h(4);
        Object objL = list.l();
        C4448t.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (p039cb.n nVarM = (p039cb.n) objL; !C4448t.a(nVarM, list); nVarM = nVarM.m()) {
            if ((nVarM instanceof C0) && ((C0) nVarM).w()) {
                try {
                    ((C0) nVarM).x(cause);
                } catch (Throwable th) {
                    if (completionHandlerException != null) {
                        C5826e.a(completionHandlerException, th);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + nVarM + " for " + this, th);
                        p337za.G g10 = p337za.G.f62060a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            d0(completionHandlerException);
        }
        A(cause);
    }

    private final void q0(I0 i10, Throwable th) throws Throwable {
        i10.h(1);
        Object objL = i10.l();
        C4448t.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (p039cb.n nVarM = (p039cb.n) objL; !C4448t.a(nVarM, i10); nVarM = nVarM.m()) {
            if (nVarM instanceof C0) {
                try {
                    ((C0) nVarM).x(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        C5826e.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + nVarM + " for " + this, th2);
                        p337za.G g10 = p337za.G.f62060a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            d0(completionHandlerException);
        }
    }

    private final void s(Throwable rootCause, List<? extends Throwable> exceptions) {
        if (exceptions.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(exceptions.size()));
        for (Throwable th : exceptions) {
            if (th != rootCause && th != rootCause && !(th instanceof CancellationException) && setNewSetFromMap.add(th)) {
                C5826e.a(rootCause, th);
            }
        }
    }

    private final Object v(Ca.e<Object> eVar) {
        a aVar = new a(Da.b.c(eVar), this);
        aVar.G();
        r.a(aVar, B0.j(this, false, new N0(aVar), 1, null));
        Object objA = aVar.A();
        if (objA == Da.b.f()) {
            p144kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objA;
    }

    private final void v0(C2052h0 state) {
        I0 i10 = new I0();
        Object c2075t0 = i10;
        if (!state.getIsActive()) {
            c2075t0 = new C2075t0(i10);
        }
        androidx.concurrent.futures.b.a(f13346a, this, state, c2075t0);
    }

    private final void w0(C0 state) {
        state.f(new I0());
        androidx.concurrent.futures.b.a(f13346a, this, state, state.m());
    }

    private final Object z(Object cause) {
        Object objI0;
        do {
            Object objY = Y();
            if (!(objY instanceof InterfaceC2077u0) || ((objY instanceof c) && ((c) objY).k())) {
                return E0.f13357a;
            }
            objI0 = I0(objY, new C(G(cause), false, 2, null));
        } while (objI0 == E0.f13359c);
        return objI0;
    }

    private final int z0(Object state) {
        if (state instanceof C2052h0) {
            if (((C2052h0) state).getIsActive()) {
                return 0;
            }
            if (!androidx.concurrent.futures.b.a(f13346a, this, state, E0.f13363g)) {
                return -1;
            }
            u0();
            return 1;
        }
        if (!(state instanceof C2075t0)) {
            return 0;
        }
        if (!androidx.concurrent.futures.b.a(f13346a, this, state, ((C2075t0) state).getList())) {
            return -1;
        }
        u0();
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String B() {
        return "Job was cancelled";
    }

    protected final CancellationException B0(Throwable th, String str) {
        CancellationException jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = B();
            }
            jobCancellationException = new JobCancellationException(str, th, this);
        }
        return jobCancellationException;
    }

    public boolean C(Throwable cause) {
        if (cause instanceof CancellationException) {
            return true;
        }
        return x(cause) && getHandlesException();
    }

    @Override // Xa.InterfaceC2085y0
    public final CancellationException D() {
        Object objY = Y();
        if (!(objY instanceof c)) {
            if (objY instanceof InterfaceC2077u0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objY instanceof C) {
                return C0(this, ((C) objY).cause, null, 1, null);
            }
            return new JobCancellationException(P.a(this) + " has completed normally", null, this);
        }
        Throwable thF = ((c) objY).f();
        if (thF != null) {
            CancellationException cancellationExceptionB0 = B0(thF, P.a(this) + " is cancelling");
            if (cancellationExceptionB0 != null) {
                return cancellationExceptionB0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    public final String D0() {
        return n0() + '{' + A0(Y()) + '}';
    }

    @Override // Xa.InterfaceC2085y0
    public final Object H0(Ca.e<? super p337za.G> eVar) {
        if (i0()) {
            Object objJ0 = j0(eVar);
            return objJ0 == Da.b.f() ? objJ0 : p337za.G.f62060a;
        }
        A0.g(eVar.getContext());
        return p337za.G.f62060a;
    }

    @Override // Xa.InterfaceC2085y0
    public final InterfaceC2046e0 K(Ka.l<? super Throwable, p337za.G> handler) {
        return f0(true, new C2083x0(handler));
    }

    public final Object L() throws Throwable {
        Object objY = Y();
        if (objY instanceof InterfaceC2077u0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objY instanceof C) {
            throw ((C) objY).cause;
        }
        return E0.h(objY);
    }

    @Override // Xa.InterfaceC2080w
    public final void N0(M0 parentJob) throws Throwable {
        x(parentJob);
    }

    /* JADX INFO: renamed from: O */
    public boolean getHandlesException() {
        return true;
    }

    public boolean P() {
        return false;
    }

    public InterfaceC2085y0 T() {
        InterfaceC2076u interfaceC2076uV = V();
        if (interfaceC2076uV != null) {
            return interfaceC2076uV.getParent();
        }
        return null;
    }

    @Override // Xa.InterfaceC2085y0
    public final InterfaceC2076u U(InterfaceC2080w child) {
        C2078v c2078v = new C2078v(child);
        c2078v.y(this);
        while (true) {
            Object objY = Y();
            if (objY instanceof C2052h0) {
                C2052h0 c2052h0 = (C2052h0) objY;
                if (!c2052h0.getIsActive()) {
                    v0(c2052h0);
                } else if (androidx.concurrent.futures.b.a(f13346a, this, objY, c2078v)) {
                    return c2078v;
                }
            } else {
                Throwable thF = null;
                if (!(objY instanceof InterfaceC2077u0)) {
                    Object objY2 = Y();
                    C c10 = objY2 instanceof C ? (C) objY2 : null;
                    c2078v.x(c10 != null ? c10.cause : null);
                    return K0.f13370a;
                }
                I0 list = ((InterfaceC2077u0) objY).getList();
                if (list != null) {
                    if (!list.d(c2078v, 7)) {
                        boolean zD = list.d(c2078v, 3);
                        Object objY3 = Y();
                        if (objY3 instanceof c) {
                            thF = ((c) objY3).f();
                        } else {
                            C c11 = objY3 instanceof C ? (C) objY3 : null;
                            if (c11 != null) {
                                thF = c11.cause;
                            }
                        }
                        c2078v.x(thF);
                        if (!zD) {
                            return K0.f13370a;
                        }
                    }
                    return c2078v;
                }
                C4448t.d(objY, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                w0((C0) objY);
            }
        }
    }

    public final InterfaceC2076u V() {
        return (InterfaceC2076u) f13347b.get(this);
    }

    public final Object Y() {
        return f13346a.get(this);
    }

    @Override // Xa.InterfaceC2085y0
    public boolean a() {
        Object objY = Y();
        return (objY instanceof InterfaceC2077u0) && ((InterfaceC2077u0) objY).getIsActive();
    }

    protected boolean b0(Throwable exception) {
        return false;
    }

    @Override // Xa.InterfaceC2085y0
    public void c(CancellationException cause) throws Throwable {
        if (cause == null) {
            cause = new JobCancellationException(B(), null, this);
        }
        y(cause);
    }

    @Override // Xa.M0
    public CancellationException c0() {
        Throwable thF;
        Object objY = Y();
        if (objY instanceof c) {
            thF = ((c) objY).f();
        } else if (objY instanceof C) {
            thF = ((C) objY).cause;
        } else {
            if (objY instanceof InterfaceC2077u0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objY).toString());
            }
            thF = null;
        }
        CancellationException cancellationException = thF instanceof CancellationException ? (CancellationException) thF : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new JobCancellationException("Parent job is " + A0(objY), thF, this);
    }

    protected final void e0(InterfaceC2085y0 parent) {
        if (parent == null) {
            y0(K0.f13370a);
            return;
        }
        parent.start();
        InterfaceC2076u interfaceC2076uU = parent.U(this);
        y0(interfaceC2076uU);
        if (h()) {
            interfaceC2076uU.g();
            y0(K0.f13370a);
        }
    }

    public final InterfaceC2046e0 f0(boolean invokeImmediately, C0 node) {
        boolean z10;
        boolean zD;
        node.y(this);
        while (true) {
            Object objY = Y();
            z10 = true;
            if (!(objY instanceof C2052h0)) {
                if (!(objY instanceof InterfaceC2077u0)) {
                    z10 = false;
                    break;
                }
                InterfaceC2077u0 interfaceC2077u0 = (InterfaceC2077u0) objY;
                I0 list = interfaceC2077u0.getList();
                if (list == null) {
                    C4448t.d(objY, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    w0((C0) objY);
                } else {
                    if (node.w()) {
                        c cVar = interfaceC2077u0 instanceof c ? (c) interfaceC2077u0 : null;
                        Throwable thF = cVar != null ? cVar.f() : null;
                        if (thF != null) {
                            if (invokeImmediately) {
                                node.x(thF);
                            }
                            return K0.f13370a;
                        }
                        zD = list.d(node, 5);
                    } else {
                        zD = list.d(node, 1);
                    }
                    if (zD) {
                        break;
                    }
                }
            } else {
                C2052h0 c2052h0 = (C2052h0) objY;
                if (!c2052h0.getIsActive()) {
                    v0(c2052h0);
                } else if (androidx.concurrent.futures.b.a(f13346a, this, objY, node)) {
                    break;
                }
            }
        }
        if (z10) {
            return node;
        }
        if (invokeImmediately) {
            Object objY2 = Y();
            C c10 = objY2 instanceof C ? (C) objY2 : null;
            node.x(c10 != null ? c10.cause : null);
        }
        return K0.f13370a;
    }

    @Override // Ca.i
    public <R> R fold(R r10, Ka.p<? super R, ? super Ca.i.b, ? extends R> pVar) {
        return (R) InterfaceC2085y0.a.b(this, r10, pVar);
    }

    public final boolean g0() {
        Object objY = Y();
        if (objY instanceof C) {
            return true;
        }
        return (objY instanceof c) && ((c) objY).j();
    }

    @Override // Ca.i.b, Ca.i
    public <E extends Ca.i.b> E get(Ca.i.c<E> cVar) {
        return (E) InterfaceC2085y0.a.c(this, cVar);
    }

    @Override // Ca.i.b
    public final Ca.i.c<?> getKey() {
        return InterfaceC2085y0.INSTANCE;
    }

    @Override // Xa.InterfaceC2085y0
    public final boolean h() {
        return !(Y() instanceof InterfaceC2077u0);
    }

    protected boolean h0() {
        return false;
    }

    public final boolean l0(Object proposedUpdate) {
        Object objI0;
        do {
            objI0 = I0(Y(), proposedUpdate);
            if (objI0 == E0.f13357a) {
                return false;
            }
            if (objI0 == E0.f13358b) {
                return true;
            }
        } while (objI0 == E0.f13359c);
        t(objI0);
        return true;
    }

    public final Object m0(Object proposedUpdate) {
        Object objI0;
        do {
            objI0 = I0(Y(), proposedUpdate);
            if (objI0 == E0.f13357a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + proposedUpdate, M(proposedUpdate));
            }
        } while (objI0 == E0.f13359c);
        return objI0;
    }

    @Override // Ca.i
    public Ca.i minusKey(Ca.i.c<?> cVar) {
        return InterfaceC2085y0.a.d(this, cVar);
    }

    public String n0() {
        return P.a(this);
    }

    @Override // Ca.i
    public Ca.i plus(Ca.i iVar) {
        return InterfaceC2085y0.a.e(this, iVar);
    }

    @Override // Xa.InterfaceC2085y0
    public final boolean start() {
        int iZ0;
        do {
            iZ0 = z0(Y());
            if (iZ0 == 0) {
                return false;
            }
        } while (iZ0 != 1);
        return true;
    }

    @Override // Xa.InterfaceC2085y0
    public final InterfaceC2046e0 t0(boolean onCancelling, boolean invokeImmediately, Ka.l<? super Throwable, p337za.G> handler) {
        return f0(invokeImmediately, onCancelling ? new C2081w0(handler) : new C2083x0(handler));
    }

    public String toString() {
        return D0() + '@' + P.b(this);
    }

    protected final Object u(Ca.e<Object> eVar) throws Throwable {
        Object objY;
        do {
            objY = Y();
            if (!(objY instanceof InterfaceC2077u0)) {
                if (objY instanceof C) {
                    throw ((C) objY).cause;
                }
                return E0.h(objY);
            }
        } while (z0(objY) < 0);
        return v(eVar);
    }

    public final boolean w(Throwable cause) {
        return x(cause);
    }

    public final boolean x(Object cause) throws Throwable {
        Object objK0 = E0.f13357a;
        if (P() && (objK0 = z(cause)) == E0.f13358b) {
            return true;
        }
        if (objK0 == E0.f13357a) {
            objK0 = k0(cause);
        }
        if (objK0 == E0.f13357a || objK0 == E0.f13358b) {
            return true;
        }
        if (objK0 == E0.f13360d) {
            return false;
        }
        t(objK0);
        return true;
    }

    public final void x0(C0 node) {
        Object objY;
        do {
            objY = Y();
            if (!(objY instanceof C0)) {
                if (!(objY instanceof InterfaceC2077u0) || ((InterfaceC2077u0) objY).getList() == null) {
                    return;
                }
                node.s();
                return;
            }
            if (objY != node) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f13346a, this, objY, E0.f13363g));
    }

    public void y(Throwable cause) throws Throwable {
        x(cause);
    }

    public final void y0(InterfaceC2076u interfaceC2076u) {
        f13347b.set(this, interfaceC2076u);
    }

    protected void u0() {
    }

    public void d0(Throwable exception) throws Throwable {
        throw exception;
    }

    protected void r0(Throwable cause) {
    }

    protected void s0(Object state) {
    }

    protected void t(Object state) {
    }
}
