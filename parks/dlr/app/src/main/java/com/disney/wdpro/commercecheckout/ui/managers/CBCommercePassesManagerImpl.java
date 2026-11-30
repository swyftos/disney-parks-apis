package com.disney.wdpro.commercecheckout.ui.managers;

import com.disney.wdpro.commercecheckout.ui.couchbase.CommercePasses;
import com.disney.wdpro.commercecheckout.ui.couchbase.CommercePassesRepository;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/managers/CBCommercePassesManagerImpl;", "Lcom/disney/wdpro/commercecheckout/ui/managers/CBCommercePassesManager;", "commercePassesRepository", "Lcom/disney/wdpro/commercecheckout/ui/couchbase/CommercePassesRepository;", "<init>", "(Lcom/disney/wdpro/commercecheckout/ui/couchbase/CommercePassesRepository;)V", "getAddGuestString", "", "key", "Companion", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBCommercePassesManagerImpl implements CBCommercePassesManager {

    @NotNull
    private static final String DEFAULT_STRING = "";

    @NotNull
    private final CommercePassesRepository commercePassesRepository;

    public CBCommercePassesManagerImpl(@NotNull CommercePassesRepository commercePassesRepository) {
        Intrinsics.checkNotNullParameter(commercePassesRepository, "commercePassesRepository");
        this.commercePassesRepository = commercePassesRepository;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.managers.CBCommercePassesManager
    @NotNull
    public String getAddGuestString(@NotNull String key) {
        CommercePasses.Strings strings;
        Map<String, String> addGuest;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        CommercePasses commercePasses = (CommercePasses) CollectionsKt.firstOrNull(this.commercePassesRepository.getCommercePasses());
        return (commercePasses == null || (strings = commercePasses.getStrings()) == null || (addGuest = strings.getAddGuest()) == null || (orDefault = addGuest.getOrDefault(key, "")) == null) ? "" : orDefault;
    }
}
