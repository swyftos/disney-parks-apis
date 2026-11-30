package com.disney.wdpro.sag.monitoring.confirmation;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import hq.c;
import hq.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mq.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\b\tJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder;", "", "initialization", "", "params", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization;", "dvicBanner", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner;", "Initialization", "DvicBanner", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface MobileCheckoutConfirmationEventRecorder {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner$Begin;", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner$Failure;", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner$Success;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class DvicBanner {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ DvicBanner(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private DvicBanner(String str) {
            this.eventName = str;
        }

        public /* synthetic */ DvicBanner(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? b.DvicBanner.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner$Begin;", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "confirmationId", "facilityId", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getConfirmationId", "()Ljava/lang/String;", "getFacilityId", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Begin extends DvicBanner {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationId;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.confirmationId = str;
                this.facilityId = str2;
            }

            @Nullable
            public final String getConfirmationId() {
                return this.confirmationId;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner$Success;", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "confirmationId", "facilityId", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getConfirmationId", "()Ljava/lang/String;", "getFacilityId", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Success extends DvicBanner {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationId;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str3 = null;
                super(str3, 1, str3);
                this.state = cVar;
                this.logType = eVar;
                this.confirmationId = str;
                this.facilityId = str2;
            }

            @Nullable
            public final String getConfirmationId() {
                return this.confirmationId;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner$Failure;", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$DvicBanner;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "confirmationId", "facilityId", "description", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getConfirmationId", "()Ljava/lang/String;", "getFacilityId", "getDescription", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Failure extends DvicBanner {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationId;

            @Nullable
            private final String description;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable String str3) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str4 = null;
                super(str4, 1, str4);
                this.state = cVar;
                this.logType = eVar;
                this.confirmationId = str;
                this.facilityId = str2;
                this.description = str3;
            }

            @Nullable
            public final String getConfirmationId() {
                return this.confirmationId;
            }

            @Nullable
            public final String getDescription() {
                return this.description;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str, str2, str3);
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization$Begin;", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization$Failure;", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization$Success;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class Initialization {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        public /* synthetic */ Initialization(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private Initialization(String str) {
            this.eventName = str;
        }

        public /* synthetic */ Initialization(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? b.Initialization.getEvent() : str, null);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization$Failure;", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "confirmationId", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getConfirmationId", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Failure extends Initialization {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable String str) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.confirmationId = str;
            }

            @Nullable
            public final String getConfirmationId() {
                return this.confirmationId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Failure(c cVar, e eVar, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, str);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\t\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization$Begin;", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "confirmationId", "", "isNewPurchase", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Z)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getConfirmationId", "()Ljava/lang/String;", "Z", "()Z", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Begin extends Initialization {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationId;
            private final boolean isNewPurchase;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Begin(@NotNull c cVar, @NotNull e eVar, @Nullable String str, boolean z) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.confirmationId = str;
                this.isNewPurchase = z;
            }

            @Nullable
            public final String getConfirmationId() {
                return this.confirmationId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX INFO: renamed from: isNewPurchase, reason: from getter */
            public final boolean getIsNewPurchase() {
                return this.isNewPurchase;
            }

            public /* synthetic */ Begin(c cVar, e eVar, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Begin : cVar, (i & 2) != 0 ? e.INFO : eVar, str, z);
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization$Success;", "Lcom/disney/wdpro/sag/monitoring/confirmation/MobileCheckoutConfirmationEventRecorder$Initialization;", "Lhq/c;", "state", "Lhq/e;", "logType", "", "confirmationId", "facilityId", "itemsWithQuantities", "fees", "<init>", "(Lhq/c;Lhq/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Ljava/lang/String;", "getConfirmationId", "()Ljava/lang/String;", "getFacilityId", "getItemsWithQuantities", "getFees", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Success extends Initialization {
            public static final int $stable = 0;

            @Nullable
            private final String confirmationId;

            @Nullable
            private final String facilityId;

            @Nullable
            private final String fees;

            @Nullable
            private final String itemsWithQuantities;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: Illegal instructions before constructor call */
            public Success(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.confirmationId = str;
                this.facilityId = str2;
                this.itemsWithQuantities = str3;
                this.fees = str4;
            }

            @Nullable
            public final String getConfirmationId() {
                return this.confirmationId;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @Nullable
            public final String getFees() {
                return this.fees;
            }

            @Nullable
            public final String getItemsWithQuantities() {
                return this.itemsWithQuantities;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            public /* synthetic */ Success(c cVar, e eVar, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Success : cVar, (i & 2) != 0 ? e.INFO : eVar, str, str2, str3, str4);
            }
        }
    }

    void dvicBanner(@NotNull DvicBanner params);

    void initialization(@NotNull Initialization params);
}
