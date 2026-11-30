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
import q30.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001d\u0010\u0012R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'¨\u0006+"}, d2 = {"Lv30/b;", "Lv30/g;", "", "onCleared", "()V", "Lq30/j;", "event", "onCardTokenized", "(Lq30/j;)V", "Lq30/a;", "onBalanceLookUp", "(Lq30/a;)V", "Lq30/f;", "filterNickname", "(Lq30/f;)V", "", "securityCode", "q0", "(Ljava/lang/String;)V", "cardNumber", "Lg30/a;", "cardType", "", "codeNeeded", "Landroid/app/Activity;", "act", "u0", "(Ljava/lang/String;Lg30/a;ZLandroid/app/Activity;)V", "nickname", "r0", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/squareup/otto/StickyEventBus;", "Lcom/disney/wdpro/support/input/validation/e;", "giftCardValidator", "Lcom/disney/wdpro/support/input/validation/e;", "s0", "()Lcom/disney/wdpro/support/input/validation/e;", "setGiftCardValidator", "(Lcom/disney/wdpro/support/input/validation/e;)V", "securityCodeValidator", "t0", "setSecurityCodeValidator", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nGiftCardsEntryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GiftCardsEntryViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,145:1\n1869#2,2:146\n*S KotlinDebug\n*F\n+ 1 GiftCardsEntryViewModel.kt\ncom/disney/wdpro/paymentsui/viewmodel/GiftCardsEntryViewModel\n*L\n64#1:146,2\n*E\n"})
public final class b extends g {
    private final StickyEventBus bus;
    private com.disney.wdpro.support.input.validation.e giftCardValidator;
    private com.disney.wdpro.support.input.validation.e securityCodeValidator;

    public static /* synthetic */ void v0(b bVar, String str, g30.a aVar, boolean z, Activity activity, int i, Object obj) {
        if ((i & 2) != 0) {
            aVar = g30.a.GIFT_CARD;
        }
        if ((i & 8) != 0) {
            activity = null;
        }
        bVar.u0(str, aVar, z, activity);
    }

    @Subscribe
    public final void filterNickname(q30.f event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Subscribe
    public final void onBalanceLookUp(q30.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        b0().setValue(Boolean.FALSE);
        throw null;
    }

    @Subscribe
    public final void onCardTokenized(j event) {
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
        if (t30.e.INSTANCE.y0(securityCode)) {
            getPaymentCard().Z(securityCode);
            CollectionsKt.listOf(new com.disney.wdpro.payments.models.d(getPaymentCard().o(), g30.a.GIFT_CARD, securityCode));
            throw null;
        }
    }

    public final void r0(String nickname) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        throw null;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public final com.disney.wdpro.support.input.validation.e getGiftCardValidator() {
        return this.giftCardValidator;
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public final com.disney.wdpro.support.input.validation.e getSecurityCodeValidator() {
        return this.securityCodeValidator;
    }

    public final void u0(String cardNumber, g30.a cardType, boolean codeNeeded, Activity act) {
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        l0(codeNeeded);
        h0(act);
        if (cardType == g30.a.GIFT_CARD && t30.e.INSTANCE.I0(cardNumber)) {
            b0().setValue(Boolean.TRUE);
            throw null;
        }
    }
}
