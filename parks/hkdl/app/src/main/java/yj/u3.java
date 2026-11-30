package yj;

import android.app.Application;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class u3 {
    public final ej.h a;
    public final String b;

    public u3(Application application) {
        ej.h hVar = new ej.h();
        String absolutePath = application.getFilesDir().getAbsolutePath();
        this.a = hVar;
        this.b = absolutePath + File.separator + "cs";
    }
}
