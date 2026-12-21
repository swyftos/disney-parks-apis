package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.google.gson.JsonElement;
import kotlin.Metadata;

/* JADX INFO: compiled from: GuestHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b`\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/GuestHandler;", "", "Lcom/disney/id/android/Guest;", "get", "()Lcom/disney/id/android/Guest;", "guest", "", "set", "(Lcom/disney/id/android/Guest;)V", "", "getExternalRefreshToken", "()Ljava/lang/String;", "refreshToken", "setExternalRefreshToken", "(Ljava/lang/String;)V", "Lcom/google/gson/JsonElement;", "getTransientToken", "()Lcom/google/gson/JsonElement;", C4Replicator.REPLICATOR_AUTH_TOKEN, "setTransientToken", "(Lcom/google/gson/JsonElement;)V", "clearTransientValues", "()V", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface GuestHandler {
    void clearTransientValues();

    Guest get();

    String getExternalRefreshToken();

    JsonElement getTransientToken();

    void set(Guest guest);

    void setExternalRefreshToken(String refreshToken);

    void setTransientToken(JsonElement token);
}
