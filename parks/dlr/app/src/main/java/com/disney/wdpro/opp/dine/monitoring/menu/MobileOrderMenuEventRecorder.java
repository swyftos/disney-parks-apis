package com.disney.wdpro.opp.dine.monitoring.menu;

import com.disney.wdpro.opp.dine.common.DinePlanStatus;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import hq.c;
import hq.e;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pq.d;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0005\f\r\u000e\u000f\u0010J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder;", "", "loadIcon", "", "params", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$LoadIconParams;", "loadImage", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$LoadImageParams;", "thawOffer", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ThawOfferParams;", "ddpBalance", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$DDPBalanceParams;", "LoadIconParams", "LoadImageParams", "ThawOfferParams", "DDPBalanceParams", "ErrorType", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderMenuEventRecorder {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$DDPBalanceParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Begin", "Success", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$DDPBalanceParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$DDPBalanceParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$DDPBalanceParams$Success;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class DDPBalanceParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$DDPBalanceParams$Begin;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$DDPBalanceParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "", ServicesConstants.OFFER_ID, "facilityId", "<init>", "(Lhq/e;Lhq/c;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/String;", "getOfferId", "()Ljava/lang/String;", "getFacilityId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Begin extends DDPBalanceParams {
            public static final int $stable = 0;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String offerId;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Begin(@NotNull e eVar, @Nullable String str, @Nullable String str2) {
                this(eVar, null, str, str2, 2, null);
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final String getOfferId() {
                return this.offerId;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @JvmOverloads
            public Begin(@Nullable String str, @Nullable String str2) {
                this(null, null, str, str2, 3, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Begin(@NotNull e eVar, @NotNull c cVar, @Nullable String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.logType = eVar;
                this.state = cVar;
                this.offerId = str;
                this.facilityId = str2;
            }

            public /* synthetic */ Begin(e eVar, c cVar, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.INFO : eVar, (i & 2) != 0 ? c.Begin : cVar, str, str2);
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001BM\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$DDPBalanceParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$DDPBalanceParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "", ServicesConstants.OFFER_ID, "facilityId", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "dinePlanStatus", "", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;", "errorType", "<init>", "(Lhq/e;Lhq/c;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;Ljava/lang/Throwable;Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/String;", "getOfferId", "()Ljava/lang/String;", "getFacilityId", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "getDinePlanStatus", "()Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "Ljava/lang/Throwable;", "getErrorDescription", "()Ljava/lang/Throwable;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends DDPBalanceParams {
            public static final int $stable = 8;

            @Nullable
            private final DinePlanStatus dinePlanStatus;

            @Nullable
            private final Throwable errorDescription;

            @NotNull
            private final ErrorType errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String offerId;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable DinePlanStatus dinePlanStatus, @Nullable Throwable th, @NotNull ErrorType errorType) {
                this(eVar, null, str, str2, dinePlanStatus, th, errorType, 2, null);
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
            }

            @Nullable
            public final DinePlanStatus getDinePlanStatus() {
                return this.dinePlanStatus;
            }

            @Nullable
            public final Throwable getErrorDescription() {
                return this.errorDescription;
            }

            @NotNull
            public final ErrorType getErrorType() {
                return this.errorType;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final String getOfferId() {
                return this.offerId;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@Nullable String str, @Nullable String str2, @Nullable DinePlanStatus dinePlanStatus, @Nullable Throwable th, @NotNull ErrorType errorType) {
                this(null, null, str, str2, dinePlanStatus, th, errorType, 3, null);
                Intrinsics.checkNotNullParameter(errorType, "errorType");
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull e eVar, @NotNull c cVar, @Nullable String str, @Nullable String str2, @Nullable DinePlanStatus dinePlanStatus, @Nullable Throwable th, @NotNull ErrorType errorType) {
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                String str3 = null;
                super(str3, 1, str3);
                this.logType = eVar;
                this.state = cVar;
                this.offerId = str;
                this.facilityId = str2;
                this.dinePlanStatus = dinePlanStatus;
                this.errorDescription = th;
                this.errorType = errorType;
            }

            public /* synthetic */ Failure(e eVar, c cVar, String str, String str2, DinePlanStatus dinePlanStatus, Throwable th, ErrorType errorType, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.ERROR : eVar, (i & 2) != 0 ? c.Failure : cVar, str, str2, dinePlanStatus, th, errorType);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$DDPBalanceParams$Success;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$DDPBalanceParams;", "Lhq/e;", "logType", "Lhq/c;", "state", "", ServicesConstants.OFFER_ID, "facilityId", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "dinePlanStatus", "<init>", "(Lhq/e;Lhq/c;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;)V", "Lhq/e;", "getLogType", "()Lhq/e;", "Lhq/c;", "getState", "()Lhq/c;", "Ljava/lang/String;", "getOfferId", "()Ljava/lang/String;", "getFacilityId", "Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "getDinePlanStatus", "()Lcom/disney/wdpro/opp/dine/common/DinePlanStatus;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends DDPBalanceParams {
            public static final int $stable = 8;

            @Nullable
            private final DinePlanStatus dinePlanStatus;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String offerId;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Success(@NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable DinePlanStatus dinePlanStatus) {
                this(eVar, null, str, str2, dinePlanStatus, 2, null);
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            @Nullable
            public final DinePlanStatus getDinePlanStatus() {
                return this.dinePlanStatus;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final String getOfferId() {
                return this.offerId;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @JvmOverloads
            public Success(@Nullable String str, @Nullable String str2, @Nullable DinePlanStatus dinePlanStatus) {
                this(null, null, str, str2, dinePlanStatus, 3, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Success(@NotNull e eVar, @NotNull c cVar, @Nullable String str, @Nullable String str2, @Nullable DinePlanStatus dinePlanStatus) {
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(cVar, "state");
                String str3 = null;
                super(str3, 1, str3);
                this.logType = eVar;
                this.state = cVar;
                this.offerId = str;
                this.facilityId = str2;
                this.dinePlanStatus = dinePlanStatus;
            }

            public /* synthetic */ Success(e eVar, c cVar, String str, String str2, DinePlanStatus dinePlanStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? e.INFO : eVar, (i & 2) != 0 ? c.Success : cVar, str, str2, dinePlanStatus);
            }
        }

        public /* synthetic */ DDPBalanceParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private DDPBalanceParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ DDPBalanceParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? d.DDPBalance.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "Services", "ThawAw", "DDPBalance", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ErrorType {
        Services,
        ThawAw,
        DDPBalance;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$LoadIconParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$LoadIconParams$Failure;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class LoadIconParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$LoadIconParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$LoadIconParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;", "errorType", "", "categoryName", ServicesConstants.CATEGORY_ID, "url", "facilityId", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;", "Ljava/lang/String;", "getCategoryName", "()Ljava/lang/String;", "getCategoryId", "getUrl", "getFacilityId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends LoadIconParams {
            public static final int $stable = 0;

            @Nullable
            private final String categoryId;

            @Nullable
            private final String categoryName;

            @NotNull
            private final ErrorType errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            @Nullable
            private final String url;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this(cVar, eVar, null, str, str2, str3, str4, 4, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            @Nullable
            public final String getCategoryId() {
                return this.categoryId;
            }

            @Nullable
            public final String getCategoryName() {
                return this.categoryName;
            }

            @NotNull
            public final ErrorType getErrorType() {
                return this.errorType;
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

            @Nullable
            public final String getUrl() {
                return this.url;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this(cVar, null, null, str, str2, str3, str4, 6, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @JvmOverloads
            public Failure(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this(null, null, null, str, str2, str3, str4, 7, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull ErrorType errorType, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.errorType = errorType;
                this.categoryName = str;
                this.categoryId = str2;
                this.url = str3;
                this.facilityId = str4;
            }

            public /* synthetic */ Failure(c cVar, e eVar, ErrorType errorType, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, (i & 4) != 0 ? ErrorType.Services : errorType, str, str2, str3, str4);
            }
        }

        public /* synthetic */ LoadIconParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private LoadIconParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ LoadIconParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? d.LoadIcon.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$LoadImageParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$LoadImageParams$Failure;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class LoadImageParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$LoadImageParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$LoadImageParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;", "errorType", "", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, "productId", "url", "facilityId", "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;", "Ljava/lang/String;", "getProductName", "()Ljava/lang/String;", "getProductId", "getUrl", "getFacilityId", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends LoadImageParams {
            public static final int $stable = 0;

            @NotNull
            private final ErrorType errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @Nullable
            private final String productId;

            @Nullable
            private final String productName;

            @NotNull
            private final c state;

            @Nullable
            private final String url;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this(cVar, eVar, null, str, str2, str3, str4, 4, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            @NotNull
            public final ErrorType getErrorType() {
                return this.errorType;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final e getLogType() {
                return this.logType;
            }

            @Nullable
            public final String getProductId() {
                return this.productId;
            }

            @Nullable
            public final String getProductName() {
                return this.productName;
            }

            @NotNull
            public final c getState() {
                return this.state;
            }

            @Nullable
            public final String getUrl() {
                return this.url;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this(cVar, null, null, str, str2, str3, str4, 6, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @JvmOverloads
            public Failure(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                this(null, null, null, str, str2, str3, str4, 7, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull ErrorType errorType, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                String str5 = null;
                super(str5, 1, str5);
                this.state = cVar;
                this.logType = eVar;
                this.errorType = errorType;
                this.productName = str;
                this.productId = str2;
                this.url = str3;
                this.facilityId = str4;
            }

            public /* synthetic */ Failure(c cVar, e eVar, ErrorType errorType, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, (i & 4) != 0 ? ErrorType.Services : errorType, str, str2, str3, str4);
            }
        }

        public /* synthetic */ LoadImageParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private LoadImageParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ LoadImageParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? d.LoadImage.getEvent() : str, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\bB\u0013\b\u0004\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ThawOfferParams;", "", "eventName", "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", "Failure", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ThawOfferParams$Failure;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ThawOfferParams {
        public static final int $stable = 0;

        @NotNull
        private final String eventName;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ThawOfferParams$Failure;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ThawOfferParams;", "Lhq/c;", "state", "Lhq/e;", "logType", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;", "errorType", "", "facilityId", OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION, "<init>", "(Lhq/c;Lhq/e;Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;)V", "Lhq/c;", "getState", "()Lhq/c;", "Lhq/e;", "getLogType", "()Lhq/e;", "Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;", "getErrorType", "()Lcom/disney/wdpro/opp/dine/monitoring/menu/MobileOrderMenuEventRecorder$ErrorType;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "getErrorDescription", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Failure extends ThawOfferParams {
            public static final int $stable = 0;

            @NotNull
            private final ErrorType errorDescription;

            @NotNull
            private final ErrorType errorType;

            @Nullable
            private final String facilityId;

            @NotNull
            private final e logType;

            @NotNull
            private final c state;

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull ErrorType errorType, @Nullable String str) {
                this(cVar, eVar, errorType, str, null, 16, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
            }

            @NotNull
            public final ErrorType getErrorDescription() {
                return this.errorDescription;
            }

            @NotNull
            public final ErrorType getErrorType() {
                return this.errorType;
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

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @Nullable String str) {
                this(cVar, eVar, null, str, null, 20, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @JvmOverloads
            public Failure(@NotNull c cVar, @Nullable String str) {
                this(cVar, null, null, str, null, 22, null);
                Intrinsics.checkNotNullParameter(cVar, "state");
            }

            @JvmOverloads
            public Failure(@Nullable String str) {
                this(null, null, null, str, null, 23, null);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            @JvmOverloads
            public Failure(@NotNull c cVar, @NotNull e eVar, @NotNull ErrorType errorType, @Nullable String str, @NotNull ErrorType errorType2) {
                Intrinsics.checkNotNullParameter(cVar, "state");
                Intrinsics.checkNotNullParameter(eVar, "logType");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(errorType2, OppServicesCrashHelper.OPP_SERVICES_ERROR_DESCRIPTION);
                String str2 = null;
                super(str2, 1, str2);
                this.state = cVar;
                this.logType = eVar;
                this.errorType = errorType;
                this.facilityId = str;
                this.errorDescription = errorType2;
            }

            public /* synthetic */ Failure(c cVar, e eVar, ErrorType errorType, String str, ErrorType errorType2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? c.Failure : cVar, (i & 2) != 0 ? e.ERROR : eVar, (i & 4) != 0 ? ErrorType.Services : errorType, str, (i & 16) != 0 ? ErrorType.ThawAw : errorType2);
            }
        }

        public /* synthetic */ ThawOfferParams(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        @NotNull
        public final String getEventName() {
            return this.eventName;
        }

        private ThawOfferParams(String str) {
            this.eventName = str;
        }

        public /* synthetic */ ThawOfferParams(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? d.ThawOffer.getEvent() : str, null);
        }
    }

    void ddpBalance(@NotNull DDPBalanceParams params);

    void loadIcon(@NotNull LoadIconParams params);

    void loadImage(@NotNull LoadImageParams params);

    void thawOffer(@NotNull ThawOfferParams params);
}
