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
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.C1965e;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0005i¦\u0001\u0097\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u0014*\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010!J\u0019\u0010&\u001a\u00020%2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b4\u00105J\u001b\u00106\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b6\u00103J\u0019\u00107\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\u0017H\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b9\u0010:J%\u0010;\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b;\u0010<J#\u0010=\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b=\u0010>J*\u0010A\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010@\u001a\u00020?2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082\u0010¢\u0006\u0004\bA\u0010BJ)\u0010D\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010C\u001a\u00020?2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u0004\u0018\u00010?*\u00020FH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020I2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bJ\u0010KJ\u0012\u0010L\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\bL\u00101J\u0019\u0010N\u001a\u00020\u00142\b\u0010M\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\u0004¢\u0006\u0004\bP\u0010/J\u000f\u0010Q\u001a\u00020\u0014H\u0014¢\u0006\u0004\bQ\u0010RJ\u0011\u0010U\u001a\u00060Sj\u0002`T¢\u0006\u0004\bU\u0010VJ#\u0010X\u001a\u00060Sj\u0002`T*\u00020\u000f2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010IH\u0004¢\u0006\u0004\bX\u0010YJ'\u0010^\u001a\u00020]2\u0018\u0010\\\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140Zj\u0002`[¢\u0006\u0004\b^\u0010_J7\u0010b\u001a\u00020]2\u0006\u0010`\u001a\u00020\u00042\u0006\u0010a\u001a\u00020\u00042\u0018\u0010\\\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00140Zj\u0002`[¢\u0006\u0004\bb\u0010cJ\u001f\u0010e\u001a\u00020]2\u0006\u0010a\u001a\u00020\u00042\u0006\u0010d\u001a\u00020+H\u0000¢\u0006\u0004\be\u0010fJ\u0010\u0010g\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bg\u00101J\u0017\u0010h\u001a\u00020\u00142\u0006\u0010d\u001a\u00020+H\u0000¢\u0006\u0004\bh\u0010-J\u001f\u0010i\u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0018\u00010Sj\u0004\u0018\u0001`TH\u0016¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020IH\u0014¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bm\u0010nJ\u0015\u0010p\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u0003¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\br\u0010#J\u0017\u0010s\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bs\u0010#J\u0019\u0010t\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bt\u0010uJ\u0013\u0010v\u001a\u00060Sj\u0002`TH\u0016¢\u0006\u0004\bv\u0010VJ\u0019\u0010w\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bw\u0010uJ\u001b\u0010x\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bx\u00103J\u0015\u0010z\u001a\u00020y2\u0006\u0010@\u001a\u00020\u0002¢\u0006\u0004\bz\u0010{J\u0017\u0010}\u001a\u00020\u00142\u0006\u0010|\u001a\u00020\u000fH\u0010¢\u0006\u0004\b}\u0010nJ\u0019\u0010~\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b~\u0010nJ\u0017\u0010\u007f\u001a\u00020\u00042\u0006\u0010|\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u007f\u0010#J\u001c\u0010\u0080\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0082\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0082\u0001\u0010\u0081\u0001J\u0011\u0010\u0083\u0001\u001a\u00020IH\u0016¢\u0006\u0005\b\u0083\u0001\u0010lJ\u0011\u0010\u0084\u0001\u001a\u00020IH\u0007¢\u0006\u0005\b\u0084\u0001\u0010lJ\u0011\u0010\u0085\u0001\u001a\u00020IH\u0010¢\u0006\u0005\b\u0085\u0001\u0010lJ\u0014\u0010\u0086\u0001\u001a\u0004\u0018\u00010\nH\u0084@¢\u0006\u0005\b\u0086\u0001\u00101R\u001e\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u00105R\u0019\u0010\u008c\u0001\u001a\u0007\u0012\u0002\b\u00030\u0089\u00018F¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R.\u0010\u0092\u0001\u001a\u0004\u0018\u00010y2\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010y8@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010M\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0016\u0010\u0098\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010/R\u0013\u0010\u009a\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u0010/R\u0013\u0010\u009c\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010/R\u0016\u0010\u009e\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010/R\u0016\u0010 \u0001\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010/R\u0016\u0010¢\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010/R\u0015\u0010¤\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\n0£\u00018\u0002X\u0082\u0004R\u0015\u0010¥\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010y0£\u00018\u0002X\u0082\u0004¨\u0006§\u0001"}, d2 = {"LXa/B0;", "LXa/w0;", "LXa/u;", "LXa/K0;", "", "active", "<init>", "(Z)V", "LXa/B0$c;", "state", "", "proposedUpdate", "H", "(LXa/B0$c;Ljava/lang/Object;)Ljava/lang/Object;", "", "", "exceptions", "J", "(LXa/B0$c;Ljava/util/List;)Ljava/lang/Throwable;", "rootCause", "Lza/G;", "r", "(Ljava/lang/Throwable;Ljava/util/List;)V", "LXa/s0;", "update", "B0", "(LXa/s0;Ljava/lang/Object;)Z", "C", "(LXa/s0;Ljava/lang/Object;)V", "LXa/G0;", "list", "cause", "m0", "(LXa/G0;Ljava/lang/Throwable;)V", "z", "(Ljava/lang/Throwable;)Z", "n0", "", "w0", "(Ljava/lang/Object;)I", "LXa/f0;", "s0", "(LXa/f0;)V", "LXa/A0;", "t0", "(LXa/A0;)V", "f0", "()Z", "g0", "(LCa/e;)Ljava/lang/Object;", "y", "(Ljava/lang/Object;)Ljava/lang/Object;", "F", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "h0", "M", "(LXa/s0;)LXa/G0;", "C0", "(LXa/s0;Ljava/lang/Throwable;)Z", "D0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "G0", "(LXa/s0;Ljava/lang/Object;)Ljava/lang/Object;", "LXa/t;", "child", "H0", "(LXa/B0$c;LXa/t;Ljava/lang/Object;)Z", "lastChild", "D", "(LXa/B0$c;LXa/t;Ljava/lang/Object;)V", "Lcb/n;", "l0", "(Lcb/n;)LXa/t;", "", "x0", "(Ljava/lang/Object;)Ljava/lang/String;", "u", "parent", "a0", "(LXa/w0;)V", "start", "r0", "()V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "h", "()Ljava/util/concurrent/CancellationException;", "message", "y0", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/Function1;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "LXa/c0;", "G", "(LKa/l;)LXa/c0;", "onCancelling", "invokeImmediately", "q0", "(ZZLKa/l;)LXa/c0;", "node", "c0", "(ZLXa/A0;)LXa/c0;", "F0", "u0", "c", "(Ljava/util/concurrent/CancellationException;)V", "A", "()Ljava/lang/String;", "x", "(Ljava/lang/Throwable;)V", "parentJob", "N0", "(LXa/K0;)V", "B", "v", "w", "(Ljava/lang/Object;)Z", "Z", "i0", "j0", "LXa/s;", "R", "(LXa/u;)LXa/s;", "exception", "Y", "o0", "X", "p0", "(Ljava/lang/Object;)V", "s", "toString", "A0", "k0", "t", "I", "exceptionOrNull", "LCa/i$c;", "getKey", "()LCa/i$c;", "key", "value", "Q", "()LXa/s;", "v0", "(LXa/s;)V", "parentHandle", "N", "()LXa/w0;", "S", "()Ljava/lang/Object;", "a", "isActive", "b0", "isCompleted", "d0", "isCancelled", "L", "onCancelComplete", "e0", "isScopedCoroutine", "K", "handlesException", "Lkotlinx/atomicfu/AtomicRef;", "_state", "_parentHandle", "b", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class B0 implements InterfaceC0568w0, InterfaceC0563u, K0 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(B0.class, Object.class, "_state$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(B0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LXa/B0$a;", "T", "LXa/n;", "LCa/e;", "delegate", "LXa/B0;", "job", "<init>", "(LCa/e;LXa/B0;)V", "LXa/w0;", "parent", "", "w", "(LXa/w0;)Ljava/lang/Throwable;", "", "L", "()Ljava/lang/String;", "i", "LXa/B0;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private static final class a<T> extends C0550n<T> {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private final B0 job;

        public a(Ca.e<? super T> eVar, B0 b0) {
            super(eVar, 1);
            this.job = b0;
        }

        @Override // Xa.C0550n
        protected String L() {
            return "AwaitContinuation";
        }

        @Override // Xa.C0550n
        public Throwable w(InterfaceC0568w0 parent) {
            Throwable thF;
            Object objS = this.job.S();
            if (!(objS instanceof c) || (thF = ((c) objS).f()) == null) {
                return objS instanceof A ? ((A) objS).cause : parent.h();
            }
            return thF;
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"LXa/B0$b;", "LXa/A0;", "LXa/B0;", "parent", "LXa/B0$c;", "state", "LXa/t;", "child", "", "proposedUpdate", "<init>", "(LXa/B0;LXa/B0$c;LXa/t;Ljava/lang/Object;)V", "", "cause", "Lza/G;", "x", "(Ljava/lang/Throwable;)V", "e", "LXa/B0;", "f", "LXa/B0$c;", "g", "LXa/t;", "h", "Ljava/lang/Object;", "", "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private static final class b extends A0 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final B0 parent;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final c state;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final C0561t child;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final Object proposedUpdate;

        public b(B0 b0, c cVar, C0561t c0561t, Object obj) {
            this.parent = b0;
            this.state = cVar;
            this.child = c0561t;
            this.proposedUpdate = obj;
        }

        @Override // Xa.A0
        public boolean w() {
            return false;
        }

        @Override // Xa.A0
        public void x(Throwable cause) {
            this.parent.D(this.state, this.child, this.proposedUpdate);
        }
    }

    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\b0\fj\b\u0012\u0004\u0012\u00020\b`\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR(\u0010$\u001a\u0004\u0018\u00010\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u0017R\u0011\u0010-\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b,\u0010&R\u0011\u0010/\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010&R\u0014\u00100\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010&R\u000b\u00102\u001a\u0002018\u0002X\u0082\u0004R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b038\u0002X\u0082\u0004R\u0013\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001038\u0002X\u0082\u0004¨\u00066"}, d2 = {"LXa/B0$c;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "LXa/s0;", "LXa/G0;", "list", "", "isCompleting", "", "rootCause", "<init>", "(LXa/G0;ZLjava/lang/Throwable;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "()Ljava/util/ArrayList;", "proposedException", "", "m", "(Ljava/lang/Throwable;)Ljava/util/List;", "exception", "Lza/G;", "b", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "a", "LXa/G0;", "c", "()LXa/G0;", "value", "e", "()Ljava/lang/Object;", "o", "(Ljava/lang/Object;)V", "exceptionsHolder", "k", "()Z", "n", "(Z)V", "f", "()Ljava/lang/Throwable;", "p", "l", "isSealed", "j", "isCancelling", "isActive", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleting", "Lkotlinx/atomicfu/AtomicRef;", "_rootCause", "_exceptionsHolder", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private static final class c implements InterfaceC0560s0 {
        private static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");
        private static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");
        private static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final G0 list;

        public c(G0 g0, boolean z, Throwable th) {
            this.list = g0;
            this._isCompleting$volatile = z ? 1 : 0;
            this._rootCause$volatile = th;
        }

        private final ArrayList<Throwable> d() {
            return new ArrayList<>(4);
        }

        private final Object e() {
            return d.get(this);
        }

        private final void o(Object obj) {
            d.set(this, obj);
        }

        @Override // Xa.InterfaceC0560s0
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

        @Override // Xa.InterfaceC0560s0
        /* JADX INFO: renamed from: c, reason: from getter */
        public G0 getList() {
            return this.list;
        }

        public final Throwable f() {
            return (Throwable) c.get(this);
        }

        public final boolean j() {
            return f() != null;
        }

        public final boolean k() {
            return b.get(this) == 1;
        }

        public final boolean l() {
            return e() == C0.e;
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
            if (proposedException != null && !C1346t.a(proposedException, thF)) {
                arrayListD.add(proposedException);
            }
            o(C0.e);
            return arrayListD;
        }

        public final void n(boolean z) {
            b.set(this, z ? 1 : 0);
        }

        public final void p(Throwable th) {
            c.set(this, th);
        }

        public String toString() {
            return "Finishing[cancelling=" + j() + ", completing=" + k() + ", rootCause=" + f() + ", exceptions=" + e() + ", list=" + getList() + ']';
        }
    }

    public B0(boolean z) {
        this._state$volatile = z ? C0.g : C0.f;
    }

    private final boolean B0(InterfaceC0560s0 state, Object update) throws Throwable {
        if (!androidx.concurrent.futures.b.a(a, this, state, C0.g(update))) {
            return false;
        }
        o0(null);
        p0(update);
        C(state, update);
        return true;
    }

    private final void C(InterfaceC0560s0 state, Object update) throws Throwable {
        InterfaceC0559s interfaceC0559sQ = Q();
        if (interfaceC0559sQ != null) {
            interfaceC0559sQ.g();
            v0(I0.a);
        }
        A a2 = update instanceof A ? (A) update : null;
        Throwable th = a2 != null ? a2.cause : null;
        if (!(state instanceof A0)) {
            G0 list = state.getList();
            if (list != null) {
                n0(list, th);
                return;
            }
            return;
        }
        try {
            ((A0) state).x(th);
        } catch (Throwable th2) {
            Y(new CompletionHandlerException("Exception in completion handler " + state + " for " + this, th2));
        }
    }

    private final boolean C0(InterfaceC0560s0 state, Throwable rootCause) throws Throwable {
        G0 g0M = M(state);
        if (g0M == null) {
            return false;
        }
        if (!androidx.concurrent.futures.b.a(a, this, state, new c(g0M, false, rootCause))) {
            return false;
        }
        m0(g0M, rootCause);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(c state, C0561t lastChild, Object proposedUpdate) {
        C0561t c0561tL0 = l0(lastChild);
        if (c0561tL0 == null || !H0(state, c0561tL0, proposedUpdate)) {
            state.getList().h(2);
            C0561t c0561tL1 = l0(lastChild);
            if (c0561tL1 == null || !H0(state, c0561tL1, proposedUpdate)) {
                s(H(state, proposedUpdate));
            }
        }
    }

    private final Object D0(Object state, Object proposedUpdate) {
        if (!(state instanceof InterfaceC0560s0)) {
            return C0.a;
        }
        if ((!(state instanceof C0535f0) && !(state instanceof A0)) || (state instanceof C0561t) || (proposedUpdate instanceof A)) {
            return G0((InterfaceC0560s0) state, proposedUpdate);
        }
        return B0((InterfaceC0560s0) state, proposedUpdate) ? proposedUpdate : C0.c;
    }

    private final Throwable F(Object cause) {
        if (cause == null ? true : cause instanceof Throwable) {
            Throwable th = (Throwable) cause;
            return th == null ? new JobCancellationException(A(), null, this) : th;
        }
        C1346t.d(cause, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((K0) cause).Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private final Object G0(InterfaceC0560s0 state, Object proposedUpdate) throws Throwable {
        G0 g0M = M(state);
        if (g0M == null) {
            return C0.c;
        }
        c cVar = state instanceof c ? (c) state : null;
        if (cVar == null) {
            cVar = new c(g0M, false, null);
        }
        p032kotlin.jvm.internal.N n = new p032kotlin.jvm.internal.N();
        synchronized (cVar) {
            if (cVar.k()) {
                return C0.a;
            }
            cVar.n(true);
            if (cVar != state && !androidx.concurrent.futures.b.a(a, this, state, cVar)) {
                return C0.c;
            }
            boolean zJ = cVar.j();
            A a2 = proposedUpdate instanceof A ? (A) proposedUpdate : null;
            if (a2 != null) {
                cVar.b(a2.cause);
            }
            ?? F = zJ ? 0 : cVar.f();
            n.a = F;
            p079za.G g = p079za.G.a;
            if (F != 0) {
                m0(g0M, F);
            }
            C0561t c0561tL0 = l0(g0M);
            if (c0561tL0 != null && H0(cVar, c0561tL0, proposedUpdate)) {
                return C0.b;
            }
            g0M.h(2);
            C0561t c0561tL1 = l0(g0M);
            return (c0561tL1 == null || !H0(cVar, c0561tL1, proposedUpdate)) ? H(cVar, proposedUpdate) : C0.b;
        }
    }

    private final Object H(c state, Object proposedUpdate) throws Throwable {
        boolean zJ;
        Throwable thJ;
        A a2 = proposedUpdate instanceof A ? (A) proposedUpdate : null;
        Throwable th = a2 != null ? a2.cause : null;
        synchronized (state) {
            zJ = state.j();
            List<Throwable> listM = state.m(th);
            thJ = J(state, listM);
            if (thJ != null) {
                r(thJ, listM);
            }
        }
        if (thJ != null && thJ != th) {
            proposedUpdate = new A(thJ, false, 2, null);
        }
        if (thJ != null && (z(thJ) || X(thJ))) {
            C1346t.d(proposedUpdate, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((A) proposedUpdate).c();
        }
        if (!zJ) {
            o0(thJ);
        }
        p0(proposedUpdate);
        androidx.concurrent.futures.b.a(a, this, state, C0.g(proposedUpdate));
        C(state, proposedUpdate);
        return proposedUpdate;
    }

    private final boolean H0(c state, C0561t child, Object proposedUpdate) {
        while (C0572y0.i(child.childJob, false, new b(this, state, child, proposedUpdate)) == I0.a) {
            child = l0(child);
            if (child == null) {
                return false;
            }
        }
        return true;
    }

    private final Throwable I(Object obj) {
        A a2 = obj instanceof A ? (A) obj : null;
        if (a2 != null) {
            return a2.cause;
        }
        return null;
    }

    private final Throwable J(c state, List<? extends Throwable> exceptions) {
        Object next;
        Object obj = null;
        if (exceptions.isEmpty()) {
            if (state.j()) {
                return new JobCancellationException(A(), null, this);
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

    private final G0 M(InterfaceC0560s0 state) {
        G0 list = state.getList();
        if (list != null) {
            return list;
        }
        if (state instanceof C0535f0) {
            return new G0();
        }
        if (state instanceof A0) {
            t0((A0) state);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + state).toString());
    }

    private final boolean f0() {
        Object objS;
        do {
            objS = S();
            if (!(objS instanceof InterfaceC0560s0)) {
                return false;
            }
        } while (w0(objS) < 0);
        return true;
    }

    private final Object g0(Ca.e<? super p079za.G> eVar) {
        C0550n c0550n = new C0550n(Da.b.c(eVar), 1);
        c0550n.E();
        C0554p.a(c0550n, C0574z0.j(this, false, new M0(c0550n), 1, null));
        Object objY = c0550n.y();
        if (objY == Da.b.f()) {
            p032kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objY == Da.b.f() ? objY : p079za.G.a;
    }

    private final Object h0(Object cause) throws Throwable {
        Throwable thF = null;
        while (true) {
            Object objS = S();
            if (objS instanceof c) {
                synchronized (objS) {
                    if (((c) objS).l()) {
                        return C0.d;
                    }
                    boolean zJ = ((c) objS).j();
                    if (cause != null || !zJ) {
                        if (thF == null) {
                            thF = F(cause);
                        }
                        ((c) objS).b(thF);
                    }
                    Throwable thF2 = zJ ? null : ((c) objS).f();
                    if (thF2 != null) {
                        m0(((c) objS).getList(), thF2);
                    }
                    return C0.a;
                }
            }
            if (!(objS instanceof InterfaceC0560s0)) {
                return C0.d;
            }
            if (thF == null) {
                thF = F(cause);
            }
            InterfaceC0560s0 interfaceC0560s0 = (InterfaceC0560s0) objS;
            if (!interfaceC0560s0.getIsActive()) {
                Object objD0 = D0(objS, new A(thF, false, 2, null));
                if (objD0 == C0.a) {
                    throw new IllegalStateException(("Cannot happen in " + objS).toString());
                }
                if (objD0 != C0.c) {
                    return objD0;
                }
            } else if (C0(interfaceC0560s0, thF)) {
                return C0.a;
            }
        }
    }

    private final C0561t l0(p007cb.n nVar) {
        while (nVar.r()) {
            nVar = nVar.n();
        }
        while (true) {
            nVar = nVar.m();
            if (!nVar.r()) {
                if (nVar instanceof C0561t) {
                    return (C0561t) nVar;
                }
                if (nVar instanceof G0) {
                    return null;
                }
            }
        }
    }

    private final void m0(G0 list, Throwable cause) throws Throwable {
        o0(cause);
        list.h(4);
        Object objL = list.l();
        C1346t.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (p007cb.n nVarM = (p007cb.n) objL; !C1346t.a(nVarM, list); nVarM = nVarM.m()) {
            if ((nVarM instanceof A0) && ((A0) nVarM).w()) {
                try {
                    ((A0) nVarM).x(cause);
                } catch (Throwable th) {
                    if (completionHandlerException != null) {
                        C1965e.a(completionHandlerException, th);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + nVarM + " for " + this, th);
                        p079za.G g = p079za.G.a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            Y(completionHandlerException);
        }
        z(cause);
    }

    private final void n0(G0 g0, Throwable th) throws Throwable {
        g0.h(1);
        Object objL = g0.l();
        C1346t.d(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (p007cb.n nVarM = (p007cb.n) objL; !C1346t.a(nVarM, g0); nVarM = nVarM.m()) {
            if (nVarM instanceof A0) {
                try {
                    ((A0) nVarM).x(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        C1965e.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + nVarM + " for " + this, th2);
                        p079za.G g = p079za.G.a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            Y(completionHandlerException);
        }
    }

    private final void r(Throwable rootCause, List<? extends Throwable> exceptions) {
        if (exceptions.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(exceptions.size()));
        for (Throwable th : exceptions) {
            if (th != rootCause && th != rootCause && !(th instanceof CancellationException) && setNewSetFromMap.add(th)) {
                C1965e.a(rootCause, th);
            }
        }
    }

    private final void s0(C0535f0 state) {
        G0 g0 = new G0();
        Object c0558r0 = g0;
        if (!state.getIsActive()) {
            c0558r0 = new C0558r0(g0);
        }
        androidx.concurrent.futures.b.a(a, this, state, c0558r0);
    }

    private final void t0(A0 state) {
        state.f(new G0());
        androidx.concurrent.futures.b.a(a, this, state, state.m());
    }

    private final Object u(Ca.e<Object> eVar) {
        a aVar = new a(Da.b.c(eVar), this);
        aVar.E();
        C0554p.a(aVar, C0574z0.j(this, false, new L0(aVar), 1, null));
        Object objY = aVar.y();
        if (objY == Da.b.f()) {
            p032kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objY;
    }

    private final int w0(Object state) {
        if (state instanceof C0535f0) {
            if (((C0535f0) state).getIsActive()) {
                return 0;
            }
            if (!androidx.concurrent.futures.b.a(a, this, state, C0.g)) {
                return -1;
            }
            r0();
            return 1;
        }
        if (!(state instanceof C0558r0)) {
            return 0;
        }
        if (!androidx.concurrent.futures.b.a(a, this, state, ((C0558r0) state).getList())) {
            return -1;
        }
        r0();
        return 1;
    }

    private final String x0(Object state) {
        if (!(state instanceof c)) {
            if (state instanceof InterfaceC0560s0) {
                return ((InterfaceC0560s0) state).getIsActive() ? "Active" : "New";
            }
            return state instanceof A ? "Cancelled" : "Completed";
        }
        c cVar = (c) state;
        if (cVar.j()) {
            return "Cancelling";
        }
        return cVar.k() ? "Completing" : "Active";
    }

    private final Object y(Object cause) {
        Object objD0;
        do {
            Object objS = S();
            if (!(objS instanceof InterfaceC0560s0) || ((objS instanceof c) && ((c) objS).k())) {
                return C0.a;
            }
            objD0 = D0(objS, new A(F(cause), false, 2, null));
        } while (objD0 == C0.c);
        return objD0;
    }

    private final boolean z(Throwable cause) {
        if (e0()) {
            return true;
        }
        boolean z = cause instanceof CancellationException;
        InterfaceC0559s interfaceC0559sQ = Q();
        if (interfaceC0559sQ == null || interfaceC0559sQ == I0.a) {
            return z;
        }
        return interfaceC0559sQ.b(cause) || z;
    }

    public static /* synthetic */ CancellationException z0(B0 b0, Throwable th, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return b0.y0(th, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String A() {
        return "Job was cancelled";
    }

    public final String A0() {
        return k0() + '{' + x0(S()) + '}';
    }

    public boolean B(Throwable cause) {
        if (cause instanceof CancellationException) {
            return true;
        }
        return w(cause) && getHandlesException();
    }

    @Override // Xa.InterfaceC0568w0
    public final Object F0(Ca.e<? super p079za.G> eVar) {
        if (f0()) {
            Object objG0 = g0(eVar);
            return objG0 == Da.b.f() ? objG0 : p079za.G.a;
        }
        C0572y0.g(eVar.getContext());
        return p079za.G.a;
    }

    @Override // Xa.InterfaceC0568w0
    public final InterfaceC0529c0 G(Ka.l<? super Throwable, p079za.G> handler) {
        return c0(true, new C0566v0(handler));
    }

    /* JADX INFO: renamed from: K */
    public boolean getHandlesException() {
        return true;
    }

    public boolean L() {
        return false;
    }

    public InterfaceC0568w0 N() {
        InterfaceC0559s interfaceC0559sQ = Q();
        if (interfaceC0559sQ != null) {
            return interfaceC0559sQ.getParent();
        }
        return null;
    }

    @Override // Xa.InterfaceC0563u
    public final void N0(K0 parentJob) throws Throwable {
        w(parentJob);
    }

    public final InterfaceC0559s Q() {
        return (InterfaceC0559s) b.get(this);
    }

    @Override // Xa.InterfaceC0568w0
    public final InterfaceC0559s R(InterfaceC0563u child) {
        C0561t c0561t = new C0561t(child);
        c0561t.y(this);
        while (true) {
            Object objS = S();
            if (objS instanceof C0535f0) {
                C0535f0 c0535f0 = (C0535f0) objS;
                if (!c0535f0.getIsActive()) {
                    s0(c0535f0);
                } else if (androidx.concurrent.futures.b.a(a, this, objS, c0561t)) {
                    return c0561t;
                }
            } else {
                Throwable thF = null;
                if (!(objS instanceof InterfaceC0560s0)) {
                    Object objS2 = S();
                    A a2 = objS2 instanceof A ? (A) objS2 : null;
                    c0561t.x(a2 != null ? a2.cause : null);
                    return I0.a;
                }
                G0 list = ((InterfaceC0560s0) objS).getList();
                if (list != null) {
                    if (!list.d(c0561t, 7)) {
                        boolean zD = list.d(c0561t, 3);
                        Object objS3 = S();
                        if (objS3 instanceof c) {
                            thF = ((c) objS3).f();
                        } else {
                            A a3 = objS3 instanceof A ? (A) objS3 : null;
                            if (a3 != null) {
                                thF = a3.cause;
                            }
                        }
                        c0561t.x(thF);
                        if (!zD) {
                            return I0.a;
                        }
                    }
                    return c0561t;
                }
                C1346t.d(objS, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                t0((A0) objS);
            }
        }
    }

    public final Object S() {
        return a.get(this);
    }

    protected boolean X(Throwable exception) {
        return false;
    }

    @Override // Xa.K0
    public CancellationException Z() {
        Throwable thF;
        Object objS = S();
        if (objS instanceof c) {
            thF = ((c) objS).f();
        } else if (objS instanceof A) {
            thF = ((A) objS).cause;
        } else {
            if (objS instanceof InterfaceC0560s0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objS).toString());
            }
            thF = null;
        }
        CancellationException cancellationException = thF instanceof CancellationException ? (CancellationException) thF : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new JobCancellationException("Parent job is " + x0(objS), thF, this);
    }

    @Override // Xa.InterfaceC0568w0
    public boolean a() {
        Object objS = S();
        return (objS instanceof InterfaceC0560s0) && ((InterfaceC0560s0) objS).getIsActive();
    }

    protected final void a0(InterfaceC0568w0 parent) {
        if (parent == null) {
            v0(I0.a);
            return;
        }
        parent.start();
        InterfaceC0559s interfaceC0559sR = parent.R(this);
        v0(interfaceC0559sR);
        if (b0()) {
            interfaceC0559sR.g();
            v0(I0.a);
        }
    }

    @Override // Xa.InterfaceC0568w0
    public final boolean b0() {
        return !(S() instanceof InterfaceC0560s0);
    }

    @Override // Xa.InterfaceC0568w0
    public void c(CancellationException cause) throws Throwable {
        if (cause == null) {
            cause = new JobCancellationException(A(), null, this);
        }
        x(cause);
    }

    public final InterfaceC0529c0 c0(boolean invokeImmediately, A0 node) {
        boolean z;
        boolean zD;
        node.y(this);
        while (true) {
            Object objS = S();
            z = true;
            if (!(objS instanceof C0535f0)) {
                if (!(objS instanceof InterfaceC0560s0)) {
                    z = false;
                    break;
                }
                InterfaceC0560s0 interfaceC0560s0 = (InterfaceC0560s0) objS;
                G0 list = interfaceC0560s0.getList();
                if (list == null) {
                    C1346t.d(objS, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    t0((A0) objS);
                } else {
                    if (node.w()) {
                        c cVar = interfaceC0560s0 instanceof c ? (c) interfaceC0560s0 : null;
                        Throwable thF = cVar != null ? cVar.f() : null;
                        if (thF != null) {
                            if (invokeImmediately) {
                                node.x(thF);
                            }
                            return I0.a;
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
                C0535f0 c0535f0 = (C0535f0) objS;
                if (!c0535f0.getIsActive()) {
                    s0(c0535f0);
                } else if (androidx.concurrent.futures.b.a(a, this, objS, node)) {
                    break;
                }
            }
        }
        if (z) {
            return node;
        }
        if (invokeImmediately) {
            Object objS2 = S();
            A a2 = objS2 instanceof A ? (A) objS2 : null;
            node.x(a2 != null ? a2.cause : null);
        }
        return I0.a;
    }

    public final boolean d0() {
        Object objS = S();
        if (objS instanceof A) {
            return true;
        }
        return (objS instanceof c) && ((c) objS).j();
    }

    protected boolean e0() {
        return false;
    }

    @Override // Ca.i
    public <R> R fold(R r, Ka.p<? super R, ? super Ca.i.b, ? extends R> pVar) {
        return (R) InterfaceC0568w0.a.b(this, r, pVar);
    }

    @Override // Ca.i.b, Ca.i
    public <E extends Ca.i.b> E get(Ca.i.c<E> cVar) {
        return (E) InterfaceC0568w0.a.c(this, cVar);
    }

    @Override // Ca.i.b
    public final Ca.i.c<?> getKey() {
        return InterfaceC0568w0.INSTANCE;
    }

    @Override // Xa.InterfaceC0568w0
    public final CancellationException h() {
        Object objS = S();
        if (!(objS instanceof c)) {
            if (objS instanceof InterfaceC0560s0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objS instanceof A) {
                return z0(this, ((A) objS).cause, null, 1, null);
            }
            return new JobCancellationException(N.a(this) + " has completed normally", null, this);
        }
        Throwable thF = ((c) objS).f();
        if (thF != null) {
            CancellationException cancellationExceptionY0 = y0(thF, N.a(this) + " is cancelling");
            if (cancellationExceptionY0 != null) {
                return cancellationExceptionY0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    public final boolean i0(Object proposedUpdate) {
        Object objD0;
        do {
            objD0 = D0(S(), proposedUpdate);
            if (objD0 == C0.a) {
                return false;
            }
            if (objD0 == C0.b) {
                return true;
            }
        } while (objD0 == C0.c);
        s(objD0);
        return true;
    }

    public final Object j0(Object proposedUpdate) {
        Object objD0;
        do {
            objD0 = D0(S(), proposedUpdate);
            if (objD0 == C0.a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + proposedUpdate, I(proposedUpdate));
            }
        } while (objD0 == C0.c);
        return objD0;
    }

    public String k0() {
        return N.a(this);
    }

    @Override // Ca.i
    public Ca.i minusKey(Ca.i.c<?> cVar) {
        return InterfaceC0568w0.a.d(this, cVar);
    }

    @Override // Ca.i
    public Ca.i plus(Ca.i iVar) {
        return InterfaceC0568w0.a.e(this, iVar);
    }

    @Override // Xa.InterfaceC0568w0
    public final InterfaceC0529c0 q0(boolean onCancelling, boolean invokeImmediately, Ka.l<? super Throwable, p079za.G> handler) {
        return c0(invokeImmediately, onCancelling ? new C0564u0(handler) : new C0566v0(handler));
    }

    @Override // Xa.InterfaceC0568w0
    public final boolean start() {
        int iW0;
        do {
            iW0 = w0(S());
            if (iW0 == 0) {
                return false;
            }
        } while (iW0 != 1);
        return true;
    }

    protected final Object t(Ca.e<Object> eVar) throws Throwable {
        Object objS;
        do {
            objS = S();
            if (!(objS instanceof InterfaceC0560s0)) {
                if (objS instanceof A) {
                    throw ((A) objS).cause;
                }
                return C0.h(objS);
            }
        } while (w0(objS) < 0);
        return u(eVar);
    }

    public String toString() {
        return A0() + '@' + N.b(this);
    }

    public final void u0(A0 node) {
        Object objS;
        do {
            objS = S();
            if (!(objS instanceof A0)) {
                if (!(objS instanceof InterfaceC0560s0) || ((InterfaceC0560s0) objS).getList() == null) {
                    return;
                }
                node.s();
                return;
            }
            if (objS != node) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(a, this, objS, C0.g));
    }

    public final boolean v(Throwable cause) {
        return w(cause);
    }

    public final void v0(InterfaceC0559s interfaceC0559s) {
        b.set(this, interfaceC0559s);
    }

    public final boolean w(Object cause) throws Throwable {
        Object objH0 = C0.a;
        if (L() && (objH0 = y(cause)) == C0.b) {
            return true;
        }
        if (objH0 == C0.a) {
            objH0 = h0(cause);
        }
        if (objH0 == C0.a || objH0 == C0.b) {
            return true;
        }
        if (objH0 == C0.d) {
            return false;
        }
        s(objH0);
        return true;
    }

    public void x(Throwable cause) throws Throwable {
        w(cause);
    }

    protected final CancellationException y0(Throwable th, String str) {
        CancellationException jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = A();
            }
            jobCancellationException = new JobCancellationException(str, th, this);
        }
        return jobCancellationException;
    }

    protected void r0() {
    }

    public void Y(Throwable exception) throws Throwable {
        throw exception;
    }

    protected void o0(Throwable cause) {
    }

    protected void p0(Object state) {
    }

    protected void s(Object state) {
    }
}
