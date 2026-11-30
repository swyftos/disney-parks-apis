package co.ujet.android.clean.data.audiblemessages;

import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.audiblemessages.AudibleMessages;

/* JADX INFO: loaded from: classes2.dex */
public interface AudibleMessageDataSource {
    void a(String str, int i, LoadDataCallback loadDataCallback);

    void a(String str, LoadDataCallback loadDataCallback);

    void a(String str, AudibleMessages audibleMessages);
}
