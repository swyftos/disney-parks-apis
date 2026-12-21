package co.ujet.android.clean.data.audiblemessages.source;

import android.content.Context;
import android.content.SharedPreferences;
import co.ujet.android.clean.data.audiblemessages.AudibleMessageDataSource;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.audiblemessages.AudibleMessages;
import co.ujet.android.commons.libs.uson.Serializer;
import co.ujet.android.commons.libs.uson.Uson;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class AudibleMessageLocalDataSource implements AudibleMessageDataSource {
    public static WeakReference c;
    public final Serializer a;
    public final SharedPreferences b;

    public AudibleMessageLocalDataSource(Context context, Uson uson) {
        this.a = uson;
        this.b = context.getSharedPreferences("co.ujet.android.data.audible_message", 0);
    }

    @Override // co.ujet.android.clean.data.audiblemessages.AudibleMessageDataSource
    public final void a(String str, int i, LoadDataCallback loadDataCallback) {
    }

    @Override // co.ujet.android.clean.data.audiblemessages.AudibleMessageDataSource
    public final void a(String str, LoadDataCallback loadDataCallback) {
        if (!str.equals(this.b.getString("lang", null))) {
            loadDataCallback.a();
            return;
        }
        AudibleMessages audibleMessages = (AudibleMessages) this.a.deserialize(this.b.getString("audible_messages", null), AudibleMessages.class);
        if (audibleMessages != null) {
            loadDataCallback.a(audibleMessages);
        } else {
            loadDataCallback.a();
        }
    }

    @Override // co.ujet.android.clean.data.audiblemessages.AudibleMessageDataSource
    public final void a(String str, AudibleMessages audibleMessages) {
        this.b.edit().putString("lang", str).putString("audible_messages", this.a.serialize(audibleMessages)).apply();
    }
}
