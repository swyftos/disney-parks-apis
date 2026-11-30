package eb0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class l implements fb0.k0 {
    private final fb0.k0 a;

    public l(fb0.k0 k0Var) {
        this.a = k0Var;
    }

    @Override // fb0.k0
    public final /* bridge */ /* synthetic */ Object zza() {
        String string;
        Context contextA = ((j) this.a).a();
        try {
            Bundle bundle = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128).metaData;
            if (bundle != null && (string = bundle.getString("local_testing_dir")) != null) {
                return new File(contextA.getExternalFilesDir(null), string);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }
}
