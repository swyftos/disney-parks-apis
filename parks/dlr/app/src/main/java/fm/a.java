package fm;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.deeplink.DeepLinkData;
import com.disney.wdpro.midichlorian.annotations.Async;
import java.util.concurrent.Future;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lfm/a;", "", "Lcom/disney/wdpro/commons/deeplink/i;", "deepLinkData", "Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "a", "(Lcom/disney/wdpro/commons/deeplink/i;)Ljava/util/concurrent/Future;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @Async
    @Nullable
    Future<NavigationEntry<?>> a(@NotNull DeepLinkData deepLinkData);
}
