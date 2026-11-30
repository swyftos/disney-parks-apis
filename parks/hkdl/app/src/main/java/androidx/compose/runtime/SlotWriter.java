package androidx.compose.runtime;

import androidx.collection.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.b2;
import p008k1.e2;
import p008k1.g3;
import p008k1.t0;
import p008k1.u0;
import p008k1.y2;

/* JADX INFO: renamed from: androidx.compose.runtime.v, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\bS\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0001\u0018\u0000 \u0084\u00022\u00020\u0001:\u0002¹\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u0014J\u000f\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010\u0017J\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010\u0019J\u001f\u0010)\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0002¢\u0006\u0004\b+\u0010\u0017J\u0017\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\b-\u0010\u0019J\u001f\u0010.\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010*J\u001f\u00101\u001a\u00020\f2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\tH\u0002¢\u0006\u0004\b1\u00102J'\u00103\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b3\u0010&J!\u00104\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00108\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\tH\u0002¢\u0006\u0004\b8\u0010*JG\u0010?\u001a\u00020\f2\u0006\u00109\u001a\u00020\t2\u0006\u0010,\u001a\u00020\t2&\u0010>\u001a\"\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<\u0018\u00010:j\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<\u0018\u0001`=H\u0002¢\u0006\u0004\b?\u0010@J'\u0010C\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\t2\u0006\u0010B\u001a\u00020\t2\u0006\u0010,\u001a\u00020\tH\u0002¢\u0006\u0004\bC\u0010&J\u0017\u0010D\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\t2\u0006\u0010F\u001a\u00020\tH\u0002¢\u0006\u0004\bG\u0010EJ\u001b\u0010I\u001a\u00020\t*\u00020H2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\bK\u0010EJ\u001b\u0010M\u001a\u00020\t*\u00020H2\u0006\u0010L\u001a\u00020\tH\u0002¢\u0006\u0004\bM\u0010JJ\u001b\u0010N\u001a\u00020\t*\u00020H2\u0006\u0010L\u001a\u00020\tH\u0002¢\u0006\u0004\bN\u0010JJ#\u0010O\u001a\u00020\u000f*\u00020H2\u0006\u0010L\u001a\u00020\t2\u0006\u0010F\u001a\u00020\tH\u0002¢\u0006\u0004\bO\u0010PJ\u001b\u0010Q\u001a\u00020\t*\u00020H2\u0006\u0010L\u001a\u00020\tH\u0002¢\u0006\u0004\bQ\u0010JJ\u001b\u0010R\u001a\u00020\t*\u00020H2\u0006\u0010L\u001a\u00020\tH\u0002¢\u0006\u0004\bR\u0010JJ/\u0010U\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u00109\u001a\u00020\t2\u0006\u0010S\u001a\u00020\t2\u0006\u0010T\u001a\u00020\tH\u0002¢\u0006\u0004\bU\u0010VJ'\u0010X\u001a\u00020\t2\u0006\u0010W\u001a\u00020\t2\u0006\u0010S\u001a\u00020\t2\u0006\u0010T\u001a\u00020\tH\u0002¢\u0006\u0004\bX\u0010YJ\u001f\u0010Z\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u00109\u001a\u00020\tH\u0002¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b\\\u0010EJ\u0015\u0010]\u001a\u00020\f2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\b]\u0010\u0014J\u0015\u0010^\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\b^\u0010EJ\u0015\u0010_\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\b_\u0010EJ\u0017\u0010`\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\b`\u0010aJ\u0015\u0010b\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bb\u0010EJ\u0017\u0010c\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bc\u0010aJ\u0015\u0010d\u001a\u00020\f2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bd\u0010\u0014J\u0015\u0010e\u001a\u00020\f2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\be\u0010\u0014J\u001d\u0010f\u001a\u00020\f2\u0006\u0010'\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\bf\u00102J\u0017\u0010g\u001a\u0004\u0018\u00010\u00012\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bg\u0010aJ\u0017\u0010h\u001a\u0004\u0018\u00010\u00012\u0006\u0010W\u001a\u00020;¢\u0006\u0004\bh\u0010iJ\u0015\u0010j\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bj\u0010EJ\u0015\u0010l\u001a\u00020\u000f2\u0006\u0010k\u001a\u00020\f¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020\u000f¢\u0006\u0004\bn\u0010\u0017J\u0019\u0010o\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bo\u0010\bJ\u001f\u0010p\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020;2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bp\u0010qJ\u0015\u0010s\u001a\u00020\u000f2\u0006\u0010r\u001a\u00020\t¢\u0006\u0004\bs\u0010\u0019J\u0017\u0010t\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bt\u0010uJ\r\u0010v\u001a\u00020\u000f¢\u0006\u0004\bv\u0010\u0017J\u0017\u0010w\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bw\u0010uJ\u001f\u0010x\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020;2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bx\u0010qJ\u0017\u0010y\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\by\u0010uJ\u001d\u0010z\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0004\bz\u0010[J)\u0010{\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b{\u0010|J\u0017\u0010~\u001a\u0004\u0018\u00010\u00012\u0006\u0010}\u001a\u00020\t¢\u0006\u0004\b~\u0010aJ\u0010\u0010\u007f\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\"\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010W\u001a\u00020;2\u0006\u0010'\u001a\u00020\t¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J#\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00012\u0007\u0010\u0083\u0001\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001a\u0010\u0086\u0001\u001a\u00020\t2\u0007\u0010\u0083\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b\u0086\u0001\u0010EJ\u001a\u0010\u0087\u0001\u001a\u00020\t2\u0007\u0010\u0083\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b\u0087\u0001\u0010EJ\u0017\u0010\u0088\u0001\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0005\b\u0088\u0001\u0010EJ\u0018\u0010\u008a\u0001\u001a\u00020\u000f2\u0007\u0010\u0089\u0001\u001a\u00020\t¢\u0006\u0005\b\u008a\u0001\u0010\u0019J\u0018\u0010\u008b\u0001\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020;¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u000f\u0010\u008d\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u008d\u0001\u0010\u0017J\u000f\u0010\u008e\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u008e\u0001\u0010\u0017J\u000f\u0010\u008f\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u008f\u0001\u0010\u0017J\u000f\u0010\u0090\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0090\u0001\u0010\u0017J\"\u0010\u0092\u0001\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b\u0092\u0001\u00105J!\u0010\u0093\u0001\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b\u0093\u0001\u00105J,\u0010\u0094\u0001\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u000f\u0010\u0096\u0001\u001a\u00020\t¢\u0006\u0005\b\u0096\u0001\u0010!J\u0017\u0010\u0097\u0001\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\t¢\u0006\u0005\b\u0097\u0001\u0010\u0019J\u0018\u0010\u0098\u0001\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020;¢\u0006\u0006\b\u0098\u0001\u0010\u008c\u0001J\u000f\u0010\u0099\u0001\u001a\u00020\t¢\u0006\u0005\b\u0099\u0001\u0010!J\u0010\u0010\u009a\u0001\u001a\u00020\f¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001JY\u0010¡\u0001\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\t2?\u0010 \u0001\u001a:\u0012\u0015\u0012\u00130\t¢\u0006\u000e\b\u009d\u0001\u0012\t\b\u009e\u0001\u0012\u0004\b\b('\u0012\u0018\u0012\u0016\u0018\u00010\u0001¢\u0006\u000f\b\u009d\u0001\u0012\n\b\u009e\u0001\u0012\u0005\b\b(\u009f\u0001\u0012\u0004\u0012\u00020\u000f0\u009c\u0001¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0018\u0010¤\u0001\u001a\u00020\u000f2\u0007\u0010£\u0001\u001a\u00020\t¢\u0006\u0005\b¤\u0001\u0010\u0019J1\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020;0¦\u00012\u0006\u0010W\u001a\u00020;2\u0007\u0010£\u0001\u001a\u00020\t2\u0007\u0010¥\u0001\u001a\u00020\u0000¢\u0006\u0006\b§\u0001\u0010¨\u0001J2\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020;0¦\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\t2\t\b\u0002\u0010©\u0001\u001a\u00020\f¢\u0006\u0006\bª\u0001\u0010«\u0001J0\u0010¬\u0001\u001a\t\u0012\u0004\u0012\u00020;0¦\u00012\u0007\u0010£\u0001\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\t¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u001a\u0010®\u0001\u001a\u00020;2\b\b\u0002\u0010'\u001a\u00020\t¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u0019\u0010°\u0001\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\t¢\u0006\u0005\b°\u0001\u0010\u0019J\u0018\u0010±\u0001\u001a\u00020\t2\u0006\u0010W\u001a\u00020;¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0013\u0010´\u0001\u001a\u00030³\u0001H\u0016¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u001c\u0010¶\u0001\u001a\u0004\u0018\u00010<2\u0006\u0010\u0012\u001a\u00020\tH\u0000¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u001c\u0010¸\u0001\u001a\u0004\u0018\u00010;2\u0006\u0010\u0012\u001a\u00020\tH\u0000¢\u0006\u0006\b¸\u0001\u0010¯\u0001R\u001e\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001R\u0019\u0010¿\u0001\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\"\u0010Ã\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010À\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R+\u0010È\u0001\u001a\u0014\u0012\u0004\u0012\u00020;0Ä\u0001j\t\u0012\u0004\u0012\u00020;`Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R8\u0010>\u001a\"\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<\u0018\u00010:j\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<\u0018\u0001`=8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R#\u0010Ï\u0001\u001a\f\u0012\u0005\u0012\u00030Ì\u0001\u0018\u00010Ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u0018\u0010Ñ\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÐ\u0001\u0010+R\u0018\u0010Ó\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÒ\u0001\u0010+R\u0018\u0010Õ\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÔ\u0001\u0010+R\u0018\u0010×\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÖ\u0001\u0010+R\u0018\u0010Ù\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bØ\u0001\u0010+R\u0018\u0010Û\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÚ\u0001\u0010+R\u0018\u0010Ý\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÜ\u0001\u0010+R\u0018\u0010ß\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÞ\u0001\u0010+R\u0018\u0010á\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bà\u0001\u0010+R\u0018\u0010å\u0001\u001a\u00030â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0018\u0010ç\u0001\u001a\u00030â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010ä\u0001R\u0018\u0010é\u0001\u001a\u00030â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010ä\u0001R+\u0010ì\u0001\u001a\u0014\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010ê\u0001\u0018\u00010Ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010Î\u0001R'\u0010ï\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\bí\u0001\u0010+\u001a\u0005\bî\u0001\u0010!R'\u0010ò\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\bð\u0001\u0010+\u001a\u0005\bñ\u0001\u0010!R&\u0010\"\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\bó\u0001\u0010+\u001a\u0005\bô\u0001\u0010!R)\u0010ø\u0001\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0006\b÷\u0001\u0010\u009b\u0001R\u001b\u0010û\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u0015\u0010T\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bü\u0001\u0010!R\u0014\u0010þ\u0001\u001a\u00020\f8F¢\u0006\b\u001a\u0006\bý\u0001\u0010\u009b\u0001R\u0013\u0010\r\u001a\u00020\f8F¢\u0006\b\u001a\u0006\bÿ\u0001\u0010\u009b\u0001R\u0014\u0010\u0081\u0002\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b\u0080\u0002\u0010\u009b\u0001R\u0014\u0010\u0082\u0002\u001a\u00020\f8F¢\u0006\b\u001a\u0006\bö\u0001\u0010\u009b\u0001R\u0015\u0010,\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0002\u0010!¨\u0006\u0085\u0002"}, d2 = {"Landroidx/compose/runtime/v;", "", "Landroidx/compose/runtime/t;", "table", "<init>", "(Landroidx/compose/runtime/t;)V", "value", "L0", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "key", "objectKey", "", "isNode", "aux", "", "k1", "(ILjava/lang/Object;ZLjava/lang/Object;)V", "group", "L", "(I)Z", "K", "M0", "()V", "r1", "(I)V", "Lk1/e2;", "set", "s1", "(ILandroidx/collection/i0;)V", "G", "T0", "S0", "()I", "parent", "endGroup", "firstChild", "V", "(III)V", "index", "z0", "B0", "(II)V", "I", "size", "p0", "q0", "start", "len", "P0", "(II)Z", "Q0", "w1", "(ILjava/lang/Object;)V", "previousGapStart", "newGapStart", "p1", "gapStart", "Ljava/util/HashMap;", "Lk1/b;", "Lk1/t0;", "Lkotlin/collections/HashMap;", "sourceInformationMap", "N0", "(IILjava/util/HashMap;)Z", "originalLocation", "newLocation", "w0", "h0", "(I)I", "dataIndex", "P", "", "I0", "([II)I", "N", "address", "O", "c1", "t1", "([III)V", "G0", "E", "gapLen", "capacity", "Q", "(IIII)I", "anchor", "M", "(III)I", "K0", "(II)I", "J0", "t0", "F0", "i0", "j0", "(I)Ljava/lang/Object;", "k0", "g0", "o0", "m0", "n0", "D0", "E0", "(Lk1/b;)Ljava/lang/Object;", "H0", "normalClose", "J", "(Z)V", "R0", "o1", "D", "(Lk1/b;Ljava/lang/Object;)V", "count", "m1", "q1", "(Ljava/lang/Object;)V", "x1", "u1", "v1", "W0", "d1", "V0", "(IILjava/lang/Object;)Ljava/lang/Object;", "slotIndex", "H", "X0", "()Ljava/lang/Object;", "b1", "(Lk1/b;I)Ljava/lang/Object;", "groupIndex", "a1", "(II)Ljava/lang/Object;", "f1", "e1", "l0", "amount", "A", "U0", "(Lk1/b;)V", "Z0", "F", "S", "i1", "dataKey", "j1", "l1", "h1", "(ILjava/lang/Object;Ljava/lang/Object;)V", "R", "T", "U", "Y0", "O0", "()Z", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "data", "block", "W", "(ILkotlin/jvm/functions/Function2;)V", "offset", "y0", "writer", "", "C0", "(Lk1/b;ILandroidx/compose/runtime/v;)Ljava/util/List;", "removeSourceGroup", "x0", "(Landroidx/compose/runtime/t;IZ)Ljava/util/List;", "A0", "(ILandroidx/compose/runtime/t;I)Ljava/util/List;", "B", "(I)Lk1/b;", "u0", "C", "(Lk1/b;)I", "", "toString", "()Ljava/lang/String;", "g1", "(I)Lk1/t0;", "n1", "a", "Landroidx/compose/runtime/t;", "f0", "()Landroidx/compose/runtime/t;", "b", "[I", "groups", "", "c", "[Ljava/lang/Object;", "slots", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "anchors", "e", "Ljava/util/HashMap;", "Landroidx/collection/j0;", "Landroidx/collection/k0;", "f", "Landroidx/collection/j0;", "calledByMap", "g", "groupGapStart", "h", "groupGapLen", "i", "currentSlot", "j", "currentSlotEnd", "k", "slotsGapStart", "l", "slotsGapLen", "m", "slotsGapOwner", "n", "insertCount", "o", "nodeCount", "Lk1/u0;", "p", "Lk1/u0;", "startStack", "q", "endStack", "r", "nodeCountStack", "Landroidx/collection/q0;", "s", "deferredSlotWrites", "t", "b0", "currentGroup", "u", "c0", "currentGroupEnd", "v", "d0", "w", "Z", "Y", "closed", "x", "Landroidx/collection/i0;", "pendingRecalculateMarks", "X", "r0", "isGroupEnd", "s0", "a0", "collectingSourceInformation", "collectingCalledInformation", "e0", "y", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotWriter\n+ 2 SlotTable.kt\nandroidx/compose/runtime/SlotTableKt\n+ 3 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 7 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 8 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 9 ObjectList.kt\nandroidx/collection/ObjectList\n+ 10 IntList.kt\nandroidx/collection/IntListKt\n+ 11 IntList.kt\nandroidx/collection/IntList\n+ 12 ArrayUtils.android.kt\nandroidx/compose/runtime/collection/ArrayUtils_androidKt\n+ 13 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n+ 14 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4061:1\n2070#1,6:4178\n2076#1,5:4185\n2081#1,10:4191\n3767#2:4062\n3767#2:4063\n3833#2:4064\n3827#2:4065\n3773#2:4066\n3782#2:4067\n3767#2:4068\n3782#2:4091\n3782#2:4100\n3833#2:4149\n3767#2:4150\n3833#2:4161\n3833#2:4162\n3767#2:4163\n3767#2:4172\n3833#2:4173\n3767#2:4239\n3833#2:4240\n3923#2,6:4272\n3790#2:4278\n3799#2:4279\n3799#2:4280\n3809#2:4281\n3799#2:4282\n3809#2:4283\n3850#2,2:4284\n3847#2:4291\n3850#2,2:4292\n3878#2:4298\n3881#2,2:4303\n3878#2:4305\n3881#2,2:4310\n3881#2,2:4312\n3767#2:4318\n3847#2:4328\n3827#2:4329\n3833#2:4330\n3878#2:4331\n3847#2:4332\n3767#2:4333\n3878#2:4334\n3847#2:4347\n3847#2:4352\n3847#2:4361\n3878#2:4362\n3881#2,2:4363\n3764#2:4365\n3824#2:4366\n82#3:4069\n53#3:4140\n4788#4,4:4070\n4788#4,4:4077\n4809#4:4081\n4788#4,4:4082\n4809#4:4086\n4788#4,4:4087\n4788#4,4:4092\n4788#4,4:4096\n4788#4,4:4101\n4788#4,4:4116\n4788#4,4:4120\n4788#4,4:4124\n4788#4,4:4132\n4788#4,4:4141\n4788#4,4:4145\n4788#4,4:4157\n4788#4,4:4164\n4788#4,4:4168\n4788#4,4:4174\n4788#4,4:4201\n4788#4,4:4205\n4788#4,4:4209\n4788#4,4:4215\n4809#4:4219\n4788#4,4:4220\n4809#4:4224\n4788#4,4:4225\n4809#4:4229\n4788#4,4:4230\n4809#4:4234\n4788#4,4:4235\n4809#4:4241\n4788#4,4:4242\n4809#4:4246\n4788#4,4:4247\n4809#4:4259\n4788#4,4:4260\n4809#4:4286\n4788#4,4:4287\n4788#4,4:4299\n4788#4,4:4306\n4788#4,4:4319\n1#5:4074\n1#5:4076\n1#5:4255\n1#5:4268\n679#6:4075\n49#7,4:4105\n49#7,4:4128\n49#7,4:4136\n49#7,4:4335\n49#7,4:4339\n49#7,4:4343\n49#7,4:4348\n49#7,4:4353\n49#7,4:4357\n381#8,7:4109\n287#9,6:4151\n905#10:4184\n65#11:4190\n27#12,2:4213\n27#12,2:4294\n27#12,2:4296\n27#12,2:4314\n27#12,2:4316\n175#13,4:4251\n180#13,3:4256\n175#13,4:4264\n180#13,3:4269\n34#14,5:4323\n82#14,2:4367\n34#14,5:4369\n84#14:4374\n223#14,2:4375\n64#14,5:4377\n225#14:4382\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotWriter\n*L\n2098#1:4178,6\n2098#1:4185,5\n2098#1:4191,10\n1345#1:4062\n1356#1:4063\n1359#1:4064\n1362#1:4065\n1367#1:4066\n1376#1:4067\n1407#1:4068\n1528#1:4091\n1544#1:4100\n1883#1:4149\n1901#1:4150\n1923#1:4161\n1958#1:4162\n1961#1:4163\n2010#1:4172\n2010#1:4173\n2511#1:4239\n2513#1:4240\n2625#1:4272,6\n2631#1:4278\n2633#1:4279\n2641#1:4280\n2644#1:4281\n2667#1:4282\n2679#1:4283\n2717#1:4284,2\n2762#1:4291\n2766#1:4292,2\n2812#1:4298\n2816#1:4303,2\n2824#1:4305\n2828#1:4310,2\n2906#1:4312,2\n3022#1:4318\n3162#1:4328\n3164#1:4329\n3166#1:4330\n3168#1:4331\n3170#1:4332\n3171#1:4333\n3203#1:4334\n3228#1:4347\n3234#1:4352\n3263#1:4361\n3269#1:4362\n3276#1:4363,2\n3285#1:4365\n3285#1:4366\n1435#1:4069\n1771#1:4140\n1460#1:4070,4\n1494#1:4077,4\n1512#1:4081\n1512#1:4082,4\n1517#1:4086\n1517#1:4087,4\n1528#1:4092,4\n1541#1:4096,4\n1544#1:4101,4\n1623#1:4116,4\n1637#1:4120,4\n1730#1:4124,4\n1735#1:4132,4\n1771#1:4141,4\n1780#1:4145,4\n1920#1:4157,4\n1982#1:4164,4\n1987#1:4168,4\n2015#1:4174,4\n2163#1:4201,4\n2164#1:4205,4\n2175#1:4209,4\n2265#1:4215,4\n2484#1:4219\n2484#1:4220,4\n2485#1:4224\n2485#1:4225,4\n2486#1:4229\n2486#1:4230,4\n2489#1:4234\n2489#1:4235,4\n2518#1:4241\n2518#1:4242,4\n2534#1:4246\n2534#1:4247,4\n2604#1:4259\n2604#1:4260,4\n2760#1:4286\n2760#1:4287,4\n2813#1:4299,4\n2825#1:4306,4\n3022#1:4319,4\n1479#1:4076\n2570#1:4255\n2612#1:4268\n1479#1:4075\n1554#1:4105,4\n1731#1:4128,4\n1769#1:4136,4\n3205#1:4335,4\n3209#1:4339,4\n3213#1:4343,4\n3229#1:4348,4\n3237#1:4353,4\n3241#1:4357,4\n1594#1:4109,7\n1906#1:4151,6\n2115#1:4184\n2130#1:4190\n2232#1:4213,2\n2786#1:4294,2\n2794#1:4296,2\n2940#1:4314,2\n2946#1:4316,2\n2570#1:4251,4\n2570#1:4256,3\n2612#1:4264,4\n2612#1:4269,3\n3118#1:4323,5\n3295#1:4367,2\n3295#1:4369,5\n3295#1:4374\n3299#1:4375,2\n3299#1:4377,5\n3299#1:4382\n*E\n"})
public final class SlotWriter {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f4826z = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final t table;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int[] groups;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Object[] slots;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ArrayList<p008k1.b> anchors;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private HashMap<p008k1.b, t0> sourceInformationMap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private androidx.collection.j0<androidx.collection.k0> calledByMap;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int groupGapStart;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int groupGapLen;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int currentSlot;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int currentSlotEnd;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int slotsGapStart;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int slotsGapLen;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int slotsGapOwner;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int insertCount;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int nodeCount;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private androidx.collection.j0<q0<Object>> deferredSlotWrites;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private int currentGroup;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int currentGroupEnd;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private androidx.collection.i0 pendingRecalculateMarks;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final u0 startStack = new u0();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final u0 endStack = new u0();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final u0 nodeCountStack = new u0();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int parent = -1;

    /* JADX INFO: renamed from: androidx.compose.runtime.v$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/runtime/v$a;", "", "<init>", "()V", "Landroidx/compose/runtime/v;", "fromWriter", "", "fromIndex", "toWriter", "", "updateFromCursor", "updateToCursor", "removeSourceGroup", "", "Lk1/b;", "b", "(Landroidx/compose/runtime/v;ILandroidx/compose/runtime/v;ZZZ)Ljava/util/List;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotWriter$Companion\n+ 2 ArrayUtils.android.kt\nandroidx/compose/runtime/collection/ArrayUtils_androidKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/SlotTableKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,4061:1\n27#2,2:4062\n3850#3,2:4064\n3847#3:4067\n3850#3,2:4068\n3881#3,2:4070\n3767#3:4081\n3833#3:4082\n1#4:4066\n34#5,5:4072\n4788#6,4:4077\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotWriter$Companion\n*L\n2316#1:4062,2\n2326#1:4064,2\n2336#1:4067\n2337#1:4068,2\n2356#1:4070,2\n2459#1:4081\n2459#1:4082\n2395#1:4072,5\n2455#1:4077,4\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<p008k1.b> b(SlotWriter fromWriter, int fromIndex, SlotWriter toWriter, boolean updateFromCursor, boolean updateToCursor, boolean removeSourceGroup) {
            boolean zP0;
            List<p008k1.b> listEmptyList;
            int iK0 = fromWriter.k0(fromIndex);
            int i6 = fromIndex + iK0;
            int iN = fromWriter.N(fromIndex);
            int iN2 = fromWriter.N(i6);
            int i7 = iN2 - iN;
            boolean zK = fromWriter.K(fromIndex);
            toWriter.p0(iK0);
            toWriter.q0(i7, toWriter.getCurrentGroup());
            if (fromWriter.groupGapStart < i6) {
                fromWriter.z0(i6);
            }
            if (fromWriter.slotsGapStart < iN2) {
                fromWriter.B0(iN2, i6);
            }
            int[] iArr = toWriter.groups;
            int currentGroup = toWriter.getCurrentGroup();
            int i8 = currentGroup * 5;
            ArraysKt.copyInto(fromWriter.groups, iArr, i8, fromIndex * 5, i6 * 5);
            Object[] objArr = toWriter.slots;
            int i9 = toWriter.currentSlot;
            System.arraycopy(fromWriter.slots, iN, objArr, i9, i7);
            int parent = toWriter.getParent();
            iArr[i8 + 2] = parent;
            int i10 = currentGroup - fromIndex;
            int i11 = currentGroup + iK0;
            int iO = i9 - toWriter.O(iArr, currentGroup);
            int i12 = toWriter.slotsGapOwner;
            int i13 = toWriter.slotsGapLen;
            int length = objArr.length;
            int i14 = i12;
            int i15 = currentGroup;
            while (true) {
                zP0 = false;
                if (i15 >= i11) {
                    break;
                }
                if (i15 != currentGroup) {
                    int i16 = (i15 * 5) + 2;
                    iArr[i16] = iArr[i16] + i10;
                }
                int[] iArr2 = iArr;
                int i17 = currentGroup;
                iArr2[(i15 * 5) + 4] = toWriter.Q(toWriter.O(iArr, i15) + iO, i14 >= i15 ? toWriter.slotsGapStart : 0, i13, length);
                if (i15 == i14) {
                    i14++;
                }
                i15++;
                currentGroup = i17;
                iArr = iArr2;
            }
            int[] iArr3 = iArr;
            toWriter.slotsGapOwner = i14;
            int iQ = g3.q(fromWriter.anchors, fromIndex, fromWriter.e0());
            int iQ2 = g3.q(fromWriter.anchors, i6, fromWriter.e0());
            if (iQ < iQ2) {
                ArrayList arrayList = fromWriter.anchors;
                ArrayList arrayList2 = new ArrayList(iQ2 - iQ);
                for (int i18 = iQ; i18 < iQ2; i18++) {
                    p008k1.b bVar = (p008k1.b) arrayList.get(i18);
                    bVar.c(bVar.getLocation() + i10);
                    arrayList2.add(bVar);
                }
                toWriter.anchors.addAll(g3.q(toWriter.anchors, toWriter.getCurrentGroup(), toWriter.e0()), arrayList2);
                arrayList.subList(iQ, iQ2).clear();
                listEmptyList = arrayList2;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<p008k1.b> list = listEmptyList;
            if (!list.isEmpty()) {
                HashMap map = fromWriter.sourceInformationMap;
                HashMap map2 = toWriter.sourceInformationMap;
                if (map != null && map2 != null) {
                    int size = list.size();
                    for (int i19 = 0; i19 < size; i19++) {
                        p008k1.b bVar2 = listEmptyList.get(i19);
                        t0 t0Var = (t0) map.get(bVar2);
                        if (t0Var != null) {
                            map.remove(bVar2);
                            map2.put(bVar2, t0Var);
                        }
                    }
                }
            }
            int parent2 = toWriter.getParent();
            t0 t0VarG1 = toWriter.g1(parent);
            if (t0VarG1 != null) {
                int iO2 = parent2 + 1;
                int currentGroup2 = toWriter.getCurrentGroup();
                int i20 = -1;
                while (iO2 < currentGroup2) {
                    i20 = iO2;
                    iO2 = g3.o(toWriter.groups, iO2) + iO2;
                }
                t0VarG1.b(toWriter, i20, currentGroup2);
            }
            int iH0 = fromWriter.H0(fromIndex);
            if (removeSourceGroup) {
                if (updateFromCursor) {
                    boolean z6 = iH0 >= 0;
                    if (z6) {
                        fromWriter.i1();
                        fromWriter.A(iH0 - fromWriter.getCurrentGroup());
                        fromWriter.i1();
                    }
                    fromWriter.A(fromIndex - fromWriter.getCurrentGroup());
                    boolean zO0 = fromWriter.O0();
                    if (z6) {
                        fromWriter.Z0();
                        fromWriter.R();
                        fromWriter.Z0();
                        fromWriter.R();
                    }
                    zP0 = zO0;
                } else {
                    zP0 = fromWriter.P0(fromIndex, iK0);
                    fromWriter.Q0(iN, i7, fromIndex - 1);
                }
            }
            if (zP0) {
                d.v("Unexpectedly removed anchors");
            }
            int i21 = toWriter.nodeCount;
            int i22 = iArr3[i8 + 1];
            toWriter.nodeCount = i21 + ((1073741824 & i22) == 0 ? i22 & 67108863 : 1);
            if (updateToCursor) {
                toWriter.currentGroup = i11;
                toWriter.currentSlot = i9 + i7;
            }
            if (zK) {
                toWriter.r1(parent);
            }
            return listEmptyList;
        }

        static /* synthetic */ List c(Companion companion, SlotWriter slotWriter, int i6, SlotWriter slotWriter2, boolean z6, boolean z7, boolean z8, int i7, Object obj) {
            if ((i7 & 32) != 0) {
                z8 = true;
            }
            return companion.b(slotWriter, i6, slotWriter2, z6, z7, z8);
        }

        private Companion() {
        }
    }

    public SlotWriter(t tVar) {
        this.table = tVar;
        this.groups = tVar.getGroups();
        this.slots = tVar.getSlots();
        this.anchors = tVar.m();
        this.sourceInformationMap = tVar.t();
        this.calledByMap = tVar.n();
        this.groupGapStart = tVar.getGroupsSize();
        this.groupGapLen = (this.groups.length / 5) - tVar.getGroupsSize();
        this.slotsGapStart = tVar.getSlotsSize();
        this.slotsGapLen = this.slots.length - tVar.getSlotsSize();
        this.slotsGapOwner = tVar.getGroupsSize();
        this.currentGroupEnd = tVar.getGroupsSize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B0(int index, int group) {
        int i6 = this.slotsGapLen;
        int i7 = this.slotsGapStart;
        int i8 = this.slotsGapOwner;
        if (i7 != index) {
            Object[] objArr = this.slots;
            if (index < i7) {
                System.arraycopy(objArr, index, objArr, index + i6, i7 - index);
            } else {
                int i9 = i7 + i6;
                System.arraycopy(objArr, i9, objArr, i7, (index + i6) - i9);
            }
        }
        int iMin = Math.min(group + 1, e0());
        if (i8 != iMin) {
            int length = this.slots.length - i6;
            if (iMin < i8) {
                int iH0 = h0(iMin);
                int iH1 = h0(i8);
                int i10 = this.groupGapStart;
                while (iH0 < iH1) {
                    int i11 = (iH0 * 5) + 4;
                    int i12 = this.groups[i11];
                    if (!(i12 >= 0)) {
                        d.v("Unexpected anchor value, expected a positive anchor");
                    }
                    this.groups[i11] = -((length - i12) + 1);
                    iH0++;
                    if (iH0 == i10) {
                        iH0 += this.groupGapLen;
                    }
                }
            } else {
                int iH2 = h0(i8);
                int iH3 = h0(iMin);
                while (iH2 < iH3) {
                    int i13 = (iH2 * 5) + 4;
                    int i14 = this.groups[i13];
                    if (!(i14 < 0)) {
                        d.v("Unexpected anchor value, expected a negative anchor");
                    }
                    this.groups[i13] = i14 + length + 1;
                    iH2++;
                    if (iH2 == this.groupGapStart) {
                        iH2 += this.groupGapLen;
                    }
                }
            }
            this.slotsGapOwner = iMin;
        }
        this.slotsGapStart = index;
    }

    private final int E(int[] iArr, int i6) {
        return O(iArr, i6) + Integer.bitCount(iArr[(i6 * 5) + 1] >> 29);
    }

    private final boolean G(int group) {
        int iK0 = group + 1;
        int iK1 = group + k0(group);
        while (iK0 < iK1) {
            if ((this.groups[(h0(iK0) * 5) + 1] & 201326592) != 0) {
                return true;
            }
            iK0 += k0(iK0);
        }
        return false;
    }

    private final int G0(int[] iArr, int i6) {
        return O(iArr, i6);
    }

    private final void I() {
        int i6 = this.slotsGapStart;
        ArraysKt.fill(this.slots, (Object) null, i6, this.slotsGapLen + i6);
    }

    private final int I0(int[] iArr, int i6) {
        return J0(iArr[(h0(i6) * 5) + 2]);
    }

    private final int J0(int index) {
        return index > -2 ? index : (e0() + index) - (-2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean K(int group) {
        return group >= 0 && (this.groups[(h0(group) * 5) + 1] & 201326592) != 0;
    }

    private final int K0(int index, int gapStart) {
        return index < gapStart ? index : -((e0() - index) + 2);
    }

    private final boolean L(int group) {
        return group >= 0 && (this.groups[(h0(group) * 5) + 1] & 67108864) != 0;
    }

    private final Object L0(Object value) {
        Object objX0 = X0();
        W0(value);
        return objX0;
    }

    private final int M(int anchor, int gapLen, int capacity) {
        return anchor < 0 ? (capacity - gapLen) + anchor + 1 : anchor;
    }

    private final void M0() {
        androidx.collection.i0 i0Var = this.pendingRecalculateMarks;
        if (i0Var != null) {
            while (e2.d(i0Var)) {
                s1(e2.f(i0Var), i0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int N(int index) {
        return O(this.groups, h0(index));
    }

    private final boolean N0(int gapStart, int size, HashMap<p008k1.b, t0> sourceInformationMap) {
        int i6 = size + gapStart;
        int iQ = g3.q(this.anchors, i6, X() - this.groupGapLen);
        if (iQ >= this.anchors.size()) {
            iQ--;
        }
        int i7 = iQ + 1;
        int i8 = 0;
        while (iQ >= 0) {
            p008k1.b bVar = this.anchors.get(iQ);
            int iC = C(bVar);
            if (iC < gapStart) {
                break;
            }
            if (iC < i6) {
                bVar.c(Integer.MIN_VALUE);
                if (sourceInformationMap != null) {
                    sourceInformationMap.remove(bVar);
                }
                if (i8 == 0) {
                    i8 = iQ + 1;
                }
                i7 = iQ;
            }
            iQ--;
        }
        boolean z6 = i7 < i8;
        if (z6) {
            this.anchors.subList(i7, i8).clear();
        }
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int O(int[] iArr, int i6) {
        return i6 >= X() ? this.slots.length - this.slotsGapLen : M(iArr[(i6 * 5) + 4], this.slotsGapLen, this.slots.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int P(int dataIndex) {
        return dataIndex + (this.slotsGapLen * (dataIndex < this.slotsGapStart ? 0 : 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean P0(int start, int len) {
        boolean zN0 = false;
        if (len > 0) {
            ArrayList<p008k1.b> arrayList = this.anchors;
            z0(start);
            zN0 = arrayList.isEmpty() ? false : N0(start, len, this.sourceInformationMap);
            this.groupGapStart = start;
            this.groupGapLen += len;
            int i6 = this.slotsGapOwner;
            if (i6 > start) {
                this.slotsGapOwner = Math.max(start, i6 - len);
            }
            int i7 = this.currentGroupEnd;
            if (i7 >= this.groupGapStart) {
                this.currentGroupEnd = i7 - len;
            }
            int i8 = this.parent;
            if (L(i8)) {
                r1(i8);
            }
        }
        return zN0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Q(int index, int gapStart, int gapLen, int capacity) {
        return index > gapStart ? -(((capacity - gapLen) - index) + 1) : index;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0(int start, int len, int group) {
        if (len > 0) {
            int i6 = this.slotsGapLen;
            int i7 = start + len;
            B0(i7, group);
            this.slotsGapStart = start;
            this.slotsGapLen = i6 + len;
            ArraysKt.fill(this.slots, (Object) null, start, i7);
            int i8 = this.currentSlotEnd;
            if (i8 >= start) {
                this.currentSlotEnd = i8 - len;
            }
        }
    }

    private final int S0() {
        int iX = (X() - this.groupGapLen) - this.endStack.g();
        this.currentGroupEnd = iX;
        return iX;
    }

    private final void T0() {
        this.endStack.h((X() - this.groupGapLen) - this.currentGroupEnd);
    }

    private final void V(int parent, int endGroup, int firstChild) {
        int iK0 = K0(parent, this.groupGapStart);
        while (firstChild < endGroup) {
            this.groups[(h0(firstChild) * 5) + 2] = iK0;
            int iO = g3.o(this.groups, h0(firstChild)) + firstChild;
            V(firstChild, iO, firstChild + 1);
            firstChild = iO;
        }
    }

    private final int X() {
        return this.groups.length / 5;
    }

    private final int c1(int[] iArr, int i6) {
        return i6 >= X() ? this.slots.length - this.slotsGapLen : M(g3.t(iArr, i6), this.slotsGapLen, this.slots.length);
    }

    private final int h0(int index) {
        return index + (this.groupGapLen * (index < this.groupGapStart ? 0 : 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    private final void k1(int key, Object objectKey, boolean isNode, Object aux) {
        int iO;
        t0 t0VarG1;
        int i6 = this.parent;
        Object[] objArr = this.insertCount > 0;
        this.nodeCountStack.h(this.nodeCount);
        if (objArr == true) {
            int i7 = this.currentGroup;
            int iO2 = O(this.groups, h0(i7));
            p0(1);
            this.currentSlot = iO2;
            this.currentSlotEnd = iO2;
            int iH0 = h0(i7);
            Composer.Companion companion = Composer.INSTANCE;
            ?? r12 = objectKey != companion.a() ? 1 : 0;
            ?? r13 = (isNode || aux == companion.a()) ? 0 : 1;
            int iQ = Q(iO2, this.slotsGapStart, this.slotsGapLen, this.slots.length);
            if (iQ >= 0 && this.slotsGapOwner < i7) {
                iQ = -(((this.slots.length - this.slotsGapLen) - iQ) + 1);
            }
            g3.p(this.groups, iH0, key, isNode, r12, r13, this.parent, iQ);
            int i8 = (isNode ? 1 : 0) + r12 + r13;
            if (i8 > 0) {
                q0(i8, i7);
                Object[] objArr2 = this.slots;
                int i9 = this.currentSlot;
                if (isNode) {
                    objArr2[i9] = aux;
                    i9++;
                }
                if (r12 != 0) {
                    objArr2[i9] = objectKey;
                    i9++;
                }
                if (r13 != 0) {
                    objArr2[i9] = aux;
                    i9++;
                }
                this.currentSlot = i9;
            }
            this.nodeCount = 0;
            iO = i7 + 1;
            this.parent = i7;
            this.currentGroup = iO;
            if (i6 >= 0 && (t0VarG1 = g1(i6)) != null) {
                t0VarG1.m(this, i7);
            }
        } else {
            this.startStack.h(i6);
            T0();
            int i10 = this.currentGroup;
            int iH1 = h0(i10);
            if (!Intrinsics.areEqual(aux, Composer.INSTANCE.a())) {
                if (isNode) {
                    u1(aux);
                } else {
                    q1(aux);
                }
            }
            this.currentSlot = c1(this.groups, iH1);
            this.currentSlotEnd = O(this.groups, h0(this.currentGroup + 1));
            int[] iArr = this.groups;
            this.nodeCount = iArr[(iH1 * 5) + 1] & 67108863;
            this.parent = i10;
            this.currentGroup = i10 + 1;
            iO = i10 + g3.o(iArr, iH1);
        }
        this.currentGroupEnd = iO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p0(int size) {
        if (size > 0) {
            int i6 = this.currentGroup;
            z0(i6);
            int i7 = this.groupGapStart;
            int i8 = this.groupGapLen;
            int[] iArr = this.groups;
            int length = iArr.length / 5;
            int i9 = length - i8;
            if (i8 < size) {
                int iMax = Math.max(Math.max(length * 2, i9 + size), 32);
                int[] iArr2 = new int[iMax * 5];
                int i10 = iMax - i9;
                ArraysKt.copyInto(iArr, iArr2, 0, 0, i7 * 5);
                ArraysKt.copyInto(iArr, iArr2, (i7 + i10) * 5, (i8 + i7) * 5, length * 5);
                this.groups = iArr2;
                i8 = i10;
            }
            int i11 = this.currentGroupEnd;
            if (i11 >= i7) {
                this.currentGroupEnd = i11 + size;
            }
            int i12 = i7 + size;
            this.groupGapStart = i12;
            this.groupGapLen = i8 - size;
            int iQ = Q(i9 > 0 ? N(i6 + size) : 0, this.slotsGapOwner >= i7 ? this.slotsGapStart : 0, this.slotsGapLen, this.slots.length);
            for (int i13 = i7; i13 < i12; i13++) {
                this.groups[(i13 * 5) + 4] = iQ;
            }
            int i14 = this.slotsGapOwner;
            if (i14 >= i7) {
                this.slotsGapOwner = i14 + size;
            }
        }
    }

    private final void p1(int previousGapStart, int newGapStart) {
        p008k1.b bVar;
        int iA;
        p008k1.b bVar2;
        int iA2;
        int i6;
        int iX = X() - this.groupGapLen;
        if (previousGapStart >= newGapStart) {
            for (int iQ = g3.q(this.anchors, newGapStart, iX); iQ < this.anchors.size() && (iA = (bVar = this.anchors.get(iQ)).getLocation()) >= 0; iQ++) {
                bVar.c(-(iX - iA));
            }
            return;
        }
        for (int iQ2 = g3.q(this.anchors, previousGapStart, iX); iQ2 < this.anchors.size() && (iA2 = (bVar2 = this.anchors.get(iQ2)).getLocation()) < 0 && (i6 = iA2 + iX) < newGapStart; iQ2++) {
            bVar2.c(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0(int size, int group) {
        if (size > 0) {
            B0(this.currentSlot, group);
            int i6 = this.slotsGapStart;
            int i7 = this.slotsGapLen;
            if (i7 < size) {
                Object[] objArr = this.slots;
                int length = objArr.length;
                int i8 = length - i7;
                int iMax = Math.max(Math.max(length * 2, i8 + size), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i9 = 0; i9 < iMax; i9++) {
                    objArr2[i9] = null;
                }
                int i10 = iMax - i8;
                int i11 = i7 + i6;
                System.arraycopy(objArr, 0, objArr2, 0, i6);
                System.arraycopy(objArr, i11, objArr2, i6 + i10, length - i11);
                this.slots = objArr2;
                i7 = i10;
            }
            int i12 = this.currentSlotEnd;
            if (i12 >= i6) {
                this.currentSlotEnd = i12 + size;
            }
            this.slotsGapStart = i6 + size;
            this.slotsGapLen = i7 - size;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r1(int group) {
        if (group >= 0) {
            androidx.collection.i0 i0VarC = this.pendingRecalculateMarks;
            if (i0VarC == null) {
                i0VarC = e2.c(null, 1, null);
                this.pendingRecalculateMarks = i0VarC;
            }
            e2.a(i0VarC, group);
        }
    }

    private final void s1(int group, androidx.collection.i0 set) {
        int iH0 = h0(group);
        boolean zG = G(group);
        int[] iArr = this.groups;
        if (((iArr[(iH0 * 5) + 1] & 67108864) != 0) != zG) {
            g3.v(iArr, iH0, zG);
            int iH1 = H0(group);
            if (iH1 >= 0) {
                e2.a(set, iH1);
            }
        }
    }

    private final void t1(int[] iArr, int i6, int i7) {
        iArr[(i6 * 5) + 4] = Q(i7, this.slotsGapStart, this.slotsGapLen, this.slots.length);
    }

    public static /* synthetic */ void v0(SlotWriter slotWriter, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = slotWriter.parent;
        }
        slotWriter.u0(i6);
    }

    private final void w0(int originalLocation, int newLocation, int size) {
        p008k1.b bVar;
        int iC;
        int i6 = size + originalLocation;
        int iE0 = e0();
        int iQ = g3.q(this.anchors, originalLocation, iE0);
        ArrayList arrayList = new ArrayList();
        if (iQ >= 0) {
            while (iQ < this.anchors.size() && (iC = C((bVar = this.anchors.get(iQ)))) >= originalLocation && iC < i6) {
                arrayList.add(bVar);
                this.anchors.remove(iQ);
            }
        }
        int i7 = newLocation - originalLocation;
        int size2 = arrayList.size();
        for (int i8 = 0; i8 < size2; i8++) {
            p008k1.b bVar2 = (p008k1.b) arrayList.get(i8);
            int iC2 = C(bVar2) + i7;
            if (iC2 >= this.groupGapStart) {
                bVar2.c(-(iE0 - iC2));
            } else {
                bVar2.c(iC2);
            }
            this.anchors.add(g3.q(this.anchors, iC2, iE0), bVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    private final void w1(int index, Object value) {
        boolean z6;
        int iH0 = h0(index);
        int[] iArr = this.groups;
        if (iH0 < iArr.length) {
            z6 = (iArr[(iH0 * 5) + 1] & 1073741824) != 0;
        }
        if (!z6) {
            d.v("Updating the node of a group at " + index + " that was not created with as a node group");
        }
        this.slots[P(G0(this.groups, iH0))] = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0(int index) {
        int i6 = this.groupGapLen;
        int i7 = this.groupGapStart;
        if (i7 != index) {
            if (!this.anchors.isEmpty()) {
                p1(i7, index);
            }
            if (i6 > 0) {
                int[] iArr = this.groups;
                int i8 = index * 5;
                int i9 = i6 * 5;
                int i10 = i7 * 5;
                if (index < i7) {
                    ArraysKt.copyInto(iArr, iArr, i9 + i8, i8, i10);
                } else {
                    ArraysKt.copyInto(iArr, iArr, i10, i10 + i9, i8 + i9);
                }
            }
            if (index < i7) {
                i7 = index + i6;
            }
            int iX = X();
            if (!(i7 < iX)) {
                d.v("Check failed");
            }
            while (i7 < iX) {
                int i11 = (i7 * 5) + 2;
                int i12 = this.groups[i11];
                int iK0 = K0(J0(i12), index);
                if (iK0 != i12) {
                    this.groups[i11] = iK0;
                }
                i7++;
                if (i7 == index) {
                    i7 += i6;
                }
            }
        }
        this.groupGapStart = index;
    }

    public final void A(int amount) {
        boolean z6 = false;
        if (!(amount >= 0)) {
            d.v("Cannot seek backwards");
        }
        if (!(this.insertCount <= 0)) {
            b2.b("Cannot call seek() while inserting");
        }
        if (amount == 0) {
            return;
        }
        int i6 = this.currentGroup + amount;
        if (i6 >= this.parent && i6 <= this.currentGroupEnd) {
            z6 = true;
        }
        if (!z6) {
            d.v("Cannot seek outside the current group (" + this.parent + '-' + this.currentGroupEnd + ')');
        }
        this.currentGroup = i6;
        int iO = O(this.groups, h0(i6));
        this.currentSlot = iO;
        this.currentSlotEnd = iO;
    }

    public final List<p008k1.b> A0(int offset, t table, int index) {
        if (!(this.insertCount <= 0 && k0(this.currentGroup + offset) == 1)) {
            d.v("Check failed");
        }
        int i6 = this.currentGroup;
        int i7 = this.currentSlot;
        int i8 = this.currentSlotEnd;
        A(offset);
        i1();
        F();
        SlotWriter slotWriterA = table.A();
        try {
            List<p008k1.b> listC = Companion.c(INSTANCE, slotWriterA, index, this, false, true, false, 32, null);
            slotWriterA.J(true);
            S();
            R();
            this.currentGroup = i6;
            this.currentSlot = i7;
            this.currentSlotEnd = i8;
            return listC;
        } catch (Throwable th) {
            slotWriterA.J(false);
            throw th;
        }
    }

    public final p008k1.b B(int index) {
        ArrayList<p008k1.b> arrayList = this.anchors;
        int iS = g3.s(arrayList, index, e0());
        if (iS >= 0) {
            return arrayList.get(iS);
        }
        if (index > this.groupGapStart) {
            index = -(e0() - index);
        }
        p008k1.b bVar = new p008k1.b(index);
        arrayList.add(-(iS + 1), bVar);
        return bVar;
    }

    public final int C(p008k1.b anchor) {
        int iA = anchor.getLocation();
        return iA < 0 ? e0() + iA : iA;
    }

    public final List<p008k1.b> C0(p008k1.b anchor, int offset, SlotWriter writer) {
        if (!(writer.insertCount > 0)) {
            d.v("Check failed");
        }
        if (!(this.insertCount == 0)) {
            d.v("Check failed");
        }
        if (!anchor.b()) {
            d.v("Check failed");
        }
        int iC = C(anchor) + offset;
        int i6 = this.currentGroup;
        if (!(i6 <= iC && iC < this.currentGroupEnd)) {
            d.v("Check failed");
        }
        int iH0 = H0(iC);
        int iK0 = k0(iC);
        int iF0 = t0(iC) ? 1 : F0(iC);
        List<p008k1.b> listC = Companion.c(INSTANCE, this, iC, writer, false, false, false, 32, null);
        r1(iH0);
        boolean z6 = iF0 > 0;
        while (iH0 >= i6) {
            int iH1 = h0(iH0);
            int[] iArr = this.groups;
            g3.w(iArr, iH1, g3.o(iArr, iH1) - iK0);
            if (z6) {
                int[] iArr2 = this.groups;
                int i7 = iArr2[(iH1 * 5) + 1];
                if ((1073741824 & i7) != 0) {
                    z6 = false;
                } else {
                    g3.y(iArr2, iH1, (i7 & 67108863) - iF0);
                }
            }
            iH0 = H0(iH0);
        }
        if (z6) {
            if (!(this.nodeCount >= iF0)) {
                d.v("Check failed");
            }
            this.nodeCount -= iF0;
        }
        return listC;
    }

    public final void D(p008k1.b anchor, Object value) {
        if (!(this.insertCount == 0)) {
            d.v("Can only append a slot if not current inserting");
        }
        int i6 = this.currentSlot;
        int i7 = this.currentSlotEnd;
        int iC = C(anchor);
        int iO = O(this.groups, h0(iC + 1));
        this.currentSlot = iO;
        this.currentSlotEnd = iO;
        q0(1, iC);
        if (i6 >= iO) {
            i6++;
            i7++;
        }
        this.slots[iO] = value;
        this.currentSlot = i6;
        this.currentSlotEnd = i7;
    }

    public final Object D0(int index) {
        int iH0 = h0(index);
        int[] iArr = this.groups;
        if ((iArr[(iH0 * 5) + 1] & 1073741824) != 0) {
            return this.slots[P(G0(iArr, iH0))];
        }
        return null;
    }

    public final Object E0(p008k1.b anchor) {
        return D0(anchor.e(this));
    }

    public final void F() {
        int i6 = this.insertCount;
        this.insertCount = i6 + 1;
        if (i6 == 0) {
            T0();
        }
    }

    public final int F0(int index) {
        return this.groups[(h0(index) * 5) + 1] & 67108863;
    }

    public final Object H(int slotIndex) {
        int iP = P(slotIndex);
        Object[] objArr = this.slots;
        Object obj = objArr[iP];
        objArr[iP] = Composer.INSTANCE.a();
        return obj;
    }

    public final int H0(int index) {
        return I0(this.groups, index);
    }

    public final void J(boolean normalClose) {
        this.closed = true;
        if (normalClose && this.startStack.tos == 0) {
            z0(e0());
            B0(this.slots.length - this.slotsGapLen, this.groupGapStart);
            I();
            M0();
        }
        this.table.g(this, this.groups, this.groupGapStart, this.slots, this.slotsGapStart, this.anchors, this.sourceInformationMap, this.calledByMap);
    }

    public final boolean O0() {
        p008k1.b bVarN1;
        if (!(this.insertCount == 0)) {
            d.v("Cannot remove group while inserting");
        }
        int i6 = this.currentGroup;
        int i7 = this.currentSlot;
        int iO = O(this.groups, h0(i6));
        int iY0 = Y0();
        t0 t0VarG1 = g1(this.parent);
        if (t0VarG1 != null && (bVarN1 = n1(i6)) != null) {
            t0VarG1.k(bVarN1);
        }
        androidx.collection.i0 i0Var = this.pendingRecalculateMarks;
        if (i0Var != null) {
            while (e2.d(i0Var) && e2.e(i0Var) >= i6) {
                e2.f(i0Var);
            }
        }
        boolean zP0 = P0(i6, this.currentGroup - i6);
        Q0(iO, this.currentSlot - iO, i6 - 1);
        this.currentGroup = i6;
        this.currentSlot = i7;
        this.nodeCount -= iY0;
        return zP0;
    }

    public final int R() {
        q0<Object> q0VarB;
        boolean z6 = this.insertCount > 0;
        int i6 = this.currentGroup;
        int i7 = this.currentGroupEnd;
        int i8 = this.parent;
        int iH0 = h0(i8);
        int i9 = this.nodeCount;
        int i10 = i6 - i8;
        int i11 = (iH0 * 5) + 1;
        boolean z7 = (this.groups[i11] & 1073741824) != 0;
        if (z6) {
            androidx.collection.j0<q0<Object>> j0Var = this.deferredSlotWrites;
            if (j0Var != null && (q0VarB = j0Var.b(i8)) != null) {
                Object[] objArr = q0VarB.content;
                int i12 = q0VarB._size;
                for (int i13 = 0; i13 < i12; i13++) {
                    L0(objArr[i13]);
                }
                j0Var.o(i8);
            }
            g3.w(this.groups, iH0, i10);
            g3.y(this.groups, iH0, i9);
            this.nodeCount = this.nodeCountStack.g() + (z7 ? 1 : i9);
            int iI0 = I0(this.groups, i8);
            this.parent = iI0;
            int iE0 = iI0 < 0 ? e0() : h0(iI0 + 1);
            int iO = iE0 >= 0 ? O(this.groups, iE0) : 0;
            this.currentSlot = iO;
            this.currentSlotEnd = iO;
            return i9;
        }
        if (!(i6 == i7)) {
            d.v("Expected to be at the end of a group");
        }
        int iO2 = g3.o(this.groups, iH0);
        int[] iArr = this.groups;
        int i14 = iArr[i11] & 67108863;
        g3.w(iArr, iH0, i10);
        g3.y(this.groups, iH0, i9);
        int iG = this.startStack.g();
        S0();
        this.parent = iG;
        int iI1 = I0(this.groups, i8);
        int iG2 = this.nodeCountStack.g();
        this.nodeCount = iG2;
        if (iI1 == iG) {
            this.nodeCount = iG2 + (z7 ? 0 : i9 - i14);
            return i9;
        }
        int i15 = i10 - iO2;
        int i16 = z7 ? 0 : i9 - i14;
        if (i15 != 0 || i16 != 0) {
            while (iI1 != 0 && iI1 != iG && (i16 != 0 || i15 != 0)) {
                int iH1 = h0(iI1);
                if (i15 != 0) {
                    g3.w(this.groups, iH1, g3.o(this.groups, iH1) + i15);
                }
                if (i16 != 0) {
                    int[] iArr2 = this.groups;
                    g3.y(iArr2, iH1, (iArr2[(iH1 * 5) + 1] & 67108863) + i16);
                }
                int[] iArr3 = this.groups;
                if ((iArr3[(iH1 * 5) + 1] & 1073741824) != 0) {
                    i16 = 0;
                }
                iI1 = I0(iArr3, iI1);
            }
        }
        this.nodeCount += i16;
        return i9;
    }

    public final void R0() {
        if (!(this.insertCount == 0)) {
            d.v("Cannot reset when inserting");
        }
        M0();
        this.currentGroup = 0;
        this.currentGroupEnd = X() - this.groupGapLen;
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
        this.nodeCount = 0;
    }

    public final void S() {
        if (!(this.insertCount > 0)) {
            b2.b("Unbalanced begin/end insert");
        }
        int i6 = this.insertCount - 1;
        this.insertCount = i6;
        if (i6 == 0) {
            if (!(this.nodeCountStack.tos == this.startStack.tos)) {
                d.v("startGroup/endGroup mismatch while inserting");
            }
            S0();
        }
    }

    public final void T(int index) {
        boolean z6 = false;
        if (!(this.insertCount <= 0)) {
            d.v("Cannot call ensureStarted() while inserting");
        }
        int i6 = this.parent;
        if (i6 != index) {
            if (index >= i6 && index < this.currentGroupEnd) {
                z6 = true;
            }
            if (!z6) {
                d.v("Started group at " + index + " must be a subgroup of the group at " + i6);
            }
            int i7 = this.currentGroup;
            int i8 = this.currentSlot;
            int i9 = this.currentSlotEnd;
            this.currentGroup = index;
            i1();
            this.currentGroup = i7;
            this.currentSlot = i8;
            this.currentSlotEnd = i9;
        }
    }

    public final void U(p008k1.b anchor) {
        T(anchor.e(this));
    }

    public final void U0(p008k1.b anchor) {
        A(anchor.e(this) - this.currentGroup);
    }

    public final Object V0(int group, int index, Object value) {
        int iP = P(d1(group, index));
        Object[] objArr = this.slots;
        Object obj = objArr[iP];
        objArr[iP] = value;
        return obj;
    }

    public final void W(int group, Function2<? super Integer, Object, Unit> block) {
        int i6;
        int i7;
        p008k1.b bVarA;
        int iH0 = H0(group);
        int iE0 = e0();
        int iK0 = k0(group) + group;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i8 = group;
        androidx.collection.k0 k0VarB = null;
        androidx.collection.i0 i0Var = null;
        while (i8 < iK0) {
            int iN = N(i8);
            int i9 = i8 + 1;
            int iN2 = N(i9);
            while (true) {
                i6 = 0;
                if (iN >= iN2) {
                    break;
                }
                Object obj = this.slots[P(iN)];
                if ((obj instanceof y2) && (bVarA = ((y2) obj).getAfter()) != null && bVarA.b()) {
                    int iC = C(bVarA);
                    if (k0VarB == null) {
                        k0VarB = androidx.collection.u.b();
                    }
                    if (i0Var == null) {
                        i0Var = new androidx.collection.i0(i6, 1, defaultConstructorMarker);
                    }
                    k0VarB.g(iC);
                    i0Var.k(iC);
                    i0Var.k(iN);
                } else {
                    block.invoke(Integer.valueOf(iN), obj);
                }
                iN++;
            }
            int iH1 = i9 < iE0 ? H0(i9) : -1;
            if (iH1 != i8) {
                while (true) {
                    if (i0Var == null || k0VarB == null || !k0VarB.s(i8)) {
                        i7 = iE0;
                    } else {
                        int i10 = i0Var._size;
                        int i11 = i10 / 2;
                        int i12 = i6;
                        int i13 = i12;
                        while (i13 < i11) {
                            int i14 = i13 * 2;
                            int i15 = iE0;
                            int iE = i0Var.e(i14);
                            if (iE == i8) {
                                int iE2 = i0Var.e(i14 + 1);
                                block.invoke(Integer.valueOf(iE2), this.slots[P(iE2)]);
                            } else if (i14 != i12) {
                                int i16 = i12 + 1;
                                i0Var.r(i12, iE);
                                i12 += 2;
                                i0Var.r(i16, i0Var.e(i14 + 1));
                            } else {
                                i12 += 2;
                            }
                            i13++;
                            block = block;
                            iE0 = i15;
                        }
                        i7 = iE0;
                        if (i12 != i10) {
                            i0Var.q(i12, i10);
                        }
                    }
                    if (i8 == group || iH0 == iH1) {
                        break;
                    }
                    i8 = iH0;
                    iE0 = i7;
                    i6 = 0;
                    iH0 = H0(iH0);
                    block = block;
                }
            } else {
                i7 = iE0;
            }
            iH0 = iH1;
            i8 = i9;
            iE0 = i7;
            defaultConstructorMarker = null;
        }
    }

    public final void W0(Object value) {
        if (!(this.currentSlot <= this.currentSlotEnd)) {
            d.v("Writing to an invalid slot");
        }
        this.slots[P(this.currentSlot - 1)] = value;
    }

    public final Object X0() {
        if (this.insertCount > 0) {
            q0(1, this.parent);
        }
        Object[] objArr = this.slots;
        int i6 = this.currentSlot;
        this.currentSlot = i6 + 1;
        return objArr[P(i6)];
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    public final int Y0() {
        int iH0 = h0(this.currentGroup);
        int iO = this.currentGroup + g3.o(this.groups, iH0);
        this.currentGroup = iO;
        this.currentSlot = O(this.groups, h0(iO));
        int i6 = this.groups[(iH0 * 5) + 1];
        if ((1073741824 & i6) != 0) {
            return 1;
        }
        return i6 & 67108863;
    }

    public final boolean Z() {
        return this.calledByMap != null;
    }

    public final void Z0() {
        int i6 = this.currentGroupEnd;
        this.currentGroup = i6;
        this.currentSlot = O(this.groups, h0(i6));
    }

    public final boolean a0() {
        return this.sourceInformationMap != null;
    }

    public final Object a1(int groupIndex, int index) {
        int iC1 = c1(this.groups, h0(groupIndex));
        int iO = O(this.groups, h0(groupIndex + 1));
        int i6 = index + iC1;
        if (iC1 > i6 || i6 >= iO) {
            return Composer.INSTANCE.a();
        }
        return this.slots[P(i6)];
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final int getCurrentGroup() {
        return this.currentGroup;
    }

    public final Object b1(p008k1.b anchor, int index) {
        return a1(C(anchor), index);
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final int getCurrentGroupEnd() {
        return this.currentGroupEnd;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final int getParent() {
        return this.parent;
    }

    public final int d1(int group, int index) {
        int iC1 = c1(this.groups, h0(group));
        int i6 = iC1 + index;
        if (!(i6 >= iC1 && i6 < O(this.groups, h0(group + 1)))) {
            d.v("Write to an invalid slot index " + index + " for group " + group);
        }
        return i6;
    }

    public final int e0() {
        return X() - this.groupGapLen;
    }

    public final int e1(int groupIndex) {
        return O(this.groups, h0(groupIndex + 1));
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public final t getTable() {
        return this.table;
    }

    public final int f1(int groupIndex) {
        return c1(this.groups, h0(groupIndex));
    }

    public final Object g0(int index) {
        int iH0 = h0(index);
        int[] iArr = this.groups;
        return (iArr[(iH0 * 5) + 1] & 268435456) != 0 ? this.slots[E(iArr, iH0)] : Composer.INSTANCE.a();
    }

    public final t0 g1(int group) {
        p008k1.b bVarN1;
        HashMap<p008k1.b, t0> map = this.sourceInformationMap;
        if (map == null || (bVarN1 = n1(group)) == null) {
            return null;
        }
        return map.get(bVarN1);
    }

    public final void h1(int key, Object objectKey, Object aux) {
        k1(key, objectKey, false, aux);
    }

    public final int i0(int index) {
        return this.groups[h0(index) * 5];
    }

    public final void i1() {
        if (!(this.insertCount == 0)) {
            d.v("Key must be supplied when inserting");
        }
        Composer.Companion companion = Composer.INSTANCE;
        k1(0, companion.a(), false, companion.a());
    }

    public final Object j0(int index) {
        int iH0 = h0(index);
        int[] iArr = this.groups;
        if ((iArr[(iH0 * 5) + 1] & 536870912) != 0) {
            return this.slots[g3.r(iArr, iH0)];
        }
        return null;
    }

    public final void j1(int key, Object dataKey) {
        k1(key, dataKey, false, Composer.INSTANCE.a());
    }

    public final int k0(int index) {
        return g3.o(this.groups, h0(index));
    }

    public final int l0(int group) {
        q0<Object> q0VarB;
        int iF1 = this.currentSlot - f1(group);
        androidx.collection.j0<q0<Object>> j0Var = this.deferredSlotWrites;
        return iF1 + ((j0Var == null || (q0VarB = j0Var.b(group)) == null) ? 0 : q0VarB.get_size());
    }

    public final void l1(int key, Object objectKey) {
        k1(key, objectKey, true, Composer.INSTANCE.a());
    }

    public final boolean m0(int index) {
        return n0(index, this.currentGroup);
    }

    public final void m1(int count) {
        if (!(count > 0)) {
            d.v("Check failed");
        }
        int i6 = this.parent;
        int iC1 = c1(this.groups, h0(i6));
        int iO = O(this.groups, h0(i6 + 1)) - count;
        if (!(iO >= iC1)) {
            d.v("Check failed");
        }
        Q0(iO, count, i6);
        int i7 = this.currentSlot;
        if (i7 >= iC1) {
            this.currentSlot = i7 - count;
        }
    }

    public final boolean n0(int index, int group) {
        int iB;
        int iX;
        if (group == this.parent) {
            iX = this.currentGroupEnd;
        } else if (group <= this.startStack.f(0) && (iB = this.startStack.b(group)) >= 0) {
            iX = (X() - this.groupGapLen) - this.endStack.d(iB);
        } else {
            int iK0 = k0(group);
            iX = iK0 + group;
        }
        return index > group && index < iX;
    }

    public final p008k1.b n1(int group) {
        if (group < 0 || group >= e0()) {
            return null;
        }
        return g3.n(this.anchors, group, e0());
    }

    public final boolean o0(int index) {
        int i6 = this.parent;
        if (index <= i6 || index >= this.currentGroupEnd) {
            return i6 == 0 && index == 0;
        }
        return true;
    }

    public final Object o1(Object value) {
        if (this.insertCount <= 0 || this.currentSlot == this.slotsGapStart) {
            return L0(value);
        }
        androidx.collection.j0<q0<Object>> j0Var = this.deferredSlotWrites;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i6 = 1;
        int i7 = 0;
        if (j0Var == null) {
            j0Var = new androidx.collection.j0<>(i7, i6, defaultConstructorMarker);
        }
        this.deferredSlotWrites = j0Var;
        int i8 = this.parent;
        q0<Object> q0VarB = j0Var.b(i8);
        if (q0VarB == null) {
            q0VarB = new q0<>(i7, i6, defaultConstructorMarker);
            j0Var.r(i8, q0VarB);
        }
        q0VarB.n(value);
        return Composer.INSTANCE.a();
    }

    public final void q1(Object value) {
        int iH0 = h0(this.currentGroup);
        if (!((this.groups[(iH0 * 5) + 1] & 268435456) != 0)) {
            d.v("Updating the data of a group that was not created with a data slot");
        }
        this.slots[P(E(this.groups, iH0))] = value;
    }

    public final boolean r0() {
        return this.currentGroup == this.currentGroupEnd;
    }

    public final boolean s0() {
        int i6 = this.currentGroup;
        return i6 < this.currentGroupEnd && (this.groups[(h0(i6) * 5) + 1] & 1073741824) != 0;
    }

    public final boolean t0(int index) {
        return (this.groups[(h0(index) * 5) + 1] & 1073741824) != 0;
    }

    public String toString() {
        return "SlotWriter(current = " + this.currentGroup + " end=" + this.currentGroupEnd + " size = " + e0() + " gap=" + this.groupGapStart + '-' + (this.groupGapStart + this.groupGapLen) + ')';
    }

    public final void u0(int group) {
        int iH0 = h0(group);
        int[] iArr = this.groups;
        int i6 = (iH0 * 5) + 1;
        if ((iArr[i6] & 134217728) != 0) {
            return;
        }
        g3.x(iArr, iH0, true);
        if ((this.groups[i6] & 67108864) != 0) {
            return;
        }
        r1(H0(group));
    }

    public final void u1(Object value) {
        w1(this.currentGroup, value);
    }

    public final void v1(p008k1.b anchor, Object value) {
        w1(anchor.e(this), value);
    }

    public final List<p008k1.b> x0(t table, int index, boolean removeSourceGroup) {
        boolean z6 = false;
        if (!(this.insertCount > 0 ? true : z6)) {
            d.v("Check failed");
        }
        if (index != 0 || this.currentGroup != 0 || this.table.getGroupsSize() != 0 || g3.o(table.getGroups(), index) != table.getGroupsSize()) {
            SlotWriter slotWriterA = table.A();
            try {
                return INSTANCE.b(slotWriterA, index, this, true, true, removeSourceGroup);
            } finally {
                slotWriterA.J(z6);
            }
        }
        int[] iArr = this.groups;
        Object[] objArr = this.slots;
        ArrayList<p008k1.b> arrayList = this.anchors;
        HashMap<p008k1.b, t0> map = this.sourceInformationMap;
        androidx.collection.j0<androidx.collection.k0> j0Var = this.calledByMap;
        int[] groups = table.getGroups();
        int groupsSize = table.getGroupsSize();
        Object[] slots = table.getSlots();
        int slotsSize = table.getSlotsSize();
        HashMap<p008k1.b, t0> mapT = table.t();
        androidx.collection.j0<androidx.collection.k0> j0VarN = table.n();
        this.groups = groups;
        this.slots = slots;
        this.anchors = table.m();
        this.groupGapStart = groupsSize;
        this.groupGapLen = (groups.length / 5) - groupsSize;
        this.slotsGapStart = slotsSize;
        this.slotsGapLen = slots.length - slotsSize;
        this.slotsGapOwner = groupsSize;
        this.sourceInformationMap = mapT;
        this.calledByMap = j0VarN;
        table.C(iArr, 0, objArr, 0, arrayList, map, j0Var);
        return this.anchors;
    }

    public final void x1() {
        this.sourceInformationMap = this.table.t();
        this.calledByMap = this.table.n();
    }

    public final void y0(int offset) {
        boolean z6 = true;
        if (!(this.insertCount == 0)) {
            d.v("Cannot move a group while inserting");
        }
        if (!(offset >= 0)) {
            d.v("Parameter offset is out of bounds");
        }
        if (offset == 0) {
            return;
        }
        int i6 = this.currentGroup;
        int i7 = this.parent;
        int i8 = this.currentGroupEnd;
        int iO = i6;
        for (int i9 = offset; i9 > 0; i9--) {
            iO += g3.o(this.groups, h0(iO));
            if (!(iO <= i8)) {
                d.v("Parameter offset is out of bounds");
            }
        }
        int iO2 = g3.o(this.groups, h0(iO));
        int iO3 = O(this.groups, h0(this.currentGroup));
        int iO4 = O(this.groups, h0(iO));
        int i10 = iO + iO2;
        int iO5 = O(this.groups, h0(i10));
        int i11 = iO5 - iO4;
        q0(i11, Math.max(this.currentGroup - 1, 0));
        p0(iO2);
        int[] iArr = this.groups;
        int iH0 = h0(i10) * 5;
        ArraysKt.copyInto(iArr, iArr, h0(i6) * 5, iH0, (iO2 * 5) + iH0);
        if (i11 > 0) {
            Object[] objArr = this.slots;
            int iP = P(iO4 + i11);
            System.arraycopy(objArr, iP, objArr, iO3, P(iO5 + i11) - iP);
        }
        int i12 = iO4 + i11;
        int i13 = i12 - iO3;
        int i14 = this.slotsGapStart;
        int i15 = this.slotsGapLen;
        int length = this.slots.length;
        int i16 = this.slotsGapOwner;
        int i17 = i6 + iO2;
        int i18 = i6;
        while (i18 < i17) {
            boolean z7 = z6;
            int iH1 = h0(i18);
            int i19 = i18;
            int i20 = i13;
            t1(iArr, iH1, Q(O(iArr, iH1) - i13, i16 < iH1 ? 0 : i14, i15, length));
            i18 = i19 + 1;
            z6 = z7;
            i13 = i20;
        }
        w0(i10, i6, iO2);
        if (P0(i10, iO2)) {
            d.v("Unexpectedly removed anchors");
        }
        V(i7, this.currentGroupEnd, i6);
        if (i11 > 0) {
            Q0(i12, i11, i10 - 1);
        }
    }
}
