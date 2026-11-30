package ay;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateActivity;
import com.disney.wdpro.hawkeye.ui.link.HawkeyePairingFlowActivity;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import com.disney.wdpro.hawkeye.ui.link.assignGuest.HawkeyeAssignGuestActivity;
import com.disney.wdpro.hawkeye.ui.link.confirmation.HawkeyeLinkingConfirmationFragment;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalFoundationStackActivity;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lay/d;", "Lay/b;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "activity", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;)V", "Lay/b$a;", "destination", "", "a", "(Lay/b$a;)V", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalFoundationStackActivity;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements b {
    public static final int $stable = 8;

    @NotNull
    private final DaggerOptionalFoundationStackActivity activity;

    public d(@NotNull DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity) {
        Intrinsics.checkNotNullParameter(daggerOptionalFoundationStackActivity, "activity");
        this.activity = daggerOptionalFoundationStackActivity;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // ay.b
    public void a(@NotNull b.a destination) throws NoWhenBranchMatchedException {
        HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState mediaState;
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (destination instanceof b.a.MagicBandAndOtherMediaLinking) {
            this.activity.navigate("", ((b.a.MagicBandAndOtherMediaLinking) destination).a());
            return;
        }
        if (destination instanceof b.a.ManageMedia) {
            DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity = this.activity;
            daggerOptionalFoundationStackActivity.navigate("", new DeepLinkNavigationEntry.b(o0.a(daggerOptionalFoundationStackActivity, hy.c.MAGIC_BANDS_AND_MORE.getLink())).k());
            this.activity.finish();
            return;
        }
        if (destination instanceof b.a.Pairing) {
            DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity2 = this.activity;
            daggerOptionalFoundationStackActivity2.navigate("", new DeepLinkNavigationEntry.b(o0.a(daggerOptionalFoundationStackActivity2, hy.c.ASSIGN.getLink())).k());
            return;
        }
        if (destination instanceof b.a.Confirmation) {
            DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity3 = this.activity;
            HawkeyeLinkingConfirmationFragment.Companion companion = HawkeyeLinkingConfirmationFragment.INSTANCE;
            b.a.Confirmation confirmation = (b.a.Confirmation) destination;
            String guestId = confirmation.getGuestId();
            String mediaId = confirmation.getMediaId();
            MAAssetType asset = confirmation.getAsset();
            boolean launchedFromManageMedia = confirmation.getLaunchedFromManageMedia();
            String productId = confirmation.getProductId();
            boolean isPrimary = confirmation.getIsPrimary();
            if (confirmation.getSkippedToCompletion()) {
                mediaState = HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.PAIRING_NOT_REQUIRED;
            } else if (confirmation.getSkippedPairing()) {
                mediaState = HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.LINKED;
            } else {
                mediaState = confirmation.getIsMediaUpdated() ? HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.UPDATED : HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams.MediaState.PAIRED;
            }
            daggerOptionalFoundationStackActivity3.navigate("", companion.a(new HawkeyeLinkingConfirmationFragment.LinkingConfirmationParams(guestId, mediaId, asset, launchedFromManageMedia, productId, isPrimary, mediaState)));
            return;
        }
        if (destination instanceof b.a.AssignGuest) {
            Context context = this.activity;
            b.a.AssignGuest assignGuest = (b.a.AssignGuest) destination;
            context.startActivity(HawkeyeAssignGuestActivity.INSTANCE.a(context, new HawkeyeAssignGuestActivity.AssignGuestParams(assignGuest.getSwid(), assignGuest.getDeviceVid(), assignGuest.getDisplayDeviceVid(), assignGuest.getProductId(), null, 16, null)));
            return;
        }
        if (destination instanceof b.a.AssignAdmission) {
            DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity4 = this.activity;
            b.a.AssignAdmission assignAdmission = (b.a.AssignAdmission) destination;
            daggerOptionalFoundationStackActivity4.navigate("", HawkeyeAssignAdmissionActivity.INSTANCE.b(daggerOptionalFoundationStackActivity4, new HawkeyeAssignAdmissionActivity.AssignAdmissionParams(assignAdmission.getSwid(), assignAdmission.getProductId(), assignAdmission.getFlowType(), assignAdmission.getAssignableGuests(), assignAdmission.getVid(), assignAdmission.getCurrentlyAssignedGuestAdmissionId(), assignAdmission.getShouldSkipToCompletionPage())));
            this.activity.finish();
            return;
        }
        if (!(destination instanceof b.a.PairMbp)) {
            if (!(destination instanceof b.a.SoftwareUpdate)) {
                throw new NoWhenBranchMatchedException();
            }
            this.activity.navigate("", new IntentNavigationEntry.b(HawkeyeMagicBandPlusUpdateActivity.INSTANCE.a(this.activity, ((b.a.SoftwareUpdate) destination).getUpdateScreenParams())).withAnimations(new SlidingFromRightAnimation()).m());
            this.activity.finish();
            return;
        }
        DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity5 = this.activity;
        b.a.PairMbp pairMbp = (b.a.PairMbp) destination;
        Intent intentA = HawkeyePairingFlowActivity.INSTANCE.a(daggerOptionalFoundationStackActivity5, new HawkeyePairingFlowActivity.HawkeyePairingData(pairMbp.getGuestId(), pairMbp.getDeviceVid(), pairMbp.getDisplayDeviceVid(), pairMbp.getAsset(), pairMbp.getProductId(), pairMbp.getMediaType(), pairMbp.getLaunchedFromManageMedia(), pairMbp.getIsPrimary()));
        intentA.setFlags(33554432);
        Unit unit = Unit.INSTANCE;
        daggerOptionalFoundationStackActivity5.navigate("", new IntentNavigationEntry.b(intentA).w(com.disney.wdpro.aligator.d.STACK).m());
        if (pairMbp.getComingFromAssignAdmission()) {
            DaggerOptionalFoundationStackActivity daggerOptionalFoundationStackActivity6 = this.activity;
            Intrinsics.checkNotNull(daggerOptionalFoundationStackActivity6, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity");
            ((HawkeyeAssignAdmissionActivity) daggerOptionalFoundationStackActivity6).X(true);
            this.activity.finish();
        }
    }
}
