package co.ujet.android.clean.data.inappivrcall;

import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.inappivrcall.InAppIvrCallArgs;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface InAppIvrCallDataSource {
    void a();

    void a(InAppIvrCallArgs inAppIvrCallArgs);

    void a(String str, String str2, int i, String str3, Map map, LoadDataCallback loadDataCallback);

    InAppIvrCallArgs b();
}
