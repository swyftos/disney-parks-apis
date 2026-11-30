package com.disney.wdpro.eservices_ui.commons.checkout;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.data.dto.CheckOutDetailsData;
import com.disney.wdpro.eservices_ui.commons.data.dto.CheckoutDetails;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.eservices_ui.commons.data.repository.CheckoutRepository;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.CheckoutAnalyticsUtils;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003QRSB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0015\u001a\u00020\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001f\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\"\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0004\b \u0010!J\u000f\u0010%\u001a\u00020\u0014H\u0001¢\u0006\u0004\b#\u0010$J\u0019\u0010)\u001a\u00020\u00142\b\u0010&\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b'\u0010(J\u0019\u0010,\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b+\u0010(J)\u0010-\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b-\u0010.J!\u00101\u001a\u00020\u00142\b\u0010/\u001a\u0004\u0018\u00010\u00112\b\u00100\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0014¢\u0006\u0004\b3\u0010$J\r\u00104\u001a\u00020\u0014¢\u0006\u0004\b4\u0010$J\r\u00105\u001a\u00020\u0014¢\u0006\u0004\b5\u0010$J+\u00106\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b6\u0010.J\r\u00107\u001a\u00020\u0014¢\u0006\u0004\b7\u0010$J\r\u00108\u001a\u00020\u0014¢\u0006\u0004\b8\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010<R\u0016\u0010=\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010I\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010>R\u0018\u0010&\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010JR\u0018\u0010*\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010JR\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020@0K8F¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020D0K8F¢\u0006\u0006\u001a\u0004\bO\u0010M¨\u0006T"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/eservices_ui/commons/data/repository/CheckoutRepository;", "checkoutRepository", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/utils/CheckoutAnalyticsUtils;", "checkoutAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "commonsNewRelicUtils", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/data/repository/CheckoutRepository;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/commons/utils/CheckoutAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;)V", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutDetails;", "result", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "balance", "screenTitle", "", "showDetails", "(Lcom/disney/wdpro/eservices_ui/commons/utils/Result;Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)V", "checkoutDetails", "", "hasInvalidInformation", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutDetails;)Z", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckOutDetailsData;", "checkOutDetailsData", "setCheckoutDetailsData$resort_commons_release", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckOutDetailsData;)V", "setCheckoutDetailsData", "getCheckoutDetailsData$resort_commons_release", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckOutDetailsData;", "getCheckoutDetailsData", "setLoadingState$resort_commons_release", "()V", "setLoadingState", "title", "setTitle$resort_commons_release", "(Ljava/lang/String;)V", "setTitle", ResortConfigurationModel.MB_DESC_KEY, "setDescription$resort_commons_release", "setDescription", "loadData", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)V", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "facilityId", "updateCheckout", "(Ljava/lang/String;Ljava/lang/String;)V", "onStartCheckoutButtonClicked", "onCancelButtonClicked", "onConfirmButtonClicked", "onTryAgainButtonClicked", "onCleanEvents", "onPause", "Lcom/disney/wdpro/eservices_ui/commons/data/repository/CheckoutRepository;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Lcom/disney/wdpro/eservices_ui/commons/utils/CheckoutAnalyticsUtils;", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "updateCheckoutStart", "Z", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States;", "checkoutStatesMutableLiveData", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events;", "checkoutEventsMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "detailsData", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckOutDetailsData;", "isUpdateCheckoutDone", "Ljava/lang/String;", "Landroidx/lifecycle/m0;", "getCheckoutStatesLiveData", "()Landroidx/lifecycle/m0;", "checkoutStatesLiveData", "getCheckoutEventsLiveData", "checkoutEventsLiveData", "States", "Events", "Origin", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckoutViewModel extends r1 {

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final CheckoutAnalyticsUtils checkoutAnalyticsUtils;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Events> checkoutEventsMutableLiveData;

    @NotNull
    private final CheckoutRepository checkoutRepository;

    @NotNull
    private final r0<States> checkoutStatesMutableLiveData;

    @NotNull
    private final CommonNewRelicUtils commonsNewRelicUtils;

    @Nullable
    private String description;

    @Nullable
    private CheckOutDetailsData detailsData;
    private boolean isUpdateCheckoutDone;

    @Nullable
    private String title;
    private boolean updateCheckoutStart;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events;", "", "<init>", "()V", "StarCheckoutButtonClicked", "ConfirmationButtonClicked", "CancelButtonClicked", "TryAgainButtonClicked", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events$CancelButtonClicked;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events$ConfirmationButtonClicked;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events$StarCheckoutButtonClicked;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events$TryAgainButtonClicked;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Events {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events$CancelButtonClicked;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events;", "<init>", "()V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class CancelButtonClicked extends Events {

            @NotNull
            public static final CancelButtonClicked INSTANCE = new CancelButtonClicked();

            private CancelButtonClicked() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events$ConfirmationButtonClicked;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events;", "<init>", "()V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ConfirmationButtonClicked extends Events {

            @NotNull
            public static final ConfirmationButtonClicked INSTANCE = new ConfirmationButtonClicked();

            private ConfirmationButtonClicked() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events$StarCheckoutButtonClicked;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events;", "<init>", "()V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class StarCheckoutButtonClicked extends Events {

            @NotNull
            public static final StarCheckoutButtonClicked INSTANCE = new StarCheckoutButtonClicked();

            private StarCheckoutButtonClicked() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events$TryAgainButtonClicked;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Events;", "origin", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Origin;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Origin;)V", "getOrigin", "()Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Origin;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class TryAgainButtonClicked extends Events {

            @NotNull
            private final Origin origin;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TryAgainButtonClicked(@NotNull Origin origin) {
                super(null);
                Intrinsics.checkNotNullParameter(origin, "origin");
                this.origin = origin;
            }

            @NotNull
            public final Origin getOrigin() {
                return this.origin;
            }
        }

        public /* synthetic */ Events(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Events() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$Origin;", "", "<init>", "(Ljava/lang/String;I)V", "LOAD_CHECK_OUT", "UPDATE_CHECK_OUT", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Origin {
        LOAD_CHECK_OUT,
        UPDATE_CHECK_OUT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Origin> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States;", "", "<init>", "()V", "Loading", "Error", "UpdateError", "LoadedState", "Hidden", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States$Error;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States$Hidden;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States$LoadedState;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States$Loading;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States$UpdateError;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class States {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States$Error;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States;", "<init>", "()V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Error extends States {

            @NotNull
            public static final Error INSTANCE = new Error();

            private Error() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States$Hidden;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States;", "<init>", "()V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Hidden extends States {

            @NotNull
            public static final Hidden INSTANCE = new Hidden();

            private Hidden() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States$LoadedState;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States;", "checkoutDetails", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutDetails;", "isAdult", "", "updatedCheckout", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutDetails;ZZ)V", "getCheckoutDetails", "()Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutDetails;", "()Z", "getUpdatedCheckout", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LoadedState extends States {

            @Nullable
            private final CheckoutDetails checkoutDetails;
            private final boolean isAdult;
            private final boolean updatedCheckout;

            public LoadedState(@Nullable CheckoutDetails checkoutDetails, boolean z, boolean z2) {
                super(null);
                this.checkoutDetails = checkoutDetails;
                this.isAdult = z;
                this.updatedCheckout = z2;
            }

            @Nullable
            public final CheckoutDetails getCheckoutDetails() {
                return this.checkoutDetails;
            }

            public final boolean getUpdatedCheckout() {
                return this.updatedCheckout;
            }

            /* JADX INFO: renamed from: isAdult, reason: from getter */
            public final boolean getIsAdult() {
                return this.isAdult;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States$Loading;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States;", "<init>", "()V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loading extends States {

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States$UpdateError;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckoutViewModel$States;", "<init>", "()V", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class UpdateError extends States {

            @NotNull
            public static final UpdateError INSTANCE = new UpdateError();

            private UpdateError() {
                super(null);
            }
        }

        public /* synthetic */ States(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private States() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.checkout.CheckoutViewModel$loadData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.checkout.CheckoutViewModel$loadData$1", f = "CheckoutViewModel.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $balance;
        final /* synthetic */ ResortItem $resortItem;
        final /* synthetic */ String $screenTitle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ResortItem resortItem, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$resortItem = resortItem;
            this.$screenTitle = str;
            this.$balance = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutViewModel.this.new AnonymousClass1(this.$resortItem, this.$screenTitle, this.$balance, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Object value = CheckoutViewModel.this.checkoutStatesMutableLiveData.getValue();
                States.Loading loading = States.Loading.INSTANCE;
                if (!Intrinsics.areEqual(value, loading)) {
                    CheckOutDetailsData checkOutDetailsData = CheckoutViewModel.this.detailsData;
                    if ((checkOutDetailsData != null ? checkOutDetailsData.getCheckoutDetails() : null) == null) {
                        CheckoutViewModel.this.checkoutStatesMutableLiveData.setValue(loading);
                        CheckoutRepository checkoutRepository = CheckoutViewModel.this.checkoutRepository;
                        ResortItem resortItem = this.$resortItem;
                        String reservationNumber = resortItem != null ? resortItem.getReservationNumber() : null;
                        ResortItem resortItem2 = this.$resortItem;
                        String facilityId = resortItem2 != null ? resortItem2.getFacilityId() : null;
                        String str = this.$screenTitle;
                        this.label = 1;
                        obj = checkoutRepository.fetchCheckout(reservationNumber, facilityId, str, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        r0 r0Var = CheckoutViewModel.this.checkoutStatesMutableLiveData;
                        CheckOutDetailsData checkOutDetailsData2 = CheckoutViewModel.this.detailsData;
                        r0Var.setValue(new States.LoadedState(checkOutDetailsData2 != null ? checkOutDetailsData2.getCheckoutDetails() : null, CheckoutViewModel.this.accessManager.isLoggedInUserAdult(), CheckoutViewModel.this.isUpdateCheckoutDone));
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CheckoutViewModel.this.showDetails((Result) obj, this.$resortItem, this.$balance, this.$screenTitle);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.commons.checkout.CheckoutViewModel$updateCheckout$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.commons.checkout.CheckoutViewModel$updateCheckout$1", f = "CheckoutViewModel.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00651 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $facilityId;
        final /* synthetic */ String $reservationNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00651(String str, String str2, Continuation<? super C00651> continuation) {
            super(2, continuation);
            this.$reservationNumber = str;
            this.$facilityId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckoutViewModel.this.new C00651(this.$reservationNumber, this.$facilityId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CheckoutViewModel.this.updateCheckoutStart = true;
                Object value = CheckoutViewModel.this.checkoutStatesMutableLiveData.getValue();
                States.Loading loading = States.Loading.INSTANCE;
                if (!Intrinsics.areEqual(value, loading)) {
                    CheckoutViewModel.this.checkoutStatesMutableLiveData.setValue(loading);
                    CheckoutRepository checkoutRepository = CheckoutViewModel.this.checkoutRepository;
                    String str = this.$reservationNumber;
                    String str2 = this.$facilityId;
                    this.label = 1;
                    obj = checkoutRepository.updateCheckout(str, str2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Result result = (Result) obj;
            if (result instanceof Result.Success) {
                if (((Boolean) ((Result.Success) result).getData()).booleanValue()) {
                    CheckoutViewModel.this.updateCheckoutStart = false;
                    CheckoutViewModel.this.isUpdateCheckoutDone = true;
                    CheckoutViewModel.this.checkoutAnalyticsUtils.trackCheckoutCompleted(CheckoutViewModel.this.detailsData);
                    r0 r0Var = CheckoutViewModel.this.checkoutStatesMutableLiveData;
                    CheckOutDetailsData checkOutDetailsData = CheckoutViewModel.this.detailsData;
                    r0Var.setValue(new States.LoadedState(checkOutDetailsData != null ? checkOutDetailsData.getCheckoutDetails() : null, CheckoutViewModel.this.accessManager.isLoggedInUserAdult(), CheckoutViewModel.this.isUpdateCheckoutDone));
                } else {
                    CheckoutViewModel.this.updateCheckoutStart = false;
                    CheckoutViewModel.this.checkoutAnalyticsUtils.trackCheckoutUpdateError(CheckoutViewModel.this.detailsData);
                    CheckoutViewModel.this.checkoutStatesMutableLiveData.setValue(States.UpdateError.INSTANCE);
                }
            } else {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                CheckoutViewModel.this.updateCheckoutStart = false;
                CheckoutViewModel.this.checkoutAnalyticsUtils.trackCheckoutUpdateError(CheckoutViewModel.this.detailsData);
                CheckoutViewModel.this.checkoutStatesMutableLiveData.setValue(States.UpdateError.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public CheckoutViewModel(@NotNull CheckoutRepository checkoutRepository, @NotNull AccessManager accessManager, @NotNull CheckoutAnalyticsUtils checkoutAnalyticsUtils, @NotNull CommonNewRelicUtils commonNewRelicUtils) {
        Intrinsics.checkNotNullParameter(checkoutRepository, "checkoutRepository");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(checkoutAnalyticsUtils, "checkoutAnalyticsUtils");
        Intrinsics.checkNotNullParameter(commonNewRelicUtils, "commonsNewRelicUtils");
        this.checkoutRepository = checkoutRepository;
        this.accessManager = accessManager;
        this.checkoutAnalyticsUtils = checkoutAnalyticsUtils;
        this.commonsNewRelicUtils = commonNewRelicUtils;
        this.checkoutStatesMutableLiveData = new r0<>();
        this.checkoutEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    private final boolean hasInvalidInformation(CheckoutDetails checkoutDetails) {
        return checkoutDetails == null || !checkoutDetails.hasValidInformation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void showDetails(Result<? extends CheckoutDetails> result, ResortItem resortItem, String balance, String screenTitle) throws NoWhenBranchMatchedException {
        CheckoutDetails checkoutDetails;
        if (!(result instanceof Result.Success)) {
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.detailsData = null;
            this.checkoutAnalyticsUtils.trackCheckoutLoadError(resortItem, balance, this.title, this.description, screenTitle);
            this.checkoutStatesMutableLiveData.setValue(States.Error.INSTANCE);
            return;
        }
        CheckOutDetailsData checkOutDetailsData = new CheckOutDetailsData((CheckoutDetails) ((Result.Success) result).getData(), resortItem, balance, screenTitle);
        this.detailsData = checkOutDetailsData;
        this.commonsNewRelicUtils.trackCheckoutRetrieveInformationSuccess(checkOutDetailsData);
        CheckOutDetailsData checkOutDetailsData2 = this.detailsData;
        if (checkOutDetailsData2 != null && (checkoutDetails = checkOutDetailsData2.getCheckoutDetails()) != null && checkoutDetails.checkStatus(CheckoutDetails.HIDDEN)) {
            this.detailsData = null;
            this.checkoutStatesMutableLiveData.setValue(States.Hidden.INSTANCE);
            return;
        }
        CheckOutDetailsData checkOutDetailsData3 = this.detailsData;
        if (hasInvalidInformation(checkOutDetailsData3 != null ? checkOutDetailsData3.getCheckoutDetails() : null)) {
            this.detailsData = null;
            this.checkoutStatesMutableLiveData.setValue(States.Error.INSTANCE);
        } else {
            r0<States> r0Var = this.checkoutStatesMutableLiveData;
            CheckOutDetailsData checkOutDetailsData4 = this.detailsData;
            r0Var.setValue(new States.LoadedState(checkOutDetailsData4 != null ? checkOutDetailsData4.getCheckoutDetails() : null, this.accessManager.isLoggedInUserAdult(), this.isUpdateCheckoutDone));
            this.checkoutAnalyticsUtils.trackCheckOutVisible(this.detailsData);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getCheckoutDetailsData$resort_commons_release, reason: from getter */
    public final CheckOutDetailsData getDetailsData() {
        return this.detailsData;
    }

    @NotNull
    public final m0<Events> getCheckoutEventsLiveData() {
        return this.checkoutEventsMutableLiveData;
    }

    @NotNull
    public final m0<States> getCheckoutStatesLiveData() {
        return this.checkoutStatesMutableLiveData;
    }

    public final void loadData(@Nullable ResortItem resortItem, @NotNull String screenTitle, @Nullable String balance) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(resortItem, screenTitle, balance, null), 3, (Object) null);
    }

    public final void onCancelButtonClicked() {
        this.checkoutAnalyticsUtils.trackCheckOutCancelCTA(this.detailsData);
        this.checkoutEventsMutableLiveData.setValue(Events.CancelButtonClicked.INSTANCE);
    }

    public final void onCleanEvents() {
        this.checkoutEventsMutableLiveData.setValue((Object) null);
    }

    public final void onConfirmButtonClicked() {
        this.checkoutAnalyticsUtils.trackCheckOutContinueCTA(this.detailsData);
        this.checkoutEventsMutableLiveData.setValue(Events.ConfirmationButtonClicked.INSTANCE);
    }

    public final void onPause() {
        if (this.updateCheckoutStart) {
            return;
        }
        this.detailsData = null;
    }

    public final void onStartCheckoutButtonClicked() {
        this.checkoutAnalyticsUtils.trackCheckOutStartCTA(this.detailsData);
        this.checkoutEventsMutableLiveData.setValue(Events.StarCheckoutButtonClicked.INSTANCE);
    }

    public final void onTryAgainButtonClicked(@Nullable ResortItem resortItem, @Nullable String balance, @Nullable String screenTitle) {
        CheckOutDetailsData checkOutDetailsData = this.detailsData;
        if ((checkOutDetailsData != null ? checkOutDetailsData.getCheckoutDetails() : null) != null) {
            this.checkoutAnalyticsUtils.trackCheckoutUpdateRetryCTA(this.detailsData);
            this.checkoutEventsMutableLiveData.setValue(new Events.TryAgainButtonClicked(Origin.UPDATE_CHECK_OUT));
        } else {
            this.checkoutAnalyticsUtils.trackCheckoutLoadRetryCTA(resortItem, balance, screenTitle);
            this.checkoutEventsMutableLiveData.setValue(new Events.TryAgainButtonClicked(Origin.LOAD_CHECK_OUT));
        }
    }

    public final void setCheckoutDetailsData$resort_commons_release(@Nullable CheckOutDetailsData checkOutDetailsData) {
        this.detailsData = checkOutDetailsData;
    }

    public final void setDescription$resort_commons_release(@Nullable String description) {
        this.description = description;
    }

    public final void setLoadingState$resort_commons_release() {
        this.checkoutStatesMutableLiveData.setValue(States.Loading.INSTANCE);
    }

    public final void setTitle$resort_commons_release(@Nullable String title) {
        this.title = title;
    }

    public final void updateCheckout(@Nullable String reservationNumber, @Nullable String facilityId) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00651(reservationNumber, facilityId, null), 3, (Object) null);
    }
}
