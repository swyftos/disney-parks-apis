package apptentive.com.android.feedback.textmodal;

import apptentive.com.android.feedback.engagement.interactions.InteractionData;
import apptentive.com.android.feedback.engagement.interactions.InteractionTypeConverter;
import apptentive.com.android.util.MapExtensionsKt;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextModalInteractionTypeConverter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\f\u0010\u0007\u001a\u00020\b*\u00020\tH\u0002J\u001a\u0010\n\u001a\u00020\u000b*\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0002¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalInteractionTypeConverter;", "Lapptentive/com/android/feedback/engagement/interactions/InteractionTypeConverter;", "Lapptentive/com/android/feedback/textmodal/TextModalInteraction;", "()V", "convert", "data", "Lapptentive/com/android/feedback/engagement/interactions/InteractionData;", "toLayoutOptions", "Lapptentive/com/android/feedback/textmodal/LayoutOptions;", "", "toRichContent", "Lapptentive/com/android/feedback/textmodal/RichContent;", "", "", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TextModalInteractionTypeConverter implements InteractionTypeConverter<TextModalInteraction> {
    @Override // apptentive.com.android.feedback.engagement.interactions.InteractionTypeConverter
    public TextModalInteraction convert(InteractionData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String id = data.getId();
        String strOptString$default = MapExtensionsKt.optString$default(data.getConfiguration(), "title", null, 2, null);
        String strOptString$default2 = MapExtensionsKt.optString$default(data.getConfiguration(), "body", null, 2, null);
        int iOptInt = MapExtensionsKt.optInt(data.getConfiguration(), "max_height", 100);
        Map<String, ? extends Object> mapOptMap$default = MapExtensionsKt.optMap$default(data.getConfiguration(), MessagingConstants.ContentCard.UIKeys.IMAGE, null, 2, null);
        RichContent richContent = mapOptMap$default != null ? toRichContent(mapOptMap$default) : null;
        List<?> list = MapExtensionsKt.getList(data.getConfiguration(), "actions");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>{ apptentive.com.android.feedback.textmodal.TextModalInteractionKt.TextModalActionConfiguration }");
            arrayList.add((Map) obj);
        }
        return new TextModalInteraction(id, strOptString$default, strOptString$default2, iOptInt, richContent, arrayList);
    }

    private final RichContent toRichContent(Map<String, ? extends Object> map) {
        LayoutOptions layoutOptions;
        String string = MapExtensionsKt.getString(map, "url");
        if (string == null) {
            string = "";
        }
        String strOptString$default = MapExtensionsKt.optString$default(map, "layout", null, 2, null);
        if (strOptString$default == null || (layoutOptions = toLayoutOptions(strOptString$default)) == null) {
            layoutOptions = LayoutOptions.FULL_WIDTH;
        }
        return new RichContent(string, layoutOptions, MapExtensionsKt.getString(map, "alt_text"), MapExtensionsKt.optInt(map, "scale", 3));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final LayoutOptions toLayoutOptions(String str) {
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    return LayoutOptions.CENTER;
                }
                break;
            case -1043178239:
                if (str.equals("align_left")) {
                    return LayoutOptions.ALIGN_LEFT;
                }
                break;
            case -444314602:
                if (str.equals("full_width")) {
                    return LayoutOptions.FULL_WIDTH;
                }
                break;
            case 2026873954:
                if (str.equals("align_right")) {
                    return LayoutOptions.ALIGN_RIGHT;
                }
                break;
        }
        return LayoutOptions.FULL_WIDTH;
    }
}
