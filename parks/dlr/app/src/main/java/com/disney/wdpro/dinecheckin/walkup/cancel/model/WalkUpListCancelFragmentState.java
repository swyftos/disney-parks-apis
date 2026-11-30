package com.disney.wdpro.dinecheckin.walkup.cancel.model;

import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState;", "", "<init>", "()V", "ShowAlertCancelWalkUp", "ShowLoading", "Dismiss", "ShowErrorBanner", "Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState$Dismiss;", "Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState$ShowAlertCancelWalkUp;", "Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState$ShowErrorBanner;", "Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState$ShowLoading;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class WalkUpListCancelFragmentState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState$Dismiss;", "Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dismiss extends WalkUpListCancelFragmentState {
        public static final int $stable = 0;

        @NotNull
        public static final Dismiss INSTANCE = new Dismiss();

        private Dismiss() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState$ShowAlertCancelWalkUp;", "Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState;", CheckInServiceConstantsKt.PROPERTY_TITLE, "", "message", "positiveOption", "positiveOptionAccessibility", "negativeOption", "negativeOptionAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getPositiveOption", "getPositiveOptionAccessibility", "getNegativeOption", "getNegativeOptionAccessibility", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowAlertCancelWalkUp extends WalkUpListCancelFragmentState {
        public static final int $stable = 0;

        @NotNull
        private final String message;

        @NotNull
        private final String negativeOption;

        @NotNull
        private final String negativeOptionAccessibility;

        @NotNull
        private final String positiveOption;

        @NotNull
        private final String positiveOptionAccessibility;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowAlertCancelWalkUp(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
            super(null);
            Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
            Intrinsics.checkNotNullParameter(str2, "message");
            Intrinsics.checkNotNullParameter(str3, "positiveOption");
            Intrinsics.checkNotNullParameter(str4, "positiveOptionAccessibility");
            Intrinsics.checkNotNullParameter(str5, "negativeOption");
            Intrinsics.checkNotNullParameter(str6, "negativeOptionAccessibility");
            this.title = str;
            this.message = str2;
            this.positiveOption = str3;
            this.positiveOptionAccessibility = str4;
            this.negativeOption = str5;
            this.negativeOptionAccessibility = str6;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getNegativeOption() {
            return this.negativeOption;
        }

        @NotNull
        public final String getNegativeOptionAccessibility() {
            return this.negativeOptionAccessibility;
        }

        @NotNull
        public final String getPositiveOption() {
            return this.positiveOption;
        }

        @NotNull
        public final String getPositiveOptionAccessibility() {
            return this.positiveOptionAccessibility;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState$ShowErrorBanner;", "Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState;", "errorTitle", "", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorTitle", "()Ljava/lang/String;", "getErrorMessage", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowErrorBanner extends WalkUpListCancelFragmentState {
        public static final int $stable = 0;

        @NotNull
        private final String errorMessage;

        @NotNull
        private final String errorTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowErrorBanner(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "errorTitle");
            Intrinsics.checkNotNullParameter(str2, "errorMessage");
            this.errorTitle = str;
            this.errorMessage = str2;
        }

        @NotNull
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        public final String getErrorTitle() {
            return this.errorTitle;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState$ShowLoading;", "Lcom/disney/wdpro/dinecheckin/walkup/cancel/model/WalkUpListCancelFragmentState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowLoading extends WalkUpListCancelFragmentState {
        public static final int $stable = 0;

        @NotNull
        public static final ShowLoading INSTANCE = new ShowLoading();

        private ShowLoading() {
            super(null);
        }
    }

    public /* synthetic */ WalkUpListCancelFragmentState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private WalkUpListCancelFragmentState() {
    }
}
