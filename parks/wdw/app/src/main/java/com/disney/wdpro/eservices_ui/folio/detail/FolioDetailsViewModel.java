package com.disney.wdpro.eservices_ui.folio.detail;

import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import com.disney.wdpro.eservices_ui.folio.data.dto.FolioDetails;
import com.disney.wdpro.eservices_ui.folio.data.dto.FolioDetailsData;
import com.disney.wdpro.eservices_ui.folio.data.repository.FolioRepository;
import com.disney.wdpro.eservices_ui.folio.utils.FolioAnalyticsUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 K2\u00020\u00012\u00020\u0002:\u0003LMKB1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\u00192\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0012¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\"H\u0012¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0011¢\u0006\u0004\b&\u0010'J\u0011\u0010+\u001a\u0004\u0018\u00010\u0010H\u0011¢\u0006\u0004\b)\u0010*J\u0019\u0010.\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0012H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0012H\u0016¢\u0006\u0004\b2\u00101J\u0017\u00104\u001a\u00020\u00122\u0006\u00103\u001a\u00020,H\u0016¢\u0006\u0004\b4\u0010/J\u000f\u00105\u001a\u00020\u0012H\u0016¢\u0006\u0004\b5\u00101J\u000f\u00106\u001a\u00020\u0012H\u0016¢\u0006\u0004\b6\u00101J\u000f\u00107\u001a\u00020\u0012H\u0016¢\u0006\u0004\b7\u00101R\u0014\u0010\u0004\u001a\u00020\u00038\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0004\u00108R\u0014\u0010\u0006\u001a\u00020\u00058\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0006\u00109R\u0014\u0010\b\u001a\u00020\u00078\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\b\u0010:R\u0014\u0010\n\u001a\u00020\t8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\n\u0010;R\u0014\u0010\f\u001a\u00020\u000b8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\f\u0010<R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00160=8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010DR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00160E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020A0E8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010G¨\u0006N"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/eservices_ui/folio/data/repository/FolioRepository;", "folioRepository", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAnalyticsUtils;", "folioAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "<init>", "(Lcom/disney/wdpro/eservices_ui/folio/data/repository/FolioRepository;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;)V", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetailsData;", "result", "", "showDetails", "(Lcom/disney/wdpro/eservices_ui/commons/utils/Result;)V", "folioDetailsData", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States;", "getStatesFromData", "(Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetailsData;)Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States;", "", "hasNetworkConnection", "()Z", "Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetails;", "folioDetails", "hasInvalidInformation", "(Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetails;)Z", "shouldDisplayFolioDetails", "(Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetailsData;)Z", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "isExpiredReservation", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)Z", "setFolioDetailData$resort_folio_release", "(Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetailsData;)V", "setFolioDetailData", "getFolioDetailsData$resort_folio_release", "()Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetailsData;", "getFolioDetailsData", "", "reservationNumber", "loadData", "(Ljava/lang/String;)V", "onDismiss", "()V", "onBackPressed", "phoneNumber", "onPhoneNumberClicked", "startNetworkMonitoring", "stopNetworkMonitoring", "cleanDetailsData", "Lcom/disney/wdpro/eservices_ui/folio/data/repository/FolioRepository;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/commons/monitor/v;", "Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAnalyticsUtils;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Landroidx/lifecycle/r0;", "folioStatesMutableLiveData", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$Events;", "folioEventsMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetailsData;", "Landroidx/lifecycle/m0;", "getFolioStatesLiveData", "()Landroidx/lifecycle/m0;", "folioStatesLiveData", "getFolioEventsLiveData", "folioEventsLiveData", "Companion", "States", "Events", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class FolioDetailsViewModel extends r1 implements d0 {
    public static final int EXCEPTION_ERROR = 2;
    public static final int NETWORK_ERROR = 0;

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final FolioAnalyticsUtils folioAnalyticsUtils;

    @Nullable
    private FolioDetailsData folioDetailsData;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Events> folioEventsMutableLiveData;

    @NotNull
    private final FolioRepository folioRepository;

    @NotNull
    private final r0<States> folioStatesMutableLiveData;

    @NotNull
    private final v reachabilityMonitor;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$Events;", "", "<init>", "()V", "PhoneNumberClicked", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$Events$PhoneNumberClicked;", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Events {

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$Events$PhoneNumberClicked;", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$Events;", "phoneNumber", "", "<init>", "(Ljava/lang/String;)V", "getPhoneNumber", "()Ljava/lang/String;", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PhoneNumberClicked extends Events {

            @NotNull
            private final String phoneNumber;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PhoneNumberClicked(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "phoneNumber");
                this.phoneNumber = str;
            }

            @NotNull
            public final String getPhoneNumber() {
                return this.phoneNumber;
            }
        }

        public /* synthetic */ Events(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Events() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States;", "", "<init>", "()V", "Loading", "Error", "LoadedState", "Empty", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States$Empty;", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States$Error;", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States$LoadedState;", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States$Loading;", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class States {

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States$Empty;", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "lastUpdated", "", "checkOutEnabled", "", "<init>", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Z)V", "getResortItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "getLastUpdated", "()Ljava/lang/String;", "getCheckOutEnabled", "()Z", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Empty extends States {
            private final boolean checkOutEnabled;

            @Nullable
            private final String lastUpdated;

            @Nullable
            private final ResortItem resortItem;

            public Empty(@Nullable ResortItem resortItem, @Nullable String str, boolean z) {
                super(null);
                this.resortItem = resortItem;
                this.lastUpdated = str;
                this.checkOutEnabled = z;
            }

            public final boolean getCheckOutEnabled() {
                return this.checkOutEnabled;
            }

            @Nullable
            public final String getLastUpdated() {
                return this.lastUpdated;
            }

            @Nullable
            public final ResortItem getResortItem() {
                return this.resortItem;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States$Error;", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States;", "type", "", "lastUpdated", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLastUpdated", "()Ljava/lang/String;", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Error extends States {

            @Nullable
            private final String lastUpdated;

            @Nullable
            private final Integer type;

            public Error(@Nullable Integer num, @Nullable String str) {
                super(null);
                this.type = num;
                this.lastUpdated = str;
            }

            @Nullable
            public final String getLastUpdated() {
                return this.lastUpdated;
            }

            @Nullable
            public final Integer getType() {
                return this.type;
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States$LoadedState;", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States;", "folioDetails", "Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetails;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "lastUpdated", "", "multipleRooms", "", "checkOutEnabled", "<init>", "(Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetails;Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;ZZ)V", "getFolioDetails", "()Lcom/disney/wdpro/eservices_ui/folio/data/dto/FolioDetails;", "getResortItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "getLastUpdated", "()Ljava/lang/String;", "getMultipleRooms", "()Z", "getCheckOutEnabled", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LoadedState extends States {
            private final boolean checkOutEnabled;

            @Nullable
            private final FolioDetails folioDetails;

            @Nullable
            private final String lastUpdated;
            private final boolean multipleRooms;

            @Nullable
            private final ResortItem resortItem;

            public LoadedState(@Nullable FolioDetails folioDetails, @Nullable ResortItem resortItem, @Nullable String str, boolean z, boolean z2) {
                super(null);
                this.folioDetails = folioDetails;
                this.resortItem = resortItem;
                this.lastUpdated = str;
                this.multipleRooms = z;
                this.checkOutEnabled = z2;
            }

            public final boolean getCheckOutEnabled() {
                return this.checkOutEnabled;
            }

            @Nullable
            public final FolioDetails getFolioDetails() {
                return this.folioDetails;
            }

            @Nullable
            public final String getLastUpdated() {
                return this.lastUpdated;
            }

            public final boolean getMultipleRooms() {
                return this.multipleRooms;
            }

            @Nullable
            public final ResortItem getResortItem() {
                return this.resortItem;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States$Loading;", "Lcom/disney/wdpro/eservices_ui/folio/detail/FolioDetailsViewModel$States;", "<init>", "()V", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loading extends States {

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        public /* synthetic */ States(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private States() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.folio.detail.FolioDetailsViewModel$loadData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.folio.detail.FolioDetailsViewModel$loadData$1", f = "FolioDetailsViewModel.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $reservationNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$reservationNumber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FolioDetailsViewModel.this.new AnonymousClass1(this.$reservationNumber, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object value = FolioDetailsViewModel.this.folioStatesMutableLiveData.getValue();
                States.Loading loading = States.Loading.INSTANCE;
                if (!Intrinsics.areEqual(value, loading)) {
                    if (FolioDetailsViewModel.this.folioDetailsData == null) {
                        FolioDetailsViewModel.this.folioStatesMutableLiveData.setValue(loading);
                        FolioRepository folioRepository = FolioDetailsViewModel.this.folioRepository;
                        String str = this.$reservationNumber;
                        this.label = 1;
                        obj = folioRepository.fetchFolio(str, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        r0 r0Var = FolioDetailsViewModel.this.folioStatesMutableLiveData;
                        FolioDetailsViewModel folioDetailsViewModel = FolioDetailsViewModel.this;
                        r0Var.setValue(folioDetailsViewModel.getStatesFromData(folioDetailsViewModel.folioDetailsData));
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FolioDetailsViewModel.this.showDetails((Result) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public FolioDetailsViewModel(@NotNull FolioRepository folioRepository, @NotNull DateTimeUtils dateTimeUtils, @NotNull v vVar, @NotNull FolioAnalyticsUtils folioAnalyticsUtils, @NotNull AccessManager accessManager) {
        Intrinsics.checkNotNullParameter(folioRepository, "folioRepository");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(folioAnalyticsUtils, "folioAnalyticsUtils");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        this.folioRepository = folioRepository;
        this.dateTimeUtils = dateTimeUtils;
        this.reachabilityMonitor = vVar;
        this.folioAnalyticsUtils = folioAnalyticsUtils;
        this.accessManager = accessManager;
        this.folioStatesMutableLiveData = new r0<>();
        this.folioEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public States getStatesFromData(FolioDetailsData folioDetailsData) {
        if (hasInvalidInformation(folioDetailsData != null ? folioDetailsData.getFolioDetails() : null)) {
            return new States.Error(2, this.dateTimeUtils.getLastUpdatedDate());
        }
        if (shouldDisplayFolioDetails(folioDetailsData)) {
            return new States.LoadedState(folioDetailsData != null ? folioDetailsData.getFolioDetails() : null, folioDetailsData != null ? folioDetailsData.getResortItem() : null, this.dateTimeUtils.getLastUpdatedDate(), this.accessManager.hasMultipleRooms(folioDetailsData != null ? folioDetailsData.getResortItem() : null), this.accessManager.isCheckOutEnabled(folioDetailsData != null ? folioDetailsData.getResortItem() : null));
        }
        return new States.Empty(folioDetailsData != null ? folioDetailsData.getResortItem() : null, this.dateTimeUtils.getLastUpdatedDate(), this.accessManager.isCheckOutEnabled(folioDetailsData != null ? folioDetailsData.getResortItem() : null));
    }

    private boolean hasInvalidInformation(FolioDetails folioDetails) {
        return folioDetails == null || !folioDetails.hasValidInformation();
    }

    private boolean hasNetworkConnection() {
        return this.reachabilityMonitor.r() != null && this.reachabilityMonitor.r().b();
    }

    private boolean isExpiredReservation(ResortItem resortItem) {
        if (resortItem != null) {
            return this.dateTimeUtils.isExpiredReservation(resortItem);
        }
        return false;
    }

    private boolean shouldDisplayFolioDetails(FolioDetailsData folioDetailsData) {
        return (folioDetailsData == null || isExpiredReservation(folioDetailsData.getResortItem()) || !folioDetailsData.getFolioDetails().hasTransactions()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void showDetails(Result<? extends FolioDetailsData> result) throws NoWhenBranchMatchedException {
        if (result instanceof Result.Success) {
            FolioDetailsData folioDetailsData = (FolioDetailsData) ((Result.Success) result).getData();
            this.folioDetailsData = folioDetailsData;
            this.folioStatesMutableLiveData.setValue(getStatesFromData(folioDetailsData));
        } else {
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.folioDetailsData = null;
            this.folioStatesMutableLiveData.setValue(!hasNetworkConnection() ? new States.Error(0, this.dateTimeUtils.getLastUpdatedDate()) : new States.Error(2, this.dateTimeUtils.getLastUpdatedDate()));
        }
    }

    public void cleanDetailsData() {
        this.folioDetailsData = null;
    }

    @Nullable
    /* JADX INFO: renamed from: getFolioDetailsData$resort_folio_release, reason: from getter */
    public FolioDetailsData getFolioDetailsData() {
        return this.folioDetailsData;
    }

    @NotNull
    public m0<Events> getFolioEventsLiveData() {
        return this.folioEventsMutableLiveData;
    }

    @NotNull
    public m0<States> getFolioStatesLiveData() {
        return this.folioStatesMutableLiveData;
    }

    public void loadData(@Nullable String reservationNumber) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(reservationNumber, null), 3, (Object) null);
    }

    public void onBackPressed() {
        this.folioAnalyticsUtils.trackFolioDetailBackButton();
    }

    public void onDismiss() {
        this.folioAnalyticsUtils.trackFolioDetailDismissButton();
    }

    public void onPhoneNumberClicked(@NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        this.folioEventsMutableLiveData.setValue(new Events.PhoneNumberClicked(phoneNumber));
        this.folioAnalyticsUtils.trackCallGuestServices();
    }

    public void setFolioDetailData$resort_folio_release(@Nullable FolioDetailsData folioDetailsData) {
        this.folioDetailsData = folioDetailsData;
    }

    public void startNetworkMonitoring() {
        this.reachabilityMonitor.z();
    }

    public void stopNetworkMonitoring() {
        this.reachabilityMonitor.A();
    }
}
