package w00;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.park.activities.FinderActivity;
import java.util.ArrayList;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class s implements r, jt.d {
    protected final Context context;
    protected final jt.d facilityDetailsNavigationProvider;

    @Inject
    public s(Context context, @Named("defaultFacilityDetailsNavigationProvider") jt.d dVar) {
        this.context = context;
        this.facilityDetailsNavigationProvider = dVar;
    }

    @Override // w00.r
    public IntentNavigationEntry a(Intent intent) {
        Intent intent2 = new Intent(this.context, (Class<?>) FinderActivity.class);
        if (intent != null && intent.getExtras() != null) {
            intent2.putExtras(intent.getExtras());
        }
        return new IntentNavigationEntry.b(intent2).m();
    }

    public IntentNavigationEntry b(Context context, au.x xVar, boolean z, au.q qVar, int i, String str, boolean z2, String str2, String str3, ArrayList<String> arrayList) {
        return this.facilityDetailsNavigationProvider.b(context, xVar, z, qVar, i, str, z2, str2, str3, arrayList);
    }
}
