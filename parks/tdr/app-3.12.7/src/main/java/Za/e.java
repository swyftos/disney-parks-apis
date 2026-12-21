package Za;

import Xa.C2067p;
import Xa.InterfaceC2063n;
import Xa.a1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.internal.UndeliveredElementException;
import p039cb.A;
import p039cb.AbstractC2479b;
import p039cb.C2478a;
import p039cb.C2486i;
import p039cb.y;
import p039cb.z;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4446q;
import p144kotlin.jvm.internal.C4448t;
import p337za.C5826e;
import p337za.G;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bK\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u00037\u0098\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\f\u0010\rJ6\u0010\u0013\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010 \u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!JG\u0010\"\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0011H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010%J\u001b\u0010(\u001a\u00020\u001e*\u00020\u001c2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b(\u0010)J.\u0010+\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b+\u0010,J)\u0010-\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b-\u0010\u0017J\u001d\u0010.\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0002¢\u0006\u0004\b.\u0010/J9\u00100\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b0\u00101J9\u00102\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b2\u00101J)\u00103\u001a\u00020\u001e*\u00020\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00106J-\u00108\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u0011H\u0002¢\u0006\u0004\b8\u00109J-\u0010:\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u0011H\u0002¢\u0006\u0004\b:\u00109J\u0019\u0010<\u001a\u00020\u00062\b\b\u0002\u0010;\u001a\u00020\u0011H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0002¢\u0006\u0004\b>\u00106J\u000f\u0010?\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u00106J\u000f\u0010@\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u00106J\u000f\u0010A\u001a\u00020\u0006H\u0002¢\u0006\u0004\bA\u00106J\u000f\u0010B\u001a\u00020\u0006H\u0002¢\u0006\u0004\bB\u00106J\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010C\u001a\u00020\u0011H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0011H\u0002¢\u0006\u0004\bF\u0010=J\u0015\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bG\u0010HJ\u001d\u0010J\u001a\u00020\u00112\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bJ\u0010KJ\u001d\u0010L\u001a\u00020\u00062\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bL\u0010MJ%\u0010O\u001a\u00020\u00062\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010N\u001a\u00020\u0011H\u0002¢\u0006\u0004\bO\u0010PJ\u0013\u0010Q\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\bQ\u0010RJ\u0013\u0010S\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\bS\u0010RJ\u001b\u0010U\u001a\u00020\u0006*\u00020\u00152\u0006\u0010T\u001a\u00020\u001eH\u0002¢\u0006\u0004\bU\u0010VJ\u001f\u0010Y\u001a\u00020\u001e2\u0006\u0010W\u001a\u00020\u00112\u0006\u0010X\u001a\u00020\u001eH\u0002¢\u0006\u0004\bY\u0010ZJ-\u0010\\\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\\\u00109J-\u0010_\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b_\u0010`J-\u0010a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\ba\u0010`J5\u0010c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010b\u001a\u00020\u0011H\u0002¢\u0006\u0004\bc\u0010dJ%\u0010e\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\u0011H\u0002¢\u0006\u0004\bh\u0010=J\u0017\u0010i\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\u0011H\u0002¢\u0006\u0004\bi\u0010=JG\u0010n\u001a \u0012\u0004\u0012\u00020k\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000l\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00060j*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0004\bn\u0010oJ-\u0010r\u001a\u00020\u00062\u0006\u0010p\u001a\u00020k2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000l2\u0006\u0010q\u001a\u00020mH\u0002¢\u0006\u0004\br\u0010sJK\u0010u\u001a\u001c\u0012\u0004\u0012\u00020k\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00060t*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\bu\u0010vJA\u0010w\u001a\u001a\u0012\u0004\u0012\u00020k\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00060j*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0004\bw\u0010oJ'\u0010x\u001a\u00020\u00062\u0006\u0010p\u001a\u00020k2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010q\u001a\u00020mH\u0002¢\u0006\u0004\bx\u0010sJ\u0018\u00107\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b7\u0010\rJ\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00060l2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\by\u0010zJ\u001d\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00060l2\u0006\u0010\u000b\u001a\u00028\u0000H\u0004¢\u0006\u0004\b{\u0010zJ\u000f\u0010|\u001a\u00020\u0006H\u0014¢\u0006\u0004\b|\u00106J\u000f\u0010}\u001a\u00020\u0006H\u0014¢\u0006\u0004\b}\u00106J\u0010\u0010~\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b~\u0010\u007fJ\u0018\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000lH\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001a\u0010\u0083\u0001\u001a\u00020\u00062\u0007\u0010\u0082\u0001\u001a\u00020\u0011H\u0004¢\u0006\u0005\b\u0083\u0001\u0010=J\u0019\u0010\u0084\u0001\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u0011H\u0000¢\u0006\u0005\b\u0084\u0001\u0010=J\u001a\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0085\u0001H\u0096\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0011\u0010\u0088\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u0088\u0001\u00106J\u001c\u0010\u0089\u0001\u001a\u00020\u001e2\b\u0010p\u001a\u0004\u0018\u00010kH\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\"\u0010\u008d\u0001\u001a\u00020\u00062\u0010\u0010p\u001a\f\u0018\u00010\u008b\u0001j\u0005\u0018\u0001`\u008c\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001c\u0010\u008f\u0001\u001a\u00020\u001e2\b\u0010p\u001a\u0004\u0018\u00010kH\u0010¢\u0006\u0006\b\u008f\u0001\u0010\u008a\u0001J%\u0010\u0091\u0001\u001a\u00020\u001e2\b\u0010p\u001a\u0004\u0018\u00010k2\u0007\u0010\u0090\u0001\u001a\u00020\u001eH\u0014¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0012\u0010\u0093\u0001\u001a\u00020\u001eH\u0000¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0013\u0010\u0096\u0001\u001a\u00030\u0095\u0001H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010OR/\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00078\u0000X\u0081\u0004¢\u0006\u0007\n\u0005\b7\u0010\u0099\u0001Rb\u0010\u009e\u0001\u001aF\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u009a\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020k\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00060t\u0018\u00010tj\u0005\u0018\u0001`\u009b\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b\u008d\u0001\u0010\u009c\u0001\u0012\u0005\b\u009d\u0001\u00106R\u0017\u0010¡\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u0017\u0010£\u0001\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010\u0094\u0001R\u0017\u0010¦\u0001\u001a\u00020k8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001R\u001a\u0010¨\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b§\u0001\u0010%R\u001a\u0010ª\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b©\u0001\u0010%R\u0016\u0010N\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010 \u0001R\u0017\u0010\u00ad\u0001\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\b¬\u0001\u0010 \u0001R\u0019\u0010¯\u0001\u001a\u0004\u0018\u00010k8DX\u0084\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¥\u0001R\u0017\u0010±\u0001\u001a\u00020k8DX\u0084\u0004¢\u0006\b\u001a\u0006\b°\u0001\u0010¥\u0001R\u0017\u0010³\u0001\u001a\u00020\u001e8TX\u0094\u0004¢\u0006\b\u001a\u0006\b²\u0001\u0010\u0094\u0001R\u001e\u0010¶\u0001\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bµ\u0001\u00106\u001a\u0006\b´\u0001\u0010\u0094\u0001R\u001d\u0010X\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\b¸\u0001\u00106\u001a\u0006\b·\u0001\u0010\u0094\u0001R\r\u0010º\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004R\r\u0010»\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004R\r\u0010¼\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004R\r\u0010½\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004R\u0019\u0010¿\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0¾\u00018\u0002X\u0082\u0004R\u0019\u0010À\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0¾\u00018\u0002X\u0082\u0004R\u0019\u0010Á\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0¾\u00018\u0002X\u0082\u0004R\u0015\u0010Â\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0¾\u00018\u0002X\u0082\u0004R\u0015\u0010Ã\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0¾\u00018\u0002X\u0082\u0004¨\u0006Ä\u0001"}, d2 = {"LZa/e;", "E", "LZa/g;", "", "capacity", "Lkotlin/Function1;", "Lza/G;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILKa/l;)V", "element", "C0", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "LZa/m;", "segment", "index", "", "s", "R0", "(LZa/m;ILjava/lang/Object;JLCa/e;)Ljava/lang/Object;", "LXa/a1;", "J0", "(LXa/a1;LZa/m;I)V", "LXa/n;", "cont", "D0", "(Ljava/lang/Object;LXa/n;)V", "", "waiter", "", "closed", "a1", "(LZa/m;ILjava/lang/Object;JLjava/lang/Object;Z)I", "b1", "curSendersAndCloseStatus", "S0", "(J)Z", "curSenders", "G", "T0", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "r", "L0", "(LZa/m;IJLCa/e;)Ljava/lang/Object;", "I0", "B0", "(LXa/n;)V", "Y0", "(LZa/m;IJLjava/lang/Object;)Ljava/lang/Object;", "Z0", "U0", "(Ljava/lang/Object;LZa/m;I)Z", "P", "()V", "b", "W0", "(LZa/m;IJ)Z", "X0", "nAttempts", "j0", "(J)V", "l0", "w0", "v0", "u0", "N", "sendersCur", "M", "(J)LZa/m;", "L", "J", "()LZa/m;", "lastSegment", "t0", "(LZa/m;)J", "M0", "(LZa/m;)V", "sendersCounter", "I", "(LZa/m;J)V", "N0", "(LXa/a1;)V", "O0", "receiver", "P0", "(LXa/a1;Z)V", "sendersAndCloseStatusCur", "isClosedForReceive", "n0", "(JZ)Z", "globalIndex", "m0", "id", "startFrom", "S", "(JLZa/m;)LZa/m;", "R", "currentBufferEndCounter", "Q", "(JLZa/m;J)LZa/m;", "x0", "(JLZa/m;)V", "value", "d1", "c1", "Lkotlin/reflect/KFunction3;", "", "LZa/k;", "LCa/i;", "F", "(LKa/l;)LQa/g;", "cause", "context", "y0", "(Ljava/lang/Throwable;Ljava/lang/Object;LCa/i;)V", "Lkotlin/Function3;", "C", "(LKa/l;Ljava/lang/Object;)LKa/q;", "D", "z0", "d", "(Ljava/lang/Object;)Ljava/lang/Object;", "V0", "F0", "E0", "e", "(LCa/e;)Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "globalCellIndex", "O", "e1", "LZa/i;", "iterator", "()LZa/i;", "A0", "g", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "c", "(Ljava/util/concurrent/CancellationException;)V", "H", "cancel", "K", "(Ljava/lang/Throwable;Z)Z", "i0", "()Z", "", "toString", "()Ljava/lang/String;", "a", "LKa/l;", "Lfb/b;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "LKa/q;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "onUndeliveredElementReceiveCancellationConstructor", "U", "()J", "bufferEndCounter", "s0", "isRendezvousOrUnlimited", "Z", "()Ljava/lang/Throwable;", "receiveException", "q0", "isClosedForSend0", "p0", "isClosedForReceive0", "g0", "c0", "receiversCounter", "W", "closeCause", "d0", "sendException", "r0", "isConflatedDropOldest", "n", "isClosedForSend$annotations", "isClosedForSend", "o0", "isClosedForReceive$annotations", "Lkotlinx/atomicfu/AtomicLong;", "sendersAndCloseStatus", "receivers", "bufferEnd", "completedExpandBuffersAndPauseFlag", "Lkotlinx/atomicfu/AtomicRef;", "sendSegment", "receiveSegment", "bufferEndSegment", "_closeCause", "closeHandler", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class e<E> implements g<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f14263d = AtomicLongFieldUpdater.newUpdater(e.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f14264e = AtomicLongFieldUpdater.newUpdater(e.class, "receivers$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f14265f = AtomicLongFieldUpdater.newUpdater(e.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f14266g = AtomicLongFieldUpdater.newUpdater(e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f14267h = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f14268i = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f14269j = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f14270k = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f14271l = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final Ka.l<E, G> onUndeliveredElement;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Ka.q<p078fb.b<?>, Object, Object, Ka.q<Throwable, Object, Ca.i, G>> onUndeliveredElementReceiveCancellationConstructor;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u000e\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005H\u0096B¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\u00102\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u0012R\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\"¨\u0006$"}, d2 = {"LZa/e$a;", "LZa/i;", "LXa/a1;", "<init>", "(LZa/e;)V", "", "g", "()Z", "LZa/m;", "segment", "", "index", "", "r", "f", "(LZa/m;IJLCa/e;)Ljava/lang/Object;", "Lza/G;", "h", "()V", "b", "(LCa/e;)Ljava/lang/Object;", "Lcb/y;", "a", "(Lcb/y;I)V", "next", "()Ljava/lang/Object;", "element", "i", "(Ljava/lang/Object;)Z", "j", "", "Ljava/lang/Object;", "receiveResult", "LXa/p;", "LXa/p;", "continuation", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class a implements i<E>, a1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private Object receiveResult = f.f14295p;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private C2067p<? super Boolean> continuation;

        public a() {
        }

        private final Object f(m<E> mVar, int i10, long j10, Ca.e<? super Boolean> eVar) {
            Boolean boolA;
            m mVar2;
            e<E> eVar2 = e.this;
            C2067p c2067pB = Xa.r.b(Da.b.c(eVar));
            try {
                this.continuation = c2067pB;
                Object objY0 = eVar2.Y0(mVar, i10, j10, this);
                if (objY0 != f.f14292m) {
                    Ka.q qVarC = null;
                    if (objY0 == f.f14294o) {
                        if (j10 < eVar2.g0()) {
                            mVar.c();
                        }
                        m mVar3 = (m) e.a0().get(eVar2);
                        while (true) {
                            if (eVar2.o0()) {
                                h();
                                break;
                            }
                            long andIncrement = e.b0().getAndIncrement(eVar2);
                            int i11 = f.f14281b;
                            long j11 = andIncrement / ((long) i11);
                            int i12 = (int) (andIncrement % ((long) i11));
                            if (mVar3.id != j11) {
                                m mVarR = eVar2.R(j11, mVar3);
                                if (mVarR != null) {
                                    mVar2 = mVarR;
                                }
                            } else {
                                mVar2 = mVar3;
                            }
                            Object objY1 = eVar2.Y0(mVar2, i12, andIncrement, this);
                            m mVar4 = mVar2;
                            if (objY1 == f.f14292m) {
                                eVar2.I0(this, mVar4, i12);
                                break;
                            }
                            if (objY1 == f.f14294o) {
                                if (andIncrement < eVar2.g0()) {
                                    mVar4.c();
                                }
                                mVar3 = mVar4;
                            } else {
                                if (objY1 == f.f14293n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                mVar4.c();
                                this.receiveResult = objY1;
                                this.continuation = null;
                                boolA = p144kotlin.coroutines.jvm.internal.b.a(true);
                                Ka.l<E, G> lVar = eVar2.onUndeliveredElement;
                                if (lVar != null) {
                                    qVarC = eVar2.C(lVar, objY1);
                                }
                            }
                        }
                    } else {
                        mVar.c();
                        this.receiveResult = objY0;
                        this.continuation = null;
                        boolA = p144kotlin.coroutines.jvm.internal.b.a(true);
                        Ka.l<E, G> lVar2 = eVar2.onUndeliveredElement;
                        if (lVar2 != null) {
                            qVarC = eVar2.C(lVar2, objY0);
                        }
                    }
                    c2067pB.o(boolA, qVarC);
                    break;
                }
                eVar2.I0(this, mVar, i10);
                Object objA = c2067pB.A();
                if (objA == Da.b.f()) {
                    p144kotlin.coroutines.jvm.internal.h.c(eVar);
                }
                return objA;
            } catch (Throwable th) {
                c2067pB.O();
                throw th;
            }
        }

        private final boolean g() throws Throwable {
            this.receiveResult = f.z();
            Throwable thW = e.this.W();
            if (thW == null) {
                return false;
            }
            throw A.a(thW);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            C2067p<? super Boolean> c2067p = this.continuation;
            C4448t.c(c2067p);
            this.continuation = null;
            this.receiveResult = f.z();
            Throwable thW = e.this.W();
            if (thW == null) {
                p337za.r.Companion companion = p337za.r.INSTANCE;
                c2067p.resumeWith(p337za.r.b(Boolean.FALSE));
            } else {
                p337za.r.Companion companion2 = p337za.r.INSTANCE;
                c2067p.resumeWith(p337za.r.b(p337za.s.a(thW)));
            }
        }

        @Override // Xa.a1
        public void a(y<?> segment, int index) {
            C2067p<? super Boolean> c2067p = this.continuation;
            if (c2067p != null) {
                c2067p.a(segment, index);
            }
        }

        @Override // Za.i
        public Object b(Ca.e<? super Boolean> eVar) throws Throwable {
            m<E> mVarR;
            boolean zG = true;
            if (this.receiveResult == f.f14295p || this.receiveResult == f.z()) {
                e<E> eVar2 = e.this;
                m<E> mVar = (m) e.a0().get(eVar2);
                while (!eVar2.o0()) {
                    long andIncrement = e.b0().getAndIncrement(eVar2);
                    int i10 = f.f14281b;
                    long j10 = andIncrement / ((long) i10);
                    int i11 = (int) (andIncrement % ((long) i10));
                    if (mVar.id != j10) {
                        mVarR = eVar2.R(j10, mVar);
                        if (mVarR == null) {
                            continue;
                        }
                    } else {
                        mVarR = mVar;
                    }
                    Object objY0 = eVar2.Y0(mVarR, i11, andIncrement, null);
                    if (objY0 == f.f14292m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objY0 == f.f14294o) {
                        if (andIncrement < eVar2.g0()) {
                            mVarR.c();
                        }
                        mVar = mVarR;
                    } else {
                        if (objY0 == f.f14293n) {
                            return f(mVarR, i11, andIncrement, eVar);
                        }
                        mVarR.c();
                        this.receiveResult = objY0;
                    }
                }
                zG = g();
            }
            return p144kotlin.coroutines.jvm.internal.b.a(zG);
        }

        public final boolean i(E element) {
            C2067p<? super Boolean> c2067p = this.continuation;
            C4448t.c(c2067p);
            this.continuation = null;
            this.receiveResult = element;
            Boolean bool = Boolean.TRUE;
            e<E> eVar = e.this;
            Ka.l<E, G> lVar = eVar.onUndeliveredElement;
            return f.B(c2067p, bool, lVar != null ? eVar.C(lVar, element) : null);
        }

        public final void j() {
            C2067p<? super Boolean> c2067p = this.continuation;
            C4448t.c(c2067p);
            this.continuation = null;
            this.receiveResult = f.z();
            Throwable thW = e.this.W();
            if (thW == null) {
                p337za.r.Companion companion = p337za.r.INSTANCE;
                c2067p.resumeWith(p337za.r.b(Boolean.FALSE));
            } else {
                p337za.r.Companion companion2 = p337za.r.INSTANCE;
                c2067p.resumeWith(p337za.r.b(p337za.s.a(thW)));
            }
        }

        @Override // Za.i
        public E next() throws Throwable {
            E e10 = (E) this.receiveResult;
            if (e10 == f.f14295p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.receiveResult = f.f14295p;
            if (e10 != f.z()) {
                return e10;
            }
            throw A.a(e.this.Z());
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001J$\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, d2 = {"LZa/e$b;", "LXa/a1;", "Lcb/y;", "segment", "", "index", "Lza/G;", "a", "(Lcb/y;I)V", "LXa/n;", "", "b", "LXa/n;", "()LXa/n;", "cont", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class b implements a1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ C2067p<Boolean> f14278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC2063n<Boolean> cont;

        @Override // Xa.a1
        public void a(y<?> segment, int index) {
            this.f14278a.a(segment, index);
        }

        public final InterfaceC2063n<Boolean> b() {
            return this.cont;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class c extends C4446q implements Ka.q<Throwable, E, Ca.i, G> {
        c(Object obj) {
            super(3, obj, e.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        public final void a(Throwable th, E e10, Ca.i iVar) {
            ((e) this.receiver).z0(th, e10, iVar);
        }

        @Override // Ka.q
        public /* bridge */ /* synthetic */ G invoke(Throwable th, Object obj, Ca.i iVar) {
            a(th, obj, iVar);
            return G.f62060a;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class d extends C4446q implements Ka.q<Throwable, k<? extends E>, Ca.i, G> {
        d(Object obj) {
            super(3, obj, e.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        public final void a(Throwable th, Object obj, Ca.i iVar) {
            ((e) this.receiver).y0(th, obj, iVar);
        }

        @Override // Ka.q
        public /* bridge */ /* synthetic */ G invoke(Throwable th, Object obj, Ca.i iVar) {
            a(th, ((k) obj).getHolder(), iVar);
            return G.f62060a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(int i10, Ka.l<? super E, G> lVar) {
        this.capacity = i10;
        this.onUndeliveredElement = lVar;
        if (i10 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i10 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = f.A(i10);
        this.completedExpandBuffersAndPauseFlag$volatile = U();
        m mVar = new m(0L, null, this, 3);
        this.sendSegment$volatile = mVar;
        this.receiveSegment$volatile = mVar;
        if (s0()) {
            mVar = f.f14280a;
            C4448t.d(mVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = mVar;
        this.onUndeliveredElementReceiveCancellationConstructor = lVar != 0 ? new Ka.q() { // from class: Za.b
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e.G0(this.f14257a, (p078fb.b) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = f.f14298s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B0(InterfaceC2063n<? super E> cont) {
        p337za.r.Companion companion = p337za.r.INSTANCE;
        cont.resumeWith(p337za.r.b(p337za.s.a(Z())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Ka.q<Throwable, Object, Ca.i, G> C(final Ka.l<? super E, G> lVar, final E e10) {
        return new Ka.q() { // from class: Za.c
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e.E(lVar, e10, (Throwable) obj, obj2, (Ca.i) obj3);
            }
        };
    }

    private final Object C0(E e10, Ca.e<? super G> eVar) {
        UndeliveredElementException undeliveredElementExceptionC;
        C2067p c2067p = new C2067p(Da.b.c(eVar), 1);
        c2067p.G();
        Ka.l<E, G> lVar = this.onUndeliveredElement;
        if (lVar == null || (undeliveredElementExceptionC = p039cb.u.c(lVar, e10, null, 2, null)) == null) {
            Throwable thD0 = d0();
            p337za.r.Companion companion = p337za.r.INSTANCE;
            c2067p.resumeWith(p337za.r.b(p337za.s.a(thD0)));
        } else {
            C5826e.a(undeliveredElementExceptionC, d0());
            p337za.r.Companion companion2 = p337za.r.INSTANCE;
            c2067p.resumeWith(p337za.r.b(p337za.s.a(undeliveredElementExceptionC)));
        }
        Object objA = c2067p.A();
        if (objA == Da.b.f()) {
            p144kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objA == Da.b.f() ? objA : G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Qa.g<G> D(Ka.l<? super E, G> lVar) {
        return new c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D0(E element, InterfaceC2063n<? super G> cont) {
        Ka.l<E, G> lVar = this.onUndeliveredElement;
        if (lVar != null) {
            p039cb.u.a(lVar, element, cont.getContext());
        }
        Throwable thD0 = d0();
        p337za.r.Companion companion = p337za.r.INSTANCE;
        cont.resumeWith(p337za.r.b(p337za.s.a(thD0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(Ka.l lVar, Object obj, Throwable th, Object obj2, Ca.i iVar) {
        p039cb.u.a(lVar, obj, iVar);
        return G.f62060a;
    }

    private final Qa.g<G> F(Ka.l<? super E, G> lVar) {
        return new d(this);
    }

    private final boolean G(long curSenders) {
        return curSenders < U() || curSenders < c0() + ((long) this.capacity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ka.q G0(final e eVar, final p078fb.b bVar, Object obj, final Object obj2) {
        return new Ka.q() { // from class: Za.d
            @Override // Ka.q
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return e.H0(obj2, eVar, bVar, (Throwable) obj3, obj4, (Ca.i) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(Object obj, e eVar, p078fb.b bVar, Throwable th, Object obj2, Ca.i iVar) {
        if (obj != f.z()) {
            p039cb.u.a(eVar.onUndeliveredElement, obj, bVar.getContext());
        }
        return G.f62060a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void I(m<E> lastSegment, long sendersCounter) {
        Object objB = C2486i.b(null, 1, null);
        loop0: while (lastSegment != null) {
            for (int i10 = f.f14281b - 1; -1 < i10; i10--) {
                if ((lastSegment.id * ((long) f.f14281b)) + ((long) i10) < sendersCounter) {
                    break loop0;
                }
                while (true) {
                    Object objB2 = lastSegment.B(i10);
                    if (objB2 != null && objB2 != f.f14284e) {
                        if (!(objB2 instanceof WaiterEB)) {
                            if (!(objB2 instanceof a1)) {
                                break;
                            }
                            if (lastSegment.v(i10, objB2, f.z())) {
                                objB = C2486i.c(objB, objB2);
                                lastSegment.C(i10, true);
                                break;
                            }
                        } else {
                            if (lastSegment.v(i10, objB2, f.z())) {
                                objB = C2486i.c(objB, ((WaiterEB) objB2).waiter);
                                lastSegment.C(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (lastSegment.v(i10, objB2, f.z())) {
                            lastSegment.t();
                            break;
                        }
                    }
                }
            }
            lastSegment = (m) lastSegment.h();
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                N0((a1) objB);
                return;
            }
            C4448t.d(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                N0((a1) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I0(a1 a1Var, m<E> mVar, int i10) {
        F0();
        a1Var.a(mVar, i10);
    }

    private final m<E> J() {
        Object obj = f14269j.get(this);
        m mVar = (m) f14267h.get(this);
        if (mVar.id > ((m) obj).id) {
            obj = mVar;
        }
        m mVar2 = (m) f14268i.get(this);
        if (mVar2.id > ((m) obj).id) {
            obj = mVar2;
        }
        return (m) C2478a.b((AbstractC2479b) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J0(a1 a1Var, m<E> mVar, int i10) {
        a1Var.a(mVar, i10 + f.f14281b);
    }

    static /* synthetic */ <E> Object K0(e<E> eVar, Ca.e<? super E> eVar2) throws Throwable {
        m<E> mVar;
        m<E> mVar2 = (m) a0().get(eVar);
        while (!eVar.o0()) {
            long andIncrement = b0().getAndIncrement(eVar);
            int i10 = f.f14281b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (mVar2.id != j10) {
                m<E> mVarR = eVar.R(j10, mVar2);
                if (mVarR == null) {
                    continue;
                } else {
                    mVar = mVarR;
                }
            } else {
                mVar = mVar2;
            }
            e<E> eVar3 = eVar;
            Object objY0 = eVar3.Y0(mVar, i11, andIncrement, null);
            if (objY0 == f.f14292m) {
                throw new IllegalStateException("unexpected");
            }
            if (objY0 != f.f14294o) {
                if (objY0 == f.f14293n) {
                    return eVar3.L0(mVar, i11, andIncrement, eVar2);
                }
                mVar.c();
                return objY0;
            }
            if (andIncrement < eVar3.g0()) {
                mVar.c();
            }
            eVar = eVar3;
            mVar2 = mVar;
        }
        throw A.a(eVar.Z());
    }

    private final void L(long sendersCur) {
        M0(M(sendersCur));
    }

    private final Object L0(m<E> mVar, int i10, long j10, Ca.e<? super E> eVar) {
        Ka.q qVar;
        m mVar2;
        C2067p c2067pB = Xa.r.b(Da.b.c(eVar));
        try {
            Object objY0 = Y0(mVar, i10, j10, c2067pB);
            if (objY0 != f.f14292m) {
                if (objY0 == f.f14294o) {
                    if (j10 < g0()) {
                        mVar.c();
                    }
                    m mVar3 = (m) a0().get(this);
                    while (true) {
                        if (o0()) {
                            B0(c2067pB);
                            break;
                        }
                        long andIncrement = b0().getAndIncrement(this);
                        int i11 = f.f14281b;
                        long j11 = andIncrement / ((long) i11);
                        int i12 = (int) (andIncrement % ((long) i11));
                        if (mVar3.id != j11) {
                            m mVarR = R(j11, mVar3);
                            if (mVarR != null) {
                                mVar2 = mVarR;
                            }
                        } else {
                            mVar2 = mVar3;
                        }
                        objY0 = Y0(mVar2, i12, andIncrement, c2067pB);
                        m mVar4 = mVar2;
                        if (objY0 == f.f14292m) {
                            C2067p c2067p = c2067pB != null ? c2067pB : null;
                            if (c2067p == null) {
                                break;
                            }
                            I0(c2067p, mVar4, i12);
                            break;
                        }
                        if (objY0 == f.f14294o) {
                            if (andIncrement < g0()) {
                                mVar4.c();
                            }
                            mVar3 = mVar4;
                        } else {
                            if (objY0 == f.f14293n) {
                                throw new IllegalStateException("unexpected");
                            }
                            mVar4.c();
                            Ka.l<E, G> lVar = this.onUndeliveredElement;
                            qVar = (Ka.q) (lVar != null ? D(lVar) : null);
                        }
                    }
                } else {
                    mVar.c();
                    Ka.l<E, G> lVar2 = this.onUndeliveredElement;
                    qVar = (Ka.q) (lVar2 != null ? D(lVar2) : null);
                }
                c2067pB.o(objY0, qVar);
                break;
            }
            I0(c2067pB, mVar, i10);
            Object objA = c2067pB.A();
            if (objA == Da.b.f()) {
                p144kotlin.coroutines.jvm.internal.h.c(eVar);
            }
            return objA;
        } catch (Throwable th) {
            c2067pB.O();
            throw th;
        }
    }

    private final m<E> M(long sendersCur) {
        m<E> mVarJ = J();
        if (r0()) {
            long jT0 = t0(mVarJ);
            if (jT0 != -1) {
                O(jT0);
            }
        }
        I(mVarJ, sendersCur);
        return mVarJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void M0(m<E> lastSegment) {
        Ka.l<E, G> lVar = this.onUndeliveredElement;
        UndeliveredElementException undeliveredElementExceptionB = null;
        Object objB = C2486i.b(null, 1, null);
        loop0: do {
            for (int i10 = f.f14281b - 1; -1 < i10; i10--) {
                long j10 = (lastSegment.id * ((long) f.f14281b)) + ((long) i10);
                while (true) {
                    Object objB2 = lastSegment.B(i10);
                    if (objB2 == f.f14288i) {
                        break loop0;
                    }
                    if (objB2 != f.f14283d) {
                        if (objB2 != f.f14284e && objB2 != null) {
                            if (!(objB2 instanceof a1) && !(objB2 instanceof WaiterEB)) {
                                if (objB2 != f.f14286g && objB2 != f.f14285f) {
                                    if (objB2 != f.f14286g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j10 < c0()) {
                                    break loop0;
                                }
                                a1 a1Var = objB2 instanceof WaiterEB ? ((WaiterEB) objB2).waiter : (a1) objB2;
                                if (lastSegment.v(i10, objB2, f.z())) {
                                    if (lVar != null) {
                                        undeliveredElementExceptionB = p039cb.u.b(lVar, lastSegment.A(i10), undeliveredElementExceptionB);
                                    }
                                    objB = C2486i.c(objB, a1Var);
                                    lastSegment.w(i10);
                                    lastSegment.t();
                                    break;
                                }
                            }
                        } else {
                            if (lastSegment.v(i10, objB2, f.z())) {
                                lastSegment.t();
                                break;
                            }
                        }
                    } else {
                        if (j10 < c0()) {
                            break loop0;
                        }
                        if (lastSegment.v(i10, objB2, f.z())) {
                            if (lVar != null) {
                                undeliveredElementExceptionB = p039cb.u.b(lVar, lastSegment.A(i10), undeliveredElementExceptionB);
                            }
                            lastSegment.w(i10);
                            lastSegment.t();
                            break;
                        }
                    }
                }
            }
            lastSegment = (m) lastSegment.h();
        } while (lastSegment != null);
        if (objB != null) {
            if (objB instanceof ArrayList) {
                C4448t.d(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
                ArrayList arrayList = (ArrayList) objB;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    O0((a1) arrayList.get(size));
                }
            } else {
                O0((a1) objB);
            }
        }
        if (undeliveredElementExceptionB != null) {
            throw undeliveredElementExceptionB;
        }
    }

    private final void N() {
        n();
    }

    private final void N0(a1 a1Var) {
        P0(a1Var, true);
    }

    private final void O0(a1 a1Var) {
        P0(a1Var, false);
    }

    private final void P() {
        e<E> eVar;
        if (s0()) {
            return;
        }
        m<E> mVar = (m) f14269j.get(this);
        while (true) {
            long andIncrement = f14265f.getAndIncrement(this);
            int i10 = f.f14281b;
            long j10 = andIncrement / ((long) i10);
            if (this.g0() <= andIncrement) {
                if (mVar.id < j10 && mVar.f() != 0) {
                    this.x0(j10, mVar);
                }
                k0(this, 0L, 1, null);
                return;
            }
            if (mVar.id != j10) {
                eVar = this;
                m<E> mVarQ = eVar.Q(j10, mVar, andIncrement);
                if (mVarQ == null) {
                    continue;
                } else {
                    mVar = mVarQ;
                }
                this = eVar;
            } else {
                eVar = this;
            }
            if (eVar.W0(mVar, (int) (andIncrement % ((long) i10)), andIncrement)) {
                k0(eVar, 0L, 1, null);
                return;
            } else {
                k0(eVar, 0L, 1, null);
                this = eVar;
            }
        }
    }

    private final void P0(a1 a1Var, boolean z10) {
        if (a1Var instanceof b) {
            InterfaceC2063n<Boolean> interfaceC2063nB = ((b) a1Var).b();
            p337za.r.Companion companion = p337za.r.INSTANCE;
            interfaceC2063nB.resumeWith(p337za.r.b(Boolean.FALSE));
            return;
        }
        if (a1Var instanceof InterfaceC2063n) {
            Ca.e eVar = (Ca.e) a1Var;
            p337za.r.Companion companion2 = p337za.r.INSTANCE;
            eVar.resumeWith(p337za.r.b(p337za.s.a(z10 ? Z() : d0())));
        } else if (a1Var instanceof t) {
            C2067p<k<? extends E>> c2067p = ((t) a1Var).cont;
            p337za.r.Companion companion3 = p337za.r.INSTANCE;
            c2067p.resumeWith(p337za.r.b(k.b(k.INSTANCE.a(W()))));
        } else if (a1Var instanceof a) {
            ((a) a1Var).j();
        } else {
            if (a1Var instanceof p078fb.b) {
                ((p078fb.b) a1Var).d(this, f.z());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + a1Var).toString());
        }
    }

    private final m<E> Q(long id, m<E> startFrom, long currentBufferEndCounter) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14269j;
        Ka.p pVar = (Ka.p) f.y();
        loop0: while (true) {
            objC = C2478a.c(startFrom, id, pVar);
            if (!z.c(objC)) {
                y yVarB = z.b(objC);
                while (true) {
                    y yVar = (y) atomicReferenceFieldUpdater.get(this);
                    if (yVar.id >= yVarB.id) {
                        break loop0;
                    }
                    if (!yVarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, yVar, yVarB)) {
                        if (!yVar.p()) {
                            break loop0;
                        }
                        yVar.n();
                        break loop0;
                    }
                    if (yVarB.p()) {
                        yVarB.n();
                    }
                }
            } else {
                break;
            }
        }
        if (z.c(objC)) {
            N();
            x0(id, startFrom);
            k0(this, 0L, 1, null);
            return null;
        }
        m<E> mVar = (m) z.b(objC);
        if (mVar.id <= id) {
            return mVar;
        }
        long j10 = mVar.id;
        int i10 = f.f14281b;
        if (f14265f.compareAndSet(this, currentBufferEndCounter + 1, j10 * ((long) i10))) {
            j0((mVar.id * ((long) i10)) - currentBufferEndCounter);
        } else {
            k0(this, 0L, 1, null);
        }
        return null;
    }

    static /* synthetic */ <E> Object Q0(e<E> eVar, E e10, Ca.e<? super G> eVar2) {
        m<E> mVar;
        m<E> mVar2 = (m) e0().get(eVar);
        while (true) {
            long andIncrement = f0().getAndIncrement(eVar);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zQ0 = eVar.q0(andIncrement);
            int i10 = f.f14281b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (mVar2.id != j11) {
                m<E> mVarS = eVar.S(j11, mVar2);
                if (mVarS != null) {
                    mVar = mVarS;
                } else if (zQ0) {
                    Object objC0 = eVar.C0(e10, eVar2);
                    if (objC0 != Da.b.f()) {
                        break;
                    }
                    return objC0;
                }
            } else {
                mVar = mVar2;
            }
            e<E> eVar3 = eVar;
            E e11 = e10;
            int iA1 = eVar3.a1(mVar, i11, e11, j10, null, zQ0);
            if (iA1 == 0) {
                mVar.c();
                break;
            }
            if (iA1 != 1) {
                if (iA1 == 2) {
                    if (!zQ0) {
                        break;
                    }
                    mVar.t();
                    Object objC1 = eVar3.C0(e11, eVar2);
                    if (objC1 != Da.b.f()) {
                        break;
                    }
                    return objC1;
                }
                if (iA1 == 3) {
                    Object objR0 = eVar3.R0(mVar, i11, e11, j10, eVar2);
                    if (objR0 != Da.b.f()) {
                        break;
                    }
                    return objR0;
                }
                if (iA1 == 4) {
                    if (j10 < eVar3.c0()) {
                        mVar.c();
                    }
                    Object objC2 = eVar3.C0(e11, eVar2);
                    if (objC2 != Da.b.f()) {
                        break;
                    }
                    return objC2;
                }
                if (iA1 == 5) {
                    mVar.c();
                }
                eVar = eVar3;
                mVar2 = mVar;
                e10 = e11;
            } else {
                break;
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m<E> R(long id, m<E> startFrom) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14268i;
        Ka.p pVar = (Ka.p) f.y();
        loop0: while (true) {
            objC = C2478a.c(startFrom, id, pVar);
            if (!z.c(objC)) {
                y yVarB = z.b(objC);
                while (true) {
                    y yVar = (y) atomicReferenceFieldUpdater.get(this);
                    if (yVar.id >= yVarB.id) {
                        break loop0;
                    }
                    if (!yVarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, yVar, yVarB)) {
                        if (!yVar.p()) {
                            break loop0;
                        }
                        yVar.n();
                        break loop0;
                    }
                    if (yVarB.p()) {
                        yVarB.n();
                    }
                }
            } else {
                break;
            }
        }
        if (z.c(objC)) {
            N();
            if (startFrom.id * ((long) f.f14281b) < g0()) {
                startFrom.c();
            }
            return null;
        }
        m<E> mVar = (m) z.b(objC);
        if (!s0() && id <= U() / ((long) f.f14281b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f14269j;
            while (true) {
                y yVar2 = (y) atomicReferenceFieldUpdater2.get(this);
                if (yVar2.id >= mVar.id || !mVar.u()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, yVar2, mVar)) {
                    if (!yVar2.p()) {
                        break;
                    }
                    yVar2.n();
                    break;
                }
                if (mVar.p()) {
                    mVar.n();
                }
            }
        }
        long j10 = mVar.id;
        if (j10 <= id) {
            return mVar;
        }
        int i10 = f.f14281b;
        c1(j10 * ((long) i10));
        if (mVar.id * ((long) i10) < g0()) {
            mVar.c();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:65:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0105  */
    private final Object R0(m<E> mVar, int i10, E e10, long j10, Ca.e<? super G> eVar) {
        Object objB;
        Object objA;
        C2067p c2067pB = Xa.r.b(Da.b.c(eVar));
        try {
            int iA1 = a1(mVar, i10, e10, j10, c2067pB, false);
            if (iA1 == 0) {
                mVar.c();
                p337za.r.Companion companion = p337za.r.INSTANCE;
                objB = p337za.r.b(G.f62060a);
            } else {
                if (iA1 != 1) {
                    if (iA1 != 2) {
                        if (iA1 != 4) {
                            if (iA1 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            mVar.c();
                            m mVar2 = (m) e0().get(this);
                            while (true) {
                                long andIncrement = f0().getAndIncrement(this);
                                long j11 = 1152921504606846975L & andIncrement;
                                boolean zQ0 = q0(andIncrement);
                                int i11 = f.f14281b;
                                long j12 = j11 / ((long) i11);
                                int i12 = (int) (j11 % ((long) i11));
                                if (mVar2.id != j12) {
                                    m mVarS = S(j12, mVar2);
                                    if (mVarS != null) {
                                        mVar2 = mVarS;
                                    } else if (zQ0) {
                                    }
                                }
                                int iA2 = a1(mVar2, i12, e10, j11, c2067pB, zQ0);
                                if (iA2 == 0) {
                                    mVar2.c();
                                    p337za.r.Companion companion2 = p337za.r.INSTANCE;
                                    objB = p337za.r.b(G.f62060a);
                                } else if (iA2 == 1) {
                                    p337za.r.Companion companion3 = p337za.r.INSTANCE;
                                    objB = p337za.r.b(G.f62060a);
                                } else if (iA2 == 2) {
                                    if (!zQ0) {
                                        C2067p c2067p = c2067pB != null ? c2067pB : null;
                                        if (c2067p == null) {
                                            break;
                                        }
                                        J0(c2067p, mVar2, i12);
                                        break;
                                    }
                                    mVar2.t();
                                } else {
                                    if (iA2 == 3) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    if (iA2 != 4) {
                                        if (iA2 == 5) {
                                            mVar2.c();
                                        }
                                    } else if (j11 < c0()) {
                                        mVar2.c();
                                    }
                                }
                            }
                        } else if (j10 < c0()) {
                            mVar.c();
                        }
                        D0(e10, c2067pB);
                        break;
                    } else {
                        J0(c2067pB, mVar, i10);
                    }
                    objA = c2067pB.A();
                    if (objA == Da.b.f()) {
                        p144kotlin.coroutines.jvm.internal.h.c(eVar);
                    }
                    if (objA == Da.b.f()) {
                        return objA;
                    }
                    return G.f62060a;
                }
                p337za.r.Companion companion4 = p337za.r.INSTANCE;
                objB = p337za.r.b(G.f62060a);
            }
            c2067pB.resumeWith(objB);
            objA = c2067pB.A();
            if (objA == Da.b.f()) {
                p144kotlin.coroutines.jvm.internal.h.c(eVar);
            }
            if (objA == Da.b.f()) {
                return objA;
            }
            return G.f62060a;
        } catch (Throwable th) {
            c2067pB.O();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m<E> S(long id, m<E> startFrom) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14267h;
        Ka.p pVar = (Ka.p) f.y();
        loop0: while (true) {
            objC = C2478a.c(startFrom, id, pVar);
            if (!z.c(objC)) {
                y yVarB = z.b(objC);
                while (true) {
                    y yVar = (y) atomicReferenceFieldUpdater.get(this);
                    if (yVar.id >= yVarB.id) {
                        break loop0;
                    }
                    if (!yVarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, yVar, yVarB)) {
                        if (!yVar.p()) {
                            break loop0;
                        }
                        yVar.n();
                        break loop0;
                    }
                    if (yVarB.p()) {
                        yVarB.n();
                    }
                }
            } else {
                break;
            }
        }
        if (z.c(objC)) {
            N();
            if (startFrom.id * ((long) f.f14281b) < c0()) {
                startFrom.c();
            }
            return null;
        }
        m<E> mVar = (m) z.b(objC);
        long j10 = mVar.id;
        if (j10 <= id) {
            return mVar;
        }
        int i10 = f.f14281b;
        d1(j10 * ((long) i10));
        if (mVar.id * ((long) i10) < c0()) {
            mVar.c();
        }
        return null;
    }

    private final boolean S0(long curSendersAndCloseStatus) {
        if (q0(curSendersAndCloseStatus)) {
            return false;
        }
        return !G(curSendersAndCloseStatus & 1152921504606846975L);
    }

    private final boolean T0(Object obj, E e10) {
        if (obj instanceof p078fb.b) {
            return ((p078fb.b) obj).d(this, e10);
        }
        if (obj instanceof t) {
            C4448t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            C2067p<k<? extends E>> c2067p = ((t) obj).cont;
            k kVarB = k.b(k.INSTANCE.c(e10));
            Ka.l<E, G> lVar = this.onUndeliveredElement;
            return f.B(c2067p, kVarB, (Ka.q) (lVar != null ? F(lVar) : null));
        }
        if (obj instanceof a) {
            C4448t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(e10);
        }
        if (obj instanceof InterfaceC2063n) {
            C4448t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC2063n interfaceC2063n = (InterfaceC2063n) obj;
            Ka.l<E, G> lVar2 = this.onUndeliveredElement;
            return f.B(interfaceC2063n, e10, (Ka.q) (lVar2 != null ? D(lVar2) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    private final long U() {
        return f14265f.get(this);
    }

    private final boolean U0(Object obj, m<E> mVar, int i10) {
        if (obj instanceof InterfaceC2063n) {
            C4448t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return f.C((InterfaceC2063n) obj, G.f62060a, null, 2, null);
        }
        if (obj instanceof p078fb.b) {
            C4448t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            p078fb.d dVarG = ((p078fb.a) obj).g(this, G.f62060a);
            if (dVarG == p078fb.d.REREGISTER) {
                mVar.w(i10);
            }
            return dVarG == p078fb.d.SUCCESSFUL;
        }
        if (obj instanceof b) {
            return f.C(((b) obj).b(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    private final boolean W0(m<E> segment, int index, long b10) {
        Object objB = segment.B(index);
        if (!(objB instanceof a1) || b10 < f14264e.get(this) || !segment.v(index, objB, f.f14286g)) {
            return X0(segment, index, b10);
        }
        if (U0(objB, segment, index)) {
            segment.F(index, f.f14283d);
            return true;
        }
        segment.F(index, f.f14289j);
        segment.C(index, false);
        return false;
    }

    private final boolean X0(m<E> segment, int index, long b10) {
        while (true) {
            Object objB = segment.B(index);
            if (objB instanceof a1) {
                if (b10 < f14264e.get(this)) {
                    if (segment.v(index, objB, new WaiterEB((a1) objB))) {
                        return true;
                    }
                } else if (segment.v(index, objB, f.f14286g)) {
                    if (U0(objB, segment, index)) {
                        segment.F(index, f.f14283d);
                        return true;
                    }
                    segment.F(index, f.f14289j);
                    segment.C(index, false);
                    return false;
                }
            } else {
                if (objB == f.f14289j) {
                    return false;
                }
                if (objB == null) {
                    if (segment.v(index, objB, f.f14284e)) {
                        return true;
                    }
                } else {
                    if (objB == f.f14283d || objB == f.f14287h || objB == f.f14288i || objB == f.f14290k || objB == f.z()) {
                        return true;
                    }
                    if (objB != f.f14285f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objB).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Y0(m<E> segment, int index, long r10, Object waiter) {
        Object objB = segment.B(index);
        if (objB == null) {
            if (r10 >= (f14263d.get(this) & 1152921504606846975L)) {
                if (waiter == null) {
                    return f.f14293n;
                }
                if (segment.v(index, objB, waiter)) {
                    P();
                    return f.f14292m;
                }
            }
        } else if (objB == f.f14283d && segment.v(index, objB, f.f14288i)) {
            P();
            return segment.D(index);
        }
        return Z0(segment, index, r10, waiter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable Z() {
        Throwable thW = W();
        return thW == null ? new ClosedReceiveChannelException("Channel was closed") : thW;
    }

    private final Object Z0(m<E> segment, int index, long r10, Object waiter) {
        while (true) {
            Object objB = segment.B(index);
            if (objB == null || objB == f.f14284e) {
                if (r10 < (f14263d.get(this) & 1152921504606846975L)) {
                    if (segment.v(index, objB, f.f14287h)) {
                        P();
                        return f.f14294o;
                    }
                } else {
                    if (waiter == null) {
                        return f.f14293n;
                    }
                    if (segment.v(index, objB, waiter)) {
                        P();
                        return f.f14292m;
                    }
                }
            } else {
                if (objB != f.f14283d) {
                    if (objB != f.f14289j && objB != f.f14287h) {
                        if (objB == f.z()) {
                            P();
                            return f.f14294o;
                        }
                        if (objB != f.f14286g && segment.v(index, objB, f.f14285f)) {
                            boolean z10 = objB instanceof WaiterEB;
                            if (z10) {
                                objB = ((WaiterEB) objB).waiter;
                            }
                            if (U0(objB, segment, index)) {
                                segment.F(index, f.f14288i);
                                P();
                                return segment.D(index);
                            }
                            segment.F(index, f.f14289j);
                            segment.C(index, false);
                            if (z10) {
                                P();
                            }
                            return f.f14294o;
                        }
                    }
                    return f.f14294o;
                }
                if (segment.v(index, objB, f.f14288i)) {
                    P();
                    return segment.D(index);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater a0() {
        return f14268i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a1(m<E> segment, int index, E element, long s10, Object waiter, boolean closed) {
        segment.G(index, element);
        if (closed) {
            return b1(segment, index, element, s10, waiter, closed);
        }
        Object objB = segment.B(index);
        if (objB == null) {
            if (G(s10)) {
                if (segment.v(index, null, f.f14283d)) {
                    return 1;
                }
            } else {
                if (waiter == null) {
                    return 3;
                }
                if (segment.v(index, null, waiter)) {
                    return 2;
                }
            }
        } else if (objB instanceof a1) {
            segment.w(index);
            if (T0(objB, element)) {
                segment.F(index, f.f14288i);
                E0();
                return 0;
            }
            if (segment.x(index, f.f14290k) == f.f14290k) {
                return 5;
            }
            segment.C(index, true);
            return 5;
        }
        return b1(segment, index, element, s10, waiter, closed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater b0() {
        return f14264e;
    }

    private final int b1(m<E> segment, int index, E element, long s10, Object waiter, boolean closed) {
        while (true) {
            Object objB = segment.B(index);
            if (objB == null) {
                if (!G(s10) || closed) {
                    if (closed) {
                        if (segment.v(index, null, f.f14289j)) {
                            segment.C(index, false);
                            return 4;
                        }
                    } else {
                        if (waiter == null) {
                            return 3;
                        }
                        if (segment.v(index, null, waiter)) {
                            return 2;
                        }
                    }
                } else if (segment.v(index, null, f.f14283d)) {
                    return 1;
                }
            } else {
                if (objB != f.f14284e) {
                    if (objB == f.f14290k) {
                        segment.w(index);
                        return 5;
                    }
                    if (objB == f.f14287h) {
                        segment.w(index);
                        return 5;
                    }
                    if (objB == f.z()) {
                        segment.w(index);
                        N();
                        return 4;
                    }
                    segment.w(index);
                    if (objB instanceof WaiterEB) {
                        objB = ((WaiterEB) objB).waiter;
                    }
                    if (T0(objB, element)) {
                        segment.F(index, f.f14288i);
                        E0();
                        return 0;
                    }
                    if (segment.x(index, f.f14290k) != f.f14290k) {
                        segment.C(index, true);
                    }
                    return 5;
                }
                if (segment.v(index, objB, f.f14283d)) {
                    return 1;
                }
            }
        }
    }

    private final void c1(long value) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f14264e;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if (j10 >= value) {
                return;
            }
            e<E> eVar = this;
            long j11 = value;
            if (f14264e.compareAndSet(eVar, j10, j11)) {
                return;
            }
            this = eVar;
            value = j11;
        }
    }

    private final void d1(long value) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f14263d;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            long j11 = 1152921504606846975L & j10;
            if (j11 >= value) {
                return;
            }
            e<E> eVar = this;
            if (f14263d.compareAndSet(eVar, j10, f.w(j11, (int) (j10 >> 60)))) {
                return;
            } else {
                this = eVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater e0() {
        return f14267h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater f0() {
        return f14263d;
    }

    private final void j0(long nAttempts) {
        if ((f14266g.addAndGet(this, nAttempts) & 4611686018427387904L) != 0) {
            while ((f14266g.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    static /* synthetic */ void k0(e eVar, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i10 & 1) != 0) {
            j10 = 1;
        }
        eVar.j0(j10);
    }

    private final void l0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14271l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, obj == null ? f.f14296q : f.f14297r));
        if (obj == null) {
            return;
        }
        ((Ka.l) obj).invoke(W());
    }

    private final boolean m0(m<E> segment, int index, long globalIndex) {
        Object objB;
        do {
            objB = segment.B(index);
            if (objB != null && objB != f.f14284e) {
                if (objB == f.f14283d) {
                    return true;
                }
                if (objB == f.f14289j || objB == f.z() || objB == f.f14288i || objB == f.f14287h) {
                    return false;
                }
                if (objB == f.f14286g) {
                    return true;
                }
                return objB != f.f14285f && globalIndex == c0();
            }
        } while (!segment.v(index, objB, f.f14287h));
        P();
        return false;
    }

    private final boolean n0(long sendersAndCloseStatusCur, boolean isClosedForReceive) {
        int i10 = (int) (sendersAndCloseStatusCur >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            M(sendersAndCloseStatusCur & 1152921504606846975L);
            return (isClosedForReceive && i0()) ? false : true;
        }
        if (i10 == 3) {
            L(sendersAndCloseStatusCur & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i10).toString());
    }

    private final boolean p0(long j10) {
        return n0(j10, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q0(long j10) {
        return n0(j10, false);
    }

    private final boolean s0() {
        long jU = U();
        return jU == 0 || jU == Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long t0(m<E> lastSegment) {
        do {
            int i10 = f.f14281b;
            while (true) {
                i10--;
                if (-1 < i10) {
                    long j10 = (lastSegment.id * ((long) f.f14281b)) + ((long) i10);
                    if (j10 >= c0()) {
                        while (true) {
                            Object objB = lastSegment.B(i10);
                            if (objB != null && objB != f.f14284e) {
                                if (objB != f.f14283d) {
                                    break;
                                }
                                return j10;
                            }
                            if (lastSegment.v(i10, objB, f.z())) {
                                lastSegment.t();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            lastSegment = (m) lastSegment.h();
        } while (lastSegment != null);
        return -1L;
    }

    private final void u0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f14263d;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) != 0) {
                return;
            }
            e<E> eVar = this;
            if (atomicLongFieldUpdater.compareAndSet(eVar, j10, f.w(1152921504606846975L & j10, 1))) {
                return;
            } else {
                this = eVar;
            }
        }
    }

    private final void v0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f14263d;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            e<E> eVar = this;
            if (atomicLongFieldUpdater.compareAndSet(eVar, j10, f.w(1152921504606846975L & j10, 3))) {
                return;
            } else {
                this = eVar;
            }
        }
    }

    private final void w0() {
        long jW;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f14263d;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                jW = f.w(1152921504606846975L & j10, 2);
            } else if (i10 != 1) {
                return;
            } else {
                jW = f.w(1152921504606846975L & j10, 3);
            }
            e<E> eVar = this;
            if (atomicLongFieldUpdater.compareAndSet(eVar, j10, jW)) {
                return;
            } else {
                this = eVar;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void x0(long id, m<E> startFrom) {
        m<E> mVar;
        m<E> mVar2;
        while (startFrom.id < id && (mVar2 = (m) startFrom.f()) != null) {
            startFrom = mVar2;
        }
        while (true) {
            if (!startFrom.k() || (mVar = (m) startFrom.f()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14269j;
                while (true) {
                    y yVar = (y) atomicReferenceFieldUpdater.get(this);
                    if (yVar.id >= startFrom.id) {
                        return;
                    }
                    if (!startFrom.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, yVar, startFrom)) {
                        if (yVar.p()) {
                            yVar.n();
                            return;
                        }
                        return;
                    } else if (startFrom.p()) {
                        startFrom.n();
                    }
                }
            } else {
                startFrom = mVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y0(Throwable cause, Object element, Ca.i context) {
        Ka.l<E, G> lVar = this.onUndeliveredElement;
        C4448t.c(lVar);
        Object objF = k.f(element);
        C4448t.c(objF);
        p039cb.u.a(lVar, objF, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0(Throwable cause, E element, Ca.i context) {
        Ka.l<E, G> lVar = this.onUndeliveredElement;
        C4448t.c(lVar);
        p039cb.u.a(lVar, element, context);
    }

    public boolean H(Throwable cause) {
        if (cause == null) {
            cause = new CancellationException("Channel was cancelled");
        }
        return K(cause, true);
    }

    protected boolean K(Throwable cause, boolean cancel) {
        if (cancel) {
            u0();
        }
        boolean zA = androidx.concurrent.futures.b.a(f14270k, this, f.f14298s, cause);
        if (cancel) {
            v0();
        } else {
            w0();
        }
        N();
        A0();
        if (zA) {
            l0();
        }
        return zA;
    }

    protected final void O(long globalCellIndex) {
        m<E> mVar;
        UndeliveredElementException undeliveredElementExceptionC;
        m<E> mVar2 = (m) f14268i.get(this);
        while (true) {
            long j10 = f14264e.get(this);
            if (globalCellIndex < Math.max(((long) this.capacity) + j10, this.U())) {
                return;
            }
            e<E> eVar = this;
            this = eVar;
            if (f14264e.compareAndSet(eVar, j10, 1 + j10)) {
                int i10 = f.f14281b;
                long j11 = j10 / ((long) i10);
                int i11 = (int) (j10 % ((long) i10));
                if (mVar2.id != j11) {
                    m<E> mVarR = this.R(j11, mVar2);
                    if (mVarR != null) {
                        mVar = mVarR;
                    }
                } else {
                    mVar = mVar2;
                }
                Object objY0 = this.Y0(mVar, i11, j10, null);
                if (objY0 != f.f14294o) {
                    mVar.c();
                    Ka.l<E, G> lVar = this.onUndeliveredElement;
                    if (lVar != null && (undeliveredElementExceptionC = p039cb.u.c(lVar, objY0, null, 2, null)) != null) {
                        throw undeliveredElementExceptionC;
                    }
                } else if (j10 < this.g0()) {
                    mVar.c();
                }
                mVar2 = mVar;
            }
        }
    }

    protected final Object V0(E element) {
        m mVarS;
        Object obj = f.f14283d;
        m mVar = (m) e0().get(this);
        while (true) {
            long andIncrement = f0().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zQ0 = this.q0(andIncrement);
            int i10 = f.f14281b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (mVar.id != j11) {
                mVarS = this.S(j11, mVar);
                if (mVarS == null) {
                    if (zQ0) {
                        return k.INSTANCE.a(this.d0());
                    }
                }
            } else {
                mVarS = mVar;
            }
            E e10 = element;
            int iA1 = this.a1(mVarS, i11, e10, j10, obj, zQ0);
            e<E> eVar = this;
            mVar = mVarS;
            if (iA1 == 0) {
                mVar.c();
                return k.INSTANCE.c(G.f62060a);
            }
            if (iA1 == 1) {
                return k.INSTANCE.c(G.f62060a);
            }
            if (iA1 == 2) {
                if (zQ0) {
                    mVar.t();
                    return k.INSTANCE.a(eVar.d0());
                }
                a1 a1Var = obj instanceof a1 ? (a1) obj : null;
                if (a1Var != null) {
                    eVar.J0(a1Var, mVar, i11);
                }
                eVar.O((mVar.id * ((long) i10)) + ((long) i11));
                return k.INSTANCE.c(G.f62060a);
            }
            if (iA1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iA1 == 4) {
                if (j10 < eVar.c0()) {
                    mVar.c();
                }
                return k.INSTANCE.a(eVar.d0());
            }
            if (iA1 == 5) {
                mVar.c();
            }
            this = eVar;
            element = e10;
        }
    }

    protected final Throwable W() {
        return (Throwable) f14270k.get(this);
    }

    @Override // Za.v
    public Object b(E e10, Ca.e<? super G> eVar) {
        return Q0(this, e10, eVar);
    }

    @Override // Za.u
    public final void c(CancellationException cause) {
        H(cause);
    }

    public final long c0() {
        return f14264e.get(this);
    }

    @Override // Za.v
    public Object d(E element) {
        m mVar;
        if (S0(f14263d.get(this))) {
            return k.INSTANCE.b();
        }
        Object obj = f.f14289j;
        m mVar2 = (m) e0().get(this);
        while (true) {
            long andIncrement = f0().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zQ0 = this.q0(andIncrement);
            int i10 = f.f14281b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (mVar2.id != j11) {
                m mVarS = this.S(j11, mVar2);
                if (mVarS != null) {
                    mVar = mVarS;
                } else if (zQ0) {
                    return k.INSTANCE.a(this.d0());
                }
            } else {
                mVar = mVar2;
            }
            int iA1 = this.a1(mVar, i11, element, j10, obj, zQ0);
            e<E> eVar = this;
            mVar2 = mVar;
            if (iA1 == 0) {
                mVar2.c();
                return k.INSTANCE.c(G.f62060a);
            }
            if (iA1 == 1) {
                return k.INSTANCE.c(G.f62060a);
            }
            if (iA1 == 2) {
                if (zQ0) {
                    mVar2.t();
                    return k.INSTANCE.a(eVar.d0());
                }
                a1 a1Var = obj instanceof a1 ? (a1) obj : null;
                if (a1Var != null) {
                    eVar.J0(a1Var, mVar2, i11);
                }
                mVar2.t();
                return k.INSTANCE.b();
            }
            if (iA1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iA1 == 4) {
                if (j10 < eVar.c0()) {
                    mVar2.c();
                }
                return k.INSTANCE.a(eVar.d0());
            }
            if (iA1 == 5) {
                mVar2.c();
            }
            this = eVar;
            element = element;
        }
    }

    protected final Throwable d0() {
        Throwable thW = W();
        return thW == null ? new ClosedSendChannelException("Channel was closed") : thW;
    }

    @Override // Za.u
    public Object e(Ca.e<? super E> eVar) {
        return K0(this, eVar);
    }

    public final void e1(long globalIndex) {
        e<E> eVar = this;
        if (eVar.s0()) {
            return;
        }
        while (eVar.U() <= globalIndex) {
            eVar = this;
        }
        int i10 = f.f14282c;
        for (int i11 = 0; i11 < i10; i11++) {
            long jU = eVar.U();
            if (jU == (4611686018427387903L & f14266g.get(eVar)) && jU == eVar.U()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f14266g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(eVar);
            if (atomicLongFieldUpdater.compareAndSet(eVar, j10, f.v(j10 & 4611686018427387903L, true))) {
                break;
            } else {
                eVar = this;
            }
        }
        while (true) {
            long jU2 = eVar.U();
            long j11 = f14266g.get(eVar);
            long j12 = j11 & 4611686018427387903L;
            boolean z10 = (4611686018427387904L & j11) != 0;
            if (jU2 == j12 && jU2 == eVar.U()) {
                break;
            }
            if (z10) {
                eVar = this;
            } else {
                eVar = this;
                f14266g.compareAndSet(eVar, j11, f.v(j12, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f14266g;
        while (true) {
            long j13 = atomicLongFieldUpdater2.get(eVar);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(eVar, j13, f.v(j13 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            eVar = this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Za.u
    public Object f() {
        m mVarR;
        long j10 = f14264e.get(this);
        long j11 = f14263d.get(this);
        if (p0(j11)) {
            return k.INSTANCE.a(W());
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            return k.INSTANCE.b();
        }
        Object obj = f.f14290k;
        m mVar = (m) a0().get(this);
        while (!this.o0()) {
            long andIncrement = b0().getAndIncrement(this);
            int i10 = f.f14281b;
            long j12 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (mVar.id != j12) {
                mVarR = this.R(j12, mVar);
                if (mVarR == null) {
                    continue;
                }
            } else {
                mVarR = mVar;
            }
            e<E> eVar = this;
            Object objY0 = eVar.Y0(mVarR, i11, andIncrement, obj);
            mVar = mVarR;
            if (objY0 == f.f14292m) {
                a1 a1Var = obj instanceof a1 ? (a1) obj : null;
                if (a1Var != null) {
                    eVar.I0(a1Var, mVar, i11);
                }
                eVar.e1(andIncrement);
                mVar.t();
                return k.INSTANCE.b();
            }
            if (objY0 != f.f14294o) {
                if (objY0 == f.f14293n) {
                    throw new IllegalStateException("unexpected");
                }
                mVar.c();
                return k.INSTANCE.c(objY0);
            }
            if (andIncrement < eVar.g0()) {
                mVar.c();
            }
            this = eVar;
        }
        return k.INSTANCE.a(this.W());
    }

    @Override // Za.v
    public boolean g(Throwable cause) {
        return K(cause, false);
    }

    public final long g0() {
        return f14263d.get(this) & 1152921504606846975L;
    }

    public final boolean i0() {
        while (true) {
            m<E> mVarR = (m) f14268i.get(this);
            long jC0 = c0();
            if (g0() <= jC0) {
                return false;
            }
            int i10 = f.f14281b;
            long j10 = jC0 / ((long) i10);
            if (mVarR.id == j10 || (mVarR = R(j10, mVarR)) != null) {
                mVarR.c();
                if (m0(mVarR, (int) (jC0 % ((long) i10)), jC0)) {
                    return true;
                }
                f14264e.compareAndSet(this, jC0, 1 + jC0);
            } else if (((m) f14268i.get(this)).id < j10) {
                return false;
            }
        }
    }

    @Override // Za.u
    public i<E> iterator() {
        return new a();
    }

    @Override // Za.v
    public boolean n() {
        return q0(f14263d.get(this));
    }

    public boolean o0() {
        return p0(f14263d.get(this));
    }

    protected boolean r0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i10 = (int) (f14263d.get(this) >> 60);
        if (i10 == 2) {
            sb2.append("closed,");
        } else if (i10 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.capacity + ',');
        sb2.append("data=[");
        int i11 = 0;
        List listN = C4423q.n(f14268i.get(this), f14267h.get(this), f14269j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (((m) obj) != f.f14280a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((m) next).id;
            do {
                Object next2 = it.next();
                long j11 = ((m) next2).id;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        m mVar = (m) next;
        long jC0 = c0();
        long jG0 = g0();
        loop2: while (true) {
            int i12 = f.f14281b;
            for (int i13 = i11; i13 < i12; i13++) {
                long j12 = (mVar.id * ((long) f.f14281b)) + ((long) i13);
                if (j12 >= jG0 && j12 >= jC0) {
                    break loop2;
                }
                Object objB = mVar.B(i13);
                Object objA = mVar.A(i13);
                if (objB instanceof InterfaceC2063n) {
                    string = (j12 >= jC0 || j12 < jG0) ? (j12 >= jG0 || j12 < jC0) ? "cont" : "send" : "receive";
                } else if (objB instanceof p078fb.b) {
                    string = (j12 >= jC0 || j12 < jG0) ? (j12 >= jG0 || j12 < jC0) ? "select" : "onSend" : "onReceive";
                } else if (objB instanceof t) {
                    string = "receiveCatching";
                } else if (objB instanceof b) {
                    string = "sendBroadcast";
                } else if (objB instanceof WaiterEB) {
                    string = "EB(" + objB + ')';
                } else if (C4448t.a(objB, f.f14285f) || C4448t.a(objB, f.f14286g)) {
                    string = "resuming_sender";
                } else {
                    if (objB != null && !C4448t.a(objB, f.f14284e) && !C4448t.a(objB, f.f14288i) && !C4448t.a(objB, f.f14287h) && !C4448t.a(objB, f.f14290k) && !C4448t.a(objB, f.f14289j) && !C4448t.a(objB, f.z())) {
                        string = objB.toString();
                    }
                }
                if (objA != null) {
                    sb2.append('(' + string + ',' + objA + "),");
                } else {
                    sb2.append(string + ',');
                }
            }
            mVar = (m) mVar.f();
            if (mVar == null) {
                break;
            }
            i11 = 0;
        }
        if (Ua.s.f1(sb2) == ',') {
            C4448t.e(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    protected void A0() {
    }

    protected void E0() {
    }

    protected void F0() {
    }
}
