package vs;

import fp.Breadcrumb;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lbt/c;", StringUtils.EMPTY, Breadcrumb.MESSAGE_KEY, StringUtils.EMPTY, "a", "(Lbt/c;Ljava/lang/String;)V", "hawkeye-headless-agt_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final void a(@NotNull bt.c cVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(str, Breadcrumb.MESSAGE_KEY);
        cVar.a(new bt.b.DeviceLogRetrieval(str));
    }
}
