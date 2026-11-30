package com.disney.wdpro.dine.service.manager.cms;

import com.disney.wdpro.dine.couchbase.CommerceGlobalRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/dine/service/manager/cms/GlobalResourceManagerImpl;", "Lcom/disney/wdpro/dine/service/manager/cms/GlobalResourceManager;", "commerceGlobalRepository", "Lcom/disney/wdpro/dine/couchbase/CommerceGlobalRepository;", "<init>", "(Lcom/disney/wdpro/dine/couchbase/CommerceGlobalRepository;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GlobalResourceManagerImpl implements GlobalResourceManager {

    @NotNull
    private final CommerceGlobalRepository commerceGlobalRepository;

    public GlobalResourceManagerImpl(@NotNull CommerceGlobalRepository commerceGlobalRepository) {
        Intrinsics.checkNotNullParameter(commerceGlobalRepository, "commerceGlobalRepository");
        this.commerceGlobalRepository = commerceGlobalRepository;
    }
}
