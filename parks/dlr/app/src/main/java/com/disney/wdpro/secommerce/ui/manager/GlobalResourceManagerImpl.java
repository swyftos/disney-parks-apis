package com.disney.wdpro.secommerce.ui.manager;

import com.disney.wdpro.dash.g;
import com.disney.wdpro.secommerce.couchbase.CommerceGlobal;
import com.disney.wdpro.secommerce.couchbase.CommerceGlobalRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/secommerce/ui/manager/GlobalResourceManagerImpl;", "Lcom/disney/wdpro/secommerce/ui/manager/GlobalResourceManager;", "commerceGlobalRepository", "Lcom/disney/wdpro/secommerce/couchbase/CommerceGlobalRepository;", "<init>", "(Lcom/disney/wdpro/secommerce/couchbase/CommerceGlobalRepository;)V", "getAllowedResortsListConfig", "", "Lcom/disney/wdpro/secommerce/couchbase/CommerceGlobal$ResortId;", "getDfmSpecialEventsText", "", "key", "se-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GlobalResourceManagerImpl implements GlobalResourceManager {

    @NotNull
    private final CommerceGlobalRepository commerceGlobalRepository;

    public GlobalResourceManagerImpl(@NotNull CommerceGlobalRepository commerceGlobalRepository) {
        Intrinsics.checkNotNullParameter(commerceGlobalRepository, "commerceGlobalRepository");
        this.commerceGlobalRepository = commerceGlobalRepository;
    }

    @Override // com.disney.wdpro.secommerce.ui.manager.GlobalResourceManager
    @NotNull
    public List<CommerceGlobal.ResortId> getAllowedResortsListConfig() {
        CommerceGlobal.Configurations config;
        List<CommerceGlobal.ResortId> allowedResortsList;
        g<CommerceGlobal> commerceGlobal = this.commerceGlobalRepository.getCommerceGlobal();
        Intrinsics.checkNotNullExpressionValue(commerceGlobal, "getCommerceGlobal(...)");
        CommerceGlobal commerceGlobal2 = (CommerceGlobal) CollectionsKt.firstOrNull(commerceGlobal);
        return (commerceGlobal2 == null || (config = commerceGlobal2.getConfig()) == null || (allowedResortsList = config.getAllowedResortsList()) == null) ? new ArrayList() : allowedResortsList;
    }

    @Override // com.disney.wdpro.secommerce.ui.manager.GlobalResourceManager
    @NotNull
    public String getDfmSpecialEventsText(@NotNull String key) {
        CommerceGlobal.Strings strings;
        CommerceGlobal.Dfm dfm;
        Map<String, String> specialEvents;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceGlobal> commerceGlobal = this.commerceGlobalRepository.getCommerceGlobal();
        Intrinsics.checkNotNullExpressionValue(commerceGlobal, "getCommerceGlobal(...)");
        CommerceGlobal commerceGlobal2 = (CommerceGlobal) CollectionsKt.firstOrNull(commerceGlobal);
        return (commerceGlobal2 == null || (strings = commerceGlobal2.getStrings()) == null || (dfm = strings.getDfm()) == null || (specialEvents = dfm.getSpecialEvents()) == null || (orDefault = specialEvents.getOrDefault(key, "")) == null) ? "" : orDefault;
    }
}
