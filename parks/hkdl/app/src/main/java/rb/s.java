package rb;

import kotlin.Metadata;
import kotlinx.coroutines.f2;
import sb.Size;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH&¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, d2 = {"Lrb/s;", "", "Lrb/f;", "request", "Lkotlinx/coroutines/f2;", "job", "", "findLifecycle", "Lrb/r;", "e", "(Lrb/f;Lkotlinx/coroutines/f2;Z)Lrb/r;", "b", "(Lrb/f;)Lrb/f;", "Lsb/h;", "size", "Lrb/q;", "a", "(Lrb/f;Lsb/h;)Lrb/q;", "options", "d", "(Lrb/q;)Lrb/q;", "Lmb/d$c;", "cacheValue", "c", "(Lrb/f;Lmb/d$c;)Z", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface s {
    Options a(ImageRequest request, Size size);

    ImageRequest b(ImageRequest request);

    boolean c(ImageRequest request, mb.d.Value cacheValue);

    Options d(Options options);

    r e(ImageRequest request, f2 job, boolean findLifecycle);
}
