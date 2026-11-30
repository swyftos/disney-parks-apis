package co.ujet.android.clean.domain.inappivrcall;

import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.inappivrcall.InAppIvrCallArgs;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface InAppIvrCallRepository {
    void a();

    void a(InAppIvrCallArgs inAppIvrCallArgs);

    void a(String str, int i, String str2, String str3, Map map, LoadDataCallback loadDataCallback);

    InAppIvrCallArgs b();
}
