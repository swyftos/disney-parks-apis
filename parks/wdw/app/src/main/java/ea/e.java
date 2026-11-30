package ea;

import androidx.window.extensions.WindowExtensionsProvider;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lea/e;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "b", "Ljava/lang/String;", "TAG", ResidentOffersDataFactory.EMPTY_STRING, "a", "()I", "safeVendorApiLevel", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e {

    @NotNull
    public static final e a = new e();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private static final String TAG = Reflection.getOrCreateKotlinClass(e.class).getSimpleName();

    private e() {
    }

    public final int a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError unused) {
            c.a.a();
            j jVar = j.STRICT;
            return 0;
        } catch (UnsupportedOperationException unused2) {
            c.a.a();
            j jVar2 = j.STRICT;
            return 0;
        }
    }
}
