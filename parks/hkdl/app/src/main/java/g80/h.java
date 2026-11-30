package g80;

import androidx.lifecycle.u1;
import com.disney.wdpro.support.ftue.FtueActivity;
import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class h implements bl0.b<FtueActivity> {
    @Named("locationSettingsDefault")
    public static void a(FtueActivity ftueActivity, wo.m mVar) {
        ftueActivity.locationSettings = mVar;
    }

    public static void b(FtueActivity ftueActivity, u1.c cVar) {
        ftueActivity.viewModelProviderFactory = cVar;
    }
}
