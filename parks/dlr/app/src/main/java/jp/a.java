package jp;

import com.disney.wdpro.analytics.k;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\u000e\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Ljp/a;", StringUtils.EMPTY, "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", StringUtils.EMPTY, "state", StringUtils.EMPTY, "data", StringUtils.EMPTY, "c", "(Ljava/lang/String;Ljava/util/Map;)V", "action", "b", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "a", "()Ljava/lang/String;", "tag", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class a {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    public a(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    @NotNull
    public abstract String a();

    public final void b(@NotNull String action, @NotNull Map<String, String> data) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, "data");
        Objects.toString(data);
        this.analyticsHelper.b(action, data);
    }

    public final void c(@NotNull String state, @NotNull Map<String, String> data) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(data, "data");
        Objects.toString(data);
        this.analyticsHelper.d(state, a(), data);
    }
}
