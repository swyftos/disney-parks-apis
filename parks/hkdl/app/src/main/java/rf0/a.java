package rf0;

import android.content.res.Configuration;
import android.os.Bundle;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public interface a {
    void onConfigurationChanged(Configuration configuration);

    void onCreate(Bundle bundle);

    void onDestroy();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void onStart();

    void onStop();
}
