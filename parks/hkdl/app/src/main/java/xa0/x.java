package xa0;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public abstract class x extends u implements y {
    public static y Z(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.assetpacks.protocol.IAssetModuleService");
        return iInterfaceQueryLocalInterface instanceof y ? (y) iInterfaceQueryLocalInterface : new w(iBinder);
    }
}
