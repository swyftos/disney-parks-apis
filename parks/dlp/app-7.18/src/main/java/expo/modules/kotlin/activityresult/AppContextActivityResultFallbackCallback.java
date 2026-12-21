package expo.modules.kotlin.activityresult;

import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\u0004\b\u0001\u0010\u00032\u00020\u0004J\u001d\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0001H&¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lexpo/modules/kotlin/activityresult/AppContextActivityResultFallbackCallback;", "I", "Ljava/io/Serializable;", "O", "", "onActivityResult", "", "input", "result", "(Ljava/io/Serializable;Ljava/lang/Object;)V", "expo-modules-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AppContextActivityResultFallbackCallback<I extends Serializable, O> {
    void onActivityResult(@NotNull I input, O result);
}
