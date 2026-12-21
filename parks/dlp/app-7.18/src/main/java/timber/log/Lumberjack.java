package timber.log;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class Lumberjack {
    static final ThreadLocal explicitTag = new ThreadLocal();

    public static void callStackCorrection(Integer num) {
        List<Timber.Tree> listForest = Timber.forest();
        int size = listForest.size();
        for (int i = 0; i < size; i++) {
            if (listForest.get(i) instanceof BaseTree) {
                ((BaseTree) listForest.get(i)).callStackCorrection.set(num);
            }
        }
    }
}
