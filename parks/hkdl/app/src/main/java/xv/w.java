package xv;

import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lxv/w;", "", "<init>", "()V", "", "Lv10/u;", "a", "()Ljava/util/List;", "Lxv/c7;", "provider", "Lcom/disney/wdpro/commons/deeplink/x;", "b", "(Lxv/c7;)Lcom/disney/wdpro/commons/deeplink/x;", "Lv10/a;", "branchIoConfigHelper", "Lv10/w;", "d", "(Lv10/a;)Lv10/w;", "Lv10/f;", "branchIoDeepLinkProcessor", "Lv10/v;", "c", "(Lv10/f;)Lv10/v;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class w {
    @Singleton
    public final List<v10.u> a() {
        return CollectionsKt.emptyList();
    }

    @Singleton
    @Named("default_deep_link_navigation_provider")
    public final com.disney.wdpro.commons.deeplink.x b(c7 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return provider;
    }

    @Singleton
    public final v10.v c(v10.f branchIoDeepLinkProcessor) {
        Intrinsics.checkNotNullParameter(branchIoDeepLinkProcessor, "branchIoDeepLinkProcessor");
        return branchIoDeepLinkProcessor;
    }

    @Singleton
    public final v10.w d(v10.a branchIoConfigHelper) {
        Intrinsics.checkNotNullParameter(branchIoConfigHelper, "branchIoConfigHelper");
        return branchIoConfigHelper;
    }
}
