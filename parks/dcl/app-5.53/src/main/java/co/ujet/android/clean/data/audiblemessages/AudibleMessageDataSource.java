package co.ujet.android.clean.data.audiblemessages;

import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.audiblemessages.AudibleMessages;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public interface AudibleMessageDataSource {
    void a(String str, int i, LoadDataCallback loadDataCallback);

    void a(String str, LoadDataCallback loadDataCallback);

    void a(String str, AudibleMessages audibleMessages);
}
