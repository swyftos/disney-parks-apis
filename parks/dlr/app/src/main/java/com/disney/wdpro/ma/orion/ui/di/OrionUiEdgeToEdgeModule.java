package com.disney.wdpro.ma.orion.ui.di;

import android.app.Activity;
import com.disney.wdpro.ma.orion.ui.booking.flex.OrionFlexBookingFlowActivity;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.OrionGeniePlusV2PaymentConfirmedActivity;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFlowActivity;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.OrionFlexModsChangePartyActivity;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.OrionFlexModsReviewAndConfirmActivity;
import com.disney.wdpro.ma.orion.ui.hub.OrionHubActivity;
import com.disney.wdpro.ma.orion.ui.legal.v2.OrionLegalDetailsModalV2Activity;
import com.disney.wdpro.ma.orion.ui.pam.activities.OrionBaseFlutterFragmentActivity;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.OrionPamPaymentConfirmedActivity;
import com.disney.wdpro.ma.orion.ui.party.cancel.OrionCancelPartyActivity;
import com.disney.wdpro.ma.orion.ui.party.change.OrionChangePartyActivity;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseFlowActivity;
import com.disney.wdpro.ma.orion.ui.tipboard.OrionTipboardActivity;
import com.disney.wdpro.ma.view_commons.modal.MABottomSheetActivity;
import java.util.Set;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005H\u0007J\u0016\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005H\u0007J\u0016\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005H\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/di/OrionUiEdgeToEdgeModule;", "", "<init>", "()V", "provideEdgeToEdgeIncludedActivities", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "provideEdgeToEdgeExcludedActivities", "provideSetEdgeToEdgeExcludedActivities", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionUiEdgeToEdgeModule {
    public static final int $stable = 0;

    @NotNull
    public static final OrionUiEdgeToEdgeModule INSTANCE = new OrionUiEdgeToEdgeModule();

    private OrionUiEdgeToEdgeModule() {
    }

    @JvmStatic
    @Named("ExcludedActivities")
    @NotNull
    public static final Set<Class<? extends Activity>> provideEdgeToEdgeExcludedActivities() {
        return SetsKt.setOf(OrionTipboardActivity.class);
    }

    @JvmStatic
    @Named("IncludedActivities")
    @NotNull
    public static final Set<Class<? extends Activity>> provideEdgeToEdgeIncludedActivities() {
        return SetsKt.setOf(new Class[]{OrionHubActivity.class, OrionPamPaymentConfirmedActivity.class, OrionGeniePlusV2PurchaseFlowActivity.class, MABottomSheetActivity.class, OrionLegalDetailsModalV2Activity.class, OrionGeniePlusV2PaymentConfirmedActivity.class, OrionGeniePlusV2PurchaseFlowActivity.class, OrionFlexBookingFlowActivity.class, OrionChangePartyActivity.class, OrionCancelPartyActivity.class, OrionFlexModsFlowActivity.class, OrionFlexModsReviewAndConfirmActivity.class, OrionFlexModsChangePartyActivity.class, OrionBaseFlutterFragmentActivity.class});
    }

    @JvmStatic
    @Named("ExcludedSetEdgeToEdgeActivities")
    @NotNull
    public static final Set<Class<? extends Activity>> provideSetEdgeToEdgeExcludedActivities() {
        return SetsKt.setOf(MABottomSheetActivity.class);
    }
}
