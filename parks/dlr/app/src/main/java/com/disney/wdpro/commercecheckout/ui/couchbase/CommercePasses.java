package com.disney.wdpro.commercecheckout.ui.couchbase;

import com.disney.wdpro.dash.dao.t;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/couchbase/CommercePasses;", "Ljava/io/Serializable;", "<init>", "()V", t.STRING_PROPERTY, "Lcom/disney/wdpro/commercecheckout/ui/couchbase/CommercePasses$Strings;", "getStrings", "()Lcom/disney/wdpro/commercecheckout/ui/couchbase/CommercePasses$Strings;", "Strings", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CommercePasses implements Serializable {

    @Nullable
    private final Strings strings;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/couchbase/CommercePasses$Strings;", "Ljava/io/Serializable;", "<init>", "()V", "addGuest", "", "", "getAddGuest", "()Ljava/util/Map;", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Strings implements Serializable {

        @Nullable
        private final Map<String, String> addGuest;

        @Nullable
        public final Map<String, String> getAddGuest() {
            return this.addGuest;
        }
    }

    @Nullable
    public final Strings getStrings() {
        return this.strings;
    }
}
