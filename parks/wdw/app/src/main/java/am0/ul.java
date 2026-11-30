package am0;

import android.os.Environment;
import android.os.StatFs;

/* JADX INFO: loaded from: classes31.dex */
public abstract class ul {
    public static long a() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }
}
