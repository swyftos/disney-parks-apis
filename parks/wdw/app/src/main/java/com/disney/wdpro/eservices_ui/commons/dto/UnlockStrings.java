package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0017\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/UnlockStrings;", "", ResortConfigurationModel.ERROR_KEY, "", ResortConfigurationModel.ERROR_DEAD_BOLT_KEY, ResortConfigurationModel.ERROR_NO_RETRY_KEY, ResortConfigurationModel.ERROR_WRONG_ACCESS_KEY, ResortConfigurationModel.ROOM_READY_HEADLINE_KEY, ResortConfigurationModel.SUCCESS_KEY, ResortConfigurationModel.SUCCESS_HEADING_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getErrorDeadBolt", "getErrorNoRetry", "getErrorWrongAccess", "getRoomReadyHeadline", "getSuccess", "getSuccessHeading", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class UnlockStrings {

    @Nullable
    private final String error;

    @Nullable
    private final String errorDeadBolt;

    @Nullable
    private final String errorNoRetry;

    @Nullable
    private final String errorWrongAccess;

    @Nullable
    private final String roomReadyHeadline;

    @Nullable
    private final String success;

    @Nullable
    private final String successHeading;

    public UnlockStrings(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.error = str;
        this.errorDeadBolt = str2;
        this.errorNoRetry = str3;
        this.errorWrongAccess = str4;
        this.roomReadyHeadline = str5;
        this.success = str6;
        this.successHeading = str7;
    }

    @Nullable
    public String getError() {
        return this.error;
    }

    @Nullable
    public String getErrorDeadBolt() {
        return this.errorDeadBolt;
    }

    @Nullable
    public String getErrorNoRetry() {
        return this.errorNoRetry;
    }

    @Nullable
    public String getErrorWrongAccess() {
        return this.errorWrongAccess;
    }

    @Nullable
    public String getRoomReadyHeadline() {
        return this.roomReadyHeadline;
    }

    @Nullable
    public String getSuccess() {
        return this.success;
    }

    @Nullable
    public String getSuccessHeading() {
        return this.successHeading;
    }
}
