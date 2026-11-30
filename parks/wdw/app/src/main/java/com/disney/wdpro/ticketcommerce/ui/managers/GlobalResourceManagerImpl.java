package com.disney.wdpro.ticketcommerce.ui.managers;

import com.disney.wdpro.dash.g;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceGlobal;
import com.disney.wdpro.ticketcommerce.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/managers/GlobalResourceManagerImpl;", "Lcom/disney/wdpro/ticketcommerce/ui/managers/GlobalResourceManager;", "Lcom/disney/wdpro/ticketcommerce/couchbase/CommerceGlobalRepository;", "commerceGlobalRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/ticketcommerce/couchbase/CommerceGlobalRepository;Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/ticketcommerce/couchbase/CommerceGlobal$DfmSection;", "defaultDfmSection", "()Lcom/disney/wdpro/ticketcommerce/couchbase/CommerceGlobal$DfmSection;", "", "key", "getDfmSection", "(Ljava/lang/String;)Lcom/disney/wdpro/ticketcommerce/couchbase/CommerceGlobal$DfmSection;", "getHybridString", "(Ljava/lang/String;)Ljava/lang/String;", "getMinAppVersion", "", "isCmeReservationAvailabilityCalendarEnabled", "()Z", "Lcom/disney/wdpro/ticketcommerce/couchbase/CommerceGlobalRepository;", "Lcom/disney/wdpro/commons/utils/a;", "Companion", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GlobalResourceManagerImpl implements GlobalResourceManager {

    @NotNull
    private static final String DEFAULT_STRING = "";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final CommerceGlobalRepository commerceGlobalRepository;

    public GlobalResourceManagerImpl(@NotNull CommerceGlobalRepository commerceGlobalRepository, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(commerceGlobalRepository, "commerceGlobalRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.commerceGlobalRepository = commerceGlobalRepository;
        this.appVersionUtils = aVar;
    }

    private final CommerceGlobal.DfmSection defaultDfmSection() {
        CommerceGlobal.DfmSection dfmSection = new CommerceGlobal.DfmSection();
        dfmSection.setMessage("");
        dfmSection.setTitle("");
        dfmSection.setButtonText("");
        dfmSection.setIcon("");
        dfmSection.setUrl("");
        return dfmSection;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager
    @Nullable
    public CommerceGlobal.DfmSection getDfmSection(@NotNull String key) {
        CommerceGlobal.Strings strings;
        Map<String, CommerceGlobal.DfmSection> dfm;
        CommerceGlobal.DfmSection dfmSection;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceGlobal> commerceGlobal = this.commerceGlobalRepository.getCommerceGlobal();
        Intrinsics.checkNotNullExpressionValue(commerceGlobal, "getCommerceGlobal(...)");
        CommerceGlobal commerceGlobal2 = (CommerceGlobal) CollectionsKt.firstOrNull(commerceGlobal);
        return (commerceGlobal2 == null || (strings = commerceGlobal2.getStrings()) == null || (dfm = strings.getDfm()) == null || (dfmSection = dfm.get(key)) == null) ? defaultDfmSection() : dfmSection;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager
    @NotNull
    public String getHybridString(@NotNull String key) {
        CommerceGlobal.Strings strings;
        Map<String, String> hybrid;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceGlobal> commerceGlobal = this.commerceGlobalRepository.getCommerceGlobal();
        Intrinsics.checkNotNullExpressionValue(commerceGlobal, "getCommerceGlobal(...)");
        CommerceGlobal commerceGlobal2 = (CommerceGlobal) CollectionsKt.firstOrNull(commerceGlobal);
        return (commerceGlobal2 == null || (strings = commerceGlobal2.getStrings()) == null || (hybrid = strings.getHybrid()) == null || (orDefault = hybrid.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager
    @NotNull
    public String getMinAppVersion(@NotNull String key) {
        CommerceGlobal.Config config;
        Map<String, String> minAppVersions;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceGlobal> commerceGlobal = this.commerceGlobalRepository.getCommerceGlobal();
        Intrinsics.checkNotNullExpressionValue(commerceGlobal, "getCommerceGlobal(...)");
        CommerceGlobal commerceGlobal2 = (CommerceGlobal) CollectionsKt.firstOrNull(commerceGlobal);
        return (commerceGlobal2 == null || (config = commerceGlobal2.getConfig()) == null || (minAppVersions = config.getMinAppVersions()) == null || (orDefault = minAppVersions.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.managers.GlobalResourceManager
    public boolean isCmeReservationAvailabilityCalendarEnabled() {
        return this.appVersionUtils.b(getMinAppVersion(CouchbaseResourceConstants.CME_RESERVATION_AVAILABILITY_CALENDAR), false);
    }
}
