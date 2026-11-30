package hn;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dlr.s;
import com.disney.wdpro.dlr.t;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansLandingActivity;
import com.disney.wdpro.support.recyclerview.f;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Singleton
public class a implements f {
    private final Context context;

    @Inject
    public a(Context context) {
        this.context = context;
    }

    public Intent a(Context context) {
        return MyPlansLandingActivity.createIntent(context);
    }

    public NavigationEntry getNavigationEntry(g gVar) {
        return new IntentNavigationEntry.b(a(this.context)).x(s.tabContainer, this.context.getString(t.foundationTransitionName)).m();
    }
}
