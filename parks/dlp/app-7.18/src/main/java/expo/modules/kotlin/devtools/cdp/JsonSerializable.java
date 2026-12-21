package expo.modules.kotlin.devtools.cdp;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lexpo/modules/kotlin/devtools/cdp/JsonSerializable;", "", "toJSONObject", "Lorg/json/JSONObject;", "expo-modules-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface JsonSerializable {
    @NotNull
    JSONObject toJSONObject();
}
