package com.disney.wdpro.secommerce.couchbase;

import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/secommerce/couchbase/CommerceSpecialEvents;", "Ljava/io/Serializable;", "<init>", "()V", "strings", "Lcom/disney/wdpro/secommerce/couchbase/CommerceSpecialEvents$Strings;", "getStrings", "()Lcom/disney/wdpro/secommerce/couchbase/CommerceSpecialEvents$Strings;", "Strings", "se-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CommerceSpecialEvents implements Serializable {

    @Nullable
    private final Strings strings;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u001f\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/secommerce/couchbase/CommerceSpecialEvents$Strings;", "Ljava/io/Serializable;", "<init>", "()V", "landing", "", "", "getLanding", "()Ljava/util/Map;", "loading", "getLoading", "affiliation", "getAffiliation", "brick", "getBrick", "config", "Ljava/lang/Object;", "getConfig", "error", "getError", "se-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Strings implements Serializable {

        @Nullable
        private final Map<String, String> affiliation;

        @Nullable
        private final Map<String, String> brick;

        @Nullable
        private final Map<String, Object> config;

        @Nullable
        private final Map<String, String> error;

        @Nullable
        private final Map<String, String> landing;

        @Nullable
        private final Map<String, String> loading;

        @Nullable
        public final Map<String, String> getAffiliation() {
            return this.affiliation;
        }

        @Nullable
        public final Map<String, String> getBrick() {
            return this.brick;
        }

        @Nullable
        public final Map<String, Object> getConfig() {
            return this.config;
        }

        @Nullable
        public final Map<String, String> getError() {
            return this.error;
        }

        @Nullable
        public final Map<String, String> getLanding() {
            return this.landing;
        }

        @Nullable
        public final Map<String, String> getLoading() {
            return this.loading;
        }
    }

    @Nullable
    public final Strings getStrings() {
        return this.strings;
    }
}
