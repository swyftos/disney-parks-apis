package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001:\u0001\u000bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\f"}, d2 = {"Lcom/disney/id/android/Connectivity;", C4Constants.LogDomain.DEFAULT, "addListener", C4Constants.LogDomain.DEFAULT, "listener", "Lcom/disney/id/android/Connectivity$Listener;", "isConnected", C4Constants.LogDomain.DEFAULT, "networkType", C4Constants.LogDomain.DEFAULT, "removeListener", C4Constants.LogDomain.LISTENER, "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface Connectivity {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/disney/id/android/Connectivity$Listener;", C4Constants.LogDomain.DEFAULT, "onConnected", C4Constants.LogDomain.DEFAULT, "onDisconnected", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface Listener {
        void onConnected();

        void onDisconnected();
    }

    void addListener(@NotNull Listener listener);

    boolean isConnected();

    @NotNull
    String networkType();

    void removeListener(@NotNull Listener listener);
}
