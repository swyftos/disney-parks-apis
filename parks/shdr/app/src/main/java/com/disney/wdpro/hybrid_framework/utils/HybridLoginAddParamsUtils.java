package com.disney.wdpro.hybrid_framework.utils;

import android.net.Uri;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/utils/HybridLoginAddParamsUtils;", "", "<init>", "()V", "Companion", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HybridLoginAddParamsUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hybrid_framework/utils/HybridLoginAddParamsUtils$Companion;", "", "<init>", "()V", "appendLoginParams", "", "data", "", "builder", "Landroid/net/Uri$Builder;", "disney-hybrid-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void appendLoginParams(String data, Uri.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            if (data == null || data.length() == 0) {
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(data).optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    HashMap map = (HashMap) new Gson().fromJson(jSONObjectOptJSONObject.toString(), new TypeToken<HashMap<String, String>>() { // from class: com.disney.wdpro.hybrid_framework.utils.HybridLoginAddParamsUtils$Companion$appendLoginParams$1$paramsMap$1
                    }.getType());
                    String str = map != null ? (String) map.get("entry_point") : null;
                    if (str != null && str.length() != 0) {
                        builder.appendQueryParameter("entry_point", str);
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public static final void appendLoginParams(String str, Uri.Builder builder) {
        INSTANCE.appendLoginParams(str, builder);
    }
}
