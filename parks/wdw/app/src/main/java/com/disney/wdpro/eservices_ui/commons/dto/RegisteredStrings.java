package com.disney.wdpro.eservices_ui.commons.dto;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/dto/RegisteredStrings;", "", ResortConfigurationModel.HEADLINE_KEY, "", ResortConfigurationModel.START_CHECK_INT_BUTTON_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeadline", "()Ljava/lang/String;", "getStartCheckInButton", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class RegisteredStrings {

    @Nullable
    private final String headline;

    @Nullable
    private final String startCheckInButton;

    public RegisteredStrings(@Nullable String str, @Nullable String str2) {
        this.headline = str;
        this.startCheckInButton = str2;
    }

    @Nullable
    public String getHeadline() {
        return this.headline;
    }

    @Nullable
    public String getStartCheckInButton() {
        return this.startCheckInButton;
    }
}
