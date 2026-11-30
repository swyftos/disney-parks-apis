package ep;

import fp.Breadcrumb;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lep/d;", StringUtils.EMPTY, "Lep/a;", "breadcrumbManager", "<init>", "(Lep/a;)V", "Lfp/a;", "breadcrumb", StringUtils.EMPTY, "a", "(Lfp/a;)V", "Lep/a;", StringUtils.EMPTY, "isFeatureEnabled", "Z", "()Z", "setFeatureEnabled", "(Z)V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class d {
    public static final int $stable = 8;

    @NotNull
    private final a breadcrumbManager;
    private boolean isFeatureEnabled;

    public d(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "breadcrumbManager");
        this.breadcrumbManager = aVar;
        this.isFeatureEnabled = true;
    }

    public final void a(@NotNull Breadcrumb breadcrumb) {
        Intrinsics.checkNotNullParameter(breadcrumb, "breadcrumb");
        if (this.isFeatureEnabled) {
            this.breadcrumbManager.a(breadcrumb);
        } else {
            breadcrumb.getName();
            Objects.toString(breadcrumb.a().get(Breadcrumb.MESSAGE_KEY));
        }
    }
}
