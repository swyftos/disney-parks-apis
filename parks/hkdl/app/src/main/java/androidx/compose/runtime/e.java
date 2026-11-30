package androidx.compose.runtime;

import androidx.collection.h1;
import androidx.collection.t0;
import androidx.collection.u0;
import androidx.collection.y0;
import com.baidu.location.LocationConst;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.a3;
import p008k1.b2;
import p008k1.c3;
import p008k1.e3;
import p008k1.j1;
import p008k1.k1;
import p008k1.l2;
import p008k1.s2;
import p008k1.u1;
import p008k1.w0;
import p008k1.x1;
import p008k1.x2;
import p008k1.y1;
import p008k1.y2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B'\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001f\u0010\u001bJ\u000f\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010\u001bJ\u001f\u0010#\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\u00102\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040%2\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010\u001bJ\u0017\u0010*\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00102\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J!\u00103\u001a\u00020\u00142\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b3\u00104J)\u00108\u001a\u0002072\u0006\u00101\u001a\u0002002\u0006\u00106\u001a\u0002052\b\u00102\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b8\u00109J\u001b\u0010;\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00040:H\u0002¢\u0006\u0004\b;\u0010<J\u0011\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b@\u0010\u0013J\u001d\u0010A\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\bA\u0010\u0013J\u001d\u0010B\u001a\u00020\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\bB\u0010CJ\u001d\u0010D\u001a\u00020\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\bD\u0010CJ\u001f\u0010H\u001a\u00020\u00102\u000e\u0010G\u001a\n\u0012\u0004\u0012\u00020F\u0018\u00010EH\u0000¢\u0006\u0004\bH\u0010IJ\u001d\u0010J\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\bJ\u0010\u0013J\u000f\u0010K\u001a\u00020\u0010H\u0000¢\u0006\u0004\bK\u0010\u001bJ\u000f\u0010L\u001a\u00020\u0010H\u0016¢\u0006\u0004\bL\u0010\u001bJ\u001d\u0010M\u001a\u00020\u00102\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040%H\u0016¢\u0006\u0004\bM\u0010NJ\u001d\u0010O\u001a\u00020\u00142\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040%H\u0016¢\u0006\u0004\bO\u0010PJ\u001d\u0010R\u001a\u00020\u00102\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\bR\u0010SJ)\u0010V\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00040U0T2\u0006\u00106\u001a\u000205H\u0000¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\bX\u0010+J\u0017\u0010Y\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\bY\u0010+J\u000f\u0010Z\u001a\u00020\u0014H\u0016¢\u0006\u0004\bZ\u0010\u001dJ+\u0010]\u001a\u00020\u00102\u001a\u0010\\\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020[\u0012\u0006\u0012\u0004\u0018\u00010[0U0TH\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010a\u001a\u00020\u00102\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u0010H\u0016¢\u0006\u0004\bc\u0010\u001bJ\u000f\u0010d\u001a\u00020\u0010H\u0016¢\u0006\u0004\bd\u0010\u001bJ\u000f\u0010e\u001a\u00020\u0010H\u0016¢\u0006\u0004\be\u0010\u001bJ\u000f\u0010f\u001a\u00020\u0010H\u0016¢\u0006\u0004\bf\u0010\u001bJ\u000f\u0010g\u001a\u00020\u0010H\u0016¢\u0006\u0004\bg\u0010\u001bJ5\u0010k\u001a\u00028\u0000\"\u0004\b\u0000\u0010*2\b\u0010h\u001a\u0004\u0018\u00010\u00012\u0006\u0010j\u001a\u00020i2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\bk\u0010lJ\u001b\u0010o\u001a\u0004\u0018\u00010m2\b\u0010n\u001a\u0004\u0018\u00010mH\u0016¢\u0006\u0004\bo\u0010pJ!\u0010q\u001a\u0002072\u0006\u00101\u001a\u0002002\b\u00102\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bq\u0010rJ\u0017\u0010s\u001a\u00020\u00102\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\bs\u0010tJ\u001f\u0010u\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\bu\u0010vJ\u001b\u0010x\u001a\u00020\u00102\n\u0010`\u001a\u0006\u0012\u0002\b\u00030wH\u0000¢\u0006\u0004\bx\u0010yJ\u000f\u0010z\u001a\u00020\u0010H\u0016¢\u0006\u0004\bz\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078G¢\u0006\f\n\u0004\bX\u0010{\u001a\u0004\b|\u0010}R\u0018\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010~R+\u0010\u0082\u0001\u001a\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u007fj\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\u0080\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bg\u0010\u0081\u0001R\u001c\u0010\u0086\u0001\u001a\u00070\u0004j\u0003`\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R%\u0010\u008b\u0001\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u00018\u0002X\u0082\u0004¢\u0006\u000e\n\u0005\b@\u0010\u0089\u0001\u0012\u0005\b\u008a\u0001\u0010\u001bR&\u0010\u0091\u0001\u001a\u00030\u008c\u00018\u0000X\u0080\u0004¢\u0006\u0016\n\u0005\bs\u0010\u008d\u0001\u0012\u0005\b\u0090\u0001\u0010\u001b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\"\u0010\u0093\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002000:8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bO\u0010\u0092\u0001R\u001d\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u0002000\u0094\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bA\u0010\u0095\u0001R\u001d\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u0002000\u0094\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bD\u0010\u0095\u0001R&\u0010\u0098\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030w0:8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\be\u0010\u0092\u0001R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bJ\u0010\u0099\u0001R\u0016\u0010\u009a\u0001\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bd\u0010\u0099\u0001R\"\u0010\u009b\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002000:8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b]\u0010\u0092\u0001R$\u0010\u009c\u0001\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u00040:8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bk\u0010\u0092\u0001R.\u0010¢\u0001\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u001d\n\u0005\bZ\u0010\u009d\u0001\u0012\u0005\b¡\u0001\u0010\u001b\u001a\u0005\b\u009e\u0001\u0010\u001d\"\u0006\b\u009f\u0001\u0010 \u0001R\u0019\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bo\u0010£\u0001R\u001b\u0010¦\u0001\u001a\u0005\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\ba\u0010¥\u0001R\u001a\u0010¨\u0001\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bq\u0010§\u0001R\u0017\u0010©\u0001\u001a\u00020i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010\u001eR\u001f\u0010®\u0001\u001a\u00030ª\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bM\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R\u0017\u0010±\u0001\u001a\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bc\u0010°\u0001R \u0010·\u0001\u001a\u00030²\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001R\u0018\u0010¹\u0001\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bY\u0010¸\u0001R\u001b\u0010»\u0001\u001a\u00020\u00148\u0006¢\u0006\u000f\n\u0006\bº\u0001\u0010\u009d\u0001\u001a\u0005\b»\u0001\u0010\u001dR\u0016\u0010`\u001a\u00020i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010\u001eR.\u0010Á\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0005\bÀ\u0001\u0010\u0013R\u0016\u0010Ã\u0001\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÂ\u0001\u0010\u001dR\u0016\u0010Ä\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010\u001dR\u0016\u0010Å\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010\u001dR\u0016\u0010Æ\u0001\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bº\u0001\u0010\u001d¨\u0006Ç\u0001"}, d2 = {"Landroidx/compose/runtime/e;", "Lk1/j0;", "Lk1/a3;", "Lk1/l2;", "", "Lk1/u1;", "Lx1/s;", "Lk1/t;", "parent", "Lk1/c;", "applier", "Lkotlin/coroutines/CoroutineContext;", "recomposeContext", "<init>", "(Lk1/t;Lk1/c;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/Function0;", "", "content", "F", "(Lkotlin/jvm/functions/Function2;)V", "", "reusable", "Lk1/x1;", "G", "(ZLkotlin/jvm/functions/Function2;)Lk1/x1;", "H", "L", "()V", "E", "()Z", "I", "J", "K", "value", "forgetConditionalScopes", "A", "(Ljava/lang/Object;Z)V", "", "values", "B", "(Ljava/util/Set;Z)V", "D", "R", "(Ljava/lang/Object;)V", "Ll1/a;", "changes", "C", "(Ll1/a;)V", "Landroidx/compose/runtime/p;", "scope", "instance", "X", "(Landroidx/compose/runtime/p;Ljava/lang/Object;)Z", "Lk1/b;", "anchor", "Lk1/w0;", "Q", "(Landroidx/compose/runtime/p;Lk1/b;Ljava/lang/Object;)Lk1/w0;", "Lm1/g;", "W", "()Landroidx/collection/t0;", "Lx1/l;", "S", "()Lx1/l;", "e", "h", "b", "(Lkotlin/jvm/functions/Function2;)Lk1/x1;", "i", "Landroidx/collection/h1;", "Lk1/y2;", "ignoreSet", "T", "(Landroidx/collection/h1;)V", "k", "Y", "dispose", "t", "(Ljava/util/Set;)V", "g", "(Ljava/util/Set;)Z", "block", "s", "(Lkotlin/jvm/functions/Function0;)V", "", "Lkotlin/Pair;", "M", "(Lk1/b;)Ljava/util/List;", "a", "w", "o", "Lk1/k1;", "references", "m", "(Ljava/util/List;)V", "Lk1/j1;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "q", "(Lk1/j1;)V", "u", "l", "j", "y", "c", "to", "", "groupIndex", "n", "(Lk1/j0;ILkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lk1/e3;", "shouldPause", "p", "(Lk1/e3;)Lk1/e3;", "r", "(Landroidx/compose/runtime/p;Ljava/lang/Object;)Lk1/w0;", "f", "(Landroidx/compose/runtime/p;)V", "V", "(Ljava/lang/Object;Landroidx/compose/runtime/p;)V", "Landroidx/compose/runtime/h;", "U", "(Landroidx/compose/runtime/h;)V", "deactivate", "Lk1/t;", "getParent", "()Lk1/t;", "Lk1/c;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/internal/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "pendingModifications", "Landroidx/compose/runtime/platform/SynchronizedObject;", "d", "Ljava/lang/Object;", "lock", "", "Lk1/x2;", "Ljava/util/Set;", "getAbandonSet$annotations", "abandonSet", "Landroidx/compose/runtime/t;", "Landroidx/compose/runtime/t;", "P", "()Landroidx/compose/runtime/t;", "getSlotTable$runtime$annotations", "slotTable", "Landroidx/collection/t0;", "observations", "Landroidx/collection/u0;", "Landroidx/collection/u0;", "invalidatedScopes", "conditionallyInvalidatedScopes", "derivedStates", "Ll1/a;", "lateChanges", "observationsProcessed", "invalidations", "Z", "getPendingInvalidScopes$runtime", "setPendingInvalidScopes$runtime", "(Z)V", "getPendingInvalidScopes$runtime$annotations", "pendingInvalidScopes", "Lk1/e3;", "Lk1/y1;", "Lk1/y1;", "pendingPausedComposition", "Landroidx/compose/runtime/e;", "invalidationDelegate", "invalidationDelegateGroup", "Lk1/e0;", "Lk1/e0;", "O", "()Lk1/e0;", "observerHolder", "Ls1/d0;", "Ls1/d0;", "rememberManager", "Landroidx/compose/runtime/b;", "v", "Landroidx/compose/runtime/b;", "getComposer$runtime", "()Landroidx/compose/runtime/b;", "composer", "Lkotlin/coroutines/CoroutineContext;", "_recomposeContext", "x", "isRoot", "z", "Lkotlin/jvm/functions/Function2;", "getComposable", "()Lkotlin/jvm/functions/Function2;", "setComposable", "composable", "N", "areChildrenComposing", "isComposing", "isDisposed", "hasInvalidations", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 5 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 6 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/RememberEventDispatcher\n+ 7 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n+ 8 ScatterSetWrapper.kt\nandroidx/compose/runtime/collection/ScatterSetWrapperKt\n+ 9 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 10 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 13 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 14 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 15 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n+ 16 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n+ 17 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 18 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 19 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n+ 20 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1447:1\n1194#1,2:1477\n1378#1,3:1479\n1184#1,6:1483\n1382#1,2:1490\n1385#1:1499\n1196#1,4:1500\n1184#1,6:1505\n1194#1,2:2075\n1378#1,3:2077\n1184#1,6:2080\n1382#1,2:2087\n1385#1:2096\n1196#1,4:2097\n1194#1,2:2113\n1378#1,3:2115\n1382#1,2:2119\n1385#1:2128\n1196#1,4:2129\n1194#1,2:2230\n1378#1,3:2232\n1382#1,2:2236\n1385#1:2245\n1196#1,4:2246\n1194#1,2:2251\n1378#1,3:2253\n1382#1,2:2257\n1385#1:2266\n1196#1,4:2267\n1194#1,2:2272\n1378#1,3:2274\n1382#1,2:2285\n1385#1:2294\n1196#1,4:2295\n1378#1,3:2299\n1382#1,2:2303\n1385#1:2312\n25#2,5:1448\n33#2:1454\n33#2:1467\n33#2:1468\n33#2:1469\n33#2:1482\n33#2:1504\n33#2:1511\n33#2:1530\n33#2:1531\n33#2:2038\n33#2:2074\n33#2:2229\n33#2:2250\n33#2:2271\n33#2:2320\n33#2:2323\n33#2:2324\n33#2:2325\n33#2:2394\n1#3:1453\n1#3:1489\n1#3:1523\n1#3:2086\n1#3:2118\n1#3:2140\n1#3:2154\n1#3:2235\n1#3:2256\n1#3:2284\n1#3:2302\n1#3:2376\n1#3:2409\n49#4,4:1455\n49#4,4:1459\n49#4,4:1463\n49#4,4:1512\n49#4,4:2382\n49#4,4:2395\n91#5:1470\n34#5,5:1471\n92#5:1476\n106#5:2101\n34#5,5:2102\n107#5:2107\n34#5,3:2379\n38#5:2386\n87#6,7:1492\n87#6,3:1516\n91#6,3:1527\n87#6,7:2089\n87#6,7:2121\n87#6,3:2133\n91#6,3:2144\n87#6,7:2238\n87#6,7:2259\n87#6,7:2277\n87#6,7:2287\n87#6,7:2305\n87#6,7:2313\n87#6,7:2387\n87#6,3:2402\n91#6,3:2413\n175#7,4:1519\n180#7,3:1524\n175#7,4:2136\n180#7,3:2141\n175#7,4:2150\n180#7,3:2155\n175#7,4:2405\n180#7,3:2410\n41#8,3:1532\n46#8:1560\n48#8:1563\n41#8,3:1666\n46#8:1728\n48#8:1756\n231#9,3:1535\n200#9,7:1538\n211#9,3:1546\n214#9,9:1550\n234#9:1559\n200#9,16:1587\n217#9,6:1607\n231#9,3:1637\n200#9,7:1640\n211#9,3:1648\n214#9,9:1652\n234#9:1661\n231#9,3:1669\n200#9,7:1672\n211#9,3:1680\n214#9,2:1684\n231#9,3:1692\n200#9,7:1695\n211#9,3:1703\n214#9,9:1707\n234#9:1716\n217#9,6:1721\n234#9:1727\n231#9,3:1730\n200#9,7:1733\n211#9,3:1741\n214#9,9:1745\n234#9:1754\n200#9,7:1779\n211#9,3:1787\n214#9,2:1791\n217#9,6:1797\n200#9,7:1843\n211#9,3:1851\n214#9,2:1855\n217#9,6:1861\n200#9,16:1907\n217#9,6:1927\n200#9,7:1953\n211#9,3:1961\n214#9,2:1965\n217#9,6:1971\n231#9,3:2009\n200#9,7:2012\n211#9,3:2020\n214#9,9:2024\n234#9:2033\n231#9,3:2045\n200#9,7:2048\n211#9,3:2056\n214#9,9:2060\n234#9:2069\n200#9,16:2184\n217#9,6:2204\n231#9,3:2333\n200#9,7:2336\n211#9,3:2344\n214#9,9:2348\n234#9:2357\n1399#10:1545\n1270#10:1549\n1399#10:1572\n1270#10:1576\n1399#10:1647\n1270#10:1651\n1399#10:1679\n1270#10:1683\n1399#10:1702\n1270#10:1706\n1399#10:1740\n1270#10:1744\n1399#10:1765\n1270#10:1769\n1399#10:1786\n1270#10:1790\n1399#10:1829\n1270#10:1833\n1399#10:1850\n1270#10:1854\n1399#10:1893\n1270#10:1897\n1399#10:1960\n1270#10:1964\n1399#10:1988\n1270#10:1992\n1399#10:2019\n1270#10:2023\n1399#10:2055\n1270#10:2059\n1399#10:2170\n1270#10:2174\n1399#10:2343\n1270#10:2347\n1863#11,2:1561\n1863#11:1729\n1864#11:1755\n139#12:1564\n140#12,5:1580\n145#12,6:1614\n152#12:1630\n67#12,6:1631\n75#12,4:1662\n67#12,6:1686\n75#12,4:1717\n123#12:1757\n124#12,4:1773\n128#12,6:1804\n135#12:1820\n123#12:1821\n124#12,4:1837\n128#12,6:1868\n135#12:1884\n123#12:1885\n124#12,4:1901\n128#12,6:1934\n135#12:1950\n67#12,6:2003\n75#12,4:2034\n67#12,6:2039\n75#12,4:2070\n123#12:2162\n124#12,4:2178\n128#12,6:2211\n135#12:2227\n81#12:2326\n67#12,6:2327\n75#12,8:2358\n842#13:1565\n844#13:1579\n845#13,3:1620\n848#13:1629\n842#13:1758\n844#13:1772\n845#13,3:1810\n848#13:1819\n842#13:1822\n844#13:1836\n845#13,3:1874\n848#13:1883\n842#13:1886\n844#13:1900\n845#13,3:1940\n848#13:1949\n842#13:2163\n844#13:2177\n845#13,3:2217\n848#13:2226\n329#14,6:1566\n339#14,3:1573\n342#14,2:1577\n345#14,6:1623\n329#14,6:1759\n339#14,3:1766\n342#14,2:1770\n345#14,6:1813\n329#14,6:1823\n339#14,3:1830\n342#14,2:1834\n345#14,6:1877\n329#14,6:1887\n339#14,3:1894\n342#14,2:1898\n345#14,6:1943\n329#14,6:2164\n339#14,3:2171\n342#14,2:2175\n345#14,6:2220\n809#15,2:1585\n812#15,4:1603\n816#15:1613\n809#15,2:1777\n812#15,4:1793\n816#15:1803\n809#15,2:1841\n812#15,4:1857\n816#15:1867\n809#15,2:1905\n812#15,4:1923\n816#15:1933\n809#15,2:1951\n812#15,4:1967\n816#15:1977\n809#15,2:2182\n812#15,4:2200\n816#15:2210\n54#16:1978\n54#16:1995\n403#17,3:1979\n367#17,6:1982\n377#17,3:1989\n380#17,2:1993\n383#17,6:1996\n406#17:2002\n4809#18:2108\n4788#18,4:2109\n45#19,3:2147\n49#19:2158\n45#19,3:2159\n49#19:2228\n45#19,3:2399\n49#19:2416\n13409#20,2:2321\n11483#20,9:2366\n13409#20:2375\n13410#20:2377\n11492#20:2378\n*S KotlinDebug\n*F\n+ 1 Composition.kt\nandroidx/compose/runtime/CompositionImpl\n*L\n828#1:1477,2\n828#1:1479,3\n831#1:1483,6\n828#1:1490,2\n828#1:1499\n828#1:1500,4\n841#1:1505,6\n1073#1:2075,2\n1073#1:2077,3\n1074#1:2080,6\n1073#1:2087,2\n1073#1:2096\n1073#1:2097,4\n1087#1:2113,2\n1087#1:2115,3\n1087#1:2119,2\n1087#1:2128\n1087#1:2129,4\n1148#1:2230,2\n1148#1:2232,3\n1148#1:2236,2\n1148#1:2245\n1148#1:2246,4\n1157#1:2251,2\n1157#1:2253,3\n1157#1:2257,2\n1157#1:2266\n1157#1:2267,4\n1167#1:2272,2\n1167#1:2274,3\n1167#1:2285,2\n1167#1:2294\n1167#1:2295,4\n1195#1:2299,3\n1195#1:2303,2\n1195#1:2312\n469#1:1448,5\n630#1:1454\n720#1:1467\n730#1:1468\n747#1:1469\n829#1:1482\n839#1:1504\n848#1:1511\n894#1:1530\n917#1:1531\n1052#1:2038\n1061#1:2074\n1147#1:2229\n1156#1:2250\n1166#1:2271\n1212#1:2320\n1216#1:2323\n1259#1:2324\n1293#1:2325\n1391#1:2394\n828#1:1489\n879#1:1523\n1073#1:2086\n1087#1:2118\n1093#1:2140\n1108#1:2154\n1148#1:2235\n1157#1:2256\n1167#1:2284\n1195#1:2302\n1365#1:2376\n1401#1:2409\n679#1:1455,4\n704#1:1459,4\n714#1:1463,4\n849#1:1512,4\n1368#1:2382,4\n1392#1:2395,4\n754#1:1470\n754#1:1471,5\n754#1:1476\n1086#1:2101\n1086#1:2102,5\n1086#1:2107\n1366#1:2379,3\n1366#1:2386\n828#1:1492,7\n876#1:1516,3\n876#1:1527,3\n1073#1:2089,7\n1087#1:2121,7\n1091#1:2133,3\n1091#1:2144,3\n1148#1:2238,7\n1157#1:2259,7\n1173#1:2277,7\n1167#1:2287,7\n1195#1:2305,7\n1207#1:2313,7\n1383#1:2387,7\n1398#1:2402,3\n1398#1:2413,3\n879#1:1519,4\n879#1:1524,3\n1093#1:2136,4\n1093#1:2141,3\n1108#1:2150,4\n1108#1:2155,3\n1401#1:2405,4\n1401#1:2410,3\n925#1:1532,3\n925#1:1560\n925#1:1563\n974#1:1666,3\n974#1:1728\n974#1:1756\n925#1:1535,3\n925#1:1538,7\n925#1:1546,3\n925#1:1550,9\n925#1:1559\n942#1:1587,16\n942#1:1607,6\n959#1:1637,3\n959#1:1640,7\n959#1:1648,3\n959#1:1652,9\n959#1:1661\n974#1:1669,3\n974#1:1672,7\n974#1:1680,3\n974#1:1684,2\n979#1:1692,3\n979#1:1695,7\n979#1:1703,3\n979#1:1707,9\n979#1:1716\n974#1:1721,6\n974#1:1727\n979#1:1730,3\n979#1:1733,7\n979#1:1741,3\n979#1:1745,9\n979#1:1754\n988#1:1779,7\n988#1:1787,3\n988#1:1791,2\n988#1:1797,6\n994#1:1843,7\n994#1:1851,3\n994#1:1855,2\n994#1:1861,6\n1001#1:1907,16\n1001#1:1927,6\n1003#1:1953,7\n1003#1:1961,3\n1003#1:1965,2\n1003#1:1971,6\n1043#1:2009,3\n1043#1:2012,7\n1043#1:2020,3\n1043#1:2024,9\n1043#1:2033\n1057#1:2045,3\n1057#1:2048,7\n1057#1:2056,3\n1057#1:2060,9\n1057#1:2069\n1128#1:2184,16\n1128#1:2204,6\n1323#1:2333,3\n1323#1:2336,7\n1323#1:2344,3\n1323#1:2348,9\n1323#1:2357\n925#1:1545\n925#1:1549\n942#1:1572\n942#1:1576\n959#1:1647\n959#1:1651\n974#1:1679\n974#1:1683\n979#1:1702\n979#1:1706\n979#1:1740\n979#1:1744\n988#1:1765\n988#1:1769\n988#1:1786\n988#1:1790\n994#1:1829\n994#1:1833\n994#1:1850\n994#1:1854\n1001#1:1893\n1001#1:1897\n1003#1:1960\n1003#1:1964\n1028#1:1988\n1028#1:1992\n1043#1:2019\n1043#1:2023\n1057#1:2055\n1057#1:2059\n1128#1:2170\n1128#1:2174\n1323#1:2343\n1323#1:2347\n925#1:1561,2\n974#1:1729\n974#1:1755\n942#1:1564\n942#1:1580,5\n942#1:1614,6\n942#1:1630\n959#1:1631,6\n959#1:1662,4\n979#1:1686,6\n979#1:1717,4\n988#1:1757\n988#1:1773,4\n988#1:1804,6\n988#1:1820\n994#1:1821\n994#1:1837,4\n994#1:1868,6\n994#1:1884\n1001#1:1885\n1001#1:1901,4\n1001#1:1934,6\n1001#1:1950\n1043#1:2003,6\n1043#1:2034,4\n1057#1:2039,6\n1057#1:2070,4\n1128#1:2162\n1128#1:2178,4\n1128#1:2211,6\n1128#1:2227\n1323#1:2326\n1323#1:2327,6\n1323#1:2358,8\n942#1:1565\n942#1:1579\n942#1:1620,3\n942#1:1629\n988#1:1758\n988#1:1772\n988#1:1810,3\n988#1:1819\n994#1:1822\n994#1:1836\n994#1:1874,3\n994#1:1883\n1001#1:1886\n1001#1:1900\n1001#1:1940,3\n1001#1:1949\n1128#1:2163\n1128#1:2177\n1128#1:2217,3\n1128#1:2226\n942#1:1566,6\n942#1:1573,3\n942#1:1577,2\n942#1:1623,6\n988#1:1759,6\n988#1:1766,3\n988#1:1770,2\n988#1:1813,6\n994#1:1823,6\n994#1:1830,3\n994#1:1834,2\n994#1:1877,6\n1001#1:1887,6\n1001#1:1894,3\n1001#1:1898,2\n1001#1:1943,6\n1128#1:2164,6\n1128#1:2171,3\n1128#1:2175,2\n1128#1:2220,6\n942#1:1585,2\n942#1:1603,4\n942#1:1613\n988#1:1777,2\n988#1:1793,4\n988#1:1803\n994#1:1841,2\n994#1:1857,4\n994#1:1867\n1001#1:1905,2\n1001#1:1923,4\n1001#1:1933\n1003#1:1951,2\n1003#1:1967,4\n1003#1:1977\n1128#1:2182,2\n1128#1:2200,4\n1128#1:2210\n1019#1:1978\n1030#1:1995\n1028#1:1979,3\n1028#1:1982,6\n1028#1:1989,3\n1028#1:1993,2\n1028#1:1996,6\n1028#1:2002\n1086#1:2108\n1086#1:2109,4\n1102#1:2147,3\n1102#1:2158\n1126#1:2159,3\n1126#1:2228\n1397#1:2399,3\n1397#1:2416\n1212#1:2321,2\n1365#1:2366,9\n1365#1:2375\n1365#1:2377\n1365#1:2378\n*E\n"})
public final class e implements p008k1.j0, a3, l2, u1, x1.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p008k1.t parent;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p008k1.c<?> applier;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final AtomicReference<Object> pendingModifications;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Set<x2> abandonSet;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final t slotTable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, Object> observations;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final u0<p> invalidatedScopes;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final u0<p> conditionallyInvalidatedScopes;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, Object> derivedStates;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final l1.a changes;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final l1.a lateChanges;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, Object> observationsProcessed;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private t0<Object, Object> invalidations;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean pendingInvalidScopes;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private e3 shouldPause;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private y1 pendingPausedComposition;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private e invalidationDelegate;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int invalidationDelegateGroup;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final p008k1.e0 observerHolder;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final s1.d0 rememberManager;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final b composer;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final CoroutineContext _recomposeContext;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final boolean isRoot;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int state;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private Function2<? super Composer, ? super Integer, Unit> composable;

    public e(p008k1.t tVar, p008k1.c<?> cVar, CoroutineContext coroutineContext) {
        this.parent = tVar;
        this.applier = cVar;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.pendingModifications = new AtomicReference<>(null);
        this.lock = new Object();
        int i6 = 0;
        int i7 = 1;
        Set<x2> setL = new u0(i6, i7, defaultConstructorMarker).l();
        this.abandonSet = setL;
        t tVar2 = new t();
        if (tVar.e()) {
            tVar2.h();
        }
        if (tVar.getCollectingSourceInformation()) {
            tVar2.i();
        }
        this.slotTable = tVar2;
        this.observations = m1.g.d(null, 1, null);
        this.invalidatedScopes = new u0<>(i6, i7, defaultConstructorMarker);
        this.conditionallyInvalidatedScopes = new u0<>(i6, i7, defaultConstructorMarker);
        this.derivedStates = m1.g.d(null, 1, null);
        l1.a aVar = new l1.a();
        this.changes = aVar;
        l1.a aVar2 = new l1.a();
        this.lateChanges = aVar2;
        this.observationsProcessed = m1.g.d(null, 1, null);
        this.invalidations = m1.g.d(null, 1, null);
        p008k1.e0 e0Var = new p008k1.e0(null, false, tVar, 3, null);
        this.observerHolder = e0Var;
        this.rememberManager = new s1.d0();
        b bVar = new b(cVar, tVar, tVar2, setL, aVar, aVar2, e0Var, this);
        tVar.s(bVar);
        this.composer = bVar;
        this._recomposeContext = coroutineContext;
        this.isRoot = tVar instanceof s2;
        this.composable = p008k1.f.f19048a.b();
    }

    private final void A(Object value, boolean forgetConditionalScopes) {
        Object objE = this.observations.e(value);
        if (objE == null) {
            return;
        }
        if (!(objE instanceof u0)) {
            p pVar = (p) objE;
            if (m1.g.g(this.observationsProcessed, value, pVar) || pVar.v(value) == w0.IGNORED) {
                return;
            }
            if (!pVar.w() || forgetConditionalScopes) {
                this.invalidatedScopes.h(pVar);
                return;
            } else {
                this.conditionallyInvalidatedScopes.h(pVar);
                return;
            }
        }
        u0 u0Var = (u0) objE;
        Object[] objArr = u0Var.elements;
        long[] jArr = u0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j6 = jArr[i6];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j6) < 128) {
                        p pVar2 = (p) objArr[(i6 << 3) + i8];
                        if (!m1.g.g(this.observationsProcessed, value, pVar2) && pVar2.v(value) != w0.IGNORED) {
                            if (!pVar2.w() || forgetConditionalScopes) {
                                this.invalidatedScopes.h(pVar2);
                            } else {
                                this.conditionallyInvalidatedScopes.h(pVar2);
                            }
                        }
                    }
                    j6 >>= 8;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length) {
                return;
            } else {
                i6++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x023b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x023d A[LOOP:6: B:93:0x01e9->B:110:0x023d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:169:0x034c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x034e A[LOOP:10: B:152:0x0301->B:170:0x034e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:193:0x00c8 A[EDGE_INSN: B:193:0x00c8->B:37:0x00c8 BREAK  A[LOOP:2: B:23:0x0077->B:34:0x00b3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x024a A[EDGE_INSN: B:201:0x024a->B:112:0x024a BREAK  A[LOOP:6: B:93:0x01e9->B:110:0x023d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0355 A[EDGE_INSN: B:207:0x0355->B:172:0x0355 BREAK  A[LOOP:10: B:152:0x0301->B:170:0x034e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0187 A[EDGE_INSN: B:216:0x0187->B:74:0x0187 BREAK  A[LOOP:13: B:61:0x014b->B:72:0x017f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3 A[LOOP:2: B:23:0x0077->B:34:0x00b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x017f A[LOOP:13: B:61:0x014b->B:72:0x017f, LOOP_END] */
    private final void B(Set<? extends Object> values, boolean forgetConditionalScopes) {
        char c7;
        long j6;
        long j7;
        long j8;
        long[] jArr;
        String str;
        long j9;
        boolean zA;
        long j10;
        long[] jArr2;
        int i6;
        long[] jArr3;
        int i7;
        int i8;
        long j11;
        boolean zD;
        int i9;
        long j12;
        long j13;
        char c8;
        long j14;
        int i10;
        int i11;
        Object obj = null;
        char c9 = 7;
        long j15 = -9187201950435737472L;
        int i12 = 8;
        if (values instanceof m1.e) {
            h1 h1VarC = ((m1.e) values).c();
            Object[] objArr = h1VarC.elements;
            long[] jArr4 = h1VarC.metadata;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i13 = 0;
                j7 = 128;
                while (true) {
                    long j16 = jArr4[i13];
                    j8 = 255;
                    if ((((~j16) << c9) & j16 & j15) != j15) {
                        int i14 = 8 - ((~(i13 - length)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j16 & 255) < 128) {
                                c8 = c9;
                                Object obj2 = objArr[(i13 << 3) + i15];
                                j14 = j15;
                                if (obj2 instanceof p) {
                                    ((p) obj2).v(obj);
                                    j13 = j16;
                                    i10 = length;
                                } else {
                                    A(obj2, forgetConditionalScopes);
                                    Object objE = this.derivedStates.e(obj2);
                                    if (objE == null) {
                                        j13 = j16;
                                        i10 = length;
                                    } else if (objE instanceof u0) {
                                        u0 u0Var = (u0) objE;
                                        Object[] objArr2 = u0Var.elements;
                                        long[] jArr5 = u0Var.metadata;
                                        int length2 = jArr5.length - 2;
                                        if (length2 >= 0) {
                                            j13 = j16;
                                            int i16 = 0;
                                            while (true) {
                                                long j17 = jArr5[i16];
                                                int i17 = i12;
                                                i10 = length;
                                                if ((((~j17) << c8) & j17 & j14) != j14) {
                                                    int i18 = 8 - ((~(i16 - length2)) >>> 31);
                                                    int i19 = 0;
                                                    while (i19 < i18) {
                                                        if ((j17 & 255) < 128) {
                                                            A((h) objArr2[(i16 << 3) + i19], forgetConditionalScopes);
                                                        }
                                                        j17 >>= i17;
                                                        i19++;
                                                        i17 = i17;
                                                    }
                                                    if (i18 != i17) {
                                                        break;
                                                    }
                                                    if (i16 != length2) {
                                                        break;
                                                    }
                                                    i16++;
                                                    length = i10;
                                                    i12 = 8;
                                                } else if (i16 != length2) {
                                                    break;
                                                    break;
                                                } else {
                                                    i16++;
                                                    length = i10;
                                                    i12 = 8;
                                                }
                                            }
                                        } else {
                                            j13 = j16;
                                            i10 = length;
                                        }
                                    } else {
                                        j13 = j16;
                                        i10 = length;
                                        A((h) objE, forgetConditionalScopes);
                                    }
                                    Unit unit = Unit.INSTANCE;
                                }
                                i11 = 8;
                            } else {
                                j13 = j16;
                                c8 = c9;
                                j14 = j15;
                                i10 = length;
                                i11 = i12;
                            }
                            i15++;
                            length = i10;
                            i12 = i11;
                            c9 = c8;
                            j15 = j14;
                            j16 = j13 >> i11;
                            obj = null;
                        }
                        c7 = c9;
                        j6 = j15;
                        int i20 = length;
                        if (i14 != i12) {
                            break;
                        } else {
                            length = i20;
                        }
                    } else {
                        c7 = c9;
                        j6 = j15;
                    }
                    if (i13 == length) {
                        break;
                    }
                    i13++;
                    c9 = c7;
                    j15 = j6;
                    obj = null;
                    i12 = 8;
                }
            } else {
                c7 = 7;
                j6 = -9187201950435737472L;
                j7 = 128;
                j8 = 255;
            }
        } else {
            c7 = 7;
            j6 = -9187201950435737472L;
            j7 = 128;
            j8 = 255;
            for (Object obj3 : values) {
                if (obj3 instanceof p) {
                    ((p) obj3).v(null);
                } else {
                    A(obj3, forgetConditionalScopes);
                    Object objE2 = this.derivedStates.e(obj3);
                    if (objE2 != null) {
                        if (objE2 instanceof u0) {
                            u0 u0Var2 = (u0) objE2;
                            Object[] objArr3 = u0Var2.elements;
                            long[] jArr6 = u0Var2.metadata;
                            int length3 = jArr6.length - 2;
                            if (length3 >= 0) {
                                int i21 = 0;
                                while (true) {
                                    long j18 = jArr6[i21];
                                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i21 != length3) {
                                            break;
                                            break;
                                        }
                                        i21++;
                                    } else {
                                        int i22 = 8 - ((~(i21 - length3)) >>> 31);
                                        for (int i23 = 0; i23 < i22; i23++) {
                                            if ((j18 & 255) < 128) {
                                                A((h) objArr3[(i21 << 3) + i23], forgetConditionalScopes);
                                            }
                                            j18 >>= 8;
                                        }
                                        if (i22 != 8) {
                                            break;
                                        } else if (i21 != length3) {
                                            break;
                                        } else {
                                            i21++;
                                        }
                                    }
                                }
                            }
                        } else {
                            A((h) objE2, forgetConditionalScopes);
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
        u0<p> u0Var3 = this.conditionallyInvalidatedScopes;
        u0<p> u0Var4 = this.invalidatedScopes;
        String str2 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>";
        if (!forgetConditionalScopes || !u0Var3.e()) {
            if (u0Var4.e()) {
                t0<Object, Object> t0Var = this.observations;
                long[] jArr7 = t0Var.metadata;
                int length4 = jArr7.length - 2;
                if (length4 >= 0) {
                    int i24 = 0;
                    while (true) {
                        long j19 = jArr7[i24];
                        if ((((~j19) << c7) & j19 & j6) != j6) {
                            int i25 = 8 - ((~(i24 - length4)) >>> 31);
                            int i26 = 0;
                            while (i26 < i25) {
                                if ((j19 & j8) < j7) {
                                    int i27 = (i24 << 3) + i26;
                                    Object obj4 = t0Var.keys[i27];
                                    Object obj5 = t0Var.values[i27];
                                    if (obj5 instanceof u0) {
                                        Intrinsics.checkNotNull(obj5, str2);
                                        u0 u0Var5 = (u0) obj5;
                                        Object[] objArr4 = u0Var5.elements;
                                        long[] jArr8 = u0Var5.metadata;
                                        int length5 = jArr8.length - 2;
                                        if (length5 >= 0) {
                                            int i28 = 0;
                                            while (true) {
                                                long j20 = jArr8[i28];
                                                j9 = j19;
                                                if ((((~j20) << c7) & j20 & j6) != j6) {
                                                    int i29 = 8 - ((~(i28 - length5)) >>> 31);
                                                    int i30 = 0;
                                                    while (i30 < i29) {
                                                        if ((j20 & j8) < j7) {
                                                            j10 = j20;
                                                            int i31 = (i28 << 3) + i30;
                                                            if (u0Var4.a((p) objArr4[i31])) {
                                                                u0Var5.A(i31);
                                                            }
                                                        } else {
                                                            j10 = j20;
                                                        }
                                                        i30++;
                                                        j20 = j10 >> 8;
                                                    }
                                                    if (i29 != 8) {
                                                        break;
                                                    }
                                                    if (i28 != length5) {
                                                        break;
                                                    }
                                                    i28++;
                                                    j19 = j9;
                                                } else if (i28 != length5) {
                                                    break;
                                                    break;
                                                } else {
                                                    i28++;
                                                    j19 = j9;
                                                }
                                            }
                                        } else {
                                            j9 = j19;
                                        }
                                        zA = u0Var5.d();
                                    } else {
                                        j9 = j19;
                                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                        zA = u0Var4.a((p) obj5);
                                    }
                                    if (zA) {
                                        t0Var.v(i27);
                                    }
                                } else {
                                    jArr7 = jArr7;
                                    str2 = str2;
                                    j9 = j19;
                                }
                                j19 = j9 >> 8;
                                i26++;
                                jArr7 = jArr7;
                                str2 = str2;
                            }
                            jArr = jArr7;
                            str = str2;
                            if (i25 != 8) {
                                break;
                            }
                        } else {
                            jArr = jArr7;
                            str = str2;
                        }
                        if (i24 == length4) {
                            break;
                        }
                        i24++;
                        jArr7 = jArr;
                        str2 = str;
                    }
                }
                D();
                u0Var4.m();
                return;
            }
            return;
        }
        t0<Object, Object> t0Var2 = this.observations;
        long[] jArr9 = t0Var2.metadata;
        int length6 = jArr9.length - 2;
        if (length6 >= 0) {
            int i32 = 0;
            while (true) {
                long j21 = jArr9[i32];
                if ((((~j21) << c7) & j21 & j6) != j6) {
                    int i33 = 8 - ((~(i32 - length6)) >>> 31);
                    int i34 = 0;
                    while (i34 < i33) {
                        if ((j21 & j8) < j7) {
                            int i35 = (i32 << 3) + i34;
                            Object obj6 = t0Var2.keys[i35];
                            Object obj7 = t0Var2.values[i35];
                            if (obj7 instanceof u0) {
                                Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                u0 u0Var6 = (u0) obj7;
                                Object[] objArr5 = u0Var6.elements;
                                long[] jArr10 = u0Var6.metadata;
                                jArr3 = jArr9;
                                int length7 = jArr10.length - 2;
                                if (length7 >= 0) {
                                    j11 = j21;
                                    int i36 = 0;
                                    while (true) {
                                        long j22 = jArr10[i36];
                                        i7 = length6;
                                        i8 = i32;
                                        if ((((~j22) << c7) & j22 & j6) != j6) {
                                            int i37 = 8 - ((~(i36 - length7)) >>> 31);
                                            for (int i38 = 0; i38 < i37; i38 = i9 + 1) {
                                                if ((j22 & j8) < j7) {
                                                    i9 = i38;
                                                    int i39 = (i36 << 3) + i9;
                                                    j12 = j22;
                                                    p pVar = (p) objArr5[i39];
                                                    if (u0Var3.a(pVar) || u0Var4.a(pVar)) {
                                                        u0Var6.A(i39);
                                                    }
                                                } else {
                                                    i9 = i38;
                                                    j12 = j22;
                                                }
                                                j22 = j12 >> 8;
                                            }
                                            if (i37 != 8) {
                                                break;
                                            }
                                            if (i36 != length7) {
                                                break;
                                            }
                                            i36++;
                                            length6 = i7;
                                            i32 = i8;
                                        } else if (i36 != length7) {
                                            break;
                                            break;
                                        } else {
                                            i36++;
                                            length6 = i7;
                                            i32 = i8;
                                        }
                                    }
                                } else {
                                    i7 = length6;
                                    i8 = i32;
                                    j11 = j21;
                                }
                                zD = u0Var6.d();
                            } else {
                                jArr3 = jArr9;
                                i7 = length6;
                                i8 = i32;
                                j11 = j21;
                                Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                p pVar2 = (p) obj7;
                                zD = u0Var3.a(pVar2) || u0Var4.a(pVar2);
                            }
                            if (zD) {
                                t0Var2.v(i35);
                            }
                        } else {
                            jArr3 = jArr9;
                            i7 = length6;
                            i8 = i32;
                            j11 = j21;
                        }
                        j21 = j11 >> 8;
                        i34++;
                        length6 = i7;
                        jArr9 = jArr3;
                        i32 = i8;
                    }
                    jArr2 = jArr9;
                    int i40 = length6;
                    int i41 = i32;
                    if (i33 != 8) {
                        break;
                    }
                    length6 = i40;
                    i6 = i41;
                } else {
                    jArr2 = jArr9;
                    i6 = i32;
                }
                if (i6 == length6) {
                    break;
                }
                i32 = i6 + 1;
                jArr9 = jArr2;
            }
        }
        u0Var3.m();
        D();
    }

    private final void C(l1.a changes) {
        p008k1.c<?> cVarD;
        s1.d0 d0VarE;
        long[] jArr;
        long[] jArr2;
        long j6;
        char c7;
        long j7;
        int i6;
        boolean zD;
        long[] jArr3;
        this.rememberManager.r(this.abandonSet, this.composer.O0());
        try {
            if (changes.c()) {
                try {
                    if (this.lateChanges.c() && this.pendingPausedComposition == null) {
                        this.rememberManager.j();
                    }
                } finally {
                    this.rememberManager.i();
                }
            } else {
                s1.k0 k0Var = s1.k0.f21697a;
                Object objA = k0Var.a("Compose:applyChanges");
                try {
                    y1 y1Var = this.pendingPausedComposition;
                    if (y1Var == null || (cVarD = y1Var.d()) == null) {
                        cVarD = this.applier;
                    }
                    y1 y1Var2 = this.pendingPausedComposition;
                    if (y1Var2 == null || (d0VarE = y1Var2.getRememberManager()) == null) {
                        d0VarE = this.rememberManager;
                    }
                    cVarD.e();
                    SlotWriter slotWriterA = this.slotTable.A();
                    int i7 = 0;
                    try {
                        changes.b(cVarD, slotWriterA, d0VarE, this.composer.O0());
                        Unit unit = Unit.INSTANCE;
                        slotWriterA.J(true);
                        cVarD.c();
                        k0Var.b(objA);
                        this.rememberManager.m();
                        this.rememberManager.n();
                        if (this.pendingInvalidScopes) {
                            Object objA2 = k0Var.a("Compose:unobserve");
                            try {
                                this.pendingInvalidScopes = false;
                                t0<Object, Object> t0Var = this.observations;
                                long[] jArr4 = t0Var.metadata;
                                int length = jArr4.length - 2;
                                if (length >= 0) {
                                    int i8 = 0;
                                    while (true) {
                                        long j8 = jArr4[i8];
                                        char c8 = 7;
                                        long j9 = -9187201950435737472L;
                                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i9 = 8;
                                            int i10 = 8 - ((~(i8 - length)) >>> 31);
                                            int i11 = i7;
                                            while (i11 < i10) {
                                                if ((j8 & 255) < 128) {
                                                    int i12 = (i8 << 3) + i11;
                                                    c7 = c8;
                                                    Object obj = t0Var.keys[i12];
                                                    Object obj2 = t0Var.values[i12];
                                                    j7 = j9;
                                                    if (obj2 instanceof u0) {
                                                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                                        u0 u0Var = (u0) obj2;
                                                        Object[] objArr = u0Var.elements;
                                                        long[] jArr5 = u0Var.metadata;
                                                        int length2 = jArr5.length - 2;
                                                        if (length2 >= 0) {
                                                            j6 = j8;
                                                            int i13 = i9;
                                                            int i14 = 0;
                                                            while (true) {
                                                                long j10 = jArr5[i14];
                                                                Object[] objArr2 = objArr;
                                                                long[] jArr6 = jArr5;
                                                                if ((((~j10) << c7) & j10 & j7) != j7) {
                                                                    int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                                                    int i16 = 0;
                                                                    while (i16 < i15) {
                                                                        if ((j10 & 255) < 128) {
                                                                            jArr3 = jArr4;
                                                                            int i17 = (i14 << 3) + i16;
                                                                            if (!((p) objArr2[i17]).u()) {
                                                                                u0Var.A(i17);
                                                                            }
                                                                        } else {
                                                                            jArr3 = jArr4;
                                                                        }
                                                                        j10 >>= i13;
                                                                        i16++;
                                                                        jArr4 = jArr3;
                                                                    }
                                                                    jArr2 = jArr4;
                                                                    if (i15 != i13) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    jArr2 = jArr4;
                                                                }
                                                                if (i14 == length2) {
                                                                    break;
                                                                }
                                                                i14++;
                                                                objArr = objArr2;
                                                                jArr5 = jArr6;
                                                                jArr4 = jArr2;
                                                                i13 = 8;
                                                            }
                                                        } else {
                                                            jArr2 = jArr4;
                                                            j6 = j8;
                                                        }
                                                        zD = u0Var.d();
                                                    } else {
                                                        jArr2 = jArr4;
                                                        j6 = j8;
                                                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                                        zD = !((p) obj2).u();
                                                    }
                                                    if (zD) {
                                                        t0Var.v(i12);
                                                    }
                                                    i6 = 8;
                                                } else {
                                                    jArr2 = jArr4;
                                                    j6 = j8;
                                                    c7 = c8;
                                                    j7 = j9;
                                                    i6 = i9;
                                                }
                                                j8 = j6 >> i6;
                                                i11++;
                                                i9 = i6;
                                                c8 = c7;
                                                j9 = j7;
                                                jArr4 = jArr2;
                                            }
                                            jArr = jArr4;
                                            if (i10 != i9) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr4;
                                        }
                                        if (i8 == length) {
                                            break;
                                        }
                                        i8++;
                                        jArr4 = jArr;
                                        i7 = 0;
                                    }
                                }
                                D();
                                Unit unit2 = Unit.INSTANCE;
                                s1.k0.f21697a.b(objA2);
                            } catch (Throwable th) {
                                s1.k0.f21697a.b(objA2);
                                throw th;
                            }
                        }
                        try {
                            if (this.lateChanges.c() && this.pendingPausedComposition == null) {
                                this.rememberManager.j();
                            }
                        } finally {
                            this.rememberManager.i();
                        }
                    } catch (Throwable th2) {
                        slotWriterA.J(false);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    s1.k0.f21697a.b(objA);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                if (this.lateChanges.c() && this.pendingPausedComposition == null) {
                    this.rememberManager.j();
                }
                throw th4;
            } finally {
                this.rememberManager.i();
            }
        }
    }

    private final void D() {
        char c7;
        long j6;
        long j7;
        long j8;
        long[] jArr;
        long[] jArr2;
        long j9;
        int i6;
        char c8;
        long j10;
        long j11;
        int i7;
        boolean zD;
        long[] jArr3;
        int i8;
        int i9;
        t0<Object, Object> t0Var = this.derivedStates;
        long[] jArr4 = t0Var.metadata;
        int length = jArr4.length - 2;
        char c9 = 7;
        long j12 = -9187201950435737472L;
        int i10 = 8;
        if (length >= 0) {
            int i11 = 0;
            long j13 = 128;
            while (true) {
                long j14 = jArr4[i11];
                j7 = 255;
                if ((((~j14) << c9) & j14 & j12) != j12) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j14 & 255) < j13) {
                            c8 = c9;
                            int i14 = (i11 << 3) + i13;
                            j10 = j12;
                            Object obj = t0Var.keys[i14];
                            Object obj2 = t0Var.values[i14];
                            if (obj2 instanceof u0) {
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                u0 u0Var = (u0) obj2;
                                Object[] objArr = u0Var.elements;
                                long[] jArr5 = u0Var.metadata;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    j11 = j13;
                                    int i15 = 0;
                                    int i16 = i10;
                                    while (true) {
                                        int i17 = length2;
                                        long j15 = jArr5[i15];
                                        j9 = j14;
                                        if ((((~j15) << c8) & j15 & j10) != j10) {
                                            int i18 = 8 - ((~(i15 - i17)) >>> 31);
                                            int i19 = 0;
                                            while (i19 < i18) {
                                                if ((j15 & 255) < j11) {
                                                    jArr3 = jArr4;
                                                    int i20 = (i15 << 3) + i19;
                                                    i8 = i19;
                                                    i9 = i13;
                                                    if (!m1.g.e(this.observations, (h) objArr[i20])) {
                                                        u0Var.A(i20);
                                                    }
                                                } else {
                                                    jArr3 = jArr4;
                                                    i8 = i19;
                                                    i9 = i13;
                                                }
                                                j15 >>= i16;
                                                i19 = i8 + 1;
                                                i13 = i9;
                                                jArr4 = jArr3;
                                            }
                                            jArr2 = jArr4;
                                            i6 = i13;
                                            if (i18 != i16) {
                                                break;
                                            }
                                        } else {
                                            jArr2 = jArr4;
                                            i6 = i13;
                                        }
                                        length2 = i17;
                                        if (i15 == length2) {
                                            break;
                                        }
                                        i15++;
                                        j14 = j9;
                                        i13 = i6;
                                        jArr4 = jArr2;
                                        i16 = 8;
                                    }
                                } else {
                                    jArr2 = jArr4;
                                    j9 = j14;
                                    i6 = i13;
                                    j11 = j13;
                                }
                                zD = u0Var.d();
                            } else {
                                jArr2 = jArr4;
                                j9 = j14;
                                i6 = i13;
                                j11 = j13;
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                zD = !m1.g.e(this.observations, (h) obj2);
                            }
                            if (zD) {
                                t0Var.v(i14);
                            }
                            i7 = 8;
                        } else {
                            jArr2 = jArr4;
                            j9 = j14;
                            i6 = i13;
                            c8 = c9;
                            j10 = j12;
                            j11 = j13;
                            i7 = i10;
                        }
                        j14 = j9 >> i7;
                        i13 = i6 + 1;
                        i10 = i7;
                        c9 = c8;
                        j12 = j10;
                        j13 = j11;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    c7 = c9;
                    j6 = j12;
                    j8 = j13;
                    if (i12 != i10) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                    c7 = c9;
                    j6 = j12;
                    j8 = j13;
                }
                if (i11 == length) {
                    break;
                }
                i11++;
                c9 = c7;
                j12 = j6;
                j13 = j8;
                jArr4 = jArr;
                i10 = 8;
            }
        } else {
            c7 = 7;
            j6 = -9187201950435737472L;
            j7 = 255;
            j8 = 128;
        }
        if (!this.conditionallyInvalidatedScopes.e()) {
            return;
        }
        u0<p> u0Var2 = this.conditionallyInvalidatedScopes;
        Object[] objArr2 = u0Var2.elements;
        long[] jArr6 = u0Var2.metadata;
        int length3 = jArr6.length - 2;
        if (length3 < 0) {
            return;
        }
        int i21 = 0;
        while (true) {
            long j16 = jArr6[i21];
            if ((((~j16) << c7) & j16 & j6) != j6) {
                int i22 = 8 - ((~(i21 - length3)) >>> 31);
                for (int i23 = 0; i23 < i22; i23++) {
                    if ((j16 & j7) < j8) {
                        int i24 = (i21 << 3) + i23;
                        if (!((p) objArr2[i24]).w()) {
                            u0Var2.A(i24);
                        }
                    }
                    j16 >>= 8;
                }
                if (i22 != 8) {
                    return;
                }
            }
            if (i21 == length3) {
                return;
            } else {
                i21++;
            }
        }
    }

    private final boolean E() {
        boolean z6;
        synchronized (this.lock) {
            z6 = true;
            if (this.state != 1) {
                z6 = false;
            }
            if (z6) {
                this.state = 0;
            }
        }
        return z6;
    }

    private final void F(Function2<? super Composer, ? super Integer, Unit> content) {
        this.composable = content;
        this.parent.a(this, content);
    }

    private final x1 G(boolean reusable, Function2<? super Composer, ? super Integer, Unit> content) {
        if (!(this.pendingPausedComposition == null)) {
            b2.b("A pausable composition is in progress");
        }
        y1 y1Var = new y1(this, this.parent, this.composer, this.abandonSet, content, reusable, this.applier, this.lock);
        this.pendingPausedComposition = y1Var;
        return y1Var;
    }

    private final void H(Function2<? super Composer, ? super Integer, Unit> content) {
        this.composer.G1();
        F(content);
        this.composer.B0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void I() throws KotlinNothingValueException {
        Object andSet = this.pendingModifications.getAndSet(p008k1.w.f19209a);
        if (andSet != null) {
            if (Intrinsics.areEqual(andSet, p008k1.w.f19209a)) {
                d.w("pending composition has not been applied");
                throw new KotlinNothingValueException();
            }
            if (andSet instanceof Set) {
                B((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                d.w("corrupt pendingModifications drain: " + this.pendingModifications);
                throw new KotlinNothingValueException();
            }
            for (Set<? extends Object> set : (Set[]) andSet) {
                B(set, true);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void J() throws KotlinNothingValueException {
        Object andSet = this.pendingModifications.getAndSet(null);
        if (Intrinsics.areEqual(andSet, p008k1.w.f19209a)) {
            return;
        }
        if (andSet instanceof Set) {
            B((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set<? extends Object> set : (Set[]) andSet) {
                B(set, false);
            }
            return;
        }
        if (andSet == null) {
            d.w("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw new KotlinNothingValueException();
        }
        d.w("corrupt pendingModifications drain: " + this.pendingModifications);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void K() throws KotlinNothingValueException {
        Object andSet = this.pendingModifications.getAndSet(SetsKt.emptySet());
        if (Intrinsics.areEqual(andSet, p008k1.w.f19209a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            B((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            d.w("corrupt pendingModifications drain: " + this.pendingModifications);
            throw new KotlinNothingValueException();
        }
        for (Set<? extends Object> set : (Set[]) andSet) {
            B(set, false);
        }
    }

    private final void L() {
        String str;
        int i6 = this.state;
        if (!(i6 == 0)) {
            if (i6 == 1) {
                str = "The composition should be activated before setting content.";
            } else if (i6 != 2) {
                str = i6 != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            b2.b(str);
        }
        if (this.pendingPausedComposition == null) {
            return;
        }
        b2.b("A pausable composition is in progress");
    }

    private final boolean N() {
        return this.composer.K0();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x009e A[Catch: all -> 0x001e, LOOP:0: B:31:0x005d->B:45:0x009e, LOOP_END, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:20:0x002f, B:21:0x0038, B:23:0x003c, B:24:0x0045, B:26:0x004d, B:28:0x0051, B:31:0x005d, B:33:0x006d, B:35:0x0079, B:37:0x0083, B:41:0x0092, B:45:0x009e, B:46:0x00a1, B:49:0x00a6), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a6 A[Catch: all -> 0x001e, EDGE_INSN: B:49:0x00a6->B:50:0x00ab BREAK  A[LOOP:0: B:31:0x005d->B:45:0x009e], TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:20:0x002f, B:21:0x0038, B:23:0x003c, B:24:0x0045, B:26:0x004d, B:28:0x0051, B:31:0x005d, B:33:0x006d, B:35:0x0079, B:37:0x0083, B:41:0x0092, B:45:0x009e, B:46:0x00a1, B:49:0x00a6), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00a6 A[SYNTHETIC] */
    private final w0 Q(p scope, p008k1.b anchor, Object instance) {
        synchronized (this.lock) {
            try {
                e eVar = this.invalidationDelegate;
                e eVar2 = null;
                if (eVar != null) {
                    if (!this.slotTable.w(this.invalidationDelegateGroup, anchor)) {
                        eVar = null;
                    }
                    eVar2 = eVar;
                }
                if (eVar2 == null) {
                    if (X(scope, instance)) {
                        return w0.IMMINENT;
                    }
                    if (instance != null && (instance instanceof h)) {
                        Object objE = this.invalidations.e(scope);
                        if (objE != null) {
                            if (!(objE instanceof u0)) {
                                if (objE != c3.f19030a) {
                                    m1.g.a(this.invalidations, scope, instance);
                                    break;
                                }
                            } else {
                                u0 u0Var = (u0) objE;
                                Object[] objArr = u0Var.elements;
                                long[] jArr = u0Var.metadata;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    m1.g.a(this.invalidations, scope, instance);
                                    break;
                                }
                                int i6 = 0;
                                loop0: while (true) {
                                    long j6 = jArr[i6];
                                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i6 == length) {
                                            m1.g.a(this.invalidations, scope, instance);
                                            break;
                                        }
                                        i6++;
                                    } else {
                                        int i7 = 8;
                                        int i8 = 8 - ((~(i6 - length)) >>> 31);
                                        int i9 = 0;
                                        while (i9 < i8) {
                                            if ((j6 & 255) < 128 && objArr[(i6 << 3) + i9] == c3.f19030a) {
                                                break loop0;
                                            }
                                            j6 >>= i7;
                                            i9++;
                                            i7 = i7;
                                        }
                                        if (i8 == i7) {
                                            if (i6 == length) {
                                                i6++;
                                            }
                                        }
                                        m1.g.a(this.invalidations, scope, instance);
                                        break;
                                    }
                                }
                            }
                        } else {
                            m1.g.a(this.invalidations, scope, instance);
                            break;
                        }
                    } else {
                        m1.g.i(this.invalidations, scope, c3.f19030a);
                    }
                }
                if (eVar2 != null) {
                    return eVar2.Q(scope, anchor, instance);
                }
                this.parent.n(this);
                return v() ? w0.DEFERRED : w0.SCHEDULED;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void R(Object value) {
        Object objE = this.observations.e(value);
        if (objE == null) {
            return;
        }
        if (!(objE instanceof u0)) {
            p pVar = (p) objE;
            if (pVar.v(value) == w0.IMMINENT) {
                m1.g.a(this.observationsProcessed, value, pVar);
                return;
            }
            return;
        }
        u0 u0Var = (u0) objE;
        Object[] objArr = u0Var.elements;
        long[] jArr = u0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j6 = jArr[i6];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j6) < 128) {
                        p pVar2 = (p) objArr[(i6 << 3) + i8];
                        if (pVar2.v(value) == w0.IMMINENT) {
                            m1.g.a(this.observationsProcessed, value, pVar2);
                        }
                    }
                    j6 >>= 8;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length) {
                return;
            } else {
                i6++;
            }
        }
    }

    private final x1.l S() {
        this.observerHolder.a();
        return null;
    }

    private final t0<Object, Object> W() {
        t0<Object, Object> t0Var = this.invalidations;
        this.invalidations = m1.g.d(null, 1, null);
        return t0Var;
    }

    private final boolean X(p scope, Object instance) {
        return v() && this.composer.I1(scope, instance);
    }

    public final List<Pair<p, Object>> M(p008k1.b anchor) {
        long[] jArr;
        long[] jArr2;
        long j6;
        char c7;
        long j7;
        int i6;
        int i7;
        boolean zD;
        Object obj;
        Object obj2;
        long j8;
        int i8;
        if (m1.g.f(this.invalidations) <= 0) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        t tVar = this.slotTable;
        t0<Object, Object> t0Var = this.invalidations;
        long[] jArr3 = t0Var.metadata;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i9 = 0;
            while (true) {
                long j9 = jArr3[i9];
                char c8 = 7;
                long j10 = -9187201950435737472L;
                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8;
                    int i11 = 8 - ((~(i9 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j9 & 255) < 128) {
                            int i13 = (i9 << 3) + i12;
                            c7 = c8;
                            Object obj3 = t0Var.keys[i13];
                            j7 = j10;
                            Object obj4 = t0Var.values[i13];
                            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap");
                            if (obj4 instanceof u0) {
                                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                u0 u0Var = (u0) obj4;
                                Object[] objArr = u0Var.elements;
                                int i14 = i10;
                                long[] jArr4 = u0Var.metadata;
                                jArr2 = jArr3;
                                int length2 = jArr4.length - 2;
                                j6 = j9;
                                if (length2 >= 0) {
                                    Object obj5 = obj3;
                                    int i15 = 0;
                                    while (true) {
                                        long j11 = jArr4[i15];
                                        Object[] objArr2 = objArr;
                                        i6 = i12;
                                        if ((((~j11) << c7) & j11 & j7) != j7) {
                                            int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                            int i17 = 0;
                                            while (i17 < i16) {
                                                if ((j11 & 255) < 128) {
                                                    obj2 = obj5;
                                                    int i18 = (i15 << 3) + i17;
                                                    j8 = j11;
                                                    Object obj6 = objArr2[i18];
                                                    p pVar = (p) obj2;
                                                    i8 = i17;
                                                    p008k1.b bVarH = pVar.getAnchor();
                                                    if (bVarH != null && tVar.x(anchor, bVarH)) {
                                                        arrayList.add(TuplesKt.to(pVar, obj6));
                                                        u0Var.A(i18);
                                                    }
                                                } else {
                                                    obj2 = obj5;
                                                    j8 = j11;
                                                    i8 = i17;
                                                }
                                                j11 = j8 >> i14;
                                                i17 = i8 + 1;
                                                obj5 = obj2;
                                            }
                                            obj = obj5;
                                            if (i16 != i14) {
                                                break;
                                            }
                                        } else {
                                            obj = obj5;
                                        }
                                        if (i15 == length2) {
                                            break;
                                        }
                                        i15++;
                                        i12 = i6;
                                        objArr = objArr2;
                                        obj5 = obj;
                                        i14 = 8;
                                    }
                                } else {
                                    i6 = i12;
                                }
                                zD = u0Var.d();
                            } else {
                                jArr2 = jArr3;
                                j6 = j9;
                                i6 = i12;
                                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                p pVar2 = (p) obj3;
                                p008k1.b bVarH2 = pVar2.getAnchor();
                                if (bVarH2 == null || !tVar.x(anchor, bVarH2)) {
                                    zD = false;
                                } else {
                                    arrayList.add(TuplesKt.to(pVar2, obj4));
                                    zD = true;
                                }
                            }
                            if (zD) {
                                t0Var.v(i13);
                            }
                            i7 = 8;
                        } else {
                            jArr2 = jArr3;
                            j6 = j9;
                            c7 = c8;
                            j7 = j10;
                            i6 = i12;
                            i7 = i10;
                        }
                        i12 = i6 + 1;
                        i10 = i7;
                        j9 = j6 >> i7;
                        c8 = c7;
                        j10 = j7;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i11 != i10) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i9 == length) {
                    break;
                }
                i9++;
                jArr3 = jArr;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final p008k1.e0 getObserverHolder() {
        return this.observerHolder;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final t getSlotTable() {
        return this.slotTable;
    }

    public final void T(h1<y2> ignoreSet) {
        this.pendingPausedComposition = null;
        if (ignoreSet != null) {
            this.rememberManager.q(ignoreSet);
            this.state = 2;
        }
    }

    public final void U(h<?> state) {
        if (m1.g.e(this.observations, state)) {
            return;
        }
        m1.g.h(this.derivedStates, state);
    }

    public final void V(Object instance, p scope) {
        m1.g.g(this.observations, instance, scope);
    }

    public final void Y() {
        synchronized (this.lock) {
            K();
            t0<Object, Object> t0VarW = W();
            try {
                this.composer.K1(t0VarW);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                this.invalidations = t0VarW;
                throw th;
            }
        }
    }

    @Override // p008k1.j0, p008k1.l2
    public void a(Object value) {
        p pVarM0;
        int i6;
        int i7;
        if (N() || (pVarM0 = this.composer.M0()) == null) {
            return;
        }
        int i8 = 1;
        pVarM0.O(true);
        boolean z6 = pVarM0.z(value);
        S();
        if (z6) {
            return;
        }
        if (value instanceof v1.a0) {
            ((v1.a0) value).D(androidx.compose.runtime.snapshots.e.a(1));
        }
        m1.g.a(this.observations, value, pVarM0);
        if (value instanceof h) {
            h<?> hVar = (h) value;
            h.a<?> aVarZ = hVar.z();
            m1.g.h(this.derivedStates, value);
            y0<v1.z> y0VarB = aVarZ.b();
            Object[] objArr = y0VarB.keys;
            long[] jArr = y0VarB.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i9 = 0;
                while (true) {
                    long j6 = jArr[i9];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i10 = 8;
                        int i11 = 8 - ((~(i9 - length)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j6 & 255) < 128) {
                                i7 = i8;
                                v1.z zVar = (v1.z) objArr[(i9 << 3) + i12];
                                if (zVar instanceof v1.a0) {
                                    ((v1.a0) zVar).D(androidx.compose.runtime.snapshots.e.a(i7));
                                }
                                m1.g.a(this.derivedStates, zVar, value);
                            } else {
                                i7 = i8;
                                i10 = i10;
                            }
                            j6 >>= i10;
                            i12++;
                            i8 = i7;
                            i10 = i10;
                        }
                        i6 = i8;
                        if (i11 != i10) {
                            break;
                        }
                    } else {
                        i6 = i8;
                    }
                    if (i9 == length) {
                        break;
                    }
                    i9++;
                    i8 = i6;
                }
            }
            pVarM0.y(hVar, aVarZ.a());
        }
    }

    @Override // p008k1.u1
    public x1 b(Function2<? super Composer, ? super Integer, Unit> content) {
        return G(E(), content);
    }

    @Override // p008k1.j0
    public void c() {
        synchronized (this.lock) {
            try {
                for (Object obj : this.slotTable.getSlots()) {
                    p pVar = obj instanceof p ? (p) obj : null;
                    if (pVar != null) {
                        pVar.invalidate();
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p008k1.s
    public boolean d() {
        return this.state == 3;
    }

    @Override // p008k1.a3
    public void deactivate() {
        synchronized (this.lock) {
            try {
                if (!(this.pendingPausedComposition == null)) {
                    b2.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z6 = this.slotTable.getGroupsSize() > 0;
                if (z6 || !this.abandonSet.isEmpty()) {
                    s1.k0 k0Var = s1.k0.f21697a;
                    Object objA = k0Var.a("Compose:deactivate");
                    try {
                        s1.d0 d0Var = this.rememberManager;
                        try {
                            d0Var.r(this.abandonSet, this.composer.O0());
                            if (z6) {
                                this.applier.e();
                                SlotWriter slotWriterA = this.slotTable.A();
                                try {
                                    d.x(slotWriterA, this.rememberManager);
                                    Unit unit = Unit.INSTANCE;
                                    slotWriterA.J(true);
                                    this.applier.c();
                                    d0Var.m();
                                } catch (Throwable th) {
                                    slotWriterA.J(false);
                                    throw th;
                                }
                            }
                            d0Var.j();
                            d0Var.i();
                            Unit unit2 = Unit.INSTANCE;
                            k0Var.b(objA);
                        } catch (Throwable th2) {
                            d0Var.i();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        s1.k0.f21697a.b(objA);
                        throw th3;
                    }
                }
                m1.g.b(this.observations);
                m1.g.b(this.derivedStates);
                m1.g.b(this.invalidations);
                this.changes.a();
                this.lateChanges.a();
                this.composer.u0();
                this.state = 1;
                Unit unit3 = Unit.INSTANCE;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // p008k1.s
    public void dispose() {
        synchronized (this.lock) {
            try {
                if (this.composer.getIsComposing()) {
                    b2.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.state != 3) {
                    this.state = 3;
                    this.composable = p008k1.f.f19048a.a();
                    l1.a aVarN0 = this.composer.getDeferredChanges();
                    if (aVarN0 != null) {
                        C(aVarN0);
                    }
                    boolean z6 = this.slotTable.getGroupsSize() > 0;
                    if (z6 || !this.abandonSet.isEmpty()) {
                        s1.d0 d0Var = this.rememberManager;
                        try {
                            d0Var.r(this.abandonSet, this.composer.O0());
                            if (z6) {
                                this.applier.e();
                                SlotWriter slotWriterA = this.slotTable.A();
                                try {
                                    d.S(slotWriterA, this.rememberManager);
                                    Unit unit = Unit.INSTANCE;
                                    slotWriterA.J(true);
                                    this.applier.clear();
                                    this.applier.c();
                                    d0Var.m();
                                } catch (Throwable th) {
                                    slotWriterA.J(false);
                                    throw th;
                                }
                            }
                            d0Var.j();
                            d0Var.i();
                        } catch (Throwable th2) {
                            d0Var.i();
                            throw th2;
                        }
                    }
                    this.composer.v0();
                }
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.parent.x(this);
    }

    @Override // p008k1.s
    public void e(Function2<? super Composer, ? super Integer, Unit> content) {
        boolean zE = E();
        L();
        if (zE) {
            H(content);
        } else {
            F(content);
        }
    }

    @Override // p008k1.l2
    public void f(p scope) {
        this.pendingInvalidScopes = true;
        S();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0059 A[LOOP:0: B:7:0x0016->B:21:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007d A[SYNTHETIC] */
    @Override // p008k1.j0
    public boolean g(Set<? extends Object> values) {
        if (values instanceof m1.e) {
            h1 h1VarC = ((m1.e) values).c();
            Object[] objArr = h1VarC.elements;
            long[] jArr = h1VarC.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i6 = 0;
                loop0: while (true) {
                    long j6 = jArr[i6];
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        for (int i8 = 0; i8 < i7; i8++) {
                            if ((255 & j6) < 128) {
                                Object obj = objArr[(i6 << 3) + i8];
                                if (m1.g.e(this.observations, obj) || m1.g.e(this.derivedStates, obj)) {
                                    break loop0;
                                }
                            }
                            j6 >>= 8;
                        }
                        if (i7 == 8) {
                            if (i6 != length) {
                                i6++;
                            }
                        }
                    } else if (i6 != length) {
                        i6++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : values) {
                if (m1.g.e(this.observations, obj2) || m1.g.e(this.derivedStates, obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p008k1.a3
    public void h(Function2<? super Composer, ? super Integer, Unit> content) {
        E();
        L();
        H(content);
    }

    @Override // p008k1.u1
    public x1 i(Function2<? super Composer, ? super Integer, Unit> content) {
        E();
        L();
        return G(true, content);
    }

    @Override // p008k1.j0
    public void j() {
        synchronized (this.lock) {
            try {
                this.composer.l0();
                if (!this.abandonSet.isEmpty()) {
                    s1.d0 d0Var = this.rememberManager;
                    try {
                        d0Var.r(this.abandonSet, this.composer.O0());
                        d0Var.j();
                        d0Var.i();
                    } catch (Throwable th) {
                        d0Var.i();
                        throw th;
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                try {
                    if (!this.abandonSet.isEmpty()) {
                        s1.d0 d0Var2 = this.rememberManager;
                        try {
                            d0Var2.r(this.abandonSet, this.composer.O0());
                            d0Var2.j();
                        } finally {
                            d0Var2.i();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    y();
                    throw th3;
                }
            }
        }
    }

    @Override // p008k1.j0
    public void k(Function2<? super Composer, ? super Integer, Unit> content) {
        try {
            synchronized (this.lock) {
                I();
                t0<Object, Object> t0VarW = W();
                try {
                    this.composer.o0(t0VarW, content, this.shouldPause);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    this.invalidations = t0VarW;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.abandonSet.isEmpty()) {
                    s1.d0 d0Var = this.rememberManager;
                    try {
                        d0Var.r(this.abandonSet, this.composer.O0());
                        d0Var.j();
                    } finally {
                        d0Var.i();
                    }
                }
                throw th2;
            } catch (Throwable th3) {
                y();
                throw th3;
            }
        }
    }

    @Override // p008k1.j0
    public void l() {
        synchronized (this.lock) {
            try {
                if (this.lateChanges.d()) {
                    C(this.lateChanges);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    if (!this.abandonSet.isEmpty()) {
                        s1.d0 d0Var = this.rememberManager;
                        try {
                            d0Var.r(this.abandonSet, this.composer.O0());
                            d0Var.j();
                        } finally {
                            d0Var.i();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    y();
                    throw th2;
                }
            }
        }
    }

    @Override // p008k1.j0
    public void m(List<Pair<k1, k1>> references) {
        int size = references.size();
        boolean z6 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                z6 = true;
                break;
            } else if (!Intrinsics.areEqual(((k1) references.get(i6).getFirst()).getComposition(), this)) {
                break;
            } else {
                i6++;
            }
        }
        if (!z6) {
            d.v("Check failed");
        }
        try {
            this.composer.V0(references);
            Unit unit = Unit.INSTANCE;
        } catch (Throwable th) {
            try {
                if (!this.abandonSet.isEmpty()) {
                    s1.d0 d0Var = this.rememberManager;
                    try {
                        d0Var.r(this.abandonSet, this.composer.O0());
                        d0Var.j();
                    } finally {
                        d0Var.i();
                    }
                }
                throw th;
            } catch (Throwable th2) {
                y();
                throw th2;
            }
        }
    }

    @Override // p008k1.j0
    public <R> R n(p008k1.j0 to, int groupIndex, Function0<? extends R> block) {
        if (to == null || Intrinsics.areEqual(to, this) || groupIndex < 0) {
            return (R) block.invoke();
        }
        this.invalidationDelegate = (e) to;
        this.invalidationDelegateGroup = groupIndex;
        try {
            return (R) block.invoke();
        } finally {
            this.invalidationDelegate = null;
            this.invalidationDelegateGroup = 0;
        }
    }

    @Override // p008k1.j0
    public boolean o() {
        synchronized (this.lock) {
            y1 y1Var = this.pendingPausedComposition;
            if (y1Var != null && !y1Var.f()) {
                y1Var.h();
                return false;
            }
            I();
            try {
                t0<Object, Object> t0VarW = W();
                try {
                    boolean zH1 = this.composer.h1(t0VarW, this.shouldPause);
                    if (!zH1) {
                        J();
                    }
                    return zH1;
                } catch (Throwable th) {
                    this.invalidations = t0VarW;
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    if (!this.abandonSet.isEmpty()) {
                        s1.d0 d0Var = this.rememberManager;
                        try {
                            d0Var.r(this.abandonSet, this.composer.O0());
                            d0Var.j();
                        } finally {
                            d0Var.i();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    y();
                    throw th3;
                }
            }
        }
    }

    @Override // p008k1.j0
    public e3 p(e3 shouldPause) {
        e3 e3Var = this.shouldPause;
        this.shouldPause = shouldPause;
        return e3Var;
    }

    @Override // p008k1.j0
    public void q(j1 state) {
        s1.d0 d0Var = this.rememberManager;
        try {
            d0Var.r(this.abandonSet, this.composer.O0());
            SlotWriter slotWriterA = state.getSlotTable().A();
            try {
                d.S(slotWriterA, this.rememberManager);
                Unit unit = Unit.INSTANCE;
                slotWriterA.J(true);
                d0Var.m();
                d0Var.i();
            } catch (Throwable th) {
                slotWriterA.J(false);
                throw th;
            }
        } catch (Throwable th2) {
            d0Var.i();
            throw th2;
        }
    }

    @Override // p008k1.l2
    public w0 r(p scope, Object instance) {
        e eVar;
        if (scope.j()) {
            scope.F(true);
        }
        p008k1.b bVarH = scope.getAnchor();
        if (bVarH == null || !bVarH.b()) {
            return w0.IGNORED;
        }
        if (!this.slotTable.B(bVarH)) {
            synchronized (this.lock) {
                eVar = this.invalidationDelegate;
            }
            return (eVar == null || !eVar.X(scope, instance)) ? w0.IGNORED : w0.IMMINENT;
        }
        if (!scope.i()) {
            return w0.IGNORED;
        }
        w0 w0VarQ = Q(scope, bVarH, instance);
        if (w0VarQ != w0.IGNORED) {
            S();
        }
        return w0VarQ;
    }

    @Override // p008k1.j0
    public void s(Function0<Unit> block) {
        this.composer.f1(block);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p008k1.j0
    public void t(Set<? extends Object> values) {
        Object obj;
        Object objPlus;
        do {
            obj = this.pendingModifications.get();
            if (obj == null || Intrinsics.areEqual(obj, p008k1.w.f19209a)) {
                objPlus = values;
            } else if (obj instanceof Set) {
                objPlus = new Set[]{obj, values};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.pendingModifications).toString());
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                objPlus = ArraysKt.plus((Set[]) obj, values);
            }
        } while (!androidx.camera.view.i.a(this.pendingModifications, obj, objPlus));
        if (obj == null) {
            synchronized (this.lock) {
                J();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // p008k1.j0
    public void u() {
        synchronized (this.lock) {
            try {
                C(this.changes);
                J();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                try {
                    if (!this.abandonSet.isEmpty()) {
                        s1.d0 d0Var = this.rememberManager;
                        try {
                            d0Var.r(this.abandonSet, this.composer.O0());
                            d0Var.j();
                        } finally {
                            d0Var.i();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    y();
                    throw th2;
                }
            }
        }
    }

    @Override // p008k1.j0
    public boolean v() {
        return this.composer.getIsComposing();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x004f, LOOP:0: B:11:0x001f->B:23:0x0059, LOOP_END, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:20:0x0051, B:23:0x0059, B:24:0x005c, B:25:0x0061), top: B:30:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0061 A[EDGE_INSN: B:33:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:11:0x001f->B:23:0x0059], SYNTHETIC] */
    @Override // p008k1.j0
    public void w(Object value) {
        synchronized (this.lock) {
            try {
                R(value);
                Object objE = this.derivedStates.e(value);
                if (objE != null) {
                    if (objE instanceof u0) {
                        u0 u0Var = (u0) objE;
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
                                            R((h) objArr[(i6 << 3) + i8]);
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
                    } else {
                        R((h) objE);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p008k1.s
    public boolean x() {
        boolean z6;
        synchronized (this.lock) {
            z6 = m1.g.f(this.invalidations) > 0;
        }
        return z6;
    }

    @Override // p008k1.j0
    public void y() {
        this.pendingModifications.set(null);
        this.changes.a();
        this.lateChanges.a();
        if (this.abandonSet.isEmpty()) {
            return;
        }
        s1.d0 d0Var = this.rememberManager;
        try {
            d0Var.r(this.abandonSet, this.composer.O0());
            d0Var.j();
        } finally {
            d0Var.i();
        }
    }

    public /* synthetic */ e(p008k1.t tVar, p008k1.c cVar, CoroutineContext coroutineContext, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(tVar, cVar, (i6 & 4) != 0 ? null : coroutineContext);
    }
}
