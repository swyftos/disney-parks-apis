package cu;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facilityui.activities.EarlyAdmissionsOptionsActivity;
import javax.inject.Inject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class c {
    private final Context context;

    @Inject
    public c(Context context) {
        this.context = context;
    }

    public NavigationEntry a(com.disney.wdpro.commons.adapter.g gVar) {
        return new IntentNavigationEntry.b(EarlyAdmissionsOptionsActivity.Y1(this.context)).withAnimations(new p70.d()).build();
    }
}
