package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001a\u0010\u001c\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001a\u0010\u001f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryConflictTypeData;", "", "<init>", "()V", "conflictType", "", "getConflictType", "()Ljava/lang/String;", "setConflictType", "(Ljava/lang/String;)V", "conflictIcon", "getConflictIcon", "setConflictIcon", "conflictIconColor", "getConflictIconColor", "setConflictIconColor", "conflictIconBackgroundColor", "getConflictIconBackgroundColor", "setConflictIconBackgroundColor", "conflictMessageAlt", "getConflictMessageAlt", "setConflictMessageAlt", "conflictMessage", "getConflictMessage", "setConflictMessage", "conflictCTAMessage", "getConflictCTAMessage", "setConflictCTAMessage", "conflictCTADeeplink", "getConflictCTADeeplink", "setConflictCTADeeplink", "conflictCTAPhoneNumber", "getConflictCTAPhoneNumber", "setConflictCTAPhoneNumber", "showConflictHeader", "", "getShowConflictHeader", "()Z", "setShowConflictHeader", "(Z)V", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class ItineraryConflictTypeData {

    @NotNull
    public static final String KEY = "conflictTypes";
    private boolean showConflictHeader;

    @NotNull
    private String conflictType = "";

    @NotNull
    private String conflictIcon = "";

    @NotNull
    private String conflictIconColor = "";

    @NotNull
    private String conflictIconBackgroundColor = "";

    @NotNull
    private String conflictMessageAlt = "";

    @NotNull
    private String conflictMessage = "";

    @NotNull
    private String conflictCTAMessage = "";

    @NotNull
    private String conflictCTADeeplink = "";

    @NotNull
    private String conflictCTAPhoneNumber = "";

    @NotNull
    public final String getConflictCTADeeplink() {
        return this.conflictCTADeeplink;
    }

    @NotNull
    public final String getConflictCTAMessage() {
        return this.conflictCTAMessage;
    }

    @NotNull
    public final String getConflictCTAPhoneNumber() {
        return this.conflictCTAPhoneNumber;
    }

    @NotNull
    public final String getConflictIcon() {
        return this.conflictIcon;
    }

    @NotNull
    public final String getConflictIconBackgroundColor() {
        return this.conflictIconBackgroundColor;
    }

    @NotNull
    public final String getConflictIconColor() {
        return this.conflictIconColor;
    }

    @NotNull
    public final String getConflictMessage() {
        return this.conflictMessage;
    }

    @NotNull
    public final String getConflictMessageAlt() {
        return this.conflictMessageAlt;
    }

    @NotNull
    public final String getConflictType() {
        return this.conflictType;
    }

    public final boolean getShowConflictHeader() {
        return this.showConflictHeader;
    }

    public final void setConflictCTADeeplink(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conflictCTADeeplink = str;
    }

    public final void setConflictCTAMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conflictCTAMessage = str;
    }

    public final void setConflictCTAPhoneNumber(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conflictCTAPhoneNumber = str;
    }

    public final void setConflictIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conflictIcon = str;
    }

    public final void setConflictIconBackgroundColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conflictIconBackgroundColor = str;
    }

    public final void setConflictIconColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conflictIconColor = str;
    }

    public final void setConflictMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conflictMessage = str;
    }

    public final void setConflictMessageAlt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conflictMessageAlt = str;
    }

    public final void setConflictType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conflictType = str;
    }

    public final void setShowConflictHeader(boolean z) {
        this.showConflictHeader = z;
    }
}
