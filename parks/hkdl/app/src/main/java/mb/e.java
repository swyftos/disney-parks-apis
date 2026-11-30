package mb;

import ab.BitmapImage;
import ab.s;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p002wb.e0;
import p002wb.r;
import rb.ImageRequest;
import rb.Options;
import rb.SuccessResult;
import sb.Size;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u001eB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ7\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001e\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b \u0010\u0016J'\u0010#\u001a\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J-\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010-R\u0018\u00100\u001a\u00020\u0014*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001a\u00103\u001a\u0004\u0018\u000101*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u00102¨\u00064"}, d2 = {"Lmb/e;", "", "Lab/s;", "imageLoader", "Lrb/s;", "requestService", "Lwb/r;", "logger", "<init>", "(Lab/s;Lrb/s;Lwb/r;)V", "Lrb/f;", "request", "Lmb/d$b;", "cacheKey", "Lmb/d$c;", "cacheValue", "Lsb/h;", "size", "Lsb/f;", "scale", "", "d", "(Lrb/f;Lmb/d$b;Lmb/d$c;Lsb/h;Lsb/f;)Z", "mappedData", "Lrb/q;", "options", "Lab/j;", "eventListener", "f", "(Lrb/f;Ljava/lang/Object;Lrb/q;Lab/j;)Lmb/d$b;", "a", "(Lrb/f;Lmb/d$b;Lsb/h;Lsb/f;)Lmb/d$c;", "c", "Ljb/a$b;", "result", "h", "(Lmb/d$b;Lrb/f;Ljb/a$b;)Z", "Ljb/d$a;", "chain", "Lrb/u;", "g", "(Ljb/d$a;Lrb/f;Lmb/d$b;Lmb/d$c;)Lrb/u;", "Lab/s;", "b", "Lrb/s;", "Lwb/r;", "e", "(Lmb/d$c;)Z", "isSampled", "", "(Lmb/d$c;)Ljava/lang/String;", "diskCacheKey", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMemoryCacheService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemoryCacheService.kt\ncoil3/memory/MemoryCacheService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 logging.kt\ncoil3/util/LoggingKt\n+ 4 Dimension.kt\ncoil3/size/DimensionKt\n*L\n1#1,255:1\n1#2:256\n68#3,4:257\n68#3,4:261\n68#3,4:269\n68#3,4:273\n43#4:265\n43#4:266\n43#4:267\n43#4:268\n*S KotlinDebug\n*F\n+ 1 MemoryCacheService.kt\ncoil3/memory/MemoryCacheService\n*L\n92#1:257,4\n117#1:261,4\n183#1:269,4\n193#1:273,4\n139#1:265\n140#1:266\n143#1:267\n144#1:268\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final s imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final rb.s requestService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final r logger;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[sb.f.values().length];
            try {
                iArr[sb.f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[sb.f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[sb.c.values().length];
            try {
                iArr2[sb.c.EXACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[sb.c.INEXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    public e(s sVar, rb.s sVar2, r rVar) {
        this.imageLoader = sVar;
        this.requestService = sVar2;
        this.logger = rVar;
    }

    private final String b(d.Value value) {
        Object obj = value.a().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean d(ImageRequest request, d.Key cacheKey, d.Value cacheValue, Size size, sb.f scale) throws NoWhenBranchMatchedException {
        int iAbs;
        String str = cacheKey.a().get("coil#size");
        if (str != null) {
            if (Intrinsics.areEqual(str, size.toString())) {
                return true;
            }
            r rVar = this.logger;
            if (rVar != null) {
                r.a aVar = r.a.Debug;
                if (rVar.b().compareTo(aVar) <= 0) {
                    rVar.a("MemoryCacheService", aVar, request.getData() + ": Memory cached image's size (" + str + ") does not exactly match the target size (" + size + ").", null);
                }
            }
            return false;
        }
        if (!e(cacheValue) && (sb.i.b(size) || request.getPrecision() == sb.c.INEXACT)) {
            return true;
        }
        int width = cacheValue.getImage().getWidth();
        int height = cacheValue.getImage().getHeight();
        Size sizeD = cacheValue.getImage() instanceof BitmapImage ? rb.g.d(request) : Size.d;
        sb.a width2 = size.getWidth();
        int px = width2 instanceof sb.a.C0095a ? ((sb.a.C0095a) width2).getPx() : Integer.MAX_VALUE;
        sb.a width3 = sizeD.getWidth();
        int iMin = Math.min(px, width3 instanceof sb.a.C0095a ? ((sb.a.C0095a) width3).getPx() : Integer.MAX_VALUE);
        sb.a height2 = size.getHeight();
        int px2 = height2 instanceof sb.a.C0095a ? ((sb.a.C0095a) height2).getPx() : Integer.MAX_VALUE;
        sb.a height3 = sizeD.getHeight();
        int iMin2 = Math.min(px2, height3 instanceof sb.a.C0095a ? ((sb.a.C0095a) height3).getPx() : Integer.MAX_VALUE);
        double d = ((double) iMin) / ((double) width);
        double d2 = ((double) iMin2) / ((double) height);
        int i = b.a[((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? sb.f.FIT : scale).ordinal()];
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
            r rVar2 = this.logger;
            if (rVar2 != null) {
                r.a aVar2 = r.a.Debug;
                if (rVar2.b().compareTo(aVar2) <= 0) {
                    rVar2.a("MemoryCacheService", aVar2, request.getData() + ": Memory cached image's size (" + width + ", " + height + ") does not exactly match the target size (" + iMin + ", " + iMin2 + ").", null);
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
        r rVar3 = this.logger;
        if (rVar3 != null) {
            r.a aVar3 = r.a.Debug;
            if (rVar3.b().compareTo(aVar3) <= 0) {
                rVar3.a("MemoryCacheService", aVar3, request.getData() + ": Memory cached image's size (" + width + ", " + height + ") is smaller than the target size (" + iMin + ", " + iMin2 + ").", null);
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

    public final d.Value a(ImageRequest request, d.Key cacheKey, Size size, sb.f scale) {
        if (!request.getMemoryCachePolicy().getReadEnabled()) {
            return null;
        }
        d dVarF = this.imageLoader.f();
        d.Value valueA = dVarF != null ? dVarF.a(cacheKey) : null;
        if (valueA == null || !c(request, cacheKey, valueA, size, scale)) {
            return null;
        }
        return valueA;
    }

    public final boolean c(ImageRequest request, d.Key cacheKey, d.Value cacheValue, Size size, sb.f scale) {
        if (this.requestService.c(request, cacheValue)) {
            return d(request, cacheKey, cacheValue, size, scale);
        }
        r rVar = this.logger;
        if (rVar == null) {
            return false;
        }
        r.a aVar = r.a.Debug;
        if (rVar.b().compareTo(aVar) > 0) {
            return false;
        }
        rVar.a("MemoryCacheService", aVar, request.getData() + ": Cached bitmap is hardware-backed, which is incompatible with the request.", null);
        return false;
    }

    public final d.Key f(ImageRequest request, Object mappedData, Options options, ab.j eventListener) {
        if (request.getMemoryCachePolicy() == rb.c.DISABLED) {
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
        if (rb.g.f(request).isEmpty()) {
            return new d.Key(strQ, request.r());
        }
        Map mutableMap = MapsKt.toMutableMap(request.r());
        mutableMap.put("coil#size", options.getSize().toString());
        return new d.Key(strQ, mutableMap);
    }

    public final SuccessResult g(jb.d.a chain, ImageRequest request, d.Key cacheKey, d.Value cacheValue) {
        return new SuccessResult(cacheValue.getImage(), request, okio.f.MEMORY_CACHE, cacheKey, b(cacheValue), e(cacheValue), e0.p(chain));
    }

    public final boolean h(d.Key cacheKey, ImageRequest request, jb.a.ExecuteResult result) {
        d dVarF;
        if (cacheKey == null || !request.getMemoryCachePolicy().getWriteEnabled() || !result.getImage().getShareable() || (dVarF = this.imageLoader.f()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("coil#is_sampled", Boolean.valueOf(result.getIsSampled()));
        String diskCacheKey = result.getDiskCacheKey();
        if (diskCacheKey != null) {
            linkedHashMap.put("coil#disk_cache_key", diskCacheKey);
        }
        dVarF.f(cacheKey, new d.Value(result.getImage(), linkedHashMap));
        return true;
    }
}
