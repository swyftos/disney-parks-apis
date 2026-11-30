package ak;

import android.app.Application;
import java.io.File;

/* JADX INFO: loaded from: classes13.dex */
public final class u3 {
    public final gj.h a;
    public final String b;

    public u3(Application application) {
        gj.h hVar = new gj.h();
        String absolutePath = application.getFilesDir().getAbsolutePath();
        this.a = hVar;
        this.b = absolutePath + File.separator + "cs";
    }
}
