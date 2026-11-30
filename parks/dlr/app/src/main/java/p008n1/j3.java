package p008n1;

import a2.m;
import a2.s;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.collection.a1;
import androidx.collection.b1;
import androidx.collection.f1;
import androidx.collection.g1;
import androidx.collection.h1;
import androidx.collection.i1;
import androidx.collection.q0;
import androidx.collection.t0;
import androidx.collection.u0;
import androidx.compose.runtime.snapshots.g;
import androidx.compose.runtime.snapshots.h;
import androidx.compose.runtime.snapshots.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q1.a;
import v1.e0;
import v1.k0;
import v1.l0;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Ö\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 Ú\u00012\u00020\u0001:\u0004{eQKB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010 J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b#\u0010 J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b$\u0010 J\u0010\u0010%\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b%\u0010&JN\u00101\u001a\u00020\u00072<\u00100\u001a8\b\u0001\u0012\u0004\u0012\u00020(\u0012\u0013\u0012\u00110)¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070-\u0012\u0006\u0012\u0004\u0018\u00010.0'¢\u0006\u0002\b/H\u0082@¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b3\u0010 J)\u00106\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001e\u001a\u00020\u00132\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020.\u0018\u000104H\u0002¢\u0006\u0004\b6\u00107J3\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00130\u00182\f\u00109\u001a\b\u0012\u0004\u0012\u0002080\u00182\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020.\u0018\u000104H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010\u001dJ#\u0010>\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00070=2\u0006\u0010\u001e\u001a\u00020\u0013H\u0002¢\u0006\u0004\b>\u0010?J3\u0010@\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00070=2\u0006\u0010\u001e\u001a\u00020\u00132\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020.\u0018\u000104H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u0010\u0010F\u001a\u00020\u0007H\u0086@¢\u0006\u0004\bF\u0010&J\r\u0010G\u001a\u00020\u0007¢\u0006\u0004\bG\u0010\u001dJ\u0010\u0010H\u001a\u00020\u0007H\u0086@¢\u0006\u0004\bH\u0010&J%\u0010K\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00132\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00070IH\u0010¢\u0006\u0004\bK\u0010LJ3\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0O2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010N\u001a\u00020M2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00070IH\u0010¢\u0006\u0004\bQ\u0010RJ3\u0010T\u001a\b\u0012\u0004\u0012\u00020P0O2\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010N\u001a\u00020M2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020P0OH\u0010¢\u0006\u0004\bT\u0010UJ\u0017\u0010W\u001a\u00020\u00072\u0006\u0010V\u001a\u00020PH\u0010¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u00020\u0007¢\u0006\u0004\bY\u0010\u001dJ\r\u0010Z\u001a\u00020\u0007¢\u0006\u0004\bZ\u0010\u001dJ\u001d\u0010^\u001a\u00020\u00072\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0[H\u0010¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0013H\u0010¢\u0006\u0004\b`\u0010 J\u0017\u0010a\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0013H\u0010¢\u0006\u0004\ba\u0010 J\u0017\u0010c\u001a\u00020\u00072\u0006\u0010b\u001a\u000208H\u0010¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\u00072\u0006\u0010b\u001a\u000208H\u0010¢\u0006\u0004\be\u0010dJ+\u0010j\u001a\u00020\u00072\u0006\u0010b\u001a\u0002082\u0006\u0010g\u001a\u00020f2\n\u0010i\u001a\u0006\u0012\u0002\b\u00030hH\u0010¢\u0006\u0004\bj\u0010kJ\u0017\u0010l\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0013H\u0010¢\u0006\u0004\bl\u0010 J\u0019\u0010m\u001a\u0004\u0018\u00010f2\u0006\u0010b\u001a\u000208H\u0010¢\u0006\u0004\bm\u0010nR$\u0010t\u001a\u00020o2\u0006\u0010p\u001a\u00020o8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bK\u0010q\u001a\u0004\br\u0010sR\u0014\u0010w\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010vR\u0018\u0010z\u001a\u00060.j\u0002`x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010yR\u0018\u0010}\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010\u007f\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010~R\u001e\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R!\u0010\u0085\u0001\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0082\u0001R\u001f\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020.048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001e\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0082\u0001R\u001e\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u0002080\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0082\u0001R-\u0010\u0095\u0001\u001a\u0018\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010.0\u0092\u0001\u0012\u0004\u0012\u0002080\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0017\u0010\u0098\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bc\u0010\u0097\u0001R#\u0010\u009a\u0001\u001a\u000f\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020f0\u0099\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\ba\u0010\u0094\u0001R#\u0010\u009b\u0001\u001a\u000f\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u0002080\u0091\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bj\u0010\u0094\u0001R!\u0010\u009c\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bm\u0010\u0082\u0001R \u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bT\u0010\u009d\u0001R \u0010 \u0001\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b^\u0010\u009f\u0001R\u001a\u0010¤\u0001\u001a\u00030¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¦\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bW\u0010¥\u0001R\u001b\u0010©\u0001\u001a\u0005\u0018\u00010§\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bl\u0010¨\u0001R\u0019\u0010«\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010¥\u0001R\u001f\u0010°\u0001\u001a\n\u0012\u0005\u0012\u00030\u00ad\u00010¬\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R%\u0010³\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020P\u0018\u0001040±\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b`\u0010²\u0001R\u0018\u0010·\u0001\u001a\u00030´\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001e\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\b\u008f\u0001\u0010º\u0001R*\u0010À\u0001\u001a\f\u0012\u0005\u0012\u00030¼\u0001\u0018\u00010»\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u000f\n\u0006\b½\u0001\u0010¾\u0001\u0012\u0005\b¿\u0001\u0010\u001dR\u001c\u0010Ä\u0001\u001a\u00070Á\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0016\u0010Æ\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0001\u0010\fR\u0016\u0010È\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÇ\u0001\u0010\fR\u0016\u0010Ê\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010\fR\u0016\u0010Ì\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u0010\fR\u0016\u0010Î\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÍ\u0001\u0010\fR\u001c\u0010Ò\u0001\u001a\n\u0012\u0005\u0012\u00030\u00ad\u00010Ï\u00018F¢\u0006\b\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R\u001b\u0010Ô\u0001\u001a\u00070oj\u0003`Ó\u00018PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010sR\u0015\u0010Õ\u0001\u001a\u00020\n8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0016\u0010Ö\u0001\u001a\u00020\n8PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010\fR\u0016\u0010×\u0001\u001a\u00020\n8PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010\fR\u0019\u0010\u001e\u001a\u0005\u0018\u00010Ø\u00018PX\u0090\u0004¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010Ù\u0001¨\u0006Û\u0001"}, d2 = {"Ln1/j3;", "Ln1/y;", "Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "Lkotlinx/coroutines/n;", "", "l0", "()Lkotlinx/coroutines/n;", "", "K0", "()Z", "Lkotlinx/coroutines/f2;", "callingJob", "N0", "(Lkotlinx/coroutines/f2;)V", "", "e", "Ln1/p0;", "failedInitialComposition", "recoverable", "F0", "(Ljava/lang/Throwable;Ln1/p0;Z)V", "", "x0", "()Ljava/util/List;", "y0", "j0", "()V", "composition", "O0", "(Ln1/p0;)V", "e0", "M0", "R0", "L0", "g0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function3;", "Lkotlinx/coroutines/p0;", "Ln1/r1;", "Lkotlin/ParameterName;", "name", "parentFrameClock", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "J0", "(Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A0", "Landroidx/collection/u0;", "modifiedValues", "D0", "(Ln1/p0;Landroidx/collection/u0;)Ln1/p0;", "Ln1/x1;", "references", "C0", "(Ljava/util/List;Landroidx/collection/u0;)Ljava/util/List;", "m0", "Lkotlin/Function1;", "H0", "(Ln1/p0;)Lkotlin/jvm/functions/Function1;", "S0", "(Ln1/p0;Landroidx/collection/u0;)Lkotlin/jvm/functions/Function1;", "Landroidx/compose/runtime/snapshots/b;", "snapshot", "f0", "(Landroidx/compose/runtime/snapshots/b;)V", "Q0", "i0", "w0", "Lkotlin/Function0;", "content", "a", "(Ln1/p0;Lkotlin/jvm/functions/Function2;)V", "Ln1/x3;", "shouldPause", "Landroidx/collection/h1;", "Ln1/a3;", "b", "(Ln1/p0;Ln1/x3;Lkotlin/jvm/functions/Function2;)Landroidx/collection/h1;", "invalidScopes", "q", "(Ln1/p0;Ln1/x3;Landroidx/collection/h1;)Landroidx/collection/h1;", "scope", "t", "(Ln1/a3;)V", "z0", "P0", "", "La2/e;", "table", "r", "(Ljava/util/Set;)V", "x", "n", "reference", "m", "(Ln1/x1;)V", "c", "Ln1/w1;", "data", "Ln1/d;", "applier", "o", "(Ln1/x1;Ln1/w1;Ln1/d;)V", "u", "p", "(Ln1/x1;)Ln1/w1;", "", "value", "J", "p0", "()J", "changeCount", "Ln1/e;", "Ln1/e;", "broadcastFrameClock", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "stateLock", "d", "Lkotlinx/coroutines/f2;", "runnerJob", "Ljava/lang/Throwable;", "closeCause", "", "f", "Ljava/util/List;", "_knownCompositions", "g", "_knownCompositionsCache", "h", "Landroidx/collection/u0;", "snapshotInvalidations", "Lp1/c;", "i", "Lp1/c;", "compositionInvalidations", "j", "compositionsAwaitingApply", "k", "movableContentAwaitingInsert", "Lp1/b;", "Ln1/u1;", "l", "Landroidx/collection/t0;", "movableContentRemoved", "Ln1/d2;", "Ln1/d2;", "movableContentNestedStatesAvailable", "Landroidx/collection/t0;", "movableContentStatesAvailable", "movableContentNestedExtractionsPending", "failedCompositions", "Ljava/util/Set;", "compositionsRemoved", "Lkotlinx/coroutines/n;", "workContinuation", "", "s", "I", "concurrentCompositionsOutstanding", "Z", "isClosed", "Ln1/j3$b;", "Ln1/j3$b;", "errorState", "v", "frameClockPaused", "Lzm0/d0;", "Ln1/j3$d;", "w", "Lzm0/d0;", "_state", "Lv1/e0;", "Lv1/e0;", "pausedScopes", "Lkotlinx/coroutines/a0;", "y", "Lkotlinx/coroutines/a0;", "effectJob", "z", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "Landroidx/collection/q0;", "La2/m;", "A", "Landroidx/collection/q0;", "getRegistrationObservers$annotations", "registrationObservers", "Ln1/j3$c;", "B", "Ln1/j3$c;", "recomposerInfo", "s0", "hasBroadcastFrameClockAwaitersLocked", "r0", "hasBroadcastFrameClockAwaiters", "v0", "shouldKeepRecomposing", "u0", "hasSchedulingWork", "t0", "hasFrameWorkLocked", "Lkotlinx/coroutines/flow/StateFlow;", "q0", "()Lkotlinx/coroutines/flow/StateFlow;", "currentState", "Landroidx/compose/runtime/CompositeKeyHashCode;", "compositeKeyHashCode", "collectingCallByInformation", "collectingParameterInformation", "collectingSourceInformation", "Ln1/x;", "()Ln1/x;", "C", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 7 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 8 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 ObjectList.kt\nandroidx/collection/ObjectList\n+ 11 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 12 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 13 Composition.kt\nandroidx/compose/runtime/CompositionKt\n+ 14 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 15 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 16 Extensions.kt\nandroidx/compose/runtime/collection/ExtensionsKt\n+ 17 Recomposer.kt\nandroidx/compose/runtime/RecomposerKt\n+ 18 CompositeKeyHashCode.jvm.kt\nandroidx/compose/runtime/CompositeKeyHashCode_jvmKt\n+ 19 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 20 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 21 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n+ 22 ScatterSet.kt\nandroidx/collection/ScatterSet\n*L\n1#1,1903:1\n1511#1,3:1997\n1510#1,7:2000\n1518#1:2012\n1511#1,3:2035\n1510#1,7:2038\n1518#1:2050\n1511#1,3:2074\n1510#1,7:2077\n1518#1:2139\n25#2,5:1904\n33#2:1912\n33#2:1915\n33#2:1918\n33#2:1924\n33#2:1925\n33#2:1926\n33#2:1940\n33#2:1941\n33#2:1942\n33#2:1943\n33#2:1949\n33#2:1964\n33#2:1972\n33#2:1973\n33#2:1974\n33#2:1980\n33#2:1991\n33#2:1994\n33#2:1995\n33#2:1996\n33#2:2013\n33#2:2014\n33#2:2027\n33#2:2087\n33#2:2129\n33#2:2140\n33#2:2162\n33#2:2165\n33#2:2166\n33#2:2169\n33#2:2172\n33#2:2175\n33#2:2176\n33#2:2177\n33#2:2178\n33#2:2204\n33#2:2205\n33#2:2206\n33#2:2207\n33#2:2208\n33#2:2217\n33#2:2241\n33#2:2243\n1107#3:1909\n1085#3,2:1910\n519#4:1913\n424#4,8:1932\n519#4:1981\n519#4:2163\n519#4:2164\n648#4,2:2170\n643#4,2:2173\n424#4,8:2223\n1#5:1914\n1#5:2126\n1251#6,2:1916\n34#7,5:1919\n34#7,5:1927\n34#7,5:1967\n34#7,5:1975\n91#7:2028\n34#7,5:2029\n92#7:2034\n114#7,2:2051\n34#7,3:2053\n116#7,2:2056\n118#7,2:2065\n38#7:2067\n120#7:2068\n82#7,2:2088\n34#7,5:2090\n84#7:2095\n91#7:2096\n34#7,5:2097\n92#7:2102\n106#7:2107\n34#7,5:2108\n107#7:2113\n106#7:2114\n34#7,5:2115\n107#7:2120\n204#7,2:2121\n34#7,3:2123\n38#7:2127\n206#7:2128\n223#7,2:2130\n64#7,5:2132\n225#7:2137\n34#7,5:2218\n34#7,5:2231\n34#7,5:2236\n34#7,5:2269\n149#8,5:1944\n149#8,5:2007\n149#8,5:2045\n149#8,3:2084\n153#8:2138\n149#8,5:2157\n1863#9,2:1950\n1557#9:2103\n1628#9,3:2104\n287#10,6:1952\n287#10,6:1958\n287#10,4:2143\n292#10:2149\n287#10,6:2151\n919#11,2:1965\n919#11,2:2147\n318#12,9:1982\n327#12,2:1992\n317#13,6:2015\n317#13,6:2021\n381#14,7:2058\n4809#15:2069\n4788#15,4:2070\n23#16,2:2141\n25#16:2150\n84#17:2167\n30#18:2168\n357#19,4:2179\n329#19,6:2183\n339#19,3:2190\n342#19,9:2194\n361#19:2203\n1399#20:2189\n1270#20:2193\n1399#20:2254\n1270#20:2258\n45#21,5:2209\n45#21,3:2214\n49#21:2242\n231#22,3:2244\n200#22,7:2247\n211#22,3:2255\n214#22,9:2259\n234#22:2268\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer\n*L\n1233#1:1997,3\n1233#1:2000,7\n1233#1:2012\n1365#1:2035,3\n1365#1:2038,7\n1365#1:2050\n1388#1:2074,3\n1388#1:2077,7\n1388#1:2139\n225#1:1904,5\n318#1:1912\n370#1:1915\n457#1:1918\n481#1:1924\n484#1:1925\n496#1:1926\n509#1:1940\n517#1:1941\n770#1:1942\n797#1:1943\n844#1:1949\n900#1:1964\n924#1:1972\n937#1:1973\n953#1:1974\n1092#1:1980\n1104#1:1991\n1189#1:1994\n1204#1:1995\n1220#1:1996\n1236#1:2013\n1243#1:2014\n1329#1:2027\n1392#1:2087\n1450#1:2129\n1472#1:2140\n1542#1:2162\n1583#1:2165\n1596#1:2166\n1629#1:2169\n1637#1:2172\n1647#1:2175\n1655#1:2176\n1663#1:2177\n1688#1:2178\n1701#1:2204\n1712#1:2205\n168#1:2206\n288#1:2207\n272#1:2208\n1055#1:2217\n1084#1:2241\n1335#1:2243\n233#1:1909\n233#1:1910,2\n352#1:1913\n507#1:1932,8\n1094#1:1981\n1544#1:2163\n1553#1:2164\n1631#1:2170,2\n1639#1:2173,2\n1058#1:2223,8\n1447#1:2126\n370#1:1916,2\n467#1:1919,5\n503#1:1927,5\n908#1:1967,5\n954#1:1975,5\n1330#1:2028\n1330#1:2029,5\n1330#1:2034\n1385#1:2051,2\n1385#1:2053,3\n1385#1:2056,2\n1385#1:2065,2\n1385#1:2067\n1385#1:2068\n1394#1:2088,2\n1394#1:2090,5\n1394#1:2095\n1406#1:2096\n1406#1:2097,5\n1406#1:2102\n1439#1:2107\n1439#1:2108,5\n1439#1:2113\n1439#1:2114\n1439#1:2115,5\n1439#1:2120\n1447#1:2121,2\n1447#1:2123,3\n1447#1:2127\n1447#1:2128\n1453#1:2130,2\n1453#1:2132,5\n1453#1:2137\n1056#1:2218,5\n1066#1:2231,5\n1079#1:2236,5\n1668#1:2269,5\n833#1:1944,5\n1233#1:2007,5\n1365#1:2045,5\n1388#1:2084,3\n1388#1:2138\n1516#1:2157,5\n859#1:1950,2\n1415#1:2103\n1415#1:2104,3\n880#1:1952,6\n889#1:1958,6\n1479#1:2143,4\n1479#1:2149\n1484#1:2151,6\n907#1:1965,2\n1479#1:2147,2\n1103#1:1982,9\n1103#1:1992,2\n1286#1:2015,6\n1303#1:2021,6\n1385#1:2058,7\n1387#1:2069\n1387#1:2070,4\n1479#1:2141,2\n1479#1:2150\n1607#1:2167\n1607#1:2168\n1693#1:2179,4\n1693#1:2183,6\n1693#1:2190,3\n1693#1:2194,9\n1693#1:2203\n1693#1:2189\n1693#1:2193\n1370#1:2254\n1370#1:2258\n1040#1:2209,5\n1050#1:2214,3\n1050#1:2242\n1370#1:2244,3\n1370#1:2247,7\n1370#1:2255,3\n1370#1:2259,9\n1370#1:2268\n*E\n"})
public final class j3 extends y {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int D = 8;

    @NotNull
    private static final d0<q1.f<c>> E = s0.a(a.b());

    @NotNull
    private static final AtomicReference<Boolean> F = new AtomicReference<>(Boolean.FALSE);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @Nullable
    private q0<m> registrationObservers;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private final c recomposerInfo;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private long changeCount;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.e broadcastFrameClock;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object stateLock;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f2 runnerJob;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Throwable closeCause;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<p0> _knownCompositions;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private List<? extends p0> _knownCompositionsCache;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private u0<Object> snapshotInvalidations;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<p0> compositionInvalidations;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<p0> compositionsAwaitingApply;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<x1> movableContentAwaitingInsert;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0<Object, Object> movableContentRemoved;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d2 movableContentNestedStatesAvailable;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0<x1, w1> movableContentStatesAvailable;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0<Object, Object> movableContentNestedExtractionsPending;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private List<p0> failedCompositions;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Set<p0> compositionsRemoved;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private n<? super Unit> workContinuation;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int concurrentCompositionsOutstanding;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private boolean isClosed;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private b errorState;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean frameClockPaused;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d0<d> _state;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e0<u0<a3>> pausedScopes;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a0 effectJob;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final CoroutineContext effectCoroutineContext;

    /* JADX INFO: renamed from: n1.j3$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tR$\u0010\r\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0004R\u00020\u00050\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Ln1/j3$a;", "", "<init>", "()V", "Ln1/j3$c;", "Ln1/j3;", "info", "", "c", "(Ln1/j3$c;)V", "d", "Lzm0/d0;", "Lq1/f;", "_runningRecomposers", "Lzm0/d0;", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Landroidx/compose/runtime/internal/AtomicReference;", "_hotReloadEnabled", "Ljava/util/concurrent/atomic/AtomicReference;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1903:1\n1368#2:1904\n1454#2,5:1905\n1863#2,2:1910\n1863#2,2:1922\n1863#2,2:1924\n1611#2,9:1926\n1863#2:1935\n1864#2:1937\n1620#2:1938\n1611#2,9:1939\n1863#2:1948\n1864#2:1950\n1620#2:1951\n34#3,5:1912\n34#3,5:1917\n1#4:1936\n1#4:1949\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$Companion\n*L\n1766#1:1904\n1766#1:1905,5\n1774#1:1910,2\n1780#1:1922,2\n1785#1:1924,2\n1799#1:1926,9\n1799#1:1935\n1799#1:1937\n1799#1:1938\n1802#1:1939,9\n1802#1:1948\n1802#1:1950\n1802#1:1951\n1777#1:1912,5\n1778#1:1917,5\n1799#1:1936\n1802#1:1949\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(c info) {
            q1.f fVar;
            q1.f fVarAdd;
            do {
                fVar = (q1.f) j3.E.getValue();
                fVarAdd = fVar.add(info);
                if (fVar == fVarAdd) {
                    return;
                }
            } while (!j3.E.b(fVar, fVarAdd));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(c info) {
            q1.f fVar;
            q1.f fVarRemove;
            do {
                fVar = (q1.f) j3.E.getValue();
                fVarRemove = fVar.remove(info);
                if (fVar == fVarRemove) {
                    return;
                }
            } while (!j3.E.b(fVar, fVarRemove));
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, d2 = {"Ln1/j3$b;", "", "", "recoverable", "", "cause", "<init>", "(ZLjava/lang/Throwable;)V", "a", "Z", "getRecoverable", "()Z", "b", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final boolean recoverable;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final Throwable cause;

        public b(boolean z5, @NotNull Throwable th) {
            this.recoverable = z5;
            this.cause = th;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public Throwable getCause() {
            return this.cause;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ln1/j3$c;", "", "<init>", "(Ln1/j3;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$RecomposerInfoImpl\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1903:1\n33#2:1904\n204#3,2:1905\n34#3,3:1907\n38#3:1911\n206#3:1912\n34#3,5:1913\n204#3,2:1918\n34#3,3:1920\n38#3:1924\n206#3:1925\n82#3,2:1926\n34#3,3:1928\n38#3:1932\n84#3:1933\n1#4:1910\n1#4:1923\n1#4:1931\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$RecomposerInfoImpl\n*L\n394#1:1904\n403#1:1905,2\n403#1:1907,3\n403#1:1911\n403#1:1912\n404#1:1913,5\n410#1:1918,2\n410#1:1920,3\n410#1:1924\n410#1:1925\n411#1:1926,2\n411#1:1928,3\n411#1:1932\n411#1:1933\n403#1:1910\n410#1:1923\n*E\n"})
    private final class c {
        public c() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Ln1/j3$d;", "", "<init>", "(Ljava/lang/String;I)V", "ShutDown", "ShuttingDown", "Inactive", "InactivePendingWork", "Idle", "PendingWork", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum d {
        ShutDown,
        ShuttingDown,
        Inactive,
        InactivePendingWork,
        Idle,
        PendingWork;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln1/j3$d;", "it", "", "<anonymous>", "(Ln1/j3$d;)Z"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.runtime.Recomposer$join$2", f = "Recomposer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<d, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f19603o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f19604p;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d dVar, Continuation<? super Boolean> continuation) {
            return create(dVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(continuation);
            eVar.f19604p = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f19603o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((d) this.f19604p) == d.ShutDown);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", f = "Recomposer.kt", i = {0, 0}, l = {1159}, m = "invokeSuspend", n = {"callingJob", "unregisterApplyObserver"}, s = {"L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$recompositionRunner$2\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 ScatterSetWrapper.kt\nandroidx/compose/runtime/collection/ScatterSetWrapperKt\n+ 5 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1903:1\n34#2,5:1904\n33#3:1909\n33#3:1910\n41#4,3:1911\n46#4:1939\n48#4:1942\n231#5,3:1914\n200#5,7:1917\n211#5,3:1925\n214#5,2:1929\n217#5,6:1932\n234#5:1938\n1399#6:1924\n1270#6:1928\n54#7:1931\n1863#8,2:1940\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$recompositionRunner$2\n*L\n1157#1:1904,5\n1162#1:1909\n1132#1:1910\n1135#1:1911,3\n1135#1:1939\n1135#1:1942\n1135#1:1914,3\n1135#1:1917,7\n1135#1:1925,3\n1135#1:1929,2\n1135#1:1932,6\n1135#1:1938\n1135#1:1924\n1135#1:1928\n1138#1:1931\n1135#1:1940,2\n*E\n"})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f19605o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f19606p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f19607q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function3<p0, r1, Continuation<? super Unit>, Object> f19609s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ r1 f19610t;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$2", f = "Recomposer.kt", i = {}, l = {1159}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f19611o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f19612p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Function3<p0, r1, Continuation<? super Unit>, Object> f19613q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ r1 f19614r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function3<? super p0, ? super r1, ? super Continuation<? super Unit>, ? extends Object> function3, r1 r1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f19613q = function3;
                this.f19614r = r1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f19613q, this.f19614r, continuation);
                aVar.f19612p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f19611o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    p0 p0Var = (p0) this.f19612p;
                    Function3<p0, r1, Continuation<? super Unit>, Object> function3 = this.f19613q;
                    r1 r1Var = this.f19614r;
                    this.f19611o = 1;
                    if (function3.invoke(p0Var, r1Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Function3<? super p0, ? super r1, ? super Continuation<? super Unit>, ? extends Object> function3, r1 r1Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f19609s = function3;
            this.f19610t = r1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x007a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x007c A[Catch: all -> 0x006f, LOOP:0: B:11:0x0033->B:28:0x007c, LOOP_END, TryCatch #0 {all -> 0x006f, blocks: (B:4:0x0007, B:6:0x0019, B:8:0x0022, B:11:0x0033, B:13:0x0043, B:15:0x004f, B:17:0x0058, B:19:0x0061, B:24:0x0071, B:25:0x0074, B:28:0x007c, B:38:0x00a5, B:29:0x007f, B:30:0x0085, B:32:0x008b, B:34:0x0093, B:37:0x00a1), top: B:48:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x00a5 A[EDGE_INSN: B:51:0x00a5->B:38:0x00a5 BREAK  A[LOOP:0: B:11:0x0033->B:28:0x007c], SYNTHETIC] */
        public static final Unit c(j3 j3Var, Set set, androidx.compose.runtime.snapshots.g gVar) {
            n nVarL0;
            synchronized (j3Var.stateLock) {
                try {
                    if (((d) j3Var._state.getValue()).compareTo(d.Idle) >= 0) {
                        u0 u0Var = j3Var.snapshotInvalidations;
                        if (set instanceof p1.e) {
                            h1 h1VarD = ((p1.e) set).d();
                            Object[] objArr = h1VarD.elements;
                            long[] jArr = h1VarD.metadata;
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
                                                Object obj = objArr[(i6 << 3) + i8];
                                                if (!(obj instanceof y1.a0) || ((y1.a0) obj).z(androidx.compose.runtime.snapshots.e.a(1))) {
                                                    u0Var.h(obj);
                                                }
                                            }
                                            j6 >>= 8;
                                        }
                                        if (i7 != 8) {
                                            break;
                                        }
                                        if (i6 != length) {
                                            break;
                                        }
                                        i6++;
                                    }
                                }
                            }
                        } else {
                            for (Object obj2 : set) {
                                if (!(obj2 instanceof y1.a0) || ((y1.a0) obj2).z(androidx.compose.runtime.snapshots.e.a(1))) {
                                    u0Var.h(obj2);
                                }
                            }
                        }
                        nVarL0 = j3Var.l0();
                    } else {
                        nVarL0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (nVarL0 != null) {
                Result.Companion companion = Result.Companion;
                nVarL0.resumeWith(Result.constructor-impl(Unit.INSTANCE));
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = j3.this.new f(this.f19609s, this.f19610t, continuation);
            fVar.f19607q = obj;
            return fVar;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x009a A[Catch: all -> 0x009e, TryCatch #3 {all -> 0x009e, blocks: (B:24:0x0094, B:26:0x009a, B:29:0x00a0), top: B:54:0x0094 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00c6 A[Catch: all -> 0x00ca, TryCatch #1 {all -> 0x00ca, blocks: (B:37:0x00c0, B:39:0x00c6, B:42:0x00cc), top: B:50:0x00c0 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:54:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        public final Object invokeSuspend(Object obj) throws Throwable {
            f2 f2VarM;
            y1.c cVar;
            Throwable th;
            Object obj2;
            j3 j3Var;
            Object obj3;
            j3 j3Var2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f19606p;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar = (y1.c) this.f19605o;
                f2VarM = (f2) this.f19607q;
                try {
                    ResultKt.throwOnFailure(obj);
                    cVar.dispose();
                    obj3 = j3.this.stateLock;
                    j3Var2 = j3.this;
                    synchronized (obj3) {
                        try {
                            if (j3Var2.runnerJob == f2VarM) {
                                j3Var2.runnerJob = null;
                            }
                            j3Var2.l0();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    j3.INSTANCE.d(j3.this.recomposerInfo);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    cVar.dispose();
                    obj2 = j3.this.stateLock;
                    j3Var = j3.this;
                    synchronized (obj2) {
                        try {
                            if (j3Var.runnerJob == f2VarM) {
                                j3Var.runnerJob = null;
                            }
                            j3Var.l0();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    j3.INSTANCE.d(j3.this.recomposerInfo);
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj);
            f2VarM = i2.m(((p0) this.f19607q).getCoroutineContext());
            j3.this.N0(f2VarM);
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            final j3 j3Var3 = j3.this;
            y1.c cVarH = companion.h(new Function2() { // from class: n1.k3
                public final Object invoke(Object obj4, Object obj5) {
                    return j3.f.c(j3Var3, (Set) obj4, (g) obj5);
                }
            });
            j3.INSTANCE.c(j3.this.recomposerInfo);
            try {
                List listX0 = j3.this.x0();
                int size = listX0.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((p0) listX0.get(i7)).d();
                }
                a aVar = new a(this.f19609s, this.f19610t, null);
                this.f19607q = f2VarM;
                this.f19605o = cVarH;
                this.f19606p = 1;
                if (kotlinx.coroutines.q0.g(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cVar = cVarH;
                cVar.dispose();
                obj3 = j3.this.stateLock;
                j3Var2 = j3.this;
                synchronized (obj3) {
                    if (j3Var2.runnerJob == f2VarM) {
                        j3Var2.runnerJob = null;
                    }
                    j3Var2.l0();
                    j3.INSTANCE.d(j3.this.recomposerInfo);
                    return Unit.INSTANCE;
                }
            } catch (Throwable th5) {
                cVar = cVarH;
                th = th5;
                cVar.dispose();
                obj2 = j3.this.stateLock;
                j3Var = j3.this;
                synchronized (obj2) {
                    if (j3Var.runnerJob == f2VarM) {
                        j3Var.runnerJob = null;
                    }
                    j3Var.l0();
                    j3.INSTANCE.d(j3.this.recomposerInfo);
                    throw th;
                }
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Ln1/r1;", "parentFrameClock", "", "<anonymous>", "(Lkotlinx/coroutines/p0;Ln1/r1;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", f = "Recomposer.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {587, 598}, m = "invokeSuspend", n = {"parentFrameClock", "toRecompose", "toInsert", "toApply", "toLateApply", "toComplete", "modifiedValues", "modifiedValuesSet", "alreadyComposed", "parentFrameClock", "toRecompose", "toInsert", "toApply", "toLateApply", "toComplete", "modifiedValues", "modifiedValuesSet", "alreadyComposed"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
    @SourceDebugExtension({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runRecomposeAndApplyChanges$2\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 4 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 8 Recomposer.kt\nandroidx/compose/runtime/Recomposer\n+ 9 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n*L\n1#1,1903:1\n33#2:1904\n33#2:1985\n33#2:1999\n33#2:2015\n33#2:2124\n34#3,5:1905\n34#3,5:1986\n34#3,5:2008\n34#3,5:2016\n34#3,5:2060\n34#3,5:2065\n231#4,3:1910\n200#4,7:1913\n211#4,3:1921\n214#4,9:1925\n234#4:1934\n231#4,3:1935\n200#4,7:1938\n211#4,3:1946\n214#4,9:1950\n234#4:1959\n231#4,3:1960\n200#4,7:1963\n211#4,3:1971\n214#4,9:1975\n234#4:1984\n231#4,3:2072\n200#4,7:2075\n211#4,3:2083\n214#4,9:2087\n234#4:2096\n231#4,3:2097\n200#4,7:2100\n211#4,3:2108\n214#4,9:2112\n234#4:2121\n1399#5:1920\n1270#5:1924\n1399#5:1945\n1270#5:1949\n1399#5:1970\n1270#5:1974\n1399#5:2082\n1270#5:2086\n1399#5:2107\n1270#5:2111\n45#6,5:1991\n45#6,3:1996\n49#6:2013\n424#7,8:2000\n519#7:2014\n742#7,15:2021\n813#8,21:2036\n835#8:2071\n836#8,2:2122\n149#9,3:2057\n153#9:2070\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/Recomposer$runRecomposeAndApplyChanges$2\n*L\n549#1:1904\n580#1:1985\n616#1:1999\n647#1:2015\n746#1:2124\n553#1:1905,5\n581#1:1986,5\n626#1:2008,5\n648#1:2016,5\n701#1:2060,5\n704#1:2065,5\n559#1:1910,3\n559#1:1913,7\n559#1:1921,3\n559#1:1925,9\n559#1:1934\n565#1:1935,3\n565#1:1938,7\n565#1:1946,3\n565#1:1950,9\n565#1:1959\n570#1:1960,3\n570#1:1963,7\n570#1:1971,3\n570#1:1975,9\n570#1:1984\n719#1:2072,3\n719#1:2075,7\n719#1:2083,3\n719#1:2087,9\n719#1:2096\n733#1:2097,3\n733#1:2100,7\n733#1:2108,3\n733#1:2112,9\n733#1:2121\n559#1:1920\n559#1:1924\n565#1:1945\n565#1:1949\n570#1:1970\n570#1:1974\n719#1:2082\n719#1:2086\n733#1:2107\n733#1:2111\n602#1:1991,5\n612#1:1996,3\n612#1:2013\n617#1:2000,8\n645#1:2014\n661#1:2021,15\n691#1:2036,21\n691#1:2071\n691#1:2122,2\n691#1:2057,3\n691#1:2070\n*E\n"})
    static final class g extends SuspendLambda implements Function3<p0, r1, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f19615o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f19616p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Object f19617q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f19618r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f19619s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f19620t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f19621u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f19622v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f19623w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f19624x;

        g(Continuation<? super g> continuation) {
            super(3, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0078 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:22:0x007a A[Catch: all -> 0x002e, LOOP:1: B:12:0x0044->B:22:0x007a, LOOP_END, TryCatch #0 {all -> 0x002e, blocks: (B:4:0x000f, B:6:0x001f, B:9:0x0031, B:12:0x0044, B:14:0x0055, B:16:0x005f, B:18:0x0065, B:19:0x0072, B:24:0x0085, B:27:0x0092, B:29:0x009d, B:31:0x00a7, B:33:0x00ad, B:34:0x00b7, B:37:0x00bf, B:38:0x00c2, B:41:0x00d2, B:43:0x00dd, B:45:0x00e7, B:47:0x00ed, B:48:0x00fa, B:51:0x0102, B:52:0x0105, B:22:0x007a), top: B:57:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:36:0x00bd A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:37:0x00bf A[Catch: all -> 0x002e, LOOP:3: B:27:0x0092->B:37:0x00bf, LOOP_END, TryCatch #0 {all -> 0x002e, blocks: (B:4:0x000f, B:6:0x001f, B:9:0x0031, B:12:0x0044, B:14:0x0055, B:16:0x005f, B:18:0x0065, B:19:0x0072, B:24:0x0085, B:27:0x0092, B:29:0x009d, B:31:0x00a7, B:33:0x00ad, B:34:0x00b7, B:37:0x00bf, B:38:0x00c2, B:41:0x00d2, B:43:0x00dd, B:45:0x00e7, B:47:0x00ed, B:48:0x00fa, B:51:0x0102, B:52:0x0105, B:22:0x007a), top: B:57:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0100 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:51:0x0102 A[Catch: all -> 0x002e, LOOP:5: B:41:0x00d2->B:51:0x0102, LOOP_END, TryCatch #0 {all -> 0x002e, blocks: (B:4:0x000f, B:6:0x001f, B:9:0x0031, B:12:0x0044, B:14:0x0055, B:16:0x005f, B:18:0x0065, B:19:0x0072, B:24:0x0085, B:27:0x0092, B:29:0x009d, B:31:0x00a7, B:33:0x00ad, B:34:0x00b7, B:37:0x00bf, B:38:0x00c2, B:41:0x00d2, B:43:0x00dd, B:45:0x00e7, B:47:0x00ed, B:48:0x00fa, B:51:0x0102, B:52:0x0105, B:22:0x007a), top: B:57:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:61:0x0085 A[EDGE_INSN: B:61:0x0085->B:24:0x0085 BREAK  A[LOOP:1: B:12:0x0044->B:22:0x007a], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:0x00c2 A[EDGE_INSN: B:66:0x00c2->B:38:0x00c2 BREAK  A[LOOP:3: B:27:0x0092->B:37:0x00bf], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:71:0x0105 A[EDGE_INSN: B:71:0x0105->B:52:0x0105 BREAK  A[LOOP:5: B:41:0x00d2->B:51:0x0102], SYNTHETIC] */
        private static final void d(j3 j3Var, List<p0> list, List<x1> list2, List<p0> list3, u0<p0> u0Var, u0<p0> u0Var2, u0<Object> u0Var3, u0<p0> u0Var4) {
            char c6;
            long j6;
            long j7;
            synchronized (j3Var.stateLock) {
                try {
                    list.clear();
                    list2.clear();
                    int size = list3.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        p0 p0Var = list3.get(i6);
                        p0Var.y();
                        j3Var.L0(p0Var);
                    }
                    list3.clear();
                    Object[] objArr = u0Var.elements;
                    long[] jArr = u0Var.metadata;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i7 = 0;
                        j6 = 255;
                        while (true) {
                            long j8 = jArr[i7];
                            c6 = 7;
                            j7 = -9187201950435737472L;
                            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i7 != length) {
                                    break;
                                    break;
                                }
                                i7++;
                            } else {
                                int i8 = 8 - ((~(i7 - length)) >>> 31);
                                for (int i9 = 0; i9 < i8; i9++) {
                                    if ((j8 & 255) < 128) {
                                        p0 p0Var2 = (p0) objArr[(i7 << 3) + i9];
                                        p0Var2.y();
                                        j3Var.L0(p0Var2);
                                    }
                                    j8 >>= 8;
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
                    } else {
                        c6 = 7;
                        j6 = 255;
                        j7 = -9187201950435737472L;
                    }
                    u0Var.m();
                    Object[] objArr2 = u0Var2.elements;
                    long[] jArr2 = u0Var2.metadata;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j9 = jArr2[i10];
                            if ((((~j9) << c6) & j9 & j7) == j7) {
                                if (i10 != length2) {
                                    break;
                                    break;
                                }
                                i10++;
                            } else {
                                int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                for (int i12 = 0; i12 < i11; i12++) {
                                    if ((j9 & j6) < 128) {
                                        ((p0) objArr2[(i10 << 3) + i12]).l();
                                    }
                                    j9 >>= 8;
                                }
                                if (i11 != 8) {
                                    break;
                                } else if (i10 != length2) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                    u0Var2.m();
                    u0Var3.m();
                    Object[] objArr3 = u0Var4.elements;
                    long[] jArr3 = u0Var4.metadata;
                    int length3 = jArr3.length - 2;
                    if (length3 >= 0) {
                        int i13 = 0;
                        while (true) {
                            long j10 = jArr3[i13];
                            if ((((~j10) << c6) & j10 & j7) == j7) {
                                if (i13 != length3) {
                                    break;
                                    break;
                                }
                                i13++;
                            } else {
                                int i14 = 8 - ((~(i13 - length3)) >>> 31);
                                for (int i15 = 0; i15 < i14; i15++) {
                                    if ((j10 & j6) < 128) {
                                        p0 p0Var3 = (p0) objArr3[(i13 << 3) + i15];
                                        p0Var3.y();
                                        j3Var.L0(p0Var3);
                                    }
                                    j10 >>= 8;
                                }
                                if (i14 != 8) {
                                    break;
                                } else if (i13 != length3) {
                                    break;
                                } else {
                                    i13++;
                                }
                            }
                        }
                    }
                    u0Var4.m();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private static final void e(List<x1> list, j3 j3Var) {
            list.clear();
            synchronized (j3Var.stateLock) {
                try {
                    List list2 = j3Var.movableContentAwaitingInsert;
                    int size = list2.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        list.add((x1) list2.get(i6));
                    }
                    j3Var.movableContentAwaitingInsert.clear();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:112:0x020a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:113:0x020c A[LOOP:4: B:100:0x01da->B:113:0x020c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:246:0x020f A[EDGE_INSN: B:246:0x020f->B:114:0x020f BREAK  A[LOOP:4: B:100:0x01da->B:113:0x020c], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:252:0x018d A[EDGE_INSN: B:252:0x018d->B:82:0x018d BREAK  A[LOOP:6: B:67:0x014a->B:80:0x0181], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:79:0x017f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:80:0x0181 A[LOOP:6: B:67:0x014a->B:80:0x0181, LOOP_END] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20, types: [int] */
        /* JADX WARN: Type inference failed for: r3v21 */
        /* JADX WARN: Type inference failed for: r3v22, types: [int] */
        /* JADX WARN: Type inference failed for: r3v26 */
        /* JADX WARN: Type inference failed for: r3v27 */
        /* JADX WARN: Type inference failed for: r5v8, types: [T[], java.lang.Object[]] */
        public static final Unit f(j3 j3Var, u0 u0Var, u0 u0Var2, List list, List list2, u0 u0Var3, List list3, u0 u0Var4, Set set, long j6) {
            boolean z5;
            char c6;
            long j7;
            long j8;
            long j9;
            j3 j3Var2 = j3Var;
            if (j3Var2.r0()) {
                k0 k0Var = k0.f22439a;
                Object objA = k0Var.a("Recomposer:animation");
                try {
                    j3Var2.broadcastFrameClock.l(j6);
                    androidx.compose.runtime.snapshots.g.INSTANCE.m();
                    Unit unit = Unit.INSTANCE;
                    k0Var.b(objA);
                } catch (Throwable th) {
                    k0.f22439a.b(objA);
                    throw th;
                }
            }
            Object objA2 = k0.f22439a.a("Recomposer:recompose");
            try {
                j3Var2.K0();
                synchronized (j3Var2.stateLock) {
                    try {
                        p1.c cVar = j3Var2.compositionInvalidations;
                        Object[] objArr = cVar.content;
                        int size = cVar.getSize();
                        z5 = false;
                        for (int i6 = 0; i6 < size; i6++) {
                            list.add((p0) objArr[i6]);
                        }
                        j3Var2.compositionInvalidations.j();
                        Unit unit2 = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                u0Var.m();
                u0Var2.m();
                while (true) {
                    if (list.isEmpty() && list2.isEmpty()) {
                        break;
                    }
                    try {
                        int size2 = list.size();
                        for (int i7 = 0; i7 < size2; i7++) {
                            p0 p0Var = (p0) list.get(i7);
                            p0 p0VarD0 = j3Var2.D0(p0Var, u0Var);
                            if (p0VarD0 != null) {
                                list3.add(p0VarD0);
                                Unit unit3 = Unit.INSTANCE;
                            }
                            u0Var2.h(p0Var);
                        }
                        list.clear();
                        if (u0Var.e() || j3Var2.compositionInvalidations.getSize() != 0) {
                            synchronized (j3Var2.stateLock) {
                                try {
                                    List listY0 = j3Var2.y0();
                                    int size3 = listY0.size();
                                    for (int i8 = 0; i8 < size3; i8++) {
                                        p0 p0Var2 = (p0) listY0.get(i8);
                                        if (!u0Var2.a(p0Var2) && p0Var2.g(set)) {
                                            list.add(p0Var2);
                                        }
                                    }
                                    p1.c cVar2 = j3Var2.compositionInvalidations;
                                    int size4 = cVar2.getSize();
                                    int i9 = 0;
                                    for (int i10 = 0; i10 < size4; i10++) {
                                        p0 p0Var3 = (p0) cVar2.content[i10];
                                        if (!u0Var2.a(p0Var3) && !list.contains(p0Var3)) {
                                            list.add(p0Var3);
                                            i9++;
                                        } else if (i9 > 0) {
                                            Object[] objArr2 = cVar2.content;
                                            objArr2[i10 - i9] = objArr2[i10];
                                        }
                                    }
                                    int i11 = size4 - i9;
                                    ArraysKt.fill((Object[]) cVar2.content, (Object) null, i11, size4);
                                    cVar2.z(i11);
                                    Unit unit4 = Unit.INSTANCE;
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                        }
                        if (list.isEmpty()) {
                            try {
                                e(list2, j3Var2);
                                while (!list2.isEmpty()) {
                                    u0Var3.w(j3Var2.C0(list2, u0Var));
                                    e(list2, j3Var2);
                                }
                            } catch (Throwable th4) {
                                j3.G0(j3Var2, th4, null, true, 2, null);
                                d(j3Var, list, list2, list3, u0Var3, u0Var4, u0Var, u0Var2);
                                Unit unit5 = Unit.INSTANCE;
                                k0.f22439a.b(objA2);
                                return unit5;
                            }
                        } else {
                            j3Var2 = j3Var;
                        }
                        z5 = false;
                    } catch (Throwable th5) {
                        try {
                            j3.G0(j3Var, th5, null, true, 2, null);
                            d(j3Var, list, list2, list3, u0Var3, u0Var4, u0Var, u0Var2);
                            Unit unit6 = Unit.INSTANCE;
                            list.clear();
                            k0.f22439a.b(objA2);
                            return unit6;
                        } catch (Throwable th6) {
                            list.clear();
                            throw th6;
                        }
                    }
                    k0.f22439a.b(objA2);
                    throw th;
                }
                androidx.compose.runtime.snapshots.g gVarC = androidx.compose.runtime.snapshots.g.INSTANCE.c();
                androidx.compose.runtime.snapshots.g lVar = gVarC instanceof androidx.compose.runtime.snapshots.b ? new l((androidx.compose.runtime.snapshots.b) gVarC, null, null, true, false) : new androidx.compose.runtime.snapshots.m(gVarC, null, true, z5);
                try {
                    androidx.compose.runtime.snapshots.g gVarL = lVar.l();
                    try {
                        if (!list3.isEmpty()) {
                            j3Var2.changeCount = j3Var2.getChangeCount() + 1;
                            try {
                                int size5 = list3.size();
                                for (?? r6 = z5; r6 < size5; r6++) {
                                    u0Var4.h((p0) list3.get(r6));
                                }
                                int size6 = list3.size();
                                for (?? r7 = z5; r7 < size6; r7++) {
                                    ((p0) list3.get(r7)).u();
                                }
                                list3.clear();
                            } catch (Throwable th7) {
                                try {
                                    j3.G0(j3Var2, th7, null, false, 6, null);
                                    d(j3Var, list, list2, list3, u0Var3, u0Var4, u0Var, u0Var2);
                                    Unit unit7 = Unit.INSTANCE;
                                    list3.clear();
                                    lVar.s(gVarL);
                                    lVar.d();
                                    k0.f22439a.b(objA2);
                                    return unit7;
                                } catch (Throwable th8) {
                                    list3.clear();
                                    throw th8;
                                }
                            }
                        }
                        if (u0Var3.e()) {
                            try {
                                u0Var4.v(u0Var3);
                                Object[] objArr3 = u0Var3.elements;
                                c6 = 7;
                                long[] jArr = u0Var3.metadata;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i12 = 0;
                                    j7 = 128;
                                    j8 = 255;
                                    while (true) {
                                        long j10 = jArr[i12];
                                        j9 = -9187201950435737472L;
                                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                            if (i12 != length) {
                                                break;
                                                break;
                                            }
                                            i12++;
                                        } else {
                                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                                            for (int i14 = 0; i14 < i13; i14++) {
                                                if ((j10 & 255) < 128) {
                                                    ((p0) objArr3[(i12 << 3) + i14]).o();
                                                }
                                                j10 >>= 8;
                                            }
                                            if (i13 != 8) {
                                                break;
                                            }
                                            if (i12 != length) {
                                                break;
                                            }
                                            i12++;
                                        }
                                    }
                                } else {
                                    j7 = 128;
                                    j8 = 255;
                                    j9 = -9187201950435737472L;
                                }
                                u0Var3.m();
                            } catch (Throwable th9) {
                                try {
                                    j3.G0(j3Var, th9, null, false, 6, null);
                                    d(j3Var, list, list2, list3, u0Var3, u0Var4, u0Var, u0Var2);
                                    Unit unit8 = Unit.INSTANCE;
                                    u0Var3.m();
                                    lVar.s(gVarL);
                                    lVar.d();
                                    k0.f22439a.b(objA2);
                                    return unit8;
                                } catch (Throwable th10) {
                                    u0Var3.m();
                                    throw th10;
                                }
                            }
                        } else {
                            c6 = 7;
                            j7 = 128;
                            j8 = 255;
                            j9 = -9187201950435737472L;
                        }
                        if (u0Var4.e()) {
                            try {
                                Object[] objArr4 = u0Var4.elements;
                                long[] jArr2 = u0Var4.metadata;
                                int length2 = jArr2.length - 2;
                                if (length2 >= 0) {
                                    int i15 = 0;
                                    while (true) {
                                        long j11 = jArr2[i15];
                                        if ((((~j11) << c6) & j11 & j9) == j9) {
                                            if (i15 != length2) {
                                                break;
                                                break;
                                            }
                                            i15++;
                                        } else {
                                            int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                            for (int i17 = 0; i17 < i16; i17++) {
                                                if ((j11 & j8) < j7) {
                                                    ((p0) objArr4[(i15 << 3) + i17]).l();
                                                }
                                                j11 >>= 8;
                                            }
                                            if (i16 != 8) {
                                                break;
                                            }
                                            if (i15 != length2) {
                                                break;
                                            }
                                            i15++;
                                        }
                                    }
                                }
                                u0Var4.m();
                            } catch (Throwable th11) {
                                try {
                                    j3.G0(j3Var, th11, null, false, 6, null);
                                    d(j3Var, list, list2, list3, u0Var3, u0Var4, u0Var, u0Var2);
                                    Unit unit9 = Unit.INSTANCE;
                                    u0Var4.m();
                                    lVar.s(gVarL);
                                    lVar.d();
                                    k0.f22439a.b(objA2);
                                    return unit9;
                                } catch (Throwable th12) {
                                    u0Var4.m();
                                    throw th12;
                                }
                            }
                        }
                        Unit unit10 = Unit.INSTANCE;
                        lVar.s(gVarL);
                        lVar.d();
                        synchronized (j3Var.stateLock) {
                            j3Var.l0();
                        }
                        androidx.compose.runtime.snapshots.g.INSTANCE.f();
                        u0Var2.m();
                        u0Var.m();
                        j3Var.compositionsRemoved = null;
                        k0.f22439a.b(objA2);
                        return Unit.INSTANCE;
                    } catch (Throwable th13) {
                        lVar.s(gVarL);
                        throw th13;
                    }
                } catch (Throwable th14) {
                    lVar.d();
                    throw th14;
                }
            } catch (Throwable th15) {
                k0.f22439a.b(objA2);
                throw th15;
            }
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(p0 p0Var, r1 r1Var, Continuation<? super Unit> continuation) {
            g gVar = j3.this.new g(continuation);
            gVar.f19624x = r1Var;
            return gVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:17:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:20:0x00df  */
        /* JADX WARN: Code duplicated, block: B:23:0x0101  */
        /* JADX WARN: Code duplicated, block: B:25:0x010f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0101 -> B:24:0x0109). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x010f -> B:12:0x00ac). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: n1.j3.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public j3(@NotNull CoroutineContext coroutineContext) {
        p008n1.e eVar = new p008n1.e(new Function0() { // from class: n1.f3
            public final Object invoke() {
                return j3.h0(this.f19538a);
            }
        });
        this.broadcastFrameClock = eVar;
        this.stateLock = new Object();
        this._knownCompositions = new ArrayList();
        this.snapshotInvalidations = new u0<>(0, 1, null);
        this.compositionInvalidations = new p1.c<>(new p0[16], 0);
        this.compositionsAwaitingApply = new ArrayList();
        this.movableContentAwaitingInsert = new ArrayList();
        this.movableContentRemoved = p1.b.e(null, 1, null);
        this.movableContentNestedStatesAvailable = new d2();
        this.movableContentStatesAvailable = g1.c();
        this.movableContentNestedExtractionsPending = p1.b.e(null, 1, null);
        this._state = s0.a(d.Inactive);
        this.pausedScopes = new e0<>();
        a0 a0VarA = i2.a(coroutineContext.get(f2.f0));
        a0VarA.invokeOnCompletion(new Function1() { // from class: n1.g3
            public final Object invoke(Object obj) {
                return j3.n0(this.f19552a, (Throwable) obj);
            }
        });
        this.effectJob = a0VarA;
        this.effectCoroutineContext = coroutineContext.plus(eVar).plus(a0VarA);
        this.recomposerInfo = new c();
    }

    private final void A0(p0 composition) {
        synchronized (this.stateLock) {
            List<x1> list = this.movableContentAwaitingInsert;
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (Intrinsics.areEqual(list.get(i6).getComposition(), composition)) {
                    Unit unit = Unit.INSTANCE;
                    ArrayList arrayList = new ArrayList();
                    B0(arrayList, this, composition);
                    while (!arrayList.isEmpty()) {
                        C0(arrayList, null);
                        B0(arrayList, this, composition);
                    }
                    return;
                }
            }
        }
    }

    private static final void B0(List<x1> list, j3 j3Var, p0 p0Var) {
        list.clear();
        synchronized (j3Var.stateLock) {
            try {
                Iterator<x1> it = j3Var.movableContentAwaitingInsert.iterator();
                while (it.hasNext()) {
                    x1 next = it.next();
                    if (Intrinsics.areEqual(next.getComposition(), p0Var)) {
                        list.add(next);
                        it.remove();
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<p0> C0(List<x1> references, u0<Object> modifiedValues) {
        ArrayList<Pair<x1, x1>> arrayList;
        e2 e2VarE;
        HashMap map = new HashMap(references.size());
        int size = references.size();
        for (int i6 = 0; i6 < size; i6++) {
            x1 x1Var = references.get(i6);
            p0 composition = x1Var.getComposition();
            Object arrayList2 = map.get(composition);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(composition, arrayList2);
            }
            ((ArrayList) arrayList2).add(x1Var);
        }
        for (Map.Entry entry : map.entrySet()) {
            p0 p0Var = (p0) entry.getKey();
            List list = (List) entry.getValue();
            if (p0Var.v()) {
                w.v("Check failed");
            }
            androidx.compose.runtime.snapshots.b bVarN = androidx.compose.runtime.snapshots.g.INSTANCE.n(H0(p0Var), S0(p0Var, modifiedValues));
            try {
                androidx.compose.runtime.snapshots.g gVarL = bVarN.l();
                try {
                    synchronized (this.stateLock) {
                        try {
                            arrayList = new ArrayList(list.size());
                            int size2 = list.size();
                            for (int i7 = 0; i7 < size2; i7++) {
                                x1 x1Var2 = (x1) list.get(i7);
                                Object objM = p1.b.m(this.movableContentRemoved, x1Var2.c());
                                x1 x1Var3 = (x1) objM;
                                if (x1Var3 != null) {
                                    this.movableContentNestedStatesAvailable.f(x1Var3);
                                }
                                arrayList.add(TuplesKt.to(x1Var2, objM));
                            }
                            if (l.isMovingNestedMovableContentEnabled) {
                                int size3 = arrayList.size();
                                for (int i8 = 0; i8 < size3; i8++) {
                                    Pair<x1, x1> pair = arrayList.get(i8);
                                    if (pair.getSecond() == null && this.movableContentNestedStatesAvailable.d(((x1) pair.getFirst()).c())) {
                                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                                        for (Pair<x1, x1> pair2 : arrayList) {
                                            if (pair2.getSecond() == null && (e2VarE = this.movableContentNestedStatesAvailable.e(((x1) pair2.getFirst()).c())) != null) {
                                                x1 content = e2VarE.getContent();
                                                p1.b.a(this.movableContentNestedExtractionsPending, e2VarE.getContainer(), content);
                                                pair2 = TuplesKt.to(pair2.getFirst(), content);
                                            }
                                            arrayList3.add(pair2);
                                        }
                                        arrayList = arrayList3;
                                        break;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    int size4 = arrayList.size();
                    for (int i9 = 0; i9 < size4; i9++) {
                        if (arrayList.get(i9).getSecond() != null) {
                            int size5 = arrayList.size();
                            for (int i10 = 0; i10 < size5; i10++) {
                                if (arrayList.get(i10).getSecond() == null) {
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size6 = arrayList.size();
                                    for (int i11 = 0; i11 < size6; i11++) {
                                        Pair<x1, x1> pair3 = arrayList.get(i11);
                                        x1 x1Var4 = pair3.getSecond() == null ? (x1) pair3.getFirst() : null;
                                        if (x1Var4 != null) {
                                            arrayList4.add(x1Var4);
                                        }
                                    }
                                    synchronized (this.stateLock) {
                                        CollectionsKt.addAll(this.movableContentAwaitingInsert, arrayList4);
                                        Unit unit = Unit.INSTANCE;
                                    }
                                    ArrayList arrayList5 = new ArrayList(arrayList.size());
                                    int size7 = arrayList.size();
                                    for (int i12 = 0; i12 < size7; i12++) {
                                        Pair<x1, x1> pair4 = arrayList.get(i12);
                                        if (pair4.getSecond() != null) {
                                            arrayList5.add(pair4);
                                        }
                                    }
                                    arrayList = arrayList5;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    p0Var.p(arrayList);
                    Unit unit2 = Unit.INSTANCE;
                    bVarN.s(gVarL);
                    f0(bVarN);
                } catch (Throwable th2) {
                    bVarN.s(gVarL);
                    throw th2;
                }
            } catch (Throwable th3) {
                f0(bVarN);
                throw th3;
            }
        }
        return CollectionsKt.toList(map.keySet());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p0 D0(final p0 composition, final u0<Object> modifiedValues) {
        Set<p0> set;
        if (composition.v() || composition.e() || ((set = this.compositionsRemoved) != null && set.contains(composition))) {
            return null;
        }
        androidx.compose.runtime.snapshots.b bVarN = androidx.compose.runtime.snapshots.g.INSTANCE.n(H0(composition), S0(composition, modifiedValues));
        try {
            androidx.compose.runtime.snapshots.g gVarL = bVarN.l();
            if (modifiedValues != null) {
                try {
                    if (modifiedValues.e()) {
                        composition.r(new Function0() { // from class: n1.i3
                            public final Object invoke() {
                                return j3.E0(modifiedValues, composition);
                            }
                        });
                    }
                } catch (Throwable th) {
                    bVarN.s(gVarL);
                    throw th;
                }
            }
            boolean zQ = composition.q();
            bVarN.s(gVarL);
            f0(bVarN);
            if (zQ) {
                return composition;
            }
            return null;
        } catch (Throwable th2) {
            f0(bVarN);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x003e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0040 A[LOOP:0: B:5:0x000b->B:15:0x0040, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[EDGE_INSN: B:19:0x0043->B:16:0x0043 BREAK  A[LOOP:0: B:5:0x000b->B:15:0x0040], SYNTHETIC] */
    public static final Unit E0(u0 u0Var, p0 p0Var) {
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
                            p0Var.w(objArr[(i6 << 3) + i8]);
                        }
                        j6 >>= 8;
                    }
                    if (i7 != 8) {
                        break;
                    }
                    if (i6 != length) {
                        break;
                    }
                    i6++;
                }
            }
        }
        return Unit.INSTANCE;
    }

    private final void F0(Throwable e6, p0 failedInitialComposition, boolean recoverable) throws Throwable {
        if (!F.get().booleanValue() || (e6 instanceof k)) {
            synchronized (this.stateLock) {
                b bVar = this.errorState;
                if (bVar != null) {
                    throw bVar.getCause();
                }
                this.errorState = new b(false, e6);
                Unit unit = Unit.INSTANCE;
            }
            throw e6;
        }
        synchronized (this.stateLock) {
            try {
                l0.a("Error was captured in composition while live edit was enabled.", e6);
                this.compositionsAwaitingApply.clear();
                this.compositionInvalidations.j();
                this.snapshotInvalidations = new u0<>(0, 1, null);
                this.movableContentAwaitingInsert.clear();
                p1.b.c(this.movableContentRemoved);
                this.movableContentStatesAvailable.k();
                this.errorState = new b(recoverable, e6);
                if (failedInitialComposition != null) {
                    L0(failedInitialComposition);
                }
                l0();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* synthetic */ void G0(j3 j3Var, Throwable th, p0 p0Var, boolean z5, int i6, Object obj) throws Throwable {
        if ((i6 & 2) != 0) {
            p0Var = null;
        }
        if ((i6 & 4) != 0) {
            z5 = false;
        }
        j3Var.F0(th, p0Var, z5);
    }

    private final Function1<Object, Unit> H0(final p0 composition) {
        return new Function1() { // from class: n1.d3
            public final Object invoke(Object obj) {
                return j3.I0(composition, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I0(p0 p0Var, Object obj) {
        p0Var.a(obj);
        return Unit.INSTANCE;
    }

    private final Object J0(Function3<? super p0, ? super r1, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super Unit> continuation) {
        Object objG = i.g(this.broadcastFrameClock, new f(function3, t1.a(continuation.getContext()), null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean K0() {
        boolean zT0;
        CollectionsKt.emptyList();
        synchronized (this.stateLock) {
            if (this.snapshotInvalidations.d()) {
                return t0();
            }
            List<p0> listY0 = y0();
            Set<? extends Object> setA = p1.f.a(this.snapshotInvalidations);
            this.snapshotInvalidations = new u0<>(0, 1, null);
            try {
                int size = listY0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    listY0.get(i6).s(setA);
                    if (((d) this._state.getValue()).compareTo(d.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (this.stateLock) {
                    if (l0() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zT0 = t0();
                }
                return zT0;
            } catch (Throwable th) {
                synchronized (this.stateLock) {
                    this.snapshotInvalidations.j(setA);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L0(p0 composition) {
        List arrayList = this.failedCompositions;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.failedCompositions = arrayList;
        }
        if (!arrayList.contains(composition)) {
            arrayList.add(composition);
        }
        O0(composition);
    }

    private final void M0(p0 composition) {
        q0<m> q0Var = this.registrationObservers;
        if (q0Var != null) {
            Object[] objArr = q0Var.content;
            int i6 = q0Var._size;
            for (int i7 = 0; i7 < i6; i7++) {
                m mVar = (m) objArr[i7];
                if (composition instanceof s) {
                    mVar.b((s) composition);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N0(f2 callingJob) {
        synchronized (this.stateLock) {
            Throwable th = this.closeCause;
            if (th != null) {
                throw th;
            }
            if (((d) this._state.getValue()).compareTo(d.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (this.runnerJob != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            this.runnerJob = callingJob;
            l0();
        }
    }

    private final void O0(p0 composition) {
        if (this._knownCompositions.remove(composition)) {
            this._knownCompositionsCache = null;
            R0(composition);
        }
    }

    private final void R0(p0 composition) {
        q0<m> q0Var = this.registrationObservers;
        if (q0Var != null) {
            Object[] objArr = q0Var.content;
            int i6 = q0Var._size;
            for (int i7 = 0; i7 < i6; i7++) {
                m mVar = (m) objArr[i7];
                if (composition instanceof s) {
                    mVar.a((s) composition);
                }
            }
        }
    }

    private final Function1<Object, Unit> S0(final p0 composition, final u0<Object> modifiedValues) {
        return new Function1() { // from class: n1.e3
            public final Object invoke(Object obj) {
                return j3.T0(composition, modifiedValues, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T0(p0 p0Var, u0 u0Var, Object obj) {
        p0Var.w(obj);
        if (u0Var != null) {
            u0Var.h(obj);
        }
        return Unit.INSTANCE;
    }

    private final void e0(p0 composition) {
        this._knownCompositions.add(composition);
        this._knownCompositionsCache = null;
    }

    private final void f0(androidx.compose.runtime.snapshots.b snapshot) {
        try {
            if (snapshot.C() instanceof h.a) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            snapshot.d();
        } catch (Throwable th) {
            snapshot.d();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object g0(Continuation<? super Unit> continuation) {
        Continuation continuation2;
        if (u0()) {
            return Unit.INSTANCE;
        }
        Continuation pVar = new p(IntrinsicsKt.intercepted(continuation), 1);
        pVar.C();
        synchronized (this.stateLock) {
            if (u0()) {
                continuation2 = pVar;
            } else {
                this.workContinuation = pVar;
                continuation2 = null;
            }
        }
        if (continuation2 != null) {
            Result.Companion companion = Result.Companion;
            continuation2.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        }
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objU : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(j3 j3Var) {
        n<Unit> nVarL0;
        synchronized (j3Var.stateLock) {
            nVarL0 = j3Var.l0();
            if (((d) j3Var._state.getValue()).compareTo(d.ShuttingDown) <= 0) {
                throw r1.a("Recomposer shutdown; frame clock awaiter will never resume", j3Var.closeCause);
            }
        }
        if (nVarL0 != null) {
            Result.Companion companion = Result.Companion;
            nVarL0.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        }
        return Unit.INSTANCE;
    }

    private final void j0() {
        Iterator<T> it = y0().iterator();
        while (it.hasNext()) {
            R0((p0) it.next());
        }
        this._knownCompositions.clear();
        this._knownCompositionsCache = CollectionsKt.emptyList();
    }

    private static final void k0(j3 j3Var, x1 x1Var, x1 x1Var2) {
        List<x1> listF = x1Var2.f();
        if (listF != null) {
            int size = listF.size();
            for (int i6 = 0; i6 < size; i6++) {
                x1 x1Var3 = listF.get(i6);
                j3Var.movableContentNestedStatesAvailable.b(x1Var3.c(), new e2(x1Var3, x1Var));
                k0(j3Var, x1Var, x1Var3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n<Unit> l0() {
        d dVar;
        if (((d) this._state.getValue()).compareTo(d.ShuttingDown) <= 0) {
            j0();
            this.snapshotInvalidations = new u0<>(0, 1, null);
            this.compositionInvalidations.j();
            this.compositionsAwaitingApply.clear();
            this.movableContentAwaitingInsert.clear();
            this.failedCompositions = null;
            n<? super Unit> nVar = this.workContinuation;
            if (nVar != null) {
                n.a.a(nVar, (Throwable) null, 1, (Object) null);
            }
            this.workContinuation = null;
            this.errorState = null;
            return null;
        }
        if (this.errorState != null) {
            dVar = d.Inactive;
        } else if (this.runnerJob == null) {
            this.snapshotInvalidations = new u0<>(0, 1, null);
            this.compositionInvalidations.j();
            dVar = s0() ? d.InactivePendingWork : d.Inactive;
        } else {
            dVar = (this.compositionInvalidations.getSize() == 0 && !this.snapshotInvalidations.e() && this.compositionsAwaitingApply.isEmpty() && this.movableContentAwaitingInsert.isEmpty() && this.concurrentCompositionsOutstanding <= 0 && !s0() && !p1.b.k(this.movableContentRemoved)) ? d.Idle : d.PendingWork;
        }
        this._state.setValue(dVar);
        if (dVar != d.PendingWork) {
            return null;
        }
        n<? super Unit> nVar2 = this.workContinuation;
        this.workContinuation = null;
        return nVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0() {
        int i6;
        a1 a1VarF;
        synchronized (this.stateLock) {
            try {
                if (p1.b.k(this.movableContentRemoved)) {
                    a1 a1VarQ = p1.b.q(this.movableContentRemoved);
                    p1.b.c(this.movableContentRemoved);
                    this.movableContentNestedStatesAvailable.c();
                    p1.b.c(this.movableContentNestedExtractionsPending);
                    q0 q0Var = new q0(a1VarQ.get_size());
                    Object[] objArr = a1VarQ.content;
                    int i7 = a1VarQ._size;
                    for (int i8 = 0; i8 < i7; i8++) {
                        x1 x1Var = (x1) objArr[i8];
                        q0Var.n(TuplesKt.to(x1Var, this.movableContentStatesAvailable.e(x1Var)));
                    }
                    this.movableContentStatesAvailable.k();
                    a1VarF = q0Var;
                } else {
                    a1VarF = b1.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object[] objArr2 = a1VarF.content;
        int i9 = a1VarF._size;
        for (i6 = 0; i6 < i9; i6++) {
            Pair pair = (Pair) objArr2[i6];
            x1 x1Var2 = (x1) pair.component1();
            w1 w1Var = (w1) pair.component2();
            if (w1Var != null) {
                x1Var2.getComposition().i(w1Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n0(final j3 j3Var, final Throwable th) {
        n<? super Unit> nVar;
        n<? super Unit> nVar2;
        CancellationException cancellationExceptionA = r1.a("Recomposer effect job completed", th);
        synchronized (j3Var.stateLock) {
            try {
                f2 f2Var = j3Var.runnerJob;
                nVar = null;
                if (f2Var != null) {
                    j3Var._state.setValue(d.ShuttingDown);
                    if (j3Var.isClosed) {
                        nVar2 = j3Var.workContinuation;
                        if (nVar2 != null) {
                        }
                        j3Var.workContinuation = null;
                        f2Var.invokeOnCompletion(new Function1() { // from class: n1.h3
                            public final Object invoke(Object obj) {
                                return j3.o0(this.f19554a, th, (Throwable) obj);
                            }
                        });
                        nVar = nVar2;
                    } else {
                        f2Var.cancel(cancellationExceptionA);
                    }
                    nVar2 = null;
                    j3Var.workContinuation = null;
                    f2Var.invokeOnCompletion(new Function1() { // from class: n1.h3
                        public final Object invoke(Object obj) {
                            return j3.o0(this.f19554a, th, (Throwable) obj);
                        }
                    });
                    nVar = nVar2;
                } else {
                    j3Var.closeCause = cancellationExceptionA;
                    j3Var._state.setValue(d.ShutDown);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (nVar != null) {
            Result.Companion companion = Result.Companion;
            nVar.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(j3 j3Var, Throwable th, Throwable th2) {
        synchronized (j3Var.stateLock) {
            if (th == null) {
                th = null;
            } else if (th2 != null) {
                try {
                    if (th2 instanceof CancellationException) {
                        th2 = null;
                    }
                    if (th2 != null) {
                        ExceptionsKt.addSuppressed(th, th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            j3Var.closeCause = th;
            j3Var._state.setValue(d.ShutDown);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r0() {
        boolean zS0;
        synchronized (this.stateLock) {
            zS0 = s0();
        }
        return zS0;
    }

    private final boolean s0() {
        return !this.frameClockPaused && this.broadcastFrameClock.k();
    }

    private final boolean t0() {
        return this.compositionInvalidations.getSize() != 0 || s0() || p1.b.k(this.movableContentRemoved);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u0() {
        boolean z5;
        synchronized (this.stateLock) {
            z5 = this.snapshotInvalidations.e() || this.compositionInvalidations.getSize() != 0 || s0();
        }
        return z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean v0() {
        boolean z5;
        synchronized (this.stateLock) {
            z5 = this.isClosed;
        }
        if (!z5) {
            return true;
        }
        Iterator it = this.effectJob.getChildren().iterator();
        while (it.hasNext()) {
            if (((f2) it.next()).isActive()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<p0> x0() {
        List<p0> listY0;
        synchronized (this.stateLock) {
            listY0 = y0();
        }
        return listY0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<p0> y0() {
        List list = this._knownCompositionsCache;
        if (list != null) {
            return list;
        }
        List<p0> list2 = this._knownCompositions;
        List<p0> listEmptyList = list2.isEmpty() ? CollectionsKt.emptyList() : new ArrayList(list2);
        this._knownCompositionsCache = listEmptyList;
        return listEmptyList;
    }

    public final void P0() {
        n<Unit> nVarL0;
        synchronized (this.stateLock) {
            if (this.frameClockPaused) {
                this.frameClockPaused = false;
                nVarL0 = l0();
            } else {
                nVarL0 = null;
            }
        }
        if (nVarL0 != null) {
            Result.Companion companion = Result.Companion;
            nVarL0.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        }
    }

    @Nullable
    public final Object Q0(@NotNull Continuation<? super Unit> continuation) {
        Object objJ0 = J0(new g(null), continuation);
        return objJ0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJ0 : Unit.INSTANCE;
    }

    @Override // p008n1.y
    public void a(@NotNull p0 composition, @NotNull Function2<? super m, ? super Integer, Unit> content) throws Throwable {
        d dVar;
        boolean z5;
        boolean zV = composition.v();
        synchronized (this.stateLock) {
            d dVar2 = (d) this._state.getValue();
            dVar = d.ShuttingDown;
            if (dVar2.compareTo(dVar) > 0) {
                boolean zContains = y0().contains(composition);
                z5 = !zContains;
                if (!zContains) {
                    M0(composition);
                }
            } else {
                z5 = true;
            }
        }
        try {
            androidx.compose.runtime.snapshots.g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
            androidx.compose.runtime.snapshots.b bVarN = companion.n(H0(composition), S0(composition, null));
            try {
                androidx.compose.runtime.snapshots.g gVarL = bVarN.l();
                try {
                    composition.m(content);
                    Unit unit = Unit.INSTANCE;
                    bVarN.s(gVarL);
                    f0(bVarN);
                    synchronized (this.stateLock) {
                        try {
                            if (((d) this._state.getValue()).compareTo(dVar) <= 0) {
                                R0(composition);
                            } else if (!y0().contains(composition)) {
                                e0(composition);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (!zV) {
                        companion.f();
                    }
                    try {
                        A0(composition);
                        try {
                            composition.u();
                            composition.o();
                            if (zV) {
                                return;
                            }
                            companion.f();
                        } catch (Throwable th2) {
                            G0(this, th2, null, false, 6, null);
                        }
                    } catch (Throwable th3) {
                        F0(th3, composition, true);
                    }
                } catch (Throwable th4) {
                    try {
                        bVarN.s(gVarL);
                        throw th4;
                    } catch (Throwable th5) {
                        th = th5;
                        Throwable th6 = th;
                        try {
                            f0(bVarN);
                            throw th6;
                        } catch (Throwable th7) {
                            th = th7;
                            Throwable th8 = th;
                            if (z5) {
                                synchronized (this.stateLock) {
                                    this.R0(composition);
                                    Unit unit2 = Unit.INSTANCE;
                                }
                            }
                            this.F0(th8, composition, true);
                        }
                    }
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            this = this;
        }
    }

    @Override // p008n1.y
    @NotNull
    public h1<a3> b(@NotNull p0 composition, @NotNull x3 shouldPause, @NotNull Function2<? super m, ? super Integer, Unit> content) {
        try {
            x3 x3VarH = composition.h(shouldPause);
            try {
                a(composition, content);
                h1<a3> h1VarA = (u0) this.pausedScopes.a();
                if (h1VarA == null) {
                    h1VarA = i1.a();
                }
                composition.h(x3VarH);
                this.pausedScopes.b(null);
                return h1VarA;
            } catch (Throwable th) {
                composition.h(x3VarH);
                throw th;
            }
        } catch (Throwable th2) {
            this.pausedScopes.b(null);
            throw th2;
        }
    }

    @Override // p008n1.y
    public void c(@NotNull x1 reference) {
        n<Unit> nVarL0;
        synchronized (this.stateLock) {
            try {
                p1.b.a(this.movableContentRemoved, reference.c(), reference);
                if (reference.f() != null) {
                    k0(this, reference, reference);
                }
                nVarL0 = l0();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (nVarL0 != null) {
            Result.Companion companion = Result.Companion;
            nVarL0.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        }
    }

    @Override // p008n1.y
    public boolean e() {
        return F.get().booleanValue();
    }

    @Override // p008n1.y
    /* JADX INFO: renamed from: f */
    public boolean getCollectingParameterInformation() {
        return false;
    }

    @Override // p008n1.y
    /* JADX INFO: renamed from: g */
    public boolean getCollectingSourceInformation() {
        return w.E();
    }

    @Override // p008n1.y
    /* JADX INFO: renamed from: h */
    public long getCompositeKeyHashCode() {
        return CameraAccessExceptionCompat.CAMERA_DEPRECATED_HAL;
    }

    @Override // p008n1.y
    @Nullable
    public x i() {
        return null;
    }

    public final void i0() {
        synchronized (this.stateLock) {
            try {
                if (((d) this._state.getValue()).compareTo(d.Idle) >= 0) {
                    this._state.setValue(d.ShuttingDown);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        f2.a.b(this.effectJob, (CancellationException) null, 1, (Object) null);
    }

    @Override // p008n1.y
    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public CoroutineContext getEffectCoroutineContext() {
        return this.effectCoroutineContext;
    }

    @Override // p008n1.y
    public void m(@NotNull x1 reference) {
        n<Unit> nVarL0;
        synchronized (this.stateLock) {
            this.movableContentAwaitingInsert.add(reference);
            nVarL0 = l0();
        }
        if (nVarL0 != null) {
            Result.Companion companion = Result.Companion;
            nVarL0.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        }
    }

    @Override // p008n1.y
    public void n(@NotNull p0 composition) {
        n<Unit> nVarL0;
        synchronized (this.stateLock) {
            if (this.compositionInvalidations.k(composition)) {
                nVarL0 = null;
            } else {
                this.compositionInvalidations.d(composition);
                nVarL0 = l0();
            }
        }
        if (nVarL0 != null) {
            Result.Companion companion = Result.Companion;
            nVarL0.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x006d A[Catch: all -> 0x0063, LOOP:0: B:9:0x002d->B:21:0x006d, LOOP_END, TryCatch #0 {all -> 0x0063, blocks: (B:4:0x0009, B:6:0x001a, B:9:0x002d, B:11:0x003d, B:13:0x0049, B:15:0x0052, B:18:0x0065, B:21:0x006d, B:22:0x0070), top: B:27:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[EDGE_INSN: B:30:0x0070->B:22:0x0070 BREAK  A[LOOP:0: B:9:0x002d->B:21:0x006d], SYNTHETIC] */
    @Override // p008n1.y
    public void o(@NotNull x1 reference, @NotNull w1 data, @NotNull p008n1.d<?> applier) {
        synchronized (this.stateLock) {
            try {
                this.movableContentStatesAvailable.x(reference, data);
                a1<x1> a1VarH = p1.b.h(this.movableContentNestedExtractionsPending, reference);
                if (a1VarH.h()) {
                    f1<x1, w1> f1VarE = data.e(applier, a1VarH);
                    Object[] objArr = f1VarE.keys;
                    Object[] objArr2 = f1VarE.values;
                    long[] jArr = f1VarE.metadata;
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
                                        Object obj = objArr[i9];
                                        this.movableContentStatesAvailable.x((x1) obj, (w1) objArr2[i9]);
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
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p008n1.y
    @Nullable
    public w1 p(@NotNull x1 reference) {
        w1 w1VarU;
        synchronized (this.stateLock) {
            w1VarU = this.movableContentStatesAvailable.u(reference);
        }
        return w1VarU;
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public final long getChangeCount() {
        return this.changeCount;
    }

    @Override // p008n1.y
    @NotNull
    public h1<a3> q(@NotNull p0 composition, @NotNull x3 shouldPause, @NotNull h1<a3> invalidScopes) {
        try {
            K0();
            composition.s(p1.f.a(invalidScopes));
            x3 x3VarH = composition.h(shouldPause);
            try {
                p0 p0VarD0 = D0(composition, null);
                if (p0VarD0 != null) {
                    A0(composition);
                    p0VarD0.u();
                    p0VarD0.o();
                }
                h1<a3> h1VarA = (u0) this.pausedScopes.a();
                if (h1VarA == null) {
                    h1VarA = i1.a();
                }
                composition.h(x3VarH);
                this.pausedScopes.b(null);
                return h1VarA;
            } catch (Throwable th) {
                composition.h(x3VarH);
                throw th;
            }
        } catch (Throwable th2) {
            this.pausedScopes.b(null);
            throw th2;
        }
    }

    @NotNull
    public final StateFlow<d> q0() {
        return this._state;
    }

    @Override // p008n1.y
    public void r(@NotNull Set<a2.e> table) {
    }

    @Override // p008n1.y
    public void t(@NotNull a3 scope) {
        u0<a3> u0VarA = this.pausedScopes.a();
        if (u0VarA == null) {
            u0VarA = i1.b();
            this.pausedScopes.b(u0VarA);
        }
        u0VarA.h(scope);
    }

    @Override // p008n1.y
    public void u(@NotNull p0 composition) {
        synchronized (this.stateLock) {
            try {
                Set linkedHashSet = this.compositionsRemoved;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.compositionsRemoved = linkedHashSet;
                }
                linkedHashSet.add(composition);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public final Object w0(@NotNull Continuation<? super Unit> continuation) {
        Object objC = k.C(q0(), new e(null), continuation);
        return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
    }

    @Override // p008n1.y
    public void x(@NotNull p0 composition) {
        synchronized (this.stateLock) {
            O0(composition);
            this.compositionInvalidations.s(composition);
            this.compositionsAwaitingApply.remove(composition);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void z0() {
        synchronized (this.stateLock) {
            this.frameClockPaused = true;
            Unit unit = Unit.INSTANCE;
        }
    }
}
