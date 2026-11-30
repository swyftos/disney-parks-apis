package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentCardAepUIExtensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0004¨\u0006\u0005"}, d2 = {"getMeta", "", "", "", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "messaging_phoneRelease"}, k = 2, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ContentCardAepUIExtensionsKt {
    public static final Map<String, Object> getMeta(AepUI<?, ?> aepUI) {
        Intrinsics.checkNotNullParameter(aepUI, "<this>");
        ContentCardSchemaData contentCardSchemaData = ContentCardMapper.INSTANCE.getInstance().getContentCardSchemaData(aepUI.getTemplate().getId());
        if (contentCardSchemaData != null) {
            return contentCardSchemaData.getMeta();
        }
        return null;
    }
}
