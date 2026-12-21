package apptentive.com.android.feedback.link;

import android.content.Intent;
import android.net.Uri;
import apptentive.com.android.feedback.link.interaction.NavigateToLinkInteraction;
import kotlin.Metadata;

/* JADX INFO: compiled from: LinkNavigator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"createIntent", "Landroid/content/Intent;", "Lapptentive/com/android/feedback/link/interaction/NavigateToLinkInteraction;", "apptentive-navigate-to-link_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class LinkNavigatorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Intent createIntent(NavigateToLinkInteraction navigateToLinkInteraction) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(navigateToLinkInteraction.getUrl()));
        if (navigateToLinkInteraction.getTarget() == NavigateToLinkInteraction.Target.f0new) {
            intent.setFlags(268435456);
        }
        return intent;
    }
}
