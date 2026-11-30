package com.disney.wdpro.ma.orion.pam.payments.ui.navigation;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\n\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPamPaymentsLoginNavigatorImpl;", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/navigation/OrionPamPaymentsLoginNavigator;", "Lcom/disney/wdpro/aligator/c;", "navigator", "<init>", "(Lcom/disney/wdpro/aligator/c;)V", "Lkotlin/Function0;", "", "onLoginSuccess", "onLoginFailed", "requestReAuthentication", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/aligator/c;", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamPamPaymentsLoginNavigatorImpl implements OrionPamPaymentsLoginNavigator {
    public static final int $stable = 8;

    @NotNull
    private final c navigator;

    public OrionPamPamPaymentsLoginNavigatorImpl(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        this.navigator = cVar;
    }

    @Override // com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPaymentsLoginNavigator
    public void requestReAuthentication(@NotNull final Function0<Unit> onLoginSuccess, @NotNull final Function0<Unit> onLoginFailed) {
        Intrinsics.checkNotNullParameter(onLoginSuccess, "onLoginSuccess");
        Intrinsics.checkNotNullParameter(onLoginFailed, "onLoginFailed");
        this.navigator.o(LightBoxNavigationEntry.Companion.getBuilderForReauth("OrionPamPamPaymentsLoginNavigatorImpl").withCallbacks(new LightBoxCallbacks() { // from class: com.disney.wdpro.ma.orion.pam.payments.ui.navigation.OrionPamPamPaymentsLoginNavigatorImpl.requestReAuthentication.1
            public boolean onCancel() {
                onLoginFailed.invoke();
                return super.onCancel();
            }

            public boolean onError() {
                onLoginFailed.invoke();
                return super.onError();
            }

            public boolean onSuccess() {
                onLoginSuccess.invoke();
                return super.onSuccess();
            }
        }).build());
    }
}
