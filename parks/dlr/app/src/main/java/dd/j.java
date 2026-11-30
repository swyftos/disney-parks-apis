package dd;

import bd.LaunchRule;
import com.adobe.marketing.mobile.ExtensionApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ldd/j;", "", "<init>", "()V", "", "jsonString", "Lcom/adobe/marketing/mobile/ExtensionApi;", "extensionApi", "", "Lbd/b;", "a", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/ExtensionApi;)Ljava/util/List;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class j {

    @NotNull
    public static final j a = new j();

    private j() {
    }

    @JvmStatic
    @Nullable
    public static final List<LaunchRule> a(@NotNull String jsonString, @NotNull ExtensionApi extensionApi) {
        i iVarA;
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(extensionApi, "extensionApi");
        try {
            Object objNextValue = new JSONTokener(jsonString).nextValue();
            if (!(objNextValue instanceof JSONObject) || (iVarA = i.INSTANCE.a((JSONObject) objNextValue)) == null) {
                return null;
            }
            return iVarA.a(extensionApi);
        } catch (Exception unused) {
            t.b("LaunchRulesEngine", "JSONRulesParser", "Failed to parse launch rules JSON: \n " + jsonString, new Object[0]);
        }
        return null;
    }
}
