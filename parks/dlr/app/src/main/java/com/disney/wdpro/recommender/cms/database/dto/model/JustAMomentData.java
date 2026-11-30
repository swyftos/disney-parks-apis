package com.disney.wdpro.recommender.cms.database.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b*\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001a\u0010\u001a\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u001a\u0010\u001d\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010R\u001a\u0010 \u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010\u0010R\u001a\u0010#\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010\u0010R\u001a\u0010&\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010\u0010R\u001a\u0010)\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u000e\"\u0004\b+\u0010\u0010R\u001a\u0010,\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u000e\"\u0004\b.\u0010\u0010R\u001a\u0010/\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u000e\"\u0004\b1\u0010\u0010R\u001a\u00102\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u000e\"\u0004\b4\u0010\u0010¨\u00066"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/JustAMomentData;", "", "<init>", "()V", "conflicts", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData;", "getConflicts", "()Ljava/util/List;", "setConflicts", "(Ljava/util/List;)V", "screenTitle", "", "getScreenTitle", "()Ljava/lang/String;", "setScreenTitle", "(Ljava/lang/String;)V", "confirmTitle", "getConfirmTitle", "setConfirmTitle", "confirmYes", "getConfirmYes", "setConfirmYes", "confirmNo", "getConfirmNo", "setConfirmNo", "removeFromPartyButton", "getRemoveFromPartyButton", "setRemoveFromPartyButton", "removeFromPartyButtonAccessibility", "getRemoveFromPartyButtonAccessibility", "setRemoveFromPartyButtonAccessibility", "allSetHeader", "getAllSetHeader", "setAllSetHeader", "allSetIcon", "getAllSetIcon", "setAllSetIcon", "allSetIconColor", "getAllSetIconColor", "setAllSetIconColor", "conflictIcon", "getConflictIcon", "setConflictIcon", "conflictIconColor", "getConflictIconColor", "setConflictIconColor", "validatePartyErrorMessage", "getValidatePartyErrorMessage", "setValidatePartyErrorMessage", "validatePartyErrorTitle", "getValidatePartyErrorTitle", "setValidatePartyErrorTitle", "Companion", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class JustAMomentData {

    @NotNull
    public static final String KEY = "justAMomentScreen";

    @NotNull
    private List<ConflictData> conflicts = CollectionsKt.emptyList();

    @NotNull
    private String screenTitle = "";

    @NotNull
    private String confirmTitle = "";

    @NotNull
    private String confirmYes = "";

    @NotNull
    private String confirmNo = "";

    @NotNull
    private String removeFromPartyButton = "";

    @NotNull
    private String removeFromPartyButtonAccessibility = "";

    @NotNull
    private String allSetHeader = "";

    @NotNull
    private String allSetIcon = "";

    @NotNull
    private String allSetIconColor = "";

    @NotNull
    private String conflictIcon = "";

    @NotNull
    private String conflictIconColor = "";

    @NotNull
    private String validatePartyErrorMessage = "";

    @NotNull
    private String validatePartyErrorTitle = "";

    @NotNull
    public final String getAllSetHeader() {
        return this.allSetHeader;
    }

    @NotNull
    public final String getAllSetIcon() {
        return this.allSetIcon;
    }

    @NotNull
    public final String getAllSetIconColor() {
        return this.allSetIconColor;
    }

    @NotNull
    public final String getConfirmNo() {
        return this.confirmNo;
    }

    @NotNull
    public final String getConfirmTitle() {
        return this.confirmTitle;
    }

    @NotNull
    public final String getConfirmYes() {
        return this.confirmYes;
    }

    @NotNull
    public final String getConflictIcon() {
        return this.conflictIcon;
    }

    @NotNull
    public final String getConflictIconColor() {
        return this.conflictIconColor;
    }

    @NotNull
    public final List<ConflictData> getConflicts() {
        return this.conflicts;
    }

    @NotNull
    public final String getRemoveFromPartyButton() {
        return this.removeFromPartyButton;
    }

    @NotNull
    public final String getRemoveFromPartyButtonAccessibility() {
        return this.removeFromPartyButtonAccessibility;
    }

    @NotNull
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getValidatePartyErrorMessage() {
        return this.validatePartyErrorMessage;
    }

    @NotNull
    public final String getValidatePartyErrorTitle() {
        return this.validatePartyErrorTitle;
    }

    public final void setAllSetHeader(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.allSetHeader = str;
    }

    public final void setAllSetIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.allSetIcon = str;
    }

    public final void setAllSetIconColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.allSetIconColor = str;
    }

    public final void setConfirmNo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.confirmNo = str;
    }

    public final void setConfirmTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.confirmTitle = str;
    }

    public final void setConfirmYes(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.confirmYes = str;
    }

    public final void setConflictIcon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conflictIcon = str;
    }

    public final void setConflictIconColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conflictIconColor = str;
    }

    public final void setConflicts(@NotNull List<ConflictData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.conflicts = list;
    }

    public final void setRemoveFromPartyButton(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.removeFromPartyButton = str;
    }

    public final void setRemoveFromPartyButtonAccessibility(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.removeFromPartyButtonAccessibility = str;
    }

    public final void setScreenTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenTitle = str;
    }

    public final void setValidatePartyErrorMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validatePartyErrorMessage = str;
    }

    public final void setValidatePartyErrorTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validatePartyErrorTitle = str;
    }
}
