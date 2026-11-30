package com.disney.wdpro.commerce_hybrid_ui.common.managers;

import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CommerceGlobal;
import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CommerceGlobalRepository;
import com.disney.wdpro.dash.g;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManagerImpl;", "Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "commerceGlobalRepository", "Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobalRepository;", "<init>", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobalRepository;)V", "getDfmSection", "Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobal$DfmSection;", "key", "", "defaultDfmSection", "getHybridText", "getHelpDeskNumber", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GlobalResourceManagerImpl implements GlobalResourceManager {

    @NotNull
    private static final String DEFAULT_STRING = "";

    @NotNull
    private final CommerceGlobalRepository commerceGlobalRepository;

    public GlobalResourceManagerImpl(@NotNull CommerceGlobalRepository commerceGlobalRepository) {
        Intrinsics.checkNotNullParameter(commerceGlobalRepository, "commerceGlobalRepository");
        this.commerceGlobalRepository = commerceGlobalRepository;
    }

    private final CommerceGlobal.DfmSection defaultDfmSection() {
        CommerceGlobal.DfmSection dfmSection = new CommerceGlobal.DfmSection();
        dfmSection.setButtonText("");
        dfmSection.setIcon("");
        dfmSection.setMessage("");
        dfmSection.setTitle("");
        dfmSection.setUrl("");
        return dfmSection;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager
    @NotNull
    public CommerceGlobal.DfmSection getDfmSection(@NotNull String key) {
        CommerceGlobal commerceGlobal;
        CommerceGlobal.Strings strings;
        Map<String, CommerceGlobal.DfmSection> dfm;
        CommerceGlobal.DfmSection dfmSection;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceGlobal> commerceGlobal2 = this.commerceGlobalRepository.getCommerceGlobal();
        return (commerceGlobal2 == null || (commerceGlobal = (CommerceGlobal) CollectionsKt.firstOrNull(commerceGlobal2)) == null || (strings = commerceGlobal.getStrings()) == null || (dfm = strings.getDfm()) == null || (dfmSection = dfm.get(key)) == null) ? defaultDfmSection() : dfmSection;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager
    @NotNull
    public String getHelpDeskNumber(@NotNull String key) {
        CommerceGlobal commerceGlobal;
        CommerceGlobal.Strings strings;
        Map<String, String> helpDeskNumbers;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceGlobal> commerceGlobal2 = this.commerceGlobalRepository.getCommerceGlobal();
        return (commerceGlobal2 == null || (commerceGlobal = (CommerceGlobal) CollectionsKt.firstOrNull(commerceGlobal2)) == null || (strings = commerceGlobal.getStrings()) == null || (helpDeskNumbers = strings.getHelpDeskNumbers()) == null || (orDefault = helpDeskNumbers.getOrDefault(key, "")) == null) ? "" : orDefault;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.common.managers.GlobalResourceManager
    @NotNull
    public String getHybridText(@NotNull String key) {
        CommerceGlobal commerceGlobal;
        CommerceGlobal.Strings strings;
        Map<String, String> hybrid;
        String orDefault;
        Intrinsics.checkNotNullParameter(key, "key");
        g<CommerceGlobal> commerceGlobal2 = this.commerceGlobalRepository.getCommerceGlobal();
        return (commerceGlobal2 == null || (commerceGlobal = (CommerceGlobal) CollectionsKt.firstOrNull(commerceGlobal2)) == null || (strings = commerceGlobal.getStrings()) == null || (hybrid = strings.getHybrid()) == null || (orDefault = hybrid.getOrDefault(key, "")) == null) ? "" : orDefault;
    }
}
