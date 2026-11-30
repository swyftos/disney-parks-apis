package com.disney.wdpro.commerce_hybrid_ui.common.managers;

import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CommerceGlobal;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/common/managers/GlobalResourceManager;", "", "getDfmSection", "Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobal$DfmSection;", "key", "", "getHelpDeskNumber", "getHybridText", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface GlobalResourceManager {
    @NotNull
    CommerceGlobal.DfmSection getDfmSection(@NotNull String key);

    @NotNull
    String getHelpDeskNumber(@NotNull String key);

    @NotNull
    String getHybridText(@NotNull String key);
}
