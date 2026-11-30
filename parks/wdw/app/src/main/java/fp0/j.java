package fp0;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.internal.url._UrlKt;
import org.altbeacon.beacon.Beacon;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR'\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t¨\u0006\u0010"}, d2 = {"Lfp0/j;", "Landroidx/lifecycle/r1;", "<init>", "()V", "Landroidx/lifecycle/r0;", _UrlKt.FRAGMENT_ENCODE_SET, "a", "Lkotlin/Lazy;", "s", "()Landroidx/lifecycle/r0;", "regionState", _UrlKt.FRAGMENT_ENCODE_SET, "Lorg/altbeacon/beacon/Beacon;", "b", "r", "rangedBeacons", "android-beacon-library_release"}, k = 1, mv = {1, 4, 2})
public final class j extends r1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Lazy regionState = LazyKt.lazy(b.l);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Lazy rangedBeacons = LazyKt.lazy(a.l);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r0;", _UrlKt.FRAGMENT_ENCODE_SET, "Lorg/altbeacon/beacon/Beacon;", "f", "()Landroidx/lifecycle/r0;"}, k = 3, mv = {1, 4, 2})
    static final class a extends Lambda implements Function0<r0<Collection<? extends Beacon>>> {
        public static final a l = new a();

        a() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final r0<Collection<Beacon>> invoke() {
            return new r0<>();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/r0;", _UrlKt.FRAGMENT_ENCODE_SET, "f", "()Landroidx/lifecycle/r0;"}, k = 3, mv = {1, 4, 2})
    static final class b extends Lambda implements Function0<r0<Integer>> {
        public static final b l = new b();

        b() {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final r0<Integer> invoke() {
            return new r0<>();
        }
    }

    @NotNull
    public final r0<Collection<Beacon>> r() {
        return (r0) this.rangedBeacons.getValue();
    }

    @NotNull
    public final r0<Integer> s() {
        return (r0) this.regionState.getValue();
    }
}
