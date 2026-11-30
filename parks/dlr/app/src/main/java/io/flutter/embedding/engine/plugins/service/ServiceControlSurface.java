package io.flutter.embedding.engine.plugins.service;

import android.app.Service;
import androidx.lifecycle.u;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public interface ServiceControlSurface {
    void attachToService(Service service, u uVar, boolean z);

    void detachFromService();

    void onMoveToBackground();

    void onMoveToForeground();
}
