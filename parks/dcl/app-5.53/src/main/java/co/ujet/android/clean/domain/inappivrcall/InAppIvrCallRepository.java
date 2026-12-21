package co.ujet.android.clean.domain.inappivrcall;

import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.inappivrcall.InAppIvrCallArgs;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public interface InAppIvrCallRepository {
    void a();

    void a(InAppIvrCallArgs inAppIvrCallArgs);

    void a(String str, int i, String str2, String str3, Map map, LoadDataCallback loadDataCallback);

    InAppIvrCallArgs b();
}
