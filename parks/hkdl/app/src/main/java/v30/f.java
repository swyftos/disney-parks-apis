package v30;

import android.app.Activity;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import q30.k;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"¨\u0006&"}, d2 = {"Lv30/f;", "Lv30/g;", "", "onCleared", "()V", "Lq30/k;", "event", "onCardTokenized", "(Lq30/k;)V", "Lq30/b;", "onBalanceLookUp", "(Lq30/b;)V", "", "securityCode", "q0", "(Ljava/lang/String;)V", "cardNumber", "Lg30/a;", "cardType", "", "codeNeeded", "Landroid/app/Activity;", "act", "t0", "(Ljava/lang/String;Lg30/a;ZLandroid/app/Activity;)V", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/support/input/validation/e;", "rewardsCardValidator", "Lcom/disney/wdpro/support/input/validation/e;", "r0", "()Lcom/disney/wdpro/support/input/validation/e;", "setRewardsCardValidator", "(Lcom/disney/wdpro/support/input/validation/e;)V", "securityCodeValidator", "s0", "setSecurityCodeValidator", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nRewardsCardEntryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RewardsCardEntryViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1869#2,2:122\n*S KotlinDebug\n*F\n+ 1 RewardsCardEntryViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/RewardsCardEntryViewModel\n*L\n67#1:122,2\n*E\n"})
public final class f extends g {
    private final StickyEventBus bus;
    private com.disney.wdpro.support.input.validation.e rewardsCardValidator;
    private com.disney.wdpro.support.input.validation.e securityCodeValidator;

    public static /* synthetic */ void u0(f fVar, String str, g30.a aVar, boolean z, Activity activity, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar = g30.a.REWARDS_CARD;
        }
        if ((i & 8) != 0) {
            activity = null;
        }
        fVar.t0(str, aVar, z, activity);
    }

    @Subscribe
    public final void onBalanceLookUp(q30.b event) {
        Intrinsics.checkNotNullParameter(event, "event");
        b0().setValue(Boolean.FALSE);
        throw null;
    }

    @Subscribe
    public final void onCardTokenized(k event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    protected void onCleared() {
        super.onCleared();
        if (getListening()) {
            j0(false);
            this.bus.unregister(this);
        }
    }

    public final void q0(String securityCode) {
        Intrinsics.checkNotNullParameter(securityCode, "securityCode");
        if (t30.e.INSTANCE.F0(securityCode, g30.b.SV)) {
            getPaymentCard().Z(securityCode);
            CollectionsKt.listOf(new com.disney.wdpro.payments.models.d(getPaymentCard().o(), g30.a.REWARDS_CARD, securityCode));
            throw null;
        }
    }

    /* JADX INFO: renamed from: r0, reason: from getter */
    public final com.disney.wdpro.support.input.validation.e getRewardsCardValidator() {
        return this.rewardsCardValidator;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public final com.disney.wdpro.support.input.validation.e getSecurityCodeValidator() {
        return this.securityCodeValidator;
    }

    public final void t0(String cardNumber, g30.a cardType, boolean codeNeeded, Activity act) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        l0(codeNeeded);
        h0(act);
        if (cardType == g30.a.REWARDS_CARD && t30.e.INSTANCE.I0(cardNumber)) {
            b0().setValue(Boolean.TRUE);
            throw null;
        }
    }
}
