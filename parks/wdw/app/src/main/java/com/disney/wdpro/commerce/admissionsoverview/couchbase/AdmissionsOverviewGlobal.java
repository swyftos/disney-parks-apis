package com.disney.wdpro.commerce.admissionsoverview.couchbase;

import com.disney.wdpro.commerce_hybrid_ui.common.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.dash.dao.t;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u000e2\u00020\u0001:\u0005\n\u000b\f\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal;", "Ljava/io/Serializable;", "<init>", "()V", t.STRING_PROPERTY, "Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$Strings;", "getStrings", "()Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$Strings;", "setStrings", "(Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$Strings;)V", "Strings", "AdmissionOverview", "SignIn", "Hybrid", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionsOverviewGlobal implements Serializable {
    private static final long serialVersionUID = -1;

    @Nullable
    private Strings strings;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$AdmissionOverview;", "Ljava/io/Serializable;", "<init>", "()V", "signIn", "Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$SignIn;", "getSignIn", "()Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$SignIn;", "setSignIn", "(Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$SignIn;)V", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AdmissionOverview implements Serializable {
        private static final long serialVersionUID = -1;

        @Nullable
        private SignIn signIn;

        @Nullable
        public final SignIn getSignIn() {
            return this.signIn;
        }

        public final void setSignIn(@Nullable SignIn signIn) {
            this.signIn = signIn;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$Hybrid;", "Ljava/io/Serializable;", "<init>", "()V", CouchbaseResourceConstants.HybridConstants.LOADING, "", "getLoading", "()Ljava/lang/String;", "setLoading", "(Ljava/lang/String;)V", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Hybrid implements Serializable {
        private static final long serialVersionUID = -1;

        @Nullable
        private String loading;

        @Nullable
        public final String getLoading() {
            return this.loading;
        }

        public final void setLoading(@Nullable String str) {
            this.loading = str;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$SignIn;", "Ljava/io/Serializable;", "<init>", "()V", CheckoutCouchbaseConstants.DESCRIPTION, "", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", com.disney.wdpro.commercecheckout.ui.mvp.presenters.CouchbaseResourceConstants.PRICING_MODAL_ICON, "getIcon", "setIcon", "linkText", "getLinkText", "setLinkText", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SignIn implements Serializable {
        private static final long serialVersionUID = -1;

        @Nullable
        private String description;

        @Nullable
        private String icon;

        @Nullable
        private String linkText;

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final String getLinkText() {
            return this.linkText;
        }

        public final void setDescription(@Nullable String str) {
            this.description = str;
        }

        public final void setIcon(@Nullable String str) {
            this.icon = str;
        }

        public final void setLinkText(@Nullable String str) {
            this.linkText = str;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$Strings;", "Ljava/io/Serializable;", "<init>", "()V", "admissionOverview", "Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$AdmissionOverview;", "getAdmissionOverview", "()Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$AdmissionOverview;", "setAdmissionOverview", "(Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$AdmissionOverview;)V", "hybrid", "Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$Hybrid;", "getHybrid", "()Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$Hybrid;", "setHybrid", "(Lcom/disney/wdpro/commerce/admissionsoverview/couchbase/AdmissionsOverviewGlobal$Hybrid;)V", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Strings implements Serializable {
        private static final long serialVersionUID = -1;

        @Nullable
        private AdmissionOverview admissionOverview;

        @Nullable
        private Hybrid hybrid;

        @Nullable
        public final AdmissionOverview getAdmissionOverview() {
            return this.admissionOverview;
        }

        @Nullable
        public final Hybrid getHybrid() {
            return this.hybrid;
        }

        public final void setAdmissionOverview(@Nullable AdmissionOverview admissionOverview) {
            this.admissionOverview = admissionOverview;
        }

        public final void setHybrid(@Nullable Hybrid hybrid) {
            this.hybrid = hybrid;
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
