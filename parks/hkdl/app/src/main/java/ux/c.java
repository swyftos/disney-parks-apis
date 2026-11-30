package ux;

import android.os.Bundle;
import ux.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public interface c<T extends e> {
    void h();

    void i(Bundle bundle);

    void l(T t);

    void onDestroy();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle bundle);

    void onStart();

    void onStop();
}
