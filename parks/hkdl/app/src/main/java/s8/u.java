package s8;

import android.os.Bundle;
import androidx.lifecycle.e0;
import androidx.lifecycle.w1;
import androidx.view.a2;
import androidx.view.b2;
import androidx.view.e2;
import androidx.view.f0;
import androidx.view.g0;
import androidx.view.i1;
import androidx.view.k1;
import androidx.view.m2;
import androidx.view.n0;
import androidx.view.n2;
import androidx.view.o1;
import androidx.view.s0;
import androidx.view.y1;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.serialization.SerializersKt;
import ln0.j0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 |2\u00020\u0001:\u0002\u0099\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JA\u0010\u001c\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010\"J?\u0010&\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u000e\u0010#\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\u0006\u0010$\u001a\u00020\u001a2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001aH\u0000¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u0004\u0018\u00010\u001a2\u0006\u0010(\u001a\u00020\u001aH\u0000¢\u0006\u0004\b,\u0010-Jf\u00104\u001a\u00020\u00052\u000e\u0010/\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0.2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152#\b\u0002\u00103\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u000500H\u0000¢\u0006\u0004\b4\u00105JT\u00108\u001a\u00020\u00052\u000e\u0010/\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0.2\u0006\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u000e2#\b\u0002\u00103\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u000500H\u0000¢\u0006\u0004\b8\u00109J#\u0010<\u001a\u00020\u00052\n\u0010;\u001a\u00060:R\u00020\u00022\u0006\u0010$\u001a\u00020\u001aH\u0000¢\u0006\u0004\b<\u0010=J'\u0010@\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\t2\u000e\u0010?\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0004\b@\u0010AJ9\u0010C\u001a\u00020\u00052\n\u0010;\u001a\u00060:R\u00020\u00022\u0006\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u000e2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\bC\u0010DJ1\u0010F\u001a\u00020\u00052\n\u0010;\u001a\u00060:R\u00020\u00022\u0006\u0010E\u001a\u00020\u001a2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u001aH\u0000¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\u00052\u0006\u0010K\u001a\u00020JH\u0000¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u00052\u0006\u0010K\u001a\u00020JH\u0000¢\u0006\u0004\bN\u0010MJ\u000f\u0010O\u001a\u00020\u000eH\u0000¢\u0006\u0004\bO\u0010PJ\u001f\u0010S\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\u000eH\u0000¢\u0006\u0004\bS\u0010TJ'\u0010U\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u000eH\u0000¢\u0006\u0004\bU\u0010VJ'\u0010Y\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020W2\u0006\u0010R\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u000eH\u0000¢\u0006\u0004\bY\u0010ZJ)\u0010[\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\u000e2\b\b\u0002\u00107\u001a\u00020\u000eH\u0000¢\u0006\u0004\b[\u0010VJ3\u0010\\\u001a\u00020\u000e\"\b\b\u0000\u0010!*\u00020\u00012\u0006\u0010X\u001a\u00028\u00002\u0006\u0010R\u001a\u00020\u000e2\b\b\u0002\u00107\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\\\u0010]J'\u0010^\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020W2\u0006\u0010R\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u000eH\u0000¢\u0006\u0004\b^\u0010ZJ9\u0010a\u001a\u00020\u000e2\u0010\u0010_\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030.0\u00192\u0006\u0010`\u001a\u00020\t2\u0006\u0010R\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u000eH\u0000¢\u0006\u0004\ba\u0010bJ%\u0010d\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u001a2\f\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\bd\u0010eJ1\u0010g\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u001a2\b\b\u0002\u00107\u001a\u00020\u000e2\u000e\b\u0002\u0010f\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0000¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020\u0011H\u0000¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u000eH\u0000¢\u0006\u0004\bk\u0010PJ\u000f\u0010l\u001a\u00020\u0005H\u0000¢\u0006\u0004\bl\u0010mJ\u0015\u0010n\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0000¢\u0006\u0004\bn\u0010oJ'\u0010s\u001a\u00020\u00052\u0006\u0010q\u001a\u00020p2\u000e\u0010r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0004\bs\u0010tJ\u001f\u0010u\u001a\u00020\u00052\u000e\u0010r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0004\bu\u0010vJ\u0019\u0010y\u001a\u0004\u0018\u00010W2\u0006\u0010x\u001a\u00020wH\u0000¢\u0006\u0004\by\u0010zJ%\u0010|\u001a\u0004\u0018\u00010\t2\u0006\u0010Q\u001a\u00020\u00112\n\b\u0002\u0010{\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b|\u0010}J6\u0010\u007f\u001a\u0004\u0018\u00010\t2\u0006\u0010>\u001a\u00020\t2\u0006\u0010Q\u001a\u00020\u00112\u0006\u0010~\u001a\u00020\u000e2\n\b\u0002\u0010{\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0012\u0010\u0081\u0001\u001a\u00020pH\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J$\u0010\u0083\u0001\u001a\u00020W\"\b\b\u0000\u0010!*\u00020\u00012\u0006\u0010X\u001a\u00028\u0000H\u0000¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J>\u0010\u0085\u0001\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J0\u0010\u0087\u0001\u001a\u00020\u00052\u0006\u0010X\u001a\u00020W2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J:\u0010\u0089\u0001\u001a\u00020\u0005\"\b\b\u0000\u0010!*\u00020\u00012\u0006\u0010X\u001a\u00028\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001a\u0010\u008b\u0001\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\"\u0010\u008e\u0001\u001a\u00020\u00052\u000f\u0010\u008d\u0001\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\fH\u0000¢\u0006\u0005\b\u008e\u0001\u0010vJ\u001c\u0010\u0091\u0001\u001a\u00020\u00052\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001H\u0001¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001c\u0010\u0095\u0001\u001a\u00020\u00052\b\u0010\u0094\u0001\u001a\u00030\u0093\u0001H\u0000¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001a\u0010\u0097\u0001\u001a\u00020\u001a2\u0006\u0010Q\u001a\u00020\u0011H\u0000¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001b\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R.\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R+\u0010¨\u0001\u001a\u0004\u0018\u00010p8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010\u0082\u0001\"\u0006\b¦\u0001\u0010§\u0001R0\u0010\u00ad\u0001\u001a\n\u0018\u00010\u000bj\u0004\u0018\u0001`\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010\u008c\u0001\"\u0005\b¬\u0001\u0010vR6\u0010µ\u0001\u001a\u000f\u0012\b\u0012\u00060\u000bj\u0002`\f\u0018\u00010®\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R%\u0010º\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001e8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R,\u0010À\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190»\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001R,\u0010Æ\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190Á\u00018AX\u0080\u0004¢\u0006\u0010\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001R,\u0010É\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190»\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÇ\u0001\u0010½\u0001\u001a\u0006\bÈ\u0001\u0010¿\u0001R,\u0010Ì\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190Á\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÊ\u0001\u0010Ã\u0001\u001a\u0006\bË\u0001\u0010Å\u0001R,\u0010Ò\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0Í\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R-\u0010Ö\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0005\u0012\u00030Ó\u00010Í\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÔ\u0001\u0010Ï\u0001\u001a\u0006\bÕ\u0001\u0010Ñ\u0001R-\u0010Ø\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010W0Í\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b&\u0010Ï\u0001\u001a\u0006\b×\u0001\u0010Ñ\u0001R2\u0010Û\u0001\u001a\u0015\u0012\u0004\u0012\u00020W\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0Í\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÙ\u0001\u0010Ï\u0001\u001a\u0006\bÚ\u0001\u0010Ñ\u0001R/\u0010à\u0001\u001a\u0005\u0018\u00010\u008f\u00012\n\u0010Ü\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0005\bL\u0010Ý\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001R,\u0010è\u0001\u001a\u0005\u0018\u00010á\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001R$\u0010ì\u0001\u001a\t\u0012\u0004\u0012\u00020J0é\u00018\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\bi\u0010ê\u0001\u001a\u0005\bë\u0001\u0010oR)\u0010ó\u0001\u001a\u00030í\u00018@@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b@\u0010î\u0001\u001a\u0006\bï\u0001\u0010ð\u0001\"\u0006\bñ\u0001\u0010ò\u0001R\u001f\u0010ø\u0001\u001a\u00030ô\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bk\u0010õ\u0001\u001a\u0006\bö\u0001\u0010÷\u0001R*\u0010\u0080\u0002\u001a\u00030ù\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bú\u0001\u0010û\u0001\u001a\u0006\bü\u0001\u0010ý\u0001\"\u0006\bþ\u0001\u0010ÿ\u0001R8\u0010\u0083\u0002\u001a\u001b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0.\u0012\b\u0012\u00060:R\u00020\u00020Í\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0081\u0002\u0010Ï\u0001\u001a\u0006\b\u0082\u0002\u0010Ñ\u0001RF\u0010\u008a\u0002\u001a\u001f\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u0005\u0018\u0001008\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0084\u0002\u0010\u0085\u0002\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002\"\u0006\b\u0088\u0002\u0010\u0089\u0002RF\u0010\u008e\u0002\u001a\u001f\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u0005\u0018\u0001008\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u008b\u0002\u0010\u0085\u0002\u001a\u0006\b\u008c\u0002\u0010\u0087\u0002\"\u0006\b\u008d\u0002\u0010\u0089\u0002R,\u0010\u0091\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e0Í\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008f\u0002\u0010Ï\u0001\u001a\u0006\b\u0090\u0002\u0010Ñ\u0001R\u0018\u0010\u0092\u0002\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\ba\u0010\u0097\u0001R\u001d\u0010\u0093\u0002\u001a\t\u0012\u0004\u0012\u00020\u001a0é\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001c\u0010ê\u0001R&\u0010\u0099\u0002\u001a\t\u0012\u0004\u0012\u00020\u001a0\u0094\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0095\u0002\u0010\u0096\u0002\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002R\u0015\u0010\u009d\u0002\u001a\u00030\u009a\u00028F¢\u0006\b\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002R(\u0010q\u001a\u00020p2\u0006\u0010q\u001a\u00020p8A@AX\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u009e\u0002\u0010\u0082\u0001\"\u0006\b\u009f\u0002\u0010§\u0001R,\u0010 \u0002\u001a\u00030ù\u00012\b\u0010 \u0002\u001a\u00030ù\u00018@@AX\u0080\u000e¢\u0006\u0010\u001a\u0006\b¡\u0002\u0010ý\u0001\"\u0006\b¢\u0002\u0010ÿ\u0001R\u0019\u0010¥\u0002\u001a\u0004\u0018\u00010\t8@X\u0080\u0004¢\u0006\b\u001a\u0006\b£\u0002\u0010¤\u0002R\u0019\u0010¨\u0002\u001a\u0004\u0018\u00010\u001a8@X\u0080\u0004¢\u0006\b\u001a\u0006\b¦\u0002\u0010§\u0002¨\u0006©\u0002"}, d2 = {"Ls8/u;", "", "Landroidx/navigation/n0;", "navController", "Lkotlin/Function0;", "", "updateOnBackPressedCallbackEnabledCallback", "<init>", "(Landroidx/navigation/n0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/navigation/k1;", "node", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "args", "", "U", "(Landroidx/navigation/k1;Landroid/os/Bundle;)Z", "", "id", "Landroidx/navigation/y1;", "navOptions", "Landroidx/navigation/m2$a;", "navigatorExtras", "y0", "(ILandroid/os/Bundle;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)Z", "", "Landroidx/navigation/f0;", "entries", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "(Ljava/util/List;Landroid/os/Bundle;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)Z", "Lkotlin/collections/ArrayDeque;", "Landroidx/navigation/g0;", "backStackState", "T", "(Lkotlin/collections/ArrayDeque;)Ljava/util/List;", "finalArgs", "backStackEntry", "restoredEntries", "m", "(Landroidx/navigation/k1;Landroid/os/Bundle;Landroidx/navigation/f0;Ljava/util/List;)V", MapBundleKey.OfflineMapKey.OFFLINE_CHILD, "parent", "X", "(Landroidx/navigation/f0;Landroidx/navigation/f0;)V", "F0", "(Landroidx/navigation/f0;)Landroidx/navigation/f0;", "Landroidx/navigation/m2;", "navigator", "Lkotlin/Function1;", "Lkotlin/ParameterName;", MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "handler", "d0", "(Landroidx/navigation/m2;Ljava/util/List;Landroidx/navigation/y1;Landroidx/navigation/m2$a;Lkotlin/jvm/functions/Function1;)V", "popUpTo", "saveState", "m0", "(Landroidx/navigation/m2;Landroidx/navigation/f0;ZLkotlin/jvm/functions/Function1;)V", "Landroidx/navigation/n0$b;", "state", "v0", "(Landroidx/navigation/n0$b;Landroidx/navigation/f0;)V", "destination", "arguments", "r", "(Landroidx/navigation/k1;Landroid/os/Bundle;)Landroidx/navigation/f0;", "superCallback", "g0", "(Landroidx/navigation/n0$b;Landroidx/navigation/f0;ZLkotlin/jvm/functions/Function0;)V", "entry", "Y", "(Landroidx/navigation/n0$b;Landroidx/navigation/f0;Lkotlin/jvm/functions/Function0;)V", "u0", "(Landroidx/navigation/f0;)V", "Landroidx/navigation/n0$c;", "listener", "o", "(Landroidx/navigation/n0$c;)V", "w0", "h0", "()Z", "destinationId", "inclusive", "i0", "(IZ)Z", "j0", "(IZZ)Z", "", "route", "k0", "(Ljava/lang/String;ZZ)Z", "n0", "o0", "(Ljava/lang/Object;ZZ)Z", "p0", "popOperations", "foundDestination", "y", "(Ljava/util/List;Landroidx/navigation/k1;ZZ)Z", "onComplete", "l0", "(Landroidx/navigation/f0;Lkotlin/jvm/functions/Function0;)V", "savedState", "r0", "(Landroidx/navigation/f0;ZLkotlin/collections/ArrayDeque;)V", "q", "(I)Z", "s", "G0", "()V", "t0", "()Ljava/util/List;", "Landroidx/navigation/o1;", "graph", "startDestinationArgs", "C0", "(Landroidx/navigation/o1;Landroid/os/Bundle;)V", "e0", "(Landroid/os/Bundle;)V", "", "deepLink", "F", "([I)Ljava/lang/String;", "matchingDest", "B", "(ILandroidx/navigation/k1;)Landroidx/navigation/k1;", "searchChildren", "D", "(Landroidx/navigation/k1;IZLandroidx/navigation/k1;)Landroidx/navigation/k1;", "P", "()Landroidx/navigation/o1;", "G", "(Ljava/lang/Object;)Ljava/lang/String;", "a0", "(Landroidx/navigation/k1;Landroid/os/Bundle;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)V", "c0", "(Ljava/lang/String;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)V", "b0", "(Ljava/lang/Object;Landroidx/navigation/y1;Landroidx/navigation/m2$a;)V", "A0", "()Landroid/os/Bundle;", "navState", "x0", "Landroidx/lifecycle/e0;", "owner", "D0", "(Landroidx/lifecycle/e0;)V", "Landroidx/lifecycle/w1;", "viewModelStore", "E0", "(Landroidx/lifecycle/w1;)V", "I", "(I)Landroidx/navigation/f0;", "a", "Landroidx/navigation/n0;", "getNavController", "()Landroidx/navigation/n0;", "b", "Lkotlin/jvm/functions/Function0;", "getUpdateOnBackPressedCallbackEnabledCallback", "()Lkotlin/jvm/functions/Function0;", "setUpdateOnBackPressedCallbackEnabledCallback", "(Lkotlin/jvm/functions/Function0;)V", "c", "Landroidx/navigation/o1;", "R", "set_graph$navigation_runtime_release", "(Landroidx/navigation/o1;)V", "_graph", com.baidu.mapsdkplatform.comapi.d.a, "Landroid/os/Bundle;", "getNavigatorStateToRestore$navigation_runtime_release", "setNavigatorStateToRestore$navigation_runtime_release", "navigatorStateToRestore", "", "e", "[Landroid/os/Bundle;", "getBackStackToRestore$navigation_runtime_release", "()[Landroid/os/Bundle;", "setBackStackToRestore$navigation_runtime_release", "([Landroid/os/Bundle;)V", "backStackToRestore", "f", "Lkotlin/collections/ArrayDeque;", "H", "()Lkotlin/collections/ArrayDeque;", "backQueue", "Lln0/d0;", "g", "Lln0/d0;", "get_currentBackStack$navigation_runtime_release", "()Lln0/d0;", "_currentBackStack", "Lkotlinx/coroutines/flow/StateFlow;", "h", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentBackStack$navigation_runtime_release", "()Lkotlinx/coroutines/flow/StateFlow;", "currentBackStack", "i", "get_visibleEntries$navigation_runtime_release", "_visibleEntries", "j", "Q", "visibleEntries", "", "k", "Ljava/util/Map;", "getChildToParentEntries$navigation_runtime_release", "()Ljava/util/Map;", "childToParentEntries", "Ls8/a;", "l", "getParentToChildCount$navigation_runtime_release", "parentToChildCount", "getBackStackMap$navigation_runtime_release", "backStackMap", "n", "getBackStackStates$navigation_runtime_release", "backStackStates", "value", "Landroidx/lifecycle/e0;", "getLifecycleOwner$navigation_runtime_release", "()Landroidx/lifecycle/e0;", "lifecycleOwner", "Landroidx/navigation/s0;", "p", "Landroidx/navigation/s0;", "getViewModel$navigation_runtime_release", "()Landroidx/navigation/s0;", "setViewModel$navigation_runtime_release", "(Landroidx/navigation/s0;)V", "viewModel", "", "Ljava/util/List;", "getOnDestinationChangedListeners$navigation_runtime_release", "onDestinationChangedListeners", "Landroidx/lifecycle/u$b;", "Landroidx/lifecycle/u$b;", "M", "()Landroidx/lifecycle/u$b;", "setHostLifecycleState$navigation_runtime_release", "(Landroidx/lifecycle/u$b;)V", "hostLifecycleState", "Landroidx/lifecycle/d0;", "Landroidx/lifecycle/d0;", "getLifecycleObserver$navigation_runtime_release", "()Landroidx/lifecycle/d0;", "lifecycleObserver", "Landroidx/navigation/n2;", "t", "Landroidx/navigation/n2;", "S", "()Landroidx/navigation/n2;", "set_navigatorProvider$navigation_runtime_release", "(Landroidx/navigation/n2;)V", "_navigatorProvider", "u", "getNavigatorState$navigation_runtime_release", "navigatorState", "v", "Lkotlin/jvm/functions/Function1;", "getAddToBackStackHandler$navigation_runtime_release", "()Lkotlin/jvm/functions/Function1;", "setAddToBackStackHandler$navigation_runtime_release", "(Lkotlin/jvm/functions/Function1;)V", "addToBackStackHandler", "w", "getPopFromBackStackHandler$navigation_runtime_release", "setPopFromBackStackHandler$navigation_runtime_release", "popFromBackStackHandler", "x", "getEntrySavedState$navigation_runtime_release", "entrySavedState", "dispatchReentrantCount", "backStackEntriesToDispatch", "Lln0/c0;", "A", "Lln0/c0;", "get_currentBackStackEntryFlow$navigation_runtime_release", "()Lln0/c0;", "_currentBackStackEntryFlow", "Ls8/h;", "N", "()Ls8/h;", "navContext", "L", "B0", "navigatorProvider", "O", "setNavigatorProvider$navigation_runtime_release", "K", "()Landroidx/navigation/k1;", "currentDestination", "J", "()Landroidx/navigation/f0;", "currentBackStackEntry", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavControllerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavControllerImpl.kt\nandroidx/navigation/internal/NavControllerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 NavigatorProvider.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProviderKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 7 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 8 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 9 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 10 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 11 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n+ 12 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1780:1\n1#2:1781\n1#2:1869\n1#2:1940\n1#2:1962\n1#2:1985\n1#2:2007\n1#2:2030\n1#2:2053\n84#3:1782\n84#3:1783\n84#3:1784\n2632#4,3:1785\n543#4,6:1788\n1863#4,2:1798\n1863#4,2:1800\n1863#4,2:1802\n1863#4,2:1804\n1863#4:1806\n774#4:1807\n865#4,2:1808\n1864#4:1810\n774#4:1811\n865#4,2:1812\n774#4:1814\n865#4,2:1815\n1863#4,2:1817\n1863#4:1819\n1797#4,3:1820\n1864#4:1823\n827#4:1832\n855#4,2:1833\n1863#4:1835\n1864#4:1843\n1246#4,4:1846\n1863#4,2:1872\n1863#4,2:1874\n388#4,7:1876\n1557#4:1883\n1628#4,3:1884\n1863#4,2:1887\n1863#4,2:1889\n827#4:1891\n855#4,2:1892\n1863#4,2:1894\n1863#4,2:1896\n543#4,6:1898\n543#4,6:1905\n543#4,6:1911\n1863#4,2:1917\n1863#4,2:1919\n1863#4,2:2056\n1863#4,2:2066\n543#4,6:2068\n543#4,6:2074\n543#4,6:2080\n1317#5,2:1794\n1317#5,2:1796\n183#5,2:2086\n90#6:1824\n106#6:1870\n90#6:1904\n106#6:1941\n106#6:1963\n106#6:1965\n106#6:1986\n106#6:1987\n106#6:2008\n106#6:2010\n106#6:2031\n106#6:2033\n106#6:2054\n106#6:2058\n106#6:2059\n90#6:2060\n381#7,7:1825\n381#7,7:1836\n462#7:1844\n412#7:1845\n27#8:1850\n46#8:1851\n32#8,4:1852\n31#8,7:1862\n27#8:1921\n46#8:1922\n32#8,4:1923\n31#8,7:1933\n27#8:1943\n46#8:1944\n32#8,4:1945\n31#8,7:1955\n27#8:1966\n46#8:1967\n32#8,4:1968\n31#8,7:1978\n27#8:1988\n46#8:1989\n32#8,4:1990\n31#8,7:2000\n27#8:2011\n46#8:2012\n32#8,4:2013\n31#8,7:2023\n27#8:2034\n46#8:2035\n32#8,4:2036\n31#8,7:2046\n126#9:1856\n153#9,3:1857\n126#9:1927\n153#9,3:1928\n126#9:1949\n153#9,3:1950\n126#9:1972\n153#9,3:1973\n126#9:1994\n153#9,3:1995\n126#9:2017\n153#9,3:2018\n126#9:2040\n153#9,3:2041\n37#10,2:1860\n37#10,2:1931\n37#10,2:1953\n37#10,2:1976\n37#10,2:1998\n37#10,2:2021\n37#10,2:2044\n37#10,2:2061\n46#11:1871\n46#11:1942\n46#11:1964\n46#11:2009\n46#11:2032\n46#11:2055\n13504#12,3:2063\n*S KotlinDebug\n*F\n+ 1 NavControllerImpl.kt\nandroidx/navigation/internal/NavControllerImpl\n*L\n1140#1:1869\n1547#1:1940\n1576#1:1962\n1585#1:1985\n1592#1:2007\n1602#1:2030\n1618#1:2053\n121#1:1782\n208#1:1783\n242#1:1784\n272#1:1785,3\n449#1:1788,6\n650#1:1798,2\n653#1:1800,2\n658#1:1802,2\n660#1:1804,2\n858#1:1806\n860#1:1807\n860#1:1808,2\n858#1:1810\n868#1:1811\n868#1:1812,2\n871#1:1814\n871#1:1815,2\n885#1:1817,2\n899#1:1819\n903#1:1820,3\n899#1:1823\n962#1:1832\n962#1:1833,2\n963#1:1835\n963#1:1843\n1093#1:1846,4\n1159#1:1872,2\n1222#1:1874,2\n1232#1:1876,7\n1241#1:1883\n1241#1:1884,3\n1258#1:1887,2\n1268#1:1889,2\n1335#1:1891\n1335#1:1892,2\n1339#1:1894,2\n1383#1:1896,2\n1425#1:1898,6\n1457#1:1905,6\n1486#1:1911,6\n1500#1:1917,2\n1516#1:1919,2\n1624#1:2056,2\n1662#1:2066,2\n1708#1:2068,6\n1718#1:2074,6\n1734#1:2080,6\n511#1:1794,2\n532#1:1796,2\n1762#1:2086,2\n921#1:1824\n1140#1:1870\n1455#1:1904\n1547#1:1941\n1576#1:1963\n1581#1:1965\n1585#1:1986\n1586#1:1987\n1592#1:2008\n1598#1:2010\n1602#1:2031\n1611#1:2033\n1618#1:2054\n1627#1:2058\n1629#1:2059\n1638#1:2060\n947#1:1825,7\n965#1:1836,7\n1093#1:1844\n1093#1:1845\n1140#1:1850\n1140#1:1851\n1140#1:1852,4\n1140#1:1862,7\n1547#1:1921\n1547#1:1922\n1547#1:1923,4\n1547#1:1933,7\n1576#1:1943\n1576#1:1944\n1576#1:1945,4\n1576#1:1955,7\n1585#1:1966\n1585#1:1967\n1585#1:1968,4\n1585#1:1978,7\n1592#1:1988\n1592#1:1989\n1592#1:1990,4\n1592#1:2000,7\n1602#1:2011\n1602#1:2012\n1602#1:2013,4\n1602#1:2023,7\n1618#1:2034\n1618#1:2035\n1618#1:2036,4\n1618#1:2046,7\n1140#1:1856\n1140#1:1857,3\n1547#1:1927\n1547#1:1928,3\n1576#1:1949\n1576#1:1950,3\n1585#1:1972\n1585#1:1973,3\n1592#1:1994\n1592#1:1995,3\n1602#1:2017\n1602#1:2018,3\n1618#1:2040\n1618#1:2041,3\n1140#1:1860,2\n1547#1:1931,2\n1576#1:1953,2\n1585#1:1976,2\n1592#1:1998,2\n1602#1:2021,2\n1618#1:2044,2\n1645#1:2061,2\n1140#1:1871\n1547#1:1942\n1576#1:1964\n1592#1:2009\n1602#1:2032\n1618#1:2055\n1651#1:2063,3\n*E\n"})
public final class u {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final ln0.c0<f0> _currentBackStackEntryFlow;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final n0 navController;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Function0<Unit> updateOnBackPressedCallbackEnabledCallback;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private o1 _graph;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Bundle navigatorStateToRestore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Bundle[] backStackToRestore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ArrayDeque<f0> backQueue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ln0.d0<List<f0>> _currentBackStack;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final StateFlow<List<f0>> currentBackStack;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ln0.d0<List<f0>> _visibleEntries;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final StateFlow<List<f0>> visibleEntries;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Map<f0, f0> childToParentEntries;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Map<f0, a> parentToChildCount;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Map<Integer, String> backStackMap;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Map<String, ArrayDeque<g0>> backStackStates;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private e0 lifecycleOwner;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private s0 viewModel;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final List<n0.c> onDestinationChangedListeners;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private androidx.lifecycle.u.b hostLifecycleState;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final androidx.lifecycle.d0 lifecycleObserver;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private n2 _navigatorProvider;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final Map<m2<? extends k1>, n0.b> navigatorState;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private Function1<? super f0, Unit> addToBackStackHandler;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private Function1<? super f0, Unit> popFromBackStackHandler;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final Map<f0, Boolean> entrySavedState;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private int dispatchReentrantCount;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final List<f0> backStackEntriesToDispatch;

    public u(n0 n0Var, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(n0Var, "navController");
        Intrinsics.checkNotNullParameter(function0, "updateOnBackPressedCallbackEnabledCallback");
        this.navController = n0Var;
        this.updateOnBackPressedCallbackEnabledCallback = function0;
        this.backQueue = new ArrayDeque<>();
        ln0.d0<List<f0>> d0VarA = ln0.s0.a(CollectionsKt.emptyList());
        this._currentBackStack = d0VarA;
        this.currentBackStack = ln0.k.c(d0VarA);
        ln0.d0<List<f0>> d0VarA2 = ln0.s0.a(CollectionsKt.emptyList());
        this._visibleEntries = d0VarA2;
        this.visibleEntries = ln0.k.c(d0VarA2);
        this.childToParentEntries = new LinkedHashMap();
        this.parentToChildCount = new LinkedHashMap();
        this.backStackMap = new LinkedHashMap();
        this.backStackStates = new LinkedHashMap();
        this.onDestinationChangedListeners = new ArrayList();
        this.hostLifecycleState = androidx.lifecycle.u.b.INITIALIZED;
        this.lifecycleObserver = new androidx.lifecycle.b0() { // from class: s8.l
            public final void onStateChanged(e0 e0Var, androidx.lifecycle.u.a aVar) {
                u.W(this.a, e0Var, aVar);
            }
        };
        this._navigatorProvider = new n2();
        this.navigatorState = new LinkedHashMap();
        this.entrySavedState = new LinkedHashMap();
        this.backStackEntriesToDispatch = new ArrayList();
        this._currentBackStackEntryFlow = j0.b(1, 0, kn0.a.DROP_OLDEST, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(Ref.BooleanRef booleanRef, List list, Ref.IntRef intRef, u uVar, Bundle bundle, f0 f0Var) {
        List<f0> listEmptyList;
        Intrinsics.checkNotNullParameter(f0Var, "entry");
        booleanRef.element = true;
        int iIndexOf = list.indexOf(f0Var);
        if (iIndexOf != -1) {
            int i = iIndexOf + 1;
            listEmptyList = list.subList(intRef.element, i);
            intRef.element = i;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        uVar.m(f0Var.getDestination(), bundle, f0Var, listEmptyList);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ k1 C(u uVar, int i, k1 k1Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            k1Var = null;
        }
        return uVar.B(i, k1Var);
    }

    public static /* synthetic */ k1 E(u uVar, k1 k1Var, int i, boolean z, k1 k1Var2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            k1Var2 = null;
        }
        return uVar.D(k1Var, i, z, k1Var2);
    }

    private final List<f0> T(ArrayDeque<g0> backStackState) {
        k1 k1VarL;
        ArrayList arrayList = new ArrayList();
        f0 f0Var = (f0) this.backQueue.lastOrNull();
        if (f0Var == null || (k1VarL = f0Var.getDestination()) == null) {
            k1VarL = L();
        }
        if (backStackState != null) {
            k1 k1Var = k1VarL;
            for (g0 g0Var : backStackState) {
                u uVar = this;
                k1 k1VarE = E(uVar, k1Var, g0Var.b(), true, null, 8, null);
                if (k1VarE == null) {
                    throw new IllegalStateException(("Restore State failed: destination " + k1.INSTANCE.d(uVar.N(), g0Var.b()) + " cannot be found from the current destination " + k1Var).toString());
                }
                arrayList.add(g0Var.d(uVar.N(), k1VarE, uVar.M(), uVar.viewModel));
                k1Var = k1VarE;
                this = uVar;
            }
        }
        return arrayList;
    }

    private final boolean U(k1 node, Bundle args) {
        int iNextIndex;
        k1 destination;
        f0 f0VarJ = J();
        ArrayDeque<f0> arrayDeque = this.backQueue;
        ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            if (((f0) listIterator.previous()).getDestination() == node) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex == -1) {
            return false;
        }
        if (node instanceof o1) {
            List list = SequencesKt.toList(SequencesKt.map(o1.INSTANCE.b((o1) node), new Function1() { // from class: s8.j
                public final Object invoke(Object obj) {
                    return Integer.valueOf(u.V((k1) obj));
                }
            }));
            if (this.backQueue.size() - iNextIndex != list.size()) {
                return false;
            }
            ArrayDeque<f0> arrayDeque2 = this.backQueue;
            List listSubList = arrayDeque2.subList(iNextIndex, arrayDeque2.size());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSubList, 10));
            Iterator it = listSubList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((f0) it.next()).getDestination().o()));
            }
            if (!Intrinsics.areEqual(arrayList, list)) {
                return false;
            }
        } else if (f0VarJ == null || (destination = f0VarJ.getDestination()) == null || node.o() != destination.o()) {
            return false;
        }
        ArrayDeque<f0> arrayDeque3 = new ArrayDeque();
        while (CollectionsKt.getLastIndex(this.backQueue) >= iNextIndex) {
            f0 f0Var = (f0) CollectionsKt.removeLast(this.backQueue);
            F0(f0Var);
            arrayDeque3.addFirst(new f0(f0Var, f0Var.getDestination().f(args)));
        }
        for (f0 f0Var2 : arrayDeque3) {
            o1 parent = f0Var2.getDestination().getParent();
            if (parent != null) {
                X(f0Var2, I(parent.o()));
            }
            this.backQueue.add(f0Var2);
        }
        for (f0 f0Var3 : arrayDeque3) {
            this._navigatorProvider.e(f0Var3.getDestination().getNavigatorName()).onLaunchSingleTop(f0Var3);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int V(k1 k1Var) {
        Intrinsics.checkNotNullParameter(k1Var, "it");
        return k1Var.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(u uVar, e0 e0Var, androidx.lifecycle.u.a aVar) {
        Intrinsics.checkNotNullParameter(e0Var, "<unused var>");
        Intrinsics.checkNotNullParameter(aVar, "event");
        uVar.hostLifecycleState = aVar.getTargetState();
        if (uVar._graph != null) {
            Iterator it = CollectionsKt.toMutableList(uVar.backQueue).iterator();
            while (it.hasNext()) {
                ((f0) it.next()).k(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(Ref.BooleanRef booleanRef, u uVar, k1 k1Var, Bundle bundle, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "it");
        booleanRef.element = true;
        n(uVar, k1Var, bundle, f0Var, null, 8, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private final void m(k1 node, Bundle finalArgs, f0 backStackEntry, List<f0> restoredEntries) {
        Bundle bundle;
        ArrayDeque<f0> arrayDeque;
        k1 destination;
        List<f0> list;
        o1 o1Var;
        f0 f0VarPrevious;
        f0 f0VarPrevious2;
        List<f0> list2 = restoredEntries;
        k1 destination2 = backStackEntry.getDestination();
        if (!(destination2 instanceof androidx.view.n)) {
            while (!this.backQueue.isEmpty() && (((f0) this.backQueue.last()).getDestination() instanceof androidx.view.n) && q0(this, ((f0) this.backQueue.last()).getDestination().o(), true, false, 4, null)) {
            }
        }
        ArrayDeque arrayDeque2 = new ArrayDeque();
        f0 f0Var = null;
        if (node instanceof o1) {
            k1 k1Var = destination2;
            while (true) {
                Intrinsics.checkNotNull(k1Var);
                o1 parent = k1Var.getParent();
                if (parent != null) {
                    ListIterator<f0> listIterator = list2.listIterator(list2.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            f0VarPrevious2 = null;
                            break;
                        }
                        f0VarPrevious2 = listIterator.previous();
                    } while (!Intrinsics.areEqual(f0VarPrevious2.getDestination(), parent));
                    f0 f0VarB = f0VarPrevious2;
                    if (f0VarB == null) {
                        bundle = finalArgs;
                        destination = destination2;
                        f0VarB = f0.Companion.b(f0.INSTANCE, N(), parent, bundle, M(), this.viewModel, null, null, 96, null);
                    } else {
                        bundle = finalArgs;
                        destination = destination2;
                    }
                    arrayDeque2.addFirst(f0VarB);
                    if (this.backQueue.isEmpty() || ((f0) this.backQueue.last()).getDestination() != parent) {
                        list = restoredEntries;
                        arrayDeque = arrayDeque2;
                    } else {
                        list = restoredEntries;
                        arrayDeque = arrayDeque2;
                        s0(this, (f0) this.backQueue.last(), false, null, 6, null);
                    }
                } else {
                    bundle = finalArgs;
                    arrayDeque = arrayDeque2;
                    destination = destination2;
                    list = list2;
                }
                if (parent == null || parent == node) {
                    break;
                }
                list2 = list;
                k1Var = parent;
                arrayDeque2 = arrayDeque;
                destination2 = destination;
            }
        } else {
            bundle = finalArgs;
            arrayDeque = arrayDeque2;
            destination = destination2;
            list = list2;
            backStackEntry = backStackEntry;
        }
        k1 destination3 = arrayDeque.isEmpty() ? destination : ((f0) arrayDeque.first()).getDestination();
        while (destination3 != null && B(destination3.o(), destination3) != destination3) {
            o1 parent2 = destination3.getParent();
            if (parent2 != null) {
                Bundle bundle2 = (bundle == null || !g9.c.x(g9.c.a(bundle))) ? bundle : null;
                ListIterator<f0> listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        f0VarPrevious = null;
                        break;
                    }
                    f0VarPrevious = listIterator2.previous();
                } while (!Intrinsics.areEqual(f0VarPrevious.getDestination(), parent2));
                f0 f0VarB2 = f0VarPrevious;
                if (f0VarB2 == null) {
                    o1Var = parent2;
                    f0VarB2 = f0.Companion.b(f0.INSTANCE, N(), o1Var, parent2.f(bundle2), M(), this.viewModel, null, null, 96, null);
                } else {
                    o1Var = parent2;
                }
                arrayDeque.addFirst(f0VarB2);
            } else {
                o1Var = parent2;
            }
            destination3 = o1Var;
        }
        if (!arrayDeque.isEmpty()) {
            destination = ((f0) arrayDeque.first()).getDestination();
        }
        while (!this.backQueue.isEmpty() && (((f0) this.backQueue.last()).getDestination() instanceof o1)) {
            k1 destination4 = ((f0) this.backQueue.last()).getDestination();
            Intrinsics.checkNotNull(destination4, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((o1) destination4).N().e(destination.o()) != null) {
                break;
            } else {
                s0(this, (f0) this.backQueue.last(), false, null, 6, null);
            }
        }
        f0 f0Var2 = (f0) this.backQueue.firstOrNull();
        if (f0Var2 == null) {
            f0Var2 = (f0) arrayDeque.firstOrNull();
        }
        if (!Intrinsics.areEqual(f0Var2 != null ? f0Var2.getDestination() : null, this._graph)) {
            ListIterator<f0> listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                f0 f0VarPrevious3 = listIterator3.previous();
                k1 destination5 = f0VarPrevious3.getDestination();
                o1 o1Var2 = this._graph;
                Intrinsics.checkNotNull(o1Var2);
                if (Intrinsics.areEqual(destination5, o1Var2)) {
                    f0Var = f0VarPrevious3;
                    break;
                }
            }
            f0 f0VarB3 = f0Var;
            if (f0VarB3 == null) {
                f0.Companion companion = f0.INSTANCE;
                h hVarN = N();
                o1 o1Var3 = this._graph;
                Intrinsics.checkNotNull(o1Var3);
                o1 o1Var4 = this._graph;
                Intrinsics.checkNotNull(o1Var4);
                f0VarB3 = f0.Companion.b(companion, hVarN, o1Var3, o1Var4.f(bundle), M(), this.viewModel, null, null, 96, null);
            }
            arrayDeque.addFirst(f0VarB3);
        }
        for (f0 f0Var3 : arrayDeque) {
            n0.b bVar = this.navigatorState.get(this._navigatorProvider.e(f0Var3.getDestination().getNavigatorName()));
            if (bVar == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + node.getNavigatorName() + " should already be created").toString());
            }
            bVar.q(f0Var3);
        }
        this.backQueue.addAll(arrayDeque);
        this.backQueue.add(backStackEntry);
        for (f0 f0Var4 : CollectionsKt.plus(arrayDeque, backStackEntry)) {
            o1 parent3 = f0Var4.getDestination().getParent();
            if (parent3 != null) {
                X(f0Var4, I(parent3.o()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void n(u uVar, k1 k1Var, Bundle bundle, f0 f0Var, List list, int i, Object obj) {
        if ((i & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        uVar.m(k1Var, bundle, f0Var, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(a2 a2Var) {
        Intrinsics.checkNotNullParameter(a2Var, "$this$navOptions");
        a2Var.k(true);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ boolean q0(u uVar, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        return uVar.n0(i, z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void s0(u uVar, f0 f0Var, boolean z, ArrayDeque arrayDeque, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            arrayDeque = new ArrayDeque();
        }
        uVar.r0(f0Var, z, arrayDeque);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, u uVar, boolean z, ArrayDeque arrayDeque, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "entry");
        booleanRef.element = true;
        booleanRef2.element = true;
        uVar.r0(f0Var, z, arrayDeque);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1 u(k1 k1Var) {
        Intrinsics.checkNotNullParameter(k1Var, "destination");
        o1 parent = k1Var.getParent();
        if (parent == null || parent.P() != k1Var.o()) {
            return null;
        }
        return k1Var.getParent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v(u uVar, k1 k1Var) {
        Intrinsics.checkNotNullParameter(k1Var, "destination");
        return !uVar.backStackMap.containsKey(Integer.valueOf(k1Var.o()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1 w(k1 k1Var) {
        Intrinsics.checkNotNullParameter(k1Var, "destination");
        o1 parent = k1Var.getParent();
        if (parent == null || parent.P() != k1Var.o()) {
            return null;
        }
        return k1Var.getParent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(u uVar, k1 k1Var) {
        Intrinsics.checkNotNullParameter(k1Var, "destination");
        return !uVar.backStackMap.containsKey(Integer.valueOf(k1Var.o()));
    }

    private final boolean y0(int id, Bundle args, y1 navOptions, m2.a navigatorExtras) {
        if (!this.backStackMap.containsKey(Integer.valueOf(id))) {
            return false;
        }
        final String str = this.backStackMap.get(Integer.valueOf(id));
        CollectionsKt.removeAll(this.backStackMap.values(), new Function1() { // from class: s8.t
            public final Object invoke(Object obj) {
                return Boolean.valueOf(u.z0(str, (String) obj));
            }
        });
        return z(T((ArrayDeque) TypeIntrinsics.asMutableMap(this.backStackStates).remove(str)), args, navOptions, navigatorExtras);
    }

    private final boolean z(List<f0> entries, Bundle args, y1 navOptions, m2.a navigatorExtras) {
        f0 f0Var;
        k1 destination;
        ArrayList<List<f0>> arrayList = new ArrayList();
        ArrayList<f0> arrayList2 = new ArrayList();
        for (Object obj : entries) {
            if (!(((f0) obj).getDestination() instanceof o1)) {
                arrayList2.add(obj);
            }
        }
        for (f0 f0Var2 : arrayList2) {
            List list = (List) CollectionsKt.lastOrNull(arrayList);
            if (Intrinsics.areEqual((list == null || (f0Var = (f0) CollectionsKt.last(list)) == null || (destination = f0Var.getDestination()) == null) ? null : destination.getNavigatorName(), f0Var2.getDestination().getNavigatorName())) {
                list.add(f0Var2);
            } else {
                arrayList.add(CollectionsKt.mutableListOf(new f0[]{f0Var2}));
            }
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        for (List<f0> list2 : arrayList) {
            m2<? extends k1> m2VarE = this._navigatorProvider.e(((f0) CollectionsKt.first(list2)).getDestination().getNavigatorName());
            final Ref.IntRef intRef = new Ref.IntRef();
            final u uVar = this;
            final List<f0> list3 = entries;
            final Bundle bundle = args;
            uVar.d0(m2VarE, list2, navOptions, navigatorExtras, new Function1() { // from class: s8.k
                public final Object invoke(Object obj2) {
                    return u.A(booleanRef, list3, intRef, uVar, bundle, (f0) obj2);
                }
            });
            args = bundle;
            entries = list3;
            this = uVar;
        }
        return booleanRef.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z0(String str, String str2) {
        return Intrinsics.areEqual(str2, str);
    }

    public final Bundle A0() {
        Pair[] pairArr;
        Bundle bundleA;
        Pair[] pairArr2;
        Pair[] pairArr3;
        Pair[] pairArr4;
        Pair[] pairArr5;
        ArrayList arrayList = new ArrayList();
        Map mapEmptyMap = MapsKt.emptyMap();
        if (mapEmptyMap.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList2 = new ArrayList(mapEmptyMap.size());
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                arrayList2.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
            }
            pairArr = (Pair[]) arrayList2.toArray(new Pair[0]);
        }
        Bundle bundleA2 = p4.e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        g9.k.a(bundleA2);
        for (Map.Entry<String, m2<? extends k1>> entry2 : this._navigatorProvider.f().entrySet()) {
            String key = entry2.getKey();
            Bundle bundleOnSaveState = entry2.getValue().onSaveState();
            if (bundleOnSaveState != null) {
                arrayList.add(key);
                g9.k.p(g9.k.a(bundleA2), key, bundleOnSaveState);
            }
        }
        if (arrayList.isEmpty()) {
            bundleA = null;
        } else {
            Map mapEmptyMap2 = MapsKt.emptyMap();
            if (mapEmptyMap2.isEmpty()) {
                pairArr5 = new Pair[0];
            } else {
                ArrayList arrayList3 = new ArrayList(mapEmptyMap2.size());
                for (Map.Entry entry3 : mapEmptyMap2.entrySet()) {
                    arrayList3.add(TuplesKt.to((String) entry3.getKey(), entry3.getValue()));
                }
                pairArr5 = (Pair[]) arrayList3.toArray(new Pair[0]);
            }
            bundleA = p4.e.a((Pair[]) Arrays.copyOf(pairArr5, pairArr5.length));
            Bundle bundleA3 = g9.k.a(bundleA);
            g9.k.t(g9.k.a(bundleA2), "android-support-nav:controller:navigatorState:names", arrayList);
            g9.k.p(bundleA3, "android-support-nav:controller:navigatorState", bundleA2);
        }
        if (!this.backQueue.isEmpty()) {
            if (bundleA == null) {
                Map mapEmptyMap3 = MapsKt.emptyMap();
                if (mapEmptyMap3.isEmpty()) {
                    pairArr4 = new Pair[0];
                } else {
                    ArrayList arrayList4 = new ArrayList(mapEmptyMap3.size());
                    for (Map.Entry entry4 : mapEmptyMap3.entrySet()) {
                        arrayList4.add(TuplesKt.to((String) entry4.getKey(), entry4.getValue()));
                    }
                    pairArr4 = (Pair[]) arrayList4.toArray(new Pair[0]);
                }
                bundleA = p4.e.a((Pair[]) Arrays.copyOf(pairArr4, pairArr4.length));
                g9.k.a(bundleA);
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it = this.backQueue.iterator();
            while (it.hasNext()) {
                arrayList5.add(new g0((f0) it.next()).f());
            }
            g9.k.q(g9.k.a(bundleA), "android-support-nav:controller:backStack", arrayList5);
        }
        if (!this.backStackMap.isEmpty()) {
            if (bundleA == null) {
                Map mapEmptyMap4 = MapsKt.emptyMap();
                if (mapEmptyMap4.isEmpty()) {
                    pairArr3 = new Pair[0];
                } else {
                    ArrayList arrayList6 = new ArrayList(mapEmptyMap4.size());
                    for (Map.Entry entry5 : mapEmptyMap4.entrySet()) {
                        arrayList6.add(TuplesKt.to((String) entry5.getKey(), entry5.getValue()));
                    }
                    pairArr3 = (Pair[]) arrayList6.toArray(new Pair[0]);
                }
                bundleA = p4.e.a((Pair[]) Arrays.copyOf(pairArr3, pairArr3.length));
                g9.k.a(bundleA);
            }
            int[] iArr = new int[this.backStackMap.size()];
            ArrayList arrayList7 = new ArrayList();
            int i = 0;
            for (Map.Entry<Integer, String> entry6 : this.backStackMap.entrySet()) {
                int iIntValue = entry6.getKey().intValue();
                String value = entry6.getValue();
                int i2 = i + 1;
                iArr[i] = iIntValue;
                if (value == null) {
                    value = "";
                }
                arrayList7.add(value);
                i = i2;
            }
            Bundle bundleA4 = g9.k.a(bundleA);
            g9.k.j(bundleA4, "android-support-nav:controller:backStackDestIds", iArr);
            g9.k.t(bundleA4, "android-support-nav:controller:backStackIds", arrayList7);
        }
        if (!this.backStackStates.isEmpty()) {
            if (bundleA == null) {
                Map mapEmptyMap5 = MapsKt.emptyMap();
                if (mapEmptyMap5.isEmpty()) {
                    pairArr2 = new Pair[0];
                } else {
                    ArrayList arrayList8 = new ArrayList(mapEmptyMap5.size());
                    for (Map.Entry entry7 : mapEmptyMap5.entrySet()) {
                        arrayList8.add(TuplesKt.to((String) entry7.getKey(), entry7.getValue()));
                    }
                    pairArr2 = (Pair[]) arrayList8.toArray(new Pair[0]);
                }
                bundleA = p4.e.a((Pair[]) Arrays.copyOf(pairArr2, pairArr2.length));
                g9.k.a(bundleA);
            }
            ArrayList arrayList9 = new ArrayList();
            for (Map.Entry<String, ArrayDeque<g0>> entry8 : this.backStackStates.entrySet()) {
                String key2 = entry8.getKey();
                ArrayDeque<g0> value2 = entry8.getValue();
                arrayList9.add(key2);
                ArrayList arrayList10 = new ArrayList();
                Iterator it2 = value2.iterator();
                while (it2.hasNext()) {
                    arrayList10.add(((g0) it2.next()).f());
                }
                g9.k.q(g9.k.a(bundleA), "android-support-nav:controller:backStackStates:" + key2, arrayList10);
            }
            g9.k.t(g9.k.a(bundleA), "android-support-nav:controller:backStackStates", arrayList9);
        }
        return bundleA;
    }

    public final k1 B(int destinationId, k1 matchingDest) {
        k1 destination;
        o1 o1Var = this._graph;
        if (o1Var == null) {
            return null;
        }
        Intrinsics.checkNotNull(o1Var);
        if (o1Var.o() == destinationId) {
            if (matchingDest == null) {
                return this._graph;
            }
            if (Intrinsics.areEqual(this._graph, matchingDest) && matchingDest.getParent() == null) {
                return this._graph;
            }
        }
        f0 f0Var = (f0) this.backQueue.lastOrNull();
        if (f0Var == null || (destination = f0Var.getDestination()) == null) {
            destination = this._graph;
            Intrinsics.checkNotNull(destination);
        }
        return D(destination, destinationId, false, matchingDest);
    }

    public final void B0(o1 o1Var) {
        Intrinsics.checkNotNullParameter(o1Var, "graph");
        C0(o1Var, null);
    }

    public final void C0(o1 graph, Bundle startDestinationArgs) {
        u uVar;
        Intrinsics.checkNotNullParameter(graph, "graph");
        if (!this.backQueue.isEmpty() && M() == androidx.lifecycle.u.b.DESTROYED) {
            throw new IllegalStateException("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
        }
        if (!Intrinsics.areEqual(this._graph, graph)) {
            o1 o1Var = this._graph;
            if (o1Var != null) {
                for (Integer num : new ArrayList(this.backStackMap.keySet())) {
                    Intrinsics.checkNotNull(num);
                    q(num.intValue());
                }
                uVar = this;
                q0(uVar, o1Var.o(), true, false, 4, null);
            } else {
                uVar = this;
            }
            uVar._graph = graph;
            uVar.e0(startDestinationArgs);
            return;
        }
        int iP = graph.N().p();
        for (int i = 0; i < iP; i++) {
            k1 k1Var = (k1) graph.N().r(i);
            o1 o1Var2 = this._graph;
            Intrinsics.checkNotNull(o1Var2);
            int iL = o1Var2.N().l(i);
            o1 o1Var3 = this._graph;
            Intrinsics.checkNotNull(o1Var3);
            o1Var3.N().o(iL, k1Var);
        }
        for (f0 f0Var : this.backQueue) {
            List<k1> listAsReversed = CollectionsKt.asReversed(SequencesKt.toList(k1.INSTANCE.e(f0Var.getDestination())));
            k1 k1VarI = this._graph;
            Intrinsics.checkNotNull(k1VarI);
            for (k1 k1Var2 : listAsReversed) {
                if (!Intrinsics.areEqual(k1Var2, this._graph) || !Intrinsics.areEqual(k1VarI, graph)) {
                    if (k1VarI instanceof o1) {
                        k1VarI = ((o1) k1VarI).I(k1Var2.o());
                        Intrinsics.checkNotNull(k1VarI);
                    }
                }
            }
            f0Var.n(k1VarI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.navigation.k1, androidx.navigation.o1] */
    /* JADX WARN: Type inference failed for: r1v8, types: [androidx.navigation.o1, java.lang.Object] */
    public final k1 D(k1 destination, int destinationId, boolean searchChildren, k1 matchingDest) {
        ?? parent;
        o1 o1Var;
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (destination.o() == destinationId && (matchingDest == null || (Intrinsics.areEqual(destination, matchingDest) && Intrinsics.areEqual(destination.getParent(), matchingDest.getParent())))) {
            return destination;
        }
        if (destination instanceof o1) {
            o1Var = (o1) destination;
        } else {
            parent = 0;
        }
        if (parent == 0) {
            parent = o1Var;
            parent = destination.getParent();
            Intrinsics.checkNotNull((Object) parent);
        }
        parent = o1Var;
        return parent.L(destinationId, parent, searchChildren, matchingDest);
    }

    public final void D0(e0 owner) {
        androidx.lifecycle.u lifecycle;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (Intrinsics.areEqual(owner, this.lifecycleOwner)) {
            return;
        }
        e0 e0Var = this.lifecycleOwner;
        if (e0Var != null && (lifecycle = e0Var.getLifecycle()) != null) {
            lifecycle.d(this.lifecycleObserver);
        }
        this.lifecycleOwner = owner;
        owner.getLifecycle().a(this.lifecycleObserver);
    }

    public final void E0(w1 viewModelStore) {
        Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
        s0 s0Var = this.viewModel;
        s0.Companion companion = s0.INSTANCE;
        if (Intrinsics.areEqual(s0Var, companion.a(viewModelStore))) {
            return;
        }
        if (!this.backQueue.isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call");
        }
        this.viewModel = companion.a(viewModelStore);
    }

    public final String F(int[] deepLink) {
        o1 o1Var;
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        o1 o1Var2 = this._graph;
        int length = deepLink.length;
        int i = 0;
        while (true) {
            k1 k1VarI = null;
            if (i >= length) {
                return null;
            }
            int i2 = deepLink[i];
            if (i == 0) {
                o1 o1Var3 = this._graph;
                Intrinsics.checkNotNull(o1Var3);
                if (o1Var3.o() == i2) {
                    k1VarI = this._graph;
                }
            } else {
                Intrinsics.checkNotNull(o1Var2);
                k1VarI = o1Var2.I(i2);
            }
            if (k1VarI == null) {
                return k1.INSTANCE.d(N(), i2);
            }
            if (i != deepLink.length - 1 && (k1VarI instanceof o1)) {
                while (true) {
                    o1Var = (o1) k1VarI;
                    Intrinsics.checkNotNull(o1Var);
                    if (!(o1Var.I(o1Var.P()) instanceof o1)) {
                        break;
                    }
                    k1VarI = o1Var.I(o1Var.P());
                }
                o1Var2 = o1Var;
            }
            i++;
        }
    }

    public final f0 F0(f0 child) {
        Intrinsics.checkNotNullParameter(child, MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
        f0 f0VarRemove = this.childToParentEntries.remove(child);
        if (f0VarRemove == null) {
            return null;
        }
        a aVar = this.parentToChildCount.get(f0VarRemove);
        Integer numValueOf = aVar != null ? Integer.valueOf(aVar.a()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            n0.b bVar = this.navigatorState.get(this._navigatorProvider.e(f0VarRemove.getDestination().getNavigatorName()));
            if (bVar != null) {
                bVar.f(f0VarRemove);
            }
            this.parentToChildCount.remove(f0VarRemove);
        }
        return f0VarRemove;
    }

    public final <T> String G(T route) {
        Intrinsics.checkNotNullParameter(route, "route");
        k1 k1VarE = E(this, L(), t8.o.j(SerializersKt.serializer(Reflection.getOrCreateKotlinClass(route.getClass()))), true, null, 8, null);
        if (k1VarE == null) {
            throw new IllegalArgumentException(("Destination with route " + Reflection.getOrCreateKotlinClass(route.getClass()).getSimpleName() + " cannot be found in navigation graph " + this._graph).toString());
        }
        Map<String, androidx.view.b0> mapJ = k1VarE.j();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapJ.size()));
        Iterator<T> it = mapJ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((androidx.view.b0) entry.getValue()).a());
        }
        return t8.o.r(route, linkedHashMap);
    }

    public final void G0() {
        a aVar;
        StateFlow<Set<f0>> stateFlowD;
        Set set;
        List<f0> mutableList = CollectionsKt.toMutableList(this.backQueue);
        if (mutableList.isEmpty()) {
            return;
        }
        List listMutableListOf = CollectionsKt.mutableListOf(new k1[]{((f0) CollectionsKt.last(mutableList)).getDestination()});
        ArrayList arrayList = new ArrayList();
        if (CollectionsKt.last(listMutableListOf) instanceof androidx.view.n) {
            Iterator it = CollectionsKt.reversed(mutableList).iterator();
            while (it.hasNext()) {
                k1 destination = ((f0) it.next()).getDestination();
                arrayList.add(destination);
                if (!(destination instanceof androidx.view.n) && !(destination instanceof o1)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (f0 f0Var : CollectionsKt.reversed(mutableList)) {
            androidx.lifecycle.u.b bVarH = f0Var.h();
            k1 destination2 = f0Var.getDestination();
            k1 k1Var = (k1) CollectionsKt.firstOrNull(listMutableListOf);
            if (k1Var != null && k1Var.o() == destination2.o()) {
                androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.RESUMED;
                if (bVarH != bVar) {
                    n0.b bVar2 = this.navigatorState.get(get_navigatorProvider().e(f0Var.getDestination().getNavigatorName()));
                    if (Intrinsics.areEqual((bVar2 == null || (stateFlowD = bVar2.d()) == null || (set = (Set) stateFlowD.getValue()) == null) ? null : Boolean.valueOf(set.contains(f0Var)), Boolean.TRUE) || ((aVar = this.parentToChildCount.get(f0Var)) != null && aVar.b() == 0)) {
                        map.put(f0Var, androidx.lifecycle.u.b.STARTED);
                    } else {
                        map.put(f0Var, bVar);
                    }
                }
                k1 k1Var2 = (k1) CollectionsKt.firstOrNull(arrayList);
                if (k1Var2 != null && k1Var2.o() == destination2.o()) {
                    CollectionsKt.removeFirst(arrayList);
                }
                CollectionsKt.removeFirst(listMutableListOf);
                o1 parent = destination2.getParent();
                if (parent != null) {
                    listMutableListOf.add(parent);
                }
            } else if (arrayList.isEmpty() || destination2.o() != ((k1) CollectionsKt.first(arrayList)).o()) {
                f0Var.p(androidx.lifecycle.u.b.CREATED);
            } else {
                k1 k1Var3 = (k1) CollectionsKt.removeFirst(arrayList);
                if (bVarH == androidx.lifecycle.u.b.RESUMED) {
                    f0Var.p(androidx.lifecycle.u.b.STARTED);
                } else {
                    androidx.lifecycle.u.b bVar3 = androidx.lifecycle.u.b.STARTED;
                    if (bVarH != bVar3) {
                        map.put(f0Var, bVar3);
                    }
                }
                o1 parent2 = k1Var3.getParent();
                if (parent2 != null && !arrayList.contains(parent2)) {
                    arrayList.add(parent2);
                }
            }
        }
        for (f0 f0Var2 : mutableList) {
            androidx.lifecycle.u.b bVar4 = (androidx.lifecycle.u.b) map.get(f0Var2);
            if (bVar4 != null) {
                f0Var2.p(bVar4);
            } else {
                f0Var2.q();
            }
        }
    }

    public final ArrayDeque<f0> H() {
        return this.backQueue;
    }

    public final f0 I(int destinationId) {
        Object objPrevious;
        ArrayDeque<f0> arrayDeque = this.backQueue;
        ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((f0) objPrevious).getDestination().o() != destinationId);
        f0 f0Var = (f0) objPrevious;
        if (f0Var != null) {
            return f0Var;
        }
        throw new IllegalArgumentException(("No destination with ID " + destinationId + " is on the NavController's back stack. The current destination is " + K()).toString());
    }

    public final f0 J() {
        return (f0) this.backQueue.lastOrNull();
    }

    public final k1 K() {
        f0 f0VarJ = J();
        if (f0VarJ != null) {
            return f0VarJ.getDestination();
        }
        return null;
    }

    public final o1 L() {
        o1 o1Var = this._graph;
        if (o1Var == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        Intrinsics.checkNotNull(o1Var, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return o1Var;
    }

    public final androidx.lifecycle.u.b M() {
        return this.lifecycleOwner == null ? androidx.lifecycle.u.b.CREATED : this.hostLifecycleState;
    }

    public final h N() {
        return this.navController.getNavContext();
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final n2 get_navigatorProvider() {
        return this._navigatorProvider;
    }

    public final o1 P() {
        k1 destination;
        f0 f0Var = (f0) this.backQueue.lastOrNull();
        if (f0Var == null || (destination = f0Var.getDestination()) == null) {
            destination = this._graph;
            Intrinsics.checkNotNull(destination);
        }
        o1 o1Var = destination instanceof o1 ? (o1) destination : null;
        if (o1Var != null) {
            return o1Var;
        }
        o1 parent = destination.getParent();
        Intrinsics.checkNotNull(parent);
        return parent;
    }

    public final StateFlow<List<f0>> Q() {
        return this.visibleEntries;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final o1 get_graph() {
        return this._graph;
    }

    public final n2 S() {
        return this._navigatorProvider;
    }

    public final void X(f0 child, f0 parent) {
        Intrinsics.checkNotNullParameter(child, MapBundleKey.OfflineMapKey.OFFLINE_CHILD);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.childToParentEntries.put(child, parent);
        if (this.parentToChildCount.get(parent) == null) {
            this.parentToChildCount.put(parent, new a(0));
        }
        a aVar = this.parentToChildCount.get(parent);
        Intrinsics.checkNotNull(aVar);
        aVar.c();
    }

    public final void Y(n0.b state, f0 entry, Function0<Unit> superCallback) {
        s0 s0Var;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(superCallback, "superCallback");
        boolean zAreEqual = Intrinsics.areEqual(this.entrySavedState.get(entry), Boolean.TRUE);
        superCallback.invoke();
        this.entrySavedState.remove(entry);
        if (this.backQueue.contains(entry)) {
            if (state.getIsNavigating()) {
                return;
            }
            G0();
            this._currentBackStack.h(CollectionsKt.toMutableList(this.backQueue));
            this._visibleEntries.h(t0());
            return;
        }
        F0(entry);
        if (entry.getLifecycle().b().isAtLeast(androidx.lifecycle.u.b.CREATED)) {
            entry.p(androidx.lifecycle.u.b.DESTROYED);
        }
        ArrayDeque<f0> arrayDeque = this.backQueue;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((f0) it.next()).getId(), entry.getId())) {
                }
            }
            if (!zAreEqual && (s0Var = this.viewModel) != null) {
                s0Var.E(entry.getId());
            }
        } else if (!zAreEqual) {
            s0Var.E(entry.getId());
        }
        G0();
        this._visibleEntries.h(t0());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x009f  */
    public final void a0(final k1 node, Bundle args, y1 navOptions, m2.a navigatorExtras) {
        boolean z;
        boolean z2;
        boolean zN0;
        Intrinsics.checkNotNullParameter(node, "node");
        Iterator<T> it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            ((n0.b) it.next()).n(true);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (navOptions == null) {
            z = false;
        } else {
            if (navOptions.getPopUpToRoute() != null) {
                String popUpToRoute = navOptions.getPopUpToRoute();
                Intrinsics.checkNotNull(popUpToRoute);
                zN0 = p0(popUpToRoute, navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
            } else if (navOptions.g() != null) {
                KClass<?> kClassG = navOptions.g();
                Intrinsics.checkNotNull(kClassG);
                zN0 = n0(t8.o.j(SerializersKt.serializer(kClassG)), navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
            } else if (navOptions.getPopUpToRouteObject() != null) {
                Object popUpToRouteObject = navOptions.getPopUpToRouteObject();
                Intrinsics.checkNotNull(popUpToRouteObject);
                zN0 = o0(popUpToRouteObject, navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
            } else if (navOptions.getPopUpToId() != -1) {
                zN0 = n0(navOptions.getPopUpToId(), navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
            } else {
                z = false;
            }
            z = zN0;
        }
        final Bundle bundleF = node.f(args);
        if (navOptions != null && navOptions.getRestoreState() && this.backStackMap.containsKey(Integer.valueOf(node.o()))) {
            booleanRef.element = y0(node.o(), bundleF, navOptions, navigatorExtras);
            z2 = false;
        } else {
            z2 = navOptions != null && navOptions.getSingleTop() && U(node, args);
            if (!z2) {
                d0(this._navigatorProvider.e(node.getNavigatorName()), CollectionsKt.listOf(f0.Companion.b(f0.INSTANCE, N(), node, bundleF, M(), this.viewModel, null, null, 96, null)), navOptions, navigatorExtras, new Function1() { // from class: s8.i
                    public final Object invoke(Object obj) {
                        return u.Z(booleanRef, this, node, bundleF, (f0) obj);
                    }
                });
            }
        }
        this.updateOnBackPressedCallbackEnabledCallback.invoke();
        Iterator<T> it2 = this.navigatorState.values().iterator();
        while (it2.hasNext()) {
            ((n0.b) it2.next()).n(false);
        }
        if (z || booleanRef.element || z2) {
            s();
        } else {
            G0();
        }
    }

    public final <T> void b0(T route, y1 navOptions, m2.a navigatorExtras) {
        Intrinsics.checkNotNullParameter(route, "route");
        c0(G(route), navOptions, navigatorExtras);
    }

    public final void c0(String route, y1 navOptions, m2.a navigatorExtras) {
        Pair[] pairArr;
        Intrinsics.checkNotNullParameter(route, "route");
        if (this._graph == null) {
            throw new IllegalArgumentException(("Cannot navigate to " + route + ". Navigation graph has not been set for NavController " + this + '.').toString());
        }
        o1 o1VarP = P();
        k1.b bVarU = o1VarP.U(route, true, true, o1VarP);
        if (bVarU == null) {
            throw new IllegalArgumentException("Navigation destination that matches route " + route + " cannot be found in the navigation graph " + this._graph);
        }
        k1 destination = bVarU.getDestination();
        Bundle bundleF = destination.f(bVarU.getMatchingArgs());
        if (bundleF == null) {
            Map mapEmptyMap = MapsKt.emptyMap();
            if (mapEmptyMap.isEmpty()) {
                pairArr = new Pair[0];
            } else {
                ArrayList arrayList = new ArrayList(mapEmptyMap.size());
                for (Map.Entry entry : mapEmptyMap.entrySet()) {
                    arrayList.add(TuplesKt.to((String) entry.getKey(), entry.getValue()));
                }
                pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
            }
            bundleF = p4.e.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            g9.k.a(bundleF);
        }
        k1 destination2 = bVarU.getDestination();
        this.navController.l0(i1.a.INSTANCE.a(e2.a(k1.INSTANCE.c(destination.t()))).a(), bundleF);
        a0(destination2, bundleF, navOptions, navigatorExtras);
    }

    public final void d0(m2<? extends k1> navigator, List<f0> entries, y1 navOptions, m2.a navigatorExtras, Function1<? super f0, Unit> handler) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.addToBackStackHandler = handler;
        navigator.navigate(entries, navOptions, navigatorExtras);
        this.addToBackStackHandler = null;
    }

    public final void e0(Bundle startDestinationArgs) {
        Bundle bundle = this.navigatorStateToRestore;
        if (bundle != null) {
            Bundle bundleA = g9.c.a(bundle);
            if (g9.c.b(bundleA, "android-support-nav:controller:navigatorState:names")) {
                for (String str : g9.c.v(bundleA, "android-support-nav:controller:navigatorState:names")) {
                    m2 m2VarE = this._navigatorProvider.e(str);
                    if (g9.c.b(bundleA, str)) {
                        m2VarE.onRestoreState(g9.c.q(bundleA, str));
                    }
                }
            }
        }
        Bundle[] bundleArr = this.backStackToRestore;
        if (bundleArr != null) {
            for (Bundle bundle2 : bundleArr) {
                g0 g0Var = new g0(bundle2);
                k1 k1VarC = C(this, g0Var.b(), null, 2, null);
                if (k1VarC == null) {
                    throw new IllegalStateException("Restoring the Navigation back stack failed: destination " + k1.INSTANCE.d(N(), g0Var.b()) + " cannot be found from the current destination " + K());
                }
                f0 f0VarD = g0Var.d(N(), k1VarC, M(), this.viewModel);
                m2<? extends k1> m2VarE2 = this._navigatorProvider.e(k1VarC.getNavigatorName());
                Map<m2<? extends k1>, n0.b> map = this.navigatorState;
                n0.b bVarL = map.get(m2VarE2);
                if (bVarL == null) {
                    bVarL = this.navController.l(m2VarE2);
                    map.put(m2VarE2, bVarL);
                }
                this.backQueue.add(f0VarD);
                bVarL.q(f0VarD);
                o1 parent = f0VarD.getDestination().getParent();
                if (parent != null) {
                    X(f0VarD, I(parent.o()));
                }
            }
            this.updateOnBackPressedCallbackEnabledCallback.invoke();
            this.backStackToRestore = null;
        }
        Collection<m2<? extends k1>> collectionValues = this._navigatorProvider.f().values();
        ArrayList<m2<? extends k1>> arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((m2) obj).getIsAttached()) {
                arrayList.add(obj);
            }
        }
        for (m2<? extends k1> m2Var : arrayList) {
            Map<m2<? extends k1>, n0.b> map2 = this.navigatorState;
            n0.b bVarL2 = map2.get(m2Var);
            if (bVarL2 == null) {
                bVarL2 = this.navController.l(m2Var);
                map2.put(m2Var, bVarL2);
            }
            m2Var.onAttach(bVarL2);
        }
        if (this._graph == null || !this.backQueue.isEmpty()) {
            s();
        } else {
            if (this.navController.j()) {
                return;
            }
            o1 o1Var = this._graph;
            Intrinsics.checkNotNull(o1Var);
            a0(o1Var, startDestinationArgs, null, null);
        }
    }

    public final void g0(n0.b state, f0 popUpTo, boolean saveState, final Function0<Unit> superCallback) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Intrinsics.checkNotNullParameter(superCallback, "superCallback");
        m2 m2VarE = this._navigatorProvider.e(popUpTo.getDestination().getNavigatorName());
        this.entrySavedState.put(popUpTo, Boolean.valueOf(saveState));
        if (!Intrinsics.areEqual(m2VarE, state.r())) {
            n0.b bVar = this.navigatorState.get(m2VarE);
            Intrinsics.checkNotNull(bVar);
            bVar.i(popUpTo, saveState);
        } else {
            Function1<? super f0, Unit> function1 = this.popFromBackStackHandler;
            if (function1 == null) {
                l0(popUpTo, new Function0() { // from class: s8.s
                    public final Object invoke() {
                        return u.f0(superCallback);
                    }
                });
            } else {
                function1.invoke(popUpTo);
                superCallback.invoke();
            }
        }
    }

    public final boolean h0() {
        if (this.backQueue.isEmpty()) {
            return false;
        }
        k1 k1VarK = K();
        Intrinsics.checkNotNull(k1VarK);
        return i0(k1VarK.o(), true);
    }

    public final boolean i0(int destinationId, boolean inclusive) {
        return j0(destinationId, inclusive, false);
    }

    public final boolean j0(int destinationId, boolean inclusive, boolean saveState) {
        return n0(destinationId, inclusive, saveState) && s();
    }

    public final boolean k0(String route, boolean inclusive, boolean saveState) {
        Intrinsics.checkNotNullParameter(route, "route");
        return p0(route, inclusive, saveState) && s();
    }

    public final void l0(f0 popUpTo, Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        int iIndexOf = this.backQueue.indexOf(popUpTo);
        if (iIndexOf < 0) {
            b.INSTANCE.a("NavController", "Ignoring pop of " + popUpTo + " as it was not found on the current back stack");
            return;
        }
        int i = iIndexOf + 1;
        if (i != this.backQueue.size()) {
            n0(((f0) this.backQueue.get(i)).getDestination().o(), true, false);
        }
        s0(this, popUpTo, false, null, 6, null);
        onComplete.invoke();
        this.updateOnBackPressedCallbackEnabledCallback.invoke();
        s();
    }

    public final void m0(m2<? extends k1> navigator, f0 popUpTo, boolean saveState, Function1<? super f0, Unit> handler) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.popFromBackStackHandler = handler;
        navigator.popBackStack(popUpTo, saveState);
        this.popFromBackStackHandler = null;
    }

    public final boolean n0(int destinationId, boolean inclusive, boolean saveState) {
        k1 destination;
        if (this.backQueue.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.reversed(this.backQueue).iterator();
        do {
            if (!it.hasNext()) {
                destination = null;
                break;
            }
            destination = ((f0) it.next()).getDestination();
            m2 m2VarE = this._navigatorProvider.e(destination.getNavigatorName());
            if (inclusive || destination.o() != destinationId) {
                arrayList.add(m2VarE);
            }
        } while (destination.o() != destinationId);
        if (destination != null) {
            return y(arrayList, destination, inclusive, saveState);
        }
        String strD = k1.INSTANCE.d(N(), destinationId);
        b.INSTANCE.a("NavController", "Ignoring popBackStack to destination " + strD + " as it was not found on the current back stack");
        return false;
    }

    public final void o(n0.c listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDestinationChangedListeners.add(listener);
        if (this.backQueue.isEmpty()) {
            return;
        }
        f0 f0Var = (f0) this.backQueue.last();
        listener.onDestinationChanged(this.navController, f0Var.getDestination(), f0Var.b());
    }

    public final <T> boolean o0(T route, boolean inclusive, boolean saveState) {
        Intrinsics.checkNotNullParameter(route, "route");
        return p0(G(route), inclusive, saveState);
    }

    public final boolean p0(String route, boolean inclusive, boolean saveState) {
        Object objPrevious;
        boolean zU;
        Intrinsics.checkNotNullParameter(route, "route");
        if (this.backQueue.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayDeque<f0> arrayDeque = this.backQueue;
        ListIterator listIterator = arrayDeque.listIterator(arrayDeque.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            f0 f0Var = (f0) objPrevious;
            zU = f0Var.getDestination().u(route, f0Var.b());
            if (inclusive || !zU) {
                arrayList.add(this._navigatorProvider.e(f0Var.getDestination().getNavigatorName()));
            }
        } while (!zU);
        f0 f0Var2 = (f0) objPrevious;
        k1 destination = f0Var2 != null ? f0Var2.getDestination() : null;
        if (destination != null) {
            return y(arrayList, destination, inclusive, saveState);
        }
        b.INSTANCE.a("NavController", "Ignoring popBackStack to route " + route + " as it was not found on the current back stack");
        return false;
    }

    public final boolean q(int destinationId) {
        Iterator<T> it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            ((n0.b) it.next()).n(true);
        }
        boolean zY0 = y0(destinationId, null, b2.a(new Function1() { // from class: s8.m
            public final Object invoke(Object obj) {
                return u.p((a2) obj);
            }
        }), null);
        Iterator<T> it2 = this.navigatorState.values().iterator();
        while (it2.hasNext()) {
            ((n0.b) it2.next()).n(false);
        }
        return zY0 && n0(destinationId, true, false);
    }

    public final f0 r(k1 destination, Bundle arguments) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        return f0.Companion.b(f0.INSTANCE, N(), destination, arguments, M(), this.viewModel, null, null, 96, null);
    }

    public final void r0(f0 popUpTo, boolean saveState, ArrayDeque<g0> savedState) {
        s0 s0Var;
        StateFlow<Set<f0>> stateFlowD;
        Set set;
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        f0 f0Var = (f0) this.backQueue.last();
        if (!Intrinsics.areEqual(f0Var, popUpTo)) {
            throw new IllegalStateException(("Attempted to pop " + popUpTo.getDestination() + ", which is not the top of the back stack (" + f0Var.getDestination() + ')').toString());
        }
        CollectionsKt.removeLast(this.backQueue);
        n0.b bVar = this.navigatorState.get(get_navigatorProvider().e(f0Var.getDestination().getNavigatorName()));
        boolean z = true;
        if ((bVar == null || (stateFlowD = bVar.d()) == null || (set = (Set) stateFlowD.getValue()) == null || !set.contains(f0Var)) && !this.parentToChildCount.containsKey(f0Var)) {
            z = false;
        }
        androidx.lifecycle.u.b bVarB = f0Var.getLifecycle().b();
        androidx.lifecycle.u.b bVar2 = androidx.lifecycle.u.b.CREATED;
        if (bVarB.isAtLeast(bVar2)) {
            if (saveState) {
                f0Var.p(bVar2);
                savedState.addFirst(new g0(f0Var));
            }
            if (z) {
                f0Var.p(bVar2);
            } else {
                f0Var.p(androidx.lifecycle.u.b.DESTROYED);
                F0(f0Var);
            }
        }
        if (saveState || z || (s0Var = this.viewModel) == null) {
            return;
        }
        s0Var.E(f0Var.getId());
    }

    public final boolean s() {
        while (!this.backQueue.isEmpty() && (((f0) this.backQueue.last()).getDestination() instanceof o1)) {
            s0(this, (f0) this.backQueue.last(), false, null, 6, null);
        }
        f0 f0Var = (f0) this.backQueue.lastOrNull();
        if (f0Var != null) {
            this.backStackEntriesToDispatch.add(f0Var);
        }
        this.dispatchReentrantCount++;
        G0();
        int i = this.dispatchReentrantCount - 1;
        this.dispatchReentrantCount = i;
        if (i == 0) {
            List<f0> mutableList = CollectionsKt.toMutableList(this.backStackEntriesToDispatch);
            this.backStackEntriesToDispatch.clear();
            for (f0 f0Var2 : mutableList) {
                Iterator it = CollectionsKt.toList(this.onDestinationChangedListeners).iterator();
                while (it.hasNext()) {
                    ((n0.c) it.next()).onDestinationChanged(this.navController, f0Var2.getDestination(), f0Var2.b());
                }
                this._currentBackStackEntryFlow.h(f0Var2);
            }
            this._currentBackStack.h(CollectionsKt.toMutableList(this.backQueue));
            this._visibleEntries.h(t0());
        }
        return f0Var != null;
    }

    public final List<f0> t0() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            Iterable iterable = (Iterable) ((n0.b) it.next()).d().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                f0 f0Var = (f0) obj;
                if (!arrayList.contains(f0Var) && !f0Var.h().isAtLeast(androidx.lifecycle.u.b.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        ArrayDeque<f0> arrayDeque = this.backQueue;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayDeque) {
            f0 f0Var2 = (f0) obj2;
            if (!arrayList.contains(f0Var2) && f0Var2.h().isAtLeast(androidx.lifecycle.u.b.STARTED)) {
                arrayList3.add(obj2);
            }
        }
        CollectionsKt.addAll(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((f0) obj3).getDestination() instanceof o1)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final void u0(f0 entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!this.backQueue.contains(entry)) {
            throw new IllegalStateException("Cannot transition entry that is not in the back stack");
        }
        entry.p(androidx.lifecycle.u.b.STARTED);
    }

    public final void v0(n0.b state, f0 backStackEntry) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        m2 m2VarE = this._navigatorProvider.e(backStackEntry.getDestination().getNavigatorName());
        if (!Intrinsics.areEqual(m2VarE, state.r())) {
            n0.b bVar = this.navigatorState.get(m2VarE);
            if (bVar != null) {
                bVar.l(backStackEntry);
                return;
            }
            throw new IllegalStateException(("NavigatorBackStack for " + backStackEntry.getDestination().getNavigatorName() + " should already be created").toString());
        }
        Function1<? super f0, Unit> function1 = this.addToBackStackHandler;
        if (function1 != null) {
            function1.invoke(backStackEntry);
            state.q(backStackEntry);
            return;
        }
        b.INSTANCE.a("NavController", "Ignoring add of destination " + backStackEntry.getDestination() + " outside of the call to navigate(). ");
    }

    public final void w0(n0.c listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onDestinationChangedListeners.remove(listener);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final void x0(Bundle navState) throws KotlinNothingValueException {
        if (navState == null) {
            return;
        }
        Bundle bundleA = g9.c.a(navState);
        this.navigatorStateToRestore = g9.c.b(bundleA, "android-support-nav:controller:navigatorState") ? g9.c.q(bundleA, "android-support-nav:controller:navigatorState") : null;
        int i = 0;
        this.backStackToRestore = g9.c.b(bundleA, "android-support-nav:controller:backStack") ? (Bundle[]) g9.c.r(bundleA, "android-support-nav:controller:backStack").toArray(new Bundle[0]) : null;
        this.backStackStates.clear();
        if (g9.c.b(bundleA, "android-support-nav:controller:backStackDestIds") && g9.c.b(bundleA, "android-support-nav:controller:backStackIds")) {
            int[] iArrM = g9.c.m(bundleA, "android-support-nav:controller:backStackDestIds");
            List<String> listV = g9.c.v(bundleA, "android-support-nav:controller:backStackIds");
            int length = iArrM.length;
            int i2 = 0;
            while (i < length) {
                int i3 = i2 + 1;
                this.backStackMap.put(Integer.valueOf(iArrM[i]), !Intrinsics.areEqual(listV.get(i2), "") ? listV.get(i2) : null);
                i++;
                i2 = i3;
            }
        }
        if (g9.c.b(bundleA, "android-support-nav:controller:backStackStates")) {
            for (String str : g9.c.v(bundleA, "android-support-nav:controller:backStackStates")) {
                if (g9.c.b(bundleA, "android-support-nav:controller:backStackStates:" + str)) {
                    List<Bundle> listR = g9.c.r(bundleA, "android-support-nav:controller:backStackStates:" + str);
                    Map<String, ArrayDeque<g0>> map = this.backStackStates;
                    ArrayDeque<g0> arrayDeque = new ArrayDeque<>(listR.size());
                    Iterator<Bundle> it = listR.iterator();
                    while (it.hasNext()) {
                        arrayDeque.add(new g0(it.next()));
                    }
                    map.put(str, arrayDeque);
                }
            }
        }
    }

    public final boolean y(List<? extends m2<?>> popOperations, k1 foundDestination, boolean inclusive, boolean saveState) {
        final u uVar;
        final boolean z;
        Intrinsics.checkNotNullParameter(popOperations, "popOperations");
        Intrinsics.checkNotNullParameter(foundDestination, "foundDestination");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final ArrayDeque<g0> arrayDeque = new ArrayDeque<>();
        Iterator<? extends m2<?>> it = popOperations.iterator();
        while (true) {
            if (!it.hasNext()) {
                uVar = this;
                z = saveState;
                break;
            }
            m2<? extends k1> m2Var = (m2) it.next();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            uVar = this;
            z = saveState;
            uVar.m0(m2Var, (f0) this.backQueue.last(), z, new Function1() { // from class: s8.n
                public final Object invoke(Object obj) {
                    return u.t(booleanRef2, booleanRef, uVar, z, arrayDeque, (f0) obj);
                }
            });
            if (!booleanRef2.element) {
                break;
            }
            this = uVar;
            saveState = z;
        }
        if (z) {
            if (!inclusive) {
                for (k1 k1Var : SequencesKt.takeWhile(SequencesKt.generateSequence(foundDestination, new Function1() { // from class: s8.o
                    public final Object invoke(Object obj) {
                        return u.u((k1) obj);
                    }
                }), new Function1() { // from class: s8.p
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(u.v(this.a, (k1) obj));
                    }
                })) {
                    Map<Integer, String> map = uVar.backStackMap;
                    Integer numValueOf = Integer.valueOf(k1Var.o());
                    g0 g0Var = (g0) arrayDeque.firstOrNull();
                    map.put(numValueOf, g0Var != null ? g0Var.c() : null);
                }
            }
            if (!arrayDeque.isEmpty()) {
                g0 g0Var2 = (g0) arrayDeque.first();
                Iterator it2 = SequencesKt.takeWhile(SequencesKt.generateSequence(C(uVar, g0Var2.b(), null, 2, null), new Function1() { // from class: s8.q
                    public final Object invoke(Object obj) {
                        return u.w((k1) obj);
                    }
                }), new Function1() { // from class: s8.r
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(u.x(this.a, (k1) obj));
                    }
                }).iterator();
                while (it2.hasNext()) {
                    uVar.backStackMap.put(Integer.valueOf(((k1) it2.next()).o()), g0Var2.c());
                }
                if (uVar.backStackMap.values().contains(g0Var2.c())) {
                    uVar.backStackStates.put(g0Var2.c(), arrayDeque);
                }
            }
        }
        uVar.updateOnBackPressedCallbackEnabledCallback.invoke();
        return booleanRef.element;
    }
}
