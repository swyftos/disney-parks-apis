package com.disney.wdpro.profile_ui.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/Constants;", "", "<init>", "()V", "ISO_CODE_US", "", "ISO_CODE_CA", "ISO_CODE_UK", "ISO_CODE_GB", "EMPTY_STRING", "EMAIL_COMMUNICATION_PREFERENCE", "WHITE_SPACE_STRING", "PIPE_CHARACTER", "PIPE_CHARACTER_REGEX", "SEMICOLON_STRING", "X_CHARACTER", "", "REGEX_NO_NUMBERS", "FALSE_INT", "", "TRUE_INT", "NO_POSITION", "MIN_INTERVAL_VALUE_CLICK", "", "KEYBOARD_DISMISS_VALUE", "MIN_PHONE_NUMBER_US_CA", "MAX_PHONE_NUMBER_US_CA", "MIN_PHONE_NUMBER_OTHER_COUNTRIES", "MAX_PHONE_NUMBER_OTHER_COUNTRIES", "MILLIS_PER_SECOND", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Constants {

    @NotNull
    public static final String EMAIL_COMMUNICATION_PREFERENCE = "0";

    @NotNull
    public static final String EMPTY_STRING = "";
    public static final int FALSE_INT = 0;

    @NotNull
    public static final Constants INSTANCE = new Constants();

    @NotNull
    public static final String ISO_CODE_CA = "CA";

    @NotNull
    public static final String ISO_CODE_GB = "GB";

    @NotNull
    public static final String ISO_CODE_UK = "UK";

    @NotNull
    public static final String ISO_CODE_US = "US";
    public static final long KEYBOARD_DISMISS_VALUE = 600;
    public static final int MAX_PHONE_NUMBER_OTHER_COUNTRIES = 15;
    public static final int MAX_PHONE_NUMBER_US_CA = 10;
    public static final int MILLIS_PER_SECOND = 1000;
    public static final long MIN_INTERVAL_VALUE_CLICK = 1500;
    public static final int MIN_PHONE_NUMBER_OTHER_COUNTRIES = 5;
    public static final int MIN_PHONE_NUMBER_US_CA = 10;
    public static final int NO_POSITION = -1;

    @NotNull
    public static final String PIPE_CHARACTER = "|";

    @NotNull
    public static final String PIPE_CHARACTER_REGEX = "\\|";

    @NotNull
    public static final String REGEX_NO_NUMBERS = "[^0-9]";

    @NotNull
    public static final String SEMICOLON_STRING = ";";
    public static final int TRUE_INT = 1;

    @NotNull
    public static final String WHITE_SPACE_STRING = " ";
    public static final char X_CHARACTER = 'x';

    private Constants() {
    }
}
