package com.disney.wdpro.dinecheckin.review;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\b\u0007\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;", "", "submitButtonText", "", "profilePhoneNumber", "phoneNumberErrorMessage", "notificationsModuleTitle", "notificationsModuleNotificationsEnabledReminder", "notificationsModuleNotificationsEnabledIcon", "notificationsModuleSmsReminder", "notificationsModuleSmsIcon", "notificationsModuleSmsDisclaimer", "notificationsModulePrivacyRights", "submitHalfStackMessage", "submitHalfStackConfirmCTA", "submitHalfStackCancelCTA", "inlineMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSubmitButtonText", "()Ljava/lang/String;", "getProfilePhoneNumber", "getPhoneNumberErrorMessage", "getNotificationsModuleTitle", "getNotificationsModuleNotificationsEnabledReminder", "getNotificationsModuleNotificationsEnabledIcon", "getNotificationsModuleSmsReminder", "getNotificationsModuleSmsIcon", "getNotificationsModuleSmsDisclaimer", "getNotificationsModulePrivacyRights", "getSubmitHalfStackMessage", "getSubmitHalfStackConfirmCTA", "getSubmitHalfStackCancelCTA", "getInlineMessage", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NotificationModelWrapper {
    public static final int $stable = 0;

    @Nullable
    private final String inlineMessage;

    @NotNull
    private final String notificationsModuleNotificationsEnabledIcon;

    @NotNull
    private final String notificationsModuleNotificationsEnabledReminder;

    @NotNull
    private final String notificationsModulePrivacyRights;

    @NotNull
    private final String notificationsModuleSmsDisclaimer;

    @NotNull
    private final String notificationsModuleSmsIcon;

    @NotNull
    private final String notificationsModuleSmsReminder;

    @NotNull
    private final String notificationsModuleTitle;

    @NotNull
    private final String phoneNumberErrorMessage;

    @NotNull
    private final String profilePhoneNumber;

    @NotNull
    private final String submitButtonText;

    @NotNull
    private final String submitHalfStackCancelCTA;

    @NotNull
    private final String submitHalfStackConfirmCTA;

    @NotNull
    private final String submitHalfStackMessage;

    public NotificationModelWrapper(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @Nullable String str14) {
        Intrinsics.checkNotNullParameter(str, "submitButtonText");
        Intrinsics.checkNotNullParameter(str2, "profilePhoneNumber");
        Intrinsics.checkNotNullParameter(str3, "phoneNumberErrorMessage");
        Intrinsics.checkNotNullParameter(str4, "notificationsModuleTitle");
        Intrinsics.checkNotNullParameter(str5, "notificationsModuleNotificationsEnabledReminder");
        Intrinsics.checkNotNullParameter(str6, "notificationsModuleNotificationsEnabledIcon");
        Intrinsics.checkNotNullParameter(str7, "notificationsModuleSmsReminder");
        Intrinsics.checkNotNullParameter(str8, "notificationsModuleSmsIcon");
        Intrinsics.checkNotNullParameter(str9, "notificationsModuleSmsDisclaimer");
        Intrinsics.checkNotNullParameter(str10, "notificationsModulePrivacyRights");
        Intrinsics.checkNotNullParameter(str11, "submitHalfStackMessage");
        Intrinsics.checkNotNullParameter(str12, "submitHalfStackConfirmCTA");
        Intrinsics.checkNotNullParameter(str13, "submitHalfStackCancelCTA");
        this.submitButtonText = str;
        this.profilePhoneNumber = str2;
        this.phoneNumberErrorMessage = str3;
        this.notificationsModuleTitle = str4;
        this.notificationsModuleNotificationsEnabledReminder = str5;
        this.notificationsModuleNotificationsEnabledIcon = str6;
        this.notificationsModuleSmsReminder = str7;
        this.notificationsModuleSmsIcon = str8;
        this.notificationsModuleSmsDisclaimer = str9;
        this.notificationsModulePrivacyRights = str10;
        this.submitHalfStackMessage = str11;
        this.submitHalfStackConfirmCTA = str12;
        this.submitHalfStackCancelCTA = str13;
        this.inlineMessage = str14;
    }

    @Nullable
    public final String getInlineMessage() {
        return this.inlineMessage;
    }

    @NotNull
    public final String getNotificationsModuleNotificationsEnabledIcon() {
        return this.notificationsModuleNotificationsEnabledIcon;
    }

    @NotNull
    public final String getNotificationsModuleNotificationsEnabledReminder() {
        return this.notificationsModuleNotificationsEnabledReminder;
    }

    @NotNull
    public final String getNotificationsModulePrivacyRights() {
        return this.notificationsModulePrivacyRights;
    }

    @NotNull
    public final String getNotificationsModuleSmsDisclaimer() {
        return this.notificationsModuleSmsDisclaimer;
    }

    @NotNull
    public final String getNotificationsModuleSmsIcon() {
        return this.notificationsModuleSmsIcon;
    }

    @NotNull
    public final String getNotificationsModuleSmsReminder() {
        return this.notificationsModuleSmsReminder;
    }

    @NotNull
    public final String getNotificationsModuleTitle() {
        return this.notificationsModuleTitle;
    }

    @NotNull
    public final String getPhoneNumberErrorMessage() {
        return this.phoneNumberErrorMessage;
    }

    @NotNull
    public final String getProfilePhoneNumber() {
        return this.profilePhoneNumber;
    }

    @NotNull
    public final String getSubmitButtonText() {
        return this.submitButtonText;
    }

    @NotNull
    public final String getSubmitHalfStackCancelCTA() {
        return this.submitHalfStackCancelCTA;
    }

    @NotNull
    public final String getSubmitHalfStackConfirmCTA() {
        return this.submitHalfStackConfirmCTA;
    }

    @NotNull
    public final String getSubmitHalfStackMessage() {
        return this.submitHalfStackMessage;
    }
}
