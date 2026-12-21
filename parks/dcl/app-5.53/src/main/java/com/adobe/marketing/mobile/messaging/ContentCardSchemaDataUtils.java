package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.SmallImageUI;
import com.adobe.marketing.mobile.aepcomposeui.state.SmallImageCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepButton;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepIcon;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepImage;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplateType;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.SmallImageTemplate;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContentCardSchemaDataUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\tJ!\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\rH\u0001¢\u0006\u0002\b\u000eJ#\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\rH\u0001¢\u0006\u0002\b\u0011J!\u0010\u0012\u001a\u00020\u00132\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\rH\u0001¢\u0006\u0002\b\u0014J!\u0010\u0015\u001a\u00020\u00162\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\rH\u0001¢\u0006\u0002\b\u0017J&\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\r2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002J\u001f\u0010\u001b\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u001eJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020!H\u0000¢\u0006\u0002\b\"J\u0015\u0010#\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\bH\u0001¢\u0006\u0002\b%R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardSchemaDataUtils;", "", "()V", "SELF_TAG", "", "buildTemplate", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "proposition", "Lcom/adobe/marketing/mobile/messaging/Proposition;", "buildTemplate$messaging_phoneRelease", "createAepButton", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepButton;", "map", "", "createAepButton$messaging_phoneRelease", "createAepDismissButton", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "createAepDismissButton$messaging_phoneRelease", "createAepImage", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "createAepImage$messaging_phoneRelease", "createAepText", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "createAepText$messaging_phoneRelease", "createSmallImageTemplate", "contentMap", "id", "getAepUI", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "uiTemplate", "getAepUI$messaging_phoneRelease", "getTemplate", "contentCardSchemaData", "Lcom/adobe/marketing/mobile/messaging/ContentCardSchemaData;", "getTemplate$messaging_phoneRelease", "isContentCard", "", "isContentCard$messaging_phoneRelease", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nContentCardSchemaDataUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentCardSchemaDataUtils.kt\ncom/adobe/marketing/mobile/messaging/ContentCardSchemaDataUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,228:1\n1#2:229\n1549#3:230\n1620#3,3:231\n*S KotlinDebug\n*F\n+ 1 ContentCardSchemaDataUtils.kt\ncom/adobe/marketing/mobile/messaging/ContentCardSchemaDataUtils\n*L\n156#1:230\n156#1:231,3\n*E\n"})
public final class ContentCardSchemaDataUtils {
    public static final ContentCardSchemaDataUtils INSTANCE = new ContentCardSchemaDataUtils();
    public static final String SELF_TAG = "ContentCardSchemaDataUtils";

    private ContentCardSchemaDataUtils() {
    }

    public final AepText createAepText$messaging_phoneRelease(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        String strOptString = DataReader.optString(map, MessagingConstants.ContentCard.UIKeys.CONTENT, (String) null);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(map, Messaging…ard.UIKeys.CONTENT, null)");
        return new AepText(strOptString);
    }

    public final AepImage createAepImage$messaging_phoneRelease(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new AepImage(DataReader.optString(map, "url", (String) null), DataReader.optString(map, MessagingConstants.ContentCard.UIKeys.DARK_URL, (String) null));
    }

    public final AepButton createAepButton$messaging_phoneRelease(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        String strOptString = DataReader.optString(map, MessagingConstants.ContentCard.UIKeys.INTERACT_ID, (String) null);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(map, Messaging…UIKeys.INTERACT_ID, null)");
        String strOptString2 = DataReader.optString(map, MessagingConstants.ContentCard.UIKeys.ACTION_URL, (String) null);
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(map, Messaging….UIKeys.ACTION_URL, null)");
        Map<String, ? extends Object> mapOptTypedMap = DataReader.optTypedMap(Object.class, map, MessagingConstants.ContentCard.UIKeys.TEXT, (Map) null);
        ContentCardSchemaDataUtils contentCardSchemaDataUtils = INSTANCE;
        Intrinsics.checkNotNullExpressionValue(mapOptTypedMap, "it");
        return new AepButton(strOptString, strOptString2, contentCardSchemaDataUtils.createAepText$messaging_phoneRelease(mapOptTypedMap));
    }

    public final AepIcon createAepDismissButton$messaging_phoneRelease(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        String strOptString = DataReader.optString(map, MessagingConstants.ContentCard.UIKeys.STYLE, "none");
        if (Intrinsics.areEqual(strOptString, MessagingConstants.ContentCard.UIKeys.SIMPLE)) {
            return new AepIcon(R.drawable.close_filled);
        }
        if (Intrinsics.areEqual(strOptString, MessagingConstants.ContentCard.UIKeys.CIRCLE)) {
            return new AepIcon(R.drawable.cancel_filled);
        }
        return null;
    }

    public final AepUITemplate getTemplate$messaging_phoneRelease(ContentCardSchemaData contentCardSchemaData) {
        Intrinsics.checkNotNullParameter(contentCardSchemaData, "contentCardSchemaData");
        try {
            Object content = contentCardSchemaData.getContent();
            Map<String, ? extends Object> map = content instanceof Map ? (Map) content : null;
            if (map == null) {
                throw new IllegalArgumentException("Content map is null");
            }
            String uniqueId = contentCardSchemaData.parent.getProposition().getUniqueId();
            Intrinsics.checkNotNullExpressionValue(uniqueId, "contentCardSchemaData.parent.proposition.uniqueId");
            Map<String, Object> meta = contentCardSchemaData.getMeta();
            Object obj = meta != null ? meta.get(MessagingConstants.ContentCard.UIKeys.ADOBE) : null;
            Map map2 = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map2 != null ? map2.get(MessagingConstants.ContentCard.UIKeys.TEMPLATE) : null;
            if (Intrinsics.areEqual(obj2, AepUITemplateType.SMALL_IMAGE.getTypeName())) {
                return INSTANCE.createSmallImageTemplate(map, uniqueId);
            }
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Unsupported template type: " + obj2 + ". Skipping the content card.", new Object[0]);
            return null;
        } catch (Exception e) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to parse content card schema data: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    private final AepUITemplate createSmallImageTemplate(Map<String, ? extends Object> contentMap, String id) {
        Map<String, ? extends Object> typedMap = DataReader.getTypedMap(Object.class, contentMap, "title");
        AepText aepTextCreateAepText$messaging_phoneRelease = typedMap != null ? INSTANCE.createAepText$messaging_phoneRelease(typedMap) : null;
        if (aepTextCreateAepText$messaging_phoneRelease == null || aepTextCreateAepText$messaging_phoneRelease.getContent().length() == 0) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Title is missing in the content card with id: " + id + ". Skipping the content card.", new Object[0]);
            return null;
        }
        Map<String, ? extends Object> mapOptTypedMap = DataReader.optTypedMap(Object.class, contentMap, "body", (Map) null);
        AepText aepTextCreateAepText$messaging_phoneRelease2 = mapOptTypedMap != null ? INSTANCE.createAepText$messaging_phoneRelease(mapOptTypedMap) : null;
        Map<String, ? extends Object> mapOptTypedMap2 = DataReader.optTypedMap(Object.class, contentMap, MessagingConstants.ContentCard.UIKeys.IMAGE, (Map) null);
        AepImage aepImageCreateAepImage$messaging_phoneRelease = mapOptTypedMap2 != null ? INSTANCE.createAepImage$messaging_phoneRelease(mapOptTypedMap2) : null;
        String strOptString = DataReader.optString(contentMap, MessagingConstants.ContentCard.UIKeys.ACTION_URL, (String) null);
        List listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, contentMap, MessagingConstants.ContentCard.UIKeys.BUTTONS, CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(listOptTypedListOfMap, "optTypedListOfMap(Any::c…eys.BUTTONS, emptyList())");
        List<Map<String, ? extends Object>> list = listOptTypedListOfMap;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Map<String, ? extends Object> map : list) {
            ContentCardSchemaDataUtils contentCardSchemaDataUtils = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(map, "it");
            arrayList.add(contentCardSchemaDataUtils.createAepButton$messaging_phoneRelease(map));
        }
        Map<String, ? extends Object> mapOptTypedMap3 = DataReader.optTypedMap(Object.class, contentMap, MessagingConstants.ContentCard.UIKeys.DISMISS_BTN, (Map) null);
        return new SmallImageTemplate(id, aepTextCreateAepText$messaging_phoneRelease, aepTextCreateAepText$messaging_phoneRelease2, aepImageCreateAepImage$messaging_phoneRelease, strOptString, arrayList, mapOptTypedMap3 != null ? INSTANCE.createAepDismissButton$messaging_phoneRelease(mapOptTypedMap3) : null);
    }

    public final AepUI<?, ?> getAepUI$messaging_phoneRelease(AepUITemplate uiTemplate) {
        Intrinsics.checkNotNullParameter(uiTemplate, "uiTemplate");
        if (uiTemplate instanceof SmallImageTemplate) {
            return new SmallImageUI((SmallImageTemplate) uiTemplate, new SmallImageCardUIState(false, false, 3, null));
        }
        Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Unsupported template type: " + uiTemplate.getClass().getSimpleName(), new Object[0]);
        return null;
    }

    public final AepUITemplate buildTemplate$messaging_phoneRelease(Proposition proposition) {
        ContentCardSchemaData contentCardSchemaData;
        Intrinsics.checkNotNullParameter(proposition, "proposition");
        if (isContentCard$messaging_phoneRelease(proposition) && proposition.getItems().size() > 0 && (contentCardSchemaData = proposition.getItems().get(0).getContentCardSchemaData()) != null) {
            return INSTANCE.getTemplate$messaging_phoneRelease(contentCardSchemaData);
        }
        return null;
    }

    public final boolean isContentCard$messaging_phoneRelease(Proposition proposition) {
        Intrinsics.checkNotNullParameter(proposition, "proposition");
        List<PropositionItem> items = proposition.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "proposition.items");
        if (!items.isEmpty()) {
            PropositionItem propositionItem = proposition.getItems().get(0);
            if ((propositionItem != null ? propositionItem.getSchema() : null) == SchemaType.CONTENT_CARD) {
                return true;
            }
        }
        return false;
    }
}
