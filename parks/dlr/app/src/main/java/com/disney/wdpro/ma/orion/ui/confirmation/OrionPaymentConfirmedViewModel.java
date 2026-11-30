package com.disney.wdpro.ma.orion.ui.confirmation;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.OrionPaymentOrderConfirmedScreenContent;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionPaymentAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.confirmation.analytics.OrionPaymentConfirmedAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.confirmation.config.OrionPaymentConfirmedNavData;
import com.disney.wdpro.ma.orion.ui.confirmation.navigation.OrionPaymentConfirmationNavOutputs;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001*B/\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00030\rj\b\u0012\u0004\u0012\u00020\u0003`\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u0017R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001fR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020#0&8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;", "screenContentRepository", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewTypeFactory;", "viewTypeFactory", "Lcom/disney/wdpro/ma/orion/ui/confirmation/analytics/OrionPaymentConfirmedAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/confirmation/navigation/OrionPaymentConfirmationNavOutputs;", "navOutputs", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewTypeFactory;Lcom/disney/wdpro/ma/orion/ui/confirmation/analytics/OrionPaymentConfirmedAnalyticsHelper;Lcom/disney/wdpro/ma/orion/ui/confirmation/navigation/OrionPaymentConfirmationNavOutputs;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "fetchScreenContentResult", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isExpanded", "", "onPartyContainerStateChanged", "(Z)V", "onSeeImportantDetailsClicked", "()V", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData;", "navData", "initFlow", "(Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData;)V", "onViewMyVisitClicked", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewTypeFactory;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/analytics/OrionPaymentConfirmedAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/navigation/OrionPaymentConfirmationNavOutputs;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/config/OrionPaymentConfirmedNavData;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel$UiState;", "_state", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "getState", "()Landroidx/lifecycle/m0;", "state", "UiState", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPaymentConfirmedViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<UiState> _state;

    @NotNull
    private final OrionPaymentConfirmedAnalyticsHelper analyticsHelper;
    private OrionPaymentConfirmedNavData navData;

    @NotNull
    private final OrionPaymentConfirmationNavOutputs navOutputs;

    @NotNull
    private final OrionScreenContentRepository<OrionPaymentOrderConfirmedScreenContent> screenContentRepository;

    @NotNull
    private final OrionPaymentConfirmedViewTypeFactory viewTypeFactory;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel$UiState;", "", "<init>", "()V", "Loading", "Confirmed", "Error", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel$UiState$Confirmed;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel$UiState$Loading;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel$UiState$Confirmed;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel$UiState;", ServicesConstants.PRODUCTS, "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "cta", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getItems", "()Ljava/util/List;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCta", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Confirmed extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility cta;

            @NotNull
            private final List<MADiffUtilAdapterItem> items;

            @NotNull
            private final TextWithAccessibility title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Confirmed(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
                super(null);
                Intrinsics.checkNotNullParameter(list, ServicesConstants.PRODUCTS);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(textWithAccessibility2, "cta");
                this.items = list;
                this.title = textWithAccessibility;
                this.cta = textWithAccessibility2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Confirmed copy$default(Confirmed confirmed, List list, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = confirmed.items;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = confirmed.title;
                }
                if ((i & 4) != 0) {
                    textWithAccessibility2 = confirmed.cta;
                }
                return confirmed.copy(list, textWithAccessibility, textWithAccessibility2);
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> component1() {
                return this.items;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final TextWithAccessibility getCta() {
                return this.cta;
            }

            @NotNull
            public final Confirmed copy(@NotNull List<? extends MADiffUtilAdapterItem> items, @NotNull TextWithAccessibility title, @NotNull TextWithAccessibility cta) {
                Intrinsics.checkNotNullParameter(items, ServicesConstants.PRODUCTS);
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(cta, "cta");
                return new Confirmed(items, title, cta);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Confirmed)) {
                    return false;
                }
                Confirmed confirmed = (Confirmed) other;
                return Intrinsics.areEqual(this.items, confirmed.items) && Intrinsics.areEqual(this.title, confirmed.title) && Intrinsics.areEqual(this.cta, confirmed.cta);
            }

            @NotNull
            public final TextWithAccessibility getCta() {
                return this.cta;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getItems() {
                return this.items;
            }

            @NotNull
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (((this.items.hashCode() * 31) + this.title.hashCode()) * 31) + this.cta.hashCode();
            }

            @NotNull
            public String toString() {
                return "Confirmed(items=" + this.items + ", title=" + this.title + ", cta=" + this.cta + ")";
            }
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel$UiState$Error;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel$UiState;", "errorType", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "bannerActionListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "getBannerActionListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UiState {
            public static final int $stable = 8;

            @Nullable
            private final Function1<BannerAction, Unit> bannerActionListener;

            @NotNull
            private final OrionErrors errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull OrionErrors orionErrors, @Nullable Function1<? super BannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(orionErrors, "errorType");
                this.errorType = orionErrors;
                this.bannerActionListener = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, OrionErrors orionErrors, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionErrors = error.errorType;
                }
                if ((i & 2) != 0) {
                    function1 = error.bannerActionListener;
                }
                return error.copy(orionErrors, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionErrors getErrorType() {
                return this.errorType;
            }

            @Nullable
            public final Function1<BannerAction, Unit> component2() {
                return this.bannerActionListener;
            }

            @NotNull
            public final Error copy(@NotNull OrionErrors errorType, @Nullable Function1<? super BannerAction, Unit> bannerActionListener) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                return new Error(errorType, bannerActionListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.errorType, error.errorType) && Intrinsics.areEqual(this.bannerActionListener, error.bannerActionListener);
            }

            @Nullable
            public final Function1<BannerAction, Unit> getBannerActionListener() {
                return this.bannerActionListener;
            }

            @NotNull
            public final OrionErrors getErrorType() {
                return this.errorType;
            }

            public int hashCode() {
                int iHashCode = this.errorType.hashCode() * 31;
                Function1<BannerAction, Unit> function1 = this.bannerActionListener;
                return iHashCode + (function1 == null ? 0 : function1.hashCode());
            }

            @NotNull
            public String toString() {
                return "Error(errorType=" + this.errorType + ", bannerActionListener=" + this.bannerActionListener + ")";
            }

            public /* synthetic */ Error(OrionErrors orionErrors, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(orionErrors, (i & 2) != 0 ? null : function1);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel$UiState$Loading;", "Lcom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel$UiState;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loading extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionPaymentConfirmedNavData.PurchaseType.values().length];
            try {
                iArr[OrionPaymentConfirmedNavData.PurchaseType.GENIE_PLUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionPaymentConfirmedNavData.PurchaseType.LIGHTNING_LANE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.confirmation.OrionPaymentConfirmedViewModel$fetchScreenContentResult$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.confirmation.OrionPaymentConfirmedViewModel$fetchScreenContentResult$2", f = "OrionPaymentConfirmedViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionPaymentOrderConfirmedScreenContent>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPaymentConfirmedViewModel.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return OrionPaymentConfirmedViewModel.this.screenContentRepository.getScreenContent();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<OrionPaymentOrderConfirmedScreenContent>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.confirmation.OrionPaymentConfirmedViewModel$initFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.confirmation.OrionPaymentConfirmedViewModel$initFlow$1", f = "OrionPaymentConfirmedViewModel.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOrionPaymentConfirmedViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPaymentConfirmedViewModel.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel$initFlow$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,152:1\n1761#2,3:153\n*S KotlinDebug\n*F\n+ 1 OrionPaymentConfirmedViewModel.kt\ncom/disney/wdpro/ma/orion/ui/confirmation/OrionPaymentConfirmedViewModel$initFlow$1\n*L\n92#1:153,3\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ OrionPaymentConfirmedNavData $navData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OrionPaymentConfirmedNavData orionPaymentConfirmedNavData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$navData = orionPaymentConfirmedNavData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPaymentConfirmedViewModel.this.new AnonymousClass1(this.$navData, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object objFetchScreenContentResult;
            Object error;
            boolean z;
            OrionFacilityInfo facilityInfo;
            String id;
            OrionFacilityInfo facilityInfo2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionPaymentConfirmedViewModel orionPaymentConfirmedViewModel = OrionPaymentConfirmedViewModel.this;
                this.label = 1;
                objFetchScreenContentResult = orionPaymentConfirmedViewModel.fetchScreenContentResult(this);
                if (objFetchScreenContentResult == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objFetchScreenContentResult = obj;
            }
            Result.Success success = (Result) objFetchScreenContentResult;
            int i2 = 2;
            LocalTime localTime = null;
            if (success instanceof Result.Success) {
                OrionPaymentOrderConfirmedScreenContent orionPaymentOrderConfirmedScreenContent = (OrionPaymentOrderConfirmedScreenContent) success.getData();
                OrionPaymentConfirmedViewTypeFactory.ScreenState.OrderConfirmedScreenState orderConfirmedScreenState = new OrionPaymentConfirmedViewTypeFactory.ScreenState.OrderConfirmedScreenState(orionPaymentOrderConfirmedScreenContent, this.$navData.getOrderDetails(), this.$navData.getPurchasedProductDetails(), this.$navData.getParty(), new OrionPaymentConfirmedViewModel$initFlow$1$screenState$1(OrionPaymentConfirmedViewModel.this), new OrionPaymentConfirmedViewModel$initFlow$1$screenState$2(OrionPaymentConfirmedViewModel.this), this.$navData.getPriceDetails(), this.$navData.getPaymentDetails(), this.$navData.getPurchaseType(), this.$navData.getCompletionDeeplink());
                r0 r0Var = OrionPaymentConfirmedViewModel.this._state;
                Result.Success successInvoke = OrionPaymentConfirmedViewModel.this.viewTypeFactory.invoke(orderConfirmedScreenState);
                if (successInvoke instanceof Result.Success) {
                    OrionPaymentConfirmedAnalyticsHelper orionPaymentConfirmedAnalyticsHelper = OrionPaymentConfirmedViewModel.this.analyticsHelper;
                    String perGuestPrice = this.$navData.getPurchasedProductDetails().getPerGuestPrice();
                    String totalAmountPaid = this.$navData.getPaymentDetails().getTotalAmountPaid();
                    int size = this.$navData.getParty().size();
                    String confirmationNumber = this.$navData.getOrderDetails().getConfirmationNumber();
                    OrionPaymentConfirmedNavData.PurchasedProductDetails purchasedProductDetails = this.$navData.getPurchasedProductDetails();
                    OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct lightningLaneProduct = purchasedProductDetails instanceof OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct ? (OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct) purchasedProductDetails : null;
                    String type = (lightningLaneProduct == null || (facilityInfo2 = lightningLaneProduct.getFacilityInfo()) == null) ? null : facilityInfo2.getType();
                    String cardIssuer = this.$navData.getPaymentDetails().getCardType().getCardIssuer();
                    String str = "";
                    String str2 = cardIssuer == null ? "" : cardIssuer;
                    OrionPaymentConfirmedNavData.PurchaseType purchaseType = this.$navData.getPurchaseType();
                    OrionPaymentConfirmedNavData.PurchasedProductDetails purchasedProductDetails2 = this.$navData.getPurchasedProductDetails();
                    OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct lightningLaneProduct2 = purchasedProductDetails2 instanceof OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct ? (OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct) purchasedProductDetails2 : null;
                    if (lightningLaneProduct2 != null && (facilityInfo = lightningLaneProduct2.getFacilityInfo()) != null && (id = facilityInfo.getId()) != null) {
                        str = id;
                    }
                    String productId = this.$navData.getPurchasedProductDetails().getProductId();
                    LocalDate validOnDate = this.$navData.getPurchasedProductDetails().getValidOnDate();
                    OrionPaymentConfirmedNavData.PurchasedProductDetails purchasedProductDetails3 = this.$navData.getPurchasedProductDetails();
                    OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct lightningLaneProduct3 = purchasedProductDetails3 instanceof OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct ? (OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct) purchasedProductDetails3 : null;
                    LocalTime redeemStartTime = lightningLaneProduct3 != null ? lightningLaneProduct3.getRedeemStartTime() : null;
                    Set<OrionGuestModel> party = this.$navData.getParty();
                    if (!(party instanceof Collection) || !party.isEmpty()) {
                        Iterator<T> it = party.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            if (((OrionGuestModel) it.next()).isAccountHolder()) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                    orionPaymentConfirmedAnalyticsHelper.trackStateConfirmationScreenLoad(perGuestPrice, totalAmountPaid, size, confirmationNumber, type, str2, purchaseType, str, productId, validOnDate, redeemStartTime, true, z);
                    error = new UiState.Confirmed((List) successInvoke.getData(), orionPaymentOrderConfirmedScreenContent.getScreenTitle(), orionPaymentOrderConfirmedScreenContent.getCta());
                } else {
                    if (!(successInvoke instanceof Result.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    error = new UiState.Error(new OrionErrors.General(false), localTime, i2, localTime);
                }
                r0Var.setValue(error);
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                OrionPaymentConfirmedViewModel.this._state.setValue(new UiState.Error(new OrionErrors.General(false), localTime, i2, localTime));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OrionPaymentConfirmedViewModel(@NotNull OrionScreenContentRepository<OrionPaymentOrderConfirmedScreenContent> orionScreenContentRepository, @NotNull OrionPaymentConfirmedViewTypeFactory orionPaymentConfirmedViewTypeFactory, @NotNull OrionPaymentConfirmedAnalyticsHelper orionPaymentConfirmedAnalyticsHelper, @NotNull OrionPaymentConfirmationNavOutputs orionPaymentConfirmationNavOutputs) {
        Intrinsics.checkNotNullParameter(orionScreenContentRepository, "screenContentRepository");
        Intrinsics.checkNotNullParameter(orionPaymentConfirmedViewTypeFactory, "viewTypeFactory");
        Intrinsics.checkNotNullParameter(orionPaymentConfirmedAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionPaymentConfirmationNavOutputs, "navOutputs");
        this.screenContentRepository = orionScreenContentRepository;
        this.viewTypeFactory = orionPaymentConfirmedViewTypeFactory;
        this.analyticsHelper = orionPaymentConfirmedAnalyticsHelper;
        this.navOutputs = orionPaymentConfirmationNavOutputs;
        this._state = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchScreenContentResult(Continuation<? super Result<OrionPaymentOrderConfirmedScreenContent>> continuation) {
        return i.g(g1.b(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPartyContainerStateChanged(boolean isExpanded) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onSeeImportantDetailsClicked() throws NoWhenBranchMatchedException {
        OrionAnalyticsProductType orionAnalyticsProductType;
        OrionPaymentAnalyticsConstants.FlowType flowType;
        String str;
        OrionPaymentConfirmedNavData orionPaymentConfirmedNavData = this.navData;
        if (orionPaymentConfirmedNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPaymentConfirmedNavData = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[orionPaymentConfirmedNavData.getPurchaseType().ordinal()];
        if (i == 1) {
            orionAnalyticsProductType = OrionAnalyticsProductType.GENIE_PLUS;
            flowType = OrionPaymentAnalyticsConstants.FlowType.GENIE;
            str = "GENIE_PLUS";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            orionAnalyticsProductType = OrionAnalyticsProductType.INDIVIDUAL;
            flowType = OrionPaymentAnalyticsConstants.FlowType.INDIVIDUAL;
            str = "INDIVIDUAL";
        }
        this.analyticsHelper.trackImportantDetailsClickAction(flowType);
        this.navOutputs.navigateToLegalDetails(str, orionAnalyticsProductType, null);
    }

    @NotNull
    public final m0<UiState> getState() {
        return this._state;
    }

    public final void initFlow(@NotNull OrionPaymentConfirmedNavData navData) {
        Intrinsics.checkNotNullParameter(navData, "navData");
        this.navData = navData;
        this._state.setValue(UiState.Loading.INSTANCE);
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(navData, null), 3, (Object) null);
    }

    public final void onViewMyVisitClicked() {
        String id;
        OrionFacilityInfo facilityInfo;
        OrionPaymentConfirmedAnalyticsHelper orionPaymentConfirmedAnalyticsHelper = this.analyticsHelper;
        OrionPaymentConfirmedNavData orionPaymentConfirmedNavData = this.navData;
        OrionPaymentConfirmedNavData orionPaymentConfirmedNavData2 = null;
        if (orionPaymentConfirmedNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPaymentConfirmedNavData = null;
        }
        OrionPaymentConfirmedNavData.PurchaseType purchaseType = orionPaymentConfirmedNavData.getPurchaseType();
        OrionPaymentConfirmedNavData orionPaymentConfirmedNavData3 = this.navData;
        if (orionPaymentConfirmedNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPaymentConfirmedNavData3 = null;
        }
        OrionPaymentConfirmedNavData.PurchasedProductDetails purchasedProductDetails = orionPaymentConfirmedNavData3.getPurchasedProductDetails();
        OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct lightningLaneProduct = purchasedProductDetails instanceof OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct ? (OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct) purchasedProductDetails : null;
        if (lightningLaneProduct == null || (facilityInfo = lightningLaneProduct.getFacilityInfo()) == null || (id = facilityInfo.getId()) == null) {
            id = "";
        }
        OrionPaymentConfirmedNavData orionPaymentConfirmedNavData4 = this.navData;
        if (orionPaymentConfirmedNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPaymentConfirmedNavData4 = null;
        }
        LocalDate validOnDate = orionPaymentConfirmedNavData4.getPurchasedProductDetails().getValidOnDate();
        OrionPaymentConfirmedNavData orionPaymentConfirmedNavData5 = this.navData;
        if (orionPaymentConfirmedNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
            orionPaymentConfirmedNavData5 = null;
        }
        OrionPaymentConfirmedNavData.PurchasedProductDetails purchasedProductDetails2 = orionPaymentConfirmedNavData5.getPurchasedProductDetails();
        OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct lightningLaneProduct2 = purchasedProductDetails2 instanceof OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct ? (OrionPaymentConfirmedNavData.PurchasedProductDetails.LightningLaneProduct) purchasedProductDetails2 : null;
        orionPaymentConfirmedAnalyticsHelper.trackViewMyDayClickAction(purchaseType, id, validOnDate, lightningLaneProduct2 != null ? lightningLaneProduct2.getRedeemStartTime() : null);
        OrionPaymentConfirmationNavOutputs orionPaymentConfirmationNavOutputs = this.navOutputs;
        OrionPaymentConfirmedNavData orionPaymentConfirmedNavData6 = this.navData;
        if (orionPaymentConfirmedNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navData");
        } else {
            orionPaymentConfirmedNavData2 = orionPaymentConfirmedNavData6;
        }
        orionPaymentConfirmationNavOutputs.navigateToCompletion(orionPaymentConfirmedNavData2.getCompletionDeeplink());
    }
}
