package ab;

import gb.SourceFetchResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import rb.Options;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001'BÃ\u0001\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u00120\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u0012(\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u00124\u0010\r\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00020\u000b0\u0002\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00020\u000b0\u0002¢\u0006\u0004\b\u0010\u0010\u0011B\t\b\u0016¢\u0006\u0004\b\u0010\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00052\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*RA\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R9\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*RD\u0010\r\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00020\u000b0\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010(R(\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00020\u000b0\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(R=\u00103\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u0010*R!\u00104\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u00102\u001a\u0004\b0\u0010*¨\u00065"}, d2 = {"Lab/h;", "", "", "Ljb/d;", "interceptors", "Lkotlin/Pair;", "Llb/c;", "Lkotlin/reflect/KClass;", "mappers", "Lkb/c;", "keyers", "Lkotlin/Function0;", "Lgb/j$a;", "lazyFetcherFactories", "Leb/i$a;", "lazyDecoderFactories", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "()V", "data", "Lrb/q;", "options", "j", "(Ljava/lang/Object;Lrb/q;)Ljava/lang/Object;", "Lab/s;", "imageLoader", "", "startIndex", "Lgb/j;", "m", "(Ljava/lang/Object;Lrb/q;Lab/s;I)Lkotlin/Pair;", "Lgb/o;", "result", "Leb/i;", "l", "(Lgb/o;Lrb/q;Lab/s;I)Lkotlin/Pair;", "Lab/h$a;", "k", "()Lab/h$a;", "a", "Ljava/util/List;", "g", "()Ljava/util/List;", "b", "i", "c", "h", "d", "e", "f", "Lkotlin/Lazy;", "fetcherFactories", "decoderFactories", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComponentRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentRegistry.kt\ncoil3/ComponentRegistry\n+ 2 collections.kt\ncoil3/util/CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n43#2,2:199\n46#2:202\n43#2,4:203\n69#2,5:207\n69#2,5:212\n1#3:201\n*S KotlinDebug\n*F\n+ 1 ComponentRegistry.kt\ncoil3/ComponentRegistry\n*L\n48#1:199,2\n48#1:202\n63#1:203,4\n33#1:207,5\n37#1:212,5\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List<jb.d> interceptors;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List<Pair<lb.c<? extends Object, ? extends Object>, KClass<? extends Object>>> mappers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List<Pair<kb.c<? extends Object>, KClass<? extends Object>>> keyers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List<? extends Function0<? extends List<? extends Pair<? extends gb.j.a<? extends Object>, ? extends KClass<? extends Object>>>>> lazyFetcherFactories;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private List<? extends Function0<? extends List<? extends eb.i.a>>> lazyDecoderFactories;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy fetcherFactories;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy decoderFactories;

    public /* synthetic */ h(List list, List list2, List list3, List list4, List list5, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, list5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(h hVar) {
        List<? extends Function0<? extends List<? extends eb.i.a>>> list = hVar.lazyDecoderFactories;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            CollectionsKt.addAll(arrayList, (List) list.get(i).invoke());
        }
        hVar.lazyDecoderFactories = CollectionsKt.emptyList();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d(h hVar) {
        List<? extends Function0<? extends List<? extends Pair<? extends gb.j.a<? extends Object>, ? extends KClass<? extends Object>>>>> list = hVar.lazyFetcherFactories;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            CollectionsKt.addAll(arrayList, (List) list.get(i).invoke());
        }
        hVar.lazyFetcherFactories = CollectionsKt.emptyList();
        return arrayList;
    }

    public final List<eb.i.a> e() {
        return (List) this.decoderFactories.getValue();
    }

    public final List<Pair<gb.j.a<? extends Object>, KClass<? extends Object>>> f() {
        return (List) this.fetcherFactories.getValue();
    }

    public final List<jb.d> g() {
        return this.interceptors;
    }

    public final List<Pair<kb.c<? extends Object>, KClass<? extends Object>>> h() {
        return this.keyers;
    }

    public final List<Pair<lb.c<? extends Object, ? extends Object>, KClass<? extends Object>>> i() {
        return this.mappers;
    }

    public final Object j(Object data, Options options) {
        List<Pair<lb.c<? extends Object, ? extends Object>, KClass<? extends Object>>> list = this.mappers;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Pair<lb.c<? extends Object, ? extends Object>, KClass<? extends Object>> pair = list.get(i);
            lb.c cVar = (lb.c) pair.component1();
            if (((KClass) pair.component2()).isInstance(data)) {
                Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type coil3.map.Mapper<kotlin.Any, *>");
                Object objA = cVar.a(data, options);
                if (objA != null) {
                    data = objA;
                }
            }
        }
        return data;
    }

    public final a k() {
        return new a(this);
    }

    @JvmOverloads
    public final Pair<okio.i, Integer> l(SourceFetchResult result, Options options, s imageLoader, int startIndex) {
        int size = e().size();
        while (startIndex < size) {
            okio.i iVarA = e().get(startIndex).a(result, options, imageLoader);
            if (iVarA != null) {
                return TuplesKt.to(iVarA, Integer.valueOf(startIndex));
            }
            startIndex++;
        }
        return null;
    }

    @JvmOverloads
    public final Pair<gb.j, Integer> m(Object data, Options options, s imageLoader, int startIndex) {
        int size = f().size();
        while (startIndex < size) {
            Pair<gb.j.a<? extends Object>, KClass<? extends Object>> pair = f().get(startIndex);
            gb.j.a aVar = (gb.j.a) pair.component1();
            if (((KClass) pair.component2()).isInstance(data)) {
                Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type coil3.fetch.Fetcher.Factory<kotlin.Any>");
                gb.j jVarA = aVar.a(data, options, imageLoader);
                if (jVarA != null) {
                    return TuplesKt.to(jVarA, Integer.valueOf(startIndex));
                }
            }
            startIndex++;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private h(List<? extends jb.d> list, List<? extends Pair<? extends lb.c<? extends Object, ? extends Object>, ? extends KClass<? extends Object>>> list2, List<? extends Pair<? extends kb.c<? extends Object>, ? extends KClass<? extends Object>>> list3, List<? extends Function0<? extends List<? extends Pair<? extends gb.j.a<? extends Object>, ? extends KClass<? extends Object>>>>> list4, List<? extends Function0<? extends List<? extends eb.i.a>>> list5) {
        this.interceptors = list;
        this.mappers = list2;
        this.keyers = list3;
        this.lazyFetcherFactories = list4;
        this.lazyDecoderFactories = list5;
        this.fetcherFactories = LazyKt.lazy(new Function0() { // from class: ab.b
            public final Object invoke() {
                return h.d(this.a);
            }
        });
        this.decoderFactories = LazyKt.lazy(new Function0() { // from class: ab.c
            public final Object invoke() {
                return h.c(this.a);
            }
        });
    }

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0010\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0010\u0010\r\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0014\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0018\u001a\u00020\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0018\u0010\u0019J=\u0010\u001d\u001a\u00020\u00002.\u0010\u0017\u001a*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u00002\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001b0\u001a¢\u0006\u0004\b\"\u0010\u001eJ\r\u0010#\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R@\u0010-\u001a(\u0012$\u0012\"\u0012\u0010\u0012\u000e\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0002\b\u00030\f\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)R<\u00100\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010)RH\u00103\u001a0\u0012,\u0012*\u0012&\u0012$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e0\u001c0\u001b0\u001a0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u0010)R,\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001b0\u001a0%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010'\u001a\u0004\b5\u0010)¨\u00067"}, d2 = {"Lab/h$a;", "", "<init>", "()V", "Lab/h;", "registry", "(Lab/h;)V", "Ljb/d;", "interceptor", "i", "(Ljb/d;)Lab/h$a;", "T", "Llb/c;", "mapper", "Lkotlin/reflect/KClass;", "type", "k", "(Llb/c;Lkotlin/reflect/KClass;)Lab/h$a;", "Lkb/c;", "keyer", "j", "(Lkb/c;Lkotlin/reflect/KClass;)Lab/h$a;", "Lgb/j$a;", "factory", "h", "(Lgb/j$a;Lkotlin/reflect/KClass;)Lab/h$a;", "Lkotlin/Function0;", "", "Lkotlin/Pair;", "o", "(Lkotlin/jvm/functions/Function0;)Lab/h$a;", "Leb/i$a;", "g", "(Leb/i$a;)Lab/h$a;", "n", "p", "()Lab/h;", "", "a", "Ljava/util/List;", "getInterceptors$coil_core_release", "()Ljava/util/List;", "interceptors", "b", "getMappers$coil_core_release", "mappers", "c", "getKeyers$coil_core_release", "keyers", "d", "r", "lazyFetcherFactories", "e", "q", "lazyDecoderFactories", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComponentRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentRegistry.kt\ncoil3/ComponentRegistry$Builder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,198:1\n1634#2,3:199\n1634#2,3:202\n*S KotlinDebug\n*F\n+ 1 ComponentRegistry.kt\ncoil3/ComponentRegistry$Builder\n*L\n139#1:199,3\n140#1:202,3\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final List<jb.d> interceptors;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final List<Pair<lb.c<? extends Object, ?>, KClass<? extends Object>>> mappers;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final List<Pair<kb.c<? extends Object>, KClass<? extends Object>>> keyers;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final List<Function0<List<Pair<gb.j.a<? extends Object>, KClass<? extends Object>>>>> lazyFetcherFactories;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final List<Function0<List<eb.i.a>>> lazyDecoderFactories;

        public a() {
            this.interceptors = new ArrayList();
            this.mappers = new ArrayList();
            this.keyers = new ArrayList();
            this.lazyFetcherFactories = new ArrayList();
            this.lazyDecoderFactories = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List e(Pair pair) {
            return CollectionsKt.listOf(pair);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List f(eb.i.a aVar) {
            return CollectionsKt.listOf(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List l(eb.i.a aVar) {
            return CollectionsKt.listOf(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List m(gb.j.a aVar, KClass kClass) {
            return CollectionsKt.listOf(TuplesKt.to(aVar, kClass));
        }

        public final a g(final eb.i.a factory) {
            this.lazyDecoderFactories.add(new Function0() { // from class: ab.g
                public final Object invoke() {
                    return h.a.l(factory);
                }
            });
            return this;
        }

        public final <T> a h(final gb.j.a<T> factory, final KClass<T> type) {
            this.lazyFetcherFactories.add(new Function0() { // from class: ab.f
                public final Object invoke() {
                    return h.a.m(factory, type);
                }
            });
            return this;
        }

        public final a i(jb.d interceptor) {
            this.interceptors.add(interceptor);
            return this;
        }

        public final <T> a j(kb.c<T> keyer, KClass<T> type) {
            this.keyers.add(TuplesKt.to(keyer, type));
            return this;
        }

        public final <T> a k(lb.c<T, ?> mapper, KClass<T> type) {
            this.mappers.add(TuplesKt.to(mapper, type));
            return this;
        }

        public final a n(Function0<? extends List<? extends eb.i.a>> factory) {
            this.lazyDecoderFactories.add(factory);
            return this;
        }

        public final a o(Function0<? extends List<? extends Pair<? extends gb.j.a<? extends Object>, ? extends KClass<? extends Object>>>> factory) {
            this.lazyFetcherFactories.add(factory);
            return this;
        }

        public final h p() {
            return new h(p002wb.c.c(this.interceptors), p002wb.c.c(this.mappers), p002wb.c.c(this.keyers), p002wb.c.c(this.lazyFetcherFactories), p002wb.c.c(this.lazyDecoderFactories), null);
        }

        public final List<Function0<List<eb.i.a>>> q() {
            return this.lazyDecoderFactories;
        }

        public final List<Function0<List<Pair<gb.j.a<? extends Object>, KClass<? extends Object>>>>> r() {
            return this.lazyFetcherFactories;
        }

        public a(h hVar) {
            this.interceptors = CollectionsKt.toMutableList(hVar.g());
            this.mappers = CollectionsKt.toMutableList(hVar.i());
            this.keyers = CollectionsKt.toMutableList(hVar.h());
            List<Pair<gb.j.a<? extends Object>, KClass<? extends Object>>> listF = hVar.f();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listF.iterator();
            while (it.hasNext()) {
                final Pair pair = (Pair) it.next();
                arrayList.add(new Function0() { // from class: ab.d
                    public final Object invoke() {
                        return h.a.e(pair);
                    }
                });
            }
            this.lazyFetcherFactories = arrayList;
            List<eb.i.a> listE = hVar.e();
            ArrayList arrayList2 = new ArrayList();
            for (final eb.i.a aVar : listE) {
                arrayList2.add(new Function0() { // from class: ab.e
                    public final Object invoke() {
                        return h.a.f(aVar);
                    }
                });
            }
            this.lazyDecoderFactories = arrayList2;
        }
    }

    public h() {
        this(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
    }
}
