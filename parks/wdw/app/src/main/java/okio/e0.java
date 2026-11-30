package okio;

import androidx.activity.l0;
import apptentive.com.android.feedback.Apptentive;
import hb.h;
import hb.h0;
import hb.n;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import nb.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000lb.f;
import p000lb.i;
import qb.d;
import qb.e;
import rb.c;
import yb.ErrorResult;
import yb.ImageRequest;
import yb.Options;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u0002*\u00060\u0005j\u0002`\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\u0012\u001a\u0004\u0018\u00010\u0010*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u0019\u001a\u00020\u0014*\u00020\u00142\u001c\u0010\u0018\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0017\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001d\u001a\u00020\u0014*\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b,\u0010-\"(\u00104\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010/0.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0018\u00108\u001a\u00020\u0010*\u0002058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b6\u00107\"\u0018\u0010<\u001a\u00020 *\u0002098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;\"\u0018\u0010@\u001a\u00020=*\u0002098@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?\" \u0010G\u001a\u0004\u0018\u00010B*\u00020A8@X\u0080\u0004¢\u0006\f\u0012\u0004\bE\u0010F\u001a\u0004\bC\u0010D¨\u0006H"}, d2 = {"Ljava/io/Closeable;", "Lokio/Closeable;", "", "h", "(Ljava/io/Closeable;)V", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "i", "(Ljava/lang/AutoCloseable;)V", "Lhb/h;", "", "data", "Lyb/p;", "options", "Ldc/r;", "logger", "", "tag", "q", "(Lhb/h;Ljava/lang/Object;Lyb/p;Ldc/r;Ljava/lang/String;)Ljava/lang/String;", "Lhb/h$a;", "Lkotlin/Pair;", "Lnb/j$a;", "Lkotlin/reflect/KClass;", "pair", "d", "(Lhb/h$a;Lkotlin/Pair;)Lhb/h$a;", "Llb/i$a;", "factory", "e", "(Lhb/h$a;Llb/i$a;)Lhb/h$a;", "", "", "o", "(I)Z", "Lhb/h0;", "uri", "n", "(Lhb/h0;)Z", "Lyb/f;", "request", "", "throwable", "Lyb/e;", "c", "(Lyb/f;Ljava/lang/Throwable;)Lyb/e;", "Lkotlin/Function1;", "Lhb/n;", "a", "Lkotlin/jvm/functions/Function1;", "k", "()Lkotlin/jvm/functions/Function1;", "EMPTY_IMAGE_FACTORY", "Llb/f;", "l", "(Llb/f;)Ljava/lang/String;", "emoji", "Lqb/d$a;", "p", "(Lqb/d$a;)Z", "isPlaceholderCached", "Lhb/j;", "m", "(Lqb/d$a;)Lhb/j;", "eventListener", "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/l0;", "j", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/l0;", "getDispatcher$annotations", "(Lkotlin/coroutines/CoroutineContext;)V", "dispatcher", "coil-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\ncoil3/util/UtilsKt\n+ 2 collections.kt\ncoil3/util/CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 logging.kt\ncoil3/util/LoggingKt\n*L\n1#1,133:1\n43#2,2:134\n46#2:137\n1#3:136\n68#4,4:138\n*S KotlinDebug\n*F\n+ 1 utils.kt\ncoil3/util/UtilsKt\n*L\n60#1:134,2\n60#1:137\n67#1:138,4\n*E\n"})
public final class e0 {

    @NotNull
    private static final Function1<ImageRequest, n> a = a.a;

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    static final class a implements Function1 {
        public static final a a = new a();

        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(ImageRequest imageRequest) {
            return null;
        }
    }

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.MEMORY_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.DISK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[f.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    @NotNull
    public static final ErrorResult c(@NotNull ImageRequest imageRequest, @NotNull Throwable th) {
        n nVarA;
        if (!(th instanceof yb.n) || (nVarA = imageRequest.b()) == null) {
            nVarA = imageRequest.a();
        }
        return new ErrorResult(nVarA, imageRequest, th);
    }

    @NotNull
    public static final h.a d(@NotNull h.a aVar, @Nullable final Pair<? extends j.a<?>, ? extends KClass<?>> pair) {
        if (pair != null) {
            aVar.r().add(0, new Function0() { // from class: dc.c0
                public final Object invoke() {
                    return e0.f(pair);
                }
            });
        }
        return aVar;
    }

    @NotNull
    public static final h.a e(@NotNull h.a aVar, @Nullable final i.a aVar2) {
        if (aVar2 != null) {
            aVar.q().add(0, new Function0() { // from class: dc.d0
                public final Object invoke() {
                    return e0.g(aVar2);
                }
            });
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(Pair pair) {
        return CollectionsKt.listOf(pair);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(i.a aVar) {
        return CollectionsKt.listOf(aVar);
    }

    public static final void h(@NotNull Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static final void i(@NotNull AutoCloseable autoCloseable) {
        try {
            l0.a(autoCloseable);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    @Nullable
    public static final kotlinx.coroutines.l0 j(@NotNull CoroutineContext coroutineContext) {
        return coroutineContext.get(kotlinx.coroutines.l0.Key);
    }

    @NotNull
    public static final Function1<ImageRequest, n> k() {
        return a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final String l(@NotNull f fVar) throws NoWhenBranchMatchedException {
        int i = b.a[fVar.ordinal()];
        if (i == 1 || i == 2) {
            return "🧠";
        }
        if (i == 3) {
            return "💾";
        }
        if (i == 4) {
            return "☁️";
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final hb.j m(@NotNull d.a aVar) {
        return aVar instanceof e ? ((e) aVar).getEventListener() : hb.j.b;
    }

    public static final boolean n(@NotNull h0 h0Var) {
        return ((h0Var.getScheme() != null && !Intrinsics.areEqual(h0Var.getScheme(), "file")) || h0Var.getPath() == null || f0.h(h0Var)) ? false : true;
    }

    public static final boolean o(int i) {
        return i == Integer.MIN_VALUE || i == Integer.MAX_VALUE;
    }

    public static final boolean p(@NotNull d.a aVar) {
        return (aVar instanceof e) && ((e) aVar).getIsPlaceholderCached();
    }

    @Nullable
    public static final String q(@NotNull h hVar, @NotNull Object obj, @NotNull Options options, @Nullable r rVar, @NotNull String str) {
        List<Pair<c<? extends Object>, KClass<? extends Object>>> listH = hVar.h();
        int size = listH.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            Pair<c<? extends Object>, KClass<? extends Object>> pair = listH.get(i);
            c cVar = (c) pair.component1();
            if (((KClass) pair.component2()).isInstance(obj)) {
                Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type coil3.key.Keyer<kotlin.Any>");
                String strA = cVar.a(obj, options);
                if (strA != null) {
                    return strA;
                }
                z = true;
            }
        }
        if (!z && rVar != null) {
            r.a aVar = r.a.Warn;
            if (rVar.a().compareTo(aVar) <= 0) {
                rVar.b(str, aVar, "No keyer is registered for data with type '" + Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName() + "'. Register Keyer<" + Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName() + "> in the component registry to cache the output image in the memory cache.", null);
            }
        }
        return null;
    }
}
