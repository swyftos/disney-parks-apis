package p002g3;

import c2.q;
import j3.TextLayoutResult;
import j3.e;
import j3.e3;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import o3.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0015\u0010\u0001\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\b\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\t\u0010\u0006\u001a\u0011\u0010\n\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\n\u0010\u0006\u001a\u0011\u0010\u000b\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\u000b\u0010\u0006\u001a\u0019\u0010\u000e\u001a\u00020\u0004*\u00020\u00032\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0014\u001a\u00020\u0004*\u00020\u00032\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0016\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0006\u001a9\u0010\u001c\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u001a\u0010\u001b\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010\u001f\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 \u001a-\u0010!\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\b!\u0010 \u001aW\u0010(\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f28\u0010\u001b\u001a4\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u001a\u0018\u00010\"¢\u0006\u0004\b(\u0010)\u001aD\u0010-\u001a\u00020\u0004*\u00020\u000321\u0010\u001b\u001a-\b\u0001\u0012\u0013\u0012\u00110*¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(+\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0,\u0012\u0006\u0012\u0004\u0018\u00010\u00110\"¢\u0006\u0004\b-\u0010.\u001a1\u0010/\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001a0\u0010¢\u0006\u0004\b/\u0010\u001d\u001a3\u00101\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010¢\u0006\u0004\b1\u0010\u001d\u001a3\u00102\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010¢\u0006\u0004\b2\u0010\u001d\u001a3\u00103\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010¢\u0006\u0004\b3\u0010\u001d\u001a3\u00104\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010¢\u0006\u0004\b4\u0010\u001d\u001a3\u00105\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010¢\u0006\u0004\b5\u0010\u001d\u001a-\u00106\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\b6\u0010 \u001a3\u0010&\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010¢\u0006\u0004\b&\u0010\u001d\u001a5\u00109\u001a\u00020\u0004*\u00020\u00032\u0006\u00108\u001a\u0002072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\b9\u0010:\u001al\u0010?\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2M\u0010\u001b\u001aI\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(<\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(=\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(>\u0012\u0004\u0012\u00020\u001a\u0018\u00010;¢\u0006\u0004\b?\u0010@\u001a-\u0010A\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bA\u0010 \u001a-\u0010B\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bB\u0010 \u001a-\u0010C\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bC\u0010 \u001a-\u0010D\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bD\u0010 \u001a-\u0010E\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bE\u0010 \u001a-\u0010F\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bF\u0010 \u001a-\u0010\u0000\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\b\u0000\u0010 \u001a-\u0010G\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bG\u0010 \u001a-\u0010H\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bH\u0010 \u001a-\u0010I\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bI\u0010 \u001a-\u0010J\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bJ\u0010 \u001a-\u0010K\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001e¢\u0006\u0004\bK\u0010 \"(\u0010P\u001a\u00020\f*\u00020\u00032\u0006\u0010L\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010N\"\u0004\bO\u0010\u000f\"/\u0010V\u001a\u00020\f*\u00020\u00032\u0006\u0010Q\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bR\u0010N\"\u0004\bS\u0010\u000f*\u0004\bT\u0010U\"/\u0010]\u001a\u00020W*\u00020\u00032\u0006\u0010Q\u001a\u00020W8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[*\u0004\b\\\u0010U\"/\u0010a\u001a\u00020\f*\u00020\u00032\u0006\u0010Q\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b^\u0010N\"\u0004\b_\u0010\u000f*\u0004\b`\u0010U\"/\u0010h\u001a\u00020b*\u00020\u00032\u0006\u0010Q\u001a\u00020b8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bc\u0010d\"\u0004\be\u0010f*\u0004\bg\u0010U\"/\u0010n\u001a\u00020\u001a*\u00020\u00032\u0006\u0010Q\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bi\u0010j\"\u0004\bk\u0010l*\u0004\bm\u0010U\"5\u0010o\u001a\u00020\u001a*\u00020\u00032\u0006\u0010Q\u001a\u00020\u001a8F@FX\u0087\u008e\u0002¢\u0006\u0018\u0012\u0004\bq\u0010\u0006\u001a\u0004\bo\u0010j\"\u0004\bp\u0010l*\u0004\br\u0010U\"/\u0010s\u001a\u00020\u001a*\u00020\u00032\u0006\u0010Q\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bs\u0010j\"\u0004\bt\u0010l*\u0004\bu\u0010U\"/\u0010|\u001a\u00020v*\u00020\u00032\u0006\u0010Q\u001a\u00020v8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bw\u0010x\"\u0004\by\u0010z*\u0004\b{\u0010U\"2\u0010\u0082\u0001\u001a\u00020#*\u00020\u00032\u0006\u0010Q\u001a\u00020#8F@FX\u0086\u008e\u0002¢\u0006\u0014\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001*\u0005\b\u0081\u0001\u0010U\"7\u0010\u0089\u0001\u001a\u00030\u0083\u0001*\u00020\u00032\u0007\u0010Q\u001a\u00030\u0083\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001*\u0005\b\u0088\u0001\u0010U\"7\u0010\u008d\u0001\u001a\u00030\u0083\u0001*\u00020\u00032\u0007\u0010Q\u001a\u00030\u0083\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u008a\u0001\u0010\u0085\u0001\"\u0006\b\u008b\u0001\u0010\u0087\u0001*\u0005\b\u008c\u0001\u0010U\"5\u0010\u0092\u0001\u001a\u00030\u008e\u0001*\u00020\u00032\u0007\u0010Q\u001a\u00030\u008e\u00018F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u008f\u0001\u0010d\"\u0005\b\u0090\u0001\u0010f*\u0005\b\u0091\u0001\u0010U\"3\u0010\u0096\u0001\u001a\u00020\f*\u00020\u00032\u0006\u0010Q\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u0093\u0001\u0010N\"\u0005\b\u0094\u0001\u0010\u000f*\u0005\b\u0095\u0001\u0010U\"-\u0010\u009b\u0001\u001a\u000200*\u00020\u00032\u0006\u0010L\u001a\u0002008F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001\"5\u0010\u009f\u0001\u001a\u000200*\u00020\u00032\u0006\u0010Q\u001a\u0002008F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u009c\u0001\u0010\u0098\u0001\"\u0006\b\u009d\u0001\u0010\u009a\u0001*\u0005\b\u009e\u0001\u0010U\"3\u0010 \u0001\u001a\u00020\u001a*\u00020\u00032\u0006\u0010Q\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b \u0001\u0010j\"\u0005\b¡\u0001\u0010l*\u0005\b¢\u0001\u0010U\"5\u0010¦\u0001\u001a\u000200*\u00020\u00032\u0006\u0010Q\u001a\u0002008F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b£\u0001\u0010\u0098\u0001\"\u0006\b¤\u0001\u0010\u009a\u0001*\u0005\b¥\u0001\u0010U\"5\u0010ª\u0001\u001a\u000200*\u00020\u00032\u0006\u0010Q\u001a\u0002008F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b§\u0001\u0010\u0098\u0001\"\u0006\b¨\u0001\u0010\u009a\u0001*\u0005\b©\u0001\u0010U\"7\u0010±\u0001\u001a\u00030«\u0001*\u00020\u00032\u0007\u0010Q\u001a\u00030«\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001*\u0005\b°\u0001\u0010U\"3\u0010µ\u0001\u001a\u00020\u001a*\u00020\u00032\u0006\u0010Q\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b²\u0001\u0010j\"\u0005\b³\u0001\u0010l*\u0005\b´\u0001\u0010U\"7\u0010¼\u0001\u001a\u00030¶\u0001*\u00020\u00032\u0007\u0010Q\u001a\u00030¶\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001*\u0005\b»\u0001\u0010U\"7\u0010Ã\u0001\u001a\u00030½\u0001*\u00020\u00032\u0007\u0010Q\u001a\u00030½\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001*\u0005\bÂ\u0001\u0010U\"7\u0010Ê\u0001\u001a\u00030Ä\u0001*\u00020\u00032\u0007\u0010Q\u001a\u00030Ä\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001*\u0005\bÉ\u0001\u0010U\"3\u0010Ë\u0001\u001a\u00020\u001a*\u00020\u00032\u0006\u0010Q\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\bË\u0001\u0010j\"\u0005\bÌ\u0001\u0010l*\u0005\bÍ\u0001\u0010U¨\u0006Î\u0001"}, d2 = {"T", "K0", "()Ljava/lang/Object;", "Lg3/g0;", "", "u", "(Lg3/g0;)V", "k", "v", "S", "j", "P", "", "description", "n", "(Lg3/g0;Ljava/lang/String;)V", "Lkotlin/Function1;", "", "", "mapping", "w", "(Lg3/g0;Lkotlin/jvm/functions/Function1;)V", "a0", "label", "", "Lj3/b3;", "", "action", "s", "(Lg3/g0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "B", "(Lg3/g0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "F", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "x", "y", "V", "(Lg3/g0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "Lh2/e;", "offset", "Lkotlin/coroutines/Continuation;", "X", "(Lg3/g0;Lkotlin/jvm/functions/Function2;)V", "Y", "Lj3/e;", "z", "n0", "y0", "C0", "I0", "b", "Lo3/t;", "imeActionType", "D", "(Lg3/g0;ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function3;", "startIndex", "endIndex", "relativeToOriginalText", "s0", "(Lg3/g0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", "f", "h", "Q", "o", "d", "l", "N", "H", "J", "L", "q", "value", "getContentDescription", "(Lg3/g0;)Ljava/lang/String;", "f0", "contentDescription", "<set-?>", "getStateDescription", "v0", "getStateDescription$delegate", "(Lg3/g0;)Ljava/lang/Object;", "stateDescription", "Lg3/i;", "getProgressBarRangeInfo", "(Lg3/g0;)Lg3/i;", "p0", "(Lg3/g0;Lg3/i;)V", "getProgressBarRangeInfo$delegate", "progressBarRangeInfo", "getPaneTitle", "m0", "getPaneTitle$delegate", "paneTitle", "Lg3/g;", "getLiveRegion", "(Lg3/g0;)I", "l0", "(Lg3/g0;I)V", "getLiveRegion$delegate", "liveRegion", "getFocused", "(Lg3/g0;)Z", "i0", "(Lg3/g0;Z)V", "getFocused$delegate", "focused", "isContainer", "d0", "isContainer$annotations", "isContainer$delegate", "isTraversalGroup", "F0", "isTraversalGroup$delegate", "Lc2/q;", "getContentDataType", "(Lg3/g0;)Lc2/q;", "e0", "(Lg3/g0;Lc2/q;)V", "getContentDataType$delegate", "contentDataType", "getTraversalIndex", "(Lg3/g0;)F", "G0", "(Lg3/g0;F)V", "getTraversalIndex$delegate", "traversalIndex", "Lg3/l;", "getHorizontalScrollAxisRange", "(Lg3/g0;)Lg3/l;", "j0", "(Lg3/g0;Lg3/l;)V", "getHorizontalScrollAxisRange$delegate", "horizontalScrollAxisRange", "getVerticalScrollAxisRange", "H0", "getVerticalScrollAxisRange$delegate", "verticalScrollAxisRange", "Lg3/j;", "getRole", "q0", "getRole$delegate", "role", "getTestTag", "w0", "getTestTag$delegate", "testTag", "getText", "(Lg3/g0;)Lj3/e;", "x0", "(Lg3/g0;Lj3/e;)V", "text", "getTextSubstitution", "B0", "getTextSubstitution$delegate", "textSubstitution", "isShowingTextSubstitution", "u0", "isShowingTextSubstitution$delegate", "getInputText", "k0", "getInputText$delegate", "inputText", "getEditableText", "h0", "getEditableText$delegate", "editableText", "Lj3/e3;", "getTextSelectionRange", "(Lg3/g0;)J", "A0", "(Lg3/g0;J)V", "getTextSelectionRange$delegate", "textSelectionRange", "getSelected", "r0", "getSelected$delegate", "selected", "Lg3/b;", "getCollectionInfo", "(Lg3/g0;)Lg3/b;", "b0", "(Lg3/g0;Lg3/b;)V", "getCollectionInfo$delegate", "collectionInfo", "Lg3/c;", "getCollectionItemInfo", "(Lg3/g0;)Lg3/c;", "c0", "(Lg3/g0;Lg3/c;)V", "getCollectionItemInfo$delegate", "collectionItemInfo", "Li3/a;", "getToggleableState", "(Lg3/g0;)Li3/a;", "E0", "(Lg3/g0;Li3/a;)V", "getToggleableState$delegate", "toggleableState", "isEditable", "g0", "isEditable$delegate", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt\n*L\n1#1,1558:1\n481#1:1559\n*S KotlinDebug\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt\n*L\n519#1:1559\n*E\n"})
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty<Object>[] f11625a = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "isSensitiveData", "isSensitiveData(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentDataType;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "inputText", "getInputText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "shape", "getShape(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/graphics/Shape;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1))};

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "it", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<List<Float>, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f11626l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0<Float> function0) {
            super(1);
            this.f11626l = function0;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(List<Float> list) {
            boolean z5;
            Float f6 = (Float) this.f11626l.invoke();
            if (f6 == null) {
                z5 = false;
            } else {
                list.add(f6);
                z5 = true;
            }
            return Boolean.valueOf(z5);
        }
    }

    static {
        a0 a0Var = a0.f11569a;
        a0Var.H();
        a0Var.C();
        a0Var.A();
        a0Var.y();
        a0Var.i();
        a0Var.q();
        a0Var.w();
        a0Var.u();
        a0Var.e();
        a0Var.c();
        a0Var.N();
        a0Var.l();
        a0Var.O();
        a0Var.D();
        a0Var.I();
        a0Var.L();
        a0Var.v();
        a0Var.o();
        a0Var.g();
        a0Var.K();
        a0Var.m();
        a0Var.F();
        a0Var.a();
        a0Var.b();
        a0Var.M();
        a0Var.s();
        a0Var.z();
        a0Var.G();
        n.f11672a.d();
    }

    public static /* synthetic */ void A(g0 g0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        z(g0Var, str, function1);
    }

    public static final void A0(@NotNull g0 g0Var, long j6) {
        a0.f11569a.K().f(g0Var, f11625a[19], e3.b(j6));
    }

    public static final void B(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.l(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void B0(@NotNull g0 g0Var, @NotNull e eVar) {
        a0.f11569a.L().f(g0Var, f11625a[15], eVar);
    }

    public static /* synthetic */ void C(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        B(g0Var, str, function0);
    }

    public static final void C0(@NotNull g0 g0Var, @Nullable String str, @Nullable Function1<? super e, Boolean> function1) {
        g0Var.d(n.f11672a.A(), new AccessibilityAction(str, (Function) function1));
    }

    public static final void D(@NotNull g0 g0Var, int i6, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(a0.f11569a.m(), t.j(i6));
        g0Var.d(n.f11672a.m(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void D0(g0 g0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        C0(g0Var, str, function1);
    }

    public static /* synthetic */ void E(g0 g0Var, int i6, String str, Function0 function0, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        D(g0Var, i6, str, function0);
    }

    public static final void E0(@NotNull g0 g0Var, @NotNull i3.a aVar) {
        a0.f11569a.M().f(g0Var, f11625a[24], aVar);
    }

    public static final void F(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.n(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void F0(@NotNull g0 g0Var, boolean z5) {
        a0.f11569a.w().f(g0Var, f11625a[6], Boolean.valueOf(z5));
    }

    public static /* synthetic */ void G(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        F(g0Var, str, function0);
    }

    public static final void G0(@NotNull g0 g0Var, float f6) {
        a0.f11569a.N().f(g0Var, f11625a[10], Float.valueOf(f6));
    }

    public static final void H(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.o(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void H0(@NotNull g0 g0Var, @NotNull ScrollAxisRange scrollAxisRange) {
        a0.f11569a.O().f(g0Var, f11625a[12], scrollAxisRange);
    }

    public static /* synthetic */ void I(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        H(g0Var, str, function0);
    }

    public static final void I0(@NotNull g0 g0Var, @Nullable String str, @Nullable Function1<? super Boolean, Boolean> function1) {
        g0Var.d(n.f11672a.B(), new AccessibilityAction(str, (Function) function1));
    }

    public static final void J(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.p(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void J0(g0 g0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        I0(g0Var, str, function1);
    }

    public static /* synthetic */ void K(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        J(g0Var, str, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T K0() {
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    public static final void L(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.q(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void M(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        L(g0Var, str, function0);
    }

    public static final void N(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.r(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void O(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        N(g0Var, str, function0);
    }

    public static final void P(@NotNull g0 g0Var) {
        g0Var.d(a0.f11569a.B(), Unit.INSTANCE);
    }

    public static final void Q(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.s(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void R(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        Q(g0Var, str, function0);
    }

    public static final void S(@NotNull g0 g0Var) {
        g0Var.d(a0.f11569a.t(), Unit.INSTANCE);
    }

    public static final void T(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.t(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void U(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        T(g0Var, str, function0);
    }

    public static final void V(@NotNull g0 g0Var, @Nullable String str, @Nullable Function2<? super Float, ? super Float, Boolean> function2) {
        g0Var.d(n.f11672a.u(), new AccessibilityAction(str, function2));
    }

    public static /* synthetic */ void W(g0 g0Var, String str, Function2 function2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        V(g0Var, str, function2);
    }

    public static final void X(@NotNull g0 g0Var, @NotNull Function2<? super h2.e, ? super Continuation<? super h2.e>, ? extends Object> function2) {
        g0Var.d(n.f11672a.v(), function2);
    }

    public static final void Y(@NotNull g0 g0Var, @Nullable String str, @NotNull Function1<? super Integer, Boolean> function1) {
        g0Var.d(n.f11672a.w(), new AccessibilityAction(str, (Function) function1));
    }

    public static /* synthetic */ void Z(g0 g0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        Y(g0Var, str, function1);
    }

    public static final void a0(@NotNull g0 g0Var) {
        g0Var.d(a0.f11569a.E(), Unit.INSTANCE);
    }

    public static final void b(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.a(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void b0(@NotNull g0 g0Var, @NotNull b bVar) {
        a0.f11569a.a().f(g0Var, f11625a[22], bVar);
    }

    public static /* synthetic */ void c(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        b(g0Var, str, function0);
    }

    public static final void c0(@NotNull g0 g0Var, @NotNull c cVar) {
        a0.f11569a.b().f(g0Var, f11625a[23], cVar);
    }

    public static final void d(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.b(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void d0(@NotNull g0 g0Var, boolean z5) {
        a0.f11569a.q().f(g0Var, f11625a[5], Boolean.valueOf(z5));
    }

    public static /* synthetic */ void e(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        d(g0Var, str, function0);
    }

    public static final void e0(@NotNull g0 g0Var, @NotNull q qVar) {
        a0.f11569a.c().f(g0Var, f11625a[9], qVar);
    }

    public static final void f(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.c(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void f0(@NotNull g0 g0Var, @NotNull String str) {
        g0Var.d(a0.f11569a.d(), CollectionsKt.listOf(str));
    }

    public static /* synthetic */ void g(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        f(g0Var, str, function0);
    }

    public static final void g0(@NotNull g0 g0Var, boolean z5) {
        a0.f11569a.s().f(g0Var, f11625a[25], Boolean.valueOf(z5));
    }

    public static final void h(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.e(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void h0(@NotNull g0 g0Var, @NotNull e eVar) {
        a0.f11569a.g().f(g0Var, f11625a[18], eVar);
    }

    public static /* synthetic */ void i(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        h(g0Var, str, function0);
    }

    public static final void i0(@NotNull g0 g0Var, boolean z5) {
        a0.f11569a.i().f(g0Var, f11625a[4], Boolean.valueOf(z5));
    }

    public static final void j(@NotNull g0 g0Var) {
        g0Var.d(a0.f11569a.r(), Unit.INSTANCE);
    }

    public static final void j0(@NotNull g0 g0Var, @NotNull ScrollAxisRange scrollAxisRange) {
        a0.f11569a.l().f(g0Var, f11625a[11], scrollAxisRange);
    }

    public static final void k(@NotNull g0 g0Var) {
        g0Var.d(a0.f11569a.f(), Unit.INSTANCE);
    }

    public static final void k0(@NotNull g0 g0Var, @NotNull e eVar) {
        a0.f11569a.o().f(g0Var, f11625a[17], eVar);
    }

    public static final void l(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.f(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void l0(@NotNull g0 g0Var, int i6) {
        a0.f11569a.y().f(g0Var, f11625a[3], g.c(i6));
    }

    public static /* synthetic */ void m(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        l(g0Var, str, function0);
    }

    public static final void m0(@NotNull g0 g0Var, @NotNull String str) {
        a0.f11569a.A().f(g0Var, f11625a[2], str);
    }

    public static final void n(@NotNull g0 g0Var, @NotNull String str) {
        g0Var.d(a0.f11569a.h(), str);
    }

    public static final void n0(@NotNull g0 g0Var, @Nullable String str, @Nullable Function1<? super Float, Boolean> function1) {
        g0Var.d(n.f11672a.x(), new AccessibilityAction(str, (Function) function1));
    }

    public static final void o(@NotNull g0 g0Var, @Nullable String str, @Nullable Function0<Boolean> function0) {
        g0Var.d(n.f11672a.g(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void o0(g0 g0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        n0(g0Var, str, function1);
    }

    public static /* synthetic */ void p(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        o(g0Var, str, function0);
    }

    public static final void p0(@NotNull g0 g0Var, @NotNull ProgressBarRangeInfo progressBarRangeInfo) {
        a0.f11569a.C().f(g0Var, f11625a[1], progressBarRangeInfo);
    }

    public static final void q(@NotNull g0 g0Var, @Nullable String str, @NotNull Function0<Float> function0) {
        g0Var.d(n.f11672a.h(), new AccessibilityAction(str, new a(function0)));
    }

    public static final void q0(@NotNull g0 g0Var, int i6) {
        a0.f11569a.D().f(g0Var, f11625a[13], j.j(i6));
    }

    public static /* synthetic */ void r(g0 g0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        q(g0Var, str, function0);
    }

    public static final void r0(@NotNull g0 g0Var, boolean z5) {
        a0.f11569a.F().f(g0Var, f11625a[21], Boolean.valueOf(z5));
    }

    public static final void s(@NotNull g0 g0Var, @Nullable String str, @Nullable Function1<? super List<TextLayoutResult>, Boolean> function1) {
        g0Var.d(n.f11672a.i(), new AccessibilityAction(str, (Function) function1));
    }

    public static final void s0(@NotNull g0 g0Var, @Nullable String str, @Nullable Function3<? super Integer, ? super Integer, ? super Boolean, Boolean> function3) {
        g0Var.d(n.f11672a.y(), new AccessibilityAction(str, (Function) function3));
    }

    public static /* synthetic */ void t(g0 g0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        s(g0Var, str, function1);
    }

    public static /* synthetic */ void t0(g0 g0Var, String str, Function3 function3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        s0(g0Var, str, function3);
    }

    public static final void u(@NotNull g0 g0Var) {
        g0Var.d(a0.f11569a.j(), Unit.INSTANCE);
    }

    public static final void u0(@NotNull g0 g0Var, boolean z5) {
        a0.f11569a.v().f(g0Var, f11625a[16], Boolean.valueOf(z5));
    }

    public static final void v(@NotNull g0 g0Var) {
        g0Var.d(a0.f11569a.k(), Unit.INSTANCE);
    }

    public static final void v0(@NotNull g0 g0Var, @NotNull String str) {
        a0.f11569a.H().f(g0Var, f11625a[0], str);
    }

    public static final void w(@NotNull g0 g0Var, @NotNull Function1<Object, Integer> function1) {
        g0Var.d(a0.f11569a.n(), function1);
    }

    public static final void w0(@NotNull g0 g0Var, @NotNull String str) {
        a0.f11569a.I().f(g0Var, f11625a[14], str);
    }

    public static final void x(@NotNull g0 g0Var, @Nullable String str, @Nullable Function1<? super e, Boolean> function1) {
        g0Var.d(n.f11672a.j(), new AccessibilityAction(str, (Function) function1));
    }

    public static final void x0(@NotNull g0 g0Var, @NotNull e eVar) {
        g0Var.d(a0.f11569a.J(), CollectionsKt.listOf(eVar));
    }

    public static /* synthetic */ void y(g0 g0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        x(g0Var, str, function1);
    }

    public static final void y0(@NotNull g0 g0Var, @Nullable String str, @Nullable Function1<? super e, Boolean> function1) {
        g0Var.d(n.f11672a.z(), new AccessibilityAction(str, (Function) function1));
    }

    public static final void z(@NotNull g0 g0Var, @Nullable String str, @Nullable Function1<? super e, Boolean> function1) {
        g0Var.d(n.f11672a.k(), new AccessibilityAction(str, (Function) function1));
    }

    public static /* synthetic */ void z0(g0 g0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        y0(g0Var, str, function1);
    }
}
