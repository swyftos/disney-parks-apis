package ga0;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public abstract class e extends b implements f {
    public static f C(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
        return iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new d(iBinder);
    }
}
