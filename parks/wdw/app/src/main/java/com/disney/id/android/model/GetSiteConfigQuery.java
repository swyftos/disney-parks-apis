package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/model/GetSiteConfigQuery;", C4Constants.LogDomain.DEFAULT, "input", "Lcom/disney/id/android/model/GetSiteConfigInput;", "<init>", "(Lcom/disney/id/android/model/GetSiteConfigInput;)V", "getInput", "()Lcom/disney/id/android/model/GetSiteConfigInput;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GetSiteConfigQuery {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String SITE_CONFIG_QUERY = "query getSiteConfig($input: GetSiteConfigInput!) {\n          getSiteConfig(input: $input) {\n            compliance {\n              defaultAgeBand\n              ageBands\n            }\n            legal {\n              ADULT {\n                disclosures {\n                  disclosureCode\n                  requiresActiveConsent\n                  requiresActiveReview\n                  canBeDeferred\n                  sortingTag\n                  ruleType\n                  documents\n                  content {\n                    text\n                    links\n                  }\n                }\n              }\n              TEEN {\n                disclosures {\n                  disclosureCode\n                  requiresActiveConsent\n                  requiresActiveReview\n                  canBeDeferred\n                  sortingTag\n                  ruleType\n                  documents\n                }\n              }\n              CHILD {\n                disclosures {\n                  disclosureCode\n                  requiresActiveConsent\n                  requiresActiveReview\n                  canBeDeferred\n                  sortingTag\n                  ruleType\n                  documents\n                }\n              }\n            }\n            newsletters {\n              ADULT\n              TEEN\n              CHILD\n            }\n            uiConfig\n            security {\n              reCAPTCHA {\n                enabled\n                siteKey\n              }\n            }\n          }\n        }";

    @SerializedName("input")
    @NotNull
    private final GetSiteConfigInput input;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/id/android/model/GetSiteConfigQuery$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "SITE_CONFIG_QUERY", C4Constants.LogDomain.DEFAULT, "build", "Lcom/disney/id/android/model/GraphQuery;", "Lcom/disney/id/android/model/GetSiteConfigQuery;", "countryCode", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GraphQuery<GetSiteConfigQuery> build(@Nullable String countryCode) {
            return new GraphQuery<>(GetSiteConfigQuery.SITE_CONFIG_QUERY, new GetSiteConfigQuery(new GetSiteConfigInput(countryCode)));
        }

        private Companion() {
        }
    }

    public GetSiteConfigQuery(@NotNull GetSiteConfigInput getSiteConfigInput) {
        Intrinsics.checkNotNullParameter(getSiteConfigInput, "input");
        this.input = getSiteConfigInput;
    }

    public static /* synthetic */ GetSiteConfigQuery copy$default(GetSiteConfigQuery getSiteConfigQuery, GetSiteConfigInput getSiteConfigInput, int i, Object obj) {
        if ((i & 1) != 0) {
            getSiteConfigInput = getSiteConfigQuery.input;
        }
        return getSiteConfigQuery.copy(getSiteConfigInput);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GetSiteConfigInput getInput() {
        return this.input;
    }

    @NotNull
    public final GetSiteConfigQuery copy(@NotNull GetSiteConfigInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new GetSiteConfigQuery(input);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetSiteConfigQuery) && Intrinsics.areEqual(this.input, ((GetSiteConfigQuery) other).input);
    }

    @NotNull
    public final GetSiteConfigInput getInput() {
        return this.input;
    }

    public int hashCode() {
        return this.input.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetSiteConfigQuery(input=" + this.input + ")";
    }
}
