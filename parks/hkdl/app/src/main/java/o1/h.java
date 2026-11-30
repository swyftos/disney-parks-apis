package o1;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p008k1.b2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010(\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010*\n\u0002\b\u0012\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B?\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b \u0010!JA\u0010&\u001a\u00020%2\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b&\u0010'JA\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010+J?\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010,\u001a\u00020\n2\u000e\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070-H\u0002¢\u0006\u0004\b/\u00100JG\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00101\u001a\u00020\n2\u0014\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0006H\u0002¢\u0006\u0004\b3\u00104JO\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00101\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0014\u00105\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060-H\u0002¢\u0006\u0004\b6\u00107J1\u00109\u001a\u00020%2\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00108\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0002¢\u0006\u0004\b9\u0010:JI\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J]\u0010D\u001a\u00020%2\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?2\u0006\u00108\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n2\u0016\u00102\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010B\u001a\u00020\n2\u000e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bD\u0010EJW\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010F\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n2\u0016\u00102\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010B\u001a\u00020\n2\u000e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bG\u0010HJm\u0010K\u001a\u00020%2\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?2\u0006\u00108\u001a\u00020\n2\u000e\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010J\u001a\u00020\n2\u0016\u00102\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010B\u001a\u00020\n2\u000e\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\bK\u0010LJ\u001f\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\bM\u0010NJ;\u0010O\u001a\u0004\u0018\u00010\u00072\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00101\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\bO\u0010PJ?\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\u0006\u0010Q\u001a\u00020;H\u0002¢\u0006\u0004\bR\u0010SJ1\u0010T\u001a\u00020%2\u0010\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u00101\u001a\u00020\n2\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\bT\u0010UJA\u0010V\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\n2\u0006\u00101\u001a\u00020\n2\u0006\u0010Q\u001a\u00020;H\u0002¢\u0006\u0004\bV\u0010SJ#\u0010Y\u001a\u00020\u00152\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150WH\u0002¢\u0006\u0004\bY\u0010ZJ1\u0010[\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b[\u0010\u001cJ7\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u00108\u001a\u00020\n2\u0006\u0010)\u001a\u00020\nH\u0002¢\u0006\u0004\b\\\u0010]J3\u0010`\u001a\u00020\n2\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150W2\u0006\u0010^\u001a\u00020\n2\u0006\u0010_\u001a\u00020;H\u0002¢\u0006\u0004\b`\u0010aJC\u0010c\u001a\u00020\n2\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150W2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010b\u001a\u00020\n2\u0006\u0010_\u001a\u00020;H\u0002¢\u0006\u0004\bc\u0010dJw\u0010\u0001\u001a\u00020\n2\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150W2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010b\u001a\u00020\n2\u0006\u0010e\u001a\u00020\n2\u0006\u0010_\u001a\u00020;2\u0014\u0010g\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060f2\u0014\u00102\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060fH\u0002¢\u0006\u0004\b\u0001\u0010hJG\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010)\u001a\u00020\n2\u0006\u00108\u001a\u00020\n2\u0006\u0010i\u001a\u00028\u00002\u0006\u0010j\u001a\u00020;H\u0002¢\u0006\u0004\bk\u0010>J%\u0010m\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060l2\u0006\u00108\u001a\u00020\nH\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\nH\u0000¢\u0006\u0004\bo\u0010\u000fJ\u0015\u0010p\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\br\u0010sJ\u001d\u0010t\u001a\u00020\u00152\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?H\u0016¢\u0006\u0004\bt\u0010uJ\u001f\u0010r\u001a\u00020%2\u0006\u00108\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0016¢\u0006\u0004\br\u0010vJ%\u0010t\u001a\u00020\u00152\u0006\u00108\u001a\u00020\n2\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?H\u0016¢\u0006\u0004\bt\u0010wJ\u0018\u0010x\u001a\u00028\u00002\u0006\u00108\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\bx\u0010yJ\u0017\u0010z\u001a\u00028\u00002\u0006\u00108\u001a\u00020\nH\u0016¢\u0006\u0004\bz\u0010yJ\u001d\u0010{\u001a\u00020\u00152\f\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000?H\u0016¢\u0006\u0004\b{\u0010uJ!\u0010|\u001a\u00020\u00152\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150W¢\u0006\u0004\b|\u0010ZJ \u0010}\u001a\u00028\u00002\u0006\u00108\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b}\u0010~J\u0019\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u007fH\u0096\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0019\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u0001H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J \u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0082\u00012\u0006\u00108\u001a\u00020\nH\u0016¢\u0006\u0005\b\u0083\u0001\u0010nR\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\"\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R \u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0088\u0001R%\u0010\u000b\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\bM\u0010`\u001a\u0005\b\u008a\u0001\u0010\u000f\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0019\u0010\u008f\u0001\u001a\u00030\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bi\u0010\u008e\u0001R;\u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0011\u0010\u0090\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0000@BX\u0080\u000e¢\u0006\u000e\n\u0005\b/\u0010\u0088\u0001\u001a\u0005\b\u0091\u0001\u0010!R7\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000f\u0010\u0090\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0000@BX\u0080\u000e¢\u0006\u000e\n\u0005\bo\u0010\u0088\u0001\u001a\u0005\b\u0092\u0001\u0010!R'\u0010\u0010\u001a\u00020\n2\u0007\u0010\u0090\u0001\u001a\u00020\n8\u0016@RX\u0096\u000e¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010`\u001a\u0005\b\u0093\u0001\u0010\u000f¨\u0006\u0094\u0001"}, d2 = {"Lo1/h;", "E", "Lkotlin/collections/AbstractMutableList;", "Ln1/e$a;", "Ln1/e;", "vector", "", "", "vectorRoot", "vectorTail", "", "rootShift", "<init>", "(Ln1/e;[Ljava/lang/Object;[Ljava/lang/Object;I)V", "P", "()I", "size", "X", "(I)I", "W", "buffer", "", "p", "([Ljava/lang/Object;)Z", "r", "([Ljava/lang/Object;)[Ljava/lang/Object;", "distance", "t", "([Ljava/lang/Object;I)[Ljava/lang/Object;", "element", "v", "(Ljava/lang/Object;)[Ljava/lang/Object;", "u", "()[Ljava/lang/Object;", "root", "filledTail", "newTail", "", "C", "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)V", "tail", "shift", "D", "([Ljava/lang/Object;[Ljava/lang/Object;I)[Ljava/lang/Object;", "bufferIndex", "", "sourceIterator", "f", "([Ljava/lang/Object;ILjava/util/Iterator;)[Ljava/lang/Object;", "rootSize", "buffers", "B", "([Ljava/lang/Object;I[[Ljava/lang/Object;)[Ljava/lang/Object;", "buffersIterator", "A", "([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;", "index", "o", "([Ljava/lang/Object;ILjava/lang/Object;)V", "Lo1/e;", "elementCarry", "n", "([Ljava/lang/Object;IILjava/lang/Object;Lo1/e;)[Ljava/lang/Object;", "", "elements", "rightShift", "nullBuffers", "nextBuffer", "m", "(Ljava/util/Collection;II[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "startLeafIndex", "R", "(II[[Ljava/lang/Object;I[Ljava/lang/Object;)[Ljava/lang/Object;", "startBuffer", "startBufferSize", "U", "(Ljava/util/Collection;I[Ljava/lang/Object;I[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "d", "(I)[Ljava/lang/Object;", "L", "([Ljava/lang/Object;III)Ljava/lang/Object;", "tailCarry", "K", "([Ljava/lang/Object;IILo1/e;)[Ljava/lang/Object;", "z", "([Ljava/lang/Object;II)V", "x", "Lkotlin/Function1;", "predicate", "G", "(Lkotlin/jvm/functions/Function1;)Z", "N", "w", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "tailSize", "bufferRef", "I", "(Lkotlin/jvm/functions/Function1;ILo1/e;)I", "bufferSize", "F", "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;ILo1/e;)I", "toBufferSize", "", "recyclableBuffers", "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;IILo1/e;Ljava/util/List;Ljava/util/List;)I", "e", "oldElementCarry", "Q", "", "q", "(I)Ljava/util/ListIterator;", "g", "build", "()Ln1/e;", "add", "(Ljava/lang/Object;)Z", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/lang/Object;)V", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "removeAt", "removeAll", "J", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "a", "Ln1/e;", "b", "[Ljava/lang/Object;", "c", "i", "setRootShift$runtime", "(I)V", "Lr1/e;", "Lr1/e;", "ownership", "value", "h", "j", "getSize", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPersistentVectorBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersistentVectorBuilder.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,995:1\n34#2,4:996\n34#2,4:1000\n34#2,4:1005\n34#2,4:1009\n34#2,4:1013\n1#3:1004\n*S KotlinDebug\n*F\n+ 1 PersistentVectorBuilder.kt\nandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder\n*L\n242#1:996,4\n243#1:1000,4\n480#1:1005,4\n746#1:1009,4\n769#1:1013,4\n*E\n"})
public final class h<E> extends AbstractMutableList<E> implements n1.e.a<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private n1.e<? extends E> vector;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Object[] vectorRoot;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Object[] vectorTail;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int rootShift;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private r1.e ownership = new r1.e();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Object[] root;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Object[] tail;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int size;

    public h(n1.e<? extends E> eVar, Object[] objArr, Object[] objArr2, int i6) {
        this.vector = eVar;
        this.vectorRoot = objArr;
        this.vectorTail = objArr2;
        this.rootShift = i6;
        this.root = this.vectorRoot;
        this.tail = this.vectorTail;
        this.size = this.vector.size();
    }

    private final Object[] A(Object[] root, int rootSize, int shift, Iterator<Object[]> buffersIterator) {
        if (!buffersIterator.hasNext()) {
            b2.a("invalid buffersIterator");
        }
        if (!(shift >= 0)) {
            b2.a("negative shift");
        }
        if (shift == 0) {
            return buffersIterator.next();
        }
        Object[] objArrR = r(root);
        int iA = n.a(rootSize, shift);
        int i6 = shift - 5;
        objArrR[iA] = A((Object[]) objArrR[iA], rootSize, i6, buffersIterator);
        while (true) {
            iA++;
            if (iA >= 32 || !buffersIterator.hasNext()) {
                break;
            }
            objArrR[iA] = A((Object[]) objArrR[iA], 0, i6, buffersIterator);
        }
        return objArrR;
    }

    private final Object[] B(Object[] root, int rootSize, Object[][] buffers) {
        Iterator<Object[]> it = ArrayIteratorKt.iterator(buffers);
        int i6 = rootSize >> 5;
        int i7 = this.rootShift;
        Object[] objArrA = i6 < (1 << i7) ? A(root, rootSize, i7, it) : r(root);
        while (it.hasNext()) {
            this.rootShift += 5;
            objArrA = v(objArrA);
            int i8 = this.rootShift;
            A(objArrA, 1 << i8, i8, it);
        }
        return objArrA;
    }

    private final void C(Object[] root, Object[] filledTail, Object[] newTail) {
        int size = size() >> 5;
        int i6 = this.rootShift;
        if (size > (1 << i6)) {
            this.root = D(v(root), filledTail, this.rootShift + 5);
            this.tail = newTail;
            this.rootShift += 5;
            this.size = size() + 1;
            return;
        }
        if (root == null) {
            this.root = filledTail;
            this.tail = newTail;
            this.size = size() + 1;
        } else {
            this.root = D(root, filledTail, i6);
            this.tail = newTail;
            this.size = size() + 1;
        }
    }

    private final Object[] D(Object[] root, Object[] tail, int shift) {
        int iA = n.a(size() - 1, shift);
        Object[] objArrR = r(root);
        if (shift == 5) {
            objArrR[iA] = tail;
            return objArrR;
        }
        objArrR[iA] = D((Object[]) objArrR[iA], tail, shift - 5);
        return objArrR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int E(Function1<? super E, Boolean> predicate, Object[] buffer, int bufferSize, int toBufferSize, e bufferRef, List<Object[]> recyclableBuffers, List<Object[]> buffers) {
        if (p(buffer)) {
            recyclableBuffers.add(buffer);
        }
        Object value = bufferRef.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        Object[] objArrRemove = objArr;
        for (int i6 = 0; i6 < bufferSize; i6++) {
            Object obj = buffer[i6];
            if (!((Boolean) predicate.invoke(obj)).booleanValue()) {
                if (toBufferSize == 32) {
                    objArrRemove = !recyclableBuffers.isEmpty() ? recyclableBuffers.remove(recyclableBuffers.size() - 1) : u();
                    toBufferSize = 0;
                }
                objArrRemove[toBufferSize] = obj;
                toBufferSize++;
            }
        }
        bufferRef.b(objArrRemove);
        if (objArr != bufferRef.getValue()) {
            buffers.add(objArr);
        }
        return toBufferSize;
    }

    private final int F(Function1<? super E, Boolean> predicate, Object[] buffer, int bufferSize, e bufferRef) {
        Object[] objArrR = buffer;
        int i6 = bufferSize;
        boolean z6 = false;
        for (int i7 = 0; i7 < bufferSize; i7++) {
            Object obj = buffer[i7];
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                if (!z6) {
                    objArrR = r(buffer);
                    z6 = true;
                    i6 = i7;
                }
            } else if (z6) {
                objArrR[i6] = obj;
                i6++;
            }
        }
        bufferRef.b(objArrR);
        return i6;
    }

    private final boolean G(Function1<? super E, Boolean> predicate) {
        Object[] objArrA;
        int iW = W();
        e eVar = new e(null);
        if (this.root == null) {
            return I(predicate, iW, eVar) != iW;
        }
        ListIterator<Object[]> listIteratorQ = q(0);
        int iF = 32;
        while (iF == 32 && listIteratorQ.hasNext()) {
            iF = F(predicate, listIteratorQ.next(), 32, eVar);
        }
        if (iF == 32) {
            r1.a.a(!listIteratorQ.hasNext());
            int I = I(predicate, iW, eVar);
            if (I == 0) {
                z(this.root, size(), this.rootShift);
            }
            return I != iW;
        }
        int iPreviousIndex = listIteratorQ.previousIndex() << 5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iE = iF;
        while (listIteratorQ.hasNext()) {
            iE = E(predicate, listIteratorQ.next(), 32, iE, eVar, arrayList2, arrayList);
        }
        int iE2 = E(predicate, this.tail, iW, iE, eVar, arrayList2, arrayList);
        Object value = eVar.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        ArraysKt.fill(objArr, (Object) null, iE2, 32);
        if (arrayList.isEmpty()) {
            objArrA = this.root;
            Intrinsics.checkNotNull(objArrA);
        } else {
            objArrA = A(this.root, iPreviousIndex, this.rootShift, arrayList.iterator());
        }
        int size = iPreviousIndex + (arrayList.size() << 5);
        this.root = N(objArrA, size);
        this.tail = objArr;
        this.size = size + iE2;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H(Collection collection, Object obj) {
        return collection.contains(obj);
    }

    private final int I(Function1<? super E, Boolean> predicate, int tailSize, e bufferRef) {
        int iF = F(predicate, this.tail, tailSize, bufferRef);
        if (iF == tailSize) {
            r1.a.a(bufferRef.getValue() == this.tail);
            return tailSize;
        }
        Object value = bufferRef.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        ArraysKt.fill(objArr, (Object) null, iF, tailSize);
        this.tail = objArr;
        this.size = size() - (tailSize - iF);
        return iF;
    }

    private final Object[] K(Object[] root, int shift, int index, e tailCarry) {
        int iA = n.a(index, shift);
        if (shift == 0) {
            Object obj = root[iA];
            Object[] objArrCopyInto = ArraysKt.copyInto(root, r(root), iA, iA + 1, 32);
            objArrCopyInto[31] = tailCarry.getValue();
            tailCarry.b(obj);
            return objArrCopyInto;
        }
        int iA2 = root[31] == null ? n.a(P() - 1, shift) : 31;
        Object[] objArrR = r(root);
        int i6 = shift - 5;
        int i7 = iA + 1;
        if (i7 <= iA2) {
            while (true) {
                Object obj2 = objArrR[iA2];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrR[iA2] = K((Object[]) obj2, i6, 0, tailCarry);
                if (iA2 == i7) {
                    break;
                }
                iA2--;
            }
        }
        Object obj3 = objArrR[iA];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrR[iA] = K((Object[]) obj3, i6, index, tailCarry);
        return objArrR;
    }

    private final Object L(Object[] root, int rootSize, int shift, int index) {
        int size = size() - rootSize;
        r1.a.a(index < size);
        if (size == 1) {
            Object obj = this.tail[0];
            z(root, rootSize, shift);
            return obj;
        }
        Object[] objArr = this.tail;
        Object obj2 = objArr[index];
        Object[] objArrCopyInto = ArraysKt.copyInto(objArr, r(objArr), index, index + 1, size);
        objArrCopyInto[size - 1] = null;
        this.root = root;
        this.tail = objArrCopyInto;
        this.size = (rootSize + size) - 1;
        this.rootShift = shift;
        return obj2;
    }

    private final Object[] N(Object[] root, int size) {
        if (!((size & 31) == 0)) {
            b2.a("invalid size");
        }
        if (size == 0) {
            this.rootShift = 0;
            return null;
        }
        int i6 = size - 1;
        while (true) {
            int i7 = this.rootShift;
            if ((i6 >> i7) != 0) {
                return w(root, i6, i7);
            }
            this.rootShift = i7 - 5;
            Object[] objArr = root[0];
            Intrinsics.checkNotNull(objArr, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            root = objArr;
        }
    }

    private final int P() {
        if (size() <= 32) {
            return 0;
        }
        return n.d(size());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object[] Q(Object[] root, int shift, int index, E e7, e oldElementCarry) {
        int iA = n.a(index, shift);
        Object[] objArrR = r(root);
        if (shift != 0) {
            Object obj = objArrR[iA];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrR[iA] = Q((Object[]) obj, shift - 5, index, e7, oldElementCarry);
            return objArrR;
        }
        if (objArrR != root) {
            ((AbstractList) this).modCount++;
        }
        oldElementCarry.b(objArrR[iA]);
        objArrR[iA] = e7;
        return objArrR;
    }

    private final Object[] R(int startLeafIndex, int rightShift, Object[][] buffers, int nullBuffers, Object[] nextBuffer) {
        if (this.root == null) {
            throw new IllegalStateException("root is null");
        }
        ListIterator<Object[]> listIteratorQ = q(P() >> 5);
        while (listIteratorQ.previousIndex() != startLeafIndex) {
            Object[] objArrPrevious = listIteratorQ.previous();
            ArraysKt.copyInto(objArrPrevious, nextBuffer, 0, 32 - rightShift, 32);
            nextBuffer = t(objArrPrevious, rightShift);
            nullBuffers--;
            buffers[nullBuffers] = nextBuffer;
        }
        return listIteratorQ.previous();
    }

    private final void U(Collection<? extends E> elements, int index, Object[] startBuffer, int startBufferSize, Object[][] buffers, int nullBuffers, Object[] nextBuffer) {
        Object[] objArrU;
        if (!(nullBuffers >= 1)) {
            b2.a("requires at least one nullBuffer");
        }
        Object[] objArrR = r(startBuffer);
        buffers[0] = objArrR;
        int i6 = index & 31;
        int size = ((index + elements.size()) - 1) & 31;
        int i7 = (startBufferSize - i6) + size;
        if (i7 < 32) {
            ArraysKt.copyInto(objArrR, nextBuffer, size + 1, i6, startBufferSize);
        } else {
            int i8 = i7 - 31;
            if (nullBuffers == 1) {
                objArrU = objArrR;
            } else {
                objArrU = u();
                nullBuffers--;
                buffers[nullBuffers] = objArrU;
            }
            int i9 = startBufferSize - i8;
            ArraysKt.copyInto(objArrR, nextBuffer, 0, i9, startBufferSize);
            ArraysKt.copyInto(objArrR, objArrU, size + 1, i6, i9);
            nextBuffer = objArrU;
        }
        Iterator<? extends E> it = elements.iterator();
        f(objArrR, i6, it);
        for (int i10 = 1; i10 < nullBuffers; i10++) {
            buffers[i10] = f(u(), 0, it);
        }
        f(nextBuffer, 0, it);
    }

    private final int W() {
        return X(size());
    }

    private final int X(int size) {
        return size <= 32 ? size : size - n.d(size);
    }

    private final Object[] d(int index) {
        if (P() <= index) {
            return this.tail;
        }
        Object[] objArr = this.root;
        Intrinsics.checkNotNull(objArr);
        for (int i6 = this.rootShift; i6 > 0; i6 -= 5) {
            Object[] objArr2 = objArr[n.a(index, i6)];
            Intrinsics.checkNotNull(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] f(Object[] buffer, int bufferIndex, Iterator<? extends Object> sourceIterator) {
        while (bufferIndex < 32 && sourceIterator.hasNext()) {
            buffer[bufferIndex] = sourceIterator.next();
            bufferIndex++;
        }
        return buffer;
    }

    private final void m(Collection<? extends E> elements, int index, int rightShift, Object[][] buffers, int nullBuffers, Object[] nextBuffer) {
        Object[] objArr;
        if (this.root == null) {
            throw new IllegalStateException("root is null");
        }
        int i6 = index >> 5;
        Object[] objArrR = R(i6, rightShift, buffers, nullBuffers, nextBuffer);
        int iP = nullBuffers - (((P() >> 5) - 1) - i6);
        if (iP < nullBuffers) {
            Object[] objArr2 = buffers[iP];
            Intrinsics.checkNotNull(objArr2);
            objArr = objArr2;
        } else {
            objArr = nextBuffer;
        }
        U(elements, index, objArrR, 32, buffers, iP, objArr);
    }

    private final Object[] n(Object[] root, int shift, int index, Object element, e elementCarry) {
        Object obj;
        int iA = n.a(index, shift);
        if (shift == 0) {
            elementCarry.b(root[31]);
            Object[] objArrCopyInto = ArraysKt.copyInto(root, r(root), iA + 1, iA, 31);
            objArrCopyInto[iA] = element;
            return objArrCopyInto;
        }
        Object[] objArrR = r(root);
        int i6 = shift - 5;
        Object obj2 = objArrR[iA];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrR[iA] = n((Object[]) obj2, i6, index, element, elementCarry);
        while (true) {
            iA++;
            if (iA >= 32 || (obj = objArrR[iA]) == null) {
                break;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrR[iA] = n((Object[]) obj, i6, 0, elementCarry.getValue(), elementCarry);
        }
        return objArrR;
    }

    private final void o(Object[] root, int index, E element) {
        int iW = W();
        Object[] objArrR = r(this.tail);
        if (iW < 32) {
            ArraysKt.copyInto(this.tail, objArrR, index + 1, index, iW);
            objArrR[index] = element;
            this.root = root;
            this.tail = objArrR;
            this.size = size() + 1;
            return;
        }
        Object[] objArr = this.tail;
        Object obj = objArr[31];
        ArraysKt.copyInto(objArr, objArrR, index + 1, index, 31);
        objArrR[index] = element;
        C(root, objArrR, v(obj));
    }

    private final boolean p(Object[] buffer) {
        return buffer.length == 33 && buffer[32] == this.ownership;
    }

    private final ListIterator<Object[]> q(int index) {
        Object[] objArr = this.root;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iP = P() >> 5;
        r1.d.b(index, iP);
        int i6 = this.rootShift;
        return i6 == 0 ? new k(objArr, index) : new m(objArr, index, iP, i6 / 5);
    }

    private final Object[] r(Object[] buffer) {
        if (buffer == null) {
            return u();
        }
        return p(buffer) ? buffer : ArraysKt.copyInto$default(buffer, u(), 0, 0, RangesKt.coerceAtMost(buffer.length, 32), 6, (Object) null);
    }

    private final Object[] t(Object[] buffer, int distance) {
        return p(buffer) ? ArraysKt.copyInto(buffer, buffer, distance, 0, 32 - distance) : ArraysKt.copyInto(buffer, u(), distance, 0, 32 - distance);
    }

    private final Object[] u() {
        Object[] objArr = new Object[33];
        objArr[32] = this.ownership;
        return objArr;
    }

    private final Object[] v(Object element) {
        Object[] objArr = new Object[33];
        objArr[0] = element;
        objArr[32] = this.ownership;
        return objArr;
    }

    private final Object[] w(Object[] root, int index, int shift) {
        if (!(shift >= 0)) {
            b2.a("shift should be positive");
        }
        if (shift == 0) {
            return root;
        }
        int iA = n.a(index, shift);
        Object obj = root[iA];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objW = w((Object[]) obj, index, shift - 5);
        if (iA < 31) {
            int i6 = iA + 1;
            if (root[i6] != null) {
                if (p(root)) {
                    ArraysKt.fill(root, (Object) null, i6, 32);
                }
                root = ArraysKt.copyInto(root, u(), 0, 0, i6);
            }
        }
        if (objW == root[iA]) {
            return root;
        }
        Object[] objArrR = r(root);
        objArrR[iA] = objW;
        return objArrR;
    }

    private final Object[] x(Object[] root, int shift, int rootSize, e tailCarry) {
        Object[] objArrX;
        int iA = n.a(rootSize - 1, shift);
        if (shift == 5) {
            tailCarry.b(root[iA]);
            objArrX = null;
        } else {
            Object obj = root[iA];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrX = x((Object[]) obj, shift - 5, rootSize, tailCarry);
        }
        if (objArrX == null && iA == 0) {
            return null;
        }
        Object[] objArrR = r(root);
        objArrR[iA] = objArrX;
        return objArrR;
    }

    private final void z(Object[] root, int rootSize, int shift) {
        if (shift == 0) {
            this.root = null;
            if (root == null) {
                root = new Object[0];
            }
            this.tail = root;
            this.size = rootSize;
            this.rootShift = shift;
            return;
        }
        e eVar = new e(null);
        Intrinsics.checkNotNull(root);
        Object[] objArrX = x(root, shift, rootSize, eVar);
        Intrinsics.checkNotNull(objArrX);
        Object value = eVar.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.tail = (Object[]) value;
        this.size = rootSize;
        if (objArrX[1] == null) {
            this.root = (Object[]) objArrX[0];
            this.rootShift = shift - 5;
        } else {
            this.root = objArrX;
            this.rootShift = shift;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean J(Function1<? super E, Boolean> predicate) {
        boolean zG = G(predicate);
        if (zG) {
            ((AbstractList) this).modCount++;
        }
        return zG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List, java.util.Collection
    public boolean add(E element) {
        ((AbstractList) this).modCount++;
        int iW = W();
        if (iW < 32) {
            Object[] objArrR = r(this.tail);
            objArrR[iW] = element;
            this.tail = objArrR;
            this.size = size() + 1;
        } else {
            C(this.root, this.tail, v(element));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends E> elements) {
        if (elements.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iW = W();
        Iterator<? extends E> it = elements.iterator();
        if (32 - iW >= elements.size()) {
            this.tail = f(r(this.tail), iW, it);
            this.size = size() + elements.size();
        } else {
            int size = ((elements.size() + iW) - 1) / 32;
            Object[][] objArr = new Object[size][];
            objArr[0] = f(r(this.tail), iW, it);
            for (int i6 = 1; i6 < size; i6++) {
                objArr[i6] = f(u(), 0, it);
            }
            this.root = B(this.root, P(), objArr);
            this.tail = f(u(), 0, it);
            this.size = size() + elements.size();
        }
        return true;
    }

    @Override // n1.e.a
    public n1.e<E> build() {
        f fVar;
        if (this.root == this.vectorRoot && this.tail == this.vectorTail) {
            fVar = this.vector;
        } else {
            this.ownership = new r1.e();
            Object[] objArr = this.root;
            this.vectorRoot = objArr;
            Object[] objArr2 = this.tail;
            this.vectorTail = objArr2;
            if (objArr != null) {
                Object[] objArr3 = this.root;
                Intrinsics.checkNotNull(objArr3);
                fVar = new f(objArr3, this.tail, size(), this.rootShift);
            } else if (objArr2.length == 0) {
                fVar = n.b();
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.tail, size());
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                fVar = new l(objArrCopyOf);
            }
        }
        this.vector = fVar;
        return (n1.e<E>) fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int g() {
        return ((AbstractList) this).modCount;
    }

    @Override // java.util.List
    public E get(int index) {
        r1.d.a(index, size());
        return (E) d(index)[index & 31];
    }

    public int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Object[] getRoot() {
        return this.root;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getRootShift() {
        return this.rootShift;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return listIterator();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Object[] getTail() {
        return this.tail;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(final Collection<?> elements) {
        return J(new Function1() { // from class: o1.g
            public final Object invoke(Object obj) {
                return Boolean.valueOf(h.H(elements, obj));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public E removeAt(int index) {
        r1.d.a(index, size());
        ((AbstractList) this).modCount++;
        int iP = P();
        if (index >= iP) {
            return (E) L(this.root, iP, this.rootShift, index - iP);
        }
        e eVar = new e(this.tail[0]);
        Object[] objArr = this.root;
        Intrinsics.checkNotNull(objArr);
        L(K(objArr, this.rootShift, index, eVar), iP, this.rootShift, 0);
        return (E) eVar.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List
    public E set(int index, E element) {
        r1.d.a(index, size());
        if (P() > index) {
            e eVar = new e(null);
            Object[] objArr = this.root;
            Intrinsics.checkNotNull(objArr);
            this.root = Q(objArr, this.rootShift, index, element, eVar);
            return (E) eVar.getValue();
        }
        Object[] objArrR = r(this.tail);
        if (objArrR != this.tail) {
            ((AbstractList) this).modCount++;
        }
        int i6 = index & 31;
        E e7 = (E) objArrR[i6];
        objArrR[i6] = element;
        this.tail = objArrR;
        return e7;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int index) {
        r1.d.b(index, size());
        return new j(this, index);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List
    public void add(int index, E element) {
        r1.d.b(index, size());
        if (index == size()) {
            add(element);
            return;
        }
        ((AbstractList) this).modCount++;
        int iP = P();
        if (index >= iP) {
            o(this.root, index - iP, element);
            return;
        }
        e eVar = new e(null);
        Object[] objArr = this.root;
        Intrinsics.checkNotNull(objArr);
        o(n(objArr, this.rootShift, index, element, eVar), 0, eVar.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List
    public boolean addAll(int index, Collection<? extends E> elements) {
        Collection<? extends E> collection;
        Object[] objArrCopyInto;
        Object[][] objArr;
        h hVar;
        r1.d.b(index, size());
        if (index == size()) {
            return addAll(elements);
        }
        if (elements.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i6 = (index >> 5) << 5;
        int size = (((size() - i6) + elements.size()) - 1) / 32;
        if (size == 0) {
            r1.a.a(index >= P());
            int i7 = index & 31;
            int size2 = ((index + elements.size()) - 1) & 31;
            Object[] objArr2 = this.tail;
            Object[] objArrCopyInto2 = ArraysKt.copyInto(objArr2, r(objArr2), size2 + 1, i7, W());
            f(objArrCopyInto2, i7, elements.iterator());
            this.tail = objArrCopyInto2;
            this.size = size() + elements.size();
            return true;
        }
        Object[][] objArr3 = new Object[size][];
        int iW = W();
        int iX = X(size() + elements.size());
        if (index >= P()) {
            objArrCopyInto = u();
            objArr = objArr3;
            h hVar2 = this;
            collection = elements;
            hVar2.U(collection, index, this.tail, iW, objArr, size, objArrCopyInto);
            hVar = hVar2;
        } else {
            h hVar3 = this;
            collection = elements;
            if (iX > iW) {
                int i8 = iX - iW;
                Object[] objArrT = hVar3.t(hVar3.tail, i8);
                hVar3.m(collection, index, i8, objArr3, size, objArrT);
                objArr = objArr3;
                objArrCopyInto = objArrT;
                hVar = hVar3;
            } else {
                int i9 = iW - iX;
                objArrCopyInto = ArraysKt.copyInto(hVar3.tail, hVar3.u(), 0, i9, iW);
                int i10 = 32 - i9;
                Object[] objArrT2 = hVar3.t(hVar3.tail, i10);
                int i11 = size - 1;
                objArr3[i11] = objArrT2;
                hVar3.m(collection, index, i10, objArr3, i11, objArrT2);
                collection = collection;
                objArr = objArr3;
                hVar = hVar3;
            }
        }
        hVar.root = hVar.B(hVar.root, i6, objArr);
        hVar.tail = objArrCopyInto;
        hVar.size = hVar.size() + collection.size();
        return true;
    }
}
