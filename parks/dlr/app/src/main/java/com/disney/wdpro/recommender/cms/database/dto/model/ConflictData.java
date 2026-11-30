package com.disney.wdpro.recommender.cms.database.dto.model;

import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData;", "", "<init>", "()V", "analyticsTag", "", "getAnalyticsTag", "()Ljava/lang/String;", "setAnalyticsTag", "(Ljava/lang/String;)V", RecommenderThemerConstants.DESCRIPTION, "getDescription", "setDescription", "errorTitle", "getErrorTitle", "setErrorTitle", "errorDescription", "getErrorDescription", "setErrorDescription", "errorPrimaryCta", "getErrorPrimaryCta", "setErrorPrimaryCta", "errorPrimaryCtaDeeplink", "getErrorPrimaryCtaDeeplink", "setErrorPrimaryCtaDeeplink", "errorSecondaryCta", "getErrorSecondaryCta", "setErrorSecondaryCta", "errorSecondaryCtaDeeplink", "getErrorSecondaryCtaDeeplink", "setErrorSecondaryCtaDeeplink", "notEligibleMessage", "getNotEligibleMessage", "setNotEligibleMessage", "title", "getTitle", "setTitle", RecommenderThemerConstants.TYPE, "Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData$ConflictType;", "getType", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData$ConflictType;", "setType", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData$ConflictType;)V", "Companion", "ConflictType", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ConflictData {

    @NotNull
    public static final String KEY = "conflicts";

    @Nullable
    private ConflictType type;

    @NotNull
    private String analyticsTag = "";

    @NotNull
    private String description = "";

    @NotNull
    private String errorTitle = "";

    @NotNull
    private String errorDescription = "";

    @NotNull
    private String errorPrimaryCta = "";

    @NotNull
    private String errorPrimaryCtaDeeplink = "";

    @NotNull
    private String errorSecondaryCta = "";

    @NotNull
    private String errorSecondaryCtaDeeplink = "";

    @NotNull
    private String notEligibleMessage = "";

    @NotNull
    private String title = "";

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData$ConflictType;", "Ljava/io/Serializable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "NO_PARK_PASS", "NO_TICKET", "LOAD_ERROR", "INVALID_PARK_ADMISSION", "INVALID_PARK_PASS_TIME", "INVALID_PARK_TICKET", "NO_VALID_ENTITLEMENT", "STACKED_ENTITLEMENT", "NON_MODIFIABLE_ENTITLEMENT", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ConflictType implements Serializable {
        NO_PARK_PASS("NO_PARK_PASS"),
        NO_TICKET("NO_TICKET"),
        LOAD_ERROR("LOAD_ERROR"),
        INVALID_PARK_ADMISSION("INVALID_PARK_ADMISSION"),
        INVALID_PARK_PASS_TIME("INVALID_PARK_PASS_TIME"),
        INVALID_PARK_TICKET("INVALID_PARK_TICKET"),
        NO_VALID_ENTITLEMENT("NO_VALID_ENTITLEMENT"),
        STACKED_ENTITLEMENT("STACK_ENTITLEMENT"),
        NON_MODIFIABLE_ENTITLEMENT("NON_MODIFIABLE_ENTITLEMENT");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        ConflictType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<ConflictType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @NotNull
    public final String getAnalyticsTag() {
        return this.analyticsTag;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    @NotNull
    public final String getErrorPrimaryCta() {
        return this.errorPrimaryCta;
    }

    @NotNull
    public final String getErrorPrimaryCtaDeeplink() {
        return this.errorPrimaryCtaDeeplink;
    }

    @NotNull
    public final String getErrorSecondaryCta() {
        return this.errorSecondaryCta;
    }

    @NotNull
    public final String getErrorSecondaryCtaDeeplink() {
        return this.errorSecondaryCtaDeeplink;
    }

    @NotNull
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    @NotNull
    public final String getNotEligibleMessage() {
        return this.notEligibleMessage;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final ConflictType getType() {
        return this.type;
    }

    public final void setAnalyticsTag(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.analyticsTag = str;
    }

    public final void setDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setErrorDescription(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorDescription = str;
    }

    public final void setErrorPrimaryCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorPrimaryCta = str;
    }

    public final void setErrorPrimaryCtaDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorPrimaryCtaDeeplink = str;
    }

    public final void setErrorSecondaryCta(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorSecondaryCta = str;
    }

    public final void setErrorSecondaryCtaDeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorSecondaryCtaDeeplink = str;
    }

    public final void setErrorTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorTitle = str;
    }

    public final void setNotEligibleMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notEligibleMessage = str;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setType(@Nullable ConflictType conflictType) {
        this.type = conflictType;
    }
}
