package p004d3;

import e2.e;
import g3.TextLayoutResult;
import g3.x2;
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
import l3.t;
import z1.q;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0015\u0010\u0001\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\b\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\t\u0010\u0006\u001a\u0011\u0010\n\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\n\u0010\u0006\u001a\u0011\u0010\u000b\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\u000b\u0010\u0006\u001a\u0019\u0010\u000e\u001a\u00020\u0004*\u00020\u00032\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0014\u001a\u00020\u0004*\u00020\u00032\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0016\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0006\u001a9\u0010\u001c\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u001a\u0010\u001b\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010\u001f\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\b\u001f\u0010 \u001a-\u0010!\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\b!\u0010 \u001aW\u0010\u0000\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f28\u0010\u001b\u001a4\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u001a\u0018\u00010\"¢\u0006\u0004\b\u0000\u0010(\u001aD\u0010,\u001a\u00020\u0004*\u00020\u000321\u0010\u001b\u001a-\b\u0001\u0012\u0013\u0012\u00110)¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(*\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0+\u0012\u0006\u0012\u0004\u0018\u00010\u00110\"¢\u0006\u0004\b,\u0010-\u001a1\u0010.\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001a0\u0010¢\u0006\u0004\b.\u0010\u001d\u001a3\u0010&\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010¢\u0006\u0004\b&\u0010\u001d\u001a3\u00100\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010¢\u0006\u0004\b0\u0010\u001d\u001a3\u00101\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010¢\u0006\u0004\b1\u0010\u001d\u001a3\u00102\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010¢\u0006\u0004\b2\u0010\u001d\u001a-\u00103\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\b3\u0010 \u001a3\u00104\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0010¢\u0006\u0004\b4\u0010\u001d\u001a5\u00107\u001a\u00020\u0004*\u00020\u00032\u0006\u00106\u001a\u0002052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\b7\u00108\u001al\u0010=\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2M\u0010\u001b\u001aI\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(:\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(;\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(<\u0012\u0004\u0012\u00020\u001a\u0018\u000109¢\u0006\u0004\b=\u0010>\u001a-\u0010?\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\b?\u0010 \u001a-\u0010@\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\b@\u0010 \u001a-\u0010A\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bA\u0010 \u001a-\u0010B\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bB\u0010 \u001a-\u0010C\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bC\u0010 \u001a-\u0010D\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bD\u0010 \u001a-\u0010E\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bE\u0010 \u001a-\u0010F\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bF\u0010 \u001a-\u0010G\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bG\u0010 \u001a-\u0010H\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bH\u0010 \u001a-\u0010I\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001e¢\u0006\u0004\bI\u0010 \u001a-\u0010J\u001a\u00020\u0004*\u00020\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001e¢\u0006\u0004\bJ\u0010 \"(\u0010O\u001a\u00020\f*\u00020\u00032\u0006\u0010K\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u0010M\"\u0004\bN\u0010\u000f\"/\u0010U\u001a\u00020\f*\u00020\u00032\u0006\u0010P\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bQ\u0010M\"\u0004\bR\u0010\u000f*\u0004\bS\u0010T\"/\u0010\\\u001a\u00020V*\u00020\u00032\u0006\u0010P\u001a\u00020V8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bW\u0010X\"\u0004\bY\u0010Z*\u0004\b[\u0010T\"/\u0010`\u001a\u00020\f*\u00020\u00032\u0006\u0010P\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b]\u0010M\"\u0004\b^\u0010\u000f*\u0004\b_\u0010T\"/\u0010g\u001a\u00020a*\u00020\u00032\u0006\u0010P\u001a\u00020a8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bb\u0010c\"\u0004\bd\u0010e*\u0004\bf\u0010T\"/\u0010m\u001a\u00020\u001a*\u00020\u00032\u0006\u0010P\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bh\u0010i\"\u0004\bj\u0010k*\u0004\bl\u0010T\"5\u0010n\u001a\u00020\u001a*\u00020\u00032\u0006\u0010P\u001a\u00020\u001a8F@FX\u0087\u008e\u0002¢\u0006\u0018\u0012\u0004\bp\u0010\u0006\u001a\u0004\bn\u0010i\"\u0004\bo\u0010k*\u0004\bq\u0010T\"/\u0010r\u001a\u00020\u001a*\u00020\u00032\u0006\u0010P\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\br\u0010i\"\u0004\bs\u0010k*\u0004\bt\u0010T\"/\u0010{\u001a\u00020u*\u00020\u00032\u0006\u0010P\u001a\u00020u8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bv\u0010w\"\u0004\bx\u0010y*\u0004\bz\u0010T\"1\u0010\u0081\u0001\u001a\u00020#*\u00020\u00032\u0006\u0010P\u001a\u00020#8F@FX\u0086\u008e\u0002¢\u0006\u0013\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007f*\u0005\b\u0080\u0001\u0010T\"7\u0010\u0088\u0001\u001a\u00030\u0082\u0001*\u00020\u00032\u0007\u0010P\u001a\u00030\u0082\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001*\u0005\b\u0087\u0001\u0010T\"7\u0010\u008c\u0001\u001a\u00030\u0082\u0001*\u00020\u00032\u0007\u0010P\u001a\u00030\u0082\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u0089\u0001\u0010\u0084\u0001\"\u0006\b\u008a\u0001\u0010\u0086\u0001*\u0005\b\u008b\u0001\u0010T\"5\u0010\u0091\u0001\u001a\u00030\u008d\u0001*\u00020\u00032\u0007\u0010P\u001a\u00030\u008d\u00018F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u008e\u0001\u0010c\"\u0005\b\u008f\u0001\u0010e*\u0005\b\u0090\u0001\u0010T\"3\u0010\u0095\u0001\u001a\u00020\f*\u00020\u00032\u0006\u0010P\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u0092\u0001\u0010M\"\u0005\b\u0093\u0001\u0010\u000f*\u0005\b\u0094\u0001\u0010T\"-\u0010\u009a\u0001\u001a\u00020/*\u00020\u00032\u0006\u0010K\u001a\u00020/8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001\"5\u0010\u009e\u0001\u001a\u00020/*\u00020\u00032\u0006\u0010P\u001a\u00020/8F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u009b\u0001\u0010\u0097\u0001\"\u0006\b\u009c\u0001\u0010\u0099\u0001*\u0005\b\u009d\u0001\u0010T\"3\u0010\u009f\u0001\u001a\u00020\u001a*\u00020\u00032\u0006\u0010P\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u009f\u0001\u0010i\"\u0005\b \u0001\u0010k*\u0005\b¡\u0001\u0010T\"5\u0010¥\u0001\u001a\u00020/*\u00020\u00032\u0006\u0010P\u001a\u00020/8F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b¢\u0001\u0010\u0097\u0001\"\u0006\b£\u0001\u0010\u0099\u0001*\u0005\b¤\u0001\u0010T\"5\u0010©\u0001\u001a\u00020/*\u00020\u00032\u0006\u0010P\u001a\u00020/8F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b¦\u0001\u0010\u0097\u0001\"\u0006\b§\u0001\u0010\u0099\u0001*\u0005\b¨\u0001\u0010T\"7\u0010°\u0001\u001a\u00030ª\u0001*\u00020\u00032\u0007\u0010P\u001a\u00030ª\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001*\u0005\b¯\u0001\u0010T\"3\u0010´\u0001\u001a\u00020\u001a*\u00020\u00032\u0006\u0010P\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b±\u0001\u0010i\"\u0005\b²\u0001\u0010k*\u0005\b³\u0001\u0010T\"7\u0010»\u0001\u001a\u00030µ\u0001*\u00020\u00032\u0007\u0010P\u001a\u00030µ\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001*\u0005\bº\u0001\u0010T\"7\u0010Â\u0001\u001a\u00030¼\u0001*\u00020\u00032\u0007\u0010P\u001a\u00030¼\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001*\u0005\bÁ\u0001\u0010T\"7\u0010É\u0001\u001a\u00030Ã\u0001*\u00020\u00032\u0007\u0010P\u001a\u00030Ã\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001*\u0005\bÈ\u0001\u0010T\"3\u0010Ê\u0001\u001a\u00020\u001a*\u00020\u00032\u0006\u0010P\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\bÊ\u0001\u0010i\"\u0005\bË\u0001\u0010k*\u0005\bÌ\u0001\u0010T¨\u0006Í\u0001"}, d2 = {"T", "G0", "()Ljava/lang/Object;", "Ld3/f0;", "", "s", "(Ld3/f0;)V", "j", "t", "Q", "i", "N", "", "description", "m", "(Ld3/f0;Ljava/lang/String;)V", "Lkotlin/Function1;", "", "", "mapping", "u", "(Ld3/f0;Lkotlin/jvm/functions/Function1;)V", "Y", "label", "", "Lg3/u2;", "", "action", "q", "(Ld3/f0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "z", "(Ld3/f0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "D", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "x", "y", "(Ld3/f0;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "Le2/e;", "offset", "Lkotlin/coroutines/Continuation;", "V", "(Ld3/f0;Lkotlin/jvm/functions/Function2;)V", "W", "Lg3/e;", "u0", "y0", "E0", "b", "v", "Ll3/t;", "imeActionType", "B", "(Ld3/f0;ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function3;", "startIndex", "endIndex", "relativeToOriginalText", "o0", "(Ld3/f0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", "e", "g", "O", "n", "d", "k", "R", "L", "F", "H", "J", "o", "value", "getContentDescription", "(Ld3/f0;)Ljava/lang/String;", "d0", "contentDescription", "<set-?>", "getStateDescription", "r0", "getStateDescription$delegate", "(Ld3/f0;)Ljava/lang/Object;", "stateDescription", "Ld3/i;", "getProgressBarRangeInfo", "(Ld3/f0;)Ld3/i;", "l0", "(Ld3/f0;Ld3/i;)V", "getProgressBarRangeInfo$delegate", "progressBarRangeInfo", "getPaneTitle", "k0", "getPaneTitle$delegate", "paneTitle", "Ld3/g;", "getLiveRegion", "(Ld3/f0;)I", "j0", "(Ld3/f0;I)V", "getLiveRegion$delegate", "liveRegion", "getFocused", "(Ld3/f0;)Z", "g0", "(Ld3/f0;Z)V", "getFocused$delegate", "focused", "isContainer", "b0", "isContainer$annotations", "isContainer$delegate", "isTraversalGroup", "B0", "isTraversalGroup$delegate", "Lz1/q;", "getContentDataType", "(Ld3/f0;)Lz1/q;", "c0", "(Ld3/f0;Lz1/q;)V", "getContentDataType$delegate", "contentDataType", "getTraversalIndex", "(Ld3/f0;)F", "C0", "(Ld3/f0;F)V", "getTraversalIndex$delegate", "traversalIndex", "Ld3/l;", "getHorizontalScrollAxisRange", "(Ld3/f0;)Ld3/l;", "h0", "(Ld3/f0;Ld3/l;)V", "getHorizontalScrollAxisRange$delegate", "horizontalScrollAxisRange", "getVerticalScrollAxisRange", "D0", "getVerticalScrollAxisRange$delegate", "verticalScrollAxisRange", "Ld3/j;", "getRole", "m0", "getRole$delegate", "role", "getTestTag", "s0", "getTestTag$delegate", "testTag", "getText", "(Ld3/f0;)Lg3/e;", "t0", "(Ld3/f0;Lg3/e;)V", "text", "getTextSubstitution", "x0", "getTextSubstitution$delegate", "textSubstitution", "isShowingTextSubstitution", "q0", "isShowingTextSubstitution$delegate", "getInputText", "i0", "getInputText$delegate", "inputText", "getEditableText", "f0", "getEditableText$delegate", "editableText", "Lg3/x2;", "getTextSelectionRange", "(Ld3/f0;)J", "w0", "(Ld3/f0;J)V", "getTextSelectionRange$delegate", "textSelectionRange", "getSelected", "n0", "getSelected$delegate", "selected", "Ld3/b;", "getCollectionInfo", "(Ld3/f0;)Ld3/b;", "Z", "(Ld3/f0;Ld3/b;)V", "getCollectionInfo$delegate", "collectionInfo", "Ld3/c;", "getCollectionItemInfo", "(Ld3/f0;)Ld3/c;", "a0", "(Ld3/f0;Ld3/c;)V", "getCollectionItemInfo$delegate", "collectionItemInfo", "Lf3/a;", "getToggleableState", "(Ld3/f0;)Lf3/a;", "A0", "(Ld3/f0;Lf3/a;)V", "getToggleableState$delegate", "toggleableState", "isEditable", "e0", "isEditable$delegate", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt\n*L\n1#1,1558:1\n481#1:1559\n*S KotlinDebug\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt\n*L\n519#1:1559\n*E\n"})
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty<Object>[] f11775a = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "isSensitiveData", "isSensitiveData(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentDataType;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "inputText", "getInputText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "shape", "getShape(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/graphics/Shape;", 1)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(d0.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1))};

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "it", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<List<Float>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f11776a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0<Float> function0) {
            super(1);
            this.f11776a = function0;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(List<Float> list) {
            boolean z6;
            Float f6 = (Float) this.f11776a.invoke();
            if (f6 == null) {
                z6 = false;
            } else {
                list.add(f6);
                z6 = true;
            }
            return Boolean.valueOf(z6);
        }
    }

    static {
        a0 a0Var = a0.f11719a;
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
        n.f11821a.d();
    }

    public static /* synthetic */ void A(f0 f0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        z(f0Var, str, function0);
    }

    public static final void A0(f0 f0Var, f3.a aVar) {
        a0.f11719a.M().f(f0Var, f11775a[24], aVar);
    }

    public static final void B(f0 f0Var, int i6, String str, Function0<Boolean> function0) {
        f0Var.c(a0.f11719a.m(), t.j(i6));
        f0Var.c(n.f11821a.m(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void B0(f0 f0Var, boolean z6) {
        a0.f11719a.w().f(f0Var, f11775a[6], Boolean.valueOf(z6));
    }

    public static /* synthetic */ void C(f0 f0Var, int i6, String str, Function0 function0, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        B(f0Var, i6, str, function0);
    }

    public static final void C0(f0 f0Var, float f6) {
        a0.f11719a.N().f(f0Var, f11775a[10], Float.valueOf(f6));
    }

    public static final void D(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.n(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void D0(f0 f0Var, ScrollAxisRange scrollAxisRange) {
        a0.f11719a.O().f(f0Var, f11775a[12], scrollAxisRange);
    }

    public static /* synthetic */ void E(f0 f0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        D(f0Var, str, function0);
    }

    public static final void E0(f0 f0Var, String str, Function1<? super Boolean, Boolean> function1) {
        f0Var.c(n.f11821a.B(), new AccessibilityAction(str, (Function) function1));
    }

    public static final void F(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.o(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void F0(f0 f0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        E0(f0Var, str, function1);
    }

    public static /* synthetic */ void G(f0 f0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        F(f0Var, str, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T G0() {
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    public static final void H(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.p(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void I(f0 f0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        H(f0Var, str, function0);
    }

    public static final void J(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.q(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void K(f0 f0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        J(f0Var, str, function0);
    }

    public static final void L(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.r(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void M(f0 f0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        L(f0Var, str, function0);
    }

    public static final void N(f0 f0Var) {
        f0Var.c(a0.f11719a.B(), Unit.INSTANCE);
    }

    public static final void O(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.s(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void P(f0 f0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        O(f0Var, str, function0);
    }

    public static final void Q(f0 f0Var) {
        f0Var.c(a0.f11719a.t(), Unit.INSTANCE);
    }

    public static final void R(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.t(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void S(f0 f0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        R(f0Var, str, function0);
    }

    public static final void T(f0 f0Var, String str, Function2<? super Float, ? super Float, Boolean> function2) {
        f0Var.c(n.f11821a.u(), new AccessibilityAction(str, function2));
    }

    public static /* synthetic */ void U(f0 f0Var, String str, Function2 function2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        T(f0Var, str, function2);
    }

    public static final void V(f0 f0Var, Function2<? super e, ? super Continuation<? super e>, ? extends Object> function2) {
        f0Var.c(n.f11821a.v(), function2);
    }

    public static final void W(f0 f0Var, String str, Function1<? super Integer, Boolean> function1) {
        f0Var.c(n.f11821a.w(), new AccessibilityAction(str, (Function) function1));
    }

    public static /* synthetic */ void X(f0 f0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        W(f0Var, str, function1);
    }

    public static final void Y(f0 f0Var) {
        f0Var.c(a0.f11719a.E(), Unit.INSTANCE);
    }

    public static final void Z(f0 f0Var, b bVar) {
        a0.f11719a.a().f(f0Var, f11775a[22], bVar);
    }

    public static final void a0(f0 f0Var, c cVar) {
        a0.f11719a.b().f(f0Var, f11775a[23], cVar);
    }

    public static final void b(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.a(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void b0(f0 f0Var, boolean z6) {
        a0.f11719a.q().f(f0Var, f11775a[5], Boolean.valueOf(z6));
    }

    public static /* synthetic */ void c(f0 f0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        b(f0Var, str, function0);
    }

    public static final void c0(f0 f0Var, q qVar) {
        a0.f11719a.c().f(f0Var, f11775a[9], qVar);
    }

    public static final void d(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.b(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void d0(f0 f0Var, String str) {
        f0Var.c(a0.f11719a.d(), CollectionsKt.listOf(str));
    }

    public static final void e(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.c(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void e0(f0 f0Var, boolean z6) {
        a0.f11719a.s().f(f0Var, f11775a[25], Boolean.valueOf(z6));
    }

    public static /* synthetic */ void f(f0 f0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        e(f0Var, str, function0);
    }

    public static final void f0(f0 f0Var, g3.e eVar) {
        a0.f11719a.g().f(f0Var, f11775a[18], eVar);
    }

    public static final void g(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.e(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void g0(f0 f0Var, boolean z6) {
        a0.f11719a.i().f(f0Var, f11775a[4], Boolean.valueOf(z6));
    }

    public static /* synthetic */ void h(f0 f0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        g(f0Var, str, function0);
    }

    public static final void h0(f0 f0Var, ScrollAxisRange scrollAxisRange) {
        a0.f11719a.l().f(f0Var, f11775a[11], scrollAxisRange);
    }

    public static final void i(f0 f0Var) {
        f0Var.c(a0.f11719a.r(), Unit.INSTANCE);
    }

    public static final void i0(f0 f0Var, g3.e eVar) {
        a0.f11719a.o().f(f0Var, f11775a[17], eVar);
    }

    public static final void j(f0 f0Var) {
        f0Var.c(a0.f11719a.f(), Unit.INSTANCE);
    }

    public static final void j0(f0 f0Var, int i6) {
        a0.f11719a.y().f(f0Var, f11775a[3], g.c(i6));
    }

    public static final void k(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.f(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void k0(f0 f0Var, String str) {
        a0.f11719a.A().f(f0Var, f11775a[2], str);
    }

    public static /* synthetic */ void l(f0 f0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        k(f0Var, str, function0);
    }

    public static final void l0(f0 f0Var, ProgressBarRangeInfo progressBarRangeInfo) {
        a0.f11719a.C().f(f0Var, f11775a[1], progressBarRangeInfo);
    }

    public static final void m(f0 f0Var, String str) {
        f0Var.c(a0.f11719a.h(), str);
    }

    public static final void m0(f0 f0Var, int i6) {
        a0.f11719a.D().f(f0Var, f11775a[13], j.j(i6));
    }

    public static final void n(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.g(), new AccessibilityAction(str, (Function) function0));
    }

    public static final void n0(f0 f0Var, boolean z6) {
        a0.f11719a.F().f(f0Var, f11775a[21], Boolean.valueOf(z6));
    }

    public static final void o(f0 f0Var, String str, Function0<Float> function0) {
        f0Var.c(n.f11821a.h(), new AccessibilityAction(str, new a(function0)));
    }

    public static final void o0(f0 f0Var, String str, Function3<? super Integer, ? super Integer, ? super Boolean, Boolean> function3) {
        f0Var.c(n.f11821a.y(), new AccessibilityAction(str, (Function) function3));
    }

    public static /* synthetic */ void p(f0 f0Var, String str, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        o(f0Var, str, function0);
    }

    public static /* synthetic */ void p0(f0 f0Var, String str, Function3 function3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        o0(f0Var, str, function3);
    }

    public static final void q(f0 f0Var, String str, Function1<? super List<TextLayoutResult>, Boolean> function1) {
        f0Var.c(n.f11821a.i(), new AccessibilityAction(str, (Function) function1));
    }

    public static final void q0(f0 f0Var, boolean z6) {
        a0.f11719a.v().f(f0Var, f11775a[16], Boolean.valueOf(z6));
    }

    public static /* synthetic */ void r(f0 f0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        q(f0Var, str, function1);
    }

    public static final void r0(f0 f0Var, String str) {
        a0.f11719a.H().f(f0Var, f11775a[0], str);
    }

    public static final void s(f0 f0Var) {
        f0Var.c(a0.f11719a.j(), Unit.INSTANCE);
    }

    public static final void s0(f0 f0Var, String str) {
        a0.f11719a.I().f(f0Var, f11775a[14], str);
    }

    public static final void t(f0 f0Var) {
        f0Var.c(a0.f11719a.k(), Unit.INSTANCE);
    }

    public static final void t0(f0 f0Var, g3.e eVar) {
        f0Var.c(a0.f11719a.J(), CollectionsKt.listOf(eVar));
    }

    public static final void u(f0 f0Var, Function1<Object, Integer> function1) {
        f0Var.c(a0.f11719a.n(), function1);
    }

    public static final void u0(f0 f0Var, String str, Function1<? super g3.e, Boolean> function1) {
        f0Var.c(n.f11821a.z(), new AccessibilityAction(str, (Function) function1));
    }

    public static final void v(f0 f0Var, String str, Function1<? super g3.e, Boolean> function1) {
        f0Var.c(n.f11821a.j(), new AccessibilityAction(str, (Function) function1));
    }

    public static /* synthetic */ void v0(f0 f0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        u0(f0Var, str, function1);
    }

    public static /* synthetic */ void w(f0 f0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        v(f0Var, str, function1);
    }

    public static final void w0(f0 f0Var, long j6) {
        a0.f11719a.K().f(f0Var, f11775a[19], x2.b(j6));
    }

    public static final void x(f0 f0Var, String str, Function1<? super g3.e, Boolean> function1) {
        f0Var.c(n.f11821a.k(), new AccessibilityAction(str, (Function) function1));
    }

    public static final void x0(f0 f0Var, g3.e eVar) {
        a0.f11719a.L().f(f0Var, f11775a[15], eVar);
    }

    public static /* synthetic */ void y(f0 f0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        x(f0Var, str, function1);
    }

    public static final void y0(f0 f0Var, String str, Function1<? super g3.e, Boolean> function1) {
        f0Var.c(n.f11821a.A(), new AccessibilityAction(str, (Function) function1));
    }

    public static final void z(f0 f0Var, String str, Function0<Boolean> function0) {
        f0Var.c(n.f11821a.l(), new AccessibilityAction(str, (Function) function0));
    }

    public static /* synthetic */ void z0(f0 f0Var, String str, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = null;
        }
        y0(f0Var, str, function1);
    }
}
