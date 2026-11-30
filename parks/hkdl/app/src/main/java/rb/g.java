package rb;

import ab.Extras;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import sb.Size;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\" \u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\b\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\b\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\b\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\b\"\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0015\u0010\u0016\u001a\u00020\n*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0015\"\u0015\u0010\u0016\u001a\u00020\n*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0015\u0010\u001b\u001a\u00020\u0001*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u001a\"\u0015\u0010\u001d\u001a\u00020\u0001*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\r\u0010\u001c¨\u0006\u001e"}, d2 = {"Lrb/f$a;", "", "enable", "a", "(Lrb/f$a;Z)Lrb/f$a;", "Lab/l$c;", "", "Lub/a;", "Lab/l$c;", "transformationsKey", "Lsb/h;", "b", "maxBitmapSizeKey", "c", "addLastModifiedToFileCacheKeyKey", "d", "allowConversionToBitmapKey", "Lrb/f;", "f", "(Lrb/f;)Ljava/util/List;", "transformations", "(Lrb/f;)Lsb/h;", "maxBitmapSize", "Lrb/q;", "e", "(Lrb/q;)Lsb/h;", "(Lrb/q;)Z", "addLastModifiedToFileCacheKey", "(Lrb/f;)Z", "allowConversionToBitmap", "coil-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class g {
    private static final Extras.c<List<ub.a>> a = new Extras.c<>(CollectionsKt.emptyList());
    private static final Extras.c<Size> b = new Extras.c<>(sb.i.a(4096, 4096));
    private static final Extras.c<Boolean> c = new Extras.c<>(Boolean.FALSE);
    private static final Extras.c<Boolean> d = new Extras.c<>(Boolean.TRUE);

    public static final ImageRequest.a a(ImageRequest.a aVar, boolean z) {
        return k.d(aVar, z ? 200 : 0);
    }

    public static final boolean b(Options options) {
        return ((Boolean) ab.m.b(options, c)).booleanValue();
    }

    public static final boolean c(ImageRequest imageRequest) {
        return ((Boolean) ab.m.a(imageRequest, d)).booleanValue();
    }

    public static final Size d(ImageRequest imageRequest) {
        return (Size) ab.m.a(imageRequest, b);
    }

    public static final Size e(Options options) {
        return (Size) ab.m.b(options, b);
    }

    public static final List<ub.a> f(ImageRequest imageRequest) {
        return (List) ab.m.a(imageRequest, a);
    }
}
