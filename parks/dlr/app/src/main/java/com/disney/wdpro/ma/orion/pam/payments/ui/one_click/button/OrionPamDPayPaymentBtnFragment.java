package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.payments.R;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import java.util.Arrays;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 =2\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001a\u0010\u001dJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J/\u0010%\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0016¢\u0006\u0004\b%\u0010&J#\u0010*\u001a\u00020\t2\u0012\u0010)\u001a\n\u0012\u0006\b\u0001\u0012\u00020(0'\"\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u0010\u0003J\u0019\u00101\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b1\u00102R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0005\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u0010\u0006R\u0016\u00107\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u0004\u0018\u0001098BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/button/OrionPamDPayPaymentBtnFragment;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/button/OrionPamPaymentBtnFragment;", "<init>", "()V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/button/OrionPamPaymentBtnFragment$SessionConfig;", "config", "", "initialize", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/button/OrionPamPaymentBtnFragment$SessionConfig;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "price", "updatePrice", "(D)V", "", "(I)V", "", "token", "updateAuthz", "(Ljava/lang/String;)V", "paymentClient", "authToken", "hmac", "reloadSession", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "Lcom/disney/wdpro/payments/models/FraudParameter;", "additionalParameters", "processCard", "([Lcom/disney/wdpro/payments/models/FraudParameter;)V", "", "onBackPressed", "()Z", "isReadyToPay", "minutes", "extendSessionTTL", "(Ljava/lang/Integer;)V", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper", "sessionConfig", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/button/OrionPamPaymentBtnFragment$SessionConfig;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "getPaymentFragment", "()Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "paymentFragment", "Companion", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamDPayPaymentBtnFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamDPayPaymentBtnFragment.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/button/OrionPamDPayPaymentBtnFragment\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n*L\n1#1,113:1\n27#2,5:114\n9#3,4:119\n*S KotlinDebug\n*F\n+ 1 OrionPamDPayPaymentBtnFragment.kt\ncom/disney/wdpro/ma/orion/pam/payments/ui/one_click/button/OrionPamDPayPaymentBtnFragment\n*L\n34#1:114,5\n56#1:119,4\n*E\n"})
public final class OrionPamDPayPaymentBtnFragment extends OrionPamPaymentBtnFragment {

    @NotNull
    private static final String DPAY_FRAGMENT_TAG = "DPAY_FRAGMENT_TAG";

    @NotNull
    private static final String PAYMENT_SESSION_ARG = "PAYMENT_SESSION_ARG";

    @Inject
    public o crashHelper;
    private OrionPamPaymentBtnFragment.SessionConfig sessionConfig;
    public static final int $stable = 8;

    public OrionPamDPayPaymentBtnFragment() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final PaymentFragment getPaymentFragment() throws NoWhenBranchMatchedException {
        Result.Success failure;
        o crashHelper = getCrashHelper();
        try {
            PaymentFragment paymentFragmentO0 = getChildFragmentManager().o0(DPAY_FRAGMENT_TAG);
            failure = new Result.Success(paymentFragmentO0 instanceof PaymentFragment ? paymentFragmentO0 : null);
        } catch (Exception e) {
            crashHelper.recordHandledException(e);
            failure = new Result.Failure(e);
        }
        if (failure instanceof Result.Success) {
            return (PaymentFragment) failure.getData();
        }
        if (failure instanceof Result.Failure) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment
    public void extendSessionTTL(@Nullable Integer minutes) throws NoWhenBranchMatchedException {
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            paymentFragment.extendSessionTTL(minutes);
        }
    }

    @NotNull
    public final o getCrashHelper() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment
    public void initialize(@NotNull OrionPamPaymentBtnFragment.SessionConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Objects.toString(config);
        Bundle bundle = new Bundle();
        bundle.putParcelable(PAYMENT_SESSION_ARG, config);
        setArguments(bundle);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment
    public void isReadyToPay() throws NoWhenBranchMatchedException {
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            paymentFragment.isReadyToPay();
        }
    }

    @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment
    public boolean onBackPressed() {
        PaymentFragment paymentFragment;
        if (!isAdded() || (paymentFragment = getPaymentFragment()) == null) {
            return false;
        }
        return paymentFragment.onBackPressed();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_orion_pam_dpay_payment_btn, container, false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            OrionPamPaymentBtnFragment.SessionConfig sessionConfig = null;
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(PAYMENT_SESSION_ARG, OrionPamPaymentBtnFragment.SessionConfig.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(PAYMENT_SESSION_ARG);
                if (!(parcelable2 instanceof OrionPamPaymentBtnFragment.SessionConfig)) {
                    parcelable2 = null;
                }
                parcelable = (OrionPamPaymentBtnFragment.SessionConfig) parcelable2;
            }
            OrionPamPaymentBtnFragment.SessionConfig sessionConfig2 = (OrionPamPaymentBtnFragment.SessionConfig) parcelable;
            if (sessionConfig2 != null) {
                this.sessionConfig = sessionConfig2;
                PaymentFragment.Companion companion = PaymentFragment.Companion;
                String paymentToken = sessionConfig2.getPaymentToken();
                OrionPamPaymentBtnFragment.SessionConfig sessionConfig3 = this.sessionConfig;
                if (sessionConfig3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionConfig");
                    sessionConfig3 = null;
                }
                String clientId = sessionConfig3.getClientId();
                OrionPamPaymentBtnFragment.SessionConfig sessionConfig4 = this.sessionConfig;
                if (sessionConfig4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionConfig");
                    sessionConfig4 = null;
                }
                String authToken = sessionConfig4.getAuthToken();
                OrionPamPaymentBtnFragment.SessionConfig sessionConfig5 = this.sessionConfig;
                if (sessionConfig5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionConfig");
                    sessionConfig5 = null;
                }
                String hmac = sessionConfig5.getHmac();
                OrionPamPaymentBtnFragment.SessionConfig sessionConfig6 = this.sessionConfig;
                if (sessionConfig6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sessionConfig");
                } else {
                    sessionConfig = sessionConfig6;
                }
                getChildFragmentManager().r().w(R.id.pam_dpay_fragment_container, PaymentFragment.Companion.newInstance$default(companion, paymentToken, clientId, authToken, hmac, false, true, PaymentDisplayType.SHOP_DISNEY, false, sessionConfig.getHmacVersion(), (DpayAnalyticsService) null, false, 1680, (Object) null), DPAY_FRAGMENT_TAG).k();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment
    public void processCard(@NotNull FraudParameter... additionalParameters) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(additionalParameters, "additionalParameters");
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            paymentFragment.processCards((FraudParameter[]) Arrays.copyOf(additionalParameters, additionalParameters.length));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment
    public void reloadSession(@NotNull String token, @NotNull String paymentClient, @NotNull String authToken, @NotNull String hmac) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(hmac, "hmac");
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            PaymentFragment.reloadSession$default(paymentFragment, token, paymentClient, authToken, hmac, (String) null, 16, (Object) null);
        }
    }

    public final void setCrashHelper(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment
    public void updateAuthz(@NotNull String token) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(token, "token");
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            paymentFragment.updateAuthz(token);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment
    public void updatePrice(double price) throws NoWhenBranchMatchedException {
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            paymentFragment.updatePrice(price);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionPamDPayPaymentBtnFragment(@NotNull o oVar) {
        this();
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        setCrashHelper(oVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment
    public void updatePrice(int price) throws NoWhenBranchMatchedException {
        PaymentFragment paymentFragment = getPaymentFragment();
        if (paymentFragment != null) {
            paymentFragment.updatePrice(price);
        }
    }
}
