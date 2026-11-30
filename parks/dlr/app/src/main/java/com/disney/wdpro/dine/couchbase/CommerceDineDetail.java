package com.disney.wdpro.dine.couchbase;

import com.disney.wdpro.dash.dao.t;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dine/couchbase/CommerceDineDetail;", "Ljava/io/Serializable;", "<init>", "()V", t.STRING_PROPERTY, "Lcom/disney/wdpro/dine/couchbase/CommerceDineDetail$Strings;", "getStrings", "()Lcom/disney/wdpro/dine/couchbase/CommerceDineDetail$Strings;", "Strings", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CommerceDineDetail implements Serializable {

    @Nullable
    private final Strings strings;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u001f\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\u001f\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dine/couchbase/CommerceDineDetail$Strings;", "Ljava/io/Serializable;", "<init>", "()V", "callForAssistance", "", "", "getCallForAssistance", "()Ljava/util/Map;", "dineDetail", "getDineDetail", "unableToCancel", "getUnableToCancel", "unableToModify", "getUnableToModify", CBDineDetailConstants.UPDATE_PARTY, "getUpdateParty", "error", "getError", "cakeBanner", "getCakeBanner", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Strings implements Serializable {

        @Nullable
        private final Map<String, String> cakeBanner;

        @Nullable
        private final Map<String, String> callForAssistance;

        @JsonProperty(CBCommerceDineDetailDAO.DOC_ID)
        @Nullable
        private final Map<String, String> dineDetail;

        @Nullable
        private final Map<String, String> error;

        @Nullable
        private final Map<String, String> unableToCancel;

        @Nullable
        private final Map<String, String> unableToModify;

        @Nullable
        private final Map<String, String> updateParty;

        @Nullable
        public final Map<String, String> getCakeBanner() {
            return this.cakeBanner;
        }

        @Nullable
        public final Map<String, String> getCallForAssistance() {
            return this.callForAssistance;
        }

        @Nullable
        public final Map<String, String> getDineDetail() {
            return this.dineDetail;
        }

        @Nullable
        public final Map<String, String> getError() {
            return this.error;
        }

        @Nullable
        public final Map<String, String> getUnableToCancel() {
            return this.unableToCancel;
        }

        @Nullable
        public final Map<String, String> getUnableToModify() {
            return this.unableToModify;
        }

        @Nullable
        public final Map<String, String> getUpdateParty() {
            return this.updateParty;
        }
    }

    @Nullable
    public final Strings getStrings() {
        return this.strings;
    }
}
