package yb;

import android.content.Context;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.utils.StreamSearcher;
import hb.Extras;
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
import okio.C0170l;
import okio.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zb.Size;

/* JADX INFO: renamed from: yb.f, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bD\u0018\u00002\u00020\u0001:\u0004HE76Bµ\u0002\b\u0002\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u001c\u0010\u0014\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b7\u00105J\u001d\u00109\u001a\u0002082\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0007¢\u0006\u0004\b9\u0010:J\u001a\u0010=\u001a\u00020<2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010CR\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b6\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u0005\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b7\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bE\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bH\u0010M\u001a\u0004\bN\u0010OR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010CR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010CR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R-\u0010\u0014\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bX\u0010]\u001a\u0004\b^\u0010_R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bS\u0010bR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0017\u0010\u0019\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bg\u0010d\u001a\u0004\bg\u0010fR\u0017\u0010\u001a\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b^\u0010d\u001a\u0004\bP\u0010fR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b[\u0010h\u001a\u0004\bi\u0010jR\u0017\u0010\u001d\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\be\u0010h\u001a\u0004\b`\u0010jR\u0017\u0010\u001e\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bN\u0010h\u001a\u0004\bk\u0010jR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bR\u0010l\u001a\u0004\bm\u0010nR%\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bU\u0010o\u001a\u0004\bp\u0010qR%\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bi\u0010o\u001a\u0004\br\u0010qR%\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bk\u0010o\u001a\u0004\bs\u0010qR\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\bm\u0010t\u001a\u0004\bu\u0010vR\u0017\u0010)\u001a\u00020(8\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0017\u0010+\u001a\u00020*8\u0006¢\u0006\f\n\u0004\by\u0010{\u001a\u0004\bw\u0010|R\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bu\u0010}\u001a\u0004\bc\u0010~R\u0018\u0010/\u001a\u00020.8\u0006¢\u0006\r\n\u0004\bK\u0010\u007f\u001a\u0005\bY\u0010\u0080\u0001R\u0019\u00101\u001a\u0002008\u0006¢\u0006\u000e\n\u0005\b9\u0010\u0081\u0001\u001a\u0005\bW\u0010\u0082\u0001¨\u0006\u0083\u0001"}, d2 = {"Lyb/f;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "data", "Lac/a;", "target", "Lyb/f$d;", "listener", "", "memoryCacheKey", "", "memoryCacheKeyExtras", "diskCacheKey", "Lokio/k;", "fileSystem", "Lkotlin/Pair;", "Lnb/j$a;", "Lkotlin/reflect/KClass;", "fetcherFactory", "Llb/i$a;", "decoderFactory", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Lyb/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Ltb/d$b;", "placeholderMemoryCacheKey", "Lkotlin/Function1;", "Lhb/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lzb/j;", "sizeResolver", "Lzb/f;", "scale", "Lzb/c;", "precision", "Lhb/l;", "extras", "Lyb/f$c;", "defined", "Lyb/f$b;", "defaults", "<init>", "(Landroid/content/Context;Ljava/lang/Object;Lac/a;Lyb/f$d;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lokio/k;Lkotlin/Pair;Llb/i$a;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lyb/c;Lyb/c;Lyb/c;Ltb/d$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lzb/j;Lzb/f;Lzb/c;Lhb/l;Lyb/f$c;Lyb/f$b;)V", "B", "()Lhb/n;", "a", "b", "Lyb/f$a;", "z", "(Landroid/content/Context;)Lyb/f$a;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "Lac/a;", "y", "()Lac/a;", "Lyb/f$d;", "p", "()Lyb/f$d;", "e", "Ljava/lang/String;", "q", "f", "Ljava/util/Map;", "r", "()Ljava/util/Map;", "g", "i", "h", "Lokio/k;", "n", "()Lokio/k;", "Lkotlin/Pair;", "m", "()Lkotlin/Pair;", "j", "Llb/i$a;", "()Llb/i$a;", "k", "Lkotlin/coroutines/CoroutineContext;", "o", "()Lkotlin/coroutines/CoroutineContext;", "l", "Lyb/c;", "s", "()Lyb/c;", "t", "Ltb/d$b;", "u", "()Ltb/d$b;", "Lkotlin/jvm/functions/Function1;", "getPlaceholderFactory", "()Lkotlin/jvm/functions/Function1;", "getErrorFactory", "getFallbackFactory", "Lzb/j;", "x", "()Lzb/j;", "v", "Lzb/f;", "w", "()Lzb/f;", "Lzb/c;", "()Lzb/c;", "Lhb/l;", "()Lhb/l;", "Lyb/f$c;", "()Lyb/f$c;", "Lyb/f$b;", "()Lyb/f$b;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class ImageRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final Object data;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final ac.a target;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final d listener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    private final String memoryCacheKey;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    private final Map<String, String> memoryCacheKeyExtras;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    private final String diskCacheKey;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    private final okio.k fileSystem;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    private final Pair<nb.j.a<?>, KClass<?>> fetcherFactory;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    private final lb.i.a decoderFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    private final CoroutineContext interceptorCoroutineContext;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    private final CoroutineContext fetcherCoroutineContext;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    private final CoroutineContext decoderCoroutineContext;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    private final c memoryCachePolicy;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    private final c diskCachePolicy;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    private final c networkCachePolicy;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    @Nullable
    private final tb.d.Key placeholderMemoryCacheKey;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    private final Function1<ImageRequest, hb.n> placeholderFactory;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    private final Function1<ImageRequest, hb.n> errorFactory;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    private final Function1<ImageRequest, hb.n> fallbackFactory;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    @NotNull
    private final zb.j sizeResolver;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    @NotNull
    private final zb.f scale;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    @NotNull
    private final zb.c precision;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    @NotNull
    private final Extras extras;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    @NotNull
    private final Defined defined;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    @NotNull
    private final Defaults defaults;

    /* JADX INFO: renamed from: yb.f$c, reason: from toString */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\u0018\u00002\u00020\u0001B³\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b$\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\b(\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010/\u001a\u0004\b2\u00101R'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b0\u00103\u001a\u0004\b4\u00105R'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b,\u00105R'\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\b.\u00105R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b:\u0010<R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b8\u0010=\u001a\u0004\b6\u0010>¨\u0006?"}, d2 = {"Lyb/f$c;", "", "Lokio/k;", "fileSystem", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Lyb/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lkotlin/Function1;", "Lyb/f;", "Lhb/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lzb/j;", "sizeResolver", "Lzb/f;", "scale", "Lzb/c;", "precision", "<init>", "(Lokio/k;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lyb/c;Lyb/c;Lyb/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lzb/j;Lzb/f;Lzb/c;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lokio/k;", "f", "()Lokio/k;", "b", "Lkotlin/coroutines/CoroutineContext;", "g", "()Lkotlin/coroutines/CoroutineContext;", "c", "e", "d", "Lyb/c;", "h", "()Lyb/c;", "i", "Lkotlin/jvm/functions/Function1;", "j", "()Lkotlin/jvm/functions/Function1;", "k", "Lzb/j;", "m", "()Lzb/j;", "l", "Lzb/f;", "()Lzb/f;", "Lzb/c;", "()Lzb/c;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class Defined {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        private final okio.k fileSystem;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        private final CoroutineContext interceptorCoroutineContext;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        private final CoroutineContext fetcherCoroutineContext;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        private final CoroutineContext decoderCoroutineContext;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        private final c memoryCachePolicy;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        private final c diskCachePolicy;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        private final c networkCachePolicy;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        private final Function1<ImageRequest, hb.n> placeholderFactory;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        private final Function1<ImageRequest, hb.n> errorFactory;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        private final Function1<ImageRequest, hb.n> fallbackFactory;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @Nullable
        private final zb.j sizeResolver;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @Nullable
        private final zb.f scale;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @Nullable
        private final zb.c precision;

        /* JADX WARN: Multi-variable type inference failed */
        public Defined(@Nullable okio.k kVar, @Nullable CoroutineContext coroutineContext, @Nullable CoroutineContext coroutineContext2, @Nullable CoroutineContext coroutineContext3, @Nullable c cVar, @Nullable c cVar2, @Nullable c cVar3, @Nullable Function1<? super ImageRequest, ? extends hb.n> function1, @Nullable Function1<? super ImageRequest, ? extends hb.n> function2, @Nullable Function1<? super ImageRequest, ? extends hb.n> function3, @Nullable zb.j jVar, @Nullable zb.f fVar, @Nullable zb.c cVar4) {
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

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final CoroutineContext getDecoderCoroutineContext() {
            return this.decoderCoroutineContext;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final c getDiskCachePolicy() {
            return this.diskCachePolicy;
        }

        @Nullable
        public final Function1<ImageRequest, hb.n> c() {
            return this.errorFactory;
        }

        @Nullable
        public final Function1<ImageRequest, hb.n> d() {
            return this.fallbackFactory;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final CoroutineContext getFetcherCoroutineContext() {
            return this.fetcherCoroutineContext;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Defined)) {
                return false;
            }
            Defined defined = (Defined) other;
            return Intrinsics.areEqual(this.fileSystem, defined.fileSystem) && Intrinsics.areEqual(this.interceptorCoroutineContext, defined.interceptorCoroutineContext) && Intrinsics.areEqual(this.fetcherCoroutineContext, defined.fetcherCoroutineContext) && Intrinsics.areEqual(this.decoderCoroutineContext, defined.decoderCoroutineContext) && this.memoryCachePolicy == defined.memoryCachePolicy && this.diskCachePolicy == defined.diskCachePolicy && this.networkCachePolicy == defined.networkCachePolicy && Intrinsics.areEqual(this.placeholderFactory, defined.placeholderFactory) && Intrinsics.areEqual(this.errorFactory, defined.errorFactory) && Intrinsics.areEqual(this.fallbackFactory, defined.fallbackFactory) && Intrinsics.areEqual(this.sizeResolver, defined.sizeResolver) && this.scale == defined.scale && this.precision == defined.precision;
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final okio.k getFileSystem() {
            return this.fileSystem;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final CoroutineContext getInterceptorCoroutineContext() {
            return this.interceptorCoroutineContext;
        }

        @Nullable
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
            Function1<ImageRequest, hb.n> function1 = this.placeholderFactory;
            int iHashCode8 = (iHashCode7 + (function1 == null ? 0 : function1.hashCode())) * 31;
            Function1<ImageRequest, hb.n> function2 = this.errorFactory;
            int iHashCode9 = (iHashCode8 + (function2 == null ? 0 : function2.hashCode())) * 31;
            Function1<ImageRequest, hb.n> function3 = this.fallbackFactory;
            int iHashCode10 = (iHashCode9 + (function3 == null ? 0 : function3.hashCode())) * 31;
            zb.j jVar = this.sizeResolver;
            int iHashCode11 = (iHashCode10 + (jVar == null ? 0 : jVar.hashCode())) * 31;
            zb.f fVar = this.scale;
            int iHashCode12 = (iHashCode11 + (fVar == null ? 0 : fVar.hashCode())) * 31;
            zb.c cVar4 = this.precision;
            return iHashCode12 + (cVar4 != null ? cVar4.hashCode() : 0);
        }

        @Nullable
        /* JADX INFO: renamed from: i, reason: from getter */
        public final c getNetworkCachePolicy() {
            return this.networkCachePolicy;
        }

        @Nullable
        public final Function1<ImageRequest, hb.n> j() {
            return this.placeholderFactory;
        }

        @Nullable
        /* JADX INFO: renamed from: k, reason: from getter */
        public final zb.c getPrecision() {
            return this.precision;
        }

        @Nullable
        /* JADX INFO: renamed from: l, reason: from getter */
        public final zb.f getScale() {
            return this.scale;
        }

        @Nullable
        /* JADX INFO: renamed from: m, reason: from getter */
        public final zb.j getSizeResolver() {
            return this.sizeResolver;
        }

        @NotNull
        public String toString() {
            return "Defined(fileSystem=" + this.fileSystem + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ')';
        }
    }

    /* JADX INFO: renamed from: yb.f$d */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lyb/f$d;", "", "Lyb/f;", "request", "", "a", "(Lyb/f;)V", "d", "Lyb/e;", "result", "b", "(Lyb/f;Lyb/e;)V", "Lyb/t;", "c", "(Lyb/f;Lyb/t;)V", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public interface d {
        default void a(@NotNull ImageRequest request) {
        }

        default void b(@NotNull ImageRequest request, @NotNull ErrorResult result) {
        }

        default void c(@NotNull ImageRequest request, @NotNull SuccessResult result) {
        }

        default void d(@NotNull ImageRequest request) {
        }
    }

    public /* synthetic */ ImageRequest(Context context, Object obj, ac.a aVar, d dVar, String str, Map map, String str2, okio.k kVar, Pair pair, lb.i.a aVar2, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, c cVar, c cVar2, c cVar3, tb.d.Key bVar, Function1 function1, Function1 function2, Function1 function3, zb.j jVar, zb.f fVar, zb.c cVar4, Extras extras, Defined defined, Defaults defaults, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, aVar, dVar, str, map, str2, kVar, pair, aVar2, coroutineContext, coroutineContext2, coroutineContext3, cVar, cVar2, cVar3, bVar, function1, function2, function3, jVar, fVar, cVar4, extras, defined, defaults);
    }

    public static /* synthetic */ a A(ImageRequest imageRequest, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = imageRequest.context;
        }
        return imageRequest.z(context);
    }

    @Nullable
    public final hb.n B() {
        hb.n nVar = (hb.n) this.placeholderFactory.invoke(this);
        return nVar == null ? (hb.n) this.defaults.m().invoke(this) : nVar;
    }

    @Nullable
    public final hb.n a() {
        hb.n nVar = (hb.n) this.errorFactory.invoke(this);
        return nVar == null ? (hb.n) this.defaults.e().invoke(this) : nVar;
    }

    @Nullable
    public final hb.n b() {
        hb.n nVar = (hb.n) this.fallbackFactory.invoke(this);
        return nVar == null ? (hb.n) this.defaults.g().invoke(this) : nVar;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final CoroutineContext getDecoderCoroutineContext() {
        return this.decoderCoroutineContext;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageRequest)) {
            return false;
        }
        ImageRequest imageRequest = (ImageRequest) other;
        return Intrinsics.areEqual(this.context, imageRequest.context) && Intrinsics.areEqual(this.data, imageRequest.data) && Intrinsics.areEqual(this.target, imageRequest.target) && Intrinsics.areEqual(this.listener, imageRequest.listener) && Intrinsics.areEqual(this.memoryCacheKey, imageRequest.memoryCacheKey) && Intrinsics.areEqual(this.memoryCacheKeyExtras, imageRequest.memoryCacheKeyExtras) && Intrinsics.areEqual(this.diskCacheKey, imageRequest.diskCacheKey) && Intrinsics.areEqual(this.fileSystem, imageRequest.fileSystem) && Intrinsics.areEqual(this.fetcherFactory, imageRequest.fetcherFactory) && Intrinsics.areEqual(this.decoderFactory, imageRequest.decoderFactory) && Intrinsics.areEqual(this.interceptorCoroutineContext, imageRequest.interceptorCoroutineContext) && Intrinsics.areEqual(this.fetcherCoroutineContext, imageRequest.fetcherCoroutineContext) && Intrinsics.areEqual(this.decoderCoroutineContext, imageRequest.decoderCoroutineContext) && this.memoryCachePolicy == imageRequest.memoryCachePolicy && this.diskCachePolicy == imageRequest.diskCachePolicy && this.networkCachePolicy == imageRequest.networkCachePolicy && Intrinsics.areEqual(this.placeholderMemoryCacheKey, imageRequest.placeholderMemoryCacheKey) && Intrinsics.areEqual(this.placeholderFactory, imageRequest.placeholderFactory) && Intrinsics.areEqual(this.errorFactory, imageRequest.errorFactory) && Intrinsics.areEqual(this.fallbackFactory, imageRequest.fallbackFactory) && Intrinsics.areEqual(this.sizeResolver, imageRequest.sizeResolver) && this.scale == imageRequest.scale && this.precision == imageRequest.precision && Intrinsics.areEqual(this.extras, imageRequest.extras) && Intrinsics.areEqual(this.defined, imageRequest.defined) && Intrinsics.areEqual(this.defaults, imageRequest.defaults);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final lb.i.a getDecoderFactory() {
        return this.decoderFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Defaults getDefaults() {
        return this.defaults;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Defined getDefined() {
        return this.defined;
    }

    public int hashCode() {
        int iHashCode = ((this.context.hashCode() * 31) + this.data.hashCode()) * 31;
        ac.a aVar = this.target;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        d dVar = this.listener;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str = this.memoryCacheKey;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.memoryCacheKeyExtras.hashCode()) * 31;
        String str2 = this.diskCacheKey;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.fileSystem.hashCode()) * 31;
        Pair<nb.j.a<?>, KClass<?>> pair = this.fetcherFactory;
        int iHashCode6 = (iHashCode5 + (pair == null ? 0 : pair.hashCode())) * 31;
        lb.i.a aVar2 = this.decoderFactory;
        int iHashCode7 = (((((((((((((iHashCode6 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31) + this.interceptorCoroutineContext.hashCode()) * 31) + this.fetcherCoroutineContext.hashCode()) * 31) + this.decoderCoroutineContext.hashCode()) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode()) * 31;
        tb.d.Key bVar = this.placeholderMemoryCacheKey;
        return ((((((((((((((((((iHashCode7 + (bVar != null ? bVar.hashCode() : 0)) * 31) + this.placeholderFactory.hashCode()) * 31) + this.errorFactory.hashCode()) * 31) + this.fallbackFactory.hashCode()) * 31) + this.sizeResolver.hashCode()) * 31) + this.scale.hashCode()) * 31) + this.precision.hashCode()) * 31) + this.extras.hashCode()) * 31) + this.defined.hashCode()) * 31) + this.defaults.hashCode();
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getDiskCacheKey() {
        return this.diskCacheKey;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final c getDiskCachePolicy() {
        return this.diskCachePolicy;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final Extras getExtras() {
        return this.extras;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    public final CoroutineContext getFetcherCoroutineContext() {
        return this.fetcherCoroutineContext;
    }

    @Nullable
    public final Pair<nb.j.a<?>, KClass<?>> m() {
        return this.fetcherFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final okio.k getFileSystem() {
        return this.fileSystem;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final CoroutineContext getInterceptorCoroutineContext() {
        return this.interceptorCoroutineContext;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final d getListener() {
        return this.listener;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getMemoryCacheKey() {
        return this.memoryCacheKey;
    }

    @NotNull
    public final Map<String, String> r() {
        return this.memoryCacheKeyExtras;
    }

    @NotNull
    /* JADX INFO: renamed from: s, reason: from getter */
    public final c getMemoryCachePolicy() {
        return this.memoryCachePolicy;
    }

    @NotNull
    /* JADX INFO: renamed from: t, reason: from getter */
    public final c getNetworkCachePolicy() {
        return this.networkCachePolicy;
    }

    @NotNull
    public String toString() {
        return "ImageRequest(context=" + this.context + ", data=" + this.data + ", target=" + this.target + ", listener=" + this.listener + ", memoryCacheKey=" + this.memoryCacheKey + ", memoryCacheKeyExtras=" + this.memoryCacheKeyExtras + ", diskCacheKey=" + this.diskCacheKey + ", fileSystem=" + this.fileSystem + ", fetcherFactory=" + this.fetcherFactory + ", decoderFactory=" + this.decoderFactory + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderMemoryCacheKey=" + this.placeholderMemoryCacheKey + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ", extras=" + this.extras + ", defined=" + this.defined + ", defaults=" + this.defaults + ')';
    }

    @Nullable
    /* JADX INFO: renamed from: u, reason: from getter */
    public final tb.d.Key getPlaceholderMemoryCacheKey() {
        return this.placeholderMemoryCacheKey;
    }

    @NotNull
    /* JADX INFO: renamed from: v, reason: from getter */
    public final zb.c getPrecision() {
        return this.precision;
    }

    @NotNull
    /* JADX INFO: renamed from: w, reason: from getter */
    public final zb.f getScale() {
        return this.scale;
    }

    @NotNull
    /* JADX INFO: renamed from: x, reason: from getter */
    public final zb.j getSizeResolver() {
        return this.sizeResolver;
    }

    @Nullable
    /* JADX INFO: renamed from: y, reason: from getter */
    public final ac.a getTarget() {
        return this.target;
    }

    @JvmOverloads
    @NotNull
    public final a z(@NotNull Context context) {
        return new a(this, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImageRequest(Context context, Object obj, ac.a aVar, d dVar, String str, Map<String, String> map, String str2, okio.k kVar, Pair<? extends nb.j.a<?>, ? extends KClass<?>> pair, lb.i.a aVar2, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, c cVar, c cVar2, c cVar3, tb.d.Key bVar, Function1<? super ImageRequest, ? extends hb.n> function1, Function1<? super ImageRequest, ? extends hb.n> function2, Function1<? super ImageRequest, ? extends hb.n> function3, zb.j jVar, zb.f fVar, zb.c cVar4, Extras extras, Defined defined, Defaults defaults) {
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

    /* JADX INFO: renamed from: yb.f$b, reason: from toString */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\"\u0018\u0000 @2\u00020\u0001:\u0001\u001cB½\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJÃ\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b1\u00105R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u00105R%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b0\u00109\u001a\u0004\b:\u0010;R%\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b)\u00109\u001a\u0004\b2\u0010;R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b-\u00109\u001a\u0004\b7\u0010;R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b4\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b8\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b:\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bC\u0010E\u001a\u0004\b6\u0010F¨\u0006G"}, d2 = {"Lyb/f$b;", "", "Lokio/k;", "fileSystem", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Lyb/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lkotlin/Function1;", "Lyb/f;", "Lhb/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lzb/j;", "sizeResolver", "Lzb/f;", "scale", "Lzb/c;", "precision", "Lhb/l;", "extras", "<init>", "(Lokio/k;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lyb/c;Lyb/c;Lyb/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lzb/j;Lzb/f;Lzb/c;Lhb/l;)V", "a", "(Lokio/k;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lyb/c;Lyb/c;Lyb/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lzb/j;Lzb/f;Lzb/c;Lhb/l;)Lyb/f$b;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lokio/k;", "i", "()Lokio/k;", "b", "Lkotlin/coroutines/CoroutineContext;", "j", "()Lkotlin/coroutines/CoroutineContext;", "c", "h", "d", "e", "Lyb/c;", "k", "()Lyb/c;", "f", "g", "l", "Lkotlin/jvm/functions/Function1;", "m", "()Lkotlin/jvm/functions/Function1;", "Lzb/j;", "p", "()Lzb/j;", "Lzb/f;", "o", "()Lzb/f;", "Lzb/c;", "n", "()Lzb/c;", "Lhb/l;", "()Lhb/l;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class Defaults {

        @JvmField
        @NotNull
        public static final Defaults p = new Defaults(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final okio.k fileSystem;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final CoroutineContext interceptorCoroutineContext;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        private final CoroutineContext fetcherCoroutineContext;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        private final CoroutineContext decoderCoroutineContext;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        private final c memoryCachePolicy;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        private final c diskCachePolicy;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        private final c networkCachePolicy;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        private final Function1<ImageRequest, hb.n> placeholderFactory;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        private final Function1<ImageRequest, hb.n> errorFactory;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        private final Function1<ImageRequest, hb.n> fallbackFactory;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        private final zb.j sizeResolver;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        private final zb.f scale;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @NotNull
        private final zb.c precision;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        @NotNull
        private final Extras extras;

        /* JADX WARN: Multi-variable type inference failed */
        public Defaults(@NotNull okio.k kVar, @NotNull CoroutineContext coroutineContext, @NotNull CoroutineContext coroutineContext2, @NotNull CoroutineContext coroutineContext3, @NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull Function1<? super ImageRequest, ? extends hb.n> function1, @NotNull Function1<? super ImageRequest, ? extends hb.n> function2, @NotNull Function1<? super ImageRequest, ? extends hb.n> function3, @NotNull zb.j jVar, @NotNull zb.f fVar, @NotNull zb.c cVar4, @NotNull Extras extras) {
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

        @NotNull
        public final Defaults a(@NotNull okio.k fileSystem, @NotNull CoroutineContext interceptorCoroutineContext, @NotNull CoroutineContext fetcherCoroutineContext, @NotNull CoroutineContext decoderCoroutineContext, @NotNull c memoryCachePolicy, @NotNull c diskCachePolicy, @NotNull c networkCachePolicy, @NotNull Function1<? super ImageRequest, ? extends hb.n> placeholderFactory, @NotNull Function1<? super ImageRequest, ? extends hb.n> errorFactory, @NotNull Function1<? super ImageRequest, ? extends hb.n> fallbackFactory, @NotNull zb.j sizeResolver, @NotNull zb.f scale, @NotNull zb.c precision, @NotNull Extras extras) {
            return new Defaults(fileSystem, interceptorCoroutineContext, fetcherCoroutineContext, decoderCoroutineContext, memoryCachePolicy, diskCachePolicy, networkCachePolicy, placeholderFactory, errorFactory, fallbackFactory, sizeResolver, scale, precision, extras);
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final CoroutineContext getDecoderCoroutineContext() {
            return this.decoderCoroutineContext;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getDiskCachePolicy() {
            return this.diskCachePolicy;
        }

        @NotNull
        public final Function1<ImageRequest, hb.n> e() {
            return this.errorFactory;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Defaults)) {
                return false;
            }
            Defaults defaults = (Defaults) other;
            return Intrinsics.areEqual(this.fileSystem, defaults.fileSystem) && Intrinsics.areEqual(this.interceptorCoroutineContext, defaults.interceptorCoroutineContext) && Intrinsics.areEqual(this.fetcherCoroutineContext, defaults.fetcherCoroutineContext) && Intrinsics.areEqual(this.decoderCoroutineContext, defaults.decoderCoroutineContext) && this.memoryCachePolicy == defaults.memoryCachePolicy && this.diskCachePolicy == defaults.diskCachePolicy && this.networkCachePolicy == defaults.networkCachePolicy && Intrinsics.areEqual(this.placeholderFactory, defaults.placeholderFactory) && Intrinsics.areEqual(this.errorFactory, defaults.errorFactory) && Intrinsics.areEqual(this.fallbackFactory, defaults.fallbackFactory) && Intrinsics.areEqual(this.sizeResolver, defaults.sizeResolver) && this.scale == defaults.scale && this.precision == defaults.precision && Intrinsics.areEqual(this.extras, defaults.extras);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final Extras getExtras() {
            return this.extras;
        }

        @NotNull
        public final Function1<ImageRequest, hb.n> g() {
            return this.fallbackFactory;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final CoroutineContext getFetcherCoroutineContext() {
            return this.fetcherCoroutineContext;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((this.fileSystem.hashCode() * 31) + this.interceptorCoroutineContext.hashCode()) * 31) + this.fetcherCoroutineContext.hashCode()) * 31) + this.decoderCoroutineContext.hashCode()) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode()) * 31) + this.placeholderFactory.hashCode()) * 31) + this.errorFactory.hashCode()) * 31) + this.fallbackFactory.hashCode()) * 31) + this.sizeResolver.hashCode()) * 31) + this.scale.hashCode()) * 31) + this.precision.hashCode()) * 31) + this.extras.hashCode();
        }

        @NotNull
        /* JADX INFO: renamed from: i, reason: from getter */
        public final okio.k getFileSystem() {
            return this.fileSystem;
        }

        @NotNull
        /* JADX INFO: renamed from: j, reason: from getter */
        public final CoroutineContext getInterceptorCoroutineContext() {
            return this.interceptorCoroutineContext;
        }

        @NotNull
        /* JADX INFO: renamed from: k, reason: from getter */
        public final c getMemoryCachePolicy() {
            return this.memoryCachePolicy;
        }

        @NotNull
        /* JADX INFO: renamed from: l, reason: from getter */
        public final c getNetworkCachePolicy() {
            return this.networkCachePolicy;
        }

        @NotNull
        public final Function1<ImageRequest, hb.n> m() {
            return this.placeholderFactory;
        }

        @NotNull
        /* JADX INFO: renamed from: n, reason: from getter */
        public final zb.c getPrecision() {
            return this.precision;
        }

        @NotNull
        /* JADX INFO: renamed from: o, reason: from getter */
        public final zb.f getScale() {
            return this.scale;
        }

        @NotNull
        /* JADX INFO: renamed from: p, reason: from getter */
        public final zb.j getSizeResolver() {
            return this.sizeResolver;
        }

        @NotNull
        public String toString() {
            return "Defaults(fileSystem=" + this.fileSystem + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ", extras=" + this.extras + ')';
        }

        public /* synthetic */ Defaults(okio.k kVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, CoroutineContext coroutineContext3, c cVar, c cVar2, c cVar3, Function1 function1, Function1 function2, Function1 function3, zb.j jVar, zb.f fVar, zb.c cVar4, Extras extras, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? C0170l.a() : kVar, (i & 2) != 0 ? EmptyCoroutineContext.INSTANCE : coroutineContext, (i & 4) != 0 ? okio.e.a() : coroutineContext2, (i & 8) != 0 ? okio.e.a() : coroutineContext3, (i & 16) != 0 ? c.ENABLED : cVar, (i & 32) != 0 ? c.ENABLED : cVar2, (i & 64) != 0 ? c.ENABLED : cVar3, (i & 128) != 0 ? e0.k() : function1, (i & 256) != 0 ? e0.k() : function2, (i & 512) != 0 ? e0.k() : function3, (i & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? zb.j.c : jVar, (i & 2048) != 0 ? zb.f.FIT : fVar, (i & 4096) != 0 ? zb.c.EXACT : cVar4, (i & 8192) != 0 ? Extras.c : extras);
        }
    }

    /* JADX INFO: renamed from: yb.f$a */
    @Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001f\b\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001a\u001a\u00020\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00002\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J#\u00102\u001a\u00020\u00002\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u0001000/¢\u0006\u0004\b2\u00103J#\u00104\u001a\u00020\u00002\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u0001000/¢\u0006\u0004\b4\u00103J\u0015\u00107\u001a\u00020\u00002\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0007¢\u0006\u0004\b9\u0010:R\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010;R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010<R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010=R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010>R\u0018\u0010A\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010FR\u0016\u0010H\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010=R\u0018\u0010I\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010CR\u0018\u0010L\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010KR,\u0010Q\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030N\u0012\b\u0012\u0006\u0012\u0002\b\u00030O\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010PR\u0018\u0010T\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010SR\u0018\u0010V\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010UR\u0018\u0010W\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010UR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010^\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010[R\u0018\u0010c\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR&\u0010f\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u000100\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR&\u0010h\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u000100\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010eR&\u0010j\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u000100\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010eR\u0018\u0010m\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010s\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010=R\u0011\u0010\u0019\u001a\u00020t8F¢\u0006\u0006\u001a\u0004\bB\u0010u¨\u0006v"}, d2 = {"Lyb/f$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "<init>", "(Landroid/content/Context;)V", "Lyb/f;", "request", "(Lyb/f;Landroid/content/Context;)V", "data", "c", "(Ljava/lang/Object;)Lyb/f$a;", "Lac/a;", "target", "o", "(Lac/a;)Lyb/f$a;", "Ltb/d$b;", "key", "h", "(Ltb/d$b;)Lyb/f$a;", "", "g", "(Ljava/lang/String;)Lyb/f$a;", "", "extras", "i", "(Ljava/util/Map;)Lyb/f$a;", "Lkotlin/coroutines/CoroutineContext;", "b", "(Lkotlin/coroutines/CoroutineContext;)Lyb/f$a;", "Lzb/h;", "size", "m", "(Lzb/h;)Lyb/f$a;", "Lzb/j;", "resolver", "n", "(Lzb/j;)Lyb/f$a;", "Lzb/f;", "scale", "l", "(Lzb/f;)Lyb/f$a;", "Lzb/c;", "precision", "k", "(Lzb/c;)Lyb/f$a;", "Lkotlin/Function1;", "Lhb/n;", "factory", "j", "(Lkotlin/jvm/functions/Function1;)Lyb/f$a;", "e", "Lyb/f$b;", "defaults", "d", "(Lyb/f$b;)Lyb/f$a;", "a", "()Lyb/f;", "Landroid/content/Context;", "Lyb/f$b;", "Ljava/lang/Object;", "Lac/a;", "Lyb/f$d;", "Lyb/f$d;", "listener", "f", "Ljava/lang/String;", "memoryCacheKey", "", "Z", "memoryCacheKeyExtrasAreMutable", "lazyMemoryCacheKeyExtras", "diskCacheKey", "Lokio/k;", "Lokio/k;", "fileSystem", "Lkotlin/Pair;", "Lnb/j$a;", "Lkotlin/reflect/KClass;", "Lkotlin/Pair;", "fetcherFactory", "Llb/i$a;", "Llb/i$a;", "decoderFactory", "Lkotlin/coroutines/CoroutineContext;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Lyb/c;", "p", "Lyb/c;", "memoryCachePolicy", "q", "diskCachePolicy", "r", "networkCachePolicy", "s", "Ltb/d$b;", "placeholderMemoryCacheKey", "t", "Lkotlin/jvm/functions/Function1;", "placeholderFactory", "u", "errorFactory", "v", "fallbackFactory", "w", "Lzb/j;", "sizeResolver", "x", "Lzb/f;", "y", "Lzb/c;", "z", "lazyExtras", "Lhb/l$a;", "()Lhb/l$a;", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageRequest.kt\ncoil3/request/ImageRequest$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,749:1\n1#2:750\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final Context context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private Defaults defaults;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        private Object data;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        private ac.a target;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @Nullable
        private d listener;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @Nullable
        private String memoryCacheKey;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private boolean memoryCacheKeyExtrasAreMutable;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @NotNull
        private Object lazyMemoryCacheKeyExtras;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @Nullable
        private String diskCacheKey;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @Nullable
        private okio.k fileSystem;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @Nullable
        private Pair<? extends nb.j.a<?>, ? extends KClass<?>> fetcherFactory;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @Nullable
        private lb.i.a decoderFactory;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @Nullable
        private CoroutineContext interceptorCoroutineContext;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @Nullable
        private CoroutineContext fetcherCoroutineContext;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @Nullable
        private CoroutineContext decoderCoroutineContext;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        @Nullable
        private c memoryCachePolicy;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        @Nullable
        private c diskCachePolicy;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        @Nullable
        private c networkCachePolicy;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        @Nullable
        private tb.d.Key placeholderMemoryCacheKey;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        @Nullable
        private Function1<? super ImageRequest, ? extends hb.n> placeholderFactory;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        @Nullable
        private Function1<? super ImageRequest, ? extends hb.n> errorFactory;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        @Nullable
        private Function1<? super ImageRequest, ? extends hb.n> fallbackFactory;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        @Nullable
        private zb.j sizeResolver;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        @Nullable
        private zb.f scale;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        @Nullable
        private zb.c precision;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        @NotNull
        private Object lazyExtras;

        public a(@NotNull Context context) {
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

        @NotNull
        public final ImageRequest a() {
            Map mapD;
            Extras extrasA;
            Context context = this.context;
            Object obj = this.data;
            if (obj == null) {
                obj = m.a;
            }
            ac.a aVar = this.target;
            d dVar = this.listener;
            String str = this.memoryCacheKey;
            Object obj2 = this.lazyMemoryCacheKeyExtras;
            if (Intrinsics.areEqual(obj2, Boolean.valueOf(this.memoryCacheKeyExtrasAreMutable))) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.MutableMap<*, *>");
                mapD = okio.c.d(TypeIntrinsics.asMutableMap(obj2));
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
            Pair<? extends nb.j.a<?>, ? extends KClass<?>> pair = this.fetcherFactory;
            lb.i.a aVar2 = this.decoderFactory;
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
            tb.d.Key bVar = this.placeholderMemoryCacheKey;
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
            zb.j sizeResolver = this.sizeResolver;
            if (sizeResolver == null) {
                sizeResolver = this.defaults.getSizeResolver();
            }
            zb.j jVar = sizeResolver;
            zb.f scale = this.scale;
            if (scale == null) {
                scale = this.defaults.getScale();
            }
            zb.f fVar = scale;
            zb.c precision = this.precision;
            if (precision == null) {
                precision = this.defaults.getPrecision();
            }
            zb.c cVar4 = precision;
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

        @NotNull
        public final a b(@NotNull CoroutineContext context) {
            this.interceptorCoroutineContext = context;
            this.fetcherCoroutineContext = context;
            this.decoderCoroutineContext = context;
            return this;
        }

        @NotNull
        public final a c(@Nullable Object data) {
            this.data = data;
            return this;
        }

        @NotNull
        public final a d(@NotNull Defaults defaults) {
            this.defaults = defaults;
            return this;
        }

        @NotNull
        public final a e(@NotNull Function1<? super ImageRequest, ? extends hb.n> factory) {
            this.errorFactory = factory;
            return this;
        }

        @NotNull
        public final Extras.a f() {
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

        @NotNull
        public final a g(@Nullable String key) {
            this.memoryCacheKey = key;
            return this;
        }

        @NotNull
        public final a h(@Nullable tb.d.Key key) {
            g(key != null ? key.getKey() : null);
            Map<String, String> mapA = key != null ? key.a() : null;
            if (mapA == null) {
                mapA = MapsKt.emptyMap();
            }
            i(mapA);
            return this;
        }

        @NotNull
        public final a i(@NotNull Map<String, String> extras) {
            this.lazyMemoryCacheKeyExtras = MapsKt.toMutableMap(extras);
            this.memoryCacheKeyExtrasAreMutable = true;
            return this;
        }

        @NotNull
        public final a j(@NotNull Function1<? super ImageRequest, ? extends hb.n> factory) {
            this.placeholderFactory = factory;
            return this;
        }

        @NotNull
        public final a k(@NotNull zb.c precision) {
            this.precision = precision;
            return this;
        }

        @NotNull
        public final a l(@NotNull zb.f scale) {
            this.scale = scale;
            return this;
        }

        @NotNull
        public final a m(@NotNull Size size) {
            return n(zb.k.a(size));
        }

        @NotNull
        public final a n(@NotNull zb.j resolver) {
            this.sizeResolver = resolver;
            return this;
        }

        @NotNull
        public final a o(@Nullable ac.a target) {
            this.target = target;
            return this;
        }

        @JvmOverloads
        public a(@NotNull ImageRequest imageRequest, @NotNull Context context) {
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
