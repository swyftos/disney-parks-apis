package androidx.compose.runtime;

import androidx.collection.h1;
import androidx.collection.t0;
import androidx.compose.runtime.b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import p008k1.StaticValueHolder;
import p008k1.a2;
import p008k1.b2;
import p008k1.b3;
import p008k1.c3;
import p008k1.d3;
import p008k1.e3;
import p008k1.h2;
import p008k1.i2;
import p008k1.j1;
import p008k1.k1;
import p008k1.m3;
import p008k1.o1;
import p008k1.r3;
import p008k1.u0;
import p008k1.x2;
import p008k1.y0;
import p008k1.y2;
import s1.IntRef;
import x1.ComposeStackTraceFrame;
import x1.ObjectLocation;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u009a\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b*\u0002»\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0004\u0080\u0003ï\u0001BQ\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010\u0016J\u0019\u0010$\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b$\u0010%J\u0011\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020)2\u0006\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020)2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00142\u0006\u00103\u001a\u00020)H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u0010\u0016J\u000f\u00107\u001a\u00020\u0014H\u0002¢\u0006\u0004\b7\u0010\u0016J\u000f\u00108\u001a\u00020\u0014H\u0002¢\u0006\u0004\b8\u0010\u0016J!\u0010<\u001a\u00020\u00142\u0006\u0010:\u001a\u0002092\b\u0010;\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b<\u0010=J3\u0010A\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010>\u001a\u0004\u0018\u00010\u001d2\u0006\u0010@\u001a\u00020?2\b\u0010;\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\bA\u0010BJ!\u0010E\u001a\u00020\u00142\u0006\u0010:\u001a\u0002092\b\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010I\u001a\u00020\u00142\u0006\u0010G\u001a\u00020\u00192\u0006\u0010H\u001a\u000209H\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u00142\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0014H\u0002¢\u0006\u0004\bM\u0010\u0016J\u0017\u0010O\u001a\u00020\u00192\u0006\u0010N\u001a\u00020\u0019H\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010R\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u00192\u0006\u0010Q\u001a\u00020\u0019H\u0002¢\u0006\u0004\bR\u0010SJ/\u0010W\u001a\u00020\u00192\u0006\u0010T\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u00192\u0006\u0010U\u001a\u00020\u00192\u0006\u0010V\u001a\u00020\u0019H\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\bY\u0010PJ\u0017\u0010Z\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\bZ\u0010PJ\u001f\u0010\\\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u00192\u0006\u0010[\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\\\u0010SJ\u000f\u0010]\u001a\u00020\u0014H\u0002¢\u0006\u0004\b]\u0010\u0016J'\u0010a\u001a\u00020\u00142\u0006\u0010^\u001a\u00020\u00192\u0006\u0010_\u001a\u00020\u00192\u0006\u0010`\u001a\u00020\u0019H\u0002¢\u0006\u0004\ba\u0010bJ\u001f\u0010d\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u00192\u0006\u0010c\u001a\u00020\u0019H\u0002¢\u0006\u0004\bd\u0010SJ/\u0010h\u001a\u00060ej\u0002`f2\u0006\u0010,\u001a\u00020\u00192\u0006\u0010U\u001a\u00020\u00192\n\u0010g\u001a\u00060ej\u0002`fH\u0002¢\u0006\u0004\bh\u0010iJ\u001b\u0010k\u001a\u00020\u0019*\u00020j2\u0006\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0014H\u0002¢\u0006\u0004\bm\u0010\u0016J\u000f\u0010n\u001a\u00020\u0014H\u0002¢\u0006\u0004\bn\u0010\u0016J\u0017\u0010q\u001a\u00020\u00142\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bq\u0010rJ%\u0010u\u001a\u0010\u0012\u0004\u0012\u00020t\u0012\u0004\u0012\u00020\u0014\u0018\u00010s2\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bu\u0010vJ9\u0010|\u001a\u00020\u00142\u000e\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0w2\u0006\u0010y\u001a\u00020)2\b\u0010z\u001a\u0004\u0018\u00010\u001d2\u0006\u0010{\u001a\u000209H\u0002¢\u0006\u0004\b|\u0010}J1\u0010\u0082\u0001\u001a\u00020\u00142\u001d\u0010\u0081\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u00010\u007f0~H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001Jp\u0010\u008b\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u0084\u00012\f\b\u0002\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00012\f\b\u0002\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u00012\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u00192\u001d\b\u0002\u0010\u0088\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020o\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u007f0~2\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0089\u0001H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0019\u0010\u008e\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010~H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J,\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010~2\u0006\u0010,\u001a\u00020\u00192\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J9\u0010\u0095\u0001\u001a\u00020\u00142\u0014\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u001d0\u0093\u00012\u000f\u0010x\u001a\u000b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0089\u0001H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J \u0010\u0097\u0001\u001a\u0004\u0018\u00010\u001d*\u00020j2\u0006\u0010N\u001a\u00020\u0019H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0011\u0010\u0099\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0099\u0001\u0010\u0016J\u0011\u0010\u009a\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u009a\u0001\u0010\u0016J\u001b\u0010\u009c\u0001\u001a\u00020\u00142\u0007\u0010\u009b\u0001\u001a\u00020&H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0011\u0010\u009e\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u009e\u0001\u0010\u0016J\u001a\u0010 \u0001\u001a\u00020\u00142\u0007\u0010\u009f\u0001\u001a\u00020\u0019H\u0002¢\u0006\u0005\b \u0001\u0010\u001cJ\u0011\u0010¡\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¡\u0001\u0010\u0016J\u0011\u0010¢\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¢\u0001\u0010\u0016J\u0011\u0010£\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b£\u0001\u0010\u0016J\u0019\u0010¤\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0005\b¤\u0001\u0010\u001cJ\u0011\u0010¥\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b¥\u0001\u0010\u0016J\u0019\u0010¦\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0005\b¦\u0001\u0010\u001cJ\u0011\u0010§\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b§\u0001\u0010\u0016J\u0011\u0010¨\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b¨\u0001\u0010\u0016J\u0011\u0010©\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b©\u0001\u0010\u0016J#\u0010ª\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0005\bª\u0001\u0010 J\u0011\u0010«\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b«\u0001\u0010\u0016J\u0011\u0010¬\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0005\b¬\u0001\u0010\u0016J\u0011\u0010\u00ad\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u00ad\u0001\u0010\u0016J\u0011\u0010®\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0005\b®\u0001\u0010\u0016J\u0011\u0010¯\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0005\b¯\u0001\u0010\u0016J\u0011\u0010°\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b°\u0001\u0010\u0016J\u0011\u0010±\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b±\u0001\u0010\u0016J)\u0010³\u0001\u001a\u00020\u0014\"\u0005\b\u0000\u0010ª\u00012\u000e\u0010²\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0089\u0001H\u0016¢\u0006\u0006\b³\u0001\u0010´\u0001J\u0011\u0010µ\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bµ\u0001\u0010\u0016J\u0011\u0010¶\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¶\u0001\u0010\u0016J#\u0010·\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0005\b·\u0001\u0010 J\u0011\u0010¸\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¸\u0001\u0010\u0016J\u0011\u0010¹\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¹\u0001\u0010\u0016J\u0011\u0010º\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bº\u0001\u0010\u0016J\u000f\u0010»\u0001\u001a\u00020\u0014¢\u0006\u0005\b»\u0001\u0010\u0016J\u000f\u0010¼\u0001\u001a\u00020\u0014¢\u0006\u0005\b¼\u0001\u0010\u0016J\u001a\u0010¾\u0001\u001a\u00020\u00142\u0007\u0010½\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b¾\u0001\u0010\u001cJJ\u0010Á\u0001\u001a\u00020\u0014\"\u0005\b\u0000\u0010³\u0001\"\u0005\b\u0001\u0010ª\u00012\u0006\u0010#\u001a\u00028\u00002 \u0010\u008a\u0001\u001a\u001b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00140¿\u0001¢\u0006\u0003\bÀ\u0001H\u0016¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u0014\u0010Ã\u0001\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u0014\u0010Å\u0001\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0006\bÅ\u0001\u0010Ä\u0001J\u001c\u0010Æ\u0001\u001a\u0002092\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u001c\u0010\u0084\u0001\u001a\u0002092\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0006\b\u0084\u0001\u0010Ç\u0001J\u001b\u0010É\u0001\u001a\u0002092\u0007\u0010#\u001a\u00030È\u0001H\u0017¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u001a\u0010Ë\u0001\u001a\u0002092\u0006\u0010#\u001a\u000209H\u0017¢\u0006\u0006\bË\u0001\u0010Ì\u0001J\u001b\u0010Î\u0001\u001a\u0002092\u0007\u0010#\u001a\u00030Í\u0001H\u0017¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u001a\u0010Ð\u0001\u001a\u0002092\u0006\u0010#\u001a\u00020eH\u0017¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J\u001a\u0010Ò\u0001\u001a\u0002092\u0006\u0010#\u001a\u00020\u0019H\u0017¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u001b\u0010Ô\u0001\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0005\bÔ\u0001\u0010%J\u001b\u0010Õ\u0001\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0005\bÕ\u0001\u0010%J\"\u0010×\u0001\u001a\u00020\u00142\u000e\u0010Ö\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0089\u0001H\u0016¢\u0006\u0006\b×\u0001\u0010´\u0001J\u001f\u0010Ù\u0001\u001a\u00020\u00142\u000b\u0010#\u001a\u0007\u0012\u0002\b\u00030Ø\u0001H\u0017¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u0011\u0010Û\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bÛ\u0001\u0010\u0016J)\u0010Þ\u0001\u001a\u00020\u00142\u0015\u0010Ý\u0001\u001a\u0010\u0012\u000b\b\u0001\u0012\u0007\u0012\u0002\b\u00030Ø\u00010Ü\u0001H\u0017¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J\u0011\u0010à\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bà\u0001\u0010\u0016J(\u0010â\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010ª\u00012\r\u0010\u001a\u001a\t\u0012\u0004\u0012\u00028\u00000á\u0001H\u0017¢\u0006\u0006\bâ\u0001\u0010ã\u0001J\u0012\u0010ä\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0006\bä\u0001\u0010å\u0001J%\u0010ç\u0001\u001a\u0002092\u0006\u0010p\u001a\u00020o2\t\u0010æ\u0001\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0006\bç\u0001\u0010è\u0001J\u0011\u0010é\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bé\u0001\u0010\u0016J$\u0010ì\u0001\u001a\u0002092\u0007\u0010ê\u0001\u001a\u0002092\u0007\u0010ë\u0001\u001a\u00020\u0019H\u0017¢\u0006\u0006\bì\u0001\u0010í\u0001J\u0011\u0010î\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bî\u0001\u0010\u0016J\u001a\u0010ï\u0001\u001a\u00020\u00142\u0007\u0010Æ\u0001\u001a\u000209H\u0017¢\u0006\u0005\bï\u0001\u0010LJ\u001a\u0010ð\u0001\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0006\bð\u0001\u0010ñ\u0001J\u0015\u0010ó\u0001\u001a\u0005\u0018\u00010ò\u0001H\u0017¢\u0006\u0006\bó\u0001\u0010ô\u0001J1\u0010õ\u0001\u001a\u00020\u00142\u001d\u0010\u0081\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u00010\u007f0~H\u0017¢\u0006\u0006\bõ\u0001\u0010\u0083\u0001J#\u0010ö\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010~2\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0006\bö\u0001\u0010÷\u0001J\u0017\u0010ø\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010~¢\u0006\u0006\bø\u0001\u0010\u008f\u0001JC\u0010û\u0001\u001a\u00020\u00142\u0014\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u001d0\u0093\u00012\r\u0010x\u001a\t\u0012\u0004\u0012\u00020\u00140\u0089\u00012\n\u0010ú\u0001\u001a\u0005\u0018\u00010ù\u0001H\u0000¢\u0006\u0006\bû\u0001\u0010ü\u0001J\"\u0010ý\u0001\u001a\u00020\u00142\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0089\u0001H\u0000¢\u0006\u0006\bý\u0001\u0010´\u0001J4\u0010þ\u0001\u001a\u0002092\u0014\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u001d0\u0093\u00012\n\u0010ú\u0001\u001a\u0005\u0018\u00010ù\u0001H\u0000¢\u0006\u0006\bþ\u0001\u0010ÿ\u0001J&\u0010\u0080\u0002\u001a\u00020\u00142\u0014\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u001d0\u0093\u0001¢\u0006\u0006\b\u0080\u0002\u0010\u0081\u0002J\u0014\u0010\u0082\u0002\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0006\b\u0082\u0002\u0010Ä\u0001J\u001b\u0010\u0083\u0002\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0005\b\u0083\u0002\u0010%J\u001b\u0010\u0085\u0002\u001a\u00020\u00142\u0007\u0010p\u001a\u00030\u0084\u0002H\u0016¢\u0006\u0006\b\u0085\u0002\u0010\u0086\u0002R\"\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bï\u0001\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010\u008c\u0002R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010\u008d\u0002R\u0018\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u008f\u0002R\u0018\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010\u008f\u0002R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010\u0090\u0002R\u001e\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0091\u0002\u0010\u0092\u0002\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002R \u0010\u0097\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010C0\u0095\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010\u0096\u0002R\u001b\u0010\u0099\u0002\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010\u0098\u0002R\u0019\u0010\u009a\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010\u0083\u0002R\u0019\u0010\u009b\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010\u0083\u0002R\u0019\u0010\u009c\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010\u0083\u0002R\u0018\u0010\u009f\u0002\u001a\u00030\u009d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010\u009e\u0002R\u001c\u0010¢\u0002\u001a\u0005\u0018\u00010 \u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010¡\u0002R\u001c\u0010¥\u0002\u001a\u0005\u0018\u00010£\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¤\u0002R\u0019\u0010¦\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010¥\u0001R\u0019\u0010¨\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0002\u0010¥\u0001R\u0019\u0010©\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¥\u0001R\u001f\u0010\u0088\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00020ª\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010¬\u0002R\u0018\u0010\u00ad\u0002\u001a\u00030\u009d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010\u009e\u0002R\u0019\u0010¯\u0002\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010®\u0002R\"\u0010²\u0002\u001a\u000b\u0012\u0004\u0012\u00020)\u0018\u00010°\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010±\u0002R\u0019\u0010³\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010¥\u0001R\u0018\u0010´\u0002\u001a\u00030\u009d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010\u009e\u0002R\u0019\u0010µ\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010¥\u0001R\u0019\u0010¶\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010\u0083\u0002R\u0019\u0010¸\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0002\u0010\u0083\u0002R\u0019\u0010¹\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010\u0083\u0002R\u0019\u0010º\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010¥\u0001R\u0018\u0010½\u0002\u001a\u00030»\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bó\u0001\u0010¼\u0002R\u001e\u0010¾\u0002\u001a\t\u0012\u0004\u0012\u00020o0\u0095\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010\u0096\u0002R)\u0010Â\u0002\u001a\u0002092\u0006\u0010#\u001a\u0002098\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\b¿\u0002\u0010¥\u0001\u001a\u0006\bÀ\u0002\u0010Á\u0002R)\u0010Ä\u0002\u001a\u0002092\u0006\u0010#\u001a\u0002098\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\b\u0083\u0002\u0010¥\u0001\u001a\u0006\bÃ\u0002\u0010Á\u0002R)\u0010Ê\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010Å\u0002\u001a\u0006\bÆ\u0002\u0010Ç\u0002\"\u0006\bÈ\u0002\u0010É\u0002R)\u0010Ï\u0002\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010\u008c\u0002\u001a\u0006\bË\u0002\u0010Ì\u0002\"\u0006\bÍ\u0002\u0010Î\u0002R\u001a\u0010Ó\u0002\u001a\u00030Ð\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0002\u0010Ò\u0002R\u0019\u0010Ô\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¥\u0001R\u001b\u0010Õ\u0002\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010®\u0002R+\u0010Ú\u0002\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0082\u0002\u0010\u008f\u0002\u001a\u0006\bÖ\u0002\u0010×\u0002\"\u0006\bØ\u0002\u0010Ù\u0002R\u0018\u0010Ý\u0002\u001a\u00030Û\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0002\u0010Ü\u0002R\u0019\u0010à\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0002\u0010ß\u0002R\u001a\u0010ã\u0002\u001a\u00030á\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010â\u0002R\u001c\u0010å\u0002\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010ä\u0002R\"\u0010ê\u0002\u001a\u0005\u0018\u00010æ\u00028@X\u0080\u0004¢\u0006\u0010\n\u0006\bª\u0001\u0010ç\u0002\u001a\u0006\bè\u0002\u0010é\u0002R \u0010î\u0002\u001a\u00030ë\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¹\u0001\u0010ì\u0002\u001a\u0006\b¿\u0002\u0010í\u0002R/\u0010H\u001a\u0002092\u0006\u0010#\u001a\u0002098\u0016@RX\u0097\u000e¢\u0006\u0017\n\u0006\b³\u0001\u0010¥\u0001\u0012\u0005\bï\u0002\u0010\u0016\u001a\u0006\b·\u0002\u0010Á\u0002R8\u0010ò\u0002\u001a\u00060ej\u0002`f2\n\u0010#\u001a\u00060ej\u0002`f8\u0016@RX\u0097\u000e¢\u0006\u0017\n\u0006\bà\u0001\u0010©\u0001\u0012\u0005\bñ\u0002\u0010\u0016\u001a\u0006\b\u008e\u0002\u0010ð\u0002R\u001c\u0010ö\u0002\u001a\u0005\u0018\u00010ó\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0002\u0010õ\u0002R\u001d\u0010ù\u0002\u001a\u0004\u0018\u00010\u001d*\u00020j8BX\u0082\u0004¢\u0006\b\u001a\u0006\b÷\u0002\u0010ø\u0002R\u0017\u0010û\u0002\u001a\u0002098@X\u0080\u0004¢\u0006\b\u001a\u0006\bú\u0002\u0010Á\u0002R\u001e\u0010ý\u0002\u001a\u0002098VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bü\u0002\u0010\u0016\u001a\u0006\b§\u0002\u0010Á\u0002R\u001e\u0010ÿ\u0002\u001a\u0002098VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bþ\u0002\u0010\u0016\u001a\u0006\b\u008a\u0002\u0010Á\u0002R\u0017\u0010\u0082\u0003\u001a\u00020\u00198VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0080\u0003\u0010\u0081\u0003R\u0018\u0010\u0084\u0003\u001a\u00030ó\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÞ\u0002\u0010\u0083\u0003R\u0018\u0010\u0087\u0003\u001a\u00030\u0085\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0091\u0002\u0010\u0086\u0003R\u0019\u0010\u008a\u0003\u001a\u0004\u0018\u00010o8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0088\u0003\u0010\u0089\u0003R\u001a\u0010\u008c\u0003\u001a\u0005\u0018\u00010\u0084\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÑ\u0002\u0010\u008b\u0003¨\u0006\u008d\u0003"}, d2 = {"Landroidx/compose/runtime/b;", "Landroidx/compose/runtime/Composer;", "Lk1/c;", "applier", "Lk1/t;", "parentContext", "Landroidx/compose/runtime/t;", "slotTable", "", "Lk1/x2;", "abandonSet", "Ll1/a;", "changes", "lateChanges", "Lk1/e0;", "observerHolder", "Landroidx/compose/runtime/e;", "composition", "<init>", "(Lk1/c;Lk1/t;Landroidx/compose/runtime/t;Ljava/util/Set;Ll1/a;Ll1/a;Lk1/e0;Landroidx/compose/runtime/e;)V", "", "H1", "()V", "C0", "f0", "", "key", "D1", "(I)V", "", "dataKey", "E1", "(ILjava/lang/Object;)V", "A0", "x1", "value", "O1", "(Ljava/lang/Object;)V", "Lk1/b;", "p1", "()Lk1/b;", "Lk1/a2;", "r0", "()Lk1/a2;", "group", "s0", "(I)Lk1/a2;", "parentScope", "currentProviders", "N1", "(Lk1/a2;Lk1/a2;)Lk1/a2;", "providers", "n1", "(Lk1/a2;)V", "D0", "q0", "J0", "", "isNode", "data", "F1", "(ZLjava/lang/Object;)V", "objectKey", "Landroidx/compose/runtime/k;", "kind", "C1", "(ILjava/lang/Object;ILjava/lang/Object;)V", "Landroidx/compose/runtime/n;", "newPending", "E0", "(ZLandroidx/compose/runtime/n;)V", "expectedNodeCount", "inserting", "G0", "(IZ)V", "z0", "(Z)V", "k1", "index", "W0", "(I)I", "newCount", "M1", "(II)V", "groupLocation", "recomposeGroup", "recomposeIndex", "d1", "(IIII)I", "g1", "Q1", "count", "L1", "n0", "oldGroup", "newGroup", "commonRoot", "o1", "(III)V", "nearestCommonRoot", "y0", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "recomposeKey", "p0", "(IIJ)J", "Landroidx/compose/runtime/s;", "R0", "(Landroidx/compose/runtime/s;I)I", "y1", "k0", "Landroidx/compose/runtime/p;", "scope", "F0", "(Landroidx/compose/runtime/p;)V", "Lkotlin/Function1;", "Lk1/s;", "H0", "(Landroidx/compose/runtime/p;)Lkotlin/jvm/functions/Function1;", "Lk1/h1;", "content", "locals", "parameter", "force", "X0", "(Lk1/h1;Lk1/a2;Ljava/lang/Object;Z)V", "", "Lkotlin/Pair;", "Lk1/k1;", "references", "S0", "(Ljava/util/List;)V", "R", "Lk1/j0;", "from", "to", "invalidations", "Lkotlin/Function0;", "block", "i1", "(Lk1/j0;Lk1/j0;Ljava/lang/Integer;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lx1/c;", "t0", "()Ljava/util/List;", "dataOffset", "z1", "(ILjava/lang/Integer;)Ljava/util/List;", "Lm1/g;", "invalidationsRequested", "w0", "(Landroidx/collection/t0;Lkotlin/jvm/functions/Function2;)V", "c1", "(Landroidx/compose/runtime/s;I)Ljava/lang/Object;", "R1", "S1", "anchor", "m1", "(Lk1/b;)V", "l1", "groupBeingRemoved", "r1", "q1", "I0", "m0", "N", "Z", "v", "t", "S", "J", "T", "Y", "l0", "K", "v0", "u0", "G", "n", "factory", "V", "(Lkotlin/jvm/functions/Function0;)V", "j", "l", "q", "M", "U", "y", "G1", "B0", "marker", "h", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "e", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "a1", "()Ljava/lang/Object;", "b1", "changed", "(Ljava/lang/Object;)Z", "", "B", "(C)Z", "w", "(Z)Z", "", "x", "(F)Z", "A", "(J)Z", "z", "(I)Z", "P1", "J1", "effect", "m", "Lk1/h2;", "o", "(Lk1/h2;)V", "k", "", "values", "d", "([Lk1/h2;)V", "W", "Lk1/x;", "p", "(Lk1/x;)Ljava/lang/Object;", "u", "()Lk1/t;", "instance", "I1", "(Landroidx/compose/runtime/p;Ljava/lang/Object;)Z", "w1", "parametersChanged", "flags", "g", "(ZI)Z", "r", "b", "D", "(I)Landroidx/compose/runtime/Composer;", "Lk1/d3;", "F", "()Lk1/d3;", "V0", "B1", "(Ljava/lang/Object;)Ljava/util/List;", "e1", "Lk1/e3;", "shouldPause", "o0", "(Landroidx/collection/t0;Lkotlin/jvm/functions/Function2;Lk1/e3;)V", "f1", "h1", "(Landroidx/collection/t0;Lk1/e3;)Z", "K1", "(Landroidx/collection/t0;)V", "O", "I", "Lk1/i2;", "P", "(Lk1/i2;)V", "Lk1/c;", "E", "()Lk1/c;", "c", "Lk1/t;", "Landroidx/compose/runtime/t;", "Ljava/util/Set;", "f", "Ll1/a;", "Lk1/e0;", "i", "Landroidx/compose/runtime/e;", "L0", "()Landroidx/compose/runtime/e;", "Lk1/m3;", "Ljava/util/ArrayList;", "pendingStack", "Landroidx/compose/runtime/n;", "pending", "nodeIndex", "groupNodeCount", "rGroupIndex", "Lk1/u0;", "Lk1/u0;", "parentStateStack", "", "[I", "nodeCountOverrides", "Landroidx/collection/h0;", "Landroidx/collection/h0;", "nodeCountVirtualOverrides", "forceRecomposeScopes", "s", "forciblyRecompose", "nodeExpected", "", "Landroidx/compose/runtime/l;", "Ljava/util/List;", "entersStack", "Lk1/a2;", "rootProvider", "Landroidx/collection/j0;", "Landroidx/collection/j0;", "providerUpdates", "providersInvalid", "providersInvalidStack", "reusing", "reusingGroup", "C", "childrenComposing", "compositionToken", "sourceMarkersEnabled", "androidx/compose/runtime/b$c", "Landroidx/compose/runtime/b$c;", "derivedStateObserver", "invalidateStack", "H", "Z0", "()Z", "isComposing", "isDisposed$runtime", "isDisposed", "Landroidx/compose/runtime/s;", "Q0", "()Landroidx/compose/runtime/s;", "setReader$runtime", "(Landroidx/compose/runtime/s;)V", "reader", "getInsertTable$runtime", "()Landroidx/compose/runtime/t;", "setInsertTable$runtime", "(Landroidx/compose/runtime/t;)V", "insertTable", "Landroidx/compose/runtime/v;", "L", "Landroidx/compose/runtime/v;", "writer", "writerHasAProvider", "providerCache", "N0", "()Ll1/a;", "setDeferredChanges$runtime", "(Ll1/a;)V", "deferredChanges", "Ll1/b;", "Ll1/b;", "changeListWriter", "Q", "Lk1/b;", "insertAnchor", "Ll1/c;", "Ll1/c;", "insertFixups", "Lk1/e3;", "shouldPauseCallback", "Lx1/h;", "Lx1/h;", "O0", "()Lx1/h;", "errorContext", "Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "applyCoroutineContext", "getInserting$annotations", "()J", "getCompositeKeyHashCode$annotations", "compositeKeyHashCode", "Lx1/e;", "X", "Lx1/e;", "_compositionData", "P0", "(Landroidx/compose/runtime/s;)Ljava/lang/Object;", "node", "K0", "areChildrenComposing", "getDefaultsInvalid$annotations", "defaultsInvalid", "getSkipping$annotations", "skipping", "a", "()I", "currentMarker", "()Lx1/e;", "compositionData", "Lk1/c0;", "()Lk1/c0;", "currentCompositionLocalMap", "M0", "()Landroidx/compose/runtime/p;", "currentRecomposeScope", "()Lk1/i2;", "recomposeScope", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n+ 4 CompositeKeyHashCode.jvm.kt\nandroidx/compose/runtime/CompositeKeyHashCode_jvmKt\n+ 5 BitwiseOperators.kt\nandroidx/compose/runtime/BitwiseOperatorsKt\n+ 6 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 9 CompositionLocalMap.kt\nandroidx/compose/runtime/CompositionLocalMapKt\n+ 10 Composer.kt\nandroidx/compose/runtime/GroupKind\n+ 11 IntIntMap.kt\nandroidx/collection/IntIntMap\n+ 12 ComposerChangeListWriter.kt\nandroidx/compose/runtime/changelist/ComposerChangeListWriter\n+ 13 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 14 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 15 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 16 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 17 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 18 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 19 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,5012:1\n4286#1,11:5021\n4297#1:5034\n4289#1,9:5035\n4286#1,11:5068\n4297#1:5081\n4289#1,9:5082\n4305#1,11:5093\n4316#1:5106\n4308#1,9:5107\n4305#1,11:5116\n4316#1:5129\n4308#1,9:5130\n4286#1,11:5149\n4297#1:5162\n4289#1,9:5163\n4305#1,11:5172\n4316#1:5185\n4308#1,9:5186\n3631#1,8:5221\n3640#1,3:5244\n4295#1,2:5353\n4297#1:5357\n4295#1,2:5358\n4297#1:5362\n4295#1,2:5363\n4297#1:5367\n4295#1,2:5368\n4297#1:5372\n4314#1,2:5375\n4316#1:5379\n4314#1,2:5380\n4316#1:5384\n4314#1,2:5385\n4316#1:5389\n4314#1,2:5390\n4316#1:5394\n3631#1,8:5404\n3640#1,3:5420\n1#2:5013\n159#3,7:5014\n159#3,7:5211\n159#3,3:5218\n163#3,3:5247\n159#3,7:5259\n159#3,7:5266\n159#3,3:5335\n163#3,3:5346\n33#4:5032\n30#4:5044\n33#4:5079\n36#4:5104\n36#4:5127\n30#4:5140\n44#4:5141\n39#4:5143\n39#4:5145\n39#4:5147\n33#4:5160\n36#4:5183\n30#4:5203\n33#4:5355\n33#4:5360\n33#4:5365\n33#4:5370\n33#4:5373\n36#4:5377\n36#4:5382\n36#4:5387\n36#4:5392\n36#4:5395\n35#5:5033\n35#5:5080\n27#5:5105\n27#5:5128\n35#5:5142\n35#5:5144\n35#5:5146\n35#5:5148\n35#5:5161\n27#5:5184\n35#5:5356\n35#5:5361\n35#5:5366\n35#5:5371\n35#5:5374\n27#5:5378\n27#5:5383\n27#5:5388\n27#5:5393\n27#5:5396\n45#6,5:5045\n45#6,3:5314\n49#6:5326\n4788#7,4:5050\n4788#7,4:5054\n4809#7:5063\n4788#7,4:5064\n4788#7,4:5195\n4788#7,4:5199\n4788#7,4:5273\n4788#7,4:5277\n4788#7,4:5281\n4788#7,4:5310\n4788#7,4:5327\n4788#7,4:5331\n4788#7,4:5349\n4636#7,9:5426\n34#8,4:5058\n80#9:5062\n4718#10:5091\n4721#10:5092\n430#11:5139\n173#12,4:5204\n173#12,4:5229\n183#12,8:5233\n178#12,3:5241\n178#12,3:5251\n173#12,8:5338\n173#12,4:5400\n183#12,8:5412\n178#12,3:5423\n34#13,3:5208\n38#13:5250\n34#13,5:5254\n357#14,4:5285\n329#14,6:5289\n339#14,3:5296\n342#14,9:5300\n361#14:5309\n1399#15:5295\n1270#15:5299\n390#16,6:5317\n396#16,2:5324\n44#17:5323\n53#18:5397\n53#18:5398\n53#18:5399\n1863#19,2:5435\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl\n*L\n1551#1:5021,11\n1551#1:5034\n1551#1:5035,9\n2529#1:5068,11\n2529#1:5081\n2529#1:5082,9\n2672#1:5093,11\n2672#1:5106\n2672#1:5107,9\n2680#1:5116,11\n2680#1:5129\n2680#1:5130,9\n3229#1:5149,11\n3229#1:5162\n3229#1:5163,9\n3233#1:5172,11\n3233#1:5185\n3233#1:5186,9\n3593#1:5221,8\n3593#1:5244,3\n4288#1:5353,2\n4288#1:5357\n4289#1:5358,2\n4289#1:5362\n4290#1:5363,2\n4290#1:5367\n4291#1:5368,2\n4291#1:5372\n4307#1:5375,2\n4307#1:5379\n4308#1:5380,2\n4308#1:5384\n4309#1:5385,2\n4309#1:5389\n4310#1:5390,2\n4310#1:5394\n3542#1:5404,8\n3542#1:5420,3\n1486#1:5014,7\n3536#1:5211,7\n3592#1:5218,3\n3592#1:5247,3\n3720#1:5259,7\n3728#1:5266,7\n4080#1:5335,3\n4080#1:5346,3\n1551#1:5032\n1745#1:5044\n2529#1:5079\n2672#1:5104\n2680#1:5127\n3146#1:5140\n3151#1:5141\n3157#1:5143\n3164#1:5145\n3165#1:5147\n3229#1:5160\n3233#1:5183\n3442#1:5203\n4288#1:5355\n4289#1:5360\n4290#1:5365\n4291#1:5370\n4296#1:5373\n4307#1:5377\n4308#1:5382\n4309#1:5387\n4310#1:5392\n4315#1:5395\n1551#1:5033\n2529#1:5080\n2672#1:5105\n2680#1:5128\n3151#1:5142\n3157#1:5144\n3164#1:5146\n3165#1:5148\n3229#1:5161\n3233#1:5184\n4288#1:5356\n4289#1:5361\n4290#1:5366\n4291#1:5371\n4296#1:5374\n4307#1:5378\n4308#1:5383\n4309#1:5388\n4310#1:5393\n4315#1:5396\n1810#1:5045,5\n3821#1:5314,3\n3821#1:5326\n1881#1:5050,4\n1892#1:5054,4\n2501#1:5063\n2501#1:5064,4\n3277#1:5195,4\n3296#1:5199,4\n3744#1:5273,4\n3754#1:5277,4\n3771#1:5281,4\n3819#1:5310,4\n3881#1:5327,4\n3888#1:5331,4\n4092#1:5349,4\n3929#1:5426,9\n1937#1:5058,4\n2322#1:5062\n2535#1:5091\n2560#1:5092\n3051#1:5139\n3513#1:5204,4\n3598#1:5229,4\n3599#1:5233,8\n3598#1:5241,3\n3513#1:5251,3\n4082#1:5338,8\n3541#1:5400,4\n3543#1:5412,8\n3541#1:5423,3\n3515#1:5208,3\n3515#1:5250\n3658#1:5254,5\n3803#1:5285,4\n3803#1:5289,6\n3803#1:5296,3\n3803#1:5300,9\n3803#1:5309\n3803#1:5295\n3803#1:5299\n3840#1:5317,6\n3840#1:5324,2\n3840#1:5323\n4320#1:5397\n4322#1:5398\n4324#1:5399\n4011#1:5435,2\n*E\n"})
public final class b implements Composer {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean reusing;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private int childrenComposing;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private int compositionToken;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean sourceMarkersEnabled;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final c derivedStateObserver;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final ArrayList invalidateStack;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean isComposing;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private boolean isDisposed;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private SlotReader reader;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private t insertTable;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private SlotWriter writer;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private boolean writerHasAProvider;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private a2 providerCache;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private l1.a deferredChanges;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final l1.b changeListWriter;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private p008k1.b insertAnchor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private l1.c insertFixups;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private e3 shouldPauseCallback;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private final x1.h errorContext;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private final CoroutineContext applyCoroutineContext;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private boolean inserting;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private long compositeKeyHashCode;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private x1.e _compositionData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p008k1.c<?> applier;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p008k1.t parentContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final t slotTable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Set<x2> abandonSet;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private l1.a changes;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private l1.a lateChanges;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p008k1.e0 observerHolder;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final e composition;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private n pending;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int nodeIndex;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int groupNodeCount;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int rGroupIndex;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int[] nodeCountOverrides;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private androidx.collection.h0 nodeCountVirtualOverrides;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean forceRecomposeScopes;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean forciblyRecompose;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private boolean nodeExpected;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private androidx.collection.j0<a2> providerUpdates;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean providersInvalid;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final ArrayList pendingStack = m3.c(null, 1, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final u0 parentStateStack = new u0();

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final List<l> invalidations = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final u0 entersStack = new u0();

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private a2 rootProvider = s1.a0.a();

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final u0 providersInvalidStack = new u0();

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int reusingGroup = -1;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/b$a;", "Lk1/b3;", "Landroidx/compose/runtime/b$b;", "Landroidx/compose/runtime/b;", "ref", "<init>", "(Landroidx/compose/runtime/b$b;)V", "", "c", "()V", "d", "e", "a", "Landroidx/compose/runtime/b$b;", "()Landroidx/compose/runtime/b$b;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements b3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final C0053b ref;

        public a(C0053b c0053b) {
            this.ref = c0053b;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final C0053b getRef() {
            return this.ref;
        }

        @Override // p008k1.x2
        public void c() {
        }

        @Override // p008k1.x2
        public void d() {
            this.ref.y();
        }

        @Override // p008k1.x2
        public void e() {
            this.ref.y();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B-\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001cH\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00180\"2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001cH\u0010¢\u0006\u0004\b#\u0010$J3\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180\"2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180\"H\u0010¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b(\u0010\u0017J\u000f\u0010*\u001a\u00020)H\u0010¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020)¢\u0006\u0004\b,\u0010-J\u001d\u00101\u001a\u00020\f2\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0010¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0010¢\u0006\u0004\b3\u0010\u000eJ\u000f\u00104\u001a\u00020\fH\u0010¢\u0006\u0004\b4\u0010\u000eJ\u0017\u00107\u001a\u00020\f2\u0006\u00106\u001a\u000205H\u0010¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\f2\u0006\u00106\u001a\u000205H\u0010¢\u0006\u0004\b9\u00108J\u0019\u0010;\u001a\u0004\u0018\u00010:2\u0006\u00106\u001a\u000205H\u0010¢\u0006\u0004\b;\u0010<J+\u0010@\u001a\u00020\f2\u0006\u00106\u001a\u0002052\u0006\u0010=\u001a\u00020:2\n\u0010?\u001a\u0006\u0012\u0002\b\u00030>H\u0010¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\bB\u0010\u0017R\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001e\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010\u0006\u001a\u00020\u00058\u0010X\u0090\u0004¢\u0006\f\n\u0004\b#\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\u0007\u001a\u00020\u00058\u0010X\u0090\u0004¢\u0006\f\n\u0004\b9\u0010F\u001a\u0004\bI\u0010HR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b4\u0010J\u001a\u0004\bK\u0010LR0\u0010R\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u00102R\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020S0.8\u0006¢\u0006\f\n\u0004\bG\u0010N\u001a\u0004\bT\u0010PR+\u0010Z\u001a\u00020)2\u0006\u0010V\u001a\u00020)8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010W\u001a\u0004\bX\u0010+\"\u0004\bY\u0010-R\u0014\u0010[\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bM\u0010HR\u0014\u0010_\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010\u0015\u001a\u00020`8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b¨\u0006c"}, d2 = {"Landroidx/compose/runtime/b$b;", "Lk1/t;", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "compositeKeyHashCode", "", "collectingParameterInformation", "collectingSourceInformation", "Lk1/e0;", "observerHolder", "<init>", "(Landroidx/compose/runtime/b;JZZLk1/e0;)V", "", "y", "()V", "Landroidx/compose/runtime/Composer;", "composer", "s", "(Landroidx/compose/runtime/Composer;)V", "w", "Lk1/j0;", "composition", "x", "(Lk1/j0;)V", "Landroidx/compose/runtime/p;", "scope", "t", "(Landroidx/compose/runtime/p;)V", "Lkotlin/Function0;", "content", "a", "(Lk1/j0;Lkotlin/jvm/functions/Function2;)V", "Lk1/e3;", "shouldPause", "Landroidx/collection/h1;", "b", "(Lk1/j0;Lk1/e3;Lkotlin/jvm/functions/Function2;)Landroidx/collection/h1;", "invalidScopes", "q", "(Lk1/j0;Lk1/e3;Landroidx/collection/h1;)Landroidx/collection/h1;", "n", "Lk1/a2;", "j", "()Lk1/a2;", "C", "(Lk1/a2;)V", "", "Lx1/e;", "table", "r", "(Ljava/util/Set;)V", "v", "d", "Lk1/k1;", "reference", "m", "(Lk1/k1;)V", "c", "Lk1/j1;", "p", "(Lk1/k1;)Lk1/j1;", "data", "Lk1/c;", "applier", "o", "(Lk1/k1;Lk1/j1;Lk1/c;)V", "u", "J", "h", "()J", "Z", "f", "()Z", "g", "Lk1/e0;", "l", "()Lk1/e0;", "e", "Ljava/util/Set;", "getInspectionTables", "()Ljava/util/Set;", "setInspectionTables", "inspectionTables", "Landroidx/compose/runtime/b;", "z", "composers", "<set-?>", "Lk1/o1;", "A", "B", "compositionLocalScope", "collectingCallByInformation", "Lkotlin/coroutines/CoroutineContext;", "k", "()Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", "Lk1/s;", "i", "()Lk1/s;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl$CompositionContextImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5012:1\n1863#2,2:5013\n85#3:5015\n117#3,2:5016\n1#4:5018\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl$CompositionContextImpl\n*L\n4159#1:5013,2\n4226#1:5015\n4226#1:5016,2\n*E\n"})
    public final class C0053b extends p008k1.t {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final long compositeKeyHashCode;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean collectingParameterInformation;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean collectingSourceInformation;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final p008k1.e0 observerHolder;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private Set<Set<x1.e>> inspectionTables;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final Set<b> composers = new LinkedHashSet();

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final o1 compositionLocalScope = d0.h(s1.a0.a(), d0.n());

        public C0053b(long j6, boolean z6, boolean z7, p008k1.e0 e0Var) {
            this.compositeKeyHashCode = j6;
            this.collectingParameterInformation = z6;
            this.collectingSourceInformation = z7;
            this.observerHolder = e0Var;
        }

        private final a2 A() {
            return (a2) this.compositionLocalScope.getValue();
        }

        private final void B(a2 a2Var) {
            this.compositionLocalScope.setValue(a2Var);
        }

        public final void C(a2 scope) {
            B(scope);
        }

        @Override // p008k1.t
        public void a(p008k1.j0 composition, Function2<? super Composer, ? super Integer, Unit> content) {
            b.this.parentContext.a(composition, content);
        }

        @Override // p008k1.t
        public h1<p> b(p008k1.j0 composition, e3 shouldPause, Function2<? super Composer, ? super Integer, Unit> content) {
            return b.this.parentContext.b(composition, shouldPause, content);
        }

        @Override // p008k1.t
        public void c(k1 reference) {
            b.this.parentContext.c(reference);
        }

        @Override // p008k1.t
        public void d() {
            b.this.childrenComposing--;
        }

        @Override // p008k1.t
        public boolean e() {
            return b.this.parentContext.e();
        }

        @Override // p008k1.t
        /* JADX INFO: renamed from: f, reason: from getter */
        public boolean getCollectingParameterInformation() {
            return this.collectingParameterInformation;
        }

        @Override // p008k1.t
        /* JADX INFO: renamed from: g, reason: from getter */
        public boolean getCollectingSourceInformation() {
            return this.collectingSourceInformation;
        }

        @Override // p008k1.t
        /* JADX INFO: renamed from: h, reason: from getter */
        public long getCompositeKeyHashCode() {
            return this.compositeKeyHashCode;
        }

        @Override // p008k1.t
        public p008k1.s i() {
            return b.this.getComposition();
        }

        @Override // p008k1.t
        public a2 j() {
            return A();
        }

        @Override // p008k1.t
        /* JADX INFO: renamed from: k */
        public CoroutineContext getEffectCoroutineContext() {
            return b.this.parentContext.getEffectCoroutineContext();
        }

        @Override // p008k1.t
        /* JADX INFO: renamed from: l, reason: from getter */
        public p008k1.e0 getObserverHolder() {
            return this.observerHolder;
        }

        @Override // p008k1.t
        public void m(k1 reference) {
            b.this.parentContext.m(reference);
        }

        @Override // p008k1.t
        public void n(p008k1.j0 composition) {
            b.this.parentContext.n(b.this.getComposition());
            b.this.parentContext.n(composition);
        }

        @Override // p008k1.t
        public void o(k1 reference, j1 data, p008k1.c<?> applier) {
            b.this.parentContext.o(reference, data, applier);
        }

        @Override // p008k1.t
        public j1 p(k1 reference) {
            return b.this.parentContext.p(reference);
        }

        @Override // p008k1.t
        public h1<p> q(p008k1.j0 composition, e3 shouldPause, h1<p> invalidScopes) {
            return b.this.parentContext.q(composition, shouldPause, invalidScopes);
        }

        @Override // p008k1.t
        public void r(Set<x1.e> table) {
            Set hashSet = this.inspectionTables;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.inspectionTables = hashSet;
            }
            hashSet.add(table);
        }

        @Override // p008k1.t
        public void s(Composer composer) {
            Intrinsics.checkNotNull(composer, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
            super.s((b) composer);
            this.composers.add(composer);
        }

        @Override // p008k1.t
        public void t(p scope) {
            b.this.parentContext.t(scope);
        }

        @Override // p008k1.t
        public void u(p008k1.j0 composition) {
            b.this.parentContext.u(composition);
        }

        @Override // p008k1.t
        public void v() {
            b.this.childrenComposing++;
        }

        @Override // p008k1.t
        public void w(Composer composer) {
            Set<Set<x1.e>> set = this.inspectionTables;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    Set set2 = (Set) it.next();
                    Intrinsics.checkNotNull(composer, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                    set2.remove(((b) composer).slotTable);
                }
            }
            TypeIntrinsics.asMutableCollection(this.composers).remove(composer);
        }

        @Override // p008k1.t
        public void x(p008k1.j0 composition) {
            b.this.parentContext.x(composition);
        }

        public final void y() {
            if (this.composers.isEmpty()) {
                return;
            }
            Set<Set<x1.e>> set = this.inspectionTables;
            if (set != null) {
                for (b bVar : this.composers) {
                    Iterator<Set<x1.e>> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().remove(bVar.slotTable);
                    }
                }
            }
            this.composers.clear();
        }

        public final Set<b> z() {
            return this.composers;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/compose/runtime/b$c", "Lk1/k0;", "Landroidx/compose/runtime/h;", "derivedState", "", "b", "(Landroidx/compose/runtime/h;)V", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements p008k1.k0 {
        c() {
        }

        @Override // p008k1.k0
        public void a(h<?> derivedState) {
            b.this.childrenComposing--;
        }

        @Override // p008k1.k0
        public void b(h<?> derivedState) {
            b.this.childrenComposing++;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p008k1.h1<Object> f4560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f4561b;

        d(p008k1.h1<Object> h1Var, Object obj) {
            this.f4560a = h1Var;
            this.f4561b = obj;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(316014703, i6, -1, "androidx.compose.runtime.ComposerImpl.invokeMovableContentLambda.<anonymous> (Composer.kt:3477)");
            }
            this.f4560a.a().invoke(this.f4561b, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public b(p008k1.c<?> cVar, p008k1.t tVar, t tVar2, Set<x2> set, l1.a aVar, l1.a aVar2, p008k1.e0 e0Var, e eVar) {
        this.applier = cVar;
        this.parentContext = tVar;
        this.slotTable = tVar2;
        this.abandonSet = set;
        this.changes = aVar;
        this.lateChanges = aVar2;
        this.observerHolder = e0Var;
        this.composition = eVar;
        this.sourceMarkersEnabled = tVar.getCollectingSourceInformation() || tVar.e();
        this.derivedStateObserver = new c();
        this.invalidateStack = m3.c(null, 1, null);
        SlotReader sVarZ = tVar2.z();
        sVarZ.d();
        this.reader = sVarZ;
        t tVar3 = new t();
        if (tVar.getCollectingSourceInformation()) {
            tVar3.i();
        }
        if (tVar.e()) {
            tVar3.h();
        }
        this.insertTable = tVar3;
        SlotWriter slotWriterA = tVar3.A();
        slotWriterA.J(true);
        this.writer = slotWriterA;
        this.changeListWriter = new l1.b(this, this.changes);
        SlotReader sVarZ2 = this.insertTable.z();
        try {
            p008k1.b bVarA = sVarZ2.a(0);
            sVarZ2.d();
            this.insertAnchor = bVarA;
            this.insertFixups = new l1.c();
            this.errorContext = new x1.h(this);
            CoroutineContext coroutineContextK = tVar.getEffectCoroutineContext();
            EmptyCoroutineContext emptyCoroutineContextO0 = O0();
            this.applyCoroutineContext = coroutineContextK.plus(emptyCoroutineContextO0 == null ? EmptyCoroutineContext.INSTANCE : emptyCoroutineContextO0);
        } catch (Throwable th) {
            sVarZ2.d();
            throw th;
        }
    }

    private final void A0() {
        z0(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A1(Object obj, Object obj2) {
        if (obj2 == obj) {
            return true;
        }
        y2 y2Var = obj2 instanceof y2 ? (y2) obj2 : null;
        return (y2Var != null ? y2Var.getWrapped() : null) == obj;
    }

    private final void C0() {
        A0();
        this.parentContext.d();
        A0();
        this.changeListWriter.l();
        I0();
        this.reader.d();
        this.forciblyRecompose = false;
        this.providersInvalid = androidx.compose.runtime.d.r(this.providersInvalidStack.g());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x010b  */
    /* JADX WARN: Code duplicated, block: B:61:0x011e  */
    /* JADX WARN: Code duplicated, block: B:68:0x015e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0177  */
    /* JADX WARN: Code duplicated, block: B:71:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0185  */
    /* JADX WARN: Code duplicated, block: B:74:0x0189  */
    /* JADX WARN: Code duplicated, block: B:76:0x0193  */
    /* JADX WARN: Code duplicated, block: B:78:0x0197  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ca  */
    private final void C1(int key, Object objectKey, int kind, Object data) {
        long jRotateLeft;
        k.Companion companion;
        boolean z6;
        n nVar;
        boolean z7;
        n nVar2;
        int currentGroup;
        n nVar3;
        S1();
        int i6 = this.rGroupIndex;
        if (objectKey == null) {
            if (data == null || key != 207 || Intrinsics.areEqual(data, Composer.INSTANCE.a())) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) key), 3) ^ ((long) i6);
            } else {
                this.compositeKeyHashCode = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) data.hashCode()), 3) ^ ((long) i6);
            }
            if (objectKey == null) {
                this.rGroupIndex++;
            }
            companion = k.INSTANCE;
            if (kind != companion.a()) {
                z6 = true;
            } else {
                z6 = false;
            }
            nVar = null;
            if (getInserting()) {
                this.reader.c();
                currentGroup = this.writer.getCurrentGroup();
                if (z6) {
                    this.writer.l1(key, Composer.INSTANCE.a());
                } else if (data != null) {
                    SlotWriter slotWriter = this.writer;
                    if (objectKey == null) {
                        objectKey = Composer.INSTANCE.a();
                    }
                    slotWriter.h1(key, objectKey, data);
                } else {
                    SlotWriter slotWriter2 = this.writer;
                    if (objectKey == null) {
                        objectKey = Composer.INSTANCE.a();
                    }
                    slotWriter2.j1(key, objectKey);
                }
                nVar3 = this.pending;
                if (nVar3 != null) {
                    y0 y0Var = new y0(key, -1, W0(currentGroup), -1, 0);
                    nVar3.i(y0Var, this.nodeIndex - nVar3.getStartIndex());
                    nVar3.h(y0Var);
                }
                E0(z6, null);
                return;
            }
            if (kind != companion.b() && this.reusing) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (this.pending == null) {
                int iN = this.reader.n();
                if (z7 && iN == key && Intrinsics.areEqual(objectKey, this.reader.o())) {
                    F1(z6, data);
                } else {
                    this.pending = new n(this.reader.h(), this.nodeIndex);
                }
            }
            nVar2 = this.pending;
            if (nVar2 != null) {
                y0 y0VarD = nVar2.d(key, objectKey);
                if (!z7 || y0VarD == null) {
                    this.reader.c();
                    this.inserting = true;
                    this.providerCache = null;
                    D0();
                    this.writer.F();
                    int currentGroup2 = this.writer.getCurrentGroup();
                    if (z6) {
                        this.writer.l1(key, Composer.INSTANCE.a());
                    } else if (data != null) {
                        SlotWriter slotWriter3 = this.writer;
                        if (objectKey == null) {
                            objectKey = Composer.INSTANCE.a();
                        }
                        slotWriter3.h1(key, objectKey, data);
                    } else {
                        SlotWriter slotWriter4 = this.writer;
                        if (objectKey == null) {
                            objectKey = Composer.INSTANCE.a();
                        }
                        slotWriter4.j1(key, objectKey);
                    }
                    this.insertAnchor = this.writer.B(currentGroup2);
                    y0 y0Var2 = new y0(key, -1, W0(currentGroup2), -1, 0);
                    nVar2.i(y0Var2, this.nodeIndex - nVar2.getStartIndex());
                    nVar2.h(y0Var2);
                    nVar = new n(new ArrayList(), z6 ? 0 : this.nodeIndex);
                } else {
                    nVar2.h(y0VarD);
                    int location = y0VarD.getLocation();
                    this.nodeIndex = nVar2.g(y0VarD) + nVar2.getStartIndex();
                    int iM = nVar2.m(y0VarD);
                    int iA = iM - nVar2.getGroupIndex();
                    nVar2.k(iM, nVar2.getGroupIndex());
                    this.changeListWriter.z(location);
                    this.reader.R(location);
                    if (iA > 0) {
                        this.changeListWriter.w(iA);
                    }
                    F1(z6, data);
                }
            }
            E0(z6, nVar);
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) (objectKey instanceof Enum ? ((Enum) objectKey).ordinal() : objectKey.hashCode())), 3) ^ ((long) 0);
        this.compositeKeyHashCode = jRotateLeft;
        if (objectKey == null) {
            this.rGroupIndex++;
        }
        companion = k.INSTANCE;
        if (kind != companion.a()) {
            z6 = true;
        } else {
            z6 = false;
        }
        nVar = null;
        if (getInserting()) {
            this.reader.c();
            currentGroup = this.writer.getCurrentGroup();
            if (z6) {
                this.writer.l1(key, Composer.INSTANCE.a());
            } else if (data != null) {
                SlotWriter slotWriter5 = this.writer;
                if (objectKey == null) {
                    objectKey = Composer.INSTANCE.a();
                }
                slotWriter5.h1(key, objectKey, data);
            } else {
                SlotWriter slotWriter6 = this.writer;
                if (objectKey == null) {
                    objectKey = Composer.INSTANCE.a();
                }
                slotWriter6.j1(key, objectKey);
            }
            nVar3 = this.pending;
            if (nVar3 != null) {
                y0 y0Var3 = new y0(key, -1, W0(currentGroup), -1, 0);
                nVar3.i(y0Var3, this.nodeIndex - nVar3.getStartIndex());
                nVar3.h(y0Var3);
            }
            E0(z6, null);
            return;
        }
        if (kind != companion.b()) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (this.pending == null) {
            int iN2 = this.reader.n();
            if (z7) {
                this.pending = new n(this.reader.h(), this.nodeIndex);
            } else {
                this.pending = new n(this.reader.h(), this.nodeIndex);
            }
        }
        nVar2 = this.pending;
        if (nVar2 != null) {
            y0 y0VarD2 = nVar2.d(key, objectKey);
            if (z7) {
                this.reader.c();
                this.inserting = true;
                this.providerCache = null;
                D0();
                this.writer.F();
                int currentGroup3 = this.writer.getCurrentGroup();
                if (z6) {
                    this.writer.l1(key, Composer.INSTANCE.a());
                } else if (data != null) {
                    SlotWriter slotWriter7 = this.writer;
                    if (objectKey == null) {
                        objectKey = Composer.INSTANCE.a();
                    }
                    slotWriter7.h1(key, objectKey, data);
                } else {
                    SlotWriter slotWriter8 = this.writer;
                    if (objectKey == null) {
                        objectKey = Composer.INSTANCE.a();
                    }
                    slotWriter8.j1(key, objectKey);
                }
                this.insertAnchor = this.writer.B(currentGroup3);
                y0 y0Var4 = new y0(key, -1, W0(currentGroup3), -1, 0);
                nVar2.i(y0Var4, this.nodeIndex - nVar2.getStartIndex());
                nVar2.h(y0Var4);
                nVar = new n(new ArrayList(), z6 ? 0 : this.nodeIndex);
            } else {
                this.reader.c();
                this.inserting = true;
                this.providerCache = null;
                D0();
                this.writer.F();
                int currentGroup4 = this.writer.getCurrentGroup();
                if (z6) {
                    this.writer.l1(key, Composer.INSTANCE.a());
                } else if (data != null) {
                    SlotWriter slotWriter9 = this.writer;
                    if (objectKey == null) {
                        objectKey = Composer.INSTANCE.a();
                    }
                    slotWriter9.h1(key, objectKey, data);
                } else {
                    SlotWriter slotWriter10 = this.writer;
                    if (objectKey == null) {
                        objectKey = Composer.INSTANCE.a();
                    }
                    slotWriter10.j1(key, objectKey);
                }
                this.insertAnchor = this.writer.B(currentGroup4);
                y0 y0Var5 = new y0(key, -1, W0(currentGroup4), -1, 0);
                nVar2.i(y0Var5, this.nodeIndex - nVar2.getStartIndex());
                nVar2.h(y0Var5);
                nVar = new n(new ArrayList(), z6 ? 0 : this.nodeIndex);
            }
        }
        E0(z6, nVar);
    }

    private final void D0() {
        if (this.writer.getClosed()) {
            SlotWriter slotWriterA = this.insertTable.A();
            this.writer = slotWriterA;
            slotWriterA.Z0();
            this.writerHasAProvider = false;
            this.providerCache = null;
        }
    }

    private final void D1(int key) {
        C1(key, null, k.INSTANCE.a(), null);
    }

    private final void E0(boolean isNode, n newPending) {
        m3.j(this.pendingStack, this.pending);
        this.pending = newPending;
        this.parentStateStack.h(this.groupNodeCount);
        this.parentStateStack.h(this.rGroupIndex);
        this.parentStateStack.h(this.nodeIndex);
        if (isNode) {
            this.nodeIndex = 0;
        }
        this.groupNodeCount = 0;
        this.rGroupIndex = 0;
    }

    private final void E1(int key, Object dataKey) {
        C1(key, dataKey, k.INSTANCE.a(), null);
    }

    private final void F0(p scope) {
        scope.P(this.compositionToken);
        this.observerHolder.a();
    }

    private final void F1(boolean isNode, Object data) {
        if (isNode) {
            this.reader.X();
            return;
        }
        if (data != null && this.reader.l() != data) {
            this.changeListWriter.c0(data);
        }
        this.reader.W();
    }

    private final void G0(int expectedNodeCount, boolean inserting) {
        n nVar = (n) m3.i(this.pendingStack);
        if (nVar != null && !inserting) {
            nVar.l(nVar.getGroupIndex() + 1);
        }
        this.pending = nVar;
        this.nodeIndex = this.parentStateStack.g() + expectedNodeCount;
        this.rGroupIndex = this.parentStateStack.g();
        this.groupNodeCount = this.parentStateStack.g() + expectedNodeCount;
    }

    private final Function1<p008k1.s, Unit> H0(p scope) {
        this.observerHolder.a();
        return scope.f(this.compositionToken);
    }

    private final void H1() {
        this.rGroupIndex = 0;
        this.reader = this.slotTable.z();
        D1(100);
        this.parentContext.v();
        a2 a2VarJ = this.parentContext.j();
        this.providersInvalidStack.h(androidx.compose.runtime.d.s(this.providersInvalid));
        this.providersInvalid = changed(a2VarJ);
        this.providerCache = null;
        if (!this.forceRecomposeScopes) {
            this.forceRecomposeScopes = this.parentContext.getCollectingParameterInformation();
        }
        if (!this.sourceMarkersEnabled) {
            this.sourceMarkersEnabled = this.parentContext.getCollectingSourceInformation();
        }
        if (this.sourceMarkersEnabled) {
            p008k1.x<x1.f> xVarC = x1.j.c();
            Intrinsics.checkNotNull(xVarC, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
            a2VarJ = a2VarJ.e(xVarC, new StaticValueHolder(O0()));
        }
        this.rootProvider = a2VarJ;
        Set<x1.e> set = (Set) p008k1.d0.b(a2VarJ, x1.p.c());
        if (set != null) {
            set.add(Q());
            this.parentContext.r(set);
        }
        D1(Long.hashCode(this.parentContext.getCompositeKeyHashCode()));
    }

    private final void I0() {
        this.changeListWriter.o();
        if (!m3.e(this.pendingStack)) {
            androidx.compose.runtime.d.v("Start/end imbalance");
        }
        m0();
    }

    private final void J0() {
        t tVar = new t();
        if (this.sourceMarkersEnabled) {
            tVar.i();
        }
        if (this.parentContext.e()) {
            tVar.h();
        }
        this.insertTable = tVar;
        SlotWriter slotWriterA = tVar.A();
        slotWriterA.J(true);
        this.writer = slotWriterA;
    }

    private final void L1(int group, int count) {
        if (Q1(group) != count) {
            if (group < 0) {
                androidx.collection.h0 h0Var = this.nodeCountVirtualOverrides;
                if (h0Var == null) {
                    h0Var = new androidx.collection.h0(0, 1, null);
                    this.nodeCountVirtualOverrides = h0Var;
                }
                h0Var.t(group, count);
                return;
            }
            int[] iArr = this.nodeCountOverrides;
            if (iArr == null) {
                int[] iArr2 = new int[this.reader.getGroupsSize()];
                ArraysKt.fill$default(iArr2, -1, 0, 0, 6, (Object) null);
                this.nodeCountOverrides = iArr2;
                iArr = iArr2;
            }
            iArr[group] = count;
        }
    }

    private final void M1(int group, int newCount) {
        int iQ1 = Q1(group);
        if (iQ1 != newCount) {
            int i6 = newCount - iQ1;
            int iD = m3.d(this.pendingStack) - 1;
            while (group != -1) {
                int iQ2 = Q1(group) + i6;
                L1(group, iQ2);
                for (int i7 = iD; -1 < i7; i7--) {
                    n nVar = (n) m3.h(this.pendingStack, i7);
                    if (nVar != null && nVar.n(group, iQ2)) {
                        iD = i7 - 1;
                        break;
                    }
                }
                if (group < 0) {
                    group = this.reader.getParent();
                } else if (this.reader.K(group)) {
                    return;
                } else {
                    group = this.reader.Q(group);
                }
            }
        }
    }

    private final a2 N1(a2 parentScope, a2 currentProviders) {
        a2.a aVarBuilder = parentScope.builder();
        aVarBuilder.putAll(currentProviders);
        a2 a2VarBuild = aVarBuilder.build();
        E1(204, androidx.compose.runtime.d.K());
        O1(a2VarBuild);
        O1(currentProviders);
        A0();
        return a2VarBuild;
    }

    private final void O1(Object value) {
        a1();
        P1(value);
    }

    private final Object P0(SlotReader sVar) {
        return sVar.M(sVar.getParent());
    }

    private final int Q1(int group) {
        int i6;
        if (group >= 0) {
            int[] iArr = this.nodeCountOverrides;
            return (iArr == null || (i6 = iArr[group]) < 0) ? this.reader.O(group) : i6;
        }
        androidx.collection.h0 h0Var = this.nodeCountVirtualOverrides;
        if (h0Var == null || !h0Var.a(group)) {
            return 0;
        }
        return h0Var.c(group);
    }

    private final int R0(SlotReader sVar, int i6) {
        Object objA;
        if (!sVar.H(i6)) {
            int iD = sVar.D(i6);
            return (iD != 207 || (objA = sVar.A(i6)) == null || Intrinsics.areEqual(objA, Composer.INSTANCE.a())) ? iD : objA.hashCode();
        }
        Object objE = sVar.E(i6);
        if (objE == null) {
            return 0;
        }
        if (objE instanceof Enum) {
            return ((Enum) objE).ordinal();
        }
        if (objE instanceof p008k1.h1) {
            return 126665345;
        }
        return objE.hashCode();
    }

    private final void R1() {
        if (!this.nodeExpected) {
            androidx.compose.runtime.d.v("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.nodeExpected = false;
    }

    private final void S0(List<Pair<k1, k1>> references) throws Throwable {
        l1.b bVar;
        l1.a aVar;
        t slotTable;
        p008k1.b anchor;
        SlotReader sVar;
        l1.b bVar2;
        l1.a aVar2;
        t tVarF;
        List<Pair<k1, k1>> list = references;
        l1.b bVar3 = this.changeListWriter;
        l1.a aVar3 = this.lateChanges;
        l1.a aVarP = bVar3.getChangeList();
        try {
            bVar3.V(aVar3);
            this.changeListWriter.T();
            int size = list.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size) {
                try {
                    Pair<k1, k1> pair = list.get(i7);
                    final k1 k1Var = (k1) pair.component1();
                    k1 k1Var2 = (k1) pair.component2();
                    p008k1.b anchor2 = k1Var.getAnchor();
                    int iD = k1Var.getSlotTable().d(anchor2);
                    IntRef intRef = new IntRef(i6, 1, null);
                    this.changeListWriter.e(intRef, anchor2);
                    if (k1Var2 == null) {
                        if (Intrinsics.areEqual(k1Var.getSlotTable(), this.insertTable)) {
                            q0();
                        }
                        final SlotReader sVarZ = k1Var.getSlotTable().z();
                        try {
                            sVarZ.R(iD);
                            this.changeListWriter.A(iD);
                            final l1.a aVar4 = new l1.a();
                            j1(this, null, null, null, null, new Function0() { // from class: k1.l
                                public final Object invoke() {
                                    return b.T0(this.f19096a, aVar4, sVarZ, k1Var);
                                }
                            }, 15, null);
                            this.changeListWriter.t(aVar4, intRef);
                            Unit unit = Unit.INSTANCE;
                            sVarZ.d();
                        } catch (Throwable th) {
                            sVarZ.d();
                            throw th;
                        }
                    } else {
                        j1 j1VarP = this.parentContext.p(k1Var2);
                        if (j1VarP == null || (slotTable = j1VarP.getSlotTable()) == null) {
                            slotTable = k1Var2.getSlotTable();
                        }
                        if (j1VarP == null || (tVarF = j1VarP.getSlotTable()) == null || (anchor = tVarF.c(0)) == null) {
                            anchor = k1Var2.getAnchor();
                        }
                        List<? extends Object> listT = androidx.compose.runtime.d.t(slotTable, anchor);
                        if (!listT.isEmpty()) {
                            this.changeListWriter.b(listT, intRef);
                            if (Intrinsics.areEqual(k1Var.getSlotTable(), this.slotTable)) {
                                int iD2 = this.slotTable.d(anchor2);
                                L1(iD2, Q1(iD2) + listT.size());
                            }
                        }
                        this.changeListWriter.c(j1VarP, this.parentContext, k1Var2, k1Var);
                        SlotReader sVarZ2 = slotTable.z();
                        try {
                            SlotReader sVar2 = this.reader;
                            int[] iArr = this.nodeCountOverrides;
                            androidx.collection.j0<a2> j0Var = this.providerUpdates;
                            this.nodeCountOverrides = null;
                            this.providerUpdates = null;
                            try {
                                this.reader = sVarZ2;
                                int iD3 = slotTable.d(anchor);
                                sVarZ2.R(iD3);
                                this.changeListWriter.A(iD3);
                                l1.a aVar5 = new l1.a();
                                l1.b bVar4 = this.changeListWriter;
                                l1.a aVarP2 = bVar4.getChangeList();
                                try {
                                    bVar4.V(aVar5);
                                    sVar = sVarZ2;
                                    try {
                                        l1.b bVar5 = this.changeListWriter;
                                        boolean zQ = bVar5.getImplicitRootStart();
                                        try {
                                            bVar5.W(false);
                                            k1Var2.j();
                                            try {
                                                j0Var = j0Var;
                                                bVar2 = bVar4;
                                                aVar2 = aVarP2;
                                                try {
                                                    i1(k1Var2.getComposition(), k1Var.getComposition(), Integer.valueOf(sVar.getCurrent()), k1Var2.d(), new Function0() { // from class: k1.m
                                                        public final Object invoke() {
                                                            return b.U0(this.f19102a, k1Var);
                                                        }
                                                    });
                                                    try {
                                                        bVar5.W(zQ);
                                                        try {
                                                            bVar2.V(aVar2);
                                                            this.changeListWriter.t(aVar5, intRef);
                                                            Unit unit2 = Unit.INSTANCE;
                                                            try {
                                                                this.reader = sVar2;
                                                                this.nodeCountOverrides = iArr;
                                                                this.providerUpdates = j0Var;
                                                                sVar.d();
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                sVar.d();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            this.reader = sVar2;
                                                            this.nodeCountOverrides = iArr;
                                                            this.providerUpdates = j0Var;
                                                            throw th;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        bVar2.V(aVar2);
                                                        throw th;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    bVar5.W(zQ);
                                                    throw th;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                j0Var = j0Var;
                                                aVar2 = aVarP2;
                                                bVar2 = bVar4;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            j0Var = j0Var;
                                            bVar2 = bVar4;
                                            aVar2 = aVarP2;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        bVar2 = bVar4;
                                        aVar2 = aVarP2;
                                        bVar2.V(aVar2);
                                        throw th;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    sVar = sVarZ2;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                j0Var = j0Var;
                                sVar = sVarZ2;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            sVar = sVarZ2;
                        }
                    }
                    try {
                        this.changeListWriter.Y();
                        i7++;
                        list = references;
                        size = size;
                        bVar3 = bVar3;
                        aVarP = aVarP;
                        i6 = 0;
                    } catch (Throwable th12) {
                        th = th12;
                        bVar = bVar3;
                        aVar = aVarP;
                        bVar.V(aVar);
                        throw th;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    bVar3 = bVar3;
                    aVarP = aVarP;
                }
            }
            l1.b bVar6 = bVar3;
            l1.a aVar6 = aVarP;
            this.changeListWriter.h();
            this.changeListWriter.A(0);
            bVar6.V(aVar6);
        } catch (Throwable th14) {
            th = th14;
            bVar = bVar3;
            aVar = aVarP;
        }
    }

    private final void S1() {
        if (this.nodeExpected) {
            androidx.compose.runtime.d.v("A call to createNode(), emitNode() or useNode() expected");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T0(b bVar, l1.a aVar, SlotReader sVar, k1 k1Var) {
        l1.b bVar2 = bVar.changeListWriter;
        l1.a aVarP = bVar2.getChangeList();
        try {
            bVar2.V(aVar);
            SlotReader sVar2 = bVar.reader;
            int[] iArr = bVar.nodeCountOverrides;
            androidx.collection.j0<a2> j0Var = bVar.providerUpdates;
            bVar.nodeCountOverrides = null;
            bVar.providerUpdates = null;
            try {
                bVar.reader = sVar;
                l1.b bVar3 = bVar.changeListWriter;
                boolean zQ = bVar3.getImplicitRootStart();
                try {
                    bVar3.W(false);
                    bVar.X0(k1Var.c(), k1Var.getLocals(), k1Var.getParameter(), true);
                    bVar3.W(zQ);
                    Unit unit = Unit.INSTANCE;
                    bVar.reader = sVar2;
                    bVar.nodeCountOverrides = iArr;
                    bVar.providerUpdates = j0Var;
                    bVar2.V(aVarP);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    bVar3.W(zQ);
                    throw th;
                }
            } catch (Throwable th2) {
                bVar.reader = sVar2;
                bVar.nodeCountOverrides = iArr;
                bVar.providerUpdates = j0Var;
                throw th2;
            }
        } catch (Throwable th3) {
            bVar2.V(aVarP);
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U0(b bVar, k1 k1Var) {
        bVar.X0(k1Var.c(), k1Var.getLocals(), k1Var.getParameter(), true);
        return Unit.INSTANCE;
    }

    private final int W0(int index) {
        return (-2) - index;
    }

    private final void X0(p008k1.h1<Object> content, a2 locals, Object parameter, boolean force) {
        T(126665345, content);
        O1(parameter);
        long compositeKeyHashCode = getCompositeKeyHashCode();
        try {
            this.compositeKeyHashCode = 126665345;
            boolean z6 = false;
            if (getInserting()) {
                SlotWriter.v0(this.writer, 0, 1, null);
            }
            if (!getInserting() && !Intrinsics.areEqual(this.reader.l(), locals)) {
                z6 = true;
            }
            if (z6) {
                n1(locals);
            }
            C1(202, androidx.compose.runtime.d.F(), k.INSTANCE.a(), locals);
            this.providerCache = null;
            if (!getInserting() || force) {
                boolean z7 = this.providersInvalid;
                this.providersInvalid = z6;
                s1.w.a(this, s1.v.c(316014703, true, new d(content, parameter)));
                this.providersInvalid = z7;
            } else {
                this.writerHasAProvider = true;
                SlotWriter slotWriter = this.writer;
                this.parentContext.m(new k1(content, parameter, getComposition(), this.insertTable, slotWriter.B(slotWriter.H0(slotWriter.getParent())), CollectionsKt.emptyList(), r0(), null));
            }
            A0();
            this.providerCache = null;
            this.compositeKeyHashCode = compositeKeyHashCode;
            Y();
        } catch (Throwable th) {
            try {
                throw x1.d.b(th, new Function0() { // from class: k1.o
                    public final Object invoke() {
                        return b.Y0(this.f19108a);
                    }
                });
            } catch (Throwable th2) {
                A0();
                this.providerCache = null;
                this.compositeKeyHashCode = compositeKeyHashCode;
                Y();
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Y0(b bVar) {
        return bVar.t0();
    }

    private final Object c1(SlotReader sVar, int i6) {
        return sVar.M(i6);
    }

    private final int d1(int groupLocation, int group, int recomposeGroup, int recomposeIndex) {
        int iQ = this.reader.Q(group);
        while (iQ != recomposeGroup && !this.reader.K(iQ)) {
            iQ = this.reader.Q(iQ);
        }
        if (this.reader.K(iQ)) {
            recomposeIndex = 0;
        }
        if (iQ == group) {
            return recomposeIndex;
        }
        int iQ1 = (Q1(iQ) - this.reader.O(group)) + recomposeIndex;
        loop1: while (recomposeIndex < iQ1 && iQ != groupLocation) {
            iQ++;
            while (iQ < groupLocation) {
                int iF = this.reader.F(iQ) + iQ;
                if (groupLocation >= iF) {
                    recomposeIndex += this.reader.K(iQ) ? 1 : Q1(iQ);
                    iQ = iF;
                }
            }
            break loop1;
        }
        return recomposeIndex;
    }

    private final void f0() {
        m0();
        m3.a(this.pendingStack);
        this.parentStateStack.a();
        this.entersStack.a();
        this.providersInvalidStack.a();
        this.providerUpdates = null;
        this.insertFixups.a();
        this.compositeKeyHashCode = 0;
        this.childrenComposing = 0;
        this.nodeExpected = false;
        this.inserting = false;
        this.reusing = false;
        this.isComposing = false;
        this.forciblyRecompose = false;
        this.reusingGroup = -1;
        if (!this.reader.getClosed()) {
            this.reader.d();
        }
        if (this.writer.getClosed()) {
            return;
        }
        J0();
    }

    private final int g1(int group) {
        int iQ = this.reader.Q(group) + 1;
        int i6 = 0;
        while (iQ < group) {
            if (!this.reader.H(iQ)) {
                i6++;
            }
            iQ += this.reader.F(iQ);
        }
        return i6;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042 A[Catch: all -> 0x0029, TRY_LEAVE, TryCatch #0 {all -> 0x0029, blocks: (B:3:0x0005, B:5:0x0013, B:7:0x0025, B:11:0x002f, B:10:0x002b, B:14:0x0036, B:16:0x003c, B:18:0x0042), top: B:23:0x0005 }] */
    private final <R> R i1(p008k1.j0 from, p008k1.j0 to, Integer index, List<? extends Pair<p, ? extends Object>> invalidations, Function0<? extends R> block) {
        R r6;
        boolean z6 = this.isComposing;
        int i6 = this.nodeIndex;
        try {
            this.isComposing = true;
            this.nodeIndex = 0;
            int size = invalidations.size();
            for (int i7 = 0; i7 < size; i7++) {
                Pair<p, ? extends Object> pair = invalidations.get(i7);
                p pVar = (p) pair.component1();
                Object objComponent2 = pair.component2();
                if (objComponent2 != null) {
                    I1(pVar, objComponent2);
                } else {
                    I1(pVar, null);
                }
            }
            if (from == null) {
                r6 = (R) block.invoke();
            } else {
                r6 = (R) from.n(to, index != null ? index.intValue() : -1, block);
                if (r6 == null) {
                    r6 = (R) block.invoke();
                }
            }
            return r6;
        } finally {
            this.isComposing = z6;
            this.nodeIndex = i6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object j1(b bVar, p008k1.j0 j0Var, p008k1.j0 j0Var2, Integer num, List list, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            j0Var = null;
        }
        if ((i6 & 2) != 0) {
            j0Var2 = null;
        }
        if ((i6 & 4) != 0) {
            num = null;
        }
        if ((i6 & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        return bVar.i1(j0Var, j0Var2, num, list, function0);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    private final void k0() {
        p pVar;
        boolean z6;
        if (getInserting()) {
            e composition = getComposition();
            Intrinsics.checkNotNull(composition, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            p pVar2 = new p(composition);
            m3.j(this.invalidateStack, pVar2);
            P1(pVar2);
            F0(pVar2);
            return;
        }
        l lVarV = androidx.compose.runtime.d.V(this.invalidations, this.reader.getParent());
        Object objL = this.reader.L();
        if (Intrinsics.areEqual(objL, Composer.INSTANCE.a())) {
            e composition2 = getComposition();
            Intrinsics.checkNotNull(composition2, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            pVar = new p(composition2);
            P1(pVar);
        } else {
            Intrinsics.checkNotNull(objL, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            pVar = (p) objL;
        }
        if (lVarV != null) {
            z6 = true;
        } else {
            boolean zL = pVar.l();
            if (zL) {
                pVar.G(false);
            }
            if (zL) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        pVar.I(z6);
        m3.j(this.invalidateStack, pVar);
        F0(pVar);
        if (pVar.m()) {
            pVar.H(false);
            pVar.L(true);
            this.changeListWriter.Z(pVar);
            if (this.reusing || !pVar.r()) {
                return;
            }
            this.reusing = true;
            pVar.K(true);
        }
    }

    private final void k1() {
        boolean z6 = this.isComposing;
        this.isComposing = true;
        int iU = this.reader.getParent();
        int iF = this.reader.F(iU) + iU;
        int i6 = this.nodeIndex;
        long compositeKeyHashCode = getCompositeKeyHashCode();
        int i7 = this.groupNodeCount;
        int i8 = this.rGroupIndex;
        l lVarD = androidx.compose.runtime.d.D(this.invalidations, this.reader.getCurrent(), iF);
        boolean z7 = false;
        int i9 = iU;
        while (lVarD != null) {
            int iB = lVarD.getLocation();
            p pVarC = lVarD.getScope();
            androidx.compose.runtime.d.V(this.invalidations, iB);
            if (lVarD.d()) {
                this.reader.R(iB);
                int iK = this.reader.getCurrent();
                o1(i9, iK, iU);
                this.nodeIndex = d1(iB, iK, iU, i6);
                this.rGroupIndex = g1(iK);
                this.compositeKeyHashCode = p0(this.reader.Q(iK), iU, compositeKeyHashCode);
                this.providerCache = null;
                pVarC.e(this);
                this.providerCache = null;
                this.reader.S(iU);
                z7 = true;
                i9 = iK;
            } else {
                m3.j(this.invalidateStack, pVarC);
                this.observerHolder.a();
                pVarC.B();
                m3.i(this.invalidateStack);
            }
            lVarD = androidx.compose.runtime.d.D(this.invalidations, this.reader.getCurrent(), iF);
        }
        if (z7) {
            o1(i9, iU, iU);
            this.reader.U();
            int iQ1 = Q1(iU);
            this.nodeIndex = i6 + iQ1;
            this.groupNodeCount = i7 + iQ1;
            this.rGroupIndex = i8;
        } else {
            y1();
        }
        this.compositeKeyHashCode = compositeKeyHashCode;
        this.isComposing = z6;
    }

    private final void l1() {
        r1(this.reader.getCurrent());
        this.changeListWriter.R();
    }

    private final void m0() {
        this.pending = null;
        this.nodeIndex = 0;
        this.groupNodeCount = 0;
        this.compositeKeyHashCode = 0L;
        this.nodeExpected = false;
        this.changeListWriter.U();
        m3.a(this.invalidateStack);
        n0();
    }

    private final void m1(p008k1.b anchor) {
        if (this.insertFixups.e()) {
            this.changeListWriter.u(anchor, this.insertTable);
        } else {
            this.changeListWriter.v(anchor, this.insertTable, this.insertFixups);
            this.insertFixups = new l1.c();
        }
    }

    private final void n0() {
        this.nodeCountOverrides = null;
        this.nodeCountVirtualOverrides = null;
    }

    private final void n1(a2 providers) {
        androidx.collection.j0<a2> j0Var = this.providerUpdates;
        if (j0Var == null) {
            j0Var = new androidx.collection.j0<>(0, 1, null);
            this.providerUpdates = j0Var;
        }
        j0Var.r(this.reader.getCurrent(), providers);
    }

    private final void o1(int oldGroup, int newGroup, int commonRoot) {
        SlotReader sVar = this.reader;
        int iR = androidx.compose.runtime.d.R(sVar, oldGroup, newGroup, commonRoot);
        while (oldGroup > 0 && oldGroup != iR) {
            if (sVar.K(oldGroup)) {
                this.changeListWriter.B();
            }
            oldGroup = sVar.Q(oldGroup);
        }
        y0(newGroup, iR);
    }

    private final long p0(int group, int recomposeGroup, long recomposeKey) {
        long jRotateLeft;
        long jRotateLeft2 = 0;
        int i6 = 3;
        int i7 = 0;
        while (group >= 0) {
            if (group == recomposeGroup) {
                jRotateLeft = Long.rotateLeft(recomposeKey, i7);
            } else {
                int iR0 = R0(this.reader, group);
                if (iR0 == 126665345) {
                    jRotateLeft = Long.rotateLeft(iR0, i7);
                } else {
                    jRotateLeft2 = (jRotateLeft2 ^ Long.rotateLeft(iR0, i6)) ^ Long.rotateLeft(this.reader.H(group) ? 0 : g1(group), i7);
                    i6 = (i6 + 6) % 64;
                    i7 = (i7 + 6) % 64;
                    group = this.reader.Q(group);
                }
            }
            return jRotateLeft ^ jRotateLeft2;
        }
        return jRotateLeft2;
    }

    private final p008k1.b p1() {
        int i6;
        int i7;
        if (getInserting()) {
            if (!androidx.compose.runtime.d.O(this.writer)) {
                return null;
            }
            int currentGroup = this.writer.getCurrentGroup() - 1;
            int iH0 = this.writer.H0(currentGroup);
            while (true) {
                int i8 = iH0;
                i7 = currentGroup;
                currentGroup = i8;
                if (currentGroup == this.writer.getParent() || currentGroup < 0) {
                    break;
                }
                iH0 = this.writer.H0(currentGroup);
            }
            return this.writer.B(i7);
        }
        if (!androidx.compose.runtime.d.N(this.reader)) {
            return null;
        }
        int iK = this.reader.getCurrent() - 1;
        int iQ = this.reader.Q(iK);
        while (true) {
            int i9 = iQ;
            i6 = iK;
            iK = i9;
            if (iK == this.reader.getParent() || iK < 0) {
                break;
            }
            iQ = this.reader.Q(iK);
        }
        return this.reader.a(i6);
    }

    private final void q0() {
        if (!this.writer.getClosed()) {
            androidx.compose.runtime.d.v("Check failed");
        }
        J0();
    }

    private final void q1() {
        if (this.slotTable.j()) {
            getComposition().Y();
            l1.a aVar = new l1.a();
            this.deferredChanges = aVar;
            SlotReader sVarZ = this.slotTable.z();
            try {
                this.reader = sVarZ;
                l1.b bVar = this.changeListWriter;
                l1.a aVarP = bVar.getChangeList();
                try {
                    bVar.V(aVar);
                    r1(0);
                    this.changeListWriter.N();
                    bVar.V(aVarP);
                    Unit unit = Unit.INSTANCE;
                    sVarZ.d();
                } catch (Throwable th) {
                    bVar.V(aVarP);
                    throw th;
                }
            } catch (Throwable th2) {
                sVarZ.d();
                throw th2;
            }
        }
    }

    private final a2 r0() {
        a2 a2Var = this.providerCache;
        return a2Var != null ? a2Var : s0(this.reader.getParent());
    }

    private final void r1(int groupBeingRemoved) {
        boolean zK = this.reader.K(groupBeingRemoved);
        if (zK) {
            this.changeListWriter.i();
            this.changeListWriter.x(this.reader.M(groupBeingRemoved));
        }
        v1(this, groupBeingRemoved, groupBeingRemoved, zK, 0);
        this.changeListWriter.i();
        if (zK) {
            this.changeListWriter.B();
        }
    }

    private final a2 s0(int group) {
        a2 a2VarB;
        if (getInserting() && this.writerHasAProvider) {
            int parent = this.writer.getParent();
            while (parent > 0) {
                if (this.writer.i0(parent) == 202 && Intrinsics.areEqual(this.writer.j0(parent), androidx.compose.runtime.d.F())) {
                    Object objG0 = this.writer.g0(parent);
                    Intrinsics.checkNotNull(objG0, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    a2 a2Var = (a2) objG0;
                    this.providerCache = a2Var;
                    return a2Var;
                }
                parent = this.writer.H0(parent);
            }
        }
        if (this.reader.getGroupsSize() > 0) {
            while (group > 0) {
                if (this.reader.D(group) == 202 && Intrinsics.areEqual(this.reader.E(group), androidx.compose.runtime.d.F())) {
                    androidx.collection.j0<a2> j0Var = this.providerUpdates;
                    if (j0Var == null || (a2VarB = j0Var.b(group)) == null) {
                        Object objA = this.reader.A(group);
                        Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        a2VarB = (a2) objA;
                    }
                    this.providerCache = a2VarB;
                    return a2VarB;
                }
                group = this.reader.Q(group);
            }
        }
        a2 a2Var2 = this.rootProvider;
        this.providerCache = a2Var2;
        return a2Var2;
    }

    private static final k1 s1(b bVar, int i6, List<k1> list) {
        Object objE = bVar.reader.E(i6);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        p008k1.h1 h1Var = (p008k1.h1) objE;
        Object objC = bVar.reader.C(i6, 0);
        p008k1.b bVarA = bVar.reader.a(i6);
        int iF = bVar.reader.F(i6) + i6;
        ArrayList arrayList = new ArrayList();
        List<l> list2 = bVar.invalidations;
        for (int iB = androidx.compose.runtime.d.B(list2, i6); iB < list2.size(); iB++) {
            l lVar = list2.get(iB);
            if (lVar.getLocation() >= iF) {
                break;
            }
            arrayList.add(TuplesKt.to(lVar.getScope(), lVar.getInstances()));
        }
        return new k1(h1Var, objC, bVar.getComposition(), bVar.slotTable, bVarA, arrayList, bVar.s0(i6), list);
    }

    private final List<ComposeStackTraceFrame> t0() {
        if (!this.sourceMarkersEnabled) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(x1.b.c(this.writer, null, 0, null, 7, null));
        arrayList.addAll(x1.b.a(this.reader));
        arrayList.addAll(e1());
        return arrayList;
    }

    private static final k1 t1(b bVar, int i6) {
        int iD = bVar.reader.D(i6);
        Object objE = bVar.reader.E(i6);
        ArrayList arrayList = null;
        if (iD != 126665345 || !(objE instanceof p008k1.h1)) {
            return null;
        }
        if (bVar.reader.e(i6)) {
            ArrayList arrayList2 = new ArrayList();
            u1(bVar, arrayList2, i6);
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return s1(bVar, i6, arrayList);
    }

    private static final void u1(b bVar, List<k1> list, int i6) {
        int iF = bVar.reader.F(i6) + i6;
        int iF2 = i6 + 1;
        while (iF2 < iF) {
            if (bVar.reader.G(iF2)) {
                k1 k1VarT1 = t1(bVar, iF2);
                if (k1VarT1 != null) {
                    list.add(k1VarT1);
                }
            } else if (bVar.reader.e(iF2)) {
                u1(bVar, list, iF2);
            }
            iF2 += bVar.reader.F(iF2);
        }
    }

    private static final int v1(b bVar, int i6, int i7, boolean z6, int i8) {
        SlotReader sVar = bVar.reader;
        if (!sVar.G(i7)) {
            if (!sVar.e(i7)) {
                if (sVar.K(i7)) {
                    return 1;
                }
                return sVar.O(i7);
            }
            int iF = sVar.F(i7) + i7;
            int iV1 = 0;
            for (int iF2 = i7 + 1; iF2 < iF; iF2 += sVar.F(iF2)) {
                boolean zK = sVar.K(iF2);
                if (zK) {
                    bVar.changeListWriter.i();
                    bVar.changeListWriter.x(sVar.M(iF2));
                }
                iV1 += v1(bVar, i6, iF2, zK || z6, zK ? 0 : i8 + iV1);
                if (zK) {
                    bVar.changeListWriter.i();
                    bVar.changeListWriter.B();
                }
            }
            if (sVar.K(i7)) {
                return 1;
            }
            return iV1;
        }
        int iD = sVar.D(i7);
        Object objE = sVar.E(i7);
        if (iD == 126665345 && (objE instanceof p008k1.h1)) {
            k1 k1VarT1 = t1(bVar, i7);
            if (k1VarT1 != null) {
                bVar.parentContext.c(k1VarT1);
                bVar.changeListWriter.M();
                bVar.changeListWriter.O(bVar.getComposition(), bVar.parentContext, k1VarT1);
            }
            if (!z6 || i7 == i6) {
                return sVar.O(i7);
            }
            bVar.changeListWriter.j(i8, i7);
            return 0;
        }
        if (iD != 206 || !Intrinsics.areEqual(objE, androidx.compose.runtime.d.L())) {
            if (sVar.K(i7)) {
                return 1;
            }
            return sVar.O(i7);
        }
        Object objC = sVar.C(i7, 0);
        a aVar = objC instanceof a ? (a) objC : null;
        if (aVar != null) {
            for (b bVar2 : aVar.getRef().z()) {
                bVar2.q1();
                bVar.parentContext.u(bVar2.getComposition());
            }
        }
        return sVar.O(i7);
    }

    private final void w0(t0<Object, Object> invalidationsRequested, Function2<? super Composer, ? super Integer, Unit> content) {
        if (this.isComposing) {
            androidx.compose.runtime.d.v("Reentrant composition is not supported");
        }
        this.observerHolder.a();
        s1.k0 k0Var = s1.k0.f21697a;
        Object objA = k0Var.a("Compose:recompose");
        try {
            this.compositionToken = Long.hashCode(androidx.compose.runtime.snapshots.j.M().getSnapshotId());
            this.providerUpdates = null;
            K1(invalidationsRequested);
            this.nodeIndex = 0;
            this.isComposing = true;
            try {
                H1();
                Object objA1 = a1();
                if (objA1 != content && content != null) {
                    P1(content);
                }
                c cVar = this.derivedStateObserver;
                m1.c<p008k1.k0> cVarC = d0.c();
                try {
                    cVarC.c(cVar);
                    if (content != null) {
                        E1(200, androidx.compose.runtime.d.G());
                        s1.w.a(this, content);
                        A0();
                    } else if ((!this.forciblyRecompose && !this.providersInvalid) || objA1 == null || Intrinsics.areEqual(objA1, Composer.INSTANCE.a())) {
                        w1();
                    } else {
                        E1(200, androidx.compose.runtime.d.G());
                        s1.w.a(this, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(objA1, 2));
                        A0();
                    }
                    cVarC.u(cVarC.getSize() - 1);
                    C0();
                    this.isComposing = false;
                    this.invalidations.clear();
                    q0();
                    Unit unit = Unit.INSTANCE;
                    k0Var.b(objA);
                } catch (Throwable th) {
                    cVarC.u(cVarC.getSize() - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw x1.d.b(th2, new Function0() { // from class: k1.n
                        public final Object invoke() {
                            return b.x0(this.f19105a);
                        }
                    });
                } catch (Throwable th3) {
                    this.isComposing = false;
                    this.invalidations.clear();
                    f0();
                    q0();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            s1.k0.f21697a.b(objA);
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List x0(b bVar) {
        return bVar.t0();
    }

    private final void x1() {
        this.groupNodeCount += this.reader.T();
    }

    private final void y0(int group, int nearestCommonRoot) {
        if (group <= 0 || group == nearestCommonRoot) {
            return;
        }
        y0(this.reader.Q(group), nearestCommonRoot);
        if (this.reader.K(group)) {
            this.changeListWriter.x(c1(this.reader, group));
        }
    }

    private final void y1() {
        this.groupNodeCount = this.reader.v();
        this.reader.U();
    }

    private final void z0(boolean isNode) {
        long jRotateRight;
        long j6;
        int iW;
        List<y0> list;
        long jRotateRight2;
        long j7;
        int iE = this.parentStateStack.e() - 1;
        if (getInserting()) {
            int parent = this.writer.getParent();
            int iI0 = this.writer.i0(parent);
            Object objJ0 = this.writer.j0(parent);
            Object objG0 = this.writer.g0(parent);
            if (objJ0 != null) {
                int iOrdinal = objJ0 instanceof Enum ? ((Enum) objJ0).ordinal() : objJ0.hashCode();
                jRotateRight2 = Long.rotateRight(getCompositeKeyHashCode() ^ ((long) 0), 3);
                j7 = iOrdinal;
            } else if (objG0 == null || iI0 != 207 || Intrinsics.areEqual(objG0, Composer.INSTANCE.a())) {
                jRotateRight2 = Long.rotateRight(getCompositeKeyHashCode() ^ ((long) iE), 3);
                j7 = iI0;
            } else {
                this.compositeKeyHashCode = Long.rotateRight(((long) objG0.hashCode()) ^ Long.rotateRight(getCompositeKeyHashCode() ^ ((long) iE), 3), 3);
            }
            this.compositeKeyHashCode = Long.rotateRight(jRotateRight2 ^ j7, 3);
        } else {
            int iU = this.reader.getParent();
            int iD = this.reader.D(iU);
            Object objE = this.reader.E(iU);
            Object objA = this.reader.A(iU);
            if (objE != null) {
                int iOrdinal2 = objE instanceof Enum ? ((Enum) objE).ordinal() : objE.hashCode();
                jRotateRight = Long.rotateRight(getCompositeKeyHashCode() ^ ((long) 0), 3);
                j6 = iOrdinal2;
            } else if (objA == null || iD != 207 || Intrinsics.areEqual(objA, Composer.INSTANCE.a())) {
                jRotateRight = Long.rotateRight(getCompositeKeyHashCode() ^ ((long) iE), 3);
                j6 = iD;
            } else {
                this.compositeKeyHashCode = Long.rotateRight(((long) objA.hashCode()) ^ Long.rotateRight(getCompositeKeyHashCode() ^ ((long) iE), 3), 3);
            }
            this.compositeKeyHashCode = Long.rotateRight(jRotateRight ^ j6, 3);
        }
        int i6 = this.groupNodeCount;
        n nVar = this.pending;
        if (nVar != null && nVar.b().size() > 0) {
            List<y0> listB = nVar.b();
            List<y0> listF = nVar.f();
            Set setE = v1.b.e(listF);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size = listF.size();
            int size2 = listB.size();
            int i7 = 0;
            int i8 = 0;
            int iO = 0;
            while (i7 < size2) {
                y0 y0Var = listB.get(i7);
                if (setE.contains(y0Var)) {
                    list = listB;
                    if (!linkedHashSet.contains(y0Var)) {
                        if (i8 < size) {
                            y0 y0Var2 = listF.get(i8);
                            if (y0Var2 != y0Var) {
                                int iG = nVar.g(y0Var2);
                                linkedHashSet.add(y0Var2);
                                if (iG != iO) {
                                    int iO2 = nVar.o(y0Var2);
                                    this.changeListWriter.y(nVar.getStartIndex() + iG, iO + nVar.getStartIndex(), iO2);
                                    nVar.j(iG, iO, iO2);
                                }
                            } else {
                                i7++;
                            }
                            i8++;
                            iO += nVar.o(y0Var2);
                            listB = list;
                            listF = listF;
                        }
                    }
                    listB = list;
                } else {
                    this.changeListWriter.S(nVar.g(y0Var) + nVar.getStartIndex(), y0Var.getNodes());
                    nVar.n(y0Var.getLocation(), 0);
                    this.changeListWriter.z(y0Var.getLocation());
                    this.reader.R(y0Var.getLocation());
                    l1();
                    this.reader.T();
                    list = listB;
                    androidx.compose.runtime.d.W(this.invalidations, y0Var.getLocation(), y0Var.getLocation() + this.reader.F(y0Var.getLocation()));
                }
                i7++;
                listB = list;
            }
            this.changeListWriter.i();
            if (listB.size() > 0) {
                this.changeListWriter.z(this.reader.m());
                this.reader.U();
            }
        }
        boolean inserting = getInserting();
        if (!inserting && (iW = this.reader.w()) > 0) {
            this.changeListWriter.a0(iW);
        }
        int i9 = this.nodeIndex;
        while (!this.reader.I()) {
            int iK = this.reader.getCurrent();
            l1();
            this.changeListWriter.S(i9, this.reader.T());
            androidx.compose.runtime.d.W(this.invalidations, iK, this.reader.getCurrent());
        }
        if (inserting) {
            if (isNode) {
                this.insertFixups.c();
                i6 = 1;
            }
            this.reader.f();
            int parent2 = this.writer.getParent();
            this.writer.R();
            if (!this.reader.t()) {
                int iW0 = W0(parent2);
                this.writer.S();
                this.writer.J(true);
                m1(this.insertAnchor);
                this.inserting = false;
                if (!this.slotTable.isEmpty()) {
                    L1(iW0, 0);
                    M1(iW0, i6);
                }
            }
        } else {
            if (isNode) {
                this.changeListWriter.B();
            }
            this.changeListWriter.g();
            int iU2 = this.reader.getParent();
            if (i6 != Q1(iU2)) {
                M1(iU2, i6);
            }
            if (isNode) {
                i6 = 1;
            }
            this.reader.g();
            this.changeListWriter.i();
        }
        G0(i6, inserting);
    }

    private final List<ComposeStackTraceFrame> z1(int group, Integer dataOffset) {
        if (!this.sourceMarkersEnabled) {
            return CollectionsKt.emptyList();
        }
        SlotReader sVarZ = this.slotTable.z();
        try {
            return x1.b.g(sVarZ, group, dataOffset);
        } finally {
            sVarZ.d();
        }
    }

    @Override // androidx.compose.runtime.Composer
    public boolean A(long value) {
        Object objA1 = a1();
        if ((objA1 instanceof Long) && value == ((Number) objA1).longValue()) {
            return false;
        }
        P1(Long.valueOf(value));
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public boolean B(char value) {
        Object objA1 = a1();
        if ((objA1 instanceof Character) && value == ((Character) objA1).charValue()) {
            return false;
        }
        P1(Character.valueOf(value));
        return true;
    }

    public final void B0() {
        if (!(!this.isComposing && this.reusingGroup == 100)) {
            b2.a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.reusingGroup = -1;
        this.reusing = false;
    }

    public final List<ComposeStackTraceFrame> B1(final Object value) {
        List<ComposeStackTraceFrame> listPlus;
        if (!this.sourceMarkersEnabled) {
            return CollectionsKt.emptyList();
        }
        ObjectLocation objectLocationD = x1.b.d(this.slotTable, new Function1() { // from class: k1.p
            public final Object invoke(Object obj) {
                return Boolean.valueOf(b.A1(value, obj));
            }
        });
        return (objectLocationD == null || (listPlus = CollectionsKt.plus(z1(objectLocationD.getGroup(), objectLocationD.getDataOffset()), e1())) == null) ? CollectionsKt.emptyList() : listPlus;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: C, reason: from getter */
    public boolean getInserting() {
        return this.inserting;
    }

    @Override // androidx.compose.runtime.Composer
    public Composer D(int key) {
        v(key);
        k0();
        return this;
    }

    @Override // androidx.compose.runtime.Composer
    public p008k1.c<?> E() {
        return this.applier;
    }

    @Override // androidx.compose.runtime.Composer
    public d3 F() {
        p008k1.b bVarA;
        p pVar = null;
        p pVar2 = m3.f(this.invalidateStack) ? (p) m3.i(this.invalidateStack) : null;
        if (pVar2 != null) {
            pVar2.I(false);
            Function1<p008k1.s, Unit> function1H0 = H0(pVar2);
            if (function1H0 != null) {
                this.changeListWriter.f(function1H0, getComposition());
            }
            if (pVar2.q()) {
                pVar2.L(false);
                this.changeListWriter.k(pVar2);
                pVar2.M(false);
                if (pVar2.p()) {
                    pVar2.K(false);
                    this.reusing = false;
                }
            }
        }
        if (pVar2 != null && !pVar2.s() && (pVar2.t() || this.forceRecomposeScopes)) {
            if (pVar2.getAnchor() == null) {
                if (getInserting()) {
                    SlotWriter slotWriter = this.writer;
                    bVarA = slotWriter.B(slotWriter.getParent());
                } else {
                    SlotReader sVar = this.reader;
                    bVarA = sVar.a(sVar.getParent());
                }
                pVar2.D(bVarA);
            }
            pVar2.F(false);
            pVar = pVar2;
        }
        z0(false);
        return pVar;
    }

    @Override // androidx.compose.runtime.Composer
    public void G() {
        C1(125, null, k.INSTANCE.b(), null);
        this.nodeExpected = true;
    }

    public final void G1() {
        this.reusingGroup = 100;
        this.reusing = true;
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: H, reason: from getter */
    public CoroutineContext getApplyCoroutineContext() {
        return this.applyCoroutineContext;
    }

    @Override // androidx.compose.runtime.Composer
    public void I(Object value) {
        J1(value);
    }

    public final boolean I1(p scope, Object instance) {
        p008k1.b anchor = scope.getAnchor();
        if (anchor == null) {
            return false;
        }
        int iD = anchor.d(this.reader.getTable());
        if (!this.isComposing || iD < this.reader.getCurrent()) {
            return false;
        }
        androidx.compose.runtime.d.M(this.invalidations, iD, scope, instance);
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public void J() {
        A0();
        p pVarM0 = M0();
        if (pVarM0 == null || !pVarM0.t()) {
            return;
        }
        pVarM0.E(true);
    }

    @PublishedApi
    public final void J1(Object value) {
        boolean z6 = value instanceof x2;
        Object obj = value;
        if (z6) {
            y2 y2Var = new y2((x2) value, p1());
            if (getInserting()) {
                this.changeListWriter.P(y2Var);
            }
            this.abandonSet.add(value);
            obj = y2Var;
        }
        P1(obj);
    }

    @Override // androidx.compose.runtime.Composer
    public void K() {
        this.forceRecomposeScopes = true;
        this.sourceMarkersEnabled = true;
        this.slotTable.i();
        this.insertTable.i();
        this.writer.x1();
    }

    public final boolean K0() {
        return this.childrenComposing > 0;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x009f A[LOOP:1: B:17:0x004b->B:32:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2 A[EDGE_INSN: B:40:0x00a2->B:33:0x00a2 BREAK  A[LOOP:1: B:17:0x004b->B:32:0x009f], SYNTHETIC] */
    public final void K1(t0<Object, Object> invalidationsRequested) {
        for (int lastIndex = CollectionsKt.getLastIndex(this.invalidations); -1 < lastIndex; lastIndex--) {
            l lVar = this.invalidations.get(lastIndex);
            p008k1.b anchor = lVar.getScope().getAnchor();
            if (anchor == null || !anchor.b()) {
                this.invalidations.remove(lastIndex);
            } else if (lVar.getLocation() != anchor.getLocation()) {
                lVar.f(anchor.getLocation());
            }
        }
        Object[] objArr = invalidationsRequested.keys;
        Object[] objArr2 = invalidationsRequested.values;
        long[] jArr = invalidationsRequested.metadata;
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
                            Object obj2 = objArr2[i9];
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
                            p pVar = (p) obj;
                            p008k1.b anchor2 = pVar.getAnchor();
                            if (anchor2 != null) {
                                int location = anchor2.getLocation();
                                List<l> list = this.invalidations;
                                if (obj2 == c3.f19030a) {
                                    obj2 = null;
                                }
                                list.add(new l(pVar, location, obj2));
                            }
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
        CollectionsKt.sortWith(this.invalidations, androidx.compose.runtime.d.f4574h);
    }

    @Override // androidx.compose.runtime.Composer
    public i2 L() {
        return M0();
    }

    /* JADX INFO: renamed from: L0, reason: from getter */
    public e getComposition() {
        return this.composition;
    }

    @Override // androidx.compose.runtime.Composer
    public void M() {
        if (this.reusing && this.reader.getParent() == this.reusingGroup) {
            this.reusingGroup = -1;
            this.reusing = false;
        }
        z0(false);
    }

    public final p M0() {
        ArrayList arrayList = this.invalidateStack;
        if (this.childrenComposing == 0 && m3.f(arrayList)) {
            return (p) m3.g(arrayList);
        }
        return null;
    }

    @Override // androidx.compose.runtime.Composer
    public void N(int key) {
        C1(key, null, k.INSTANCE.a(), null);
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public final l1.a getDeferredChanges() {
        return this.deferredChanges;
    }

    @Override // androidx.compose.runtime.Composer
    public Object O() {
        return b1();
    }

    public final x1.h O0() {
        if (this.sourceMarkersEnabled) {
            return this.errorContext;
        }
        return null;
    }

    @Override // androidx.compose.runtime.Composer
    public void P(i2 scope) {
        p pVar = scope instanceof p ? (p) scope : null;
        if (pVar != null) {
            pVar.O(true);
        }
    }

    @PublishedApi
    public final void P1(Object value) {
        if (getInserting()) {
            this.writer.o1(value);
            return;
        }
        if (!this.reader.getHadNext()) {
            l1.b bVar = this.changeListWriter;
            SlotReader sVar = this.reader;
            bVar.a(sVar.a(sVar.getParent()), value);
            return;
        }
        int iQ = this.reader.q() - 1;
        if (!this.changeListWriter.r()) {
            this.changeListWriter.e0(value, iQ);
            return;
        }
        l1.b bVar2 = this.changeListWriter;
        SlotReader sVar2 = this.reader;
        bVar2.b0(value, sVar2.a(sVar2.getParent()), iQ);
    }

    @Override // androidx.compose.runtime.Composer
    public x1.e Q() {
        x1.e eVar = this._compositionData;
        if (eVar != null) {
            return eVar;
        }
        p008k1.v vVar = new p008k1.v(getComposition());
        this._compositionData = vVar;
        return vVar;
    }

    /* JADX INFO: renamed from: Q0, reason: from getter */
    public final SlotReader getReader() {
        return this.reader;
    }

    @Override // androidx.compose.runtime.Composer
    public boolean R(Object value) {
        if (a1() == value) {
            return false;
        }
        P1(value);
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public void S() {
        C1(-127, null, k.INSTANCE.a(), null);
    }

    @Override // androidx.compose.runtime.Composer
    public void T(int key, Object dataKey) {
        C1(key, dataKey, k.INSTANCE.a(), null);
    }

    @Override // androidx.compose.runtime.Composer
    public void U() {
        this.reusing = false;
    }

    @Override // androidx.compose.runtime.Composer
    public <T> void V(Function0<? extends T> factory) {
        R1();
        if (!getInserting()) {
            androidx.compose.runtime.d.v("createNode() can only be called when inserting");
        }
        int iC = this.parentStateStack.c();
        SlotWriter slotWriter = this.writer;
        p008k1.b bVarB = slotWriter.B(slotWriter.getParent());
        this.groupNodeCount++;
        this.insertFixups.b(factory, iC, bVarB);
    }

    public void V0(List<Pair<k1, k1>> references) {
        try {
            S0(references);
            m0();
        } catch (Throwable th) {
            f0();
            throw th;
        }
    }

    @Override // androidx.compose.runtime.Composer
    public void W() {
        A0();
        A0();
        this.providersInvalid = androidx.compose.runtime.d.r(this.providersInvalidStack.g());
        this.providerCache = null;
    }

    @Override // androidx.compose.runtime.Composer
    public void Y() {
        A0();
    }

    @Override // androidx.compose.runtime.Composer
    public void Z() {
        A0();
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public final boolean getIsComposing() {
        return this.isComposing;
    }

    @Override // androidx.compose.runtime.Composer
    public int a() {
        return getInserting() ? -this.writer.getParent() : this.reader.getParent();
    }

    @PublishedApi
    public final Object a1() {
        if (getInserting()) {
            S1();
            return Composer.INSTANCE.a();
        }
        Object objL = this.reader.L();
        return (!this.reusing || (objL instanceof b3)) ? objL : Composer.INSTANCE.a();
    }

    @Override // androidx.compose.runtime.Composer
    public void b(boolean changed) {
        if (!(this.groupNodeCount == 0)) {
            androidx.compose.runtime.d.v("No nodes can be emitted before calling dactivateToEndGroup");
        }
        if (getInserting()) {
            return;
        }
        if (!changed) {
            y1();
            return;
        }
        int iK = this.reader.getCurrent();
        int iJ = this.reader.getEnd();
        this.changeListWriter.d();
        androidx.compose.runtime.d.W(this.invalidations, iK, iJ);
        this.reader.U();
    }

    @PublishedApi
    public final Object b1() {
        if (getInserting()) {
            S1();
            return Composer.INSTANCE.a();
        }
        Object objL = this.reader.L();
        if (!this.reusing || (objL instanceof b3)) {
            return objL instanceof y2 ? ((y2) objL).getWrapped() : objL;
        }
        return Composer.INSTANCE.a();
    }

    @Override // androidx.compose.runtime.Composer
    public boolean c() {
        p pVarM0;
        return (getInserting() || this.reusing || this.providersInvalid || (pVarM0 = M0()) == null || pVarM0.n() || this.forciblyRecompose) ? false : true;
    }

    @Override // androidx.compose.runtime.Composer
    public boolean changed(Object value) {
        if (Intrinsics.areEqual(a1(), value)) {
            return false;
        }
        P1(value);
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public void d(h2<?>[] values) {
        a2 a2VarN1;
        a2 a2VarR0 = r0();
        E1(201, androidx.compose.runtime.d.J());
        boolean z6 = true;
        boolean z7 = false;
        if (getInserting()) {
            a2VarN1 = N1(a2VarR0, p008k1.d0.d(values, a2VarR0, null, 4, null));
            this.writerHasAProvider = true;
        } else {
            Object objB = this.reader.B(0);
            Intrinsics.checkNotNull(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            a2 a2Var = (a2) objB;
            Object objB2 = this.reader.B(1);
            Intrinsics.checkNotNull(objB2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            a2 a2Var2 = (a2) objB2;
            a2 a2VarC = p008k1.d0.c(values, a2VarR0, a2Var2);
            if (c() && !this.reusing && Intrinsics.areEqual(a2Var2, a2VarC)) {
                x1();
                a2VarN1 = a2Var;
            } else {
                a2VarN1 = N1(a2VarR0, a2VarC);
                if (!this.reusing && Intrinsics.areEqual(a2VarN1, a2Var)) {
                    z6 = false;
                }
                z7 = z6;
            }
        }
        if (z7 && !getInserting()) {
            n1(a2VarN1);
        }
        this.providersInvalidStack.h(androidx.compose.runtime.d.s(this.providersInvalid));
        this.providersInvalid = z7;
        this.providerCache = a2VarN1;
        C1(202, androidx.compose.runtime.d.F(), k.INSTANCE.a(), a2VarN1);
    }

    @Override // androidx.compose.runtime.Composer
    public <V, T> void e(V value, Function2<? super T, ? super V, Unit> block) {
        if (getInserting()) {
            this.insertFixups.f(value, block);
        } else {
            this.changeListWriter.d0(value, block);
        }
    }

    public final List<ComposeStackTraceFrame> e1() {
        Integer numE;
        p008k1.s sVarI = this.parentContext.i();
        e eVar = sVarI instanceof e ? (e) sVarI : null;
        if (eVar != null && (numE = x1.b.e(eVar.getSlotTable(), this.parentContext)) != null) {
            SlotReader sVarZ = eVar.getSlotTable().z();
            try {
                return x1.b.g(sVarZ, numE.intValue(), 0);
            } finally {
                sVarZ.d();
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // androidx.compose.runtime.Composer
    /* JADX INFO: renamed from: f, reason: from getter */
    public long getCompositeKeyHashCode() {
        return this.compositeKeyHashCode;
    }

    public final void f1(Function0<Unit> block) {
        if (this.isComposing) {
            androidx.compose.runtime.d.v("Preparing a composition while composing is not supported");
        }
        this.isComposing = true;
        try {
            block.invoke();
        } finally {
            this.isComposing = false;
        }
    }

    @Override // androidx.compose.runtime.Composer
    public boolean g(boolean parametersChanged, int flags) {
        p pVarM0;
        if ((flags & 1) != 0 || (!getInserting() && !this.reusing)) {
            return parametersChanged || !c();
        }
        e3 e3Var = this.shouldPauseCallback;
        if (e3Var == null || (pVarM0 = M0()) == null || !e3Var.a() || pVarM0.q()) {
            return true;
        }
        pVarM0.O(true);
        pVarM0.M(this.reusing);
        pVarM0.H(true);
        this.changeListWriter.Q(pVarM0);
        this.parentContext.t(pVarM0);
        return false;
    }

    @Override // androidx.compose.runtime.Composer
    public void h(int marker) {
        if (marker < 0) {
            int i6 = -marker;
            SlotWriter slotWriter = this.writer;
            while (true) {
                int parent = slotWriter.getParent();
                if (parent <= i6) {
                    return;
                } else {
                    z0(slotWriter.t0(parent));
                }
            }
        } else {
            if (getInserting()) {
                SlotWriter slotWriter2 = this.writer;
                while (getInserting()) {
                    z0(slotWriter2.t0(slotWriter2.getParent()));
                }
            }
            SlotReader sVar = this.reader;
            while (true) {
                int iU = sVar.getParent();
                if (iU <= marker) {
                    return;
                } else {
                    z0(sVar.K(iU));
                }
            }
        }
    }

    public final boolean h1(t0<Object, Object> invalidationsRequested, e3 shouldPause) {
        if (!this.changes.c()) {
            androidx.compose.runtime.d.v("Expected applyChanges() to have been called");
        }
        if (m1.g.f(invalidationsRequested) <= 0 && this.invalidations.isEmpty() && !this.forciblyRecompose) {
            return false;
        }
        this.shouldPauseCallback = shouldPause;
        try {
            w0(invalidationsRequested, null);
            return this.changes.d();
        } finally {
            this.shouldPauseCallback = null;
        }
    }

    @Override // androidx.compose.runtime.Composer
    public p008k1.c0 i() {
        return r0();
    }

    @Override // androidx.compose.runtime.Composer
    public void j() {
        R1();
        if (getInserting()) {
            androidx.compose.runtime.d.v("useNode() called while inserting");
        }
        Object objP0 = P0(this.reader);
        this.changeListWriter.x(objP0);
        if (this.reusing && (objP0 instanceof p008k1.h)) {
            this.changeListWriter.f0(objP0);
        }
    }

    @Override // androidx.compose.runtime.Composer
    public void k() {
        A0();
        A0();
        this.providersInvalid = androidx.compose.runtime.d.r(this.providersInvalidStack.g());
        this.providerCache = null;
    }

    @Override // androidx.compose.runtime.Composer
    public void l() {
        z0(true);
    }

    public final void l0() {
        this.providerUpdates = null;
    }

    @Override // androidx.compose.runtime.Composer
    public void m(Function0<Unit> effect) {
        this.changeListWriter.X(effect);
    }

    @Override // androidx.compose.runtime.Composer
    public void n() {
        C1(125, null, k.INSTANCE.c(), null);
        this.nodeExpected = true;
    }

    @Override // androidx.compose.runtime.Composer
    public void o(h2<?> value) {
        r3<?> r3Var;
        a2 a2VarR0 = r0();
        E1(201, androidx.compose.runtime.d.J());
        Object objO = O();
        if (Intrinsics.areEqual(objO, Composer.INSTANCE.a())) {
            r3Var = null;
        } else {
            Intrinsics.checkNotNull(objO, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            r3Var = (r3) objO;
        }
        p008k1.x<?> xVarB = value.b();
        Intrinsics.checkNotNull(xVarB, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
        r3<?> r3VarB = xVarB.b(value, r3Var);
        boolean zAreEqual = Intrinsics.areEqual(r3VarB, r3Var);
        if (!zAreEqual) {
            I(r3VarB);
        }
        boolean z6 = true;
        boolean z7 = false;
        if (getInserting()) {
            if (value.getCanOverride() || !p008k1.d0.a(a2VarR0, xVarB)) {
                a2VarR0 = a2VarR0.e(xVarB, r3VarB);
            }
            this.writerHasAProvider = true;
        } else {
            SlotReader sVar = this.reader;
            Object objA = sVar.A(sVar.getCurrent());
            Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            a2 a2Var = (a2) objA;
            if (!(c() && zAreEqual) && (value.getCanOverride() || !p008k1.d0.a(a2VarR0, xVarB))) {
                a2VarR0 = a2VarR0.e(xVarB, r3VarB);
            } else if ((zAreEqual && !this.providersInvalid) || !this.providersInvalid) {
                a2VarR0 = a2Var;
            }
            if (!this.reusing && a2Var == a2VarR0) {
                z6 = false;
            }
            z7 = z6;
        }
        if (z7 && !getInserting()) {
            n1(a2VarR0);
        }
        this.providersInvalidStack.h(androidx.compose.runtime.d.s(this.providersInvalid));
        this.providersInvalid = z7;
        this.providerCache = a2VarR0;
        C1(202, androidx.compose.runtime.d.F(), k.INSTANCE.a(), a2VarR0);
    }

    public final void o0(t0<Object, Object> invalidationsRequested, Function2<? super Composer, ? super Integer, Unit> content, e3 shouldPause) {
        if (!this.changes.c()) {
            androidx.compose.runtime.d.v("Expected applyChanges() to have been called");
        }
        this.shouldPauseCallback = shouldPause;
        try {
            w0(invalidationsRequested, content);
        } finally {
            this.shouldPauseCallback = null;
        }
    }

    @Override // androidx.compose.runtime.Composer
    public <T> T p(p008k1.x<T> key) {
        return (T) p008k1.d0.b(r0(), key);
    }

    @Override // androidx.compose.runtime.Composer
    public void q(int key, Object dataKey) {
        if (!getInserting() && this.reader.n() == key && !Intrinsics.areEqual(this.reader.l(), dataKey) && this.reusingGroup < 0) {
            this.reusingGroup = this.reader.getCurrent();
            this.reusing = true;
        }
        C1(key, null, k.INSTANCE.a(), dataKey);
    }

    @Override // androidx.compose.runtime.Composer
    public void r() {
        if (!(this.groupNodeCount == 0)) {
            androidx.compose.runtime.d.v("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (getInserting()) {
            return;
        }
        p pVarM0 = M0();
        if (pVarM0 != null) {
            pVarM0.C();
        }
        if (this.invalidations.isEmpty()) {
            y1();
        } else {
            k1();
        }
    }

    @Override // androidx.compose.runtime.Composer
    public boolean s() {
        p pVarM0;
        return !c() || this.providersInvalid || ((pVarM0 = M0()) != null && pVarM0.k());
    }

    @Override // androidx.compose.runtime.Composer
    public void t() {
        A0();
    }

    @Override // androidx.compose.runtime.Composer
    public p008k1.t u() {
        b bVar;
        E1(206, androidx.compose.runtime.d.L());
        if (getInserting()) {
            SlotWriter.v0(this.writer, 0, 1, null);
        }
        Object objA1 = a1();
        a aVar = objA1 instanceof a ? (a) objA1 : null;
        if (aVar == null) {
            long compositeKeyHashCode = getCompositeKeyHashCode();
            boolean z6 = this.forceRecomposeScopes;
            boolean z7 = this.sourceMarkersEnabled;
            e composition = getComposition();
            if (composition == null) {
                composition = null;
            }
            p008k1.e0 observerHolder = composition != null ? composition.getObserverHolder() : null;
            bVar = this;
            aVar = new a(bVar.new C0053b(compositeKeyHashCode, z6, z7, observerHolder));
            bVar.P1(aVar);
        } else {
            bVar = this;
        }
        aVar.getRef().C(bVar.r0());
        bVar.A0();
        return aVar.getRef();
    }

    public final void u0() {
        m3.a(this.invalidateStack);
        this.invalidations.clear();
        this.changes.a();
        this.providerUpdates = null;
    }

    @Override // androidx.compose.runtime.Composer
    public void v(int key) {
        if (this.pending != null) {
            C1(key, null, k.INSTANCE.a(), null);
            return;
        }
        S1();
        this.compositeKeyHashCode = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) key), 3) ^ ((long) this.rGroupIndex);
        this.rGroupIndex++;
        SlotReader sVar = this.reader;
        if (getInserting()) {
            sVar.c();
            this.writer.j1(key, Composer.INSTANCE.a());
            E0(false, null);
            return;
        }
        if (sVar.n() == key && !sVar.s()) {
            sVar.W();
            E0(false, null);
            return;
        }
        if (!sVar.I()) {
            int i6 = this.nodeIndex;
            int iK = sVar.getCurrent();
            l1();
            this.changeListWriter.S(i6, sVar.T());
            androidx.compose.runtime.d.W(this.invalidations, iK, sVar.getCurrent());
        }
        sVar.c();
        this.inserting = true;
        this.providerCache = null;
        D0();
        SlotWriter slotWriter = this.writer;
        slotWriter.F();
        int currentGroup = slotWriter.getCurrentGroup();
        slotWriter.j1(key, Composer.INSTANCE.a());
        this.insertAnchor = slotWriter.B(currentGroup);
        E0(false, null);
    }

    public final void v0() {
        Object objA = s1.k0.f21697a.a("Compose:Composer.dispose");
        try {
            this.parentContext.w(this);
            u0();
            E().clear();
            this.isDisposed = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            s1.k0.f21697a.b(objA);
        }
    }

    @Override // androidx.compose.runtime.Composer
    public boolean w(boolean value) {
        Object objA1 = a1();
        if ((objA1 instanceof Boolean) && value == ((Boolean) objA1).booleanValue()) {
            return false;
        }
        P1(Boolean.valueOf(value));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e7  */
    public void w1() {
        long jRotateLeft;
        long j6;
        if (this.invalidations.isEmpty()) {
            x1();
            return;
        }
        SlotReader sVar = this.reader;
        int iN = sVar.n();
        Object objO = sVar.o();
        Object objL = sVar.l();
        int i6 = this.rGroupIndex;
        if (objO == null) {
            if (objL == null || iN != 207 || Intrinsics.areEqual(objL, Composer.INSTANCE.a())) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) iN), 3);
                j6 = i6;
            } else {
                this.compositeKeyHashCode = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) objL.hashCode()), 3) ^ ((long) i6);
            }
            F1(sVar.J(), null);
            k1();
            sVar.g();
            if (objO != null) {
                if (objO instanceof Enum) {
                    this.compositeKeyHashCode = Long.rotateRight(Long.rotateRight(getCompositeKeyHashCode() ^ ((long) 0), 3) ^ ((long) ((Enum) objO).ordinal()), 3);
                } else {
                    this.compositeKeyHashCode = Long.rotateRight(Long.rotateRight(getCompositeKeyHashCode() ^ ((long) 0), 3) ^ ((long) objO.hashCode()), 3);
                }
            }
            if (objL == null && iN == 207 && !Intrinsics.areEqual(objL, Composer.INSTANCE.a())) {
                this.compositeKeyHashCode = Long.rotateRight(Long.rotateRight(getCompositeKeyHashCode() ^ ((long) i6), 3) ^ ((long) objL.hashCode()), 3);
                return;
            } else {
                this.compositeKeyHashCode = Long.rotateRight(((long) iN) ^ Long.rotateRight(getCompositeKeyHashCode() ^ ((long) i6), 3), 3);
            }
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) (objO instanceof Enum ? ((Enum) objO).ordinal() : objO.hashCode())), 3);
        j6 = 0;
        this.compositeKeyHashCode = jRotateLeft ^ j6;
        F1(sVar.J(), null);
        k1();
        sVar.g();
        if (objO != null) {
            if (objL == null) {
            }
            this.compositeKeyHashCode = Long.rotateRight(((long) iN) ^ Long.rotateRight(getCompositeKeyHashCode() ^ ((long) i6), 3), 3);
        } else if (objO instanceof Enum) {
            this.compositeKeyHashCode = Long.rotateRight(Long.rotateRight(getCompositeKeyHashCode() ^ ((long) 0), 3) ^ ((long) ((Enum) objO).ordinal()), 3);
        } else {
            this.compositeKeyHashCode = Long.rotateRight(Long.rotateRight(getCompositeKeyHashCode() ^ ((long) 0), 3) ^ ((long) objO.hashCode()), 3);
        }
    }

    @Override // androidx.compose.runtime.Composer
    public boolean x(float value) {
        Object objA1 = a1();
        if ((objA1 instanceof Float) && value == ((Number) objA1).floatValue()) {
            return false;
        }
        P1(Float.valueOf(value));
        return true;
    }

    @Override // androidx.compose.runtime.Composer
    public void y() {
        this.reusing = this.reusingGroup >= 0;
    }

    @Override // androidx.compose.runtime.Composer
    public boolean z(int value) {
        Object objA1 = a1();
        if ((objA1 instanceof Integer) && value == ((Number) objA1).intValue()) {
            return false;
        }
        P1(Integer.valueOf(value));
        return true;
    }
}
