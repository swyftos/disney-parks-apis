package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.google.gson.JsonElement;
import kotlin.Metadata;

/* JADX INFO: compiled from: GuestHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0003R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/OneIDGuestHandler;", "Lcom/disney/id/android/GuestHandler;", "<init>", "()V", "Lcom/disney/id/android/Guest;", "get", "()Lcom/disney/id/android/Guest;", "guest", "", "set", "(Lcom/disney/id/android/Guest;)V", "", "getExternalRefreshToken", "()Ljava/lang/String;", "refreshToken", "setExternalRefreshToken", "(Ljava/lang/String;)V", "Lcom/google/gson/JsonElement;", "getTransientToken", "()Lcom/google/gson/JsonElement;", C4Replicator.REPLICATOR_AUTH_TOKEN, "setTransientToken", "(Lcom/google/gson/JsonElement;)V", "clearTransientValues", "Lcom/disney/id/android/Guest;", "externalRefreshToken", "Ljava/lang/String;", "transientToken", "Lcom/google/gson/JsonElement;", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OneIDGuestHandler implements GuestHandler {
    private String externalRefreshToken;
    private Guest guest;
    private JsonElement transientToken;

    @Override // com.disney.id.android.GuestHandler
    public Guest get() {
        Guest guest = this.guest;
        if (guest != null) {
            return guest.copy$OneID_release();
        }
        return null;
    }

    @Override // com.disney.id.android.GuestHandler
    public void set(Guest guest) {
        this.guest = guest;
    }

    @Override // com.disney.id.android.GuestHandler
    public String getExternalRefreshToken() {
        return this.externalRefreshToken;
    }

    @Override // com.disney.id.android.GuestHandler
    public void setExternalRefreshToken(String refreshToken) {
        this.externalRefreshToken = refreshToken;
    }

    @Override // com.disney.id.android.GuestHandler
    public JsonElement getTransientToken() {
        return this.transientToken;
    }

    @Override // com.disney.id.android.GuestHandler
    public void setTransientToken(JsonElement token) {
        this.transientToken = token;
    }

    @Override // com.disney.id.android.GuestHandler
    public void clearTransientValues() {
        setExternalRefreshToken(null);
        setTransientToken(null);
    }
}
