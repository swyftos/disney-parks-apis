package p008n1;

import a2.ComposeStackTraceFrame;
import a2.ObjectLocation;
import a2.e;
import a2.f;
import a2.h;
import a2.j;
import a2.p;
import androidx.collection.h0;
import androidx.collection.h1;
import androidx.collection.j0;
import androidx.collection.t0;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1.g;
import v1.IntRef;
import v1.a0;
import v1.k0;
import v1.v;
import v1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u009a\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b*\u0002»\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0004î\u0001\u0086\u0002BQ\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010\u0016J\u0019\u0010$\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b$\u0010%J\u0011\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020)2\u0006\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020)2\u0006\u0010/\u001a\u00020)2\u0006\u00100\u001a\u00020)H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00142\u0006\u00103\u001a\u00020)H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u0010\u0016J\u000f\u00107\u001a\u00020\u0014H\u0002¢\u0006\u0004\b7\u0010\u0016J\u000f\u00108\u001a\u00020\u0014H\u0002¢\u0006\u0004\b8\u0010\u0016J!\u0010<\u001a\u00020\u00142\u0006\u0010:\u001a\u0002092\b\u0010;\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b<\u0010=J3\u0010A\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010>\u001a\u0004\u0018\u00010\u001d2\u0006\u0010@\u001a\u00020?2\b\u0010;\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\bA\u0010BJ!\u0010E\u001a\u00020\u00142\u0006\u0010:\u001a\u0002092\b\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010I\u001a\u00020\u00142\u0006\u0010G\u001a\u00020\u00192\u0006\u0010H\u001a\u000209H\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\u00142\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0014H\u0002¢\u0006\u0004\bM\u0010\u0016J\u0017\u0010O\u001a\u00020\u00192\u0006\u0010N\u001a\u00020\u0019H\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010R\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u00192\u0006\u0010Q\u001a\u00020\u0019H\u0002¢\u0006\u0004\bR\u0010SJ/\u0010W\u001a\u00020\u00192\u0006\u0010T\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u00192\u0006\u0010U\u001a\u00020\u00192\u0006\u0010V\u001a\u00020\u0019H\u0002¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\bY\u0010PJ\u0017\u0010Z\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\bZ\u0010PJ\u001f\u0010\\\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u00192\u0006\u0010[\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\\\u0010SJ\u000f\u0010]\u001a\u00020\u0014H\u0002¢\u0006\u0004\b]\u0010\u0016J'\u0010a\u001a\u00020\u00142\u0006\u0010^\u001a\u00020\u00192\u0006\u0010_\u001a\u00020\u00192\u0006\u0010`\u001a\u00020\u0019H\u0002¢\u0006\u0004\ba\u0010bJ\u001f\u0010d\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u00192\u0006\u0010c\u001a\u00020\u0019H\u0002¢\u0006\u0004\bd\u0010SJ/\u0010h\u001a\u00060ej\u0002`f2\u0006\u0010,\u001a\u00020\u00192\u0006\u0010U\u001a\u00020\u00192\n\u0010g\u001a\u00060ej\u0002`fH\u0002¢\u0006\u0004\bh\u0010iJ\u001b\u0010k\u001a\u00020\u0019*\u00020j2\u0006\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0014H\u0002¢\u0006\u0004\bm\u0010\u0016J\u000f\u0010n\u001a\u00020\u0014H\u0002¢\u0006\u0004\bn\u0010\u0016J\u0017\u0010q\u001a\u00020\u00142\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bq\u0010rJ%\u0010u\u001a\u0010\u0012\u0004\u0012\u00020t\u0012\u0004\u0012\u00020\u0014\u0018\u00010s2\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bu\u0010vJ9\u0010|\u001a\u00020\u00142\u000e\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0w2\u0006\u0010y\u001a\u00020)2\b\u0010z\u001a\u0004\u0018\u00010\u001d2\u0006\u0010{\u001a\u000209H\u0002¢\u0006\u0004\b|\u0010}J1\u0010\u0082\u0001\u001a\u00020\u00142\u001d\u0010\u0081\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u00010\u007f0~H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001Jp\u0010\u008b\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u0084\u00012\f\b\u0002\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0085\u00012\f\b\u0002\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0085\u00012\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u00192\u001d\b\u0002\u0010\u0088\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020o\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u007f0~2\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0089\u0001H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0019\u0010\u008e\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010~H\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J,\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010~2\u0006\u0010,\u001a\u00020\u00192\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J9\u0010\u0095\u0001\u001a\u00020\u00142\u0014\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u001d0\u0093\u00012\u000f\u0010x\u001a\u000b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0089\u0001H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J \u0010\u0097\u0001\u001a\u0004\u0018\u00010\u001d*\u00020j2\u0006\u0010N\u001a\u00020\u0019H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0011\u0010\u0099\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0099\u0001\u0010\u0016J\u0011\u0010\u009a\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u009a\u0001\u0010\u0016J\u001b\u0010\u009c\u0001\u001a\u00020\u00142\u0007\u0010\u009b\u0001\u001a\u00020&H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u0011\u0010\u009e\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u009e\u0001\u0010\u0016J\u001a\u0010 \u0001\u001a\u00020\u00142\u0007\u0010\u009f\u0001\u001a\u00020\u0019H\u0002¢\u0006\u0005\b \u0001\u0010\u001cJ\u0011\u0010¡\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¡\u0001\u0010\u0016J\u0011\u0010¢\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¢\u0001\u0010\u0016J\u0011\u0010£\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b£\u0001\u0010\u0016J\u0019\u0010¤\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0005\b¤\u0001\u0010\u001cJ\u0011\u0010¥\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b¥\u0001\u0010\u0016J\u0019\u0010¦\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0005\b¦\u0001\u0010\u001cJ\u0011\u0010§\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b§\u0001\u0010\u0016J\u0011\u0010¨\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b¨\u0001\u0010\u0016J\u0011\u0010©\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b©\u0001\u0010\u0016J#\u0010\u0084\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0005\b\u0084\u0001\u0010 J\u0011\u0010ª\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bª\u0001\u0010\u0016J\u0011\u0010«\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0005\b«\u0001\u0010\u0016J\u0011\u0010¬\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¬\u0001\u0010\u0016J\u0011\u0010\u00ad\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0005\b\u00ad\u0001\u0010\u0016J\u0011\u0010®\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0005\b®\u0001\u0010\u0016J\u0011\u0010¯\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¯\u0001\u0010\u0016J\u0011\u0010°\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b°\u0001\u0010\u0016J)\u0010±\u0001\u001a\u00020\u0014\"\u0005\b\u0000\u0010±\u00012\u000e\u0010²\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0089\u0001H\u0016¢\u0006\u0006\b±\u0001\u0010³\u0001J\u0011\u0010´\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b´\u0001\u0010\u0016J\u0011\u0010µ\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\bµ\u0001\u0010\u0016J#\u0010¶\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0005\b¶\u0001\u0010 J\u0011\u0010·\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b·\u0001\u0010\u0016J\u0011\u0010¸\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¸\u0001\u0010\u0016J\u0011\u0010¹\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¹\u0001\u0010\u0016J\u000f\u0010º\u0001\u001a\u00020\u0014¢\u0006\u0005\bº\u0001\u0010\u0016J\u000f\u0010»\u0001\u001a\u00020\u0014¢\u0006\u0005\b»\u0001\u0010\u0016JJ\u0010¿\u0001\u001a\u00020\u0014\"\u0005\b\u0000\u0010¼\u0001\"\u0005\b\u0001\u0010±\u00012\u0006\u0010#\u001a\u00028\u00002 \u0010\u008a\u0001\u001a\u001b\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00140½\u0001¢\u0006\u0003\b¾\u0001H\u0016¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u0014\u0010Á\u0001\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u0014\u0010Ã\u0001\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0006\bÃ\u0001\u0010Â\u0001J\u001c\u0010Ä\u0001\u001a\u0002092\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u001c\u0010Æ\u0001\u001a\u0002092\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0006\bÆ\u0001\u0010Å\u0001J\u001b\u0010È\u0001\u001a\u0002092\u0007\u0010#\u001a\u00030Ç\u0001H\u0017¢\u0006\u0006\bÈ\u0001\u0010É\u0001J\u001a\u0010Ê\u0001\u001a\u0002092\u0006\u0010#\u001a\u000209H\u0017¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u001b\u0010Í\u0001\u001a\u0002092\u0007\u0010#\u001a\u00030Ì\u0001H\u0017¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\u001a\u0010Ï\u0001\u001a\u0002092\u0006\u0010#\u001a\u00020eH\u0017¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u001a\u0010Ñ\u0001\u001a\u0002092\u0006\u0010#\u001a\u00020\u0019H\u0017¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u001b\u0010Ó\u0001\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0005\bÓ\u0001\u0010%J\u001b\u0010Ô\u0001\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0005\bÔ\u0001\u0010%J\"\u0010Ö\u0001\u001a\u00020\u00142\u000e\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0089\u0001H\u0016¢\u0006\u0006\bÖ\u0001\u0010³\u0001J\u001f\u0010Ø\u0001\u001a\u00020\u00142\u000b\u0010#\u001a\u0007\u0012\u0002\b\u00030×\u0001H\u0017¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u0011\u0010Ú\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bÚ\u0001\u0010\u0016J)\u0010Ý\u0001\u001a\u00020\u00142\u0015\u0010Ü\u0001\u001a\u0010\u0012\u000b\b\u0001\u0012\u0007\u0012\u0002\b\u00030×\u00010Û\u0001H\u0017¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u0011\u0010ß\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bß\u0001\u0010\u0016J(\u0010á\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010±\u00012\r\u0010\u001a\u001a\t\u0012\u0004\u0012\u00028\u00000à\u0001H\u0017¢\u0006\u0006\bá\u0001\u0010â\u0001J\u0012\u0010ã\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0006\bã\u0001\u0010ä\u0001J%\u0010æ\u0001\u001a\u0002092\u0006\u0010p\u001a\u00020o2\t\u0010å\u0001\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0006\bæ\u0001\u0010ç\u0001J\u0011\u0010è\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bè\u0001\u0010\u0016J$\u0010ë\u0001\u001a\u0002092\u0007\u0010é\u0001\u001a\u0002092\u0007\u0010ê\u0001\u001a\u00020\u0019H\u0017¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u0011\u0010í\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bí\u0001\u0010\u0016J\u001a\u0010î\u0001\u001a\u00020\u00142\u0007\u0010Ä\u0001\u001a\u000209H\u0017¢\u0006\u0005\bî\u0001\u0010LJ\u001a\u0010ï\u0001\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0006\bï\u0001\u0010ð\u0001J\u0015\u0010ò\u0001\u001a\u0005\u0018\u00010ñ\u0001H\u0017¢\u0006\u0006\bò\u0001\u0010ó\u0001J1\u0010ô\u0001\u001a\u00020\u00142\u001d\u0010\u0081\u0001\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u00010\u007f0~H\u0017¢\u0006\u0006\bô\u0001\u0010\u0083\u0001J#\u0010õ\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010~2\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0006\bõ\u0001\u0010ö\u0001J\u0017\u0010÷\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010~¢\u0006\u0006\b÷\u0001\u0010\u008f\u0001JC\u0010ú\u0001\u001a\u00020\u00142\u0014\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u001d0\u0093\u00012\r\u0010x\u001a\t\u0012\u0004\u0012\u00020\u00140\u0089\u00012\n\u0010ù\u0001\u001a\u0005\u0018\u00010ø\u0001H\u0000¢\u0006\u0006\bú\u0001\u0010û\u0001J\"\u0010ü\u0001\u001a\u00020\u00142\u000e\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0089\u0001H\u0000¢\u0006\u0006\bü\u0001\u0010³\u0001J4\u0010ý\u0001\u001a\u0002092\u0014\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u001d0\u0093\u00012\n\u0010ù\u0001\u001a\u0005\u0018\u00010ø\u0001H\u0000¢\u0006\u0006\bý\u0001\u0010þ\u0001J&\u0010ÿ\u0001\u001a\u00020\u00142\u0014\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\u001d0\u0093\u0001¢\u0006\u0006\bÿ\u0001\u0010\u0080\u0002J\u0014\u0010\u0081\u0002\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0006\b\u0081\u0002\u0010Â\u0001J\u001b\u0010\u0082\u0002\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0005\b\u0082\u0002\u0010%J\u001b\u0010\u0084\u0002\u001a\u00020\u00142\u0007\u0010p\u001a\u00030\u0083\u0002H\u0016¢\u0006\u0006\b\u0084\u0002\u0010\u0085\u0002R\"\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0086\u0002\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010\u008a\u0002R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0002\u0010\u008c\u0002R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010\u008d\u0002R\u0018\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u008f\u0002R\u0018\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010\u008f\u0002R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010\u0090\u0002R\u001e\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bµ\u0001\u0010\u0091\u0002\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002R \u0010\u0096\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010C0\u0094\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010\u0095\u0002R\u001b\u0010\u0098\u0002\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010\u0097\u0002R\u0019\u0010\u0099\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010¬\u0001R\u0019\u0010\u009a\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010¬\u0001R\u0019\u0010\u009b\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010¬\u0001R\u0018\u0010\u009e\u0002\u001a\u00030\u009c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010\u009d\u0002R\u001c\u0010¢\u0002\u001a\u0005\u0018\u00010\u009f\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0002\u0010¡\u0002R\u001c\u0010¥\u0002\u001a\u0005\u0018\u00010£\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¤\u0002R\u0019\u0010§\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010¦\u0002R\u0019\u0010¨\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010¦\u0002R\u0019\u0010©\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010¦\u0002R\u001f\u0010\u0088\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00020ª\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010¬\u0002R\u0018\u0010\u00ad\u0002\u001a\u00030\u009c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010\u009d\u0002R\u0019\u0010¯\u0002\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010®\u0002R\"\u0010²\u0002\u001a\u000b\u0012\u0004\u0012\u00020)\u0018\u00010°\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010±\u0002R\u0019\u0010³\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010¦\u0002R\u0018\u0010µ\u0002\u001a\u00030\u009c\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0002\u0010\u009d\u0002R\u0019\u0010¶\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010¦\u0002R\u0019\u0010·\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0002\u0010¬\u0001R\u0019\u0010¸\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010¬\u0001R\u0019\u0010¹\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010¬\u0001R\u0019\u0010º\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010¦\u0002R\u0018\u0010¾\u0002\u001a\u00030»\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0002\u0010½\u0002R\u001e\u0010¿\u0002\u001a\t\u0012\u0004\u0012\u00020o0\u0094\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0095\u0002R)\u0010Â\u0002\u001a\u0002092\u0006\u0010#\u001a\u0002098\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\b©\u0001\u0010¦\u0002\u001a\u0006\bÀ\u0002\u0010Á\u0002R)\u0010Ä\u0002\u001a\u0002092\u0006\u0010#\u001a\u0002098\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\b¬\u0001\u0010¦\u0002\u001a\u0006\bÃ\u0002\u0010Á\u0002R)\u0010Ë\u0002\u001a\u00020j8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÅ\u0002\u0010Æ\u0002\u001a\u0006\bÇ\u0002\u0010È\u0002\"\u0006\bÉ\u0002\u0010Ê\u0002R)\u0010Ð\u0002\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b·\u0001\u0010\u008c\u0002\u001a\u0006\bÌ\u0002\u0010Í\u0002\"\u0006\bÎ\u0002\u0010Ï\u0002R\u001a\u0010Ó\u0002\u001a\u00030Ñ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010Ò\u0002R\u0019\u0010Ô\u0002\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010¦\u0002R\u001b\u0010Õ\u0002\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0002\u0010®\u0002R+\u0010Û\u0002\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÖ\u0002\u0010\u008f\u0002\u001a\u0006\b×\u0002\u0010Ø\u0002\"\u0006\bÙ\u0002\u0010Ú\u0002R\u0018\u0010Þ\u0002\u001a\u00030Ü\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ý\u0002R\u0019\u0010à\u0002\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010ß\u0002R\u001a\u0010ã\u0002\u001a\u00030á\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010â\u0002R\u001c\u0010å\u0002\u001a\u0005\u0018\u00010ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010ä\u0002R\"\u0010ê\u0002\u001a\u0005\u0018\u00010æ\u00028@X\u0080\u0004¢\u0006\u0010\n\u0006\b±\u0001\u0010ç\u0002\u001a\u0006\bè\u0002\u0010é\u0002R \u0010î\u0002\u001a\u00030ë\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bß\u0001\u0010ì\u0002\u001a\u0006\b¼\u0002\u0010í\u0002R/\u0010H\u001a\u0002092\u0006\u0010#\u001a\u0002098\u0016@RX\u0097\u000e¢\u0006\u0017\n\u0006\b¼\u0001\u0010¦\u0002\u0012\u0005\bï\u0002\u0010\u0016\u001a\u0006\b´\u0002\u0010Á\u0002R8\u0010ò\u0002\u001a\u00060ej\u0002`f2\n\u0010#\u001a\u00060ej\u0002`f8\u0016@RX\u0097\u000e¢\u0006\u0017\n\u0006\bª\u0001\u0010Å\u0002\u0012\u0005\bñ\u0002\u0010\u0016\u001a\u0006\b\u008b\u0002\u0010ð\u0002R\u001c\u0010õ\u0002\u001a\u0005\u0018\u00010ó\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010ô\u0002R\u001d\u0010ø\u0002\u001a\u0004\u0018\u00010\u001d*\u00020j8BX\u0082\u0004¢\u0006\b\u001a\u0006\bö\u0002\u0010÷\u0002R\u0017\u0010ú\u0002\u001a\u0002098@X\u0080\u0004¢\u0006\b\u001a\u0006\bù\u0002\u0010Á\u0002R\u001e\u0010ü\u0002\u001a\u0002098VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bû\u0002\u0010\u0016\u001a\u0006\b \u0002\u0010Á\u0002R\u001e\u0010þ\u0002\u001a\u0002098VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bý\u0002\u0010\u0016\u001a\u0006\b\u0086\u0002\u0010Á\u0002R\u0018\u0010\u0080\u0003\u001a\u00030ó\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÖ\u0002\u0010ÿ\u0002R\u0018\u0010\u0083\u0003\u001a\u00030\u0081\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008e\u0002\u0010\u0082\u0003R\u0019\u0010\u0086\u0003\u001a\u0004\u0018\u00010o8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0084\u0003\u0010\u0085\u0003R\u001a\u0010\u0088\u0003\u001a\u0005\u0018\u00010\u0083\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÅ\u0002\u0010\u0087\u0003¨\u0006\u0089\u0003"}, d2 = {"Ln1/s;", "Ln1/m;", "Ln1/d;", "applier", "Ln1/y;", "parentContext", "Ln1/a4;", "slotTable", "", "Ln1/q3;", "abandonSet", "Lo1/a;", "changes", "lateChanges", "Ln1/k0;", "observerHolder", "Ln1/b0;", "composition", "<init>", "(Ln1/d;Ln1/y;Ln1/a4;Ljava/util/Set;Lo1/a;Lo1/a;Ln1/k0;Ln1/b0;)V", "", "F1", "()V", "A0", "d0", "", "key", "B1", "(I)V", "", "dataKey", "C1", "(ILjava/lang/Object;)V", "y0", "v1", "value", "M1", "(Ljava/lang/Object;)V", "Ln1/b;", "n1", "()Ln1/b;", "Ln1/p2;", "p0", "()Ln1/p2;", "group", "q0", "(I)Ln1/p2;", "parentScope", "currentProviders", "L1", "(Ln1/p2;Ln1/p2;)Ln1/p2;", "providers", "l1", "(Ln1/p2;)V", "B0", "o0", "H0", "", "isNode", "data", "D1", "(ZLjava/lang/Object;)V", "objectKey", "Ln1/e1;", "kind", "A1", "(ILjava/lang/Object;ILjava/lang/Object;)V", "Ln1/o2;", "newPending", "C0", "(ZLn1/o2;)V", "expectedNodeCount", "inserting", "E0", "(IZ)V", "x0", "(Z)V", "i1", "index", "U0", "(I)I", "newCount", "K1", "(II)V", "groupLocation", "recomposeGroup", "recomposeIndex", "b1", "(IIII)I", "e1", "O1", "count", "J1", "l0", "oldGroup", "newGroup", "commonRoot", "m1", "(III)V", "nearestCommonRoot", "w0", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "recomposeKey", "n0", "(IIJ)J", "Ln1/z3;", "P0", "(Ln1/z3;I)I", "w1", "i0", "Ln1/a3;", "scope", "D0", "(Ln1/a3;)V", "Lkotlin/Function1;", "Ln1/x;", "F0", "(Ln1/a3;)Lkotlin/jvm/functions/Function1;", "Ln1/u1;", "content", "locals", "parameter", "force", "V0", "(Ln1/u1;Ln1/p2;Ljava/lang/Object;Z)V", "", "Lkotlin/Pair;", "Ln1/x1;", "references", "Q0", "(Ljava/util/List;)V", "R", "Ln1/p0;", "from", "to", "invalidations", "Lkotlin/Function0;", "block", "g1", "(Ln1/p0;Ln1/p0;Ljava/lang/Integer;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "La2/c;", "r0", "()Ljava/util/List;", "dataOffset", "x1", "(ILjava/lang/Integer;)Ljava/util/List;", "Lp1/g;", "invalidationsRequested", "u0", "(Landroidx/collection/t0;Lkotlin/jvm/functions/Function2;)V", "a1", "(Ln1/z3;I)Ljava/lang/Object;", "P1", "Q1", "anchor", "k1", "(Ln1/b;)V", "j1", "groupBeingRemoved", "p1", "o1", "G0", "k0", "L", "X", "s", "q", "Q", "H", "W", "j0", "I", "t0", "s0", "D", "k", "T", "factory", "(Lkotlin/jvm/functions/Function0;)V", "g", "i", "m", "K", "S", "v", "E1", "z0", "V", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "Y0", "()Ljava/lang/Object;", "Z0", "changed", "(Ljava/lang/Object;)Z", "P", "", "y", "(C)Z", "t", "(Z)Z", "", "u", "(F)Z", "x", "(J)Z", "w", "(I)Z", "N1", "H1", "effect", "j", "Ln1/x2;", "o", "(Ln1/x2;)V", "h", "", "values", "E", "([Ln1/x2;)V", "U", "Ln1/d0;", "l", "(Ln1/d0;)Ljava/lang/Object;", "r", "()Ln1/y;", "instance", "G1", "(Ln1/a3;Ljava/lang/Object;)Z", "u1", "parametersChanged", "flags", "e", "(ZI)Z", "n", "a", "A", "(I)Ln1/m;", "Ln1/w3;", "C", "()Ln1/w3;", "T0", "z1", "(Ljava/lang/Object;)Ljava/util/List;", "c1", "Ln1/x3;", "shouldPause", "m0", "(Landroidx/collection/t0;Lkotlin/jvm/functions/Function2;Ln1/x3;)V", "d1", "f1", "(Landroidx/collection/t0;Ln1/x3;)Z", "I1", "(Landroidx/collection/t0;)V", "N", "G", "Ln1/y2;", "M", "(Ln1/y2;)V", "b", "Ln1/d;", "B", "()Ln1/d;", "Ln1/y;", "d", "Ln1/a4;", "Ljava/util/Set;", "f", "Lo1/a;", "Ln1/k0;", "Ln1/b0;", "J0", "()Ln1/b0;", "Ln1/u4;", "Ljava/util/ArrayList;", "pendingStack", "Ln1/o2;", "pending", "nodeIndex", "groupNodeCount", "rGroupIndex", "Ln1/g1;", "Ln1/g1;", "parentStateStack", "", "p", "[I", "nodeCountOverrides", "Landroidx/collection/h0;", "Landroidx/collection/h0;", "nodeCountVirtualOverrides", "Z", "forceRecomposeScopes", "forciblyRecompose", "nodeExpected", "", "Ln1/i1;", "Ljava/util/List;", "entersStack", "Ln1/p2;", "rootProvider", "Landroidx/collection/j0;", "Landroidx/collection/j0;", "providerUpdates", "providersInvalid", "z", "providersInvalidStack", "reusing", "reusingGroup", "childrenComposing", "compositionToken", "sourceMarkersEnabled", "n1/s$c", "F", "Ln1/s$c;", "derivedStateObserver", "invalidateStack", "X0", "()Z", "isComposing", "isDisposed$runtime", "isDisposed", "J", "Ln1/z3;", "O0", "()Ln1/z3;", "setReader$runtime", "(Ln1/z3;)V", "reader", "getInsertTable$runtime", "()Ln1/a4;", "setInsertTable$runtime", "(Ln1/a4;)V", "insertTable", "Ln1/d4;", "Ln1/d4;", "writer", "writerHasAProvider", "providerCache", "O", "L0", "()Lo1/a;", "setDeferredChanges$runtime", "(Lo1/a;)V", "deferredChanges", "Lo1/b;", "Lo1/b;", "changeListWriter", "Ln1/b;", "insertAnchor", "Lo1/c;", "Lo1/c;", "insertFixups", "Ln1/x3;", "shouldPauseCallback", "La2/h;", "La2/h;", "M0", "()La2/h;", "errorContext", "Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "applyCoroutineContext", "getInserting$annotations", "()J", "getCompositeKeyHashCode$annotations", "compositeKeyHashCode", "La2/e;", "La2/e;", "_compositionData", "N0", "(Ln1/z3;)Ljava/lang/Object;", "node", "I0", "areChildrenComposing", "getDefaultsInvalid$annotations", "defaultsInvalid", "getSkipping$annotations", "skipping", "()La2/e;", "compositionData", "Ln1/i0;", "()Ln1/i0;", "currentCompositionLocalMap", "K0", "()Ln1/a3;", "currentRecomposeScope", "()Ln1/y2;", "recomposeScope", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n+ 4 CompositeKeyHashCode.jvm.kt\nandroidx/compose/runtime/CompositeKeyHashCode_jvmKt\n+ 5 BitwiseOperators.kt\nandroidx/compose/runtime/BitwiseOperatorsKt\n+ 6 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 9 CompositionLocalMap.kt\nandroidx/compose/runtime/CompositionLocalMapKt\n+ 10 Composer.kt\nandroidx/compose/runtime/GroupKind\n+ 11 IntIntMap.kt\nandroidx/collection/IntIntMap\n+ 12 ComposerChangeListWriter.kt\nandroidx/compose/runtime/changelist/ComposerChangeListWriter\n+ 13 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 14 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 15 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 16 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 17 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 18 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 19 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,5012:1\n4286#1,11:5021\n4297#1:5034\n4289#1,9:5035\n4286#1,11:5068\n4297#1:5081\n4289#1,9:5082\n4305#1,11:5093\n4316#1:5106\n4308#1,9:5107\n4305#1,11:5116\n4316#1:5129\n4308#1,9:5130\n4286#1,11:5149\n4297#1:5162\n4289#1,9:5163\n4305#1,11:5172\n4316#1:5185\n4308#1,9:5186\n3631#1,8:5221\n3640#1,3:5244\n4295#1,2:5353\n4297#1:5357\n4295#1,2:5358\n4297#1:5362\n4295#1,2:5363\n4297#1:5367\n4295#1,2:5368\n4297#1:5372\n4314#1,2:5375\n4316#1:5379\n4314#1,2:5380\n4316#1:5384\n4314#1,2:5385\n4316#1:5389\n4314#1,2:5390\n4316#1:5394\n3631#1,8:5404\n3640#1,3:5420\n1#2:5013\n159#3,7:5014\n159#3,7:5211\n159#3,3:5218\n163#3,3:5247\n159#3,7:5259\n159#3,7:5266\n159#3,3:5335\n163#3,3:5346\n33#4:5032\n30#4:5044\n33#4:5079\n36#4:5104\n36#4:5127\n30#4:5140\n44#4:5141\n39#4:5143\n39#4:5145\n39#4:5147\n33#4:5160\n36#4:5183\n30#4:5203\n33#4:5355\n33#4:5360\n33#4:5365\n33#4:5370\n33#4:5373\n36#4:5377\n36#4:5382\n36#4:5387\n36#4:5392\n36#4:5395\n35#5:5033\n35#5:5080\n27#5:5105\n27#5:5128\n35#5:5142\n35#5:5144\n35#5:5146\n35#5:5148\n35#5:5161\n27#5:5184\n35#5:5356\n35#5:5361\n35#5:5366\n35#5:5371\n35#5:5374\n27#5:5378\n27#5:5383\n27#5:5388\n27#5:5393\n27#5:5396\n45#6,5:5045\n45#6,3:5314\n49#6:5326\n4788#7,4:5050\n4788#7,4:5054\n4809#7:5063\n4788#7,4:5064\n4788#7,4:5195\n4788#7,4:5199\n4788#7,4:5273\n4788#7,4:5277\n4788#7,4:5281\n4788#7,4:5310\n4788#7,4:5327\n4788#7,4:5331\n4788#7,4:5349\n4636#7,9:5426\n34#8,4:5058\n80#9:5062\n4718#10:5091\n4721#10:5092\n430#11:5139\n173#12,4:5204\n173#12,4:5229\n183#12,8:5233\n178#12,3:5241\n178#12,3:5251\n173#12,8:5338\n173#12,4:5400\n183#12,8:5412\n178#12,3:5423\n34#13,3:5208\n38#13:5250\n34#13,5:5254\n357#14,4:5285\n329#14,6:5289\n339#14,3:5296\n342#14,9:5300\n361#14:5309\n1399#15:5295\n1270#15:5299\n390#16,6:5317\n396#16,2:5324\n44#17:5323\n53#18:5397\n53#18:5398\n53#18:5399\n1863#19,2:5435\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl\n*L\n1551#1:5021,11\n1551#1:5034\n1551#1:5035,9\n2529#1:5068,11\n2529#1:5081\n2529#1:5082,9\n2672#1:5093,11\n2672#1:5106\n2672#1:5107,9\n2680#1:5116,11\n2680#1:5129\n2680#1:5130,9\n3229#1:5149,11\n3229#1:5162\n3229#1:5163,9\n3233#1:5172,11\n3233#1:5185\n3233#1:5186,9\n3593#1:5221,8\n3593#1:5244,3\n4288#1:5353,2\n4288#1:5357\n4289#1:5358,2\n4289#1:5362\n4290#1:5363,2\n4290#1:5367\n4291#1:5368,2\n4291#1:5372\n4307#1:5375,2\n4307#1:5379\n4308#1:5380,2\n4308#1:5384\n4309#1:5385,2\n4309#1:5389\n4310#1:5390,2\n4310#1:5394\n3542#1:5404,8\n3542#1:5420,3\n1486#1:5014,7\n3536#1:5211,7\n3592#1:5218,3\n3592#1:5247,3\n3720#1:5259,7\n3728#1:5266,7\n4080#1:5335,3\n4080#1:5346,3\n1551#1:5032\n1745#1:5044\n2529#1:5079\n2672#1:5104\n2680#1:5127\n3146#1:5140\n3151#1:5141\n3157#1:5143\n3164#1:5145\n3165#1:5147\n3229#1:5160\n3233#1:5183\n3442#1:5203\n4288#1:5355\n4289#1:5360\n4290#1:5365\n4291#1:5370\n4296#1:5373\n4307#1:5377\n4308#1:5382\n4309#1:5387\n4310#1:5392\n4315#1:5395\n1551#1:5033\n2529#1:5080\n2672#1:5105\n2680#1:5128\n3151#1:5142\n3157#1:5144\n3164#1:5146\n3165#1:5148\n3229#1:5161\n3233#1:5184\n4288#1:5356\n4289#1:5361\n4290#1:5366\n4291#1:5371\n4296#1:5374\n4307#1:5378\n4308#1:5383\n4309#1:5388\n4310#1:5393\n4315#1:5396\n1810#1:5045,5\n3821#1:5314,3\n3821#1:5326\n1881#1:5050,4\n1892#1:5054,4\n2501#1:5063\n2501#1:5064,4\n3277#1:5195,4\n3296#1:5199,4\n3744#1:5273,4\n3754#1:5277,4\n3771#1:5281,4\n3819#1:5310,4\n3881#1:5327,4\n3888#1:5331,4\n4092#1:5349,4\n3929#1:5426,9\n1937#1:5058,4\n2322#1:5062\n2535#1:5091\n2560#1:5092\n3051#1:5139\n3513#1:5204,4\n3598#1:5229,4\n3599#1:5233,8\n3598#1:5241,3\n3513#1:5251,3\n4082#1:5338,8\n3541#1:5400,4\n3543#1:5412,8\n3541#1:5423,3\n3515#1:5208,3\n3515#1:5250\n3658#1:5254,5\n3803#1:5285,4\n3803#1:5289,6\n3803#1:5296,3\n3803#1:5300,9\n3803#1:5309\n3803#1:5295\n3803#1:5299\n3840#1:5317,6\n3840#1:5324,2\n3840#1:5323\n4320#1:5397\n4322#1:5398\n4324#1:5399\n4011#1:5435,2\n*E\n"})
public final class s implements m {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean reusing;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private int childrenComposing;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private int compositionToken;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean sourceMarkersEnabled;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private final c derivedStateObserver;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private final ArrayList invalidateStack;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean isComposing;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private boolean isDisposed;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    private SlotReader reader;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    private a4 insertTable;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private SlotWriter writer;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private boolean writerHasAProvider;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @Nullable
    private p2 providerCache;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @Nullable
    private o1.a deferredChanges;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    @NotNull
    private final o1.b changeListWriter;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @NotNull
    private p008n1.b insertAnchor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    @NotNull
    private o1.c insertFixups;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @Nullable
    private x3 shouldPauseCallback;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    @Nullable
    private final h errorContext;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    @NotNull
    private final CoroutineContext applyCoroutineContext;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private boolean inserting;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private long compositeKeyHashCode;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @Nullable
    private e _compositionData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.d<?> applier;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y parentContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a4 slotTable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Set<q3> abandonSet;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private o1.a changes;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private o1.a lateChanges;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k0 observerHolder;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b0 composition;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private o2 pending;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int nodeIndex;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int groupNodeCount;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int rGroupIndex;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private int[] nodeCountOverrides;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private h0 nodeCountVirtualOverrides;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean forceRecomposeScopes;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean forciblyRecompose;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private boolean nodeExpected;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j0<p2> providerUpdates;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean providersInvalid;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ArrayList pendingStack = u4.c(null, 1, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g1 parentStateStack = new g1();

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<i1> invalidations = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g1 entersStack = new g1();

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private p2 rootProvider = a0.a();

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g1 providersInvalidStack = new g1();

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int reusingGroup = -1;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Ln1/s$a;", "Ln1/u3;", "Ln1/s$b;", "Ln1/s;", "ref", "<init>", "(Ln1/s$b;)V", "", "d", "()V", "e", "f", "a", "Ln1/s$b;", "()Ln1/s$b;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements u3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final b ref;

        public a(@NotNull b bVar) {
            this.ref = bVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getRef() {
            return this.ref;
        }

        @Override // p008n1.q3
        public void d() {
        }

        @Override // p008n1.q3
        public void e() {
            this.ref.y();
        }

        @Override // p008n1.q3
        public void f() {
            this.ref.y();
        }
    }

    @Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B-\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001cH\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00180\"2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001cH\u0010¢\u0006\u0004\b#\u0010$J3\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180\"2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180\"H\u0010¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b(\u0010\u0017J\u000f\u0010*\u001a\u00020)H\u0010¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020)¢\u0006\u0004\b,\u0010-J\u001d\u00101\u001a\u00020\f2\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0010¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0010¢\u0006\u0004\b3\u0010\u000eJ\u000f\u00104\u001a\u00020\fH\u0010¢\u0006\u0004\b4\u0010\u000eJ\u0017\u00107\u001a\u00020\f2\u0006\u00106\u001a\u000205H\u0010¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\f2\u0006\u00106\u001a\u000205H\u0010¢\u0006\u0004\b9\u00108J\u0019\u0010;\u001a\u0004\u0018\u00010:2\u0006\u00106\u001a\u000205H\u0010¢\u0006\u0004\b;\u0010<J+\u0010@\u001a\u00020\f2\u0006\u00106\u001a\u0002052\u0006\u0010=\u001a\u00020:2\n\u0010?\u001a\u0006\u0012\u0002\b\u00030>H\u0010¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\bB\u0010\u0017R\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001e\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010\u0006\u001a\u00020\u00058\u0010X\u0090\u0004¢\u0006\f\n\u0004\b#\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\u0007\u001a\u00020\u00058\u0010X\u0090\u0004¢\u0006\f\n\u0004\b9\u0010F\u001a\u0004\bI\u0010HR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b4\u0010J\u001a\u0004\bK\u0010LR0\u0010R\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u00102R\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020S0.8\u0006¢\u0006\f\n\u0004\bG\u0010N\u001a\u0004\bT\u0010PR+\u0010Z\u001a\u00020)2\u0006\u0010V\u001a\u00020)8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010W\u001a\u0004\bX\u0010+\"\u0004\bY\u0010-R\u0014\u0010[\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bM\u0010HR\u0014\u0010_\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010\u0015\u001a\u00020`8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b¨\u0006c"}, d2 = {"Ln1/s$b;", "Ln1/y;", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "compositeKeyHashCode", "", "collectingParameterInformation", "collectingSourceInformation", "Ln1/k0;", "observerHolder", "<init>", "(Ln1/s;JZZLn1/k0;)V", "", "y", "()V", "Ln1/m;", "composer", "s", "(Ln1/m;)V", "w", "Ln1/p0;", "composition", "x", "(Ln1/p0;)V", "Ln1/a3;", "scope", "t", "(Ln1/a3;)V", "Lkotlin/Function0;", "content", "a", "(Ln1/p0;Lkotlin/jvm/functions/Function2;)V", "Ln1/x3;", "shouldPause", "Landroidx/collection/h1;", "b", "(Ln1/p0;Ln1/x3;Lkotlin/jvm/functions/Function2;)Landroidx/collection/h1;", "invalidScopes", "q", "(Ln1/p0;Ln1/x3;Landroidx/collection/h1;)Landroidx/collection/h1;", "n", "Ln1/p2;", "j", "()Ln1/p2;", "C", "(Ln1/p2;)V", "", "La2/e;", "table", "r", "(Ljava/util/Set;)V", "v", "d", "Ln1/x1;", "reference", "m", "(Ln1/x1;)V", "c", "Ln1/w1;", "p", "(Ln1/x1;)Ln1/w1;", "data", "Ln1/d;", "applier", "o", "(Ln1/x1;Ln1/w1;Ln1/d;)V", "u", "J", "h", "()J", "Z", "f", "()Z", "g", "Ln1/k0;", "l", "()Ln1/k0;", "e", "Ljava/util/Set;", "getInspectionTables", "()Ljava/util/Set;", "setInspectionTables", "inspectionTables", "Ln1/s;", "z", "composers", "<set-?>", "Ln1/b2;", "A", "B", "compositionLocalScope", "collectingCallByInformation", "Lkotlin/coroutines/CoroutineContext;", "k", "()Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", "Ln1/x;", "i", "()Ln1/x;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl$CompositionContextImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,5012:1\n1863#2,2:5013\n85#3:5015\n117#3,2:5016\n1#4:5018\n*S KotlinDebug\n*F\n+ 1 Composer.kt\nandroidx/compose/runtime/ComposerImpl$CompositionContextImpl\n*L\n4159#1:5013,2\n4226#1:5015\n4226#1:5016,2\n*E\n"})
    public final class b extends y {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final long compositeKeyHashCode;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean collectingParameterInformation;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean collectingSourceInformation;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private final k0 observerHolder;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private Set<Set<e>> inspectionTables;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final Set<s> composers = new LinkedHashSet();

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final b2 compositionLocalScope = j4.h(a0.a(), j4.n());

        public b(long j6, boolean z5, @Nullable boolean z6, k0 k0Var) {
            this.compositeKeyHashCode = j6;
            this.collectingParameterInformation = z5;
            this.collectingSourceInformation = z6;
            this.observerHolder = k0Var;
        }

        private final p2 A() {
            return (p2) this.compositionLocalScope.getValue();
        }

        private final void B(p2 p2Var) {
            this.compositionLocalScope.setValue(p2Var);
        }

        public final void C(@NotNull p2 scope) {
            B(scope);
        }

        @Override // p008n1.y
        public void a(@NotNull p0 composition, @NotNull Function2<? super m, ? super Integer, Unit> content) {
            s.this.parentContext.a(composition, content);
        }

        @Override // p008n1.y
        @NotNull
        public h1<a3> b(@NotNull p0 composition, @NotNull x3 shouldPause, @NotNull Function2<? super m, ? super Integer, Unit> content) {
            return s.this.parentContext.b(composition, shouldPause, content);
        }

        @Override // p008n1.y
        public void c(@NotNull x1 reference) {
            s.this.parentContext.c(reference);
        }

        @Override // p008n1.y
        public void d() {
            s.this.childrenComposing--;
        }

        @Override // p008n1.y
        public boolean e() {
            return s.this.parentContext.e();
        }

        @Override // p008n1.y
        /* JADX INFO: renamed from: f, reason: from getter */
        public boolean getCollectingParameterInformation() {
            return this.collectingParameterInformation;
        }

        @Override // p008n1.y
        /* JADX INFO: renamed from: g, reason: from getter */
        public boolean getCollectingSourceInformation() {
            return this.collectingSourceInformation;
        }

        @Override // p008n1.y
        /* JADX INFO: renamed from: h, reason: from getter */
        public long getCompositeKeyHashCode() {
            return this.compositeKeyHashCode;
        }

        @Override // p008n1.y
        @NotNull
        public x i() {
            return s.this.getComposition();
        }

        @Override // p008n1.y
        @NotNull
        public p2 j() {
            return A();
        }

        @Override // p008n1.y
        @NotNull
        /* JADX INFO: renamed from: k */
        public CoroutineContext getEffectCoroutineContext() {
            return s.this.parentContext.getEffectCoroutineContext();
        }

        @Override // p008n1.y
        @Nullable
        /* JADX INFO: renamed from: l, reason: from getter */
        public k0 getObserverHolder() {
            return this.observerHolder;
        }

        @Override // p008n1.y
        public void m(@NotNull x1 reference) {
            s.this.parentContext.m(reference);
        }

        @Override // p008n1.y
        public void n(@NotNull p0 composition) {
            s.this.parentContext.n(s.this.getComposition());
            s.this.parentContext.n(composition);
        }

        @Override // p008n1.y
        public void o(@NotNull x1 reference, @NotNull w1 data, @NotNull p008n1.d<?> applier) {
            s.this.parentContext.o(reference, data, applier);
        }

        @Override // p008n1.y
        @Nullable
        public w1 p(@NotNull x1 reference) {
            return s.this.parentContext.p(reference);
        }

        @Override // p008n1.y
        @NotNull
        public h1<a3> q(@NotNull p0 composition, @NotNull x3 shouldPause, @NotNull h1<a3> invalidScopes) {
            return s.this.parentContext.q(composition, shouldPause, invalidScopes);
        }

        @Override // p008n1.y
        public void r(@NotNull Set<e> table) {
            Set hashSet = this.inspectionTables;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.inspectionTables = hashSet;
            }
            hashSet.add(table);
        }

        @Override // p008n1.y
        public void s(@NotNull m composer) {
            Intrinsics.checkNotNull(composer, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
            super.s((s) composer);
            this.composers.add(composer);
        }

        @Override // p008n1.y
        public void t(@NotNull a3 scope) {
            s.this.parentContext.t(scope);
        }

        @Override // p008n1.y
        public void u(@NotNull p0 composition) {
            s.this.parentContext.u(composition);
        }

        @Override // p008n1.y
        public void v() {
            s.this.childrenComposing++;
        }

        @Override // p008n1.y
        public void w(@NotNull m composer) {
            Set<Set<e>> set = this.inspectionTables;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    Set set2 = (Set) it.next();
                    Intrinsics.checkNotNull(composer, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                    set2.remove(((s) composer).slotTable);
                }
            }
            TypeIntrinsics.asMutableCollection(this.composers).remove(composer);
        }

        @Override // p008n1.y
        public void x(@NotNull p0 composition) {
            s.this.parentContext.x(composition);
        }

        public final void y() {
            if (this.composers.isEmpty()) {
                return;
            }
            Set<Set<e>> set = this.inspectionTables;
            if (set != null) {
                for (s sVar : this.composers) {
                    Iterator<Set<e>> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().remove(sVar.slotTable);
                    }
                }
            }
            this.composers.clear();
        }

        @NotNull
        public final Set<s> z() {
            return this.composers;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"n1/s$c", "Ln1/t0;", "Ln1/s0;", "derivedState", "", "b", "(Ln1/s0;)V", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements t0 {
        c() {
        }

        @Override // p008n1.t0
        public void a(s0<?> derivedState) {
            s.this.childrenComposing--;
        }

        @Override // p008n1.t0
        public void b(s0<?> derivedState) {
            s.this.childrenComposing++;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u1<Object> f19801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f19802b;

        d(u1<Object> u1Var, Object obj) {
            this.f19801a = u1Var;
            this.f19802b = obj;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(316014703, i6, -1, "androidx.compose.runtime.ComposerImpl.invokeMovableContentLambda.<anonymous> (Composer.kt:3477)");
            }
            this.f19801a.a().invoke(this.f19802b, mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public s(@NotNull p008n1.d<?> dVar, @NotNull y yVar, @NotNull a4 a4Var, @NotNull Set<q3> set, @NotNull o1.a aVar, @NotNull o1.a aVar2, @NotNull k0 k0Var, @NotNull b0 b0Var) {
        this.applier = dVar;
        this.parentContext = yVar;
        this.slotTable = a4Var;
        this.abandonSet = set;
        this.changes = aVar;
        this.lateChanges = aVar2;
        this.observerHolder = k0Var;
        this.composition = b0Var;
        this.sourceMarkersEnabled = yVar.getCollectingSourceInformation() || yVar.e();
        this.derivedStateObserver = new c();
        this.invalidateStack = u4.c(null, 1, null);
        SlotReader z3VarY = a4Var.y();
        z3VarY.d();
        this.reader = z3VarY;
        a4 a4Var2 = new a4();
        if (yVar.getCollectingSourceInformation()) {
            a4Var2.j();
        }
        if (yVar.e()) {
            a4Var2.i();
        }
        this.insertTable = a4Var2;
        SlotWriter slotWriterZ = a4Var2.z();
        slotWriterZ.J(true);
        this.writer = slotWriterZ;
        this.changeListWriter = new o1.b(this, this.changes);
        SlotReader z3VarY2 = this.insertTable.y();
        try {
            p008n1.b bVarA = z3VarY2.a(0);
            z3VarY2.d();
            this.insertAnchor = bVarA;
            this.insertFixups = new o1.c();
            this.errorContext = new h(this);
            CoroutineContext coroutineContextK = yVar.getEffectCoroutineContext();
            EmptyCoroutineContext emptyCoroutineContextM0 = M0();
            this.applyCoroutineContext = coroutineContextK.plus(emptyCoroutineContextM0 == null ? EmptyCoroutineContext.INSTANCE : emptyCoroutineContextM0);
        } catch (Throwable th) {
            z3VarY2.d();
            throw th;
        }
    }

    private final void A0() {
        y0();
        this.parentContext.d();
        y0();
        this.changeListWriter.l();
        G0();
        this.reader.d();
        this.forciblyRecompose = false;
        this.providersInvalid = w.r(this.providersInvalidStack.g());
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
    private final void A1(int key, Object objectKey, int kind, Object data) {
        long jRotateLeft;
        e1.Companion companion;
        boolean z5;
        o2 o2Var;
        boolean z6;
        o2 o2Var2;
        int currentGroup;
        o2 o2Var3;
        Q1();
        int i6 = this.rGroupIndex;
        if (objectKey == null) {
            if (data == null || key != 207 || Intrinsics.areEqual(data, m.INSTANCE.a())) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) key), 3) ^ ((long) i6);
            } else {
                this.compositeKeyHashCode = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) data.hashCode()), 3) ^ ((long) i6);
            }
            if (objectKey == null) {
                this.rGroupIndex++;
            }
            companion = e1.INSTANCE;
            if (kind != companion.a()) {
                z5 = true;
            } else {
                z5 = false;
            }
            o2Var = null;
            if (getInserting()) {
                this.reader.c();
                currentGroup = this.writer.getCurrentGroup();
                if (z5) {
                    this.writer.l1(key, m.INSTANCE.a());
                } else if (data != null) {
                    SlotWriter slotWriter = this.writer;
                    if (objectKey == null) {
                        objectKey = m.INSTANCE.a();
                    }
                    slotWriter.h1(key, objectKey, data);
                } else {
                    SlotWriter slotWriter2 = this.writer;
                    if (objectKey == null) {
                        objectKey = m.INSTANCE.a();
                    }
                    slotWriter2.j1(key, objectKey);
                }
                o2Var3 = this.pending;
                if (o2Var3 != null) {
                    l1 l1Var = new l1(key, -1, U0(currentGroup), -1, 0);
                    o2Var3.i(l1Var, this.nodeIndex - o2Var3.getStartIndex());
                    o2Var3.h(l1Var);
                }
                C0(z5, null);
                return;
            }
            if (kind != companion.b() && this.reusing) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.pending == null) {
                int iN = this.reader.n();
                if (z6 && iN == key && Intrinsics.areEqual(objectKey, this.reader.o())) {
                    D1(z5, data);
                } else {
                    this.pending = new o2(this.reader.h(), this.nodeIndex);
                }
            }
            o2Var2 = this.pending;
            if (o2Var2 != null) {
                l1 l1VarD = o2Var2.d(key, objectKey);
                if (!z6 || l1VarD == null) {
                    this.reader.c();
                    this.inserting = true;
                    this.providerCache = null;
                    B0();
                    this.writer.F();
                    int currentGroup2 = this.writer.getCurrentGroup();
                    if (z5) {
                        this.writer.l1(key, m.INSTANCE.a());
                    } else if (data != null) {
                        SlotWriter slotWriter3 = this.writer;
                        if (objectKey == null) {
                            objectKey = m.INSTANCE.a();
                        }
                        slotWriter3.h1(key, objectKey, data);
                    } else {
                        SlotWriter slotWriter4 = this.writer;
                        if (objectKey == null) {
                            objectKey = m.INSTANCE.a();
                        }
                        slotWriter4.j1(key, objectKey);
                    }
                    this.insertAnchor = this.writer.B(currentGroup2);
                    l1 l1Var2 = new l1(key, -1, U0(currentGroup2), -1, 0);
                    o2Var2.i(l1Var2, this.nodeIndex - o2Var2.getStartIndex());
                    o2Var2.h(l1Var2);
                    o2Var = new o2(new ArrayList(), z5 ? 0 : this.nodeIndex);
                } else {
                    o2Var2.h(l1VarD);
                    int location = l1VarD.getLocation();
                    this.nodeIndex = o2Var2.g(l1VarD) + o2Var2.getStartIndex();
                    int iM = o2Var2.m(l1VarD);
                    int iA = iM - o2Var2.getGroupIndex();
                    o2Var2.k(iM, o2Var2.getGroupIndex());
                    this.changeListWriter.z(location);
                    this.reader.R(location);
                    if (iA > 0) {
                        this.changeListWriter.w(iA);
                    }
                    D1(z5, data);
                }
            }
            C0(z5, o2Var);
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) (objectKey instanceof Enum ? ((Enum) objectKey).ordinal() : objectKey.hashCode())), 3) ^ ((long) 0);
        this.compositeKeyHashCode = jRotateLeft;
        if (objectKey == null) {
            this.rGroupIndex++;
        }
        companion = e1.INSTANCE;
        if (kind != companion.a()) {
            z5 = true;
        } else {
            z5 = false;
        }
        o2Var = null;
        if (getInserting()) {
            this.reader.c();
            currentGroup = this.writer.getCurrentGroup();
            if (z5) {
                this.writer.l1(key, m.INSTANCE.a());
            } else if (data != null) {
                SlotWriter slotWriter5 = this.writer;
                if (objectKey == null) {
                    objectKey = m.INSTANCE.a();
                }
                slotWriter5.h1(key, objectKey, data);
            } else {
                SlotWriter slotWriter6 = this.writer;
                if (objectKey == null) {
                    objectKey = m.INSTANCE.a();
                }
                slotWriter6.j1(key, objectKey);
            }
            o2Var3 = this.pending;
            if (o2Var3 != null) {
                l1 l1Var3 = new l1(key, -1, U0(currentGroup), -1, 0);
                o2Var3.i(l1Var3, this.nodeIndex - o2Var3.getStartIndex());
                o2Var3.h(l1Var3);
            }
            C0(z5, null);
            return;
        }
        if (kind != companion.b()) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (this.pending == null) {
            int iN2 = this.reader.n();
            if (z6) {
                this.pending = new o2(this.reader.h(), this.nodeIndex);
            } else {
                this.pending = new o2(this.reader.h(), this.nodeIndex);
            }
        }
        o2Var2 = this.pending;
        if (o2Var2 != null) {
            l1 l1VarD2 = o2Var2.d(key, objectKey);
            if (z6) {
                this.reader.c();
                this.inserting = true;
                this.providerCache = null;
                B0();
                this.writer.F();
                int currentGroup3 = this.writer.getCurrentGroup();
                if (z5) {
                    this.writer.l1(key, m.INSTANCE.a());
                } else if (data != null) {
                    SlotWriter slotWriter7 = this.writer;
                    if (objectKey == null) {
                        objectKey = m.INSTANCE.a();
                    }
                    slotWriter7.h1(key, objectKey, data);
                } else {
                    SlotWriter slotWriter8 = this.writer;
                    if (objectKey == null) {
                        objectKey = m.INSTANCE.a();
                    }
                    slotWriter8.j1(key, objectKey);
                }
                this.insertAnchor = this.writer.B(currentGroup3);
                l1 l1Var4 = new l1(key, -1, U0(currentGroup3), -1, 0);
                o2Var2.i(l1Var4, this.nodeIndex - o2Var2.getStartIndex());
                o2Var2.h(l1Var4);
                o2Var = new o2(new ArrayList(), z5 ? 0 : this.nodeIndex);
            } else {
                this.reader.c();
                this.inserting = true;
                this.providerCache = null;
                B0();
                this.writer.F();
                int currentGroup4 = this.writer.getCurrentGroup();
                if (z5) {
                    this.writer.l1(key, m.INSTANCE.a());
                } else if (data != null) {
                    SlotWriter slotWriter9 = this.writer;
                    if (objectKey == null) {
                        objectKey = m.INSTANCE.a();
                    }
                    slotWriter9.h1(key, objectKey, data);
                } else {
                    SlotWriter slotWriter10 = this.writer;
                    if (objectKey == null) {
                        objectKey = m.INSTANCE.a();
                    }
                    slotWriter10.j1(key, objectKey);
                }
                this.insertAnchor = this.writer.B(currentGroup4);
                l1 l1Var5 = new l1(key, -1, U0(currentGroup4), -1, 0);
                o2Var2.i(l1Var5, this.nodeIndex - o2Var2.getStartIndex());
                o2Var2.h(l1Var5);
                o2Var = new o2(new ArrayList(), z5 ? 0 : this.nodeIndex);
            }
        }
        C0(z5, o2Var);
    }

    private final void B0() {
        if (this.writer.getClosed()) {
            SlotWriter slotWriterZ = this.insertTable.z();
            this.writer = slotWriterZ;
            slotWriterZ.Z0();
            this.writerHasAProvider = false;
            this.providerCache = null;
        }
    }

    private final void B1(int key) {
        A1(key, null, e1.INSTANCE.a(), null);
    }

    private final void C0(boolean isNode, o2 newPending) {
        u4.j(this.pendingStack, this.pending);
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

    private final void C1(int key, Object dataKey) {
        A1(key, dataKey, e1.INSTANCE.a(), null);
    }

    private final void D0(a3 scope) {
        scope.P(this.compositionToken);
        this.observerHolder.a();
    }

    private final void D1(boolean isNode, Object data) {
        if (isNode) {
            this.reader.X();
            return;
        }
        if (data != null && this.reader.l() != data) {
            this.changeListWriter.c0(data);
        }
        this.reader.W();
    }

    private final void E0(int expectedNodeCount, boolean inserting) {
        o2 o2Var = (o2) u4.i(this.pendingStack);
        if (o2Var != null && !inserting) {
            o2Var.l(o2Var.getGroupIndex() + 1);
        }
        this.pending = o2Var;
        this.nodeIndex = this.parentStateStack.g() + expectedNodeCount;
        this.rGroupIndex = this.parentStateStack.g();
        this.groupNodeCount = this.parentStateStack.g() + expectedNodeCount;
    }

    private final Function1<x, Unit> F0(a3 scope) {
        this.observerHolder.a();
        return scope.f(this.compositionToken);
    }

    private final void F1() {
        this.rGroupIndex = 0;
        this.reader = this.slotTable.y();
        B1(100);
        this.parentContext.v();
        p2 p2VarJ = this.parentContext.j();
        this.providersInvalidStack.h(w.s(this.providersInvalid));
        this.providersInvalid = changed(p2VarJ);
        this.providerCache = null;
        if (!this.forceRecomposeScopes) {
            this.forceRecomposeScopes = this.parentContext.getCollectingParameterInformation();
        }
        if (!this.sourceMarkersEnabled) {
            this.sourceMarkersEnabled = this.parentContext.getCollectingSourceInformation();
        }
        if (this.sourceMarkersEnabled) {
            d0<f> d0VarC = j.c();
            Intrinsics.checkNotNull(d0VarC, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
            p2VarJ = p2VarJ.f(d0VarC, new StaticValueHolder(M0()));
        }
        this.rootProvider = p2VarJ;
        Set<e> set = (Set) j0.b(p2VarJ, p.c());
        if (set != null) {
            set.add(O());
            this.parentContext.r(set);
        }
        B1(Long.hashCode(this.parentContext.getCompositeKeyHashCode()));
    }

    private final void G0() {
        this.changeListWriter.o();
        if (!u4.e(this.pendingStack)) {
            w.v("Start/end imbalance");
        }
        k0();
    }

    private final void H0() {
        a4 a4Var = new a4();
        if (this.sourceMarkersEnabled) {
            a4Var.j();
        }
        if (this.parentContext.e()) {
            a4Var.i();
        }
        this.insertTable = a4Var;
        SlotWriter slotWriterZ = a4Var.z();
        slotWriterZ.J(true);
        this.writer = slotWriterZ;
    }

    private final void J1(int group, int count) {
        if (O1(group) != count) {
            if (group < 0) {
                h0 h0Var = this.nodeCountVirtualOverrides;
                if (h0Var == null) {
                    h0Var = new h0(0, 1, null);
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

    private final void K1(int group, int newCount) {
        int iO1 = O1(group);
        if (iO1 != newCount) {
            int i6 = newCount - iO1;
            int iD = u4.d(this.pendingStack) - 1;
            while (group != -1) {
                int iO2 = O1(group) + i6;
                J1(group, iO2);
                for (int i7 = iD; -1 < i7; i7--) {
                    o2 o2Var = (o2) u4.h(this.pendingStack, i7);
                    if (o2Var != null && o2Var.n(group, iO2)) {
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

    private final p2 L1(p2 parentScope, p2 currentProviders) {
        p2.a aVarBuilder = parentScope.builder();
        aVarBuilder.putAll(currentProviders);
        p2 p2VarBuild = aVarBuilder.build();
        C1(204, w.K());
        M1(p2VarBuild);
        M1(currentProviders);
        y0();
        return p2VarBuild;
    }

    private final void M1(Object value) {
        Y0();
        N1(value);
    }

    private final Object N0(SlotReader z3Var) {
        return z3Var.M(z3Var.getParent());
    }

    private final int O1(int group) {
        int i6;
        if (group >= 0) {
            int[] iArr = this.nodeCountOverrides;
            return (iArr == null || (i6 = iArr[group]) < 0) ? this.reader.O(group) : i6;
        }
        h0 h0Var = this.nodeCountVirtualOverrides;
        if (h0Var == null || !h0Var.a(group)) {
            return 0;
        }
        return h0Var.c(group);
    }

    private final int P0(SlotReader z3Var, int i6) {
        Object objA;
        if (!z3Var.H(i6)) {
            int iD = z3Var.D(i6);
            return (iD != 207 || (objA = z3Var.A(i6)) == null || Intrinsics.areEqual(objA, m.INSTANCE.a())) ? iD : objA.hashCode();
        }
        Object objE = z3Var.E(i6);
        if (objE == null) {
            return 0;
        }
        if (objE instanceof Enum) {
            return ((Enum) objE).ordinal();
        }
        if (objE instanceof u1) {
            return 126665345;
        }
        return objE.hashCode();
    }

    private final void P1() {
        if (!this.nodeExpected) {
            w.v("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.nodeExpected = false;
    }

    private final void Q0(List<Pair<x1, x1>> references) throws Throwable {
        o1.b bVar;
        o1.a aVar;
        a4 slotTable;
        p008n1.b anchor;
        SlotReader z3Var;
        o1.b bVar2;
        o1.a aVar2;
        a4 a4VarF;
        List<Pair<x1, x1>> list = references;
        o1.b bVar3 = this.changeListWriter;
        o1.a aVar3 = this.lateChanges;
        o1.a aVarP = bVar3.getChangeList();
        try {
            bVar3.V(aVar3);
            this.changeListWriter.T();
            int size = list.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size) {
                try {
                    Pair<x1, x1> pair = list.get(i7);
                    final x1 x1Var = (x1) pair.component1();
                    x1 x1Var2 = (x1) pair.component2();
                    p008n1.b anchor2 = x1Var.getAnchor();
                    int iE = x1Var.getSlotTable().e(anchor2);
                    IntRef intRef = new IntRef(i6, 1, null);
                    this.changeListWriter.e(intRef, anchor2);
                    if (x1Var2 == null) {
                        if (Intrinsics.areEqual(x1Var.getSlotTable(), this.insertTable)) {
                            o0();
                        }
                        final SlotReader z3VarY = x1Var.getSlotTable().y();
                        try {
                            z3VarY.R(iE);
                            this.changeListWriter.A(iE);
                            final o1.a aVar4 = new o1.a();
                            h1(this, null, null, null, null, new Function0() { // from class: n1.n
                                public final Object invoke() {
                                    return s.R0(this.f19713a, aVar4, z3VarY, x1Var);
                                }
                            }, 15, null);
                            this.changeListWriter.t(aVar4, intRef);
                            Unit unit = Unit.INSTANCE;
                            z3VarY.d();
                        } catch (Throwable th) {
                            z3VarY.d();
                            throw th;
                        }
                    } else {
                        w1 w1VarP = this.parentContext.p(x1Var2);
                        if (w1VarP == null || (slotTable = w1VarP.getSlotTable()) == null) {
                            slotTable = x1Var2.getSlotTable();
                        }
                        if (w1VarP == null || (a4VarF = w1VarP.getSlotTable()) == null || (anchor = a4VarF.d(0)) == null) {
                            anchor = x1Var2.getAnchor();
                        }
                        List<? extends Object> listT = w.t(slotTable, anchor);
                        if (!listT.isEmpty()) {
                            this.changeListWriter.b(listT, intRef);
                            if (Intrinsics.areEqual(x1Var.getSlotTable(), this.slotTable)) {
                                int iE2 = this.slotTable.e(anchor2);
                                J1(iE2, O1(iE2) + listT.size());
                            }
                        }
                        this.changeListWriter.c(w1VarP, this.parentContext, x1Var2, x1Var);
                        SlotReader z3VarY2 = slotTable.y();
                        try {
                            SlotReader z3Var2 = this.reader;
                            int[] iArr = this.nodeCountOverrides;
                            j0<p2> j0Var = this.providerUpdates;
                            this.nodeCountOverrides = null;
                            this.providerUpdates = null;
                            try {
                                this.reader = z3VarY2;
                                int iE3 = slotTable.e(anchor);
                                z3VarY2.R(iE3);
                                this.changeListWriter.A(iE3);
                                o1.a aVar5 = new o1.a();
                                o1.b bVar4 = this.changeListWriter;
                                o1.a aVarP2 = bVar4.getChangeList();
                                try {
                                    bVar4.V(aVar5);
                                    z3Var = z3VarY2;
                                    try {
                                        o1.b bVar5 = this.changeListWriter;
                                        boolean zQ = bVar5.getImplicitRootStart();
                                        try {
                                            bVar5.W(false);
                                            x1Var2.j();
                                            try {
                                                j0Var = j0Var;
                                                bVar2 = bVar4;
                                                aVar2 = aVarP2;
                                                try {
                                                    g1(x1Var2.getComposition(), x1Var.getComposition(), Integer.valueOf(z3Var.getCurrent()), x1Var2.d(), new Function0() { // from class: n1.o
                                                        public final Object invoke() {
                                                            return s.S0(this.f19724a, x1Var);
                                                        }
                                                    });
                                                    try {
                                                        bVar5.W(zQ);
                                                        try {
                                                            bVar2.V(aVar2);
                                                            this.changeListWriter.t(aVar5, intRef);
                                                            Unit unit2 = Unit.INSTANCE;
                                                            try {
                                                                this.reader = z3Var2;
                                                                this.nodeCountOverrides = iArr;
                                                                this.providerUpdates = j0Var;
                                                                z3Var.d();
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                z3Var.d();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            this.reader = z3Var2;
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
                                    z3Var = z3VarY2;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                j0Var = j0Var;
                                z3Var = z3VarY2;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            z3Var = z3VarY2;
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
            o1.b bVar6 = bVar3;
            o1.a aVar6 = aVarP;
            this.changeListWriter.h();
            this.changeListWriter.A(0);
            bVar6.V(aVar6);
        } catch (Throwable th14) {
            th = th14;
            bVar = bVar3;
            aVar = aVarP;
        }
    }

    private final void Q1() {
        if (this.nodeExpected) {
            w.v("A call to createNode(), emitNode() or useNode() expected");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R0(s sVar, o1.a aVar, SlotReader z3Var, x1 x1Var) {
        o1.b bVar = sVar.changeListWriter;
        o1.a aVarP = bVar.getChangeList();
        try {
            bVar.V(aVar);
            SlotReader z3Var2 = sVar.reader;
            int[] iArr = sVar.nodeCountOverrides;
            j0<p2> j0Var = sVar.providerUpdates;
            sVar.nodeCountOverrides = null;
            sVar.providerUpdates = null;
            try {
                sVar.reader = z3Var;
                o1.b bVar2 = sVar.changeListWriter;
                boolean zQ = bVar2.getImplicitRootStart();
                try {
                    bVar2.W(false);
                    sVar.V0(x1Var.c(), x1Var.getLocals(), x1Var.getParameter(), true);
                    bVar2.W(zQ);
                    Unit unit = Unit.INSTANCE;
                    sVar.reader = z3Var2;
                    sVar.nodeCountOverrides = iArr;
                    sVar.providerUpdates = j0Var;
                    bVar.V(aVarP);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    bVar2.W(zQ);
                    throw th;
                }
            } catch (Throwable th2) {
                sVar.reader = z3Var2;
                sVar.nodeCountOverrides = iArr;
                sVar.providerUpdates = j0Var;
                throw th2;
            }
        } catch (Throwable th3) {
            bVar.V(aVarP);
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S0(s sVar, x1 x1Var) {
        sVar.V0(x1Var.c(), x1Var.getLocals(), x1Var.getParameter(), true);
        return Unit.INSTANCE;
    }

    private final int U0(int index) {
        return (-2) - index;
    }

    private final void V0(u1<Object> content, p2 locals, Object parameter, boolean force) {
        R(126665345, content);
        M1(parameter);
        long compositeKeyHashCode = getCompositeKeyHashCode();
        try {
            this.compositeKeyHashCode = 126665345;
            boolean z5 = false;
            if (getInserting()) {
                SlotWriter.v0(this.writer, 0, 1, null);
            }
            if (!getInserting() && !Intrinsics.areEqual(this.reader.l(), locals)) {
                z5 = true;
            }
            if (z5) {
                l1(locals);
            }
            A1(202, w.F(), e1.INSTANCE.a(), locals);
            this.providerCache = null;
            if (!getInserting() || force) {
                boolean z6 = this.providersInvalid;
                this.providersInvalid = z5;
                w.a(this, v.c(316014703, true, new d(content, parameter)));
                this.providersInvalid = z6;
            } else {
                this.writerHasAProvider = true;
                SlotWriter slotWriter = this.writer;
                this.parentContext.m(new x1(content, parameter, getComposition(), this.insertTable, slotWriter.B(slotWriter.H0(slotWriter.getParent())), CollectionsKt.emptyList(), p0(), null));
            }
            y0();
            this.providerCache = null;
            this.compositeKeyHashCode = compositeKeyHashCode;
            W();
        } catch (Throwable th) {
            try {
                throw a2.d.b(th, new Function0() { // from class: n1.q
                    public final Object invoke() {
                        return s.W0(this.f19739a);
                    }
                });
            } catch (Throwable th2) {
                y0();
                this.providerCache = null;
                this.compositeKeyHashCode = compositeKeyHashCode;
                W();
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List W0(s sVar) {
        return sVar.r0();
    }

    private final Object a1(SlotReader z3Var, int i6) {
        return z3Var.M(i6);
    }

    private final int b1(int groupLocation, int group, int recomposeGroup, int recomposeIndex) {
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
        int iO1 = (O1(iQ) - this.reader.O(group)) + recomposeIndex;
        loop1: while (recomposeIndex < iO1 && iQ != groupLocation) {
            iQ++;
            while (iQ < groupLocation) {
                int iF = this.reader.F(iQ) + iQ;
                if (groupLocation >= iF) {
                    recomposeIndex += this.reader.K(iQ) ? 1 : O1(iQ);
                    iQ = iF;
                }
            }
            break loop1;
        }
        return recomposeIndex;
    }

    private final void d0() {
        k0();
        u4.a(this.pendingStack);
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
        H0();
    }

    private final int e1(int group) {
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
    private final <R> R g1(p0 from, p0 to, Integer index, List<? extends Pair<a3, ? extends Object>> invalidations, Function0<? extends R> block) {
        R r6;
        boolean z5 = this.isComposing;
        int i6 = this.nodeIndex;
        try {
            this.isComposing = true;
            this.nodeIndex = 0;
            int size = invalidations.size();
            for (int i7 = 0; i7 < size; i7++) {
                Pair<a3, ? extends Object> pair = invalidations.get(i7);
                a3 a3Var = (a3) pair.component1();
                Object objComponent2 = pair.component2();
                if (objComponent2 != null) {
                    G1(a3Var, objComponent2);
                } else {
                    G1(a3Var, null);
                }
            }
            if (from == null) {
                r6 = (R) block.invoke();
            } else {
                r6 = (R) from.t(to, index != null ? index.intValue() : -1, block);
                if (r6 == null) {
                    r6 = (R) block.invoke();
                }
            }
            return r6;
        } finally {
            this.isComposing = z5;
            this.nodeIndex = i6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object h1(s sVar, p0 p0Var, p0 p0Var2, Integer num, List list, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            p0Var = null;
        }
        if ((i6 & 2) != 0) {
            p0Var2 = null;
        }
        if ((i6 & 4) != 0) {
            num = null;
        }
        if ((i6 & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        return sVar.g1(p0Var, p0Var2, num, list, function0);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    private final void i0() {
        a3 a3Var;
        boolean z5;
        if (getInserting()) {
            b0 composition = getComposition();
            Intrinsics.checkNotNull(composition, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            a3 a3Var2 = new a3(composition);
            u4.j(this.invalidateStack, a3Var2);
            N1(a3Var2);
            D0(a3Var2);
            return;
        }
        i1 i1VarV = w.V(this.invalidations, this.reader.getParent());
        Object objL = this.reader.L();
        if (Intrinsics.areEqual(objL, m.INSTANCE.a())) {
            b0 composition2 = getComposition();
            Intrinsics.checkNotNull(composition2, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            a3Var = new a3(composition2);
            N1(a3Var);
        } else {
            Intrinsics.checkNotNull(objL, "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl");
            a3Var = (a3) objL;
        }
        if (i1VarV != null) {
            z5 = true;
        } else {
            boolean zL = a3Var.l();
            if (zL) {
                a3Var.G(false);
            }
            if (zL) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        a3Var.I(z5);
        u4.j(this.invalidateStack, a3Var);
        D0(a3Var);
        if (a3Var.m()) {
            a3Var.H(false);
            a3Var.L(true);
            this.changeListWriter.Z(a3Var);
            if (this.reusing || !a3Var.r()) {
                return;
            }
            this.reusing = true;
            a3Var.K(true);
        }
    }

    private final void i1() {
        boolean z5 = this.isComposing;
        this.isComposing = true;
        int iU = this.reader.getParent();
        int iF = this.reader.F(iU) + iU;
        int i6 = this.nodeIndex;
        long compositeKeyHashCode = getCompositeKeyHashCode();
        int i7 = this.groupNodeCount;
        int i8 = this.rGroupIndex;
        i1 i1VarD = w.D(this.invalidations, this.reader.getCurrent(), iF);
        boolean z6 = false;
        int i9 = iU;
        while (i1VarD != null) {
            int iB = i1VarD.getLocation();
            a3 a3VarC = i1VarD.getScope();
            w.V(this.invalidations, iB);
            if (i1VarD.d()) {
                this.reader.R(iB);
                int iK = this.reader.getCurrent();
                m1(i9, iK, iU);
                this.nodeIndex = b1(iB, iK, iU, i6);
                this.rGroupIndex = e1(iK);
                this.compositeKeyHashCode = n0(this.reader.Q(iK), iU, compositeKeyHashCode);
                this.providerCache = null;
                a3VarC.e(this);
                this.providerCache = null;
                this.reader.S(iU);
                z6 = true;
                i9 = iK;
            } else {
                u4.j(this.invalidateStack, a3VarC);
                this.observerHolder.a();
                a3VarC.B();
                u4.i(this.invalidateStack);
            }
            i1VarD = w.D(this.invalidations, this.reader.getCurrent(), iF);
        }
        if (z6) {
            m1(i9, iU, iU);
            this.reader.U();
            int iO1 = O1(iU);
            this.nodeIndex = i6 + iO1;
            this.groupNodeCount = i7 + iO1;
            this.rGroupIndex = i8;
        } else {
            w1();
        }
        this.compositeKeyHashCode = compositeKeyHashCode;
        this.isComposing = z5;
    }

    private final void j1() {
        p1(this.reader.getCurrent());
        this.changeListWriter.R();
    }

    private final void k0() {
        this.pending = null;
        this.nodeIndex = 0;
        this.groupNodeCount = 0;
        this.compositeKeyHashCode = 0L;
        this.nodeExpected = false;
        this.changeListWriter.U();
        u4.a(this.invalidateStack);
        l0();
    }

    private final void k1(p008n1.b anchor) {
        if (this.insertFixups.e()) {
            this.changeListWriter.u(anchor, this.insertTable);
        } else {
            this.changeListWriter.v(anchor, this.insertTable, this.insertFixups);
            this.insertFixups = new o1.c();
        }
    }

    private final void l0() {
        this.nodeCountOverrides = null;
        this.nodeCountVirtualOverrides = null;
    }

    private final void l1(p2 providers) {
        j0<p2> j0Var = this.providerUpdates;
        if (j0Var == null) {
            j0Var = new j0<>(0, 1, null);
            this.providerUpdates = j0Var;
        }
        j0Var.r(this.reader.getCurrent(), providers);
    }

    private final void m1(int oldGroup, int newGroup, int commonRoot) {
        SlotReader z3Var = this.reader;
        int iR = w.R(z3Var, oldGroup, newGroup, commonRoot);
        while (oldGroup > 0 && oldGroup != iR) {
            if (z3Var.K(oldGroup)) {
                this.changeListWriter.B();
            }
            oldGroup = z3Var.Q(oldGroup);
        }
        w0(newGroup, iR);
    }

    private final long n0(int group, int recomposeGroup, long recomposeKey) {
        long jRotateLeft;
        long jRotateLeft2 = 0;
        int i6 = 3;
        int i7 = 0;
        while (group >= 0) {
            if (group == recomposeGroup) {
                jRotateLeft = Long.rotateLeft(recomposeKey, i7);
            } else {
                int iP0 = P0(this.reader, group);
                if (iP0 == 126665345) {
                    jRotateLeft = Long.rotateLeft(iP0, i7);
                } else {
                    jRotateLeft2 = (jRotateLeft2 ^ Long.rotateLeft(iP0, i6)) ^ Long.rotateLeft(this.reader.H(group) ? 0 : e1(group), i7);
                    i6 = (i6 + 6) % 64;
                    i7 = (i7 + 6) % 64;
                    group = this.reader.Q(group);
                }
            }
            return jRotateLeft ^ jRotateLeft2;
        }
        return jRotateLeft2;
    }

    private final p008n1.b n1() {
        int i6;
        int i7;
        if (getInserting()) {
            if (!w.O(this.writer)) {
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
        if (!w.N(this.reader)) {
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

    private final void o0() {
        if (!this.writer.getClosed()) {
            w.v("Check failed");
        }
        H0();
    }

    private final void o1() {
        if (this.slotTable.k()) {
            getComposition().Y();
            o1.a aVar = new o1.a();
            this.deferredChanges = aVar;
            SlotReader z3VarY = this.slotTable.y();
            try {
                this.reader = z3VarY;
                o1.b bVar = this.changeListWriter;
                o1.a aVarP = bVar.getChangeList();
                try {
                    bVar.V(aVar);
                    p1(0);
                    this.changeListWriter.N();
                    bVar.V(aVarP);
                    Unit unit = Unit.INSTANCE;
                    z3VarY.d();
                } catch (Throwable th) {
                    bVar.V(aVarP);
                    throw th;
                }
            } catch (Throwable th2) {
                z3VarY.d();
                throw th2;
            }
        }
    }

    private final p2 p0() {
        p2 p2Var = this.providerCache;
        return p2Var != null ? p2Var : q0(this.reader.getParent());
    }

    private final void p1(int groupBeingRemoved) {
        boolean zK = this.reader.K(groupBeingRemoved);
        if (zK) {
            this.changeListWriter.i();
            this.changeListWriter.x(this.reader.M(groupBeingRemoved));
        }
        t1(this, groupBeingRemoved, groupBeingRemoved, zK, 0);
        this.changeListWriter.i();
        if (zK) {
            this.changeListWriter.B();
        }
    }

    private final p2 q0(int group) {
        p2 p2VarB;
        if (getInserting() && this.writerHasAProvider) {
            int parent = this.writer.getParent();
            while (parent > 0) {
                if (this.writer.i0(parent) == 202 && Intrinsics.areEqual(this.writer.j0(parent), w.F())) {
                    Object objG0 = this.writer.g0(parent);
                    Intrinsics.checkNotNull(objG0, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    p2 p2Var = (p2) objG0;
                    this.providerCache = p2Var;
                    return p2Var;
                }
                parent = this.writer.H0(parent);
            }
        }
        if (this.reader.getGroupsSize() > 0) {
            while (group > 0) {
                if (this.reader.D(group) == 202 && Intrinsics.areEqual(this.reader.E(group), w.F())) {
                    j0<p2> j0Var = this.providerUpdates;
                    if (j0Var == null || (p2VarB = j0Var.b(group)) == null) {
                        Object objA = this.reader.A(group);
                        Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        p2VarB = (p2) objA;
                    }
                    this.providerCache = p2VarB;
                    return p2VarB;
                }
                group = this.reader.Q(group);
            }
        }
        p2 p2Var2 = this.rootProvider;
        this.providerCache = p2Var2;
        return p2Var2;
    }

    private static final x1 q1(s sVar, int i6, List<x1> list) {
        Object objE = sVar.reader.E(i6);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        u1 u1Var = (u1) objE;
        Object objC = sVar.reader.C(i6, 0);
        p008n1.b bVarA = sVar.reader.a(i6);
        int iF = sVar.reader.F(i6) + i6;
        ArrayList arrayList = new ArrayList();
        List<i1> list2 = sVar.invalidations;
        for (int iB = w.B(list2, i6); iB < list2.size(); iB++) {
            i1 i1Var = list2.get(iB);
            if (i1Var.getLocation() >= iF) {
                break;
            }
            arrayList.add(TuplesKt.to(i1Var.getScope(), i1Var.getInstances()));
        }
        return new x1(u1Var, objC, sVar.getComposition(), sVar.slotTable, bVarA, arrayList, sVar.q0(i6), list);
    }

    private final List<ComposeStackTraceFrame> r0() {
        if (!this.sourceMarkersEnabled) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(a2.b.c(this.writer, null, 0, null, 7, null));
        arrayList.addAll(a2.b.a(this.reader));
        arrayList.addAll(c1());
        return arrayList;
    }

    private static final x1 r1(s sVar, int i6) {
        int iD = sVar.reader.D(i6);
        Object objE = sVar.reader.E(i6);
        ArrayList arrayList = null;
        if (iD != 126665345 || !(objE instanceof u1)) {
            return null;
        }
        if (sVar.reader.e(i6)) {
            ArrayList arrayList2 = new ArrayList();
            s1(sVar, arrayList2, i6);
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return q1(sVar, i6, arrayList);
    }

    private static final void s1(s sVar, List<x1> list, int i6) {
        int iF = sVar.reader.F(i6) + i6;
        int iF2 = i6 + 1;
        while (iF2 < iF) {
            if (sVar.reader.G(iF2)) {
                x1 x1VarR1 = r1(sVar, iF2);
                if (x1VarR1 != null) {
                    list.add(x1VarR1);
                }
            } else if (sVar.reader.e(iF2)) {
                s1(sVar, list, iF2);
            }
            iF2 += sVar.reader.F(iF2);
        }
    }

    private static final int t1(s sVar, int i6, int i7, boolean z5, int i8) {
        SlotReader z3Var = sVar.reader;
        if (!z3Var.G(i7)) {
            if (!z3Var.e(i7)) {
                if (z3Var.K(i7)) {
                    return 1;
                }
                return z3Var.O(i7);
            }
            int iF = z3Var.F(i7) + i7;
            int iT1 = 0;
            for (int iF2 = i7 + 1; iF2 < iF; iF2 += z3Var.F(iF2)) {
                boolean zK = z3Var.K(iF2);
                if (zK) {
                    sVar.changeListWriter.i();
                    sVar.changeListWriter.x(z3Var.M(iF2));
                }
                iT1 += t1(sVar, i6, iF2, zK || z5, zK ? 0 : i8 + iT1);
                if (zK) {
                    sVar.changeListWriter.i();
                    sVar.changeListWriter.B();
                }
            }
            if (z3Var.K(i7)) {
                return 1;
            }
            return iT1;
        }
        int iD = z3Var.D(i7);
        Object objE = z3Var.E(i7);
        if (iD == 126665345 && (objE instanceof u1)) {
            x1 x1VarR1 = r1(sVar, i7);
            if (x1VarR1 != null) {
                sVar.parentContext.c(x1VarR1);
                sVar.changeListWriter.M();
                sVar.changeListWriter.O(sVar.getComposition(), sVar.parentContext, x1VarR1);
            }
            if (!z5 || i7 == i6) {
                return z3Var.O(i7);
            }
            sVar.changeListWriter.j(i8, i7);
            return 0;
        }
        if (iD != 206 || !Intrinsics.areEqual(objE, w.L())) {
            if (z3Var.K(i7)) {
                return 1;
            }
            return z3Var.O(i7);
        }
        Object objC = z3Var.C(i7, 0);
        a aVar = objC instanceof a ? (a) objC : null;
        if (aVar != null) {
            for (s sVar2 : aVar.getRef().z()) {
                sVar2.o1();
                sVar.parentContext.u(sVar2.getComposition());
            }
        }
        return z3Var.O(i7);
    }

    private final void u0(t0<Object, Object> invalidationsRequested, Function2<? super m, ? super Integer, Unit> content) {
        if (this.isComposing) {
            w.v("Reentrant composition is not supported");
        }
        this.observerHolder.a();
        k0 k0Var = k0.f22439a;
        Object objA = k0Var.a("Compose:recompose");
        try {
            this.compositionToken = Long.hashCode(androidx.compose.runtime.snapshots.j.M().getSnapshotId());
            this.providerUpdates = null;
            I1(invalidationsRequested);
            this.nodeIndex = 0;
            this.isComposing = true;
            try {
                F1();
                Object objY0 = Y0();
                if (objY0 != content && content != null) {
                    N1(content);
                }
                c cVar = this.derivedStateObserver;
                p1.c<t0> cVarC = j4.c();
                try {
                    cVarC.d(cVar);
                    if (content != null) {
                        C1(200, w.G());
                        w.a(this, content);
                        y0();
                    } else if ((!this.forciblyRecompose && !this.providersInvalid) || objY0 == null || Intrinsics.areEqual(objY0, m.INSTANCE.a())) {
                        u1();
                    } else {
                        C1(200, w.G());
                        w.a(this, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(objY0, 2));
                        y0();
                    }
                    cVarC.u(cVarC.getSize() - 1);
                    A0();
                    this.isComposing = false;
                    this.invalidations.clear();
                    o0();
                    Unit unit = Unit.INSTANCE;
                    k0Var.b(objA);
                } catch (Throwable th) {
                    cVarC.u(cVarC.getSize() - 1);
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw a2.d.b(th2, new Function0() { // from class: n1.p
                        public final Object invoke() {
                            return s.v0(this.f19738a);
                        }
                    });
                } catch (Throwable th3) {
                    this.isComposing = false;
                    this.invalidations.clear();
                    d0();
                    o0();
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            k0.f22439a.b(objA);
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List v0(s sVar) {
        return sVar.r0();
    }

    private final void v1() {
        this.groupNodeCount += this.reader.T();
    }

    private final void w0(int group, int nearestCommonRoot) {
        if (group <= 0 || group == nearestCommonRoot) {
            return;
        }
        w0(this.reader.Q(group), nearestCommonRoot);
        if (this.reader.K(group)) {
            this.changeListWriter.x(a1(this.reader, group));
        }
    }

    private final void w1() {
        this.groupNodeCount = this.reader.v();
        this.reader.U();
    }

    private final void x0(boolean isNode) {
        long jRotateRight;
        long j6;
        int iW;
        List<l1> list;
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
            } else if (objG0 == null || iI0 != 207 || Intrinsics.areEqual(objG0, m.INSTANCE.a())) {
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
            } else if (objA == null || iD != 207 || Intrinsics.areEqual(objA, m.INSTANCE.a())) {
                jRotateRight = Long.rotateRight(getCompositeKeyHashCode() ^ ((long) iE), 3);
                j6 = iD;
            } else {
                this.compositeKeyHashCode = Long.rotateRight(((long) objA.hashCode()) ^ Long.rotateRight(getCompositeKeyHashCode() ^ ((long) iE), 3), 3);
            }
            this.compositeKeyHashCode = Long.rotateRight(jRotateRight ^ j6, 3);
        }
        int i6 = this.groupNodeCount;
        o2 o2Var = this.pending;
        if (o2Var != null && o2Var.b().size() > 0) {
            List<l1> listB = o2Var.b();
            List<l1> listF = o2Var.f();
            Set setE = y1.b.e(listF);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size = listF.size();
            int size2 = listB.size();
            int i7 = 0;
            int i8 = 0;
            int iO = 0;
            while (i7 < size2) {
                l1 l1Var = listB.get(i7);
                if (setE.contains(l1Var)) {
                    list = listB;
                    if (!linkedHashSet.contains(l1Var)) {
                        if (i8 < size) {
                            l1 l1Var2 = listF.get(i8);
                            if (l1Var2 != l1Var) {
                                int iG = o2Var.g(l1Var2);
                                linkedHashSet.add(l1Var2);
                                if (iG != iO) {
                                    int iO2 = o2Var.o(l1Var2);
                                    this.changeListWriter.y(o2Var.getStartIndex() + iG, iO + o2Var.getStartIndex(), iO2);
                                    o2Var.j(iG, iO, iO2);
                                }
                            } else {
                                i7++;
                            }
                            i8++;
                            iO += o2Var.o(l1Var2);
                            listB = list;
                            listF = listF;
                        }
                    }
                    listB = list;
                } else {
                    this.changeListWriter.S(o2Var.g(l1Var) + o2Var.getStartIndex(), l1Var.getNodes());
                    o2Var.n(l1Var.getLocation(), 0);
                    this.changeListWriter.z(l1Var.getLocation());
                    this.reader.R(l1Var.getLocation());
                    j1();
                    this.reader.T();
                    list = listB;
                    w.W(this.invalidations, l1Var.getLocation(), l1Var.getLocation() + this.reader.F(l1Var.getLocation()));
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
            j1();
            this.changeListWriter.S(i9, this.reader.T());
            w.W(this.invalidations, iK, this.reader.getCurrent());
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
                int iU0 = U0(parent2);
                this.writer.S();
                this.writer.J(true);
                k1(this.insertAnchor);
                this.inserting = false;
                if (!this.slotTable.isEmpty()) {
                    J1(iU0, 0);
                    K1(iU0, i6);
                }
            }
        } else {
            if (isNode) {
                this.changeListWriter.B();
            }
            this.changeListWriter.g();
            int iU2 = this.reader.getParent();
            if (i6 != O1(iU2)) {
                K1(iU2, i6);
            }
            if (isNode) {
                i6 = 1;
            }
            this.reader.g();
            this.changeListWriter.i();
        }
        E0(i6, inserting);
    }

    private final List<ComposeStackTraceFrame> x1(int group, Integer dataOffset) {
        if (!this.sourceMarkersEnabled) {
            return CollectionsKt.emptyList();
        }
        SlotReader z3VarY = this.slotTable.y();
        try {
            return a2.b.g(z3VarY, group, dataOffset);
        } finally {
            z3VarY.d();
        }
    }

    private final void y0() {
        x0(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y1(Object obj, Object obj2) {
        if (obj2 == obj) {
            return true;
        }
        r3 r3Var = obj2 instanceof r3 ? (r3) obj2 : null;
        return (r3Var != null ? r3Var.getWrapped() : null) == obj;
    }

    @Override // p008n1.m
    @NotNull
    public m A(int key) {
        s(key);
        i0();
        return this;
    }

    @Override // p008n1.m
    @NotNull
    public p008n1.d<?> B() {
        return this.applier;
    }

    @Override // p008n1.m
    @Nullable
    public w3 C() {
        p008n1.b bVarA;
        a3 a3Var = null;
        a3 a3Var2 = u4.f(this.invalidateStack) ? (a3) u4.i(this.invalidateStack) : null;
        if (a3Var2 != null) {
            a3Var2.I(false);
            Function1<x, Unit> function1F0 = F0(a3Var2);
            if (function1F0 != null) {
                this.changeListWriter.f(function1F0, getComposition());
            }
            if (a3Var2.q()) {
                a3Var2.L(false);
                this.changeListWriter.k(a3Var2);
                a3Var2.M(false);
                if (a3Var2.p()) {
                    a3Var2.K(false);
                    this.reusing = false;
                }
            }
        }
        if (a3Var2 != null && !a3Var2.s() && (a3Var2.t() || this.forceRecomposeScopes)) {
            if (a3Var2.getAnchor() == null) {
                if (getInserting()) {
                    SlotWriter slotWriter = this.writer;
                    bVarA = slotWriter.B(slotWriter.getParent());
                } else {
                    SlotReader z3Var = this.reader;
                    bVarA = z3Var.a(z3Var.getParent());
                }
                a3Var2.D(bVarA);
            }
            a3Var2.F(false);
            a3Var = a3Var2;
        }
        x0(false);
        return a3Var;
    }

    @Override // p008n1.m
    public void D() {
        A1(125, null, e1.INSTANCE.b(), null);
        this.nodeExpected = true;
    }

    @Override // p008n1.m
    public void E(@NotNull x2<?>[] values) {
        p2 p2VarL1;
        p2 p2VarP0 = p0();
        C1(201, w.J());
        boolean z5 = true;
        boolean z6 = false;
        if (getInserting()) {
            p2VarL1 = L1(p2VarP0, j0.d(values, p2VarP0, null, 4, null));
            this.writerHasAProvider = true;
        } else {
            Object objB = this.reader.B(0);
            Intrinsics.checkNotNull(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            p2 p2Var = (p2) objB;
            Object objB2 = this.reader.B(1);
            Intrinsics.checkNotNull(objB2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            p2 p2Var2 = (p2) objB2;
            p2 p2VarC = j0.c(values, p2VarP0, p2Var2);
            if (b() && !this.reusing && Intrinsics.areEqual(p2Var2, p2VarC)) {
                v1();
                p2VarL1 = p2Var;
            } else {
                p2VarL1 = L1(p2VarP0, p2VarC);
                if (!this.reusing && Intrinsics.areEqual(p2VarL1, p2Var)) {
                    z5 = false;
                }
                z6 = z5;
            }
        }
        if (z6 && !getInserting()) {
            l1(p2VarL1);
        }
        this.providersInvalidStack.h(w.s(this.providersInvalid));
        this.providersInvalid = z6;
        this.providerCache = p2VarL1;
        A1(202, w.F(), e1.INSTANCE.a(), p2VarL1);
    }

    public final void E1() {
        this.reusingGroup = 100;
        this.reusing = true;
    }

    @Override // p008n1.m
    @NotNull
    /* JADX INFO: renamed from: F, reason: from getter */
    public CoroutineContext getApplyCoroutineContext() {
        return this.applyCoroutineContext;
    }

    @Override // p008n1.m
    public void G(@Nullable Object value) {
        H1(value);
    }

    public final boolean G1(@NotNull a3 scope, @Nullable Object instance) {
        p008n1.b anchor = scope.getAnchor();
        if (anchor == null) {
            return false;
        }
        int iD = anchor.d(this.reader.getTable());
        if (!this.isComposing || iD < this.reader.getCurrent()) {
            return false;
        }
        w.M(this.invalidations, iD, scope, instance);
        return true;
    }

    @Override // p008n1.m
    public void H() {
        y0();
        a3 a3VarK0 = K0();
        if (a3VarK0 == null || !a3VarK0.t()) {
            return;
        }
        a3VarK0.E(true);
    }

    @PublishedApi
    public final void H1(@Nullable Object value) {
        boolean z5 = value instanceof q3;
        Object obj = value;
        if (z5) {
            r3 r3Var = new r3((q3) value, n1());
            if (getInserting()) {
                this.changeListWriter.P(r3Var);
            }
            this.abandonSet.add(value);
            obj = r3Var;
        }
        N1(obj);
    }

    @Override // p008n1.m
    public void I() {
        this.forceRecomposeScopes = true;
        this.sourceMarkersEnabled = true;
        this.slotTable.j();
        this.insertTable.j();
        this.writer.x1();
    }

    public final boolean I0() {
        return this.childrenComposing > 0;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x009f A[LOOP:1: B:17:0x004b->B:32:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2 A[EDGE_INSN: B:40:0x00a2->B:33:0x00a2 BREAK  A[LOOP:1: B:17:0x004b->B:32:0x009f], SYNTHETIC] */
    public final void I1(@NotNull t0<Object, Object> invalidationsRequested) {
        for (int lastIndex = CollectionsKt.getLastIndex(this.invalidations); -1 < lastIndex; lastIndex--) {
            i1 i1Var = this.invalidations.get(lastIndex);
            p008n1.b anchor = i1Var.getScope().getAnchor();
            if (anchor == null || !anchor.b()) {
                this.invalidations.remove(lastIndex);
            } else if (i1Var.getLocation() != anchor.getLocation()) {
                i1Var.f(anchor.getLocation());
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
                            a3 a3Var = (a3) obj;
                            p008n1.b anchor2 = a3Var.getAnchor();
                            if (anchor2 != null) {
                                int location = anchor2.getLocation();
                                List<i1> list = this.invalidations;
                                if (obj2 == v3.f19828a) {
                                    obj2 = null;
                                }
                                list.add(new i1(a3Var, location, obj2));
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
        CollectionsKt.sortWith(this.invalidations, w.f19836h);
    }

    @Override // p008n1.m
    @Nullable
    public y2 J() {
        return K0();
    }

    @NotNull
    /* JADX INFO: renamed from: J0, reason: from getter */
    public b0 getComposition() {
        return this.composition;
    }

    @Override // p008n1.m
    public void K() {
        if (this.reusing && this.reader.getParent() == this.reusingGroup) {
            this.reusingGroup = -1;
            this.reusing = false;
        }
        x0(false);
    }

    @Nullable
    public final a3 K0() {
        ArrayList arrayList = this.invalidateStack;
        if (this.childrenComposing == 0 && u4.f(arrayList)) {
            return (a3) u4.g(arrayList);
        }
        return null;
    }

    @Override // p008n1.m
    public void L(int key) {
        A1(key, null, e1.INSTANCE.a(), null);
    }

    @Nullable
    /* JADX INFO: renamed from: L0, reason: from getter */
    public final o1.a getDeferredChanges() {
        return this.deferredChanges;
    }

    @Override // p008n1.m
    public void M(@NotNull y2 scope) {
        a3 a3Var = scope instanceof a3 ? (a3) scope : null;
        if (a3Var != null) {
            a3Var.O(true);
        }
    }

    @Nullable
    public final h M0() {
        if (this.sourceMarkersEnabled) {
            return this.errorContext;
        }
        return null;
    }

    @Override // p008n1.m
    @Nullable
    public Object N() {
        return Z0();
    }

    @PublishedApi
    public final void N1(@Nullable Object value) {
        if (getInserting()) {
            this.writer.o1(value);
            return;
        }
        if (!this.reader.getHadNext()) {
            o1.b bVar = this.changeListWriter;
            SlotReader z3Var = this.reader;
            bVar.a(z3Var.a(z3Var.getParent()), value);
            return;
        }
        int iQ = this.reader.q() - 1;
        if (!this.changeListWriter.r()) {
            this.changeListWriter.e0(value, iQ);
            return;
        }
        o1.b bVar2 = this.changeListWriter;
        SlotReader z3Var2 = this.reader;
        bVar2.b0(value, z3Var2.a(z3Var2.getParent()), iQ);
    }

    @Override // p008n1.m
    @NotNull
    public e O() {
        e eVar = this._compositionData;
        if (eVar != null) {
            return eVar;
        }
        a0 a0Var = new a0(getComposition());
        this._compositionData = a0Var;
        return a0Var;
    }

    @NotNull
    /* JADX INFO: renamed from: O0, reason: from getter */
    public final SlotReader getReader() {
        return this.reader;
    }

    @Override // p008n1.m
    public boolean P(@Nullable Object value) {
        if (Y0() == value) {
            return false;
        }
        N1(value);
        return true;
    }

    @Override // p008n1.m
    public void Q() {
        A1(-127, null, e1.INSTANCE.a(), null);
    }

    @Override // p008n1.m
    public void R(int key, @Nullable Object dataKey) {
        A1(key, dataKey, e1.INSTANCE.a(), null);
    }

    @Override // p008n1.m
    public void S() {
        this.reusing = false;
    }

    @Override // p008n1.m
    public <T> void T(@NotNull Function0<? extends T> factory) {
        P1();
        if (!getInserting()) {
            w.v("createNode() can only be called when inserting");
        }
        int iC = this.parentStateStack.c();
        SlotWriter slotWriter = this.writer;
        p008n1.b bVarB = slotWriter.B(slotWriter.getParent());
        this.groupNodeCount++;
        this.insertFixups.b(factory, iC, bVarB);
    }

    public void T0(@NotNull List<Pair<x1, x1>> references) {
        try {
            Q0(references);
            k0();
        } catch (Throwable th) {
            d0();
            throw th;
        }
    }

    @Override // p008n1.m
    public void U() {
        y0();
        y0();
        this.providersInvalid = w.r(this.providersInvalidStack.g());
        this.providerCache = null;
    }

    @Override // p008n1.m
    public void W() {
        y0();
    }

    @Override // p008n1.m
    public void X() {
        y0();
    }

    /* JADX INFO: renamed from: X0, reason: from getter */
    public final boolean getIsComposing() {
        return this.isComposing;
    }

    @PublishedApi
    @Nullable
    public final Object Y0() {
        if (getInserting()) {
            Q1();
            return m.INSTANCE.a();
        }
        Object objL = this.reader.L();
        return (!this.reusing || (objL instanceof u3)) ? objL : m.INSTANCE.a();
    }

    @PublishedApi
    @Nullable
    public final Object Z0() {
        if (getInserting()) {
            Q1();
            return m.INSTANCE.a();
        }
        Object objL = this.reader.L();
        if (!this.reusing || (objL instanceof u3)) {
            return objL instanceof r3 ? ((r3) objL).getWrapped() : objL;
        }
        return m.INSTANCE.a();
    }

    @Override // p008n1.m
    public void a(boolean changed) {
        if (!(this.groupNodeCount == 0)) {
            w.v("No nodes can be emitted before calling dactivateToEndGroup");
        }
        if (getInserting()) {
            return;
        }
        if (!changed) {
            w1();
            return;
        }
        int iK = this.reader.getCurrent();
        int iJ = this.reader.getEnd();
        this.changeListWriter.d();
        w.W(this.invalidations, iK, iJ);
        this.reader.U();
    }

    @Override // p008n1.m
    public boolean b() {
        a3 a3VarK0;
        return (getInserting() || this.reusing || this.providersInvalid || (a3VarK0 = K0()) == null || a3VarK0.n() || this.forciblyRecompose) ? false : true;
    }

    @Override // p008n1.m
    public <V, T> void c(V value, @NotNull Function2<? super T, ? super V, Unit> block) {
        if (getInserting()) {
            this.insertFixups.f(value, block);
        } else {
            this.changeListWriter.d0(value, block);
        }
    }

    @NotNull
    public final List<ComposeStackTraceFrame> c1() {
        Integer numE;
        x xVarI = this.parentContext.i();
        b0 b0Var = xVarI instanceof b0 ? (b0) xVarI : null;
        if (b0Var != null && (numE = a2.b.e(b0Var.getSlotTable(), this.parentContext)) != null) {
            SlotReader z3VarY = b0Var.getSlotTable().y();
            try {
                return a2.b.g(z3VarY, numE.intValue(), 0);
            } finally {
                z3VarY.d();
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // p008n1.m
    public boolean changed(@Nullable Object value) {
        if (Intrinsics.areEqual(Y0(), value)) {
            return false;
        }
        N1(value);
        return true;
    }

    @Override // p008n1.m
    /* JADX INFO: renamed from: d, reason: from getter */
    public long getCompositeKeyHashCode() {
        return this.compositeKeyHashCode;
    }

    public final void d1(@NotNull Function0<Unit> block) {
        if (this.isComposing) {
            w.v("Preparing a composition while composing is not supported");
        }
        this.isComposing = true;
        try {
            block.invoke();
        } finally {
            this.isComposing = false;
        }
    }

    @Override // p008n1.m
    public boolean e(boolean parametersChanged, int flags) {
        a3 a3VarK0;
        if ((flags & 1) != 0 || (!getInserting() && !this.reusing)) {
            return parametersChanged || !b();
        }
        x3 x3Var = this.shouldPauseCallback;
        if (x3Var == null || (a3VarK0 = K0()) == null || !x3Var.a() || a3VarK0.q()) {
            return true;
        }
        a3VarK0.O(true);
        a3VarK0.M(this.reusing);
        a3VarK0.H(true);
        this.changeListWriter.Q(a3VarK0);
        this.parentContext.t(a3VarK0);
        return false;
    }

    @Override // p008n1.m
    @NotNull
    public i0 f() {
        return p0();
    }

    public final boolean f1(@NotNull t0<Object, Object> invalidationsRequested, @Nullable x3 shouldPause) {
        if (!this.changes.c()) {
            w.v("Expected applyChanges() to have been called");
        }
        if (g.f(invalidationsRequested) <= 0 && this.invalidations.isEmpty() && !this.forciblyRecompose) {
            return false;
        }
        this.shouldPauseCallback = shouldPause;
        try {
            u0(invalidationsRequested, null);
            return this.changes.d();
        } finally {
            this.shouldPauseCallback = null;
        }
    }

    @Override // p008n1.m
    public void g() {
        P1();
        if (getInserting()) {
            w.v("useNode() called while inserting");
        }
        Object objN0 = N0(this.reader);
        this.changeListWriter.x(objN0);
        if (this.reusing && (objN0 instanceof i)) {
            this.changeListWriter.f0(objN0);
        }
    }

    @Override // p008n1.m
    public void h() {
        y0();
        y0();
        this.providersInvalid = w.r(this.providersInvalidStack.g());
        this.providerCache = null;
    }

    @Override // p008n1.m
    public void i() {
        x0(true);
    }

    @Override // p008n1.m
    public void j(@NotNull Function0<Unit> effect) {
        this.changeListWriter.X(effect);
    }

    public final void j0() {
        this.providerUpdates = null;
    }

    @Override // p008n1.m
    public void k() {
        A1(125, null, e1.INSTANCE.c(), null);
        this.nodeExpected = true;
    }

    @Override // p008n1.m
    public <T> T l(@NotNull d0<T> key) {
        return (T) j0.b(p0(), key);
    }

    @Override // p008n1.m
    public void m(int key, @Nullable Object dataKey) {
        if (!getInserting() && this.reader.n() == key && !Intrinsics.areEqual(this.reader.l(), dataKey) && this.reusingGroup < 0) {
            this.reusingGroup = this.reader.getCurrent();
            this.reusing = true;
        }
        A1(key, null, e1.INSTANCE.a(), dataKey);
    }

    public final void m0(@NotNull t0<Object, Object> invalidationsRequested, @NotNull Function2<? super m, ? super Integer, Unit> content, @Nullable x3 shouldPause) {
        if (!this.changes.c()) {
            w.v("Expected applyChanges() to have been called");
        }
        this.shouldPauseCallback = shouldPause;
        try {
            u0(invalidationsRequested, content);
        } finally {
            this.shouldPauseCallback = null;
        }
    }

    @Override // p008n1.m
    public void n() {
        if (!(this.groupNodeCount == 0)) {
            w.v("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (getInserting()) {
            return;
        }
        a3 a3VarK0 = K0();
        if (a3VarK0 != null) {
            a3VarK0.C();
        }
        if (this.invalidations.isEmpty()) {
            w1();
        } else {
            i1();
        }
    }

    @Override // p008n1.m
    public void o(@NotNull x2<?> value) {
        a5<?> a5Var;
        p2 p2VarP0 = p0();
        C1(201, w.J());
        Object objN = N();
        if (Intrinsics.areEqual(objN, m.INSTANCE.a())) {
            a5Var = null;
        } else {
            Intrinsics.checkNotNull(objN, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            a5Var = (a5) objN;
        }
        d0<?> d0VarB = value.b();
        Intrinsics.checkNotNull(d0VarB, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
        a5<?> a5VarB = d0VarB.b(value, a5Var);
        boolean zAreEqual = Intrinsics.areEqual(a5VarB, a5Var);
        if (!zAreEqual) {
            G(a5VarB);
        }
        boolean z5 = true;
        boolean z6 = false;
        if (getInserting()) {
            if (value.getCanOverride() || !j0.a(p2VarP0, d0VarB)) {
                p2VarP0 = p2VarP0.f(d0VarB, a5VarB);
            }
            this.writerHasAProvider = true;
        } else {
            SlotReader z3Var = this.reader;
            Object objA = z3Var.A(z3Var.getCurrent());
            Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            p2 p2Var = (p2) objA;
            if (!(b() && zAreEqual) && (value.getCanOverride() || !j0.a(p2VarP0, d0VarB))) {
                p2VarP0 = p2VarP0.f(d0VarB, a5VarB);
            } else if ((zAreEqual && !this.providersInvalid) || !this.providersInvalid) {
                p2VarP0 = p2Var;
            }
            if (!this.reusing && p2Var == p2VarP0) {
                z5 = false;
            }
            z6 = z5;
        }
        if (z6 && !getInserting()) {
            l1(p2VarP0);
        }
        this.providersInvalidStack.h(w.s(this.providersInvalid));
        this.providersInvalid = z6;
        this.providerCache = p2VarP0;
        A1(202, w.F(), e1.INSTANCE.a(), p2VarP0);
    }

    @Override // p008n1.m
    public boolean p() {
        a3 a3VarK0;
        return !b() || this.providersInvalid || ((a3VarK0 = K0()) != null && a3VarK0.k());
    }

    @Override // p008n1.m
    public void q() {
        y0();
    }

    @Override // p008n1.m
    @NotNull
    public y r() {
        s sVar;
        C1(206, w.L());
        if (getInserting()) {
            SlotWriter.v0(this.writer, 0, 1, null);
        }
        Object objY0 = Y0();
        a aVar = objY0 instanceof a ? (a) objY0 : null;
        if (aVar == null) {
            long compositeKeyHashCode = getCompositeKeyHashCode();
            boolean z5 = this.forceRecomposeScopes;
            boolean z6 = this.sourceMarkersEnabled;
            b0 composition = getComposition();
            if (composition == null) {
                composition = null;
            }
            k0 observerHolder = composition != null ? composition.getObserverHolder() : null;
            sVar = this;
            aVar = new a(sVar.new b(compositeKeyHashCode, z5, z6, observerHolder));
            sVar.N1(aVar);
        } else {
            sVar = this;
        }
        aVar.getRef().C(sVar.p0());
        sVar.y0();
        return aVar.getRef();
    }

    @Override // p008n1.m
    public void s(int key) {
        if (this.pending != null) {
            A1(key, null, e1.INSTANCE.a(), null);
            return;
        }
        Q1();
        this.compositeKeyHashCode = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) key), 3) ^ ((long) this.rGroupIndex);
        this.rGroupIndex++;
        SlotReader z3Var = this.reader;
        if (getInserting()) {
            z3Var.c();
            this.writer.j1(key, m.INSTANCE.a());
            C0(false, null);
            return;
        }
        if (z3Var.n() == key && !z3Var.s()) {
            z3Var.W();
            C0(false, null);
            return;
        }
        if (!z3Var.I()) {
            int i6 = this.nodeIndex;
            int iK = z3Var.getCurrent();
            j1();
            this.changeListWriter.S(i6, z3Var.T());
            w.W(this.invalidations, iK, z3Var.getCurrent());
        }
        z3Var.c();
        this.inserting = true;
        this.providerCache = null;
        B0();
        SlotWriter slotWriter = this.writer;
        slotWriter.F();
        int currentGroup = slotWriter.getCurrentGroup();
        slotWriter.j1(key, m.INSTANCE.a());
        this.insertAnchor = slotWriter.B(currentGroup);
        C0(false, null);
    }

    public final void s0() {
        u4.a(this.invalidateStack);
        this.invalidations.clear();
        this.changes.a();
        this.providerUpdates = null;
    }

    @Override // p008n1.m
    public boolean t(boolean value) {
        Object objY0 = Y0();
        if ((objY0 instanceof Boolean) && value == ((Boolean) objY0).booleanValue()) {
            return false;
        }
        N1(Boolean.valueOf(value));
        return true;
    }

    public final void t0() {
        Object objA = k0.f22439a.a("Compose:Composer.dispose");
        try {
            this.parentContext.w(this);
            s0();
            B().clear();
            this.isDisposed = true;
            Unit unit = Unit.INSTANCE;
        } finally {
            k0.f22439a.b(objA);
        }
    }

    @Override // p008n1.m
    public boolean u(float value) {
        Object objY0 = Y0();
        if ((objY0 instanceof Float) && value == ((Number) objY0).floatValue()) {
            return false;
        }
        N1(Float.valueOf(value));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e7  */
    public void u1() {
        long jRotateLeft;
        long j6;
        if (this.invalidations.isEmpty()) {
            v1();
            return;
        }
        SlotReader z3Var = this.reader;
        int iN = z3Var.n();
        Object objO = z3Var.o();
        Object objL = z3Var.l();
        int i6 = this.rGroupIndex;
        if (objO == null) {
            if (objL == null || iN != 207 || Intrinsics.areEqual(objL, m.INSTANCE.a())) {
                jRotateLeft = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) iN), 3);
                j6 = i6;
            } else {
                this.compositeKeyHashCode = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) objL.hashCode()), 3) ^ ((long) i6);
            }
            D1(z3Var.J(), null);
            i1();
            z3Var.g();
            if (objO != null) {
                if (objO instanceof Enum) {
                    this.compositeKeyHashCode = Long.rotateRight(Long.rotateRight(getCompositeKeyHashCode() ^ ((long) 0), 3) ^ ((long) ((Enum) objO).ordinal()), 3);
                } else {
                    this.compositeKeyHashCode = Long.rotateRight(Long.rotateRight(getCompositeKeyHashCode() ^ ((long) 0), 3) ^ ((long) objO.hashCode()), 3);
                }
            }
            if (objL == null && iN == 207 && !Intrinsics.areEqual(objL, m.INSTANCE.a())) {
                this.compositeKeyHashCode = Long.rotateRight(Long.rotateRight(getCompositeKeyHashCode() ^ ((long) i6), 3) ^ ((long) objL.hashCode()), 3);
                return;
            } else {
                this.compositeKeyHashCode = Long.rotateRight(((long) iN) ^ Long.rotateRight(getCompositeKeyHashCode() ^ ((long) i6), 3), 3);
            }
        }
        jRotateLeft = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) (objO instanceof Enum ? ((Enum) objO).ordinal() : objO.hashCode())), 3);
        j6 = 0;
        this.compositeKeyHashCode = jRotateLeft ^ j6;
        D1(z3Var.J(), null);
        i1();
        z3Var.g();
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

    @Override // p008n1.m
    public void v() {
        this.reusing = this.reusingGroup >= 0;
    }

    @Override // p008n1.m
    public boolean w(int value) {
        Object objY0 = Y0();
        if ((objY0 instanceof Integer) && value == ((Number) objY0).intValue()) {
            return false;
        }
        N1(Integer.valueOf(value));
        return true;
    }

    @Override // p008n1.m
    public boolean x(long value) {
        Object objY0 = Y0();
        if ((objY0 instanceof Long) && value == ((Number) objY0).longValue()) {
            return false;
        }
        N1(Long.valueOf(value));
        return true;
    }

    @Override // p008n1.m
    public boolean y(char value) {
        Object objY0 = Y0();
        if ((objY0 instanceof Character) && value == ((Character) objY0).charValue()) {
            return false;
        }
        N1(Character.valueOf(value));
        return true;
    }

    @Override // p008n1.m
    /* JADX INFO: renamed from: z, reason: from getter */
    public boolean getInserting() {
        return this.inserting;
    }

    public final void z0() {
        if (!(!this.isComposing && this.reusingGroup == 100)) {
            q2.a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.reusingGroup = -1;
        this.reusing = false;
    }

    @NotNull
    public final List<ComposeStackTraceFrame> z1(@Nullable final Object value) {
        List<ComposeStackTraceFrame> listPlus;
        if (!this.sourceMarkersEnabled) {
            return CollectionsKt.emptyList();
        }
        ObjectLocation objectLocationD = a2.b.d(this.slotTable, new Function1() { // from class: n1.r
            public final Object invoke(Object obj) {
                return Boolean.valueOf(s.y1(value, obj));
            }
        });
        return (objectLocationD == null || (listPlus = CollectionsKt.plus(x1(objectLocationD.getGroup(), objectLocationD.getDataOffset()), c1())) == null) ? CollectionsKt.emptyList() : listPlus;
    }
}
