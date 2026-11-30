package com.disney.wdpro.family_and_friends_ui.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/Constants;", "", "<init>", "()V", "EMPTY_STRING", "", "WHITE_SPACE_STRING", "FRIEND_SERVICE_DATE_FORMAT", "REGEX_EMAIL_PATTERN", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Constants {

    @NotNull
    public static final String EMPTY_STRING = "";

    @NotNull
    public static final String FRIEND_SERVICE_DATE_FORMAT = "yyyy-MM-dd";

    @NotNull
    public static final Constants INSTANCE = new Constants();

    @NotNull
    public static final String REGEX_EMAIL_PATTERN = "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";

    @NotNull
    public static final String WHITE_SPACE_STRING = " ";

    private Constants() {
    }
}
