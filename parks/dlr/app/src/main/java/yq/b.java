package yq;

import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lyq/b;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "SCAN_DEEP_LINK_ID", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    @NotNull
    public static final b INSTANCE = new b();

    @NotNull
    private static final String SCAN_DEEP_LINK_ID = "scanTab";

    private b() {
    }

    @NotNull
    public final String a() {
        return SCAN_DEEP_LINK_ID;
    }
}
