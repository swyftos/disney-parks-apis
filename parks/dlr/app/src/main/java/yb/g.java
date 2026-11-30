package yb;

import apptentive.com.android.feedback.Apptentive;
import hb.Extras;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import zb.Size;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\" \u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\b\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\b\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\b\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\b\"\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0015\u0010\u0016\u001a\u00020\n*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0015\"\u0015\u0010\u0016\u001a\u00020\n*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0015\u0010\u001b\u001a\u00020\u0001*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u001a\"\u0015\u0010\u001d\u001a\u00020\u0001*\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\r\u0010\u001c¨\u0006\u001e"}, d2 = {"Lyb/f$a;", "", "enable", "a", "(Lyb/f$a;Z)Lyb/f$a;", "Lhb/l$c;", "", "Lbc/a;", "Lhb/l$c;", "transformationsKey", "Lzb/h;", "b", "maxBitmapSizeKey", "c", "addLastModifiedToFileCacheKeyKey", "d", "allowConversionToBitmapKey", "Lyb/f;", "f", "(Lyb/f;)Ljava/util/List;", "transformations", "(Lyb/f;)Lzb/h;", "maxBitmapSize", "Lyb/p;", "e", "(Lyb/p;)Lzb/h;", "(Lyb/p;)Z", "addLastModifiedToFileCacheKey", "(Lyb/f;)Z", "allowConversionToBitmap", "coil-core_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class g {

    @NotNull
    private static final Extras.c<List<bc.a>> a = new Extras.c<>(CollectionsKt.emptyList());

    @NotNull
    private static final Extras.c<Size> b = new Extras.c<>(zb.i.a(4096, 4096));

    @NotNull
    private static final Extras.c<Boolean> c = new Extras.c<>(Boolean.FALSE);

    @NotNull
    private static final Extras.c<Boolean> d = new Extras.c<>(Boolean.TRUE);

    @NotNull
    public static final ImageRequest.a a(@NotNull ImageRequest.a aVar, boolean z) {
        return j.c(aVar, z ? 200 : 0);
    }

    public static final boolean b(@NotNull Options options) {
        return ((Boolean) hb.m.b(options, c)).booleanValue();
    }

    public static final boolean c(@NotNull ImageRequest imageRequest) {
        return ((Boolean) hb.m.a(imageRequest, d)).booleanValue();
    }

    @NotNull
    public static final Size d(@NotNull ImageRequest imageRequest) {
        return (Size) hb.m.a(imageRequest, b);
    }

    @NotNull
    public static final Size e(@NotNull Options options) {
        return (Size) hb.m.b(options, b);
    }

    @NotNull
    public static final List<bc.a> f(@NotNull ImageRequest imageRequest) {
        return (List) hb.m.a(imageRequest, a);
    }
}
