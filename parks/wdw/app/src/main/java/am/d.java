package am;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.commons.deeplink.r;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansLandingActivity;
import com.disney.wdpro.park.activities.FinderActivity;
import vk.g;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public class d {
    public static IntentNavigationEntry a(Context context, Intent intent) {
        return new IntentNavigationEntry.b(intent).o().q().x(g.tabContainer, context.getString(k.foundationTransitionName)).m();
    }

    public static IntentNavigationEntry b(Context context) {
        return new IntentNavigationEntry.b(q0.c(q0.a(context, r.LINK_TO_ACCOUNT.getLink()))).m();
    }

    public static IntentNavigationEntry c(Intent intent) {
        return new IntentNavigationEntry.b(intent).o().q().withAnimations(new com.disney.wdpro.support.anim.d()).m();
    }

    public static Intent d(Context context, boolean z) {
        return z ? MyPlansLandingActivity.createIntent(context, true) : FinderActivity.createIntent(context);
    }
}
