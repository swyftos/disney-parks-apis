package com.disney.wdpro.ma.orion.payments.ui.one_click.button;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0016J&\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J(\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001dH\u0016J!\u0010\"\u001a\u00020\u000b2\u0012\u0010#\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0$\"\u00020%H\u0016¢\u0006\u0002\u0010&J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u000bH\u0016J\u0017\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0002\u0010,R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/button/OrionDPayPaymentBtnFragment;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/button/OrionPaymentBtnFragment;", "<init>", "()V", "sessionConfig", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/button/OrionPaymentBtnFragment$SessionConfig;", "paymentFragment", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "getPaymentFragment", "()Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "initialize", MAAnalyticsSList.EMPTY, "config", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "updatePrice", "price", MAAnalyticsSList.EMPTY, MAAnalyticsSList.EMPTY, "updateAuthz", "token", MAAnalyticsSList.EMPTY, "reloadSession", "paymentClient", "authToken", "hmac", "processCard", "additionalParameters", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/payments/models/FraudParameter;", "([Lcom/disney/wdpro/payments/models/FraudParameter;)V", "onBackPressed", MAAnalyticsSList.EMPTY, "isReadyToPay", "extendSessionTTL", "minutes", "(Ljava/lang/Integer;)V", "Companion", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDPayPaymentBtnFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDPayPaymentBtnFragment.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/button/OrionDPayPaymentBtnFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n*L\n1#1,85:1\n9#2,4:86\n*S KotlinDebug\n*F\n+ 1 OrionDPayPaymentBtnFragment.kt\ncom/disney/wdpro/ma/orion/payments/ui/one_click/button/OrionDPayPaymentBtnFragment\n*L\n35#1:86,4\n*E\n"})
public final class OrionDPayPaymentBtnFragment extends OrionPaymentBtnFragment {

    @NotNull
    private static final String DPAY_FRAGMENT_TAG = "DPAY_FRAGMENT_TAG";

    @NotNull
    private static final String PAYMENT_SESSION_ARG = "PAYMENT_SESSION_ARG";
    private OrionPaymentBtnFragment.SessionConfig sessionConfig;

    private final PaymentFragment getPaymentFragment() {
        PaymentFragment paymentFragmentO0 = getChildFragmentManager().o0(DPAY_FRAGMENT_TAG);
        if (paymentFragmentO0 instanceof PaymentFragment) {
            return paymentFragmentO0;
        }
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionPaymentBtnFragment
    public void extendSessionTTL(@Nullable Integer minutes) {
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            paymentFragment.extendSessionTTL(minutes);
        }
    }

    @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionPaymentBtnFragment
    public void initialize(@NotNull OrionPaymentBtnFragment.SessionConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Objects.toString(config);
        Bundle bundle = new Bundle();
        bundle.putParcelable(PAYMENT_SESSION_ARG, config);
        setArguments(bundle);
    }

    @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionPaymentBtnFragment
    public void isReadyToPay() {
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            paymentFragment.isReadyToPay();
        }
    }

    @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionPaymentBtnFragment
    public boolean onBackPressed() {
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            return paymentFragment.onBackPressed();
        }
        return false;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_orion_dpay_payment_btn, container, false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            OrionPaymentBtnFragment.SessionConfig sessionConfig = null;
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(PAYMENT_SESSION_ARG, OrionPaymentBtnFragment.SessionConfig.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(PAYMENT_SESSION_ARG);
                if (!(parcelable2 instanceof OrionPaymentBtnFragment.SessionConfig)) {
                    parcelable2 = null;
                }
                parcelable = (OrionPaymentBtnFragment.SessionConfig) parcelable2;
            }
            OrionPaymentBtnFragment.SessionConfig sessionConfig2 = (OrionPaymentBtnFragment.SessionConfig) parcelable;
            if (sessionConfig2 != null) {
                this.sessionConfig = sessionConfig2;
                PaymentFragment.Companion companion = PaymentFragment.Companion;
                String paymentToken = sessionConfig2.getPaymentToken();
                OrionPaymentBtnFragment.SessionConfig sessionConfig3 = this.sessionConfig;
                if (sessionConfig3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionConfig");
                    sessionConfig3 = null;
                }
                String clientId = sessionConfig3.getClientId();
                OrionPaymentBtnFragment.SessionConfig sessionConfig4 = this.sessionConfig;
                if (sessionConfig4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionConfig");
                    sessionConfig4 = null;
                }
                String authToken = sessionConfig4.getAuthToken();
                OrionPaymentBtnFragment.SessionConfig sessionConfig5 = this.sessionConfig;
                if (sessionConfig5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionConfig");
                    sessionConfig5 = null;
                }
                String hmac = sessionConfig5.getHmac();
                OrionPaymentBtnFragment.SessionConfig sessionConfig6 = this.sessionConfig;
                if (sessionConfig6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionConfig");
                } else {
                    sessionConfig = sessionConfig6;
                }
                getChildFragmentManager().r().w(R.id.dpay_fragment_container, PaymentFragment.Companion.newInstance$default(companion, paymentToken, clientId, authToken, hmac, false, false, PaymentDisplayType.ONE_CLICK, false, sessionConfig.getHmacVersion(), (DpayAnalyticsService) null, false, 1712, (Object) null), DPAY_FRAGMENT_TAG).k();
            }
        }
    }

    @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionPaymentBtnFragment
    public void processCard(@NotNull FraudParameter... additionalParameters) {
        Intrinsics.checkNotNullParameter(additionalParameters, "additionalParameters");
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            paymentFragment.processCards((FraudParameter[]) Arrays.copyOf(additionalParameters, additionalParameters.length));
        }
    }

    @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionPaymentBtnFragment
    public void reloadSession(@NotNull String token, @NotNull String paymentClient, @NotNull String authToken, @NotNull String hmac) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(hmac, "hmac");
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            PaymentFragment.reloadSession$default(paymentFragment, token, paymentClient, authToken, hmac, (String) null, 16, (Object) null);
        }
    }

    @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionPaymentBtnFragment
    public void updateAuthz(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            paymentFragment.updateAuthz(token);
        }
    }

    @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionPaymentBtnFragment
    public void updatePrice(double price) {
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            paymentFragment.updatePrice(price);
        }
    }

    @Override // com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionPaymentBtnFragment
    public void updatePrice(int price) {
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            paymentFragment.updatePrice(price);
        }
    }
}
