package xe0;

import android.content.res.Configuration;
import android.os.Bundle;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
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
