package com.disney.wdpro.dinecheckin.review;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/review/NotificationState;", "", "<init>", "()V", "Initialized", "Submit", "ShowPhoneNumberTextField", "HidePhoneNumberTextField", "ShowPhoneNumberError", "DismissPhoneNumberError", "ShowNoNotificationSelectionText", "Lcom/disney/wdpro/dinecheckin/review/NotificationState$DismissPhoneNumberError;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState$HidePhoneNumberTextField;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState$Initialized;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState$ShowNoNotificationSelectionText;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState$ShowPhoneNumberError;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState$ShowPhoneNumberTextField;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState$Submit;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class NotificationState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/review/NotificationState$DismissPhoneNumberError;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DismissPhoneNumberError extends NotificationState {
        public static final int $stable = 0;

        @NotNull
        public static final DismissPhoneNumberError INSTANCE = new DismissPhoneNumberError();

        private DismissPhoneNumberError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/review/NotificationState$HidePhoneNumberTextField;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HidePhoneNumberTextField extends NotificationState {
        public static final int $stable = 0;

        @NotNull
        public static final HidePhoneNumberTextField INSTANCE = new HidePhoneNumberTextField();

        private HidePhoneNumberTextField() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/review/NotificationState$Initialized;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState;", "modelWrapper", "Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;", "<init>", "(Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;)V", "getModelWrapper", "()Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Initialized extends NotificationState {
        public static final int $stable = 0;

        @NotNull
        private final NotificationModelWrapper modelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialized(@NotNull NotificationModelWrapper notificationModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(notificationModelWrapper, "modelWrapper");
            this.modelWrapper = notificationModelWrapper;
        }

        @NotNull
        public final NotificationModelWrapper getModelWrapper() {
            return this.modelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/review/NotificationState$ShowNoNotificationSelectionText;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState;", "modelWrapper", "Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;", "<init>", "(Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;)V", "getModelWrapper", "()Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowNoNotificationSelectionText extends NotificationState {
        public static final int $stable = 0;

        @NotNull
        private final NotificationModelWrapper modelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowNoNotificationSelectionText(@NotNull NotificationModelWrapper notificationModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(notificationModelWrapper, "modelWrapper");
            this.modelWrapper = notificationModelWrapper;
        }

        @NotNull
        public final NotificationModelWrapper getModelWrapper() {
            return this.modelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/review/NotificationState$ShowPhoneNumberError;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowPhoneNumberError extends NotificationState {
        public static final int $stable = 0;

        @NotNull
        public static final ShowPhoneNumberError INSTANCE = new ShowPhoneNumberError();

        private ShowPhoneNumberError() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/review/NotificationState$ShowPhoneNumberTextField;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowPhoneNumberTextField extends NotificationState {
        public static final int $stable = 0;

        @NotNull
        public static final ShowPhoneNumberTextField INSTANCE = new ShowPhoneNumberTextField();

        private ShowPhoneNumberTextField() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/review/NotificationState$Submit;", "Lcom/disney/wdpro/dinecheckin/review/NotificationState;", "notificationsModel", "Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;", "<init>", "(Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;)V", "getNotificationsModel", "()Lcom/disney/wdpro/dinecheckin/review/NotificationModelWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Submit extends NotificationState {
        public static final int $stable = 0;

        @NotNull
        private final NotificationModelWrapper notificationsModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Submit(@NotNull NotificationModelWrapper notificationModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(notificationModelWrapper, "notificationsModel");
            this.notificationsModel = notificationModelWrapper;
        }

        @NotNull
        public final NotificationModelWrapper getNotificationsModel() {
            return this.notificationsModel;
        }
    }

    public /* synthetic */ NotificationState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private NotificationState() {
    }
}
