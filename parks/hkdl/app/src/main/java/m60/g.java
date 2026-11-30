package m60;

import android.content.res.Resources;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class g {
    public static m a(Resources resources) {
        m mVar = new m();
        long integer = resources.getInteger(b40.g.anim_speed_medium);
        mVar.setAddDuration(integer);
        mVar.setRemoveDuration(integer);
        mVar.setChangeDuration(integer);
        mVar.setMoveDuration(resources.getInteger(b40.g.anim_speed_fast));
        mVar.setRemoveMoveDifferenceDuration(integer);
        return mVar;
    }
}
