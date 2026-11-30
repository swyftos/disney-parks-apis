package com.disney.wdpro.commerce_hybrid_ui.common.couchbase;

import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.dash.dao.t;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \f2\u00020\u0001:\u0003\n\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobal;", "Ljava/io/Serializable;", "<init>", "()V", t.STRING_PROPERTY, "Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobal$Strings;", "getStrings", "()Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobal$Strings;", "setStrings", "(Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobal$Strings;)V", "Strings", "DfmSection", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CommerceGlobal implements Serializable {
    private static final long serialVersionUID = -1;

    @Nullable
    private Strings strings;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobal$DfmSection;", "Ljava/io/Serializable;", "<init>", "()V", "buttonText", "", "getButtonText", "()Ljava/lang/String;", "setButtonText", "(Ljava/lang/String;)V", com.disney.wdpro.commercecheckout.ui.mvp.presenters.CouchbaseResourceConstants.PRICING_MODAL_ICON, "getIcon", "setIcon", "message", "getMessage", "setMessage", CheckoutCouchbaseConstants.TITLE, "getTitle", "setTitle", "url", "getUrl", "setUrl", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DfmSection implements Serializable {

        @Nullable
        private String buttonText;

        @Nullable
        private String icon;

        @Nullable
        private String message;

        @Nullable
        private String title;

        @Nullable
        private String url;

        @Nullable
        public final String getButtonText() {
            return this.buttonText;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public final void setButtonText(@Nullable String str) {
            this.buttonText = str;
        }

        public final void setIcon(@Nullable String str) {
            this.icon = str;
        }

        public final void setMessage(@Nullable String str) {
            this.message = str;
        }

        public final void setTitle(@Nullable String str) {
            this.title = str;
        }

        public final void setUrl(@Nullable String str) {
            this.url = str;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR(\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobal$Strings;", "Ljava/io/Serializable;", "<init>", "()V", "dfm", "", "", "Lcom/disney/wdpro/commerce_hybrid_ui/common/couchbase/CommerceGlobal$DfmSection;", "getDfm", "()Ljava/util/Map;", "setDfm", "(Ljava/util/Map;)V", "hybrid", "getHybrid", "setHybrid", "helpDeskNumbers", "getHelpDeskNumbers", "setHelpDeskNumbers", "Companion", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Strings implements Serializable {
        private static final long serialVersionUID = -1;

        @Nullable
        private Map<String, DfmSection> dfm;

        @Nullable
        private Map<String, String> helpDeskNumbers;

        @Nullable
        private Map<String, String> hybrid;

        @Nullable
        public final Map<String, DfmSection> getDfm() {
            return this.dfm;
        }

        @Nullable
        public final Map<String, String> getHelpDeskNumbers() {
            return this.helpDeskNumbers;
        }

        @Nullable
        public final Map<String, String> getHybrid() {
            return this.hybrid;
        }

        public final void setDfm(@Nullable Map<String, DfmSection> map) {
            this.dfm = map;
        }

        public final void setHelpDeskNumbers(@Nullable Map<String, String> map) {
            this.helpDeskNumbers = map;
        }

        public final void setHybrid(@Nullable Map<String, String> map) {
            this.hybrid = map;
        }
    }

    @Nullable
    public final Strings getStrings() {
        return this.strings;
    }

    public final void setStrings(@Nullable Strings strings) {
        this.strings = strings;
    }
}
