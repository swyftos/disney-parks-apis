package rb;

import ab.Extras;
import android.content.Context;
import apptentive.com.android.feedback.utils.StreamSearcher;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import p002wb.C0175l;
import p002wb.e0;
import sb.Size;

/* JADX INFO: renamed from: rb.f, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bD\u0018\u00002\u00020\u0001:\u0004HE76Bµ\u0002\b\u0002\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u001c\u0010\u0014\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b7\u00105J\u001d\u00109\u001a\u0002082\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0007¢\u0006\u0004\b9\u0010:J\u001a\u0010=\u001a\u00020<2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010CR\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b6\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u0005\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b7\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bE\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bH\u0010M\u001a\u0004\bN\u0010OR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010CR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010CR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R-\u0010\u0014\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bX\u0010]\u001a\u0004\b^\u0010_R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bS\u0010bR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0017\u0010\u0019\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bg\u0010d\u001a\u0004\bg\u0010fR\u0017\u0010\u001a\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b^\u0010d\u001a\u0004\bP\u0010fR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b[\u0010h\u001a\u0004\bi\u0010jR\u0017\u0010\u001d\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\be\u0010h\u001a\u0004\b`\u0010jR\u0017\u0010\u001e\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bN\u0010h\u001a\u0004\bk\u0010jR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bR\u0010l\u001a\u0004\bm\u0010nR%\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bU\u0010o\u001a\u0004\bp\u0010qR%\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bi\u0010o\u001a\u0004\br\u0010qR%\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bk\u0010o\u001a\u0004\bs\u0010qR\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\bm\u0010t\u001a\u0004\bu\u0010vR\u0017\u0010)\u001a\u00020(8\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0017\u0010+\u001a\u00020*8\u0006¢\u0006\f\n\u0004\by\u0010{\u001a\u0004\bw\u0010|R\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bu\u0010}\u001a\u0004\bc\u0010~R\u0018\u0010/\u001a\u00020.8\u0006¢\u0006\r\n\u0004\bK\u0010\u007f\u001a\u0005\bY\u0010\u0080\u0001R\u0019\u00101\u001a\u0002008\u0006¢\u0006\u000e\n\u0005\b9\u0010\u0081\u0001\u001a\u0005\bW\u0010\u0082\u0001¨\u0006\u0083\u0001"}, d2 = {"Lrb/f;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "data", "Ltb/a;", "target", "Lrb/f$d;", "listener", "", "memoryCacheKey", "", "memoryCacheKeyExtras", "diskCacheKey", "Lokio/k;", "fileSystem", "Lkotlin/Pair;", "Lgb/j$a;", "Lkotlin/reflect/KClass;", "fetcherFactory", "Leb/i$a;", "decoderFactory", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Lrb/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lmb/d$b;", "placeholderMemoryCacheKey", "Lkotlin/Function1;", "Lab/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lsb/j;", "sizeResolver", "Lsb/f;", "scale", "Lsb/c;", "precision", "Lab/l;", "extras", "Lrb/f$c;", "defined", "Lrb/f$b;", "defaults", "<init>", "(Landroid/content/Context;Ljava/lang/Object;Ltb/a;Lrb/f$d;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lokio/k;Lkotlin/Pair;Leb/i$a;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lrb/c;Lrb/c;Lrb/c;Lmb/d$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lsb/j;Lsb/f;Lsb/c;Lab/l;Lrb/f$c;Lrb/f$b;)V", "B", "()Lab/n;", "a", "b", "Lrb/f$a;", "z", "(Landroid/content/Context;)Lrb/f$a;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "Ltb/a;", "y", "()Ltb/a;", "Lrb/f$d;", "p", "()Lrb/f$d;", "e", "Ljava/lang/String;", "q", "f", "Ljava/util/Map;", "r", "()Ljava/util/Map;", "g", "i", "h", "Lokio/k;", "n", "()Lokio/k;", "Lkotlin/Pair;", "m", "()Lkotlin/Pair;", "j", "Leb/i$a;", "()Leb/i$a;", "k", "Lkotlin/coroutines/CoroutineContext;", "o", "()Lkotlin/coroutines/CoroutineContext;", "l", "Lrb/c;", "s", "()Lrb/c;", "t", "Lmb/d$b;", "u", "()Lmb/d$b;", "Lkotlin/jvm/functions/Function1;", "getPlaceholderFactory", "()Lkotlin/jvm/functions/Function1;", "getErrorFactory", "getFallbackFactory", "Lsb/j;", "x", "()Lsb/j;", "v", "Lsb/f;", "w", "()Lsb/f;", "Lsb/c;", "()Lsb/c;", "Lab/l;", "()Lab/l;", "Lrb/f$c;", "()Lrb/f$c;", "Lrb/f$b;", "()Lrb/f$b;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImageRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Object data;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final tb.a target;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final d listener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String memoryCacheKey;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final Map<String, String> memoryCacheKeyExtras;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final String diskCacheKey;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final okio.k fileSystem;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final Pair<gb.j.a<?>, KClass<?>> fetcherFactory;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final eb.i.a decoderFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final CoroutineContext interceptorCoroutineContext;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final CoroutineContext fetcherCoroutineContext;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final CoroutineContext decoderCoroutineContext;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final c memoryCachePolicy;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private final c diskCachePolicy;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private final c networkCachePolicy;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private final mb.d.Key placeholderMemoryCacheKey;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    private final Function1<ImageRequest, ab.n> placeholderFactory;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    private final Function1<ImageRequest, ab.n> errorFactory;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    private final Function1<ImageRequest, ab.n> fallbackFactory;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    private final sb.j sizeResolver;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    private final sb.f scale;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    private final sb.c precision;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    private final Extras extras;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    private final Defined defined;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    private final Defaults defaults;

    /* JADX INFO: renamed from: rb.f$c, reason: from toString */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\u0018\u00002\u00020\u0001B³\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b$\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\b(\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010/\u001a\u0004\b2\u00101R'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b0\u00103\u001a\u0004\b4\u00105R'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b,\u00105R'\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\b.\u00105R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b:\u0010<R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b8\u0010=\u001a\u0004\b6\u0010>¨\u0006?"}, d2 = {"Lrb/f$c;", "", "Lokio/k;", "fileSystem", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Lrb/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lkotlin/Function1;", "Lrb/f;", "Lab/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lsb/j;", "sizeResolver", "Lsb/f;", "scale", "Lsb/c;", "precision", "<init>", "(Lokio/k;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lrb/c;Lrb/c;Lrb/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lsb/j;Lsb/f;Lsb/c;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lokio/k;", "f", "()Lokio/k;", "b", "Lkotlin/coroutines/CoroutineContext;", "g", "()Lkotlin/coroutines/CoroutineContext;", "c", "e", "d", "Lrb/c;", "h", "()Lrb/c;", "i", "Lkotlin/jvm/functions/Function1;", "j", "()Lkotlin/jvm/functions/Function1;", "k", "Lsb/j;", "m", "()Lsb/j;", "l", "Lsb/f;", "()Lsb/f;", "Lsb/c;", "()Lsb/c;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Defined {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final okio.k fileSystem;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final CoroutineContext interceptorCoroutineContext;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final CoroutineContext fetcherCoroutineContext;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final CoroutineContext decoderCoroutineContext;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final c memoryCachePolicy;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final c diskCachePolicy;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        private final c networkCachePolicy;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        private final Function1<ImageRequest, ab.n> placeholderFactory;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        private final Function1<ImageRequest, ab.n> errorFactory;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        private final Function1<ImageRequest, ab.n> fallbackFactory;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        private final sb.j sizeResolver;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        private final sb.f scale;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        private final sb.c precision;

        /* JADX WARN: Multi-variable type inference failed */
        public Defined(okio.k kVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, c cVar, c cVar2, c cVar3, Function1<? super ImageRequest, ? extends ab.n> function1, Function1<? super ImageRequest, ? extends ab.n> function2, Function1<? super ImageRequest, ? extends ab.n> function3, sb.j jVar, sb.f fVar, sb.c cVar4) {
            this.fileSystem = kVar;
            this.interceptorCoroutineContext = coroutineContext;
            this.fetcherCoroutineContext = coroutineContext2;
            this.decoderCoroutineContext = coroutineContext3;
            this.memoryCachePolicy = cVar;
            this.diskCachePolicy = cVar2;
            this.networkCachePolicy = cVar3;
            this.placeholderFactory = function1;
            this.errorFactory = function2;
            this.fallbackFactory = function3;
            this.sizeResolver = jVar;
            this.scale = fVar;
            this.precision = cVar4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CoroutineContext getDecoderCoroutineContext() {
            return this.decoderCoroutineContext;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final c getDiskCachePolicy() {
            return this.diskCachePolicy;
        }

        public final Function1<ImageRequest, ab.n> c() {
            return this.errorFactory;
        }

        public final Function1<ImageRequest, ab.n> d() {
            return this.fallbackFactory;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final CoroutineContext getFetcherCoroutineContext() {
            return this.fetcherCoroutineContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Defined)) {
                return false;
            }
            Defined defined = (Defined) other;
            return Intrinsics.areEqual(this.fileSystem, defined.fileSystem) && Intrinsics.areEqual(this.interceptorCoroutineContext, defined.interceptorCoroutineContext) && Intrinsics.areEqual(this.fetcherCoroutineContext, defined.fetcherCoroutineContext) && Intrinsics.areEqual(this.decoderCoroutineContext, defined.decoderCoroutineContext) && this.memoryCachePolicy == defined.memoryCachePolicy && this.diskCachePolicy == defined.diskCachePolicy && this.networkCachePolicy == defined.networkCachePolicy && Intrinsics.areEqual(this.placeholderFactory, defined.placeholderFactory) && Intrinsics.areEqual(this.errorFactory, defined.errorFactory) && Intrinsics.areEqual(this.fallbackFactory, defined.fallbackFactory) && Intrinsics.areEqual(this.sizeResolver, defined.sizeResolver) && this.scale == defined.scale && this.precision == defined.precision;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final okio.k getFileSystem() {
            return this.fileSystem;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final CoroutineContext getInterceptorCoroutineContext() {
            return this.interceptorCoroutineContext;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final c getMemoryCachePolicy() {
            return this.memoryCachePolicy;
        }

        public int hashCode() {
            okio.k kVar = this.fileSystem;
            int iHashCode = (kVar == null ? 0 : kVar.hashCode()) * 31;
            CoroutineContext coroutineContext = this.interceptorCoroutineContext;
            int iHashCode2 = (iHashCode + (coroutineContext == null ? 0 : coroutineContext.hashCode())) * 31;
            CoroutineContext coroutineContext2 = this.fetcherCoroutineContext;
            int iHashCode3 = (iHashCode2 + (coroutineContext2 == null ? 0 : coroutineContext2.hashCode())) * 31;
            CoroutineContext coroutineContext3 = this.decoderCoroutineContext;
            int iHashCode4 = (iHashCode3 + (coroutineContext3 == null ? 0 : coroutineContext3.hashCode())) * 31;
            c cVar = this.memoryCachePolicy;
            int iHashCode5 = (iHashCode4 + (cVar == null ? 0 : cVar.hashCode())) * 31;
            c cVar2 = this.diskCachePolicy;
            int iHashCode6 = (iHashCode5 + (cVar2 == null ? 0 : cVar2.hashCode())) * 31;
            c cVar3 = this.networkCachePolicy;
            int iHashCode7 = (iHashCode6 + (cVar3 == null ? 0 : cVar3.hashCode())) * 31;
            Function1<ImageRequest, ab.n> function1 = this.placeholderFactory;
            int iHashCode8 = (iHashCode7 + (function1 == null ? 0 : function1.hashCode())) * 31;
            Function1<ImageRequest, ab.n> function2 = this.errorFactory;
            int iHashCode9 = (iHashCode8 + (function2 == null ? 0 : function2.hashCode())) * 31;
            Function1<ImageRequest, ab.n> function3 = this.fallbackFactory;
            int iHashCode10 = (iHashCode9 + (function3 == null ? 0 : function3.hashCode())) * 31;
            sb.j jVar = this.sizeResolver;
            int iHashCode11 = (iHashCode10 + (jVar == null ? 0 : jVar.hashCode())) * 31;
            sb.f fVar = this.scale;
            int iHashCode12 = (iHashCode11 + (fVar == null ? 0 : fVar.hashCode())) * 31;
            sb.c cVar4 = this.precision;
            return iHashCode12 + (cVar4 != null ? cVar4.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final c getNetworkCachePolicy() {
            return this.networkCachePolicy;
        }

        public final Function1<ImageRequest, ab.n> j() {
            return this.placeholderFactory;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final sb.c getPrecision() {
            return this.precision;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final sb.f getScale() {
            return this.scale;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final sb.j getSizeResolver() {
            return this.sizeResolver;
        }

        public String toString() {
            return "Defined(fileSystem=" + this.fileSystem + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ')';
        }
    }

    /* JADX INFO: renamed from: rb.f$d */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lrb/f$d;", "", "Lrb/f;", "request", "", "b", "(Lrb/f;)V", "c", "Lrb/e;", "result", "d", "(Lrb/f;Lrb/e;)V", "Lrb/u;", "a", "(Lrb/f;Lrb/u;)V", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface d {
        default void a(ImageRequest request, SuccessResult result) {
        }

        default void b(ImageRequest request) {
        }

        default void c(ImageRequest request) {
        }

        default void d(ImageRequest request, ErrorResult result) {
        }
    }

    public /* synthetic */ ImageRequest(Context context, Object obj, tb.a aVar, d dVar, String str, Map map, String str2, okio.k kVar, Pair pair, eb.i.a aVar2, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, c cVar, c cVar2, c cVar3, mb.d.Key bVar, Function1 function1, Function1 function2, Function1 function3, sb.j jVar, sb.f fVar, sb.c cVar4, Extras extras, Defined defined, Defaults defaults, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, aVar, dVar, str, map, str2, kVar, pair, aVar2, coroutineContext, coroutineContext2, coroutineContext3, cVar, cVar2, cVar3, bVar, function1, function2, function3, jVar, fVar, cVar4, extras, defined, defaults);
    }

    public static /* synthetic */ a A(ImageRequest imageRequest, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = imageRequest.context;
        }
        return imageRequest.z(context);
    }

    public final ab.n B() {
        ab.n nVar = (ab.n) this.placeholderFactory.invoke(this);
        return nVar == null ? (ab.n) this.defaults.m().invoke(this) : nVar;
    }

    public final ab.n a() {
        ab.n nVar = (ab.n) this.errorFactory.invoke(this);
        return nVar == null ? (ab.n) this.defaults.e().invoke(this) : nVar;
    }

    public final ab.n b() {
        ab.n nVar = (ab.n) this.fallbackFactory.invoke(this);
        return nVar == null ? (ab.n) this.defaults.g().invoke(this) : nVar;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final CoroutineContext getDecoderCoroutineContext() {
        return this.decoderCoroutineContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageRequest)) {
            return false;
        }
        ImageRequest imageRequest = (ImageRequest) other;
        return Intrinsics.areEqual(this.context, imageRequest.context) && Intrinsics.areEqual(this.data, imageRequest.data) && Intrinsics.areEqual(this.target, imageRequest.target) && Intrinsics.areEqual(this.listener, imageRequest.listener) && Intrinsics.areEqual(this.memoryCacheKey, imageRequest.memoryCacheKey) && Intrinsics.areEqual(this.memoryCacheKeyExtras, imageRequest.memoryCacheKeyExtras) && Intrinsics.areEqual(this.diskCacheKey, imageRequest.diskCacheKey) && Intrinsics.areEqual(this.fileSystem, imageRequest.fileSystem) && Intrinsics.areEqual(this.fetcherFactory, imageRequest.fetcherFactory) && Intrinsics.areEqual(this.decoderFactory, imageRequest.decoderFactory) && Intrinsics.areEqual(this.interceptorCoroutineContext, imageRequest.interceptorCoroutineContext) && Intrinsics.areEqual(this.fetcherCoroutineContext, imageRequest.fetcherCoroutineContext) && Intrinsics.areEqual(this.decoderCoroutineContext, imageRequest.decoderCoroutineContext) && this.memoryCachePolicy == imageRequest.memoryCachePolicy && this.diskCachePolicy == imageRequest.diskCachePolicy && this.networkCachePolicy == imageRequest.networkCachePolicy && Intrinsics.areEqual(this.placeholderMemoryCacheKey, imageRequest.placeholderMemoryCacheKey) && Intrinsics.areEqual(this.placeholderFactory, imageRequest.placeholderFactory) && Intrinsics.areEqual(this.errorFactory, imageRequest.errorFactory) && Intrinsics.areEqual(this.fallbackFactory, imageRequest.fallbackFactory) && Intrinsics.areEqual(this.sizeResolver, imageRequest.sizeResolver) && this.scale == imageRequest.scale && this.precision == imageRequest.precision && Intrinsics.areEqual(this.extras, imageRequest.extras) && Intrinsics.areEqual(this.defined, imageRequest.defined) && Intrinsics.areEqual(this.defaults, imageRequest.defaults);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final eb.i.a getDecoderFactory() {
        return this.decoderFactory;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Defaults getDefaults() {
        return this.defaults;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Defined getDefined() {
        return this.defined;
    }

    public int hashCode() {
        int iHashCode = ((this.context.hashCode() * 31) + this.data.hashCode()) * 31;
        tb.a aVar = this.target;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        d dVar = this.listener;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str = this.memoryCacheKey;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.memoryCacheKeyExtras.hashCode()) * 31;
        String str2 = this.diskCacheKey;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.fileSystem.hashCode()) * 31;
        Pair<gb.j.a<?>, KClass<?>> pair = this.fetcherFactory;
        int iHashCode6 = (iHashCode5 + (pair == null ? 0 : pair.hashCode())) * 31;
        eb.i.a aVar2 = this.decoderFactory;
        int iHashCode7 = (((((((((((((iHashCode6 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31) + this.interceptorCoroutineContext.hashCode()) * 31) + this.fetcherCoroutineContext.hashCode()) * 31) + this.decoderCoroutineContext.hashCode()) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode()) * 31;
        mb.d.Key bVar = this.placeholderMemoryCacheKey;
        return ((((((((((((((((((iHashCode7 + (bVar != null ? bVar.hashCode() : 0)) * 31) + this.placeholderFactory.hashCode()) * 31) + this.errorFactory.hashCode()) * 31) + this.fallbackFactory.hashCode()) * 31) + this.sizeResolver.hashCode()) * 31) + this.scale.hashCode()) * 31) + this.precision.hashCode()) * 31) + this.extras.hashCode()) * 31) + this.defined.hashCode()) * 31) + this.defaults.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getDiskCacheKey() {
        return this.diskCacheKey;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final c getDiskCachePolicy() {
        return this.diskCachePolicy;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Extras getExtras() {
        return this.extras;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final CoroutineContext getFetcherCoroutineContext() {
        return this.fetcherCoroutineContext;
    }

    public final Pair<gb.j.a<?>, KClass<?>> m() {
        return this.fetcherFactory;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final okio.k getFileSystem() {
        return this.fileSystem;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final CoroutineContext getInterceptorCoroutineContext() {
        return this.interceptorCoroutineContext;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final d getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getMemoryCacheKey() {
        return this.memoryCacheKey;
    }

    public final Map<String, String> r() {
        return this.memoryCacheKeyExtras;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final c getMemoryCachePolicy() {
        return this.memoryCachePolicy;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final c getNetworkCachePolicy() {
        return this.networkCachePolicy;
    }

    public String toString() {
        return "ImageRequest(context=" + this.context + ", data=" + this.data + ", target=" + this.target + ", listener=" + this.listener + ", memoryCacheKey=" + this.memoryCacheKey + ", memoryCacheKeyExtras=" + this.memoryCacheKeyExtras + ", diskCacheKey=" + this.diskCacheKey + ", fileSystem=" + this.fileSystem + ", fetcherFactory=" + this.fetcherFactory + ", decoderFactory=" + this.decoderFactory + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderMemoryCacheKey=" + this.placeholderMemoryCacheKey + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ", extras=" + this.extras + ", defined=" + this.defined + ", defaults=" + this.defaults + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final mb.d.Key getPlaceholderMemoryCacheKey() {
        return this.placeholderMemoryCacheKey;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final sb.c getPrecision() {
        return this.precision;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final sb.f getScale() {
        return this.scale;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final sb.j getSizeResolver() {
        return this.sizeResolver;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final tb.a getTarget() {
        return this.target;
    }

    @JvmOverloads
    public final a z(Context context) {
        return new a(this, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImageRequest(Context context, Object obj, tb.a aVar, d dVar, String str, Map<String, String> map, String str2, okio.k kVar, Pair<? extends gb.j.a<?>, ? extends KClass<?>> pair, eb.i.a aVar2, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, c cVar, c cVar2, c cVar3, mb.d.Key bVar, Function1<? super ImageRequest, ? extends ab.n> function1, Function1<? super ImageRequest, ? extends ab.n> function2, Function1<? super ImageRequest, ? extends ab.n> function3, sb.j jVar, sb.f fVar, sb.c cVar4, Extras extras, Defined defined, Defaults defaults) {
        this.context = context;
        this.data = obj;
        this.target = aVar;
        this.listener = dVar;
        this.memoryCacheKey = str;
        this.memoryCacheKeyExtras = map;
        this.diskCacheKey = str2;
        this.fileSystem = kVar;
        this.fetcherFactory = pair;
        this.decoderFactory = aVar2;
        this.interceptorCoroutineContext = coroutineContext;
        this.fetcherCoroutineContext = coroutineContext2;
        this.decoderCoroutineContext = coroutineContext3;
        this.memoryCachePolicy = cVar;
        this.diskCachePolicy = cVar2;
        this.networkCachePolicy = cVar3;
        this.placeholderMemoryCacheKey = bVar;
        this.placeholderFactory = function1;
        this.errorFactory = function2;
        this.fallbackFactory = function3;
        this.sizeResolver = jVar;
        this.scale = fVar;
        this.precision = cVar4;
        this.extras = extras;
        this.defined = defined;
        this.defaults = defaults;
    }

    /* JADX INFO: renamed from: rb.f$b, reason: from toString */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\"\u0018\u0000 @2\u00020\u0001:\u0001\u001cB½\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJÃ\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b1\u00105R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u00105R%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b0\u00109\u001a\u0004\b:\u0010;R%\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b)\u00109\u001a\u0004\b2\u0010;R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b-\u00109\u001a\u0004\b7\u0010;R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b4\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b8\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b:\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bC\u0010E\u001a\u0004\b6\u0010F¨\u0006G"}, d2 = {"Lrb/f$b;", "", "Lokio/k;", "fileSystem", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Lrb/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lkotlin/Function1;", "Lrb/f;", "Lab/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lsb/j;", "sizeResolver", "Lsb/f;", "scale", "Lsb/c;", "precision", "Lab/l;", "extras", "<init>", "(Lokio/k;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lrb/c;Lrb/c;Lrb/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lsb/j;Lsb/f;Lsb/c;Lab/l;)V", "a", "(Lokio/k;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lrb/c;Lrb/c;Lrb/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lsb/j;Lsb/f;Lsb/c;Lab/l;)Lrb/f$b;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lokio/k;", "i", "()Lokio/k;", "b", "Lkotlin/coroutines/CoroutineContext;", "j", "()Lkotlin/coroutines/CoroutineContext;", "c", "h", "d", "e", "Lrb/c;", "k", "()Lrb/c;", "f", "g", "l", "Lkotlin/jvm/functions/Function1;", "m", "()Lkotlin/jvm/functions/Function1;", "Lsb/j;", "p", "()Lsb/j;", "Lsb/f;", "o", "()Lsb/f;", "Lsb/c;", "n", "()Lsb/c;", "Lab/l;", "()Lab/l;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Defaults {

        @JvmField
        public static final Defaults p = new Defaults(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final okio.k fileSystem;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final CoroutineContext interceptorCoroutineContext;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final CoroutineContext fetcherCoroutineContext;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final CoroutineContext decoderCoroutineContext;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final c memoryCachePolicy;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final c diskCachePolicy;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        private final c networkCachePolicy;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        private final Function1<ImageRequest, ab.n> placeholderFactory;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        private final Function1<ImageRequest, ab.n> errorFactory;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        private final Function1<ImageRequest, ab.n> fallbackFactory;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        private final sb.j sizeResolver;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        private final sb.f scale;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        private final sb.c precision;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        private final Extras extras;

        /* JADX WARN: Multi-variable type inference failed */
        public Defaults(okio.k kVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, c cVar, c cVar2, c cVar3, Function1<? super ImageRequest, ? extends ab.n> function1, Function1<? super ImageRequest, ? extends ab.n> function2, Function1<? super ImageRequest, ? extends ab.n> function3, sb.j jVar, sb.f fVar, sb.c cVar4, Extras extras) {
            this.fileSystem = kVar;
            this.interceptorCoroutineContext = coroutineContext;
            this.fetcherCoroutineContext = coroutineContext2;
            this.decoderCoroutineContext = coroutineContext3;
            this.memoryCachePolicy = cVar;
            this.diskCachePolicy = cVar2;
            this.networkCachePolicy = cVar3;
            this.placeholderFactory = function1;
            this.errorFactory = function2;
            this.fallbackFactory = function3;
            this.sizeResolver = jVar;
            this.scale = fVar;
            this.precision = cVar4;
            this.extras = extras;
        }

        public final Defaults a(okio.k fileSystem, CoroutineContext interceptorCoroutineContext, CoroutineContext fetcherCoroutineContext, CoroutineContext decoderCoroutineContext, c memoryCachePolicy, c diskCachePolicy, c networkCachePolicy, Function1<? super ImageRequest, ? extends ab.n> placeholderFactory, Function1<? super ImageRequest, ? extends ab.n> errorFactory, Function1<? super ImageRequest, ? extends ab.n> fallbackFactory, sb.j sizeResolver, sb.f scale, sb.c precision, Extras extras) {
            return new Defaults(fileSystem, interceptorCoroutineContext, fetcherCoroutineContext, decoderCoroutineContext, memoryCachePolicy, diskCachePolicy, networkCachePolicy, placeholderFactory, errorFactory, fallbackFactory, sizeResolver, scale, precision, extras);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final CoroutineContext getDecoderCoroutineContext() {
            return this.decoderCoroutineContext;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getDiskCachePolicy() {
            return this.diskCachePolicy;
        }

        public final Function1<ImageRequest, ab.n> e() {
            return this.errorFactory;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Defaults)) {
                return false;
            }
            Defaults defaults = (Defaults) other;
            return Intrinsics.areEqual(this.fileSystem, defaults.fileSystem) && Intrinsics.areEqual(this.interceptorCoroutineContext, defaults.interceptorCoroutineContext) && Intrinsics.areEqual(this.fetcherCoroutineContext, defaults.fetcherCoroutineContext) && Intrinsics.areEqual(this.decoderCoroutineContext, defaults.decoderCoroutineContext) && this.memoryCachePolicy == defaults.memoryCachePolicy && this.diskCachePolicy == defaults.diskCachePolicy && this.networkCachePolicy == defaults.networkCachePolicy && Intrinsics.areEqual(this.placeholderFactory, defaults.placeholderFactory) && Intrinsics.areEqual(this.errorFactory, defaults.errorFactory) && Intrinsics.areEqual(this.fallbackFactory, defaults.fallbackFactory) && Intrinsics.areEqual(this.sizeResolver, defaults.sizeResolver) && this.scale == defaults.scale && this.precision == defaults.precision && Intrinsics.areEqual(this.extras, defaults.extras);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Extras getExtras() {
            return this.extras;
        }

        public final Function1<ImageRequest, ab.n> g() {
            return this.fallbackFactory;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final CoroutineContext getFetcherCoroutineContext() {
            return this.fetcherCoroutineContext;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((this.fileSystem.hashCode() * 31) + this.interceptorCoroutineContext.hashCode()) * 31) + this.fetcherCoroutineContext.hashCode()) * 31) + this.decoderCoroutineContext.hashCode()) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode()) * 31) + this.placeholderFactory.hashCode()) * 31) + this.errorFactory.hashCode()) * 31) + this.fallbackFactory.hashCode()) * 31) + this.sizeResolver.hashCode()) * 31) + this.scale.hashCode()) * 31) + this.precision.hashCode()) * 31) + this.extras.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final okio.k getFileSystem() {
            return this.fileSystem;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final CoroutineContext getInterceptorCoroutineContext() {
            return this.interceptorCoroutineContext;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final c getMemoryCachePolicy() {
            return this.memoryCachePolicy;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final c getNetworkCachePolicy() {
            return this.networkCachePolicy;
        }

        public final Function1<ImageRequest, ab.n> m() {
            return this.placeholderFactory;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final sb.c getPrecision() {
            return this.precision;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final sb.f getScale() {
            return this.scale;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final sb.j getSizeResolver() {
            return this.sizeResolver;
        }

        public String toString() {
            return "Defaults(fileSystem=" + this.fileSystem + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ", extras=" + this.extras + ')';
        }

        public /* synthetic */ Defaults(okio.k kVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, c cVar, c cVar2, c cVar3, Function1 function1, Function1 function2, Function1 function3, sb.j jVar, sb.f fVar, sb.c cVar4, Extras extras, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? C0175l.a() : kVar, (i & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i & 4) != 0 ? p002wb.e.a() : coroutineContext2, (i & 8) != 0 ? p002wb.e.a() : coroutineContext3, (i & 16) != 0 ? c.ENABLED : cVar, (i & 32) != 0 ? c.ENABLED : cVar2, (i & 64) != 0 ? c.ENABLED : cVar3, (i & 128) != 0 ? e0.k() : function1, (i & 256) != 0 ? e0.k() : function2, (i & 512) != 0 ? e0.k() : function3, (i & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? sb.j.c : jVar, (i & 2048) != 0 ? sb.f.FIT : fVar, (i & 4096) != 0 ? sb.c.EXACT : cVar4, (i & 8192) != 0 ? Extras.c : extras);
        }
    }

    /* JADX INFO: renamed from: rb.f$a */
    @Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001f\b\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001c\u0010\u0017J\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020\u00002\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u00002\u0006\u00101\u001a\u000200¢\u0006\u0004\b4\u00103J\u0015\u00105\u001a\u00020\u00002\u0006\u00101\u001a\u000200¢\u0006\u0004\b5\u00103J#\u00109\u001a\u00020\u00002\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010706¢\u0006\u0004\b9\u0010:J#\u0010;\u001a\u00020\u00002\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010706¢\u0006\u0004\b;\u0010:J#\u0010<\u001a\u00020\u00002\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010706¢\u0006\u0004\b<\u0010:J\u0015\u0010?\u001a\u00020\u00002\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0007¢\u0006\u0004\bA\u0010BR\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010CR\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010DR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010ER\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010JR\u0016\u0010N\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010MR\u0016\u0010O\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010ER\u0018\u0010Q\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010JR\u0018\u0010T\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010SR,\u0010Y\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030V\u0012\b\u0012\u0006\u0012\u0002\b\u00030W\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010[R\u0018\u0010^\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010]R\u0018\u0010b\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010aR\u0018\u0010c\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010aR\u0018\u0010d\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010eR&\u0010h\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u000107\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010gR&\u0010j\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u000107\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010gR&\u0010l\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u000107\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010gR\u0018\u0010o\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010u\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010ER\u0011\u0010\u0019\u001a\u00020v8F¢\u0006\u0006\u001a\u0004\bP\u0010w¨\u0006x"}, d2 = {"Lrb/f$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "<init>", "(Landroid/content/Context;)V", "Lrb/f;", "request", "(Lrb/f;Landroid/content/Context;)V", "data", "c", "(Ljava/lang/Object;)Lrb/f$a;", "Ltb/a;", "target", "t", "(Ltb/a;)Lrb/f$a;", "Lmb/d$b;", "key", "k", "(Lmb/d$b;)Lrb/f$a;", "", "j", "(Ljava/lang/String;)Lrb/f$a;", "", "extras", "l", "(Ljava/util/Map;)Lrb/f$a;", "e", "Lkotlin/coroutines/CoroutineContext;", "b", "(Lkotlin/coroutines/CoroutineContext;)Lrb/f$a;", "Lsb/h;", "size", "r", "(Lsb/h;)Lrb/f$a;", "Lsb/j;", "resolver", "s", "(Lsb/j;)Lrb/f$a;", "Lsb/f;", "scale", "q", "(Lsb/f;)Lrb/f$a;", "Lsb/c;", "precision", "p", "(Lsb/c;)Lrb/f$a;", "Lrb/c;", "policy", "m", "(Lrb/c;)Lrb/f$a;", "f", "n", "Lkotlin/Function1;", "Lab/n;", "factory", "o", "(Lkotlin/jvm/functions/Function1;)Lrb/f$a;", "g", "h", "Lrb/f$b;", "defaults", "d", "(Lrb/f$b;)Lrb/f$a;", "a", "()Lrb/f;", "Landroid/content/Context;", "Lrb/f$b;", "Ljava/lang/Object;", "Ltb/a;", "Lrb/f$d;", "Lrb/f$d;", "listener", "Ljava/lang/String;", "memoryCacheKey", "", "Z", "memoryCacheKeyExtrasAreMutable", "lazyMemoryCacheKeyExtras", "i", "diskCacheKey", "Lokio/k;", "Lokio/k;", "fileSystem", "Lkotlin/Pair;", "Lgb/j$a;", "Lkotlin/reflect/KClass;", "Lkotlin/Pair;", "fetcherFactory", "Leb/i$a;", "Leb/i$a;", "decoderFactory", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Lrb/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lmb/d$b;", "placeholderMemoryCacheKey", "Lkotlin/jvm/functions/Function1;", "placeholderFactory", "u", "errorFactory", "v", "fallbackFactory", "w", "Lsb/j;", "sizeResolver", "x", "Lsb/f;", "y", "Lsb/c;", "z", "lazyExtras", "Lab/l$a;", "()Lab/l$a;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageRequest.kt\ncoil3/request/ImageRequest$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,749:1\n1#2:750\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private Defaults defaults;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private Object data;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private tb.a target;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private d listener;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private String memoryCacheKey;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private boolean memoryCacheKeyExtrasAreMutable;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private Object lazyMemoryCacheKeyExtras;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private String diskCacheKey;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private okio.k fileSystem;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private Pair<? extends gb.j.a<?>, ? extends KClass<?>> fetcherFactory;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private eb.i.a decoderFactory;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private CoroutineContext interceptorCoroutineContext;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private CoroutineContext fetcherCoroutineContext;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private CoroutineContext decoderCoroutineContext;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        private c memoryCachePolicy;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        private c diskCachePolicy;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        private c networkCachePolicy;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        private mb.d.Key placeholderMemoryCacheKey;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        private Function1<? super ImageRequest, ? extends ab.n> placeholderFactory;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        private Function1<? super ImageRequest, ? extends ab.n> errorFactory;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        private Function1<? super ImageRequest, ? extends ab.n> fallbackFactory;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        private sb.j sizeResolver;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        private sb.f scale;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        private sb.c precision;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        private Object lazyExtras;

        public a(Context context) {
            this.context = context;
            this.defaults = Defaults.p;
            this.data = null;
            this.target = null;
            this.listener = null;
            this.memoryCacheKey = null;
            this.lazyMemoryCacheKeyExtras = MapsKt.emptyMap();
            this.diskCacheKey = null;
            this.fileSystem = null;
            this.fetcherFactory = null;
            this.decoderFactory = null;
            this.interceptorCoroutineContext = null;
            this.fetcherCoroutineContext = null;
            this.decoderCoroutineContext = null;
            this.memoryCachePolicy = null;
            this.diskCachePolicy = null;
            this.networkCachePolicy = null;
            this.placeholderMemoryCacheKey = null;
            this.placeholderFactory = e0.k();
            this.errorFactory = e0.k();
            this.fallbackFactory = e0.k();
            this.sizeResolver = null;
            this.scale = null;
            this.precision = null;
            this.lazyExtras = Extras.c;
        }

        public final ImageRequest a() {
            Map mapD;
            Extras extrasA;
            Context context = this.context;
            Object obj = this.data;
            if (obj == null) {
                obj = n.a;
            }
            tb.a aVar = this.target;
            d dVar = this.listener;
            String str = this.memoryCacheKey;
            Object obj2 = this.lazyMemoryCacheKeyExtras;
            if (Intrinsics.areEqual(obj2, Boolean.valueOf(this.memoryCacheKeyExtrasAreMutable))) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.MutableMap<*, *>");
                mapD = p002wb.c.d(TypeIntrinsics.asMutableMap(obj2));
            } else {
                if (!(obj2 instanceof Map)) {
                    throw new AssertionError();
                }
                mapD = (Map) obj2;
            }
            Intrinsics.checkNotNull(mapD, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            String str2 = this.diskCacheKey;
            okio.k fileSystem = this.fileSystem;
            if (fileSystem == null) {
                fileSystem = this.defaults.getFileSystem();
            }
            Pair<? extends gb.j.a<?>, ? extends KClass<?>> pair = this.fetcherFactory;
            eb.i.a aVar2 = this.decoderFactory;
            c memoryCachePolicy = this.memoryCachePolicy;
            if (memoryCachePolicy == null) {
                memoryCachePolicy = this.defaults.getMemoryCachePolicy();
            }
            c cVar = memoryCachePolicy;
            c diskCachePolicy = this.diskCachePolicy;
            if (diskCachePolicy == null) {
                diskCachePolicy = this.defaults.getDiskCachePolicy();
            }
            c cVar2 = diskCachePolicy;
            c networkCachePolicy = this.networkCachePolicy;
            if (networkCachePolicy == null) {
                networkCachePolicy = this.defaults.getNetworkCachePolicy();
            }
            c cVar3 = networkCachePolicy;
            CoroutineContext interceptorCoroutineContext = this.interceptorCoroutineContext;
            if (interceptorCoroutineContext == null) {
                interceptorCoroutineContext = this.defaults.getInterceptorCoroutineContext();
            }
            CoroutineContext fetcherCoroutineContext = this.fetcherCoroutineContext;
            if (fetcherCoroutineContext == null) {
                fetcherCoroutineContext = this.defaults.getFetcherCoroutineContext();
            }
            CoroutineContext decoderCoroutineContext = this.decoderCoroutineContext;
            if (decoderCoroutineContext == null) {
                decoderCoroutineContext = this.defaults.getDecoderCoroutineContext();
            }
            mb.d.Key bVar = this.placeholderMemoryCacheKey;
            Function1 function1M = this.placeholderFactory;
            if (function1M == null) {
                function1M = this.defaults.m();
            }
            Function1 function1 = function1M;
            Function1 function1E = this.errorFactory;
            if (function1E == null) {
                function1E = this.defaults.e();
            }
            Function1 function2 = function1E;
            Function1 function1G = this.fallbackFactory;
            if (function1G == null) {
                function1G = this.defaults.g();
            }
            Function1 function3 = function1G;
            sb.j sizeResolver = this.sizeResolver;
            if (sizeResolver == null) {
                sizeResolver = this.defaults.getSizeResolver();
            }
            sb.j jVar = sizeResolver;
            sb.f scale = this.scale;
            if (scale == null) {
                scale = this.defaults.getScale();
            }
            sb.f fVar = scale;
            sb.c precision = this.precision;
            if (precision == null) {
                precision = this.defaults.getPrecision();
            }
            sb.c cVar4 = precision;
            Object obj3 = this.lazyExtras;
            Object obj4 = obj;
            if (obj3 instanceof Extras.a) {
                extrasA = ((Extras.a) obj3).a();
            } else {
                if (!(obj3 instanceof Extras)) {
                    throw new AssertionError();
                }
                extrasA = (Extras) obj3;
            }
            return new ImageRequest(context, obj4, aVar, dVar, str, mapD, str2, fileSystem, pair, aVar2, interceptorCoroutineContext, fetcherCoroutineContext, decoderCoroutineContext, cVar, cVar2, cVar3, bVar, function1, function2, function3, jVar, fVar, cVar4, extrasA, new Defined(this.fileSystem, this.interceptorCoroutineContext, this.fetcherCoroutineContext, this.decoderCoroutineContext, this.memoryCachePolicy, this.diskCachePolicy, this.networkCachePolicy, this.placeholderFactory, this.errorFactory, this.fallbackFactory, this.sizeResolver, this.scale, this.precision), this.defaults, null);
        }

        public final a b(CoroutineContext context) {
            this.interceptorCoroutineContext = context;
            this.fetcherCoroutineContext = context;
            this.decoderCoroutineContext = context;
            return this;
        }

        public final a c(Object data) {
            this.data = data;
            return this;
        }

        public final a d(Defaults defaults) {
            this.defaults = defaults;
            return this;
        }

        public final a e(String key) {
            this.diskCacheKey = key;
            return this;
        }

        public final a f(c policy) {
            this.diskCachePolicy = policy;
            return this;
        }

        public final a g(Function1<? super ImageRequest, ? extends ab.n> factory) {
            this.errorFactory = factory;
            return this;
        }

        public final a h(Function1<? super ImageRequest, ? extends ab.n> factory) {
            this.fallbackFactory = factory;
            return this;
        }

        public final Extras.a i() {
            Object obj = this.lazyExtras;
            if (obj instanceof Extras.a) {
                return (Extras.a) obj;
            }
            if (!(obj instanceof Extras)) {
                throw new AssertionError();
            }
            Extras.a aVarD = ((Extras) obj).d();
            this.lazyExtras = aVarD;
            return aVarD;
        }

        public final a j(String key) {
            this.memoryCacheKey = key;
            return this;
        }

        public final a k(mb.d.Key key) {
            j(key != null ? key.getKey() : null);
            Map<String, String> mapA = key != null ? key.a() : null;
            if (mapA == null) {
                mapA = MapsKt.emptyMap();
            }
            l(mapA);
            return this;
        }

        public final a l(Map<String, String> extras) {
            this.lazyMemoryCacheKeyExtras = MapsKt.toMutableMap(extras);
            this.memoryCacheKeyExtrasAreMutable = true;
            return this;
        }

        public final a m(c policy) {
            this.memoryCachePolicy = policy;
            return this;
        }

        public final a n(c policy) {
            this.networkCachePolicy = policy;
            return this;
        }

        public final a o(Function1<? super ImageRequest, ? extends ab.n> factory) {
            this.placeholderFactory = factory;
            return this;
        }

        public final a p(sb.c precision) {
            this.precision = precision;
            return this;
        }

        public final a q(sb.f scale) {
            this.scale = scale;
            return this;
        }

        public final a r(Size size) {
            return s(sb.k.a(size));
        }

        public final a s(sb.j resolver) {
            this.sizeResolver = resolver;
            return this;
        }

        public final a t(tb.a target) {
            this.target = target;
            return this;
        }

        @JvmOverloads
        public a(ImageRequest imageRequest, Context context) {
            this.context = context;
            this.defaults = imageRequest.getDefaults();
            this.data = imageRequest.getData();
            this.target = imageRequest.getTarget();
            this.listener = imageRequest.getListener();
            this.memoryCacheKey = imageRequest.getMemoryCacheKey();
            this.lazyMemoryCacheKeyExtras = imageRequest.r();
            this.diskCacheKey = imageRequest.getDiskCacheKey();
            this.fileSystem = imageRequest.getDefined().getFileSystem();
            this.fetcherFactory = imageRequest.m();
            this.decoderFactory = imageRequest.getDecoderFactory();
            this.interceptorCoroutineContext = imageRequest.getDefined().getInterceptorCoroutineContext();
            this.fetcherCoroutineContext = imageRequest.getDefined().getFetcherCoroutineContext();
            this.decoderCoroutineContext = imageRequest.getDefined().getDecoderCoroutineContext();
            this.memoryCachePolicy = imageRequest.getDefined().getMemoryCachePolicy();
            this.diskCachePolicy = imageRequest.getDefined().getDiskCachePolicy();
            this.networkCachePolicy = imageRequest.getDefined().getNetworkCachePolicy();
            this.placeholderMemoryCacheKey = imageRequest.getPlaceholderMemoryCacheKey();
            this.placeholderFactory = imageRequest.getDefined().j();
            this.errorFactory = imageRequest.getDefined().c();
            this.fallbackFactory = imageRequest.getDefined().d();
            this.sizeResolver = imageRequest.getDefined().getSizeResolver();
            this.scale = imageRequest.getDefined().getScale();
            this.precision = imageRequest.getDefined().getPrecision();
            this.lazyExtras = imageRequest.getExtras();
        }
    }
}
