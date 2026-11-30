package ed;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Led/f;", "", "<init>", "()V", "", "b", "J", "a", "()J", "PUSH_NOTIFICATION_IMAGE_CACHE_EXPIRY_IN_MILLISECONDS", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class f {

    @NotNull
    public static final f a = new f();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final long PUSH_NOTIFICATION_IMAGE_CACHE_EXPIRY_IN_MILLISECONDS = TimeUnit.DAYS.toMillis(3);

    private f() {
    }

    public final long a() {
        return PUSH_NOTIFICATION_IMAGE_CACHE_EXPIRY_IN_MILLISECONDS;
    }
}
