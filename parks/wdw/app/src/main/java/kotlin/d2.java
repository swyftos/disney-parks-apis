package kotlin;

import android.net.Uri;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "uriString", "Landroid/net/Uri;", "Landroidx/navigation/NavUri;", "a", "(Ljava/lang/String;)Landroid/net/Uri;", "navigation-common_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d2 {
    @NotNull
    public static final Uri a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "uriString");
        return e2.a.d(str);
    }
}
