package com.disney.hkdlar.unity.interfaces;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.JsonObject;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/hkdlar/unity/interfaces/HKDLARUnityEventListener;", C4Constants.LogDomain.DEFAULT, "onMessage", C4Constants.LogDomain.DEFAULT, "message", "Lcom/google/gson/JsonObject;", "onSceneLoaded", "name", C4Constants.LogDomain.DEFAULT, "buildIndex", C4Constants.LogDomain.DEFAULT, "isLoaded", C4Constants.LogDomain.DEFAULT, "isValid", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface HKDLARUnityEventListener {
    void onMessage(JsonObject message);

    void onSceneLoaded(String name, int buildIndex, boolean isLoaded, boolean isValid);
}
