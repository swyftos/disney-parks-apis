package com.disney.id.android;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.google.gson.JsonElement;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: GuestHandler.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u001a\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tH&J\n\u0010\u000b\u001a\u0004\u0018\u00010\nH&J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H&J\u001c\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\nH&J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\nH&¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/GuestHandler;", "", "clearTransientValues", "", "get", "Lcom/disney/id/android/Guest;", "getExternalRefreshToken", "", "getStashed", "Lkotlin/Pair;", "Lcom/google/gson/JsonElement;", "getTransientToken", "set", "guest", "setExternalRefreshToken", "refreshToken", "setStashed", "guestJsonElement", "tokenJsonElement", "setTransientToken", "token", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface GuestHandler {
    void clearTransientValues();

    Guest get();

    String getExternalRefreshToken();

    Pair<JsonElement, JsonElement> getStashed();

    JsonElement getTransientToken();

    void set(Guest guest);

    void setExternalRefreshToken(String refreshToken);

    void setStashed(JsonElement guestJsonElement, JsonElement tokenJsonElement);

    void setTransientToken(JsonElement token);
}
