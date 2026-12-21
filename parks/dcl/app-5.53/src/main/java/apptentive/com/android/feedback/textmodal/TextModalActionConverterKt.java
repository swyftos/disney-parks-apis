package apptentive.com.android.feedback.textmodal;

import apptentive.com.android.feedback.model.InvocationData;
import apptentive.com.android.util.MapExtensionsKt;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextModalActionConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\u0002¨\u0006\u0006"}, d2 = {"convertInvocation", "Lapptentive/com/android/feedback/model/InvocationData;", ConfigurationDownloader.CONFIG_CACHE_NAME, "", "", "", "apptentive-notes_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class TextModalActionConverterKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final InvocationData convertInvocation(Map<String, ? extends Object> map) {
        String string = MapExtensionsKt.getString(map, "interaction_id");
        Map<String, ?> map2 = MapExtensionsKt.getMap(map, "criteria");
        Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        return new InvocationData(string, map2);
    }
}
