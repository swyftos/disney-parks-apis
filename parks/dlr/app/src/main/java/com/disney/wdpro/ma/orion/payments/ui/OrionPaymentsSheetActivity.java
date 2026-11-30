package com.disney.wdpro.ma.orion.payments.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformation;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentFacilityInfo;
import com.disney.wdpro.ma.orion.payments.ui.di.OrionPaymentsActivityDependencyInjector;
import com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickPaymentFragment;
import com.disney.wdpro.ma.orion.payments.ui.one_click.OrionPaymentNavigatorProvider;
import com.disney.wdpro.ma.orion.payments.ui.one_click.analytics.OrionOneClickAnalyticsPassThrough;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u0000 G2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003HIGB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0015¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010 \u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u0016H\u0016¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u00162\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J!\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010\u0015J\u000f\u0010+\u001a\u00020\bH\u0017¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010-\u001a\u00020,H&¢\u0006\u0004\b-\u0010.R\u001a\u0010/\u001a\u00020\u00168\u0014X\u0094D¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\"\u00103\u001a\u00020,8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u0010.\"\u0004\b6\u00107R(\u0010:\u001a\b\u0012\u0004\u0012\u000209088\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001b\u0010D\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$OnPaymentReadyListener;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/OrionPaymentNavigatorProvider;", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;", "configuration", MAAnalyticsSList.EMPTY, "startOneClickFlow", "(Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "onAppliedAmountChange", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", MAAnalyticsSList.EMPTY, "canModify", "onCanModifyAmount", "(Z)V", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "cards", MAAnalyticsSList.EMPTY, "error", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "ready", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onReadyToProcess", "(ZLjava/util/List;)V", "loaded", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "onOneClickPaymentEvent", "onBackPressed", "Lcom/disney/wdpro/ma/orion/payments/ui/di/OrionPaymentsActivityDependencyInjector;", "injectActivity", "()Lcom/disney/wdpro/ma/orion/payments/ui/di/OrionPaymentsActivityDependencyInjector;", "hasModalDash", "Z", "getHasModalDash", "()Z", "paymentsSubComponent", "Lcom/disney/wdpro/ma/orion/payments/ui/di/OrionPaymentsActivityDependencyInjector;", "getPaymentsSubComponent$orion_payments_release", "setPaymentsSubComponent$orion_payments_release", "(Lcom/disney/wdpro/ma/orion/payments/ui/di/OrionPaymentsActivityDependencyInjector;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel;", "paymentBtnViewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getPaymentBtnViewModelFactory$orion_payments_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setPaymentBtnViewModelFactory$orion_payments_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "paymentFeedViewModel$delegate", "Lkotlin/Lazy;", "getPaymentFeedViewModel", "()Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentBtnFeedViewModel;", "paymentFeedViewModel", "_navigator", "Lcom/disney/wdpro/aligator/c;", "Companion", "PaymentSheetConfiguration", "PaymentSheetResult", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPaymentsSheetActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPaymentsSheetActivity.kt\ncom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$2\n*L\n1#1,162:1\n9#2,4:163\n16#3,3:167\n19#3:171\n16#4:170\n*S KotlinDebug\n*F\n+ 1 OrionPaymentsSheetActivity.kt\ncom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity\n*L\n50#1:163,4\n42#1:167,3\n42#1:171\n42#1:170\n*E\n"})
public abstract class OrionPaymentsSheetActivity extends MABottomSheetActivity implements PaymentFragment.OnPaymentReadyListener, OrionPaymentNavigatorProvider {
    private static final int ALPHA_80_PERCENT = 204;
    private c _navigator;

    @Inject
    public MAViewModelFactory<OrionPaymentBtnFeedViewModel> paymentBtnViewModelFactory;
    public OrionPaymentsActivityDependencyInjector paymentsSubComponent;
    private final boolean hasModalDash = true;

    /* JADX INFO: renamed from: paymentFeedViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy paymentFeedViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.payments.ui.b
        public final Object invoke() {
            return OrionPaymentsSheetActivity.paymentFeedViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002-.B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003JE\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0006\u0010\u001f\u001a\u00020 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020 HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration;", "Landroid/os/Parcelable;", "orderType", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;", "orderInformation", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "externalNavigationData", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$ExternalNavigationData;", "analyticsPassThrough", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/analytics/OrionOneClickAnalyticsPassThrough;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$ExternalNavigationData;Ljava/util/List;Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;)V", "getOrderType", "()Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;", "getOrderInformation", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "getExternalNavigationData", "()Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$ExternalNavigationData;", "getAnalyticsPassThrough", "()Ljava/util/List;", "getFacilityInfo", "()Lcom/disney/wdpro/ma/orion/payments/domain/OrionPaymentFacilityInfo;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", MAAnalyticsSList.EMPTY, "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", "toString", MAAnalyticsSList.EMPTY, "writeToParcel", MAAnalyticsSList.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "OrderType", "ExternalNavigationData", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentSheetConfiguration implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<PaymentSheetConfiguration> CREATOR = new Creator();

        @NotNull
        private final List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough;

        @NotNull
        private final ExternalNavigationData externalNavigationData;

        @Nullable
        private final OrionPaymentFacilityInfo facilityInfo;

        @NotNull
        private final OrionOrderInformation orderInformation;

        @NotNull
        private final OrderType orderType;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PaymentSheetConfiguration> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PaymentSheetConfiguration createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                OrderType orderTypeValueOf = OrderType.valueOf(parcel.readString());
                OrionOrderInformation parcelable = parcel.readParcelable(PaymentSheetConfiguration.class.getClassLoader());
                ExternalNavigationData externalNavigationDataCreateFromParcel = ExternalNavigationData.CREATOR.createFromParcel(parcel);
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                int i2 = 0;
                while (true) {
                    Object objCreateFromParcel = null;
                    if (i2 == i) {
                        break;
                    }
                    if (parcel.readInt() != 0) {
                        objCreateFromParcel = OrionOneClickAnalyticsPassThrough.CREATOR.createFromParcel(parcel);
                    }
                    arrayList.add(objCreateFromParcel);
                    i2++;
                }
                return new PaymentSheetConfiguration(orderTypeValueOf, parcelable, externalNavigationDataCreateFromParcel, arrayList, (OrionPaymentFacilityInfo) (parcel.readInt() != 0 ? OrionPaymentFacilityInfo.CREATOR.createFromParcel(parcel) : null));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PaymentSheetConfiguration[] newArray(int i) {
                return new PaymentSheetConfiguration[i];
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$ExternalNavigationData;", "Landroid/os/Parcelable;", "originDeeplink", MAAnalyticsSList.EMPTY, "completionDeeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOriginDeeplink", "()Ljava/lang/String;", "getCompletionDeeplink", "component1", "component2", "copy", "describeContents", MAAnalyticsSList.EMPTY, "equals", MAAnalyticsSList.EMPTY, "other", MAAnalyticsSList.EMPTY, "hashCode", "toString", "writeToParcel", MAAnalyticsSList.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ExternalNavigationData implements Parcelable {

            @NotNull
            public static final Parcelable.Creator<ExternalNavigationData> CREATOR = new Creator();

            @Nullable
            private final String completionDeeplink;

            @NotNull
            private final String originDeeplink;

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<ExternalNavigationData> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ExternalNavigationData createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new ExternalNavigationData(parcel.readString(), parcel.readString());
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final ExternalNavigationData[] newArray(int i) {
                    return new ExternalNavigationData[i];
                }
            }

            public ExternalNavigationData(@NotNull String str, @Nullable String str2) {
                Intrinsics.checkNotNullParameter(str, "originDeeplink");
                this.originDeeplink = str;
                this.completionDeeplink = str2;
            }

            public static /* synthetic */ ExternalNavigationData copy$default(ExternalNavigationData externalNavigationData, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = externalNavigationData.originDeeplink;
                }
                if ((i & 2) != 0) {
                    str2 = externalNavigationData.completionDeeplink;
                }
                return externalNavigationData.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getOriginDeeplink() {
                return this.originDeeplink;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCompletionDeeplink() {
                return this.completionDeeplink;
            }

            @NotNull
            public final ExternalNavigationData copy(@NotNull String originDeeplink, @Nullable String completionDeeplink) {
                Intrinsics.checkNotNullParameter(originDeeplink, "originDeeplink");
                return new ExternalNavigationData(originDeeplink, completionDeeplink);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ExternalNavigationData)) {
                    return false;
                }
                ExternalNavigationData externalNavigationData = (ExternalNavigationData) other;
                return Intrinsics.areEqual(this.originDeeplink, externalNavigationData.originDeeplink) && Intrinsics.areEqual(this.completionDeeplink, externalNavigationData.completionDeeplink);
            }

            @Nullable
            public final String getCompletionDeeplink() {
                return this.completionDeeplink;
            }

            @NotNull
            public final String getOriginDeeplink() {
                return this.originDeeplink;
            }

            public int hashCode() {
                int iHashCode = this.originDeeplink.hashCode() * 31;
                String str = this.completionDeeplink;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            @NotNull
            public String toString() {
                return "ExternalNavigationData(originDeeplink=" + this.originDeeplink + ", completionDeeplink=" + this.completionDeeplink + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeString(this.originDeeplink);
                dest.writeString(this.completionDeeplink);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;", MAAnalyticsSList.EMPTY, "<init>", "(Ljava/lang/String;I)V", "GENIE", "INDIVIDUAL", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum OrderType {
            GENIE,
            INDIVIDUAL;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<OrderType> getEntries() {
                return $ENTRIES;
            }
        }

        public PaymentSheetConfiguration(@NotNull OrderType orderType, @NotNull OrionOrderInformation orionOrderInformation, @NotNull ExternalNavigationData externalNavigationData, @NotNull List<OrionOneClickAnalyticsPassThrough> list, @Nullable OrionPaymentFacilityInfo orionPaymentFacilityInfo) {
            Intrinsics.checkNotNullParameter(orderType, "orderType");
            Intrinsics.checkNotNullParameter(orionOrderInformation, "orderInformation");
            Intrinsics.checkNotNullParameter(externalNavigationData, "externalNavigationData");
            Intrinsics.checkNotNullParameter(list, "analyticsPassThrough");
            this.orderType = orderType;
            this.orderInformation = orionOrderInformation;
            this.externalNavigationData = externalNavigationData;
            this.analyticsPassThrough = list;
            this.facilityInfo = orionPaymentFacilityInfo;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PaymentSheetConfiguration copy$default(PaymentSheetConfiguration paymentSheetConfiguration, OrderType orderType, OrionOrderInformation orionOrderInformation, ExternalNavigationData externalNavigationData, List list, OrionPaymentFacilityInfo orionPaymentFacilityInfo, int i, Object obj) {
            if ((i & 1) != 0) {
                orderType = paymentSheetConfiguration.orderType;
            }
            if ((i & 2) != 0) {
                orionOrderInformation = paymentSheetConfiguration.orderInformation;
            }
            if ((i & 4) != 0) {
                externalNavigationData = paymentSheetConfiguration.externalNavigationData;
            }
            if ((i & 8) != 0) {
                list = paymentSheetConfiguration.analyticsPassThrough;
            }
            if ((i & 16) != 0) {
                orionPaymentFacilityInfo = paymentSheetConfiguration.facilityInfo;
            }
            OrionPaymentFacilityInfo orionPaymentFacilityInfo2 = orionPaymentFacilityInfo;
            ExternalNavigationData externalNavigationData2 = externalNavigationData;
            return paymentSheetConfiguration.copy(orderType, orionOrderInformation, externalNavigationData2, list, orionPaymentFacilityInfo2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrderType getOrderType() {
            return this.orderType;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionOrderInformation getOrderInformation() {
            return this.orderInformation;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ExternalNavigationData getExternalNavigationData() {
            return this.externalNavigationData;
        }

        @NotNull
        public final List<OrionOneClickAnalyticsPassThrough> component4() {
            return this.analyticsPassThrough;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final OrionPaymentFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final PaymentSheetConfiguration copy(@NotNull OrderType orderType, @NotNull OrionOrderInformation orderInformation, @NotNull ExternalNavigationData externalNavigationData, @NotNull List<OrionOneClickAnalyticsPassThrough> analyticsPassThrough, @Nullable OrionPaymentFacilityInfo facilityInfo) {
            Intrinsics.checkNotNullParameter(orderType, "orderType");
            Intrinsics.checkNotNullParameter(orderInformation, "orderInformation");
            Intrinsics.checkNotNullParameter(externalNavigationData, "externalNavigationData");
            Intrinsics.checkNotNullParameter(analyticsPassThrough, "analyticsPassThrough");
            return new PaymentSheetConfiguration(orderType, orderInformation, externalNavigationData, analyticsPassThrough, facilityInfo);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentSheetConfiguration)) {
                return false;
            }
            PaymentSheetConfiguration paymentSheetConfiguration = (PaymentSheetConfiguration) other;
            return this.orderType == paymentSheetConfiguration.orderType && Intrinsics.areEqual(this.orderInformation, paymentSheetConfiguration.orderInformation) && Intrinsics.areEqual(this.externalNavigationData, paymentSheetConfiguration.externalNavigationData) && Intrinsics.areEqual(this.analyticsPassThrough, paymentSheetConfiguration.analyticsPassThrough) && Intrinsics.areEqual(this.facilityInfo, paymentSheetConfiguration.facilityInfo);
        }

        @NotNull
        public final List<OrionOneClickAnalyticsPassThrough> getAnalyticsPassThrough() {
            return this.analyticsPassThrough;
        }

        @NotNull
        public final ExternalNavigationData getExternalNavigationData() {
            return this.externalNavigationData;
        }

        @Nullable
        public final OrionPaymentFacilityInfo getFacilityInfo() {
            return this.facilityInfo;
        }

        @NotNull
        public final OrionOrderInformation getOrderInformation() {
            return this.orderInformation;
        }

        @NotNull
        public final OrderType getOrderType() {
            return this.orderType;
        }

        public int hashCode() {
            int iHashCode = ((((((this.orderType.hashCode() * 31) + this.orderInformation.hashCode()) * 31) + this.externalNavigationData.hashCode()) * 31) + this.analyticsPassThrough.hashCode()) * 31;
            OrionPaymentFacilityInfo orionPaymentFacilityInfo = this.facilityInfo;
            return iHashCode + (orionPaymentFacilityInfo == null ? 0 : orionPaymentFacilityInfo.hashCode());
        }

        @NotNull
        public String toString() {
            return "PaymentSheetConfiguration(orderType=" + this.orderType + ", orderInformation=" + this.orderInformation + ", externalNavigationData=" + this.externalNavigationData + ", analyticsPassThrough=" + this.analyticsPassThrough + ", facilityInfo=" + this.facilityInfo + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.orderType.name());
            dest.writeParcelable(this.orderInformation, flags);
            this.externalNavigationData.writeToParcel(dest, flags);
            List<OrionOneClickAnalyticsPassThrough> list = this.analyticsPassThrough;
            dest.writeInt(list.size());
            for (OrionOneClickAnalyticsPassThrough orionOneClickAnalyticsPassThrough : list) {
                if (orionOneClickAnalyticsPassThrough == null) {
                    dest.writeInt(0);
                } else {
                    dest.writeInt(1);
                    orionOneClickAnalyticsPassThrough.writeToParcel(dest, flags);
                }
            }
            OrionPaymentFacilityInfo orionPaymentFacilityInfo = this.facilityInfo;
            if (orionPaymentFacilityInfo == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                orionPaymentFacilityInfo.writeToParcel(dest, flags);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetResult;", "Landroid/os/Parcelable;", "<init>", "()V", "TimerExpired", "BookingSuccess", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetResult$BookingSuccess;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetResult$TimerExpired;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PaymentSheetResult implements Parcelable {

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetResult$BookingSuccess;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetResult;", "<init>", "()V", "describeContents", MAAnalyticsSList.EMPTY, "writeToParcel", MAAnalyticsSList.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class BookingSuccess extends PaymentSheetResult {

            @NotNull
            public static final BookingSuccess INSTANCE = new BookingSuccess();

            @NotNull
            public static final Parcelable.Creator<BookingSuccess> CREATOR = new Creator();

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<BookingSuccess> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final BookingSuccess createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return BookingSuccess.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final BookingSuccess[] newArray(int i) {
                    return new BookingSuccess[i];
                }
            }

            private BookingSuccess() {
                super(null);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetResult$TimerExpired;", "Lcom/disney/wdpro/ma/orion/payments/ui/OrionPaymentsSheetActivity$PaymentSheetResult;", "<init>", "()V", "describeContents", MAAnalyticsSList.EMPTY, "writeToParcel", MAAnalyticsSList.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class TimerExpired extends PaymentSheetResult {

            @NotNull
            public static final TimerExpired INSTANCE = new TimerExpired();

            @NotNull
            public static final Parcelable.Creator<TimerExpired> CREATOR = new Creator();

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<TimerExpired> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final TimerExpired createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return TimerExpired.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final TimerExpired[] newArray(int i) {
                    return new TimerExpired[i];
                }
            }

            private TimerExpired() {
                super(null);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(@NotNull Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }
        }

        public /* synthetic */ PaymentSheetResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PaymentSheetResult() {
        }
    }

    private final OrionPaymentBtnFeedViewModel getPaymentFeedViewModel() {
        return (OrionPaymentBtnFeedViewModel) this.paymentFeedViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onCreate$lambda$0$0(OrionPaymentsSheetActivity orionPaymentsSheetActivity) {
        orionPaymentsSheetActivity.setResult(0);
        super.onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionPaymentBtnFeedViewModel paymentFeedViewModel_delegate$lambda$0(OrionPaymentsSheetActivity orionPaymentsSheetActivity) {
        return (OrionPaymentBtnFeedViewModel) v1.f(orionPaymentsSheetActivity, orionPaymentsSheetActivity.getPaymentBtnViewModelFactory$orion_payments_release()).a(OrionPaymentBtnFeedViewModel.class);
    }

    private final void startOneClickFlow(PaymentSheetConfiguration configuration) {
        getSupportFragmentManager().r().c(getFragmentContainerId(), OrionOneClickPaymentFragment.INSTANCE.createInstance(configuration), OrionOneClickPaymentFragment.TAG).k();
    }

    public /* bridge */ void canUseNavLink(boolean z, @Nullable CardTypeEnum cardTypeEnum) {
        super.canUseNavLink(z, cardTypeEnum);
    }

    public /* bridge */ void displayErrorMessage(@NotNull String str) {
        super.displayErrorMessage(str);
    }

    protected boolean getHasModalDash() {
        return this.hasModalDash;
    }

    @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.OrionPaymentNavigatorProvider
    @NotNull
    public c getNavigator() {
        c cVar = this._navigator;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_navigator");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionPaymentBtnFeedViewModel> getPaymentBtnViewModelFactory$orion_payments_release() {
        MAViewModelFactory<OrionPaymentBtnFeedViewModel> mAViewModelFactory = this.paymentBtnViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentBtnViewModelFactory");
        return null;
    }

    @NotNull
    public final OrionPaymentsActivityDependencyInjector getPaymentsSubComponent$orion_payments_release() {
        OrionPaymentsActivityDependencyInjector orionPaymentsActivityDependencyInjector = this.paymentsSubComponent;
        if (orionPaymentsActivityDependencyInjector != null) {
            return orionPaymentsActivityDependencyInjector;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentsSubComponent");
        return null;
    }

    @NotNull
    public abstract OrionPaymentsActivityDependencyInjector injectActivity();

    public /* bridge */ void isViewCompact(boolean z) {
        super.isViewCompact(z);
    }

    public void onAppliedAmountChange(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        List<OrionPaymentsActivityEventsListenerFragment> listE0 = getSupportFragmentManager().E0();
        Intrinsics.checkNotNullExpressionValue(listE0, "getFragments(...)");
        for (OrionPaymentsActivityEventsListenerFragment orionPaymentsActivityEventsListenerFragment : listE0) {
            OrionPaymentsActivityEventsListenerFragment orionPaymentsActivityEventsListenerFragment2 = orionPaymentsActivityEventsListenerFragment instanceof OrionPaymentsActivityEventsListenerFragment ? orionPaymentsActivityEventsListenerFragment : null;
            if ((orionPaymentsActivityEventsListenerFragment2 != null ? orionPaymentsActivityEventsListenerFragment2.onBackPressed() : null) == OrionPaymentsActivityEventsListenerFragment.BackResult.CONSUMED) {
                return;
            }
        }
        setResult(0);
        super.onBackPressed();
    }

    public /* bridge */ void onCameraRequest() {
        super.onCameraRequest();
    }

    public void onCanModifyAmount(boolean canModify) {
    }

    public void onCardsProcessed(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry) {
        getPaymentFeedViewModel().onCardsProcessed(processed, cards, error, canRetry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"MissingSuperCall"})
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        Drawable background;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(OrionPaymentsSheetActivityKt.PAYMENT_SHEET_CONFIGURATION_ARGS, PaymentSheetConfiguration.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(OrionPaymentsSheetActivityKt.PAYMENT_SHEET_CONFIGURATION_ARGS);
            if (!(parcelableExtra instanceof PaymentSheetConfiguration)) {
                parcelableExtra = null;
            }
            parcelable = (PaymentSheetConfiguration) parcelableExtra;
        }
        PaymentSheetConfiguration paymentSheetConfiguration = (PaymentSheetConfiguration) parcelable;
        if (paymentSheetConfiguration != null) {
            int fragmentContainerId = getFragmentContainerId();
            com.disney.wdpro.commons.di.b application = getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
            this._navigator = new c(this, savedInstanceState, fragmentContainerId, application.u().d());
            setPaymentsSubComponent$orion_payments_release(injectActivity());
            getPaymentsSubComponent$orion_payments_release().inject(this);
            ViewGroup backgroundViewGroup = getBackgroundViewGroup();
            if (backgroundViewGroup != null) {
                backgroundViewGroup.setBackgroundColor(androidx.core.content.a.getColor(this, R.color.hyperion_slate_900));
            }
            ViewGroup backgroundViewGroup2 = getBackgroundViewGroup();
            if (backgroundViewGroup2 != null && (background = backgroundViewGroup2.getBackground()) != null) {
                background.setAlpha(ALPHA_80_PERCENT);
            }
            ViewGroup backgroundViewGroup3 = getBackgroundViewGroup();
            if (backgroundViewGroup3 != null) {
                ViewExtensionsKt.setOnDebouncedClickListener$default(backgroundViewGroup3, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.payments.ui.a
                    public final Object invoke() {
                        return OrionPaymentsSheetActivity.onCreate$lambda$0$0(this.a);
                    }
                }, 1, (Object) null);
            }
            startOneClickFlow(paymentSheetConfiguration);
        }
    }

    public /* bridge */ void onError(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
        super/*com.disney.wdpro.paymentsui.utils.DpayListener*/.onError(str, str2, th);
    }

    public /* bridge */ void onLoading(boolean z) {
        super.onLoading(z);
    }

    public void onOneClickPaymentEvent(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        super.onOneClickPaymentEvent(card);
        Objects.toString(card);
        getPaymentFeedViewModel().onPaymentBtnClicked(card);
    }

    public void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> cards) {
        Objects.toString(cards);
        getPaymentFeedViewModel().onReadyToProcessResult(ready, cards);
    }

    public void onSessionLoaded(boolean loaded, @Nullable Throwable error) {
        Objects.toString(error);
        getPaymentFeedViewModel().sessionLoadResult(loaded, error);
    }

    public /* bridge */ void onTimerStarted(double d) {
        super.onTimerStarted(d);
    }

    public /* bridge */ void onUserEvent(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
        super.onUserEvent(paymentsAnalyticsEvent);
    }

    public /* bridge */ void sessionNeedsExtending() {
        super.sessionNeedsExtending();
    }

    public final void setPaymentBtnViewModelFactory$orion_payments_release(@NotNull MAViewModelFactory<OrionPaymentBtnFeedViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.paymentBtnViewModelFactory = mAViewModelFactory;
    }

    public final void setPaymentsSubComponent$orion_payments_release(@NotNull OrionPaymentsActivityDependencyInjector orionPaymentsActivityDependencyInjector) {
        Intrinsics.checkNotNullParameter(orionPaymentsActivityDependencyInjector, "<set-?>");
        this.paymentsSubComponent = orionPaymentsActivityDependencyInjector;
    }

    public /* bridge */ void trackAction(@NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull Map<String, String> map) {
        super.trackAction(paymentsAnalyticsEvent, map);
    }

    public /* bridge */ void updatePaymentHeader(@NotNull String str) {
        super.updatePaymentHeader(str);
    }
}
