package com.disney.id.android.model;

import com.google.gson.JsonObject;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u0005"}, d2 = {"has", "", "Lcom/google/gson/JsonObject;", "key", "", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DSLResponseKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean has(JsonObject jsonObject, String str) {
        return jsonObject != null && jsonObject.has(str);
    }
}
