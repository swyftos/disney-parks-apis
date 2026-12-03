package p032kotlin.collections;

import Ka.l;
import Pa.f;
import Ta.j;
import Ta.m;
import Ua.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1330c;
import p032kotlin.jvm.internal.C1346t;
import p079za.q;
import p079za.w;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.collections.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: _Arrays.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a*\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\f\u001a\u00020\u0003*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001c\u0010\u0010\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0014\u001a\u00020\u0003*\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u000f*\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001a\u001a)\u0010\u001c\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u000f*\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010 \u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b \u0010!\u001a\u0019\u0010\"\u001a\u00020\u000f*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010$\u001a\u00020\u000f*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000b¢\u0006\u0004\b$\u0010%\u001a\u0019\u0010&\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000f¢\u0006\u0004\b&\u0010'\u001a\u0019\u0010(\u001a\u00020\u000f*\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u0013¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010*\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b*\u0010\u0017\u001a\u0019\u0010+\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u000f¢\u0006\u0004\b+\u0010'\u001a\u001f\u0010,\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b,\u0010\u0017\u001a\u0011\u0010/\u001a\u00020.*\u00020-¢\u0006\u0004\b/\u00100\u001a!\u00101\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b1\u0010\u0017\u001a-\u00104\u001a\b\u0012\u0004\u0012\u00028\u000003\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u00102\u001a\u00020\u000f¢\u0006\u0004\b4\u00105\u001a+\u00107\u001a\b\u0012\u0004\u0012\u00028\u000003\"\b\b\u0000\u0010\u0000*\u000206*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b7\u00108\u001a?\u0010:\u001a\u00028\u0000\"\u0010\b\u0000\u0010:*\n\u0012\u0006\b\u0000\u0012\u00028\u000109\"\b\b\u0001\u0010\u0000*\u000206*\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00010\u00012\u0006\u0010;\u001a\u00028\u0000¢\u0006\u0004\b:\u0010<\u001a-\u0010=\u001a\b\u0012\u0004\u0012\u00028\u000003\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u00102\u001a\u00020\u000f¢\u0006\u0004\b=\u00105\u001aC\u0010A\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010@\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000>j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`?¢\u0006\u0004\bA\u0010B\u001aA\u0010C\u001a\b\u0012\u0004\u0012\u00028\u000003\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010@\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000>j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`?¢\u0006\u0004\bC\u0010D\u001a9\u0010E\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010:*\n\u0012\u0006\b\u0000\u0012\u00028\u000009*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010;\u001a\u00028\u0001¢\u0006\u0004\bE\u0010<\u001a%\u0010F\u001a\b\u0012\u0004\u0012\u00028\u000003\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bF\u00108\u001a\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000703*\u00020\u0006¢\u0006\u0004\bG\u0010H\u001a\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000b03*\u00020\n¢\u0006\u0004\bI\u0010J\u001a\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000f03*\u00020\u000e¢\u0006\u0004\bK\u0010L\u001a\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001303*\u00020\u0012¢\u0006\u0004\bM\u0010N\u001a\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020P03*\u00020O¢\u0006\u0004\bQ\u0010R\u001a\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020T03*\u00020S¢\u0006\u0004\bU\u0010V\u001a\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020\u000303*\u00020W¢\u0006\u0004\bX\u0010Y\u001a\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020.03*\u00020-¢\u0006\u0004\bZ\u0010[\u001a%\u0010]\u001a\b\u0012\u0004\u0012\u00028\u00000\\\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b]\u00108\u001a\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00070\\*\u00020\u0006¢\u0006\u0004\b^\u0010H\u001a\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020\u000b0\\*\u00020\n¢\u0006\u0004\b_\u0010J\u001a\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020\u000f0\\*\u00020\u000e¢\u0006\u0004\b`\u0010L\u001a\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00130\\*\u00020\u0012¢\u0006\u0004\ba\u0010N\u001a\u0017\u0010b\u001a\b\u0012\u0004\u0012\u00020P0\\*\u00020O¢\u0006\u0004\bb\u0010R\u001a\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020T0\\*\u00020S¢\u0006\u0004\bc\u0010V\u001a\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00030\\*\u00020W¢\u0006\u0004\bd\u0010Y\u001a\u0017\u0010e\u001a\b\u0012\u0004\u0012\u00020.0\\*\u00020-¢\u0006\u0004\be\u0010[\u001a%\u0010g\u001a\b\u0012\u0004\u0012\u00028\u00000f\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bg\u0010h\u001a+\u0010k\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000j0i\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bk\u0010l\u001aJ\u0010p\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010o03\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010m*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u000e\u0010n\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00010\u0001H\u0086\u0004¢\u0006\u0004\bp\u0010q\u001aH\u0010r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010o03\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010m*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\f\u0010n\u001a\b\u0012\u0004\u0012\u00028\u00010iH\u0086\u0004¢\u0006\u0004\br\u0010s\u001a\u0080\u0001\u0010\u007f\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\f\b\u0001\u00104*\u00060tj\u0002`u*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u0006\u0010v\u001a\u00028\u00012\b\b\u0002\u0010x\u001a\u00020w2\b\b\u0002\u0010y\u001a\u00020w2\b\b\u0002\u0010z\u001a\u00020w2\b\b\u0002\u0010{\u001a\u00020\u000f2\b\b\u0002\u0010|\u001a\u00020w2\u0016\b\u0002\u0010~\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020w\u0018\u00010}¢\u0006\u0005\b\u007f\u0010\u0080\u0001\u001at\u0010\u0081\u0001\u001a\u00028\u0000\"\f\b\u0000\u00104*\u00060tj\u0002`u*\u00020\u00062\u0006\u0010v\u001a\u00028\u00002\b\b\u0002\u0010x\u001a\u00020w2\b\b\u0002\u0010y\u001a\u00020w2\b\b\u0002\u0010z\u001a\u00020w2\b\b\u0002\u0010{\u001a\u00020\u000f2\b\b\u0002\u0010|\u001a\u00020w2\u0016\b\u0002\u0010~\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020w\u0018\u00010}¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001\u001ak\u0010\u0000\u001a\u00030\u0083\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\b\b\u0002\u0010x\u001a\u00020w2\b\b\u0002\u0010y\u001a\u00020w2\b\b\u0002\u0010z\u001a\u00020w2\b\b\u0002\u0010{\u001a\u00020\u000f2\b\b\u0002\u0010|\u001a\u00020w2\u0016\b\u0002\u0010~\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020w\u0018\u00010}¢\u0006\u0005\b\u0000\u0010\u0084\u0001\u001a_\u0010\u0085\u0001\u001a\u00030\u0083\u0001*\u00020\u00062\b\b\u0002\u0010x\u001a\u00020w2\b\b\u0002\u0010y\u001a\u00020w2\b\b\u0002\u0010z\u001a\u00020w2\b\b\u0002\u0010{\u001a\u00020\u000f2\b\b\u0002\u0010|\u001a\u00020w2\u0016\b\u0002\u0010~\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020w\u0018\u00010}¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a'\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000i\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0005\b\u0087\u0001\u0010l\u001a)\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0088\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001\"&\u0010\u008d\u0001\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00018F¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0018\u0010\u008d\u0001\u001a\u00020\u000f*\u00020\u00128F¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001¨\u0006\u0090\u0001"}, d2 = {"T", "", "element", "", "y", "([Ljava/lang/Object;Ljava/lang/Object;)Z", "", "", "v", "([BB)Z", "", "", "z", "([SS)Z", "", "", "w", "([II)Z", "", "", "x", "([JJ)Z", "D", "([Ljava/lang/Object;)Ljava/lang/Object;", "F", "E", "([I)Ljava/lang/Integer;", "index", "J", "([Ljava/lang/Object;I)Ljava/lang/Object;", "I", "([II)Ljava/lang/Integer;", "N", "([Ljava/lang/Object;Ljava/lang/Object;)I", "K", "([BB)I", "O", "([SS)I", "L", "([II)I", "M", "([JJ)I", "W", "X", "Z", "", "", "Y", "([C)C", "a0", "n", "", "A", "([Ljava/lang/Object;I)Ljava/util/List;", "", "B", "([Ljava/lang/Object;)Ljava/util/List;", "", "C", "destination", "([Ljava/lang/Object;Ljava/util/Collection;)Ljava/util/Collection;", "d0", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "b0", "([Ljava/lang/Object;Ljava/util/Comparator;)[Ljava/lang/Object;", "c0", "([Ljava/lang/Object;Ljava/util/Comparator;)Ljava/util/List;", "e0", "l0", "f0", "([B)Ljava/util/List;", "m0", "([S)Ljava/util/List;", "j0", "([I)Ljava/util/List;", "k0", "([J)Ljava/util/List;", "", "", "i0", "([F)Ljava/util/List;", "", "", "h0", "([D)Ljava/util/List;", "", "n0", "([Z)Ljava/util/List;", "g0", "([C)Ljava/util/List;", "", "u0", "o0", "v0", "s0", "t0", "r0", "q0", "w0", "p0", "", "x0", "([Ljava/lang/Object;)Ljava/util/Set;", "", "Lkotlin/collections/H;", "y0", "([Ljava/lang/Object;)Ljava/lang/Iterable;", "R", "other", "Lza/q;", "B0", "([Ljava/lang/Object;[Ljava/lang/Object;)Ljava/util/List;", "A0", "([Ljava/lang/Object;Ljava/lang/Iterable;)Ljava/util/List;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "Lkotlin/Function1;", "transform", "Q", "([Ljava/lang/Object;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;LKa/l;)Ljava/lang/Appendable;", "P", "([BLjava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;LKa/l;)Ljava/lang/Appendable;", "", "([Ljava/lang/Object;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;LKa/l;)Ljava/lang/String;", "S", "([BLjava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;LKa/l;)Ljava/lang/String;", "t", "LTa/j;", "u", "([Ljava/lang/Object;)LTa/j;", "H", "([Ljava/lang/Object;)I", "lastIndex", "G", "([J)I", "kotlin-stdlib"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 49, xs = "kotlin/collections/ArraysKt")
public class C1319o extends C1317m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: kotlin.collections.o$a */
    /* JADX INFO: compiled from: Iterables.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"kotlin/collections/o$a", "", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements Iterable<T>, La.a {
        final /* synthetic */ Object[] a;

        public a(Object[] objArr) {
            this.a = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C1330c.a(this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: kotlin.collections.o$b */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"kotlin/collections/o$b", "LTa/j;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements j<T> {
        final /* synthetic */ Object[] a;

        public b(Object[] objArr) {
            this.a = objArr;
        }

        @Override // Ta.j
        public Iterator<T> iterator() {
            return C1330c.a(this.a);
        }
    }

    public static <T> List<T> A(T[] tArr, int i) {
        C1346t.f(tArr, "<this>");
        if (i >= 0) {
            return d0(tArr, f.c(tArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static <T, R> List<q<T, R>> A0(T[] tArr, Iterable<? extends R> other) {
        C1346t.f(tArr, "<this>");
        C1346t.f(other, "other");
        int length = tArr.length;
        ArrayList arrayList = new ArrayList(Math.min(C1323t.v(other, 10), length));
        int i = 0;
        for (R r : other) {
            if (i >= length) {
                break;
            }
            arrayList.add(w.a(tArr[i], r));
            i++;
        }
        return arrayList;
    }

    public static <T> List<T> B(T[] tArr) {
        C1346t.f(tArr, "<this>");
        return (List) C(tArr, new ArrayList());
    }

    public static <T, R> List<q<T, R>> B0(T[] tArr, R[] other) {
        C1346t.f(tArr, "<this>");
        C1346t.f(other, "other");
        int iMin = Math.min(tArr.length, other.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(w.a(tArr[i], other[i]));
        }
        return arrayList;
    }

    public static final <C extends Collection<? super T>, T> C C(T[] tArr, C destination) {
        C1346t.f(tArr, "<this>");
        C1346t.f(destination, "destination");
        for (T t : tArr) {
            if (t != null) {
                destination.add(t);
            }
        }
        return destination;
    }

    public static <T> T D(T[] tArr) {
        C1346t.f(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static Integer E(int[] iArr) {
        C1346t.f(iArr, "<this>");
        if (iArr.length == 0) {
            return null;
        }
        return Integer.valueOf(iArr[0]);
    }

    public static <T> T F(T[] tArr) {
        C1346t.f(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    public static int G(long[] jArr) {
        C1346t.f(jArr, "<this>");
        return jArr.length - 1;
    }

    public static <T> int H(T[] tArr) {
        C1346t.f(tArr, "<this>");
        return tArr.length - 1;
    }

    public static Integer I(int[] iArr, int i) {
        C1346t.f(iArr, "<this>");
        if (i < 0 || i >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i]);
    }

    public static <T> T J(T[] tArr, int i) {
        C1346t.f(tArr, "<this>");
        if (i < 0 || i >= tArr.length) {
            return null;
        }
        return tArr[i];
    }

    public static final int K(byte[] bArr, byte b2) {
        C1346t.f(bArr, "<this>");
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (b2 == bArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final int L(int[] iArr, int i) {
        C1346t.f(iArr, "<this>");
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i == iArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final int M(long[] jArr, long j) {
        C1346t.f(jArr, "<this>");
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            if (j == jArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static <T> int N(T[] tArr, T t) {
        C1346t.f(tArr, "<this>");
        int i = 0;
        if (t == null) {
            int length = tArr.length;
            while (i < length) {
                if (tArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i < length2) {
            if (C1346t.a(t, tArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final int O(short[] sArr, short s) {
        C1346t.f(sArr, "<this>");
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            if (s == sArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final <A extends Appendable> A P(byte[] bArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i, CharSequence truncated, l<? super Byte, ? extends CharSequence> lVar) throws IOException {
        C1346t.f(bArr, "<this>");
        C1346t.f(buffer, "buffer");
        C1346t.f(separator, "separator");
        C1346t.f(prefix, "prefix");
        C1346t.f(postfix, "postfix");
        C1346t.f(truncated, "truncated");
        buffer.append(prefix);
        int i2 = 0;
        for (byte b2 : bArr) {
            i2++;
            if (i2 > 1) {
                buffer.append(separator);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            if (lVar != null) {
                buffer.append(lVar.invoke(Byte.valueOf(b2)));
            } else {
                buffer.append(String.valueOf((int) b2));
            }
        }
        if (i >= 0 && i2 > i) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final <T, A extends Appendable> A Q(T[] tArr, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i, CharSequence truncated, l<? super T, ? extends CharSequence> lVar) throws IOException {
        C1346t.f(tArr, "<this>");
        C1346t.f(buffer, "buffer");
        C1346t.f(separator, "separator");
        C1346t.f(prefix, "prefix");
        C1346t.f(postfix, "postfix");
        C1346t.f(truncated, "truncated");
        buffer.append(prefix);
        int i2 = 0;
        for (T t : tArr) {
            i2++;
            if (i2 > 1) {
                buffer.append(separator);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            s.a(buffer, t, lVar);
        }
        if (i >= 0 && i2 > i) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final String S(byte[] bArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i, CharSequence truncated, l<? super Byte, ? extends CharSequence> lVar) {
        C1346t.f(bArr, "<this>");
        C1346t.f(separator, "separator");
        C1346t.f(prefix, "prefix");
        C1346t.f(postfix, "postfix");
        C1346t.f(truncated, "truncated");
        return ((StringBuilder) P(bArr, new StringBuilder(), separator, prefix, postfix, i, truncated, lVar)).toString();
    }

    public static final <T> String T(T[] tArr, CharSequence separator, CharSequence prefix, CharSequence postfix, int i, CharSequence truncated, l<? super T, ? extends CharSequence> lVar) {
        C1346t.f(tArr, "<this>");
        C1346t.f(separator, "separator");
        C1346t.f(prefix, "prefix");
        C1346t.f(postfix, "postfix");
        C1346t.f(truncated, "truncated");
        return ((StringBuilder) Q(tArr, new StringBuilder(), separator, prefix, postfix, i, truncated, lVar)).toString();
    }

    public static /* synthetic */ String U(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, l lVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        l lVar2 = lVar;
        return S(bArr, charSequence, charSequence2, charSequence3, i, charSequence5, lVar2);
    }

    public static /* synthetic */ String V(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, l lVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        l lVar2 = lVar;
        return T(objArr, charSequence, charSequence2, charSequence3, i, charSequence5, lVar2);
    }

    public static <T> T W(T[] tArr) {
        C1346t.f(tArr, "<this>");
        if (tArr.length != 0) {
            return tArr[H(tArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final int X(int[] iArr, int i) {
        C1346t.f(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i2 = length - 1;
                if (i == iArr[length]) {
                    return length;
                }
                if (i2 >= 0) {
                    length = i2;
                }
            }
        }
        return -1;
    }

    public static char Y(char[] cArr) {
        C1346t.f(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static <T> T Z(T[] tArr) {
        C1346t.f(tArr, "<this>");
        int length = tArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return tArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static <T> T a0(T[] tArr) {
        C1346t.f(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static final <T> T[] b0(T[] tArr, Comparator<? super T> comparator) {
        C1346t.f(tArr, "<this>");
        C1346t.f(comparator, "comparator");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        C1346t.e(tArr2, "copyOf(...)");
        C1317m.r(tArr2, comparator);
        return tArr2;
    }

    public static <T> List<T> c0(T[] tArr, Comparator<? super T> comparator) {
        C1346t.f(tArr, "<this>");
        C1346t.f(comparator, "comparator");
        return C1317m.d(b0(tArr, comparator));
    }

    public static final <T> List<T> d0(T[] tArr, int i) {
        C1346t.f(tArr, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return C1322s.k();
        }
        int length = tArr.length;
        if (i >= length) {
            return l0(tArr);
        }
        if (i == 1) {
            return r.e(tArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(tArr[i2]);
        }
        return arrayList;
    }

    public static final <T, C extends Collection<? super T>> C e0(T[] tArr, C destination) {
        C1346t.f(tArr, "<this>");
        C1346t.f(destination, "destination");
        for (T t : tArr) {
            destination.add(t);
        }
        return destination;
    }

    public static List<Byte> f0(byte[] bArr) {
        C1346t.f(bArr, "<this>");
        int length = bArr.length;
        if (length != 0) {
            return length != 1 ? o0(bArr) : r.e(Byte.valueOf(bArr[0]));
        }
        return C1322s.k();
    }

    public static List<Character> g0(char[] cArr) {
        C1346t.f(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            return length != 1 ? p0(cArr) : r.e(Character.valueOf(cArr[0]));
        }
        return C1322s.k();
    }

    public static List<Double> h0(double[] dArr) {
        C1346t.f(dArr, "<this>");
        int length = dArr.length;
        if (length != 0) {
            return length != 1 ? q0(dArr) : r.e(Double.valueOf(dArr[0]));
        }
        return C1322s.k();
    }

    public static List<Float> i0(float[] fArr) {
        C1346t.f(fArr, "<this>");
        int length = fArr.length;
        if (length != 0) {
            return length != 1 ? r0(fArr) : r.e(Float.valueOf(fArr[0]));
        }
        return C1322s.k();
    }

    public static List<Integer> j0(int[] iArr) {
        C1346t.f(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? s0(iArr) : r.e(Integer.valueOf(iArr[0]));
        }
        return C1322s.k();
    }

    public static List<Long> k0(long[] jArr) {
        C1346t.f(jArr, "<this>");
        int length = jArr.length;
        if (length != 0) {
            return length != 1 ? t0(jArr) : r.e(Long.valueOf(jArr[0]));
        }
        return C1322s.k();
    }

    public static <T> List<T> l0(T[] tArr) {
        C1346t.f(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? u0(tArr) : r.e(tArr[0]);
        }
        return C1322s.k();
    }

    public static List<Short> m0(short[] sArr) {
        C1346t.f(sArr, "<this>");
        int length = sArr.length;
        if (length != 0) {
            return length != 1 ? v0(sArr) : r.e(Short.valueOf(sArr[0]));
        }
        return C1322s.k();
    }

    public static List<Boolean> n0(boolean[] zArr) {
        C1346t.f(zArr, "<this>");
        int length = zArr.length;
        if (length != 0) {
            return length != 1 ? w0(zArr) : r.e(Boolean.valueOf(zArr[0]));
        }
        return C1322s.k();
    }

    public static final List<Byte> o0(byte[] bArr) {
        C1346t.f(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b2 : bArr) {
            arrayList.add(Byte.valueOf(b2));
        }
        return arrayList;
    }

    public static final List<Character> p0(char[] cArr) {
        C1346t.f(cArr, "<this>");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c : cArr) {
            arrayList.add(Character.valueOf(c));
        }
        return arrayList;
    }

    public static final List<Double> q0(double[] dArr) {
        C1346t.f(dArr, "<this>");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d : dArr) {
            arrayList.add(Double.valueOf(d));
        }
        return arrayList;
    }

    public static final List<Float> r0(float[] fArr) {
        C1346t.f(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
        }
        return arrayList;
    }

    public static List<Integer> s0(int[] iArr) {
        C1346t.f(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static <T> Iterable<T> t(T[] tArr) {
        C1346t.f(tArr, "<this>");
        return tArr.length == 0 ? C1322s.k() : new a(tArr);
    }

    public static final List<Long> t0(long[] jArr) {
        C1346t.f(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static <T> j<T> u(T[] tArr) {
        C1346t.f(tArr, "<this>");
        return tArr.length == 0 ? m.i() : new b(tArr);
    }

    public static <T> List<T> u0(T[] tArr) {
        C1346t.f(tArr, "<this>");
        return new ArrayList(C1322s.h(tArr));
    }

    public static boolean v(byte[] bArr, byte b2) {
        C1346t.f(bArr, "<this>");
        return K(bArr, b2) >= 0;
    }

    public static final List<Short> v0(short[] sArr) {
        C1346t.f(sArr, "<this>");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s : sArr) {
            arrayList.add(Short.valueOf(s));
        }
        return arrayList;
    }

    public static boolean w(int[] iArr, int i) {
        C1346t.f(iArr, "<this>");
        return L(iArr, i) >= 0;
    }

    public static final List<Boolean> w0(boolean[] zArr) {
        C1346t.f(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z : zArr) {
            arrayList.add(Boolean.valueOf(z));
        }
        return arrayList;
    }

    public static boolean x(long[] jArr, long j) {
        C1346t.f(jArr, "<this>");
        return M(jArr, j) >= 0;
    }

    public static <T> Set<T> x0(T[] tArr) {
        C1346t.f(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? (Set) e0(tArr, new LinkedHashSet(O.d(tArr.length))) : V.c(tArr[0]);
        }
        return W.d();
    }

    public static <T> boolean y(T[] tArr, T t) {
        C1346t.f(tArr, "<this>");
        return N(tArr, t) >= 0;
    }

    public static <T> Iterable<IndexedValue<T>> y0(final T[] tArr) {
        C1346t.f(tArr, "<this>");
        return new I(new Ka.a() { // from class: kotlin.collections.n
            @Override // Ka.a
            public final Object invoke() {
                return C1319o.z0(tArr);
            }
        });
    }

    public static boolean z(short[] sArr, short s) {
        C1346t.f(sArr, "<this>");
        return O(sArr, s) >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator z0(Object[] objArr) {
        return C1330c.a(objArr);
    }
}
