package d9;

import android.os.Build;
import android.util.Log;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Ld9/n0;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "level", ResidentOffersDataFactory.EMPTY_STRING, "a", "(I)Z", ResidentOffersDataFactory.EMPTY_STRING, "message", ResidentOffersDataFactory.EMPTY_STRING, "tr", ResidentOffersDataFactory.EMPTY_STRING, "b", "(ILjava/lang/String;Ljava/lang/Throwable;)V", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class n0 {

    @NotNull
    public static final n0 a = new n0();

    private n0() {
    }

    public final boolean a(int level) {
        return Build.ID != null && Log.isLoggable("Paging", level);
    }

    public final void b(int level, @NotNull String message, @Nullable Throwable tr) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (level == 2 || level == 3) {
            return;
        }
        throw new IllegalArgumentException("debug level " + level + " is requested but Paging only supports default logging for level 2 (VERBOSE) or level 3 (DEBUG)");
    }
}
