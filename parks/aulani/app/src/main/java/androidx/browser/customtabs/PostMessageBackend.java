package androidx.browser.customtabs;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public interface PostMessageBackend {
    void onDisconnectChannel(Context r1);

    boolean onNotifyMessageChannelReady(Bundle r1);

    boolean onPostMessage(String r1, Bundle r2);
}
