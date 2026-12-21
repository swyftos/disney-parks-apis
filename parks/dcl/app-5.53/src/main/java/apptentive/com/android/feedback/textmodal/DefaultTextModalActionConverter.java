package apptentive.com.android.feedback.textmodal;

import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.util.MapExtensionsKt;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextModalActionConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006j\u0002`\tH\u0016¨\u0006\n"}, d2 = {"Lapptentive/com/android/feedback/textmodal/DefaultTextModalActionConverter;", "Lapptentive/com/android/feedback/textmodal/TextModalActionConverter;", "()V", "convert", "Lapptentive/com/android/feedback/textmodal/TextModalModel$Action;", ConfigurationDownloader.CONFIG_CACHE_NAME, "", "", "", "Lapptentive/com/android/feedback/textmodal/TextModalActionConfiguration;", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultTextModalActionConverter implements TextModalActionConverter {
    @Override // apptentive.com.android.feedback.textmodal.TextModalActionConverter
    public TextModalModel.Action convert(Map<String, ? extends Object> config) {
        Intrinsics.checkNotNullParameter(config, ConfigurationDownloader.CONFIG_CACHE_NAME);
        String string = MapExtensionsKt.getString(config, "id");
        String string2 = MapExtensionsKt.getString(config, PushTemplateConstants.ActionButtons.LABEL);
        String string3 = MapExtensionsKt.getString(config, "action");
        if (Intrinsics.areEqual(string3, TextModalViewModel.CODE_POINT_INTERACTION)) {
            String strOptString$default = MapExtensionsKt.optString$default(config, TextModalViewModel.CODE_POINT_EVENT, null, 2, null);
            if (strOptString$default != null) {
                return new TextModalModel.Action.Event(string, string2, Event.INSTANCE.parse(strOptString$default));
            }
            List<?> list = MapExtensionsKt.getList(config, "invokes");
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any?>>");
            List<?> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(TextModalActionConverterKt.convertInvocation((Map) it.next()));
            }
            return new TextModalModel.Action.Invoke(string, string2, arrayList);
        }
        if (Intrinsics.areEqual(string3, "dismiss")) {
            return new TextModalModel.Action.Dismiss(string, string2);
        }
        throw new IllegalArgumentException("Unexpected action: " + string3);
    }
}
