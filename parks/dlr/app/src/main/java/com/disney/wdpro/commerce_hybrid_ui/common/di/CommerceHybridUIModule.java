package com.disney.wdpro.commerce_hybrid_ui.common.di;

import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CBCommerceGlobalDAO;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager;
import com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManagerImpl;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/common/di/CommerceHybridUIModule;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobalRepository;", "provideCommerceGlobalRepository", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobalRepository;", "repository", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "provideGlobalResourceManager", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobalRepository;)Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CommerceHybridUIModule {
    @Singleton
    @NotNull
    public final CommerceGlobalRepository provideCommerceGlobalRepository(@Named("finderDB") @NotNull w database) {
        Intrinsics.checkNotNullParameter(database, "database");
        i iVarF = database.F(i.a.COMMERCE);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new CBCommerceGlobalDAO(database, iVarF);
    }

    @Singleton
    @NotNull
    public final GlobalResourceManager provideGlobalResourceManager(@Nullable CommerceGlobalRepository repository) {
        Intrinsics.checkNotNull(repository);
        return new GlobalResourceManagerImpl(repository);
    }
}
