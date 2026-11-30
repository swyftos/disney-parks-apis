package com.disney.wdpro.ma.orion.pam.payments.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.lifecycle.f0;
import androidx.lifecycle.u;
import androidx.lifecycle.v1;
import androidx.lifecycle.z0;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporterImpl;
import com.disney.wdpro.ma.orion.pam.payments.ui.di.OrionPamPaymentsActivityDependencyInjector;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickPaymentFragment;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamPaymentNavigatorProvider;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;
import po0.j;
import yn.e;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\b'\u0018\u0000 d2\u00020\u00012\u00020\u00022\u00020\u0003:\u0003efdB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0015¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001bH\u0016¢\u0006\u0004\b!\u0010\u001eJ3\u0010(\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u001b2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010'\u001a\u00020\u001bH\u0016¢\u0006\u0004\b(\u0010)J'\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u001b2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J+\u00104\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020201H\u0016¢\u0006\u0004\b4\u00105J!\u00107\u001a\u00020\b2\u0006\u00106\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\b2\u0006\u00109\u001a\u000202H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020\u001bH\u0016¢\u0006\u0004\b=\u0010\u001eJ\u000f\u0010>\u001a\u00020\bH\u0017¢\u0006\u0004\b>\u0010\u0005J\u000f\u0010?\u001a\u00020\bH\u0014¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010A\u001a\u00020@H&¢\u0006\u0004\bA\u0010BR\u001a\u0010C\u001a\u00020\u001b8\u0014X\u0094D¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\"\u0010G\u001a\u00020@8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010B\"\u0004\bJ\u0010KR(\u0010N\u001a\b\u0012\u0004\u0012\u00020M0L8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001b\u0010_\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0016\u0010`\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010b\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010c¨\u0006g"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity;", "Lcom/disney/wdpro/ma/view_commons/modal/MABottomSheetActivity;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$OnPaymentReadyListener;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/OrionPamPaymentNavigatorProvider;", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;", "configuration", "", "startOneClickFlow", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;)V", "handleState", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "onAppliedAmountChange", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "canModify", "onCanModifyAmount", "(Z)V", "onCameraRequest", "loading", "onLoading", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "cards", "", "error", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "ready", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onReadyToProcess", "(ZLjava/util/List;)V", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "", "", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "loaded", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", ItineraryHybridActivity.TITlE_PARAM, "updatePaymentHeader", "(Ljava/lang/String;)V", "compact", "isViewCompact", "onBackPressed", "onBottomSheetDismiss", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/di/OrionPamPaymentsActivityDependencyInjector;", "injectActivity", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/di/OrionPamPaymentsActivityDependencyInjector;", "hasModalDash", "Z", "getHasModalDash", "()Z", "paymentsSubComponent", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/di/OrionPamPaymentsActivityDependencyInjector;", "getPaymentsSubComponent$orion_pam_payments_release", "setPaymentsSubComponent$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/di/OrionPamPaymentsActivityDependencyInjector;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel;", "paymentBtnViewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getPaymentBtnViewModelFactory$orion_pam_payments_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setPaymentBtnViewModelFactory$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "newRelicReporter", "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "getNewRelicReporter$orion_pam_payments_release", "()Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;", "setNewRelicReporter$orion_pam_payments_release", "(Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter;)V", "paymentFeedViewModel$delegate", "Lkotlin/Lazy;", "getPaymentFeedViewModel", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentBtnFeedViewModel;", "paymentFeedViewModel", "_navigator", "Lcom/disney/wdpro/aligator/c;", "orderIdForNewRelic", "Ljava/lang/String;", "Companion", "PaymentSheetConfiguration", "PaymentSheetResult", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamPaymentsSheetActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamPaymentsSheetActivity.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity\n+ 2 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$2\n*L\n1#1,282:1\n9#2,4:283\n16#3,3:287\n19#3:291\n16#4:290\n*S KotlinDebug\n*F\n+ 1 OrionPamPaymentsSheetActivity.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity\n*L\n73#1:283,4\n56#1:287,3\n56#1:291\n56#1:290\n*E\n"})
public abstract class OrionPamPaymentsSheetActivity extends MABottomSheetActivity implements PaymentFragment.OnPaymentReadyListener, OrionPamPaymentNavigatorProvider {
    private static final int ALPHA_80_PERCENT = 204;
    private c _navigator;

    @Inject
    public OrionPamNewRelicReporter newRelicReporter;

    @Nullable
    private String orderIdForNewRelic;

    @Inject
    public MAViewModelFactory<OrionPamPaymentBtnFeedViewModel> paymentBtnViewModelFactory;
    public OrionPamPaymentsActivityDependencyInjector paymentsSubComponent;
    public static final int $stable = 8;
    private final boolean hasModalDash = true;

    /* JADX INFO: renamed from: paymentFeedViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy paymentFeedViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.a
        public final Object invoke() {
            return OrionPamPaymentsSheetActivity.paymentFeedViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetResult;", "Landroid/os/Parcelable;", "<init>", "()V", "TimerExpired", "BookingFail", "BookingSuccess", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetResult$BookingFail;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetResult$BookingSuccess;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetResult$TimerExpired;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PaymentSheetResult implements Parcelable {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetResult$BookingFail;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetResult;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class BookingFail extends PaymentSheetResult {
            public static final int $stable = 0;

            @NotNull
            public static final BookingFail INSTANCE = new BookingFail();

            @NotNull
            public static final Parcelable.Creator<BookingFail> CREATOR = new Creator();

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class Creator implements Parcelable.Creator<BookingFail> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final BookingFail createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return BookingFail.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final BookingFail[] newArray(int i) {
                    return new BookingFail[i];
                }
            }

            private BookingFail() {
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

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetResult$BookingSuccess;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetResult;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class BookingSuccess extends PaymentSheetResult {
            public static final int $stable = 0;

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

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetResult$TimerExpired;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetResult;", "<init>", "()V", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class TimerExpired extends PaymentSheetResult {
            public static final int $stable = 0;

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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PaymentsAnalyticsEvent.values().length];
            try {
                iArr[PaymentsAnalyticsEvent.EditBillingAddress.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentsAnalyticsEvent.CheckoutPaymentSaveAddress.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity$handleState$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity$handleState$1", f = "OrionPamPaymentsSheetActivity.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity$handleState$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity$handleState$1$1", f = "OrionPamPaymentsSheetActivity.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00041 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ OrionPamPaymentsSheetActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00041(OrionPamPaymentsSheetActivity orionPamPaymentsSheetActivity, Continuation<? super C00041> continuation) {
                super(2, continuation);
                this.this$0 = orionPamPaymentsSheetActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00041(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    i<MAConsumeOnceEvent<OrionPamPaymentBtnFeedViewModel.PaymentCallbackEvent>> paymentCallbacksFlow = this.this$0.getPaymentFeedViewModel().getPaymentCallbacksFlow();
                    final OrionPamPaymentsSheetActivity orionPamPaymentsSheetActivity = this.this$0;
                    j jVar = new j() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.OrionPamPaymentsSheetActivity.handleState.1.1.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((MAConsumeOnceEvent<OrionPamPaymentBtnFeedViewModel.PaymentCallbackEvent>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final Object emit(MAConsumeOnceEvent<OrionPamPaymentBtnFeedViewModel.PaymentCallbackEvent> mAConsumeOnceEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                            OrionPamPaymentBtnFeedViewModel.PaymentCallbackEvent paymentCallbackEvent = (OrionPamPaymentBtnFeedViewModel.PaymentCallbackEvent) mAConsumeOnceEvent.getPayloadIfNotHandled();
                            if (paymentCallbackEvent != null) {
                                MABottomSheetActivity mABottomSheetActivity = orionPamPaymentsSheetActivity;
                                if (paymentCallbackEvent instanceof OrionPamPaymentBtnFeedViewModel.PaymentCallbackEvent.InitialPaymentState) {
                                    Boxing.boxInt(e.a("MAFlutter: OrionPamPaymentsSheetActivity.handleState, InitialState", new Object[0]));
                                } else {
                                    if (!(paymentCallbackEvent instanceof OrionPamPaymentBtnFeedViewModel.PaymentCallbackEvent.RestartFlow)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    mABottomSheetActivity.finish();
                                    mABottomSheetActivity.startActivity(mABottomSheetActivity.getIntent());
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (paymentCallbacksFlow.collect(jVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OrionPamPaymentsSheetActivity.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OrionPamPaymentsSheetActivity orionPamPaymentsSheetActivity = OrionPamPaymentsSheetActivity.this;
                u.b bVar = u.b.CREATED;
                C00041 c00041 = new C00041(orionPamPaymentsSheetActivity, null);
                this.label = 1;
                if (z0.b(orionPamPaymentsSheetActivity, bVar, c00041, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OrionPamPaymentBtnFeedViewModel getPaymentFeedViewModel() {
        return (OrionPamPaymentBtnFeedViewModel) this.paymentFeedViewModel.getValue();
    }

    private final void handleState() {
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onCreate$lambda$0(OrionPamPaymentsSheetActivity orionPamPaymentsSheetActivity) {
        orionPamPaymentsSheetActivity.setResult(0);
        super.onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionPamPaymentBtnFeedViewModel paymentFeedViewModel_delegate$lambda$0(OrionPamPaymentsSheetActivity orionPamPaymentsSheetActivity) {
        return (OrionPamPaymentBtnFeedViewModel) v1.f(orionPamPaymentsSheetActivity, orionPamPaymentsSheetActivity.getPaymentBtnViewModelFactory$orion_pam_payments_release()).a(OrionPamPaymentBtnFeedViewModel.class);
    }

    private final void startOneClickFlow(PaymentSheetConfiguration configuration) {
        this.orderIdForNewRelic = configuration.getOrderId();
        getSupportFragmentManager().r().c(getFragmentContainerId(), OrionPamOneClickPaymentFragment.INSTANCE.createInstance(configuration), OrionPamOneClickPaymentFragment.TAG).k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void attachBaseContext(@NotNull Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        Configuration configuration = new Configuration(newBase.getResources().getConfiguration());
        configuration.fontScale = 1.0f;
        applyOverrideConfiguration(configuration);
        super/*com.disney.wdpro.commons.d*/.attachBaseContext(newBase);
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

    @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamPaymentNavigatorProvider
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
    public final OrionPamNewRelicReporter getNewRelicReporter$orion_pam_payments_release() {
        OrionPamNewRelicReporter orionPamNewRelicReporter = this.newRelicReporter;
        if (orionPamNewRelicReporter != null) {
            return orionPamNewRelicReporter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("newRelicReporter");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionPamPaymentBtnFeedViewModel> getPaymentBtnViewModelFactory$orion_pam_payments_release() {
        MAViewModelFactory<OrionPamPaymentBtnFeedViewModel> mAViewModelFactory = this.paymentBtnViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentBtnViewModelFactory");
        return null;
    }

    @NotNull
    public final OrionPamPaymentsActivityDependencyInjector getPaymentsSubComponent$orion_pam_payments_release() {
        OrionPamPaymentsActivityDependencyInjector orionPamPaymentsActivityDependencyInjector = this.paymentsSubComponent;
        if (orionPamPaymentsActivityDependencyInjector != null) {
            return orionPamPaymentsActivityDependencyInjector;
        }
        Intrinsics.throwUninitializedPropertyAccessException("paymentsSubComponent");
        return null;
    }

    @NotNull
    public abstract OrionPamPaymentsActivityDependencyInjector injectActivity();

    public void isViewCompact(boolean compact) {
        super.isViewCompact(compact);
        getPaymentFeedViewModel().isViewCompact(compact);
    }

    public void onAppliedAmountChange(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        List<OrionPamPaymentsActivityEventsListenerFragment> listF0 = getSupportFragmentManager().F0();
        Intrinsics.checkNotNullExpressionValue(listF0, "getFragments(...)");
        for (OrionPamPaymentsActivityEventsListenerFragment orionPamPaymentsActivityEventsListenerFragment : listF0) {
            OrionPamPaymentsActivityEventsListenerFragment orionPamPaymentsActivityEventsListenerFragment2 = orionPamPaymentsActivityEventsListenerFragment instanceof OrionPamPaymentsActivityEventsListenerFragment ? orionPamPaymentsActivityEventsListenerFragment : null;
            if ((orionPamPaymentsActivityEventsListenerFragment2 != null ? orionPamPaymentsActivityEventsListenerFragment2.onBackPressed() : null) == OrionPamPaymentsActivityEventsListenerFragment.BackResult.CONSUMED) {
                return;
            }
        }
        OrionPamNewRelicReporter newRelicReporter$orion_pam_payments_release = getNewRelicReporter$orion_pam_payments_release();
        OrionPamNewRelicReporterImpl.Companion.AttributeType attributeType = OrionPamNewRelicReporterImpl.Companion.AttributeType.DISMISS;
        String str = this.orderIdForNewRelic;
        if (str == null) {
            str = "";
        }
        String userSwid = ((d) this).authenticationManager.getUserSwid();
        newRelicReporter$orion_pam_payments_release.reportEvent(attributeType, "OneClick has been dismissed.", new OrionPamNewRelicReporter.ReportData(str, userSwid != null ? userSwid : ""), f0.a(this));
        setResult(0);
        super.onBackPressed();
    }

    protected void onBottomSheetDismiss() {
        super.onBottomSheetDismiss();
        OrionPamNewRelicReporter newRelicReporter$orion_pam_payments_release = getNewRelicReporter$orion_pam_payments_release();
        OrionPamNewRelicReporterImpl.Companion.AttributeType attributeType = OrionPamNewRelicReporterImpl.Companion.AttributeType.DISMISS;
        String str = this.orderIdForNewRelic;
        if (str == null) {
            str = "";
        }
        String userSwid = ((d) this).authenticationManager.getUserSwid();
        newRelicReporter$orion_pam_payments_release.reportEvent(attributeType, "OneClick has been dismissed.", new OrionPamNewRelicReporter.ReportData(str, userSwid != null ? userSwid : ""), f0.a(this));
    }

    public void onCameraRequest() {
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
            parcelable = (Parcelable) intent.getParcelableExtra(OrionPamPaymentsSheetActivityKt.PAYMENT_SHEET_CONFIGURATION_ARGS, PaymentSheetConfiguration.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(OrionPamPaymentsSheetActivityKt.PAYMENT_SHEET_CONFIGURATION_ARGS);
            if (!(parcelableExtra instanceof PaymentSheetConfiguration)) {
                parcelableExtra = null;
            }
            parcelable = (PaymentSheetConfiguration) parcelableExtra;
        }
        PaymentSheetConfiguration paymentSheetConfiguration = (PaymentSheetConfiguration) parcelable;
        if (paymentSheetConfiguration == null) {
            ((d) this).crashHelper.recordHandledException(new IllegalStateException("Missing PaymentSheetConfiguration in intent extras."));
            finish();
            return;
        }
        int fragmentContainerId = getFragmentContainerId();
        com.disney.wdpro.commons.di.b application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        this._navigator = new c(this, savedInstanceState, fragmentContainerId, application.A().d());
        setPaymentsSubComponent$orion_pam_payments_release(injectActivity());
        getPaymentsSubComponent$orion_pam_payments_release().inject(this);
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
            ViewExtensionsKt.setOnDebouncedClickListener$default(backgroundViewGroup3, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.b
                public final Object invoke() {
                    return OrionPamPaymentsSheetActivity.onCreate$lambda$0(this.a);
                }
            }, 1, (Object) null);
        }
        paymentSheetConfiguration.toString();
        startOneClickFlow(paymentSheetConfiguration);
        handleState();
    }

    public /* bridge */ void onError(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
        super/*com.disney.wdpro.paymentsui.utils.DpayListener*/.onError(str, str2, th);
    }

    public void onLoading(boolean loading) {
        super.onLoading(loading);
    }

    public /* bridge */ void onOneClickPaymentEvent(@NotNull DisplayCard displayCard) {
        super.onOneClickPaymentEvent(displayCard);
    }

    public void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> cards) {
        Objects.toString(cards);
        getPaymentFeedViewModel().onReadyToProcessResult(ready, cards);
    }

    public void onSessionLoaded(boolean loaded, @Nullable Throwable error) {
        if (error != null) {
            error.toString();
        }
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

    public final void setNewRelicReporter$orion_pam_payments_release(@NotNull OrionPamNewRelicReporter orionPamNewRelicReporter) {
        Intrinsics.checkNotNullParameter(orionPamNewRelicReporter, "<set-?>");
        this.newRelicReporter = orionPamNewRelicReporter;
    }

    public final void setPaymentBtnViewModelFactory$orion_pam_payments_release(@NotNull MAViewModelFactory<OrionPamPaymentBtnFeedViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.paymentBtnViewModelFactory = mAViewModelFactory;
    }

    public final void setPaymentsSubComponent$orion_pam_payments_release(@NotNull OrionPamPaymentsActivityDependencyInjector orionPamPaymentsActivityDependencyInjector) {
        Intrinsics.checkNotNullParameter(orionPamPaymentsActivityDependencyInjector, "<set-?>");
        this.paymentsSubComponent = orionPamPaymentsActivityDependencyInjector;
    }

    public void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        super.trackAction(event, contextMap);
        int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
        if (i == 1 || i == 2) {
            getPaymentFeedViewModel().onSavedBillingAddress();
        }
    }

    public void updatePaymentHeader(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, ItineraryHybridActivity.TITlE_PARAM);
        super.updatePaymentHeader(title);
        getPaymentFeedViewModel().updatePaymentHeader(title);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002/0BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJb\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0017J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u000fJ\u001a\u0010$\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u0019R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010\u001bR%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b,\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010\u001e¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;", "Landroid/os/Parcelable;", "", EADetailsManagerImpl.ORDER_ID, "", "offerRemainingSeconds", "", "flutterAnalyticsData", "", "flutterAnalyticsValues", "", "showLoadingError", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "()Ljava/util/Map;", "component4", "component5", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Boolean;)Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOrderId", "Ljava/lang/Integer;", "getOfferRemainingSeconds", "Ljava/util/Map;", "getFlutterAnalyticsData", "getFlutterAnalyticsValues", "Ljava/lang/Boolean;", "getShowLoadingError", "OrderType", "ExternalNavigationData", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentSheetConfiguration implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<PaymentSheetConfiguration> CREATOR = new Creator();

        @Nullable
        private final Map<String, String> flutterAnalyticsData;

        @Nullable
        private final Map<String, Object> flutterAnalyticsValues;

        @Nullable
        private final Integer offerRemainingSeconds;

        @NotNull
        private final String orderId;

        @Nullable
        private final Boolean showLoadingError;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PaymentSheetConfiguration> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PaymentSheetConfiguration createFromParcel(Parcel parcel) {
                LinkedHashMap linkedHashMap;
                LinkedHashMap linkedHashMap2;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                if (parcel.readInt() == 0) {
                    linkedHashMap = null;
                } else {
                    int i = parcel.readInt();
                    linkedHashMap = new LinkedHashMap(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        linkedHashMap.put(parcel.readString(), parcel.readString());
                    }
                }
                if (parcel.readInt() == 0) {
                    linkedHashMap2 = null;
                } else {
                    int i3 = parcel.readInt();
                    linkedHashMap2 = new LinkedHashMap(i3);
                    for (int i4 = 0; i4 != i3; i4++) {
                        linkedHashMap2.put(parcel.readString(), parcel.readValue(PaymentSheetConfiguration.class.getClassLoader()));
                    }
                }
                return new PaymentSheetConfiguration(string, numValueOf, linkedHashMap, linkedHashMap2, parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PaymentSheetConfiguration[] newArray(int i) {
                return new PaymentSheetConfiguration[i];
            }
        }

        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration$ExternalNavigationData;", "Landroid/os/Parcelable;", "originDeeplink", "", "completionDeeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOriginDeeplink", "()Ljava/lang/String;", "getCompletionDeeplink", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ExternalNavigationData implements Parcelable {
            public static final int $stable = 0;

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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/OrionPamPaymentsSheetActivity$PaymentSheetConfiguration$OrderType;", "", "<init>", "(Ljava/lang/String;I)V", "PAM", "ULTIMATE", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum OrderType {
            PAM,
            ULTIMATE;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<OrderType> getEntries() {
                return $ENTRIES;
            }
        }

        public PaymentSheetConfiguration(@NotNull String str, @Nullable Integer num, @Nullable Map<String, String> map, @Nullable Map<String, ? extends Object> map2, @Nullable Boolean bool) {
            Intrinsics.checkNotNullParameter(str, EADetailsManagerImpl.ORDER_ID);
            this.orderId = str;
            this.offerRemainingSeconds = num;
            this.flutterAnalyticsData = map;
            this.flutterAnalyticsValues = map2;
            this.showLoadingError = bool;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PaymentSheetConfiguration copy$default(PaymentSheetConfiguration paymentSheetConfiguration, String str, Integer num, Map map, Map map2, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = paymentSheetConfiguration.orderId;
            }
            if ((i & 2) != 0) {
                num = paymentSheetConfiguration.offerRemainingSeconds;
            }
            if ((i & 4) != 0) {
                map = paymentSheetConfiguration.flutterAnalyticsData;
            }
            if ((i & 8) != 0) {
                map2 = paymentSheetConfiguration.flutterAnalyticsValues;
            }
            if ((i & 16) != 0) {
                bool = paymentSheetConfiguration.showLoadingError;
            }
            Boolean bool2 = bool;
            Map map3 = map;
            return paymentSheetConfiguration.copy(str, num, map3, map2, bool2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getOfferRemainingSeconds() {
            return this.offerRemainingSeconds;
        }

        @Nullable
        public final Map<String, String> component3() {
            return this.flutterAnalyticsData;
        }

        @Nullable
        public final Map<String, Object> component4() {
            return this.flutterAnalyticsValues;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Boolean getShowLoadingError() {
            return this.showLoadingError;
        }

        @NotNull
        public final PaymentSheetConfiguration copy(@NotNull String orderId, @Nullable Integer offerRemainingSeconds, @Nullable Map<String, String> flutterAnalyticsData, @Nullable Map<String, ? extends Object> flutterAnalyticsValues, @Nullable Boolean showLoadingError) {
            Intrinsics.checkNotNullParameter(orderId, EADetailsManagerImpl.ORDER_ID);
            return new PaymentSheetConfiguration(orderId, offerRemainingSeconds, flutterAnalyticsData, flutterAnalyticsValues, showLoadingError);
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
            return Intrinsics.areEqual(this.orderId, paymentSheetConfiguration.orderId) && Intrinsics.areEqual(this.offerRemainingSeconds, paymentSheetConfiguration.offerRemainingSeconds) && Intrinsics.areEqual(this.flutterAnalyticsData, paymentSheetConfiguration.flutterAnalyticsData) && Intrinsics.areEqual(this.flutterAnalyticsValues, paymentSheetConfiguration.flutterAnalyticsValues) && Intrinsics.areEqual(this.showLoadingError, paymentSheetConfiguration.showLoadingError);
        }

        @Nullable
        public final Map<String, String> getFlutterAnalyticsData() {
            return this.flutterAnalyticsData;
        }

        @Nullable
        public final Map<String, Object> getFlutterAnalyticsValues() {
            return this.flutterAnalyticsValues;
        }

        @Nullable
        public final Integer getOfferRemainingSeconds() {
            return this.offerRemainingSeconds;
        }

        @NotNull
        public final String getOrderId() {
            return this.orderId;
        }

        @Nullable
        public final Boolean getShowLoadingError() {
            return this.showLoadingError;
        }

        public int hashCode() {
            int iHashCode = this.orderId.hashCode() * 31;
            Integer num = this.offerRemainingSeconds;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Map<String, String> map = this.flutterAnalyticsData;
            int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
            Map<String, Object> map2 = this.flutterAnalyticsValues;
            int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
            Boolean bool = this.showLoadingError;
            return iHashCode4 + (bool != null ? bool.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PaymentSheetConfiguration(orderId=" + this.orderId + ", offerRemainingSeconds=" + this.offerRemainingSeconds + ", flutterAnalyticsData=" + this.flutterAnalyticsData + ", flutterAnalyticsValues=" + this.flutterAnalyticsValues + ", showLoadingError=" + this.showLoadingError + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.orderId);
            Integer num = this.offerRemainingSeconds;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
            Map<String, String> map = this.flutterAnalyticsData;
            if (map == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(map.size());
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    dest.writeString(entry.getKey());
                    dest.writeString(entry.getValue());
                }
            }
            Map<String, Object> map2 = this.flutterAnalyticsValues;
            if (map2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(map2.size());
                for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                    dest.writeString(entry2.getKey());
                    dest.writeValue(entry2.getValue());
                }
            }
            Boolean bool = this.showLoadingError;
            if (bool == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(bool.booleanValue() ? 1 : 0);
            }
        }

        public /* synthetic */ PaymentSheetConfiguration(String str, Integer num, Map map, Map map2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, num, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : map2, (i & 16) != 0 ? Boolean.FALSE : bool);
        }
    }
}
