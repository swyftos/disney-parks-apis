package tb;

import apptentive.com.android.feedback.Apptentive;
import hb.BitmapImage;
import hb.s;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.ImageRequest;
import yb.Options;
import yb.SuccessResult;
import yb.r;
import zb.Size;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u001eB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b \u0010\u0016J'\u0010#\u001a\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J-\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010-R\u0018\u00100\u001a\u00020\u0014*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001a\u00103\u001a\u0004\u0018\u000101*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u00102¨\u00064"}, d2 = {"Ltb/e;", "", "Lhb/s;", "imageLoader", "Lyb/r;", "requestService", "Ldc/r;", "logger", "<init>", "(Lhb/s;Lyb/r;Ldc/r;)V", "Lyb/f;", "request", "Ltb/d$b;", "cacheKey", "Ltb/d$c;", "cacheValue", "Lzb/h;", "size", "Lzb/f;", "scale", "", "d", "(Lyb/f;Ltb/d$b;Ltb/d$c;Lzb/h;Lzb/f;)Z", "mappedData", "Lyb/p;", "options", "Lhb/j;", "eventListener", "f", "(Lyb/f;Ljava/lang/Object;Lyb/p;Lhb/j;)Ltb/d$b;", "a", "(Lyb/f;Ltb/d$b;Lzb/h;Lzb/f;)Ltb/d$c;", "c", "Lqb/a$b;", "result", "h", "(Ltb/d$b;Lyb/f;Lqb/a$b;)Z", "Lqb/d$a;", "chain", "Lyb/t;", "g", "(Lqb/d$a;Lyb/f;Ltb/d$b;Ltb/d$c;)Lyb/t;", "Lhb/s;", "b", "Lyb/r;", "Ldc/r;", "e", "(Ltb/d$c;)Z", "isSampled", "", "(Ltb/d$c;)Ljava/lang/String;", "diskCacheKey", "coil-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nMemoryCacheService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoryCacheService.kt\ncoil3/memory/MemoryCacheService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 logging.kt\ncoil3/util/LoggingKt\n+ 4 Dimension.kt\ncoil3/size/DimensionKt\n*L\n1#1,255:1\n1#2:256\n68#3,4:257\n68#3,4:261\n68#3,4:269\n68#3,4:273\n43#4:265\n43#4:266\n43#4:267\n43#4:268\n*S KotlinDebug\n*F\n+ 1 MemoryCacheService.kt\ncoil3/memory/MemoryCacheService\n*L\n92#1:257,4\n117#1:261,4\n183#1:269,4\n193#1:273,4\n139#1:265\n140#1:266\n143#1:267\n144#1:268\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final s imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final r requestService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final okio.r logger;

    @Metadata(k = 3, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[zb.f.values().length];
            try {
                iArr[zb.f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[zb.f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[zb.c.values().length];
            try {
                iArr2[zb.c.EXACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[zb.c.INEXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    public e(@NotNull s sVar, @NotNull r rVar, @Nullable okio.r rVar2) {
        this.imageLoader = sVar;
        this.requestService = rVar;
        this.logger = rVar2;
    }

    private final String b(d.Value value) {
        Object obj = value.a().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean d(ImageRequest request, d.Key cacheKey, d.Value cacheValue, Size size, zb.f scale) throws NoWhenBranchMatchedException {
        int iAbs;
        String str = cacheKey.a().get("coil#size");
        if (str != null) {
            if (Intrinsics.areEqual(str, size.toString())) {
                return true;
            }
            okio.r rVar = this.logger;
            if (rVar != null) {
                dc.r.a aVar = dc.r.a.Debug;
                if (rVar.a().compareTo(aVar) <= 0) {
                    rVar.b("MemoryCacheService", aVar, request.getData() + ": Memory cached image's size (" + str + ") does not exactly match the target size (" + size + ").", null);
                }
            }
            return false;
        }
        if (!e(cacheValue) && (zb.i.b(size) || request.getPrecision() == zb.c.INEXACT)) {
            return true;
        }
        int width = cacheValue.getImage().getWidth();
        int height = cacheValue.getImage().getHeight();
        Size sizeD = cacheValue.getImage() instanceof BitmapImage ? yb.g.d(request) : Size.d;
        zb.a width2 = size.getWidth();
        int px = width2 instanceof zb.a.C0113a ? ((zb.a.C0113a) width2).getPx() : Integer.MAX_VALUE;
        zb.a width3 = sizeD.getWidth();
        int iMin = Math.min(px, width3 instanceof zb.a.C0113a ? ((zb.a.C0113a) width3).getPx() : Integer.MAX_VALUE);
        zb.a height2 = size.getHeight();
        int px2 = height2 instanceof zb.a.C0113a ? ((zb.a.C0113a) height2).getPx() : Integer.MAX_VALUE;
        zb.a height3 = sizeD.getHeight();
        int iMin2 = Math.min(px2, height3 instanceof zb.a.C0113a ? ((zb.a.C0113a) height3).getPx() : Integer.MAX_VALUE);
        double d = ((double) iMin) / ((double) width);
        double d2 = ((double) iMin2) / ((double) height);
        int i = b.a[((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? zb.f.FIT : scale).ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (d < d2) {
                iAbs = Math.abs(iMin - width);
            } else {
                iAbs = Math.abs(iMin2 - height);
                d = d2;
            }
        } else if (d > d2) {
            iAbs = Math.abs(iMin - width);
        } else {
            iAbs = Math.abs(iMin2 - height);
            d = d2;
        }
        if (iAbs <= 1) {
            return true;
        }
        int i2 = b.b[request.getPrecision().ordinal()];
        if (i2 == 1) {
            if (d == 1.0d) {
                return true;
            }
            okio.r rVar2 = this.logger;
            if (rVar2 != null) {
                dc.r.a aVar2 = dc.r.a.Debug;
                if (rVar2.a().compareTo(aVar2) <= 0) {
                    rVar2.b("MemoryCacheService", aVar2, request.getData() + ": Memory cached image's size (" + width + ", " + height + ") does not exactly match the target size (" + iMin + ", " + iMin2 + ").", null);
                }
            }
            return false;
        }
        if (i2 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (d <= 1.0d) {
            return true;
        }
        okio.r rVar3 = this.logger;
        if (rVar3 != null) {
            dc.r.a aVar3 = dc.r.a.Debug;
            if (rVar3.a().compareTo(aVar3) <= 0) {
                rVar3.b("MemoryCacheService", aVar3, request.getData() + ": Memory cached image's size (" + width + ", " + height + ") is smaller than the target size (" + iMin + ", " + iMin2 + ").", null);
            }
        }
        return false;
    }

    private final boolean e(d.Value value) {
        Object obj = value.a().get("coil#is_sampled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Nullable
    public final d.Value a(@NotNull ImageRequest request, @NotNull d.Key cacheKey, @NotNull Size size, @NotNull zb.f scale) {
        if (!request.getMemoryCachePolicy().getReadEnabled()) {
            return null;
        }
        d dVarE = this.imageLoader.e();
        d.Value valueA = dVarE != null ? dVarE.a(cacheKey) : null;
        if (valueA == null || !c(request, cacheKey, valueA, size, scale)) {
            return null;
        }
        return valueA;
    }

    public final boolean c(@NotNull ImageRequest request, @NotNull d.Key cacheKey, @NotNull d.Value cacheValue, @NotNull Size size, @NotNull zb.f scale) {
        if (this.requestService.b(request, cacheValue)) {
            return d(request, cacheKey, cacheValue, size, scale);
        }
        okio.r rVar = this.logger;
        if (rVar == null) {
            return false;
        }
        dc.r.a aVar = dc.r.a.Debug;
        if (rVar.a().compareTo(aVar) > 0) {
            return false;
        }
        rVar.b("MemoryCacheService", aVar, request.getData() + ": Cached bitmap is hardware-backed, which is incompatible with the request.", null);
        return false;
    }

    @Nullable
    public final d.Key f(@NotNull ImageRequest request, @NotNull Object mappedData, @NotNull Options options, @NotNull hb.j eventListener) {
        if (request.getMemoryCachePolicy() == yb.c.DISABLED) {
            return null;
        }
        if (request.getMemoryCacheKey() != null) {
            return new d.Key(request.getMemoryCacheKey(), request.r());
        }
        eventListener.j(request, mappedData);
        String strQ = e0.q(this.imageLoader.getComponents(), mappedData, options, this.logger, "MemoryCacheService");
        eventListener.i(request, strQ);
        if (strQ == null) {
            return null;
        }
        if (yb.g.f(request).isEmpty()) {
            return new d.Key(strQ, request.r());
        }
        Map mutableMap = MapsKt.toMutableMap(request.r());
        mutableMap.put("coil#size", options.getSize().toString());
        return new d.Key(strQ, mutableMap);
    }

    @NotNull
    public final SuccessResult g(@NotNull qb.d.a chain, @NotNull ImageRequest request, @NotNull d.Key cacheKey, @NotNull d.Value cacheValue) {
        return new SuccessResult(cacheValue.getImage(), request, p000lb.f.MEMORY_CACHE, cacheKey, b(cacheValue), e(cacheValue), e0.p(chain));
    }

    public final boolean h(@Nullable d.Key cacheKey, @NotNull ImageRequest request, @NotNull qb.a.ExecuteResult result) {
        d dVarE;
        if (cacheKey == null || !request.getMemoryCachePolicy().getWriteEnabled() || !result.getImage().getShareable() || (dVarE = this.imageLoader.e()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("coil#is_sampled", Boolean.valueOf(result.getIsSampled()));
        String diskCacheKey = result.getDiskCacheKey();
        if (diskCacheKey != null) {
            linkedHashMap.put("coil#disk_cache_key", diskCacheKey);
        }
        dVarE.f(cacheKey, new d.Value(result.getImage(), linkedHashMap));
        return true;
    }
}
