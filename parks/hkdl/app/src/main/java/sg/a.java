package sg;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.x;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lsg/a;", "Lsg/g;", "<init>", "()V", "Lsg/i;", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "", "b", "(Lsg/i;)V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/x;", "Lkotlinx/coroutines/x;", "ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final x<Size> size;

    public a() {
        super(null);
        this.size = z.b((f2) null, 1, (Object) null);
    }

    public final Object a(Continuation<? super Size> continuation) {
        return this.size.await(continuation);
    }

    public final void b(Size size) {
        Intrinsics.checkNotNullParameter(size, MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE);
        this.size.s(size);
    }
}
