package fm;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.DeepLinkConfig;
import com.disney.wdpro.commons.deeplink.DeepLinkData;
import com.google.common.util.concurrent.i;
import java.util.concurrent.Future;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Singleton
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lfm/b;", "Lfm/a;", "Lcom/disney/wdpro/commons/deeplink/f;", "deepLinkConfig", "<init>", "(Lcom/disney/wdpro/commons/deeplink/f;)V", "Lcom/disney/wdpro/commons/deeplink/i;", "deepLinkData", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "a", "(Lcom/disney/wdpro/commons/deeplink/i;)Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/commons/deeplink/f;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {

    @NotNull
    private final DeepLinkConfig deepLinkConfig;

    @Inject
    public b(@NotNull DeepLinkConfig deepLinkConfig) {
        Intrinsics.checkNotNullParameter(deepLinkConfig, "deepLinkConfig");
        this.deepLinkConfig = deepLinkConfig;
    }

    @Override // fm.a
    @Nullable
    public Future<NavigationEntry<?>> a(@NotNull DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return i.e(this.deepLinkConfig.getNavigationEntry(deepLinkData.getUri()));
    }
}
