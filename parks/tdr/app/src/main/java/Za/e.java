package Za;

import Xa.C0550n;
import Xa.C0554p;
import Xa.InterfaceC0546l;
import Xa.Y0;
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
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.A;
import p007cb.AbstractC0650b;
import p007cb.C0649a;
import p007cb.C0657i;
import p007cb.y;
import p007cb.z;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1344q;
import p032kotlin.jvm.internal.C1346t;
import p079za.C1965e;
import p079za.G;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\bK\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u00037\u0098\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\f\u0010\rJ6\u0010\u0013\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010 \u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!JG\u0010\"\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0011H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010%J\u001b\u0010(\u001a\u00020\u001e*\u00020\u001c2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b(\u0010)J.\u0010+\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b+\u0010,J)\u0010-\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b-\u0010\u0017J\u001d\u0010.\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0002¢\u0006\u0004\b.\u0010/J9\u00100\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b0\u00101J9\u00102\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b2\u00101J)\u00103\u001a\u00020\u001e*\u00020\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00106J-\u00108\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u0011H\u0002¢\u0006\u0004\b8\u00109J-\u0010:\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u0011H\u0002¢\u0006\u0004\b:\u00109J\u0019\u0010<\u001a\u00020\u00062\b\b\u0002\u0010;\u001a\u00020\u0011H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0002¢\u0006\u0004\b>\u00106J\u000f\u0010?\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u00106J\u000f\u0010@\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u00106J\u000f\u0010A\u001a\u00020\u0006H\u0002¢\u0006\u0004\bA\u00106J\u000f\u0010B\u001a\u00020\u0006H\u0002¢\u0006\u0004\bB\u00106J\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010C\u001a\u00020\u0011H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00062\u0006\u0010C\u001a\u00020\u0011H\u0002¢\u0006\u0004\bF\u0010=J\u0015\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bG\u0010HJ\u001d\u0010J\u001a\u00020\u00112\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bJ\u0010KJ\u001d\u0010L\u001a\u00020\u00062\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bL\u0010MJ%\u0010O\u001a\u00020\u00062\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010N\u001a\u00020\u0011H\u0002¢\u0006\u0004\bO\u0010PJ\u0013\u0010Q\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\bQ\u0010RJ\u0013\u0010S\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\bS\u0010RJ\u001b\u0010U\u001a\u00020\u0006*\u00020\u00152\u0006\u0010T\u001a\u00020\u001eH\u0002¢\u0006\u0004\bU\u0010VJ\u001f\u0010Y\u001a\u00020\u001e2\u0006\u0010W\u001a\u00020\u00112\u0006\u0010X\u001a\u00020\u001eH\u0002¢\u0006\u0004\bY\u0010ZJ-\u0010\\\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\\\u00109J-\u0010_\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b_\u0010`J-\u0010a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\ba\u0010`J5\u0010c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010b\u001a\u00020\u0011H\u0002¢\u0006\u0004\bc\u0010dJ%\u0010e\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u00112\f\u0010^\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\u0011H\u0002¢\u0006\u0004\bh\u0010=J\u0017\u0010i\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\u0011H\u0002¢\u0006\u0004\bi\u0010=JG\u0010n\u001a \u0012\u0004\u0012\u00020k\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000l\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00060j*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0004\bn\u0010oJ-\u0010r\u001a\u00020\u00062\u0006\u0010p\u001a\u00020k2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000l2\u0006\u0010q\u001a\u00020mH\u0002¢\u0006\u0004\br\u0010sJK\u0010u\u001a\u001c\u0012\u0004\u0012\u00020k\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00060t*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\bu\u0010vJA\u0010w\u001a\u001a\u0012\u0004\u0012\u00020k\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00060j*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0004\bw\u0010oJ'\u0010x\u001a\u00020\u00062\u0006\u0010p\u001a\u00020k2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010q\u001a\u00020mH\u0002¢\u0006\u0004\bx\u0010sJ\u0018\u00107\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b7\u0010\rJ\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00060l2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\by\u0010zJ\u001d\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00060l2\u0006\u0010\u000b\u001a\u00028\u0000H\u0004¢\u0006\u0004\b{\u0010zJ\u000f\u0010|\u001a\u00020\u0006H\u0014¢\u0006\u0004\b|\u00106J\u000f\u0010}\u001a\u00020\u0006H\u0014¢\u0006\u0004\b}\u00106J\u0010\u0010~\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b~\u0010\u007fJ\u0018\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000lH\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001a\u0010\u0083\u0001\u001a\u00020\u00062\u0007\u0010\u0082\u0001\u001a\u00020\u0011H\u0004¢\u0006\u0005\b\u0083\u0001\u0010=J\u0019\u0010\u0084\u0001\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u0011H\u0000¢\u0006\u0005\b\u0084\u0001\u0010=J\u001a\u0010\u0086\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0085\u0001H\u0096\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0011\u0010\u0088\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u0088\u0001\u00106J\u001c\u0010\u0089\u0001\u001a\u00020\u001e2\b\u0010p\u001a\u0004\u0018\u00010kH\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\"\u0010\u008d\u0001\u001a\u00020\u00062\u0010\u0010p\u001a\f\u0018\u00010\u008b\u0001j\u0005\u0018\u0001`\u008c\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001c\u0010\u008f\u0001\u001a\u00020\u001e2\b\u0010p\u001a\u0004\u0018\u00010kH\u0010¢\u0006\u0006\b\u008f\u0001\u0010\u008a\u0001J%\u0010\u0091\u0001\u001a\u00020\u001e2\b\u0010p\u001a\u0004\u0018\u00010k2\u0007\u0010\u0090\u0001\u001a\u00020\u001eH\u0014¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u0012\u0010\u0093\u0001\u001a\u00020\u001eH\u0000¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0013\u0010\u0096\u0001\u001a\u00030\u0095\u0001H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010OR/\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00078\u0000X\u0081\u0004¢\u0006\u0007\n\u0005\b7\u0010\u0099\u0001Rb\u0010\u009e\u0001\u001aF\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u009a\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020k\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u00060t\u0018\u00010tj\u0005\u0018\u0001`\u009b\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b\u008d\u0001\u0010\u009c\u0001\u0012\u0005\b\u009d\u0001\u00106R\u0017\u0010¡\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u0017\u0010£\u0001\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010\u0094\u0001R\u0017\u0010¦\u0001\u001a\u00020k8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¤\u0001\u0010¥\u0001R\u001a\u0010¨\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b§\u0001\u0010%R\u001a\u0010ª\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b©\u0001\u0010%R\u0016\u0010N\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010 \u0001R\u0017\u0010\u00ad\u0001\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\b¬\u0001\u0010 \u0001R\u0019\u0010¯\u0001\u001a\u0004\u0018\u00010k8DX\u0084\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¥\u0001R\u0017\u0010±\u0001\u001a\u00020k8DX\u0084\u0004¢\u0006\b\u001a\u0006\b°\u0001\u0010¥\u0001R\u0017\u0010³\u0001\u001a\u00020\u001e8TX\u0094\u0004¢\u0006\b\u001a\u0006\b²\u0001\u0010\u0094\u0001R\u001e\u0010¶\u0001\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bµ\u0001\u00106\u001a\u0006\b´\u0001\u0010\u0094\u0001R\u001d\u0010X\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\b¸\u0001\u00106\u001a\u0006\b·\u0001\u0010\u0094\u0001R\r\u0010º\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004R\r\u0010»\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004R\r\u0010¼\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004R\r\u0010½\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004R\u0019\u0010¿\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0¾\u00018\u0002X\u0082\u0004R\u0019\u0010À\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0¾\u00018\u0002X\u0082\u0004R\u0019\u0010Á\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0¾\u00018\u0002X\u0082\u0004R\u0015\u0010Â\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0¾\u00018\u0002X\u0082\u0004R\u0015\u0010Ã\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0¾\u00018\u0002X\u0082\u0004¨\u0006Ä\u0001"}, d2 = {"LZa/e;", "E", "LZa/g;", "", "capacity", "Lkotlin/Function1;", "Lza/G;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILKa/l;)V", "element", "C0", "(Ljava/lang/Object;LCa/e;)Ljava/lang/Object;", "LZa/m;", "segment", "index", "", "s", "R0", "(LZa/m;ILjava/lang/Object;JLCa/e;)Ljava/lang/Object;", "LXa/Y0;", "J0", "(LXa/Y0;LZa/m;I)V", "LXa/l;", "cont", "D0", "(Ljava/lang/Object;LXa/l;)V", "", "waiter", "", "closed", "a1", "(LZa/m;ILjava/lang/Object;JLjava/lang/Object;Z)I", "b1", "curSendersAndCloseStatus", "S0", "(J)Z", "curSenders", "G", "T0", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "r", "L0", "(LZa/m;IJLCa/e;)Ljava/lang/Object;", "I0", "B0", "(LXa/l;)V", "Y0", "(LZa/m;IJLjava/lang/Object;)Ljava/lang/Object;", "Z0", "U0", "(Ljava/lang/Object;LZa/m;I)Z", "P", "()V", "b", "W0", "(LZa/m;IJ)Z", "X0", "nAttempts", "j0", "(J)V", "l0", "w0", "v0", "u0", "N", "sendersCur", "M", "(J)LZa/m;", "L", "J", "()LZa/m;", "lastSegment", "t0", "(LZa/m;)J", "M0", "(LZa/m;)V", "sendersCounter", "I", "(LZa/m;J)V", "N0", "(LXa/Y0;)V", "O0", "receiver", "P0", "(LXa/Y0;Z)V", "sendersAndCloseStatusCur", "isClosedForReceive", "n0", "(JZ)Z", "globalIndex", "m0", "id", "startFrom", "S", "(JLZa/m;)LZa/m;", "R", "currentBufferEndCounter", "Q", "(JLZa/m;J)LZa/m;", "x0", "(JLZa/m;)V", "value", "d1", "c1", "Lkotlin/reflect/KFunction3;", "", "LZa/k;", "LCa/i;", "F", "(LKa/l;)LQa/g;", "cause", "context", "y0", "(Ljava/lang/Throwable;Ljava/lang/Object;LCa/i;)V", "Lkotlin/Function3;", "C", "(LKa/l;Ljava/lang/Object;)LKa/q;", "D", "z0", "f", "(Ljava/lang/Object;)Ljava/lang/Object;", "V0", "F0", "E0", "i", "(LCa/e;)Ljava/lang/Object;", "j", "()Ljava/lang/Object;", "globalCellIndex", "O", "e1", "LZa/i;", "iterator", "()LZa/i;", "A0", "l", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "c", "(Ljava/util/concurrent/CancellationException;)V", "H", "cancel", "K", "(Ljava/lang/Throwable;Z)Z", "i0", "()Z", "", "toString", "()Ljava/lang/String;", "a", "LKa/l;", "Lfb/b;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "LKa/q;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "onUndeliveredElementReceiveCancellationConstructor", "U", "()J", "bufferEndCounter", "s0", "isRendezvousOrUnlimited", "Z", "()Ljava/lang/Throwable;", "receiveException", "q0", "isClosedForSend0", "p0", "isClosedForReceive0", "g0", "c0", "receiversCounter", "W", "closeCause", "d0", "sendException", "r0", "isConflatedDropOldest", "n", "isClosedForSend$annotations", "isClosedForSend", "o0", "isClosedForReceive$annotations", "Lkotlinx/atomicfu/AtomicLong;", "sendersAndCloseStatus", "receivers", "bufferEnd", "completedExpandBuffersAndPauseFlag", "Lkotlinx/atomicfu/AtomicRef;", "sendSegment", "receiveSegment", "bufferEndSegment", "_closeCause", "closeHandler", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class e<E> implements g<E> {
    private static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(e.class, "sendersAndCloseStatus$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(e.class, "receivers$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(e.class, "bufferEnd$volatile");
    private static final /* synthetic */ AtomicLongFieldUpdater g = AtomicLongFieldUpdater.newUpdater(e.class, "completedExpandBuffersAndPauseFlag$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "sendSegment$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "receiveSegment$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "bufferEndSegment$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_closeCause$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater l = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Ka.l<E, G> onUndeliveredElement;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Ka.q<p016fb.b<?>, Object, Object, Ka.q<Throwable, Object, Ca.i, G>> onUndeliveredElementReceiveCancellationConstructor;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\u000e\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005H\u0096B¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\u00102\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00152\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u0012R\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\"¨\u0006$"}, d2 = {"LZa/e$a;", "LZa/i;", "LXa/Y0;", "<init>", "(LZa/e;)V", "", "g", "()Z", "LZa/m;", "segment", "", "index", "", "r", "f", "(LZa/m;IJLCa/e;)Ljava/lang/Object;", "Lza/G;", "h", "()V", "b", "(LCa/e;)Ljava/lang/Object;", "Lcb/y;", "a", "(Lcb/y;I)V", "next", "()Ljava/lang/Object;", "element", "i", "(Ljava/lang/Object;)Z", "j", "", "Ljava/lang/Object;", "receiveResult", "LXa/n;", "LXa/n;", "continuation", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private final class a implements i<E>, Y0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private Object receiveResult = f.p;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private C0550n<? super Boolean> continuation;

        public a() {
        }

        private final Object f(m<E> mVar, int i, long j, Ca.e<? super Boolean> eVar) {
            Boolean boolA;
            m mVar2;
            e<E> eVar2 = e.this;
            C0550n c0550nB = C0554p.b(Da.b.c(eVar));
            try {
                this.continuation = c0550nB;
                Object objY0 = eVar2.Y0(mVar, i, j, this);
                if (objY0 != f.m) {
                    Ka.q qVarC = null;
                    if (objY0 == f.o) {
                        if (j < eVar2.g0()) {
                            mVar.c();
                        }
                        m mVar3 = (m) e.a0().get(eVar2);
                        while (true) {
                            if (eVar2.o0()) {
                                h();
                                break;
                            }
                            long andIncrement = e.b0().getAndIncrement(eVar2);
                            int i2 = f.b;
                            long j2 = andIncrement / ((long) i2);
                            int i3 = (int) (andIncrement % ((long) i2));
                            if (mVar3.id != j2) {
                                m mVarR = eVar2.R(j2, mVar3);
                                if (mVarR != null) {
                                    mVar2 = mVarR;
                                }
                            } else {
                                mVar2 = mVar3;
                            }
                            Object objY1 = eVar2.Y0(mVar2, i3, andIncrement, this);
                            m mVar4 = mVar2;
                            if (objY1 == f.m) {
                                eVar2.I0(this, mVar4, i3);
                                break;
                            }
                            if (objY1 == f.o) {
                                if (andIncrement < eVar2.g0()) {
                                    mVar4.c();
                                }
                                mVar3 = mVar4;
                            } else {
                                if (objY1 == f.n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                mVar4.c();
                                this.receiveResult = objY1;
                                this.continuation = null;
                                boolA = p032kotlin.coroutines.jvm.internal.b.a(true);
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
                        boolA = p032kotlin.coroutines.jvm.internal.b.a(true);
                        Ka.l<E, G> lVar2 = eVar2.onUndeliveredElement;
                        if (lVar2 != null) {
                            qVarC = eVar2.C(lVar2, objY0);
                        }
                    }
                    c0550nB.m(boolA, qVarC);
                    break;
                }
                eVar2.I0(this, mVar, i);
                Object objY = c0550nB.y();
                if (objY == Da.b.f()) {
                    p032kotlin.coroutines.jvm.internal.h.c(eVar);
                }
                return objY;
            } catch (Throwable th) {
                c0550nB.N();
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
            C0550n<? super Boolean> c0550n = this.continuation;
            C1346t.c(c0550n);
            this.continuation = null;
            this.receiveResult = f.z();
            Throwable thW = e.this.W();
            if (thW == null) {
                p079za.r.Companion companion = p079za.r.INSTANCE;
                c0550n.resumeWith(p079za.r.b(Boolean.FALSE));
            } else {
                p079za.r.Companion companion2 = p079za.r.INSTANCE;
                c0550n.resumeWith(p079za.r.b(p079za.s.a(thW)));
            }
        }

        @Override // Xa.Y0
        public void a(y<?> segment, int index) {
            C0550n<? super Boolean> c0550n = this.continuation;
            if (c0550n != null) {
                c0550n.a(segment, index);
            }
        }

        @Override // Za.i
        public Object b(Ca.e<? super Boolean> eVar) throws Throwable {
            m<E> mVarR;
            boolean zG = true;
            if (this.receiveResult == f.p || this.receiveResult == f.z()) {
                e<E> eVar2 = e.this;
                m<E> mVar = (m) e.a0().get(eVar2);
                while (!eVar2.o0()) {
                    long andIncrement = e.b0().getAndIncrement(eVar2);
                    int i = f.b;
                    long j = andIncrement / ((long) i);
                    int i2 = (int) (andIncrement % ((long) i));
                    if (mVar.id != j) {
                        mVarR = eVar2.R(j, mVar);
                        if (mVarR == null) {
                            continue;
                        }
                    } else {
                        mVarR = mVar;
                    }
                    Object objY0 = eVar2.Y0(mVarR, i2, andIncrement, null);
                    if (objY0 == f.m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objY0 == f.o) {
                        if (andIncrement < eVar2.g0()) {
                            mVarR.c();
                        }
                        mVar = mVarR;
                    } else {
                        if (objY0 == f.n) {
                            return f(mVarR, i2, andIncrement, eVar);
                        }
                        mVarR.c();
                        this.receiveResult = objY0;
                    }
                }
                zG = g();
            }
            return p032kotlin.coroutines.jvm.internal.b.a(zG);
        }

        public final boolean i(E element) {
            C0550n<? super Boolean> c0550n = this.continuation;
            C1346t.c(c0550n);
            this.continuation = null;
            this.receiveResult = element;
            Boolean bool = Boolean.TRUE;
            e<E> eVar = e.this;
            Ka.l<E, G> lVar = eVar.onUndeliveredElement;
            return f.B(c0550n, bool, lVar != null ? eVar.C(lVar, element) : null);
        }

        public final void j() {
            C0550n<? super Boolean> c0550n = this.continuation;
            C1346t.c(c0550n);
            this.continuation = null;
            this.receiveResult = f.z();
            Throwable thW = e.this.W();
            if (thW == null) {
                p079za.r.Companion companion = p079za.r.INSTANCE;
                c0550n.resumeWith(p079za.r.b(Boolean.FALSE));
            } else {
                p079za.r.Companion companion2 = p079za.r.INSTANCE;
                c0550n.resumeWith(p079za.r.b(p079za.s.a(thW)));
            }
        }

        @Override // Za.i
        public E next() throws Throwable {
            E e = (E) this.receiveResult;
            if (e == f.p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.receiveResult = f.p;
            if (e != f.z()) {
                return e;
            }
            throw A.a(e.this.Z());
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001J$\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, d2 = {"LZa/e$b;", "LXa/Y0;", "Lcb/y;", "segment", "", "index", "Lza/G;", "a", "(Lcb/y;I)V", "LXa/l;", "", "b", "LXa/l;", "()LXa/l;", "cont", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private static final class b implements Y0 {
        private final /* synthetic */ C0550n<Boolean> a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final InterfaceC0546l<Boolean> cont;

        @Override // Xa.Y0
        public void a(y<?> segment, int index) {
            this.a.a(segment, index);
        }

        public final InterfaceC0546l<Boolean> b() {
            return this.cont;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    /* synthetic */ class c extends C1344q implements Ka.q<Throwable, E, Ca.i, G> {
        c(Object obj) {
            super(3, obj, e.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        public final void a(Throwable th, E e, Ca.i iVar) {
            ((e) this.receiver).z0(th, e, iVar);
        }

        @Override // Ka.q
        public /* bridge */ /* synthetic */ G invoke(Throwable th, Object obj, Ca.i iVar) {
            a(th, obj, iVar);
            return G.a;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    /* synthetic */ class d extends C1344q implements Ka.q<Throwable, k<? extends E>, Ca.i, G> {
        d(Object obj) {
            super(3, obj, e.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        public final void a(Throwable th, Object obj, Ca.i iVar) {
            ((e) this.receiver).y0(th, obj, iVar);
        }

        @Override // Ka.q
        public /* bridge */ /* synthetic */ G invoke(Throwable th, Object obj, Ca.i iVar) {
            a(th, ((k) obj).getHolder(), iVar);
            return G.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(int i2, Ka.l<? super E, G> lVar) {
        this.capacity = i2;
        this.onUndeliveredElement = lVar;
        if (i2 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i2 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = f.A(i2);
        this.completedExpandBuffersAndPauseFlag$volatile = U();
        m mVar = new m(0L, null, this, 3);
        this.sendSegment$volatile = mVar;
        this.receiveSegment$volatile = mVar;
        if (s0()) {
            mVar = f.a;
            C1346t.d(mVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = mVar;
        this.onUndeliveredElementReceiveCancellationConstructor = lVar != 0 ? new Ka.q() { // from class: Za.b
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e.G0(this.a, (p016fb.b) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = f.s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B0(InterfaceC0546l<? super E> cont) {
        p079za.r.Companion companion = p079za.r.INSTANCE;
        cont.resumeWith(p079za.r.b(p079za.s.a(Z())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Ka.q<Throwable, Object, Ca.i, G> C(final Ka.l<? super E, G> lVar, final E e2) {
        return new Ka.q() { // from class: Za.c
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return e.E(lVar, e2, (Throwable) obj, obj2, (Ca.i) obj3);
            }
        };
    }

    private final Object C0(E e2, Ca.e<? super G> eVar) {
        UndeliveredElementException undeliveredElementExceptionC;
        C0550n c0550n = new C0550n(Da.b.c(eVar), 1);
        c0550n.E();
        Ka.l<E, G> lVar = this.onUndeliveredElement;
        if (lVar == null || (undeliveredElementExceptionC = p007cb.u.c(lVar, e2, null, 2, null)) == null) {
            Throwable thD0 = d0();
            p079za.r.Companion companion = p079za.r.INSTANCE;
            c0550n.resumeWith(p079za.r.b(p079za.s.a(thD0)));
        } else {
            C1965e.a(undeliveredElementExceptionC, d0());
            p079za.r.Companion companion2 = p079za.r.INSTANCE;
            c0550n.resumeWith(p079za.r.b(p079za.s.a(undeliveredElementExceptionC)));
        }
        Object objY = c0550n.y();
        if (objY == Da.b.f()) {
            p032kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return objY == Da.b.f() ? objY : G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Qa.g<G> D(Ka.l<? super E, G> lVar) {
        return new c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D0(E element, InterfaceC0546l<? super G> cont) {
        Ka.l<E, G> lVar = this.onUndeliveredElement;
        if (lVar != null) {
            p007cb.u.a(lVar, element, cont.getContext());
        }
        Throwable thD0 = d0();
        p079za.r.Companion companion = p079za.r.INSTANCE;
        cont.resumeWith(p079za.r.b(p079za.s.a(thD0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(Ka.l lVar, Object obj, Throwable th, Object obj2, Ca.i iVar) {
        p007cb.u.a(lVar, obj, iVar);
        return G.a;
    }

    private final Qa.g<G> F(Ka.l<? super E, G> lVar) {
        return new d(this);
    }

    private final boolean G(long curSenders) {
        return curSenders < U() || curSenders < c0() + ((long) this.capacity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ka.q G0(final e eVar, final p016fb.b bVar, Object obj, final Object obj2) {
        return new Ka.q() { // from class: Za.d
            @Override // Ka.q
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return e.H0(obj2, eVar, bVar, (Throwable) obj3, obj4, (Ca.i) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(Object obj, e eVar, p016fb.b bVar, Throwable th, Object obj2, Ca.i iVar) {
        if (obj != f.z()) {
            p007cb.u.a(eVar.onUndeliveredElement, obj, bVar.getContext());
        }
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void I(m<E> lastSegment, long sendersCounter) {
        Object objB = C0657i.b(null, 1, null);
        loop0: while (lastSegment != null) {
            for (int i2 = f.b - 1; -1 < i2; i2--) {
                if ((lastSegment.id * ((long) f.b)) + ((long) i2) < sendersCounter) {
                    break loop0;
                }
                while (true) {
                    Object objB2 = lastSegment.B(i2);
                    if (objB2 != null && objB2 != f.e) {
                        if (!(objB2 instanceof WaiterEB)) {
                            if (!(objB2 instanceof Y0)) {
                                break;
                            }
                            if (lastSegment.v(i2, objB2, f.z())) {
                                objB = C0657i.c(objB, objB2);
                                lastSegment.C(i2, true);
                                break;
                            }
                        } else {
                            if (lastSegment.v(i2, objB2, f.z())) {
                                objB = C0657i.c(objB, ((WaiterEB) objB2).waiter);
                                lastSegment.C(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (lastSegment.v(i2, objB2, f.z())) {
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
                N0((Y0) objB);
                return;
            }
            C1346t.d(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                N0((Y0) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I0(Y0 y0, m<E> mVar, int i2) {
        F0();
        y0.a(mVar, i2);
    }

    private final m<E> J() {
        Object obj = j.get(this);
        m mVar = (m) h.get(this);
        if (mVar.id > ((m) obj).id) {
            obj = mVar;
        }
        m mVar2 = (m) i.get(this);
        if (mVar2.id > ((m) obj).id) {
            obj = mVar2;
        }
        return (m) C0649a.b((AbstractC0650b) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J0(Y0 y0, m<E> mVar, int i2) {
        y0.a(mVar, i2 + f.b);
    }

    static /* synthetic */ <E> Object K0(e<E> eVar, Ca.e<? super E> eVar2) throws Throwable {
        m<E> mVar;
        m<E> mVar2 = (m) a0().get(eVar);
        while (!eVar.o0()) {
            long andIncrement = b0().getAndIncrement(eVar);
            int i2 = f.b;
            long j2 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (mVar2.id != j2) {
                m<E> mVarR = eVar.R(j2, mVar2);
                if (mVarR == null) {
                    continue;
                } else {
                    mVar = mVarR;
                }
            } else {
                mVar = mVar2;
            }
            e<E> eVar3 = eVar;
            Object objY0 = eVar3.Y0(mVar, i3, andIncrement, null);
            if (objY0 == f.m) {
                throw new IllegalStateException("unexpected");
            }
            if (objY0 != f.o) {
                if (objY0 == f.n) {
                    return eVar3.L0(mVar, i3, andIncrement, eVar2);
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

    private final Object L0(m<E> mVar, int i2, long j2, Ca.e<? super E> eVar) {
        Ka.q qVar;
        m mVar2;
        C0550n c0550nB = C0554p.b(Da.b.c(eVar));
        try {
            Object objY0 = Y0(mVar, i2, j2, c0550nB);
            if (objY0 != f.m) {
                if (objY0 == f.o) {
                    if (j2 < g0()) {
                        mVar.c();
                    }
                    m mVar3 = (m) a0().get(this);
                    while (true) {
                        if (o0()) {
                            B0(c0550nB);
                            break;
                        }
                        long andIncrement = b0().getAndIncrement(this);
                        int i3 = f.b;
                        long j3 = andIncrement / ((long) i3);
                        int i4 = (int) (andIncrement % ((long) i3));
                        if (mVar3.id != j3) {
                            m mVarR = R(j3, mVar3);
                            if (mVarR != null) {
                                mVar2 = mVarR;
                            }
                        } else {
                            mVar2 = mVar3;
                        }
                        objY0 = Y0(mVar2, i4, andIncrement, c0550nB);
                        m mVar4 = mVar2;
                        if (objY0 == f.m) {
                            C0550n c0550n = c0550nB != null ? c0550nB : null;
                            if (c0550n == null) {
                                break;
                            }
                            I0(c0550n, mVar4, i4);
                            break;
                        }
                        if (objY0 == f.o) {
                            if (andIncrement < g0()) {
                                mVar4.c();
                            }
                            mVar3 = mVar4;
                        } else {
                            if (objY0 == f.n) {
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
                c0550nB.m(objY0, qVar);
                break;
            }
            I0(c0550nB, mVar, i2);
            Object objY = c0550nB.y();
            if (objY == Da.b.f()) {
                p032kotlin.coroutines.jvm.internal.h.c(eVar);
            }
            return objY;
        } catch (Throwable th) {
            c0550nB.N();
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
        Object objB = C0657i.b(null, 1, null);
        loop0: do {
            for (int i2 = f.b - 1; -1 < i2; i2--) {
                long j2 = (lastSegment.id * ((long) f.b)) + ((long) i2);
                while (true) {
                    Object objB2 = lastSegment.B(i2);
                    if (objB2 == f.i) {
                        break loop0;
                    }
                    if (objB2 != f.d) {
                        if (objB2 != f.e && objB2 != null) {
                            if (!(objB2 instanceof Y0) && !(objB2 instanceof WaiterEB)) {
                                if (objB2 != f.g && objB2 != f.f) {
                                    if (objB2 != f.g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j2 < c0()) {
                                    break loop0;
                                }
                                Y0 y0 = objB2 instanceof WaiterEB ? ((WaiterEB) objB2).waiter : (Y0) objB2;
                                if (lastSegment.v(i2, objB2, f.z())) {
                                    if (lVar != null) {
                                        undeliveredElementExceptionB = p007cb.u.b(lVar, lastSegment.A(i2), undeliveredElementExceptionB);
                                    }
                                    objB = C0657i.c(objB, y0);
                                    lastSegment.w(i2);
                                    lastSegment.t();
                                    break;
                                }
                            }
                        } else {
                            if (lastSegment.v(i2, objB2, f.z())) {
                                lastSegment.t();
                                break;
                            }
                        }
                    } else {
                        if (j2 < c0()) {
                            break loop0;
                        }
                        if (lastSegment.v(i2, objB2, f.z())) {
                            if (lVar != null) {
                                undeliveredElementExceptionB = p007cb.u.b(lVar, lastSegment.A(i2), undeliveredElementExceptionB);
                            }
                            lastSegment.w(i2);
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
                C1346t.d(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
                ArrayList arrayList = (ArrayList) objB;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    O0((Y0) arrayList.get(size));
                }
            } else {
                O0((Y0) objB);
            }
        }
        if (undeliveredElementExceptionB != null) {
            throw undeliveredElementExceptionB;
        }
    }

    private final void N() {
        n();
    }

    private final void N0(Y0 y0) {
        P0(y0, true);
    }

    private final void O0(Y0 y0) {
        P0(y0, false);
    }

    private final void P() {
        e<E> eVar;
        if (s0()) {
            return;
        }
        m<E> mVar = (m) j.get(this);
        while (true) {
            long andIncrement = f.getAndIncrement(this);
            int i2 = f.b;
            long j2 = andIncrement / ((long) i2);
            if (this.g0() <= andIncrement) {
                if (mVar.id < j2 && mVar.f() != 0) {
                    this.x0(j2, mVar);
                }
                k0(this, 0L, 1, null);
                return;
            }
            if (mVar.id != j2) {
                eVar = this;
                m<E> mVarQ = eVar.Q(j2, mVar, andIncrement);
                if (mVarQ == null) {
                    continue;
                } else {
                    mVar = mVarQ;
                }
                this = eVar;
            } else {
                eVar = this;
            }
            if (eVar.W0(mVar, (int) (andIncrement % ((long) i2)), andIncrement)) {
                k0(eVar, 0L, 1, null);
                return;
            } else {
                k0(eVar, 0L, 1, null);
                this = eVar;
            }
        }
    }

    private final void P0(Y0 y0, boolean z) {
        if (y0 instanceof b) {
            InterfaceC0546l<Boolean> interfaceC0546lB = ((b) y0).b();
            p079za.r.Companion companion = p079za.r.INSTANCE;
            interfaceC0546lB.resumeWith(p079za.r.b(Boolean.FALSE));
            return;
        }
        if (y0 instanceof InterfaceC0546l) {
            Ca.e eVar = (Ca.e) y0;
            p079za.r.Companion companion2 = p079za.r.INSTANCE;
            eVar.resumeWith(p079za.r.b(p079za.s.a(z ? Z() : d0())));
        } else if (y0 instanceof t) {
            C0550n<k<? extends E>> c0550n = ((t) y0).cont;
            p079za.r.Companion companion3 = p079za.r.INSTANCE;
            c0550n.resumeWith(p079za.r.b(k.b(k.INSTANCE.a(W()))));
        } else if (y0 instanceof a) {
            ((a) y0).j();
        } else {
            if (y0 instanceof p016fb.b) {
                ((p016fb.b) y0).d(this, f.z());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + y0).toString());
        }
    }

    private final m<E> Q(long id, m<E> startFrom, long currentBufferEndCounter) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
        Ka.p pVar = (Ka.p) f.y();
        loop0: while (true) {
            objC = C0649a.c(startFrom, id, pVar);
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
        long j2 = mVar.id;
        int i2 = f.b;
        if (f.compareAndSet(this, currentBufferEndCounter + 1, j2 * ((long) i2))) {
            j0((mVar.id * ((long) i2)) - currentBufferEndCounter);
        } else {
            k0(this, 0L, 1, null);
        }
        return null;
    }

    static /* synthetic */ <E> Object Q0(e<E> eVar, E e2, Ca.e<? super G> eVar2) {
        m<E> mVar;
        m<E> mVar2 = (m) e0().get(eVar);
        while (true) {
            long andIncrement = f0().getAndIncrement(eVar);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zQ0 = eVar.q0(andIncrement);
            int i2 = f.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (mVar2.id != j3) {
                m<E> mVarS = eVar.S(j3, mVar2);
                if (mVarS != null) {
                    mVar = mVarS;
                } else if (zQ0) {
                    Object objC0 = eVar.C0(e2, eVar2);
                    if (objC0 != Da.b.f()) {
                        break;
                    }
                    return objC0;
                }
            } else {
                mVar = mVar2;
            }
            e<E> eVar3 = eVar;
            E e3 = e2;
            int iA1 = eVar3.a1(mVar, i3, e3, j2, null, zQ0);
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
                    Object objC1 = eVar3.C0(e3, eVar2);
                    if (objC1 != Da.b.f()) {
                        break;
                    }
                    return objC1;
                }
                if (iA1 == 3) {
                    Object objR0 = eVar3.R0(mVar, i3, e3, j2, eVar2);
                    if (objR0 != Da.b.f()) {
                        break;
                    }
                    return objR0;
                }
                if (iA1 == 4) {
                    if (j2 < eVar3.c0()) {
                        mVar.c();
                    }
                    Object objC2 = eVar3.C0(e3, eVar2);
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
                e2 = e3;
            } else {
                break;
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m<E> R(long id, m<E> startFrom) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
        Ka.p pVar = (Ka.p) f.y();
        loop0: while (true) {
            objC = C0649a.c(startFrom, id, pVar);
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
            if (startFrom.id * ((long) f.b) < g0()) {
                startFrom.c();
            }
            return null;
        }
        m<E> mVar = (m) z.b(objC);
        if (!s0() && id <= U() / ((long) f.b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = j;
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
        long j2 = mVar.id;
        if (j2 <= id) {
            return mVar;
        }
        int i2 = f.b;
        c1(j2 * ((long) i2));
        if (mVar.id * ((long) i2) < g0()) {
            mVar.c();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:65:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0105  */
    private final Object R0(m<E> mVar, int i2, E e2, long j2, Ca.e<? super G> eVar) {
        Object objB;
        Object objY;
        C0550n c0550nB = C0554p.b(Da.b.c(eVar));
        try {
            int iA1 = a1(mVar, i2, e2, j2, c0550nB, false);
            if (iA1 == 0) {
                mVar.c();
                p079za.r.Companion companion = p079za.r.INSTANCE;
                objB = p079za.r.b(G.a);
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
                                long j3 = 1152921504606846975L & andIncrement;
                                boolean zQ0 = q0(andIncrement);
                                int i3 = f.b;
                                long j4 = j3 / ((long) i3);
                                int i4 = (int) (j3 % ((long) i3));
                                if (mVar2.id != j4) {
                                    m mVarS = S(j4, mVar2);
                                    if (mVarS != null) {
                                        mVar2 = mVarS;
                                    } else if (zQ0) {
                                    }
                                }
                                int iA2 = a1(mVar2, i4, e2, j3, c0550nB, zQ0);
                                if (iA2 == 0) {
                                    mVar2.c();
                                    p079za.r.Companion companion2 = p079za.r.INSTANCE;
                                    objB = p079za.r.b(G.a);
                                } else if (iA2 == 1) {
                                    p079za.r.Companion companion3 = p079za.r.INSTANCE;
                                    objB = p079za.r.b(G.a);
                                } else if (iA2 == 2) {
                                    if (!zQ0) {
                                        C0550n c0550n = c0550nB != null ? c0550nB : null;
                                        if (c0550n == null) {
                                            break;
                                        }
                                        J0(c0550n, mVar2, i4);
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
                                    } else if (j3 < c0()) {
                                        mVar2.c();
                                    }
                                }
                            }
                        } else if (j2 < c0()) {
                            mVar.c();
                        }
                        D0(e2, c0550nB);
                        break;
                    } else {
                        J0(c0550nB, mVar, i2);
                    }
                    objY = c0550nB.y();
                    if (objY == Da.b.f()) {
                        p032kotlin.coroutines.jvm.internal.h.c(eVar);
                    }
                    if (objY == Da.b.f()) {
                        return objY;
                    }
                    return G.a;
                }
                p079za.r.Companion companion4 = p079za.r.INSTANCE;
                objB = p079za.r.b(G.a);
            }
            c0550nB.resumeWith(objB);
            objY = c0550nB.y();
            if (objY == Da.b.f()) {
                p032kotlin.coroutines.jvm.internal.h.c(eVar);
            }
            if (objY == Da.b.f()) {
                return objY;
            }
            return G.a;
        } catch (Throwable th) {
            c0550nB.N();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m<E> S(long id, m<E> startFrom) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
        Ka.p pVar = (Ka.p) f.y();
        loop0: while (true) {
            objC = C0649a.c(startFrom, id, pVar);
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
            if (startFrom.id * ((long) f.b) < c0()) {
                startFrom.c();
            }
            return null;
        }
        m<E> mVar = (m) z.b(objC);
        long j2 = mVar.id;
        if (j2 <= id) {
            return mVar;
        }
        int i2 = f.b;
        d1(j2 * ((long) i2));
        if (mVar.id * ((long) i2) < c0()) {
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

    private final boolean T0(Object obj, E e2) {
        if (obj instanceof p016fb.b) {
            return ((p016fb.b) obj).d(this, e2);
        }
        if (obj instanceof t) {
            C1346t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            C0550n<k<? extends E>> c0550n = ((t) obj).cont;
            k kVarB = k.b(k.INSTANCE.c(e2));
            Ka.l<E, G> lVar = this.onUndeliveredElement;
            return f.B(c0550n, kVarB, (Ka.q) (lVar != null ? F(lVar) : null));
        }
        if (obj instanceof a) {
            C1346t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(e2);
        }
        if (obj instanceof InterfaceC0546l) {
            C1346t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC0546l interfaceC0546l = (InterfaceC0546l) obj;
            Ka.l<E, G> lVar2 = this.onUndeliveredElement;
            return f.B(interfaceC0546l, e2, (Ka.q) (lVar2 != null ? D(lVar2) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    private final long U() {
        return f.get(this);
    }

    private final boolean U0(Object obj, m<E> mVar, int i2) {
        if (obj instanceof InterfaceC0546l) {
            C1346t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return f.C((InterfaceC0546l) obj, G.a, null, 2, null);
        }
        if (obj instanceof p016fb.b) {
            C1346t.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            p016fb.d dVarG = ((p016fb.a) obj).g(this, G.a);
            if (dVarG == p016fb.d.REREGISTER) {
                mVar.w(i2);
            }
            return dVarG == p016fb.d.SUCCESSFUL;
        }
        if (obj instanceof b) {
            return f.C(((b) obj).b(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    private final boolean W0(m<E> segment, int index, long b2) {
        Object objB = segment.B(index);
        if (!(objB instanceof Y0) || b2 < e.get(this) || !segment.v(index, objB, f.g)) {
            return X0(segment, index, b2);
        }
        if (U0(objB, segment, index)) {
            segment.F(index, f.d);
            return true;
        }
        segment.F(index, f.j);
        segment.C(index, false);
        return false;
    }

    private final boolean X0(m<E> segment, int index, long b2) {
        while (true) {
            Object objB = segment.B(index);
            if (objB instanceof Y0) {
                if (b2 < e.get(this)) {
                    if (segment.v(index, objB, new WaiterEB((Y0) objB))) {
                        return true;
                    }
                } else if (segment.v(index, objB, f.g)) {
                    if (U0(objB, segment, index)) {
                        segment.F(index, f.d);
                        return true;
                    }
                    segment.F(index, f.j);
                    segment.C(index, false);
                    return false;
                }
            } else {
                if (objB == f.j) {
                    return false;
                }
                if (objB == null) {
                    if (segment.v(index, objB, f.e)) {
                        return true;
                    }
                } else {
                    if (objB == f.d || objB == f.h || objB == f.i || objB == f.k || objB == f.z()) {
                        return true;
                    }
                    if (objB != f.f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objB).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Y0(m<E> segment, int index, long r, Object waiter) {
        Object objB = segment.B(index);
        if (objB == null) {
            if (r >= (d.get(this) & 1152921504606846975L)) {
                if (waiter == null) {
                    return f.n;
                }
                if (segment.v(index, objB, waiter)) {
                    P();
                    return f.m;
                }
            }
        } else if (objB == f.d && segment.v(index, objB, f.i)) {
            P();
            return segment.D(index);
        }
        return Z0(segment, index, r, waiter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable Z() {
        Throwable thW = W();
        return thW == null ? new ClosedReceiveChannelException("Channel was closed") : thW;
    }

    private final Object Z0(m<E> segment, int index, long r, Object waiter) {
        while (true) {
            Object objB = segment.B(index);
            if (objB == null || objB == f.e) {
                if (r < (d.get(this) & 1152921504606846975L)) {
                    if (segment.v(index, objB, f.h)) {
                        P();
                        return f.o;
                    }
                } else {
                    if (waiter == null) {
                        return f.n;
                    }
                    if (segment.v(index, objB, waiter)) {
                        P();
                        return f.m;
                    }
                }
            } else {
                if (objB != f.d) {
                    if (objB != f.j && objB != f.h) {
                        if (objB == f.z()) {
                            P();
                            return f.o;
                        }
                        if (objB != f.g && segment.v(index, objB, f.f)) {
                            boolean z = objB instanceof WaiterEB;
                            if (z) {
                                objB = ((WaiterEB) objB).waiter;
                            }
                            if (U0(objB, segment, index)) {
                                segment.F(index, f.i);
                                P();
                                return segment.D(index);
                            }
                            segment.F(index, f.j);
                            segment.C(index, false);
                            if (z) {
                                P();
                            }
                            return f.o;
                        }
                    }
                    return f.o;
                }
                if (segment.v(index, objB, f.i)) {
                    P();
                    return segment.D(index);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater a0() {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a1(m<E> segment, int index, E element, long s, Object waiter, boolean closed) {
        segment.G(index, element);
        if (closed) {
            return b1(segment, index, element, s, waiter, closed);
        }
        Object objB = segment.B(index);
        if (objB == null) {
            if (G(s)) {
                if (segment.v(index, null, f.d)) {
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
        } else if (objB instanceof Y0) {
            segment.w(index);
            if (T0(objB, element)) {
                segment.F(index, f.i);
                E0();
                return 0;
            }
            if (segment.x(index, f.k) == f.k) {
                return 5;
            }
            segment.C(index, true);
            return 5;
        }
        return b1(segment, index, element, s, waiter, closed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater b0() {
        return e;
    }

    private final int b1(m<E> segment, int index, E element, long s, Object waiter, boolean closed) {
        while (true) {
            Object objB = segment.B(index);
            if (objB == null) {
                if (!G(s) || closed) {
                    if (closed) {
                        if (segment.v(index, null, f.j)) {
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
                } else if (segment.v(index, null, f.d)) {
                    return 1;
                }
            } else {
                if (objB != f.e) {
                    if (objB == f.k) {
                        segment.w(index);
                        return 5;
                    }
                    if (objB == f.h) {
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
                        segment.F(index, f.i);
                        E0();
                        return 0;
                    }
                    if (segment.x(index, f.k) != f.k) {
                        segment.C(index, true);
                    }
                    return 5;
                }
                if (segment.v(index, objB, f.d)) {
                    return 1;
                }
            }
        }
    }

    private final void c1(long value) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = e;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if (j2 >= value) {
                return;
            }
            e<E> eVar = this;
            long j3 = value;
            if (e.compareAndSet(eVar, j2, j3)) {
                return;
            }
            this = eVar;
            value = j3;
        }
    }

    private final void d1(long value) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            long j3 = 1152921504606846975L & j2;
            if (j3 >= value) {
                return;
            }
            e<E> eVar = this;
            if (d.compareAndSet(eVar, j2, f.w(j3, (int) (j2 >> 60)))) {
                return;
            } else {
                this = eVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater e0() {
        return h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater f0() {
        return d;
    }

    private final void j0(long nAttempts) {
        if ((g.addAndGet(this, nAttempts) & 4611686018427387904L) != 0) {
            while ((g.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    static /* synthetic */ void k0(e eVar, long j2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i2 & 1) != 0) {
            j2 = 1;
        }
        eVar.j0(j2);
    }

    private final void l0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, obj == null ? f.q : f.r));
        if (obj == null) {
            return;
        }
        ((Ka.l) obj).invoke(W());
    }

    private final boolean m0(m<E> segment, int index, long globalIndex) {
        Object objB;
        do {
            objB = segment.B(index);
            if (objB != null && objB != f.e) {
                if (objB == f.d) {
                    return true;
                }
                if (objB == f.j || objB == f.z() || objB == f.i || objB == f.h) {
                    return false;
                }
                if (objB == f.g) {
                    return true;
                }
                return objB != f.f && globalIndex == c0();
            }
        } while (!segment.v(index, objB, f.h));
        P();
        return false;
    }

    private final boolean n0(long sendersAndCloseStatusCur, boolean isClosedForReceive) {
        int i2 = (int) (sendersAndCloseStatusCur >> 60);
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        if (i2 == 2) {
            M(sendersAndCloseStatusCur & 1152921504606846975L);
            return (isClosedForReceive && i0()) ? false : true;
        }
        if (i2 == 3) {
            L(sendersAndCloseStatusCur & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i2).toString());
    }

    private final boolean p0(long j2) {
        return n0(j2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q0(long j2) {
        return n0(j2, false);
    }

    private final boolean s0() {
        long jU = U();
        return jU == 0 || jU == Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long t0(m<E> lastSegment) {
        do {
            int i2 = f.b;
            while (true) {
                i2--;
                if (-1 < i2) {
                    long j2 = (lastSegment.id * ((long) f.b)) + ((long) i2);
                    if (j2 >= c0()) {
                        while (true) {
                            Object objB = lastSegment.B(i2);
                            if (objB != null && objB != f.e) {
                                if (objB != f.d) {
                                    break;
                                }
                                return j2;
                            }
                            if (lastSegment.v(i2, objB, f.z())) {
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
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if (((int) (j2 >> 60)) != 0) {
                return;
            }
            e<E> eVar = this;
            if (atomicLongFieldUpdater.compareAndSet(eVar, j2, f.w(1152921504606846975L & j2, 1))) {
                return;
            } else {
                this = eVar;
            }
        }
    }

    private final void v0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            e<E> eVar = this;
            if (atomicLongFieldUpdater.compareAndSet(eVar, j2, f.w(1152921504606846975L & j2, 3))) {
                return;
            } else {
                this = eVar;
            }
        }
    }

    private final void w0() {
        long jW;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            int i2 = (int) (j2 >> 60);
            if (i2 == 0) {
                jW = f.w(1152921504606846975L & j2, 2);
            } else if (i2 != 1) {
                return;
            } else {
                jW = f.w(1152921504606846975L & j2, 3);
            }
            e<E> eVar = this;
            if (atomicLongFieldUpdater.compareAndSet(eVar, j2, jW)) {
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
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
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
        C1346t.c(lVar);
        Object objF = k.f(element);
        C1346t.c(objF);
        p007cb.u.a(lVar, objF, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0(Throwable cause, E element, Ca.i context) {
        Ka.l<E, G> lVar = this.onUndeliveredElement;
        C1346t.c(lVar);
        p007cb.u.a(lVar, element, context);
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
        boolean zA = androidx.concurrent.futures.b.a(k, this, f.s, cause);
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
        m<E> mVar2 = (m) i.get(this);
        while (true) {
            long j2 = e.get(this);
            if (globalCellIndex < Math.max(((long) this.capacity) + j2, this.U())) {
                return;
            }
            e<E> eVar = this;
            this = eVar;
            if (e.compareAndSet(eVar, j2, 1 + j2)) {
                int i2 = f.b;
                long j3 = j2 / ((long) i2);
                int i3 = (int) (j2 % ((long) i2));
                if (mVar2.id != j3) {
                    m<E> mVarR = this.R(j3, mVar2);
                    if (mVarR != null) {
                        mVar = mVarR;
                    }
                } else {
                    mVar = mVar2;
                }
                Object objY0 = this.Y0(mVar, i3, j2, null);
                if (objY0 != f.o) {
                    mVar.c();
                    Ka.l<E, G> lVar = this.onUndeliveredElement;
                    if (lVar != null && (undeliveredElementExceptionC = p007cb.u.c(lVar, objY0, null, 2, null)) != null) {
                        throw undeliveredElementExceptionC;
                    }
                } else if (j2 < this.g0()) {
                    mVar.c();
                }
                mVar2 = mVar;
            }
        }
    }

    protected final Object V0(E element) {
        m mVarS;
        Object obj = f.d;
        m mVar = (m) e0().get(this);
        while (true) {
            long andIncrement = f0().getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zQ0 = this.q0(andIncrement);
            int i2 = f.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (mVar.id != j3) {
                mVarS = this.S(j3, mVar);
                if (mVarS == null) {
                    if (zQ0) {
                        return k.INSTANCE.a(this.d0());
                    }
                }
            } else {
                mVarS = mVar;
            }
            E e2 = element;
            int iA1 = this.a1(mVarS, i3, e2, j2, obj, zQ0);
            e<E> eVar = this;
            mVar = mVarS;
            if (iA1 == 0) {
                mVar.c();
                return k.INSTANCE.c(G.a);
            }
            if (iA1 == 1) {
                return k.INSTANCE.c(G.a);
            }
            if (iA1 == 2) {
                if (zQ0) {
                    mVar.t();
                    return k.INSTANCE.a(eVar.d0());
                }
                Y0 y0 = obj instanceof Y0 ? (Y0) obj : null;
                if (y0 != null) {
                    eVar.J0(y0, mVar, i3);
                }
                eVar.O((mVar.id * ((long) i2)) + ((long) i3));
                return k.INSTANCE.c(G.a);
            }
            if (iA1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iA1 == 4) {
                if (j2 < eVar.c0()) {
                    mVar.c();
                }
                return k.INSTANCE.a(eVar.d0());
            }
            if (iA1 == 5) {
                mVar.c();
            }
            this = eVar;
            element = e2;
        }
    }

    protected final Throwable W() {
        return (Throwable) k.get(this);
    }

    @Override // Za.v
    public Object b(E e2, Ca.e<? super G> eVar) {
        return Q0(this, e2, eVar);
    }

    @Override // Za.u
    public final void c(CancellationException cause) {
        H(cause);
    }

    public final long c0() {
        return e.get(this);
    }

    protected final Throwable d0() {
        Throwable thW = W();
        return thW == null ? new ClosedSendChannelException("Channel was closed") : thW;
    }

    public final void e1(long globalIndex) {
        e<E> eVar = this;
        if (eVar.s0()) {
            return;
        }
        while (eVar.U() <= globalIndex) {
            eVar = this;
        }
        int i2 = f.c;
        for (int i3 = 0; i3 < i2; i3++) {
            long jU = eVar.U();
            if (jU == (4611686018427387903L & g.get(eVar)) && jU == eVar.U()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(eVar);
            if (atomicLongFieldUpdater.compareAndSet(eVar, j2, f.v(j2 & 4611686018427387903L, true))) {
                break;
            } else {
                eVar = this;
            }
        }
        while (true) {
            long jU2 = eVar.U();
            long j3 = g.get(eVar);
            long j4 = j3 & 4611686018427387903L;
            boolean z = (4611686018427387904L & j3) != 0;
            if (jU2 == j4 && jU2 == eVar.U()) {
                break;
            }
            if (z) {
                eVar = this;
            } else {
                eVar = this;
                g.compareAndSet(eVar, j3, f.v(j4, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = g;
        while (true) {
            long j5 = atomicLongFieldUpdater2.get(eVar);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(eVar, j5, f.v(j5 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            eVar = this;
        }
    }

    @Override // Za.v
    public Object f(E element) {
        m mVar;
        if (S0(d.get(this))) {
            return k.INSTANCE.b();
        }
        Object obj = f.j;
        m mVar2 = (m) e0().get(this);
        while (true) {
            long andIncrement = f0().getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zQ0 = this.q0(andIncrement);
            int i2 = f.b;
            long j3 = j2 / ((long) i2);
            int i3 = (int) (j2 % ((long) i2));
            if (mVar2.id != j3) {
                m mVarS = this.S(j3, mVar2);
                if (mVarS != null) {
                    mVar = mVarS;
                } else if (zQ0) {
                    return k.INSTANCE.a(this.d0());
                }
            } else {
                mVar = mVar2;
            }
            int iA1 = this.a1(mVar, i3, element, j2, obj, zQ0);
            e<E> eVar = this;
            mVar2 = mVar;
            if (iA1 == 0) {
                mVar2.c();
                return k.INSTANCE.c(G.a);
            }
            if (iA1 == 1) {
                return k.INSTANCE.c(G.a);
            }
            if (iA1 == 2) {
                if (zQ0) {
                    mVar2.t();
                    return k.INSTANCE.a(eVar.d0());
                }
                Y0 y0 = obj instanceof Y0 ? (Y0) obj : null;
                if (y0 != null) {
                    eVar.J0(y0, mVar2, i3);
                }
                mVar2.t();
                return k.INSTANCE.b();
            }
            if (iA1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iA1 == 4) {
                if (j2 < eVar.c0()) {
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

    public final long g0() {
        return d.get(this) & 1152921504606846975L;
    }

    @Override // Za.u
    public Object i(Ca.e<? super E> eVar) {
        return K0(this, eVar);
    }

    public final boolean i0() {
        while (true) {
            m<E> mVarR = (m) i.get(this);
            long jC0 = c0();
            if (g0() <= jC0) {
                return false;
            }
            int i2 = f.b;
            long j2 = jC0 / ((long) i2);
            if (mVarR.id == j2 || (mVarR = R(j2, mVarR)) != null) {
                mVarR.c();
                if (m0(mVarR, (int) (jC0 % ((long) i2)), jC0)) {
                    return true;
                }
                e.compareAndSet(this, jC0, 1 + jC0);
            } else if (((m) i.get(this)).id < j2) {
                return false;
            }
        }
    }

    @Override // Za.u
    public i<E> iterator() {
        return new a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Za.u
    public Object j() {
        m mVarR;
        long j2 = e.get(this);
        long j3 = d.get(this);
        if (p0(j3)) {
            return k.INSTANCE.a(W());
        }
        if (j2 >= (j3 & 1152921504606846975L)) {
            return k.INSTANCE.b();
        }
        Object obj = f.k;
        m mVar = (m) a0().get(this);
        while (!this.o0()) {
            long andIncrement = b0().getAndIncrement(this);
            int i2 = f.b;
            long j4 = andIncrement / ((long) i2);
            int i3 = (int) (andIncrement % ((long) i2));
            if (mVar.id != j4) {
                mVarR = this.R(j4, mVar);
                if (mVarR == null) {
                    continue;
                }
            } else {
                mVarR = mVar;
            }
            e<E> eVar = this;
            Object objY0 = eVar.Y0(mVarR, i3, andIncrement, obj);
            mVar = mVarR;
            if (objY0 == f.m) {
                Y0 y0 = obj instanceof Y0 ? (Y0) obj : null;
                if (y0 != null) {
                    eVar.I0(y0, mVar, i3);
                }
                eVar.e1(andIncrement);
                mVar.t();
                return k.INSTANCE.b();
            }
            if (objY0 != f.o) {
                if (objY0 == f.n) {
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
    public boolean l(Throwable cause) {
        return K(cause, false);
    }

    @Override // Za.v
    public boolean n() {
        return q0(d.get(this));
    }

    public boolean o0() {
        return p0(d.get(this));
    }

    protected boolean r0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i2 = (int) (d.get(this) >> 60);
        if (i2 == 2) {
            sb2.append("closed,");
        } else if (i2 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.capacity + ',');
        sb2.append("data=[");
        int i3 = 0;
        List listN = C1321q.n(i.get(this), h.get(this), j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (((m) obj) != f.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((m) next).id;
            do {
                Object next2 = it.next();
                long j3 = ((m) next2).id;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        m mVar = (m) next;
        long jC0 = c0();
        long jG0 = g0();
        loop2: while (true) {
            int i4 = f.b;
            for (int i5 = i3; i5 < i4; i5++) {
                long j4 = (mVar.id * ((long) f.b)) + ((long) i5);
                if (j4 >= jG0 && j4 >= jC0) {
                    break loop2;
                }
                Object objB = mVar.B(i5);
                Object objA = mVar.A(i5);
                if (objB instanceof InterfaceC0546l) {
                    string = (j4 >= jC0 || j4 < jG0) ? (j4 >= jG0 || j4 < jC0) ? "cont" : "send" : "receive";
                } else if (objB instanceof p016fb.b) {
                    string = (j4 >= jC0 || j4 < jG0) ? (j4 >= jG0 || j4 < jC0) ? "select" : "onSend" : "onReceive";
                } else if (objB instanceof t) {
                    string = "receiveCatching";
                } else if (objB instanceof b) {
                    string = "sendBroadcast";
                } else if (objB instanceof WaiterEB) {
                    string = "EB(" + objB + ')';
                } else if (C1346t.a(objB, f.f) || C1346t.a(objB, f.g)) {
                    string = "resuming_sender";
                } else {
                    if (objB != null && !C1346t.a(objB, f.e) && !C1346t.a(objB, f.i) && !C1346t.a(objB, f.h) && !C1346t.a(objB, f.k) && !C1346t.a(objB, f.j) && !C1346t.a(objB, f.z())) {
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
            i3 = 0;
        }
        if (Ua.s.f1(sb2) == ',') {
            C1346t.e(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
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
