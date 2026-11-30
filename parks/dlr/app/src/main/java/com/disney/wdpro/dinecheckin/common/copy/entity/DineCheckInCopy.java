package com.disney.wdpro.dinecheckin.common.copy.entity;

import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001:\u0012\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy;", "", "<init>", "()V", "screens", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$Screens;", "getScreens", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$Screens;", "Screens", "GatedByAffiliation", "CancelWalkUpDialog", "WaitTime", "ReservationDetails", "Commons", "Geolocation", "PreciseLocation", "PermissionDenied", "PermissionDeniedSettingsDialog", "PermissionDisabled", "QuestionnaireCopy", "ContactSectionCopy", "QuestionnaireHeaderCopy", "ConfirmationCopy", "WalkUpListCopy", "PreCheckInCopy", "DashBoardCard", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInCopy {
    public static final int $stable = 0;

    @Nullable
    private final Screens screens;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$CancelWalkUpDialog;", "", "<init>", "()V", "alertTitle", "", "getAlertTitle", "()Ljava/lang/String;", "alertMessage", "getAlertMessage", "alertPositiveOption", "getAlertPositiveOption", "alertNegativeOption", "getAlertNegativeOption", "errorBannerTitle", "getErrorBannerTitle", "errorBannerMessage", "getErrorBannerMessage", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CancelWalkUpDialog {
        public static final int $stable = 0;

        @Nullable
        private final String alertMessage;

        @Nullable
        private final String alertNegativeOption;

        @Nullable
        private final String alertPositiveOption;

        @Nullable
        private final String alertTitle;

        @Nullable
        private final String errorBannerMessage;

        @Nullable
        private final String errorBannerTitle;

        @Nullable
        public final String getAlertMessage() {
            return this.alertMessage;
        }

        @Nullable
        public final String getAlertNegativeOption() {
            return this.alertNegativeOption;
        }

        @Nullable
        public final String getAlertPositiveOption() {
            return this.alertPositiveOption;
        }

        @Nullable
        public final String getAlertTitle() {
            return this.alertTitle;
        }

        @Nullable
        public final String getErrorBannerMessage() {
            return this.errorBannerMessage;
        }

        @Nullable
        public final String getErrorBannerTitle() {
            return this.errorBannerTitle;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$Commons;", "", "<init>", "()V", "checkInUnavailable", "", "getCheckInUnavailable", "()Ljava/lang/String;", "checkInErrorTitle", "getCheckInErrorTitle", "checkInErrorMessage", "getCheckInErrorMessage", "somethingWentWrong", "getSomethingWentWrong", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Commons {
        public static final int $stable = 0;

        @Nullable
        private final String checkInErrorMessage;

        @Nullable
        private final String checkInErrorTitle;

        @Nullable
        private final String checkInUnavailable;

        @Nullable
        private final String somethingWentWrong;

        @Nullable
        public final String getCheckInErrorMessage() {
            return this.checkInErrorMessage;
        }

        @Nullable
        public final String getCheckInErrorTitle() {
            return this.checkInErrorTitle;
        }

        @Nullable
        public final String getCheckInUnavailable() {
            return this.checkInUnavailable;
        }

        @Nullable
        public final String getSomethingWentWrong() {
            return this.somethingWentWrong;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$ConfirmationCopy;", "", "<init>", "()V", "viewMenuCta", "", "getViewMenuCta", "()Ljava/lang/String;", "confirmationSubHeader", "getConfirmationSubHeader", "waitTimeFormat", "getWaitTimeFormat", "checkInReservationTimeSubtitle", "getCheckInReservationTimeSubtitle", "removeFromListCta", "getRemoveFromListCta", "doneCta", "getDoneCta", "checkInConfirmationHeader", "getCheckInConfirmationHeader", "walkUpConfirmationHeader", "getWalkUpConfirmationHeader", "checkInLoadingText", "getCheckInLoadingText", "waitTimesIconClock", "getWaitTimesIconClock", "waitTimesIconDining", "getWaitTimesIconDining", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ConfirmationCopy {
        public static final int $stable = 0;

        @Nullable
        private final String checkInConfirmationHeader;

        @Nullable
        private final String checkInLoadingText;

        @Nullable
        private final String checkInReservationTimeSubtitle;

        @Nullable
        private final String confirmationSubHeader;

        @Nullable
        private final String doneCta;

        @Nullable
        private final String removeFromListCta;

        @Nullable
        private final String viewMenuCta;

        @Nullable
        private final String waitTimeFormat;

        @Nullable
        private final String waitTimesIconClock;

        @Nullable
        private final String waitTimesIconDining;

        @Nullable
        private final String walkUpConfirmationHeader;

        @Nullable
        public final String getCheckInConfirmationHeader() {
            return this.checkInConfirmationHeader;
        }

        @Nullable
        public final String getCheckInLoadingText() {
            return this.checkInLoadingText;
        }

        @Nullable
        public final String getCheckInReservationTimeSubtitle() {
            return this.checkInReservationTimeSubtitle;
        }

        @Nullable
        public final String getConfirmationSubHeader() {
            return this.confirmationSubHeader;
        }

        @Nullable
        public final String getDoneCta() {
            return this.doneCta;
        }

        @Nullable
        public final String getRemoveFromListCta() {
            return this.removeFromListCta;
        }

        @Nullable
        public final String getViewMenuCta() {
            return this.viewMenuCta;
        }

        @Nullable
        public final String getWaitTimeFormat() {
            return this.waitTimeFormat;
        }

        @Nullable
        public final String getWaitTimesIconClock() {
            return this.waitTimesIconClock;
        }

        @Nullable
        public final String getWaitTimesIconDining() {
            return this.waitTimesIconDining;
        }

        @Nullable
        public final String getWalkUpConfirmationHeader() {
            return this.walkUpConfirmationHeader;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$ContactSectionCopy;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", CheckInServiceConstantsKt.PROPERTY_TITLE, "getTitle", "firstNameHint", "getFirstNameHint", "lastNameHint", "getLastNameHint", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ContactSectionCopy {
        public static final int $stable = 0;

        @Nullable
        private final String firstNameHint;

        @Nullable
        private final String header;

        @Nullable
        private final String lastNameHint;

        @Nullable
        private final String title;

        @Nullable
        public final String getFirstNameHint() {
            return this.firstNameHint;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final String getLastNameHint() {
            return this.lastNameHint;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$DashBoardCard;", "", "<init>", "()V", "cancelCta", "", "getCancelCta", "()Ljava/lang/String;", "waitTime", "getWaitTime", "joinedTime", "getJoinedTime", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DashBoardCard {
        public static final int $stable = 0;

        @Nullable
        private final String cancelCta;

        @Nullable
        private final String joinedTime;

        @Nullable
        private final String waitTime;

        @Nullable
        public final String getCancelCta() {
            return this.cancelCta;
        }

        @Nullable
        public final String getJoinedTime() {
            return this.joinedTime;
        }

        @Nullable
        public final String getWaitTime() {
            return this.waitTime;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$GatedByAffiliation;", "", "<init>", "()V", "cta", "", "getCta", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class GatedByAffiliation {
        public static final int $stable = 0;

        @Nullable
        private final String cta;

        @Nullable
        public final String getCta() {
            return this.cta;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$Geolocation;", "", "<init>", "()V", "preciseLocation", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PreciseLocation;", "getPreciseLocation", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PreciseLocation;", "permissionDenied", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PermissionDenied;", "getPermissionDenied", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PermissionDenied;", "permissionDisabled", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PermissionDisabled;", "getPermissionDisabled", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PermissionDisabled;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Geolocation {
        public static final int $stable = 0;

        @Nullable
        private final PermissionDenied permissionDenied;

        @Nullable
        private final PermissionDisabled permissionDisabled;

        @Nullable
        private final PreciseLocation preciseLocation;

        @Nullable
        public final PermissionDenied getPermissionDenied() {
            return this.permissionDenied;
        }

        @Nullable
        public final PermissionDisabled getPermissionDisabled() {
            return this.permissionDisabled;
        }

        @Nullable
        public final PreciseLocation getPreciseLocation() {
            return this.preciseLocation;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PermissionDenied;", "", "<init>", "()V", CheckInServiceConstantsKt.PROPERTY_TITLE, "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "settingsDialog", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PermissionDeniedSettingsDialog;", "getSettingsDialog", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PermissionDeniedSettingsDialog;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PermissionDenied {
        public static final int $stable = 0;

        @Nullable
        private final String message;

        @Nullable
        private final PermissionDeniedSettingsDialog settingsDialog;

        @Nullable
        private final String title;

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final PermissionDeniedSettingsDialog getSettingsDialog() {
            return this.settingsDialog;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PermissionDeniedSettingsDialog;", "", "<init>", "()V", CheckInServiceConstantsKt.PROPERTY_TITLE, "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "positiveButton", "getPositiveButton", "negativeButton", "getNegativeButton", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PermissionDeniedSettingsDialog {
        public static final int $stable = 0;

        @Nullable
        private final String message;

        @Nullable
        private final String negativeButton;

        @Nullable
        private final String positiveButton;

        @Nullable
        private final String title;

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getNegativeButton() {
            return this.negativeButton;
        }

        @Nullable
        public final String getPositiveButton() {
            return this.positiveButton;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PermissionDisabled;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", "message", "getMessage", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PermissionDisabled {
        public static final int $stable = 0;

        @Nullable
        private final String header;

        @Nullable
        private final String message;

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PreCheckInCopy;", "", "<init>", "()V", "loadingMessage", "", "getLoadingMessage", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PreCheckInCopy {
        public static final int $stable = 0;

        @Nullable
        private final String loadingMessage;

        @Nullable
        public final String getLoadingMessage() {
            return this.loadingMessage;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PreciseLocation;", "", "<init>", "()V", "header", "", "getHeader", "()Ljava/lang/String;", CheckInServiceConstantsKt.PROPERTY_TITLE, "getTitle", "subTitle", "getSubTitle", "cta", "getCta", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PreciseLocation {
        public static final int $stable = 0;

        @Nullable
        private final String cta;

        @Nullable
        private final String header;

        @Nullable
        private final String subTitle;

        @Nullable
        private final String title;

        @Nullable
        public final String getCta() {
            return this.cta;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final String getSubTitle() {
            return this.subTitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$QuestionnaireCopy;", "", "<init>", "()V", "noPrefix", "", "getNoPrefix", "()Ljava/lang/String;", "viewCta", "getViewCta", "editCta", "getEditCta", "nextCta", "getNextCta", "skipCta", "getSkipCta", "continueCta", "getContinueCta", "submitCta", "getSubmitCta", "viewedStatus", "getViewedStatus", "contactSection", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$ContactSectionCopy;", "getContactSection", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$ContactSectionCopy;", "header", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$QuestionnaireHeaderCopy;", "getHeader", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$QuestionnaireHeaderCopy;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class QuestionnaireCopy {
        public static final int $stable = 0;

        @Nullable
        private final ContactSectionCopy contactSection;

        @Nullable
        private final String continueCta;

        @Nullable
        private final String editCta;

        @Nullable
        private final QuestionnaireHeaderCopy header;

        @Nullable
        private final String nextCta;

        @Nullable
        private final String noPrefix;

        @Nullable
        private final String skipCta;

        @Nullable
        private final String submitCta;

        @Nullable
        private final String viewCta;

        @Nullable
        private final String viewedStatus;

        @Nullable
        public final ContactSectionCopy getContactSection() {
            return this.contactSection;
        }

        @Nullable
        public final String getContinueCta() {
            return this.continueCta;
        }

        @Nullable
        public final String getEditCta() {
            return this.editCta;
        }

        @Nullable
        public final QuestionnaireHeaderCopy getHeader() {
            return this.header;
        }

        @Nullable
        public final String getNextCta() {
            return this.nextCta;
        }

        @Nullable
        public final String getNoPrefix() {
            return this.noPrefix;
        }

        @Nullable
        public final String getSkipCta() {
            return this.skipCta;
        }

        @Nullable
        public final String getSubmitCta() {
            return this.submitCta;
        }

        @Nullable
        public final String getViewCta() {
            return this.viewCta;
        }

        @Nullable
        public final String getViewedStatus() {
            return this.viewedStatus;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$QuestionnaireHeaderCopy;", "", "<init>", "()V", "waitTimeFormat", "", "getWaitTimeFormat", "()Ljava/lang/String;", "checkInTimeSubtitle", "getCheckInTimeSubtitle", "walkUpListSubtitle", "getWalkUpListSubtitle", "walkUpListScreenTitle", "getWalkUpListScreenTitle", "checkInScreenTitle", "getCheckInScreenTitle", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class QuestionnaireHeaderCopy {
        public static final int $stable = 0;

        @Nullable
        private final String checkInScreenTitle;

        @Nullable
        private final String checkInTimeSubtitle;

        @Nullable
        private final String waitTimeFormat;

        @Nullable
        private final String walkUpListScreenTitle;

        @Nullable
        private final String walkUpListSubtitle;

        @Nullable
        public final String getCheckInScreenTitle() {
            return this.checkInScreenTitle;
        }

        @Nullable
        public final String getCheckInTimeSubtitle() {
            return this.checkInTimeSubtitle;
        }

        @Nullable
        public final String getWaitTimeFormat() {
            return this.waitTimeFormat;
        }

        @Nullable
        public final String getWalkUpListScreenTitle() {
            return this.walkUpListScreenTitle;
        }

        @Nullable
        public final String getWalkUpListSubtitle() {
            return this.walkUpListSubtitle;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$ReservationDetails;", "", "<init>", "()V", "startCheckInCTA", "", "getStartCheckInCTA", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ReservationDetails {
        public static final int $stable = 0;

        @Nullable
        private final String startCheckInCTA;

        @Nullable
        public final String getStartCheckInCTA() {
            return this.startCheckInCTA;
        }
    }

    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010,\u001a\u0004\u0018\u00010-¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$Screens;", "", "<init>", "()V", "gatedByAffiliation", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$GatedByAffiliation;", "getGatedByAffiliation", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$GatedByAffiliation;", "cancelWalkUpDialog", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$CancelWalkUpDialog;", "getCancelWalkUpDialog", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$CancelWalkUpDialog;", "waitTime", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$WaitTime;", "getWaitTime", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$WaitTime;", CheckInServiceConstantsKt.PROPERTY_RESERVATION_DETAILS, "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$ReservationDetails;", "getReservationDetails", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$ReservationDetails;", "commons", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$Commons;", "getCommons", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$Commons;", "geolocation", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$Geolocation;", "getGeolocation", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$Geolocation;", "questionnaire", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$QuestionnaireCopy;", "getQuestionnaire", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$QuestionnaireCopy;", "confirmation", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$ConfirmationCopy;", "getConfirmation", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$ConfirmationCopy;", "walkUpList", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$WalkUpListCopy;", "getWalkUpList", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$WalkUpListCopy;", "preCheckIn", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PreCheckInCopy;", "getPreCheckIn", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$PreCheckInCopy;", "dashboardCard", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$DashBoardCard;", "getDashboardCard", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$DashBoardCard;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Screens {
        public static final int $stable = 0;

        @Nullable
        private final CancelWalkUpDialog cancelWalkUpDialog;

        @Nullable
        private final Commons commons;

        @Nullable
        private final ConfirmationCopy confirmation;

        @Nullable
        private final DashBoardCard dashboardCard;

        @Nullable
        private final GatedByAffiliation gatedByAffiliation;

        @Nullable
        private final Geolocation geolocation;

        @Nullable
        private final PreCheckInCopy preCheckIn;

        @Nullable
        private final QuestionnaireCopy questionnaire;

        @Nullable
        private final ReservationDetails reservationDetails;

        @Nullable
        private final WaitTime waitTime;

        @Nullable
        private final WalkUpListCopy walkUpList;

        @Nullable
        public final CancelWalkUpDialog getCancelWalkUpDialog() {
            return this.cancelWalkUpDialog;
        }

        @Nullable
        public final Commons getCommons() {
            return this.commons;
        }

        @Nullable
        public final ConfirmationCopy getConfirmation() {
            return this.confirmation;
        }

        @Nullable
        public final DashBoardCard getDashboardCard() {
            return this.dashboardCard;
        }

        @Nullable
        public final GatedByAffiliation getGatedByAffiliation() {
            return this.gatedByAffiliation;
        }

        @Nullable
        public final Geolocation getGeolocation() {
            return this.geolocation;
        }

        @Nullable
        public final PreCheckInCopy getPreCheckIn() {
            return this.preCheckIn;
        }

        @Nullable
        public final QuestionnaireCopy getQuestionnaire() {
            return this.questionnaire;
        }

        @Nullable
        public final ReservationDetails getReservationDetails() {
            return this.reservationDetails;
        }

        @Nullable
        public final WaitTime getWaitTime() {
            return this.waitTime;
        }

        @Nullable
        public final WalkUpListCopy getWalkUpList() {
            return this.walkUpList;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\fR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\fR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\fR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\fR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\fR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$WaitTime;", "", "<init>", "()V", "defaultPartySize", "", "getDefaultPartySize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "joinTheWalkUpListTitle", "", "getJoinTheWalkUpListTitle", "()Ljava/lang/String;", "joinTheWalkUpListSubTitle", "getJoinTheWalkUpListSubTitle", "stepperTitle", "getStepperTitle", "stepperSubTitle", "getStepperSubTitle", "stepperPartySizeMaxWarning", "getStepperPartySizeMaxWarning", "estimatedWaitTimeText", "getEstimatedWaitTimeText", "estimatedWaitTimeUnit", "getEstimatedWaitTimeUnit", "noteLabel", "getNoteLabel", "noteText", "getNoteText", "continueCTA", "getContinueCTA", "waitTimesError", "Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$WaitTime$WaitTimeError;", "getWaitTimesError", "()Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$WaitTime$WaitTimeError;", "WaitTimeError", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class WaitTime {
        public static final int $stable = 0;

        @Nullable
        private final String continueCTA;

        @Nullable
        private final Integer defaultPartySize;

        @Nullable
        private final String estimatedWaitTimeText;

        @Nullable
        private final String estimatedWaitTimeUnit;

        @Nullable
        private final String joinTheWalkUpListSubTitle;

        @Nullable
        private final String joinTheWalkUpListTitle;

        @Nullable
        private final String noteLabel;

        @Nullable
        private final String noteText;

        @Nullable
        private final String stepperPartySizeMaxWarning;

        @Nullable
        private final String stepperSubTitle;

        @Nullable
        private final String stepperTitle;

        @Nullable
        private final WaitTimeError waitTimesError;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$WaitTime$WaitTimeError;", "", "<init>", "()V", "closeCTA", "", "getCloseCTA", "()Ljava/lang/String;", "viewMoreRestaurantsCTA", "getViewMoreRestaurantsCTA", "conflictWalkUpTitle", "getConflictWalkUpTitle", "conflictWalkUpSubtitle", "getConflictWalkUpSubtitle", "conflictWalkUpSeparator", "getConflictWalkUpSeparator", "restaurantNoLongerOffering", "getRestaurantNoLongerOffering", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class WaitTimeError {
            public static final int $stable = 0;

            @Nullable
            private final String closeCTA;

            @Nullable
            private final String conflictWalkUpSeparator;

            @Nullable
            private final String conflictWalkUpSubtitle;

            @Nullable
            private final String conflictWalkUpTitle;

            @Nullable
            private final String restaurantNoLongerOffering;

            @Nullable
            private final String viewMoreRestaurantsCTA;

            @Nullable
            public final String getCloseCTA() {
                return this.closeCTA;
            }

            @Nullable
            public final String getConflictWalkUpSeparator() {
                return this.conflictWalkUpSeparator;
            }

            @Nullable
            public final String getConflictWalkUpSubtitle() {
                return this.conflictWalkUpSubtitle;
            }

            @Nullable
            public final String getConflictWalkUpTitle() {
                return this.conflictWalkUpTitle;
            }

            @Nullable
            public final String getRestaurantNoLongerOffering() {
                return this.restaurantNoLongerOffering;
            }

            @Nullable
            public final String getViewMoreRestaurantsCTA() {
                return this.viewMoreRestaurantsCTA;
            }
        }

        @Nullable
        public final String getContinueCTA() {
            return this.continueCTA;
        }

        @Nullable
        public final Integer getDefaultPartySize() {
            return this.defaultPartySize;
        }

        @Nullable
        public final String getEstimatedWaitTimeText() {
            return this.estimatedWaitTimeText;
        }

        @Nullable
        public final String getEstimatedWaitTimeUnit() {
            return this.estimatedWaitTimeUnit;
        }

        @Nullable
        public final String getJoinTheWalkUpListSubTitle() {
            return this.joinTheWalkUpListSubTitle;
        }

        @Nullable
        public final String getJoinTheWalkUpListTitle() {
            return this.joinTheWalkUpListTitle;
        }

        @Nullable
        public final String getNoteLabel() {
            return this.noteLabel;
        }

        @Nullable
        public final String getNoteText() {
            return this.noteText;
        }

        @Nullable
        public final String getStepperPartySizeMaxWarning() {
            return this.stepperPartySizeMaxWarning;
        }

        @Nullable
        public final String getStepperSubTitle() {
            return this.stepperSubTitle;
        }

        @Nullable
        public final String getStepperTitle() {
            return this.stepperTitle;
        }

        @Nullable
        public final WaitTimeError getWaitTimesError() {
            return this.waitTimesError;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b+\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0013\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0013\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0013\u0010&\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0013\u0010(\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0013\u0010*\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0013\u0010,\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0013\u0010.\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0015\u00100\u001a\u0004\u0018\u000101¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u0013\u00105\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u0007¨\u00067"}, d2 = {"Lcom/disney/wdpro/dinecheckin/common/copy/entity/DineCheckInCopy$WalkUpListCopy;", "", "<init>", "()V", "noNearRestaurants", "", "getNoNearRestaurants", "()Ljava/lang/String;", "noOtherRestaurants", "getNoOtherRestaurants", "detailBaseParty", "getDetailBaseParty", "closeCta", "getCloseCta", "viewMore", "getViewMore", "loadingMessage", "getLoadingMessage", "unavailableTitle", "getUnavailableTitle", "unavailableMessage", "getUnavailableMessage", "resultTitle", "getResultTitle", "screenHeader", "getScreenHeader", "errorTitle", "getErrorTitle", "errorMessage", "getErrorMessage", "nearMeSectionHeader", "getNearMeSectionHeader", "availableToJoinSectionHeader", "getAvailableToJoinSectionHeader", "tooFarAwaySectionHeader", "getTooFarAwaySectionHeader", "unavailableSectionHeader", "getUnavailableSectionHeader", "otherSectionHeader", "getOtherSectionHeader", "footerDisclaimer", "getFooterDisclaimer", "tooFarCta", "getTooFarCta", "tooFarMessage", "getTooFarMessage", "capacityMessage", "getCapacityMessage", "defaultPartySize", "", "getDefaultPartySize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "estimatedWaitTimeNow", "getEstimatedWaitTimeNow", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class WalkUpListCopy {
        public static final int $stable = 0;

        @Nullable
        private final String availableToJoinSectionHeader;

        @Nullable
        private final String capacityMessage;

        @Nullable
        private final String closeCta;

        @Nullable
        private final Integer defaultPartySize;

        @Nullable
        private final String detailBaseParty;

        @Nullable
        private final String errorMessage;

        @Nullable
        private final String errorTitle;

        @Nullable
        private final String estimatedWaitTimeNow;

        @Nullable
        private final String footerDisclaimer;

        @Nullable
        private final String loadingMessage;

        @Nullable
        private final String nearMeSectionHeader;

        @Nullable
        private final String noNearRestaurants;

        @Nullable
        private final String noOtherRestaurants;

        @Nullable
        private final String otherSectionHeader;

        @Nullable
        private final String resultTitle;

        @Nullable
        private final String screenHeader;

        @Nullable
        private final String tooFarAwaySectionHeader;

        @Nullable
        private final String tooFarCta;

        @Nullable
        private final String tooFarMessage;

        @Nullable
        private final String unavailableMessage;

        @Nullable
        private final String unavailableSectionHeader;

        @Nullable
        private final String unavailableTitle;

        @Nullable
        private final String viewMore;

        @Nullable
        public final String getAvailableToJoinSectionHeader() {
            return this.availableToJoinSectionHeader;
        }

        @Nullable
        public final String getCapacityMessage() {
            return this.capacityMessage;
        }

        @Nullable
        public final String getCloseCta() {
            return this.closeCta;
        }

        @Nullable
        public final Integer getDefaultPartySize() {
            return this.defaultPartySize;
        }

        @Nullable
        public final String getDetailBaseParty() {
            return this.detailBaseParty;
        }

        @Nullable
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @Nullable
        public final String getErrorTitle() {
            return this.errorTitle;
        }

        @Nullable
        public final String getEstimatedWaitTimeNow() {
            return this.estimatedWaitTimeNow;
        }

        @Nullable
        public final String getFooterDisclaimer() {
            return this.footerDisclaimer;
        }

        @Nullable
        public final String getLoadingMessage() {
            return this.loadingMessage;
        }

        @Nullable
        public final String getNearMeSectionHeader() {
            return this.nearMeSectionHeader;
        }

        @Nullable
        public final String getNoNearRestaurants() {
            return this.noNearRestaurants;
        }

        @Nullable
        public final String getNoOtherRestaurants() {
            return this.noOtherRestaurants;
        }

        @Nullable
        public final String getOtherSectionHeader() {
            return this.otherSectionHeader;
        }

        @Nullable
        public final String getResultTitle() {
            return this.resultTitle;
        }

        @Nullable
        public final String getScreenHeader() {
            return this.screenHeader;
        }

        @Nullable
        public final String getTooFarAwaySectionHeader() {
            return this.tooFarAwaySectionHeader;
        }

        @Nullable
        public final String getTooFarCta() {
            return this.tooFarCta;
        }

        @Nullable
        public final String getTooFarMessage() {
            return this.tooFarMessage;
        }

        @Nullable
        public final String getUnavailableMessage() {
            return this.unavailableMessage;
        }

        @Nullable
        public final String getUnavailableSectionHeader() {
            return this.unavailableSectionHeader;
        }

        @Nullable
        public final String getUnavailableTitle() {
            return this.unavailableTitle;
        }

        @Nullable
        public final String getViewMore() {
            return this.viewMore;
        }
    }

    @Nullable
    public final Screens getScreens() {
        return this.screens;
    }
}
