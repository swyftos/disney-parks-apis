package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/RegisteringStrings;", "", ResortConfigurationModel.ERROR_KEY, "", ResortConfigurationModel.ERROR_NO_RETRY_KEY, ResortConfigurationModel.HEADLINE_KEY, ResortConfigurationModel.GUEST_NOT_IN_TRAVEL_PARTY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getErrorNoRetry", "getHeadline", "getGuestNotInTravelParty", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class RegisteringStrings {

    @Nullable
    private final String error;

    @Nullable
    private final String errorNoRetry;

    @Nullable
    private final String guestNotInTravelParty;

    @Nullable
    private final String headline;

    public RegisteringStrings(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.error = str;
        this.errorNoRetry = str2;
        this.headline = str3;
        this.guestNotInTravelParty = str4;
    }

    @Nullable
    public String getError() {
        return this.error;
    }

    @Nullable
    public String getErrorNoRetry() {
        return this.errorNoRetry;
    }

    @Nullable
    public String getGuestNotInTravelParty() {
        return this.guestNotInTravelParty;
    }

    @Nullable
    public String getHeadline() {
        return this.headline;
    }
}
