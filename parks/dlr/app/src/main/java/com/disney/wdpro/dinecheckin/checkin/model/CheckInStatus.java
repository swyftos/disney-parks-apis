package com.disney.wdpro.dinecheckin.checkin.model;

import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus;", "", "<init>", "()V", "ReadyToCheckIn", "TooLate", "TooSoon", "CheckedIn", "TableReady", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus$CheckedIn;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus$ReadyToCheckIn;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus$TableReady;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus$TooLate;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus$TooSoon;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CheckInStatus {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus$CheckedIn;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus;", CheckInServiceConstantsKt.PROPERTY_TITLE, "", "body", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBody", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CheckedIn extends CheckInStatus {
        public static final int $stable = 0;

        @NotNull
        private final String body;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckedIn(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
            Intrinsics.checkNotNullParameter(str2, "body");
            this.title = str;
            this.body = str2;
        }

        @NotNull
        public final String getBody() {
            return this.body;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus$ReadyToCheckIn;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus;", CheckInServiceConstantsKt.PROPERTY_TITLE, "", "ctaText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getCtaText", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ReadyToCheckIn extends CheckInStatus {
        public static final int $stable = 0;

        @NotNull
        private final String ctaText;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReadyToCheckIn(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
            Intrinsics.checkNotNullParameter(str2, "ctaText");
            this.title = str;
            this.ctaText = str2;
        }

        @NotNull
        public final String getCtaText() {
            return this.ctaText;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus$TableReady;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus;", CheckInServiceConstantsKt.PROPERTY_TITLE, "", "body", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBody", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TableReady extends CheckInStatus {
        public static final int $stable = 0;

        @NotNull
        private final String body;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TableReady(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
            Intrinsics.checkNotNullParameter(str2, "body");
            this.title = str;
            this.body = str2;
        }

        @NotNull
        public final String getBody() {
            return this.body;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus$TooLate;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus;", CheckInServiceConstantsKt.PROPERTY_TITLE, "", "<init>", "(Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TooLate extends CheckInStatus {
        public static final int $stable = 0;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TooLate(@NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
            this.title = str;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus$TooSoon;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInStatus;", CheckInServiceConstantsKt.PROPERTY_TITLE, "", "ctaText", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getCtaText", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TooSoon extends CheckInStatus {
        public static final int $stable = 0;

        @NotNull
        private final String ctaText;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TooSoon(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
            Intrinsics.checkNotNullParameter(str2, "ctaText");
            this.title = str;
            this.ctaText = str2;
        }

        @NotNull
        public final String getCtaText() {
            return this.ctaText;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    public /* synthetic */ CheckInStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CheckInStatus() {
    }
}
