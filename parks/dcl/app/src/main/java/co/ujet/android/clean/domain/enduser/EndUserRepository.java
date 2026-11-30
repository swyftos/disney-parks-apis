package co.ujet.android.clean.domain.enduser;

import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.enduser.EndUser;

/* JADX INFO: loaded from: classes2.dex */
public interface EndUserRepository {
    void a(LoadDataCallback loadDataCallback);

    void a(EndUser endUser);

    void a(String str);

    void b(LoadDataCallback loadDataCallback);
}
