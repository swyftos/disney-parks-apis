package com.disney.wdpro.commercecheckout.ui.couchbase;

import com.disney.wdpro.dash.g;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/couchbase/CommercePassesRepository;", "", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/commercecheckout/ui/couchbase/CommercePasses;", "getCommercePasses", "()Lcom/disney/wdpro/dash/g;", "commercePasses", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CommercePassesRepository {
    @NotNull
    g<CommercePasses> getCommercePasses();
}
