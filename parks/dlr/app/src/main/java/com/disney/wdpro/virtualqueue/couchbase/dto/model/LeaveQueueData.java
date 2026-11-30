package com.disney.wdpro.virtualqueue.couchbase.dto.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b?\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001CB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\tR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0007\"\u0004\b!\u0010\tR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\tR\u001c\u0010%\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0007\"\u0004\b'\u0010\tR\u001c\u0010(\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0007\"\u0004\b*\u0010\tR\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0007\"\u0004\b6\u0010\tR\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0007\"\u0004\b9\u0010\tR\u001c\u0010:\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0007\"\u0004\b<\u0010\tR\u001c\u0010=\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0007\"\u0004\b?\u0010\tR\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\t¨\u0006D"}, d2 = {"Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/LeaveQueueData;", "", "<init>", "()V", "anonymousCancelPartyCta", "", "getAnonymousCancelPartyCta", "()Ljava/lang/String;", "setAnonymousCancelPartyCta", "(Ljava/lang/String;)V", "anonymousConfirmationCancel", "getAnonymousConfirmationCancel", "setAnonymousConfirmationCancel", "anonymousConfirmationDetail", "getAnonymousConfirmationDetail", "setAnonymousConfirmationDetail", "anonymousConfirmationRemove", "getAnonymousConfirmationRemove", "setAnonymousConfirmationRemove", "anonymousConfirmationTitle", "getAnonymousConfirmationTitle", "setAnonymousConfirmationTitle", "anonymousPartySize", "getAnonymousPartySize", "setAnonymousPartySize", "anonymousUpdatePartyCta", "getAnonymousUpdatePartyCta", "setAnonymousUpdatePartyCta", "anonymousUpdatePartyDetail", "getAnonymousUpdatePartyDetail", "setAnonymousUpdatePartyDetail", "anonymousUpdatePartyTitle", "getAnonymousUpdatePartyTitle", "setAnonymousUpdatePartyTitle", "confirmationCancel", "getConfirmationCancel", "setConfirmationCancel", "confirmationDetail", "getConfirmationDetail", "setConfirmationDetail", "confirmationRemove", "getConfirmationRemove", "setConfirmationRemove", "confirmationTitle", "getConfirmationTitle", "setConfirmationTitle", "confirmationTitlePlural", "getConfirmationTitlePlural", "setConfirmationTitlePlural", DetailData.KEY, "getDetail", "setDetail", "header", "getHeader", "setHeader", "keepGuestsHeader", "getKeepGuestsHeader", "setKeepGuestsHeader", "loading", "getLoading", "setLoading", "mainCta", "getMainCta", "setMainCta", "removeGuestsHeader", "getRemoveGuestsHeader", "setRemoveGuestsHeader", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class LeaveQueueData {

    @NotNull
    public static final String KEY = "leaveQueue";

    @Nullable
    private String anonymousCancelPartyCta;

    @Nullable
    private String anonymousConfirmationCancel;

    @Nullable
    private String anonymousConfirmationDetail;

    @Nullable
    private String anonymousConfirmationRemove;

    @Nullable
    private String anonymousConfirmationTitle;

    @Nullable
    private String anonymousPartySize;

    @Nullable
    private String anonymousUpdatePartyCta;

    @Nullable
    private String anonymousUpdatePartyDetail;

    @Nullable
    private String anonymousUpdatePartyTitle;

    @Nullable
    private String confirmationCancel;

    @Nullable
    private String confirmationDetail;

    @Nullable
    private String confirmationRemove;

    @Nullable
    private String confirmationTitle;

    @Nullable
    private String confirmationTitlePlural;

    @Nullable
    private String detail;

    @Nullable
    private String header;

    @Nullable
    private String keepGuestsHeader;

    @Nullable
    private String loading;

    @Nullable
    private String mainCta;

    @Nullable
    private String removeGuestsHeader;
    public static final int $stable = 8;

    @Nullable
    public final String getAnonymousCancelPartyCta() {
        return this.anonymousCancelPartyCta;
    }

    @Nullable
    public final String getAnonymousConfirmationCancel() {
        return this.anonymousConfirmationCancel;
    }

    @Nullable
    public final String getAnonymousConfirmationDetail() {
        return this.anonymousConfirmationDetail;
    }

    @Nullable
    public final String getAnonymousConfirmationRemove() {
        return this.anonymousConfirmationRemove;
    }

    @Nullable
    public final String getAnonymousConfirmationTitle() {
        return this.anonymousConfirmationTitle;
    }

    @Nullable
    public final String getAnonymousPartySize() {
        return this.anonymousPartySize;
    }

    @Nullable
    public final String getAnonymousUpdatePartyCta() {
        return this.anonymousUpdatePartyCta;
    }

    @Nullable
    public final String getAnonymousUpdatePartyDetail() {
        return this.anonymousUpdatePartyDetail;
    }

    @Nullable
    public final String getAnonymousUpdatePartyTitle() {
        return this.anonymousUpdatePartyTitle;
    }

    @Nullable
    public final String getConfirmationCancel() {
        return this.confirmationCancel;
    }

    @Nullable
    public final String getConfirmationDetail() {
        return this.confirmationDetail;
    }

    @Nullable
    public final String getConfirmationRemove() {
        return this.confirmationRemove;
    }

    @Nullable
    public final String getConfirmationTitle() {
        return this.confirmationTitle;
    }

    @Nullable
    public final String getConfirmationTitlePlural() {
        return this.confirmationTitlePlural;
    }

    @Nullable
    public final String getDetail() {
        return this.detail;
    }

    @Nullable
    public final String getHeader() {
        return this.header;
    }

    @Nullable
    public final String getKeepGuestsHeader() {
        return this.keepGuestsHeader;
    }

    @Nullable
    public final String getLoading() {
        return this.loading;
    }

    @Nullable
    public final String getMainCta() {
        return this.mainCta;
    }

    @Nullable
    public final String getRemoveGuestsHeader() {
        return this.removeGuestsHeader;
    }

    public final void setAnonymousCancelPartyCta(@Nullable String str) {
        this.anonymousCancelPartyCta = str;
    }

    public final void setAnonymousConfirmationCancel(@Nullable String str) {
        this.anonymousConfirmationCancel = str;
    }

    public final void setAnonymousConfirmationDetail(@Nullable String str) {
        this.anonymousConfirmationDetail = str;
    }

    public final void setAnonymousConfirmationRemove(@Nullable String str) {
        this.anonymousConfirmationRemove = str;
    }

    public final void setAnonymousConfirmationTitle(@Nullable String str) {
        this.anonymousConfirmationTitle = str;
    }

    public final void setAnonymousPartySize(@Nullable String str) {
        this.anonymousPartySize = str;
    }

    public final void setAnonymousUpdatePartyCta(@Nullable String str) {
        this.anonymousUpdatePartyCta = str;
    }

    public final void setAnonymousUpdatePartyDetail(@Nullable String str) {
        this.anonymousUpdatePartyDetail = str;
    }

    public final void setAnonymousUpdatePartyTitle(@Nullable String str) {
        this.anonymousUpdatePartyTitle = str;
    }

    public final void setConfirmationCancel(@Nullable String str) {
        this.confirmationCancel = str;
    }

    public final void setConfirmationDetail(@Nullable String str) {
        this.confirmationDetail = str;
    }

    public final void setConfirmationRemove(@Nullable String str) {
        this.confirmationRemove = str;
    }

    public final void setConfirmationTitle(@Nullable String str) {
        this.confirmationTitle = str;
    }

    public final void setConfirmationTitlePlural(@Nullable String str) {
        this.confirmationTitlePlural = str;
    }

    public final void setDetail(@Nullable String str) {
        this.detail = str;
    }

    public final void setHeader(@Nullable String str) {
        this.header = str;
    }

    public final void setKeepGuestsHeader(@Nullable String str) {
        this.keepGuestsHeader = str;
    }

    public final void setLoading(@Nullable String str) {
        this.loading = str;
    }

    public final void setMainCta(@Nullable String str) {
        this.mainCta = str;
    }

    public final void setRemoveGuestsHeader(@Nullable String str) {
        this.removeGuestsHeader = str;
    }
}
