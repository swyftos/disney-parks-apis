package com.adobe.marketing.mobile.messaging;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.Color;
import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.ImageOnlyUI;
import com.adobe.marketing.mobile.aepcomposeui.LargeImageUI;
import com.adobe.marketing.mobile.aepcomposeui.SmallImageUI;
import com.adobe.marketing.mobile.aepcomposeui.state.ImageOnlyCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.state.LargeImageCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.state.SmallImageCardUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepButton;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepColor;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepIcon;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepImage;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepInboxLayout;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepText;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplateType;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.ImageOnlyTemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.InboxTemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.LargeImageTemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.SmallImageTemplate;
import com.adobe.marketing.mobile.services.DataStoring;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.DataReader;
import com.disney.wdpr_digital_key_plugin.utils.FooterTypeAttributes;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ContentCardSchemaDataUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ%\u0010\u000f\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00102\u000e\u0010\u0011\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0010H\u0000¢\u0006\u0002\b\u0012J1\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0004H\u0001¢\u0006\u0002\b\u0019J+\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u001c\u001a\u00020\u0004H\u0001¢\u0006\u0002\b\u001dJ+\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0004H\u0001¢\u0006\u0002\b J+\u0010!\u001a\u0004\u0018\u00010\"2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0004H\u0001¢\u0006\u0002\b#J+\u0010$\u001a\u0004\u0018\u00010%2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u001c\u001a\u00020\u0004H\u0001¢\u0006\u0002\b&J3\u0010'\u001a\u0004\u0018\u00010(2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010)\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0001¢\u0006\u0002\b*J\u0019\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010\u0004H\u0001¢\u0006\u0002\b.J&\u0010/\u001a\u0004\u0018\u0001002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J\u0017\u00101\u001a\u0004\u0018\u0001022\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b3J&\u00104\u001a\u0004\u0018\u0001052\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J&\u00106\u001a\u0004\u0018\u0001072\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0004H\u0002J+\u00108\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0004H\u0001¢\u0006\u0002\b9J-\u0010:\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00102\u0006\u0010;\u001a\u00020\u000b2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=H\u0000¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u0004\u0018\u00010=2\u0006\u0010A\u001a\u00020\u0004H\u0000¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u0004\u0018\u00010\u000b2\u0006\u0010E\u001a\u00020FH\u0001¢\u0006\u0002\bGJ\u0015\u0010H\u001a\u00020=2\u0006\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\bIJ\u0015\u0010J\u001a\u00020=2\u0006\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\bKJ\u001d\u0010L\u001a\u00020M2\u0006\u0010A\u001a\u00020\u00042\u0006\u0010<\u001a\u00020=H\u0000¢\u0006\u0002\bNR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006O"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardSchemaDataUtils;", "", "()V", "READ_STATE_NAMED_COLLECTION", "", "SELF_TAG", "readStateStoreCollection", "Lcom/adobe/marketing/mobile/services/NamedCollection;", "getReadStateStoreCollection", "()Lcom/adobe/marketing/mobile/services/NamedCollection;", "buildTemplate", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "proposition", "Lcom/adobe/marketing/mobile/messaging/Proposition;", "buildTemplate$messaging_phoneRelease", "copyAepUI", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "ui", "copyAepUI$messaging_phoneRelease", "createAepButtonsList", "", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepButton;", "contentMap", "", "cardId", "createAepButtonsList$messaging_phoneRelease", "createAepColor", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepColor;", "inboxId", "createAepColor$messaging_phoneRelease", "createAepDismissButton", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepIcon;", "createAepDismissButton$messaging_phoneRelease", "createAepImage", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "createAepImage$messaging_phoneRelease", "createAepInboxLayout", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepInboxLayout;", "createAepInboxLayout$messaging_phoneRelease", "createAepText", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepText;", "textKey", "createAepText$messaging_phoneRelease", "createAlignment", "Landroidx/compose/ui/Alignment;", "alignment", "createAlignment$messaging_phoneRelease", "createImageOnlyTemplate", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/ImageOnlyTemplate;", "createInboxTemplate", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/InboxTemplate;", "createInboxTemplate$messaging_phoneRelease", "createLargeImageTemplate", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/LargeImageTemplate;", "createSmallImageTemplate", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/SmallImageTemplate;", "getActionUrl", "getActionUrl$messaging_phoneRelease", "getAepUI", "uiTemplate", "isRead", "", "getAepUI$messaging_phoneRelease", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;Ljava/lang/Boolean;)Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "getReadStatus", "activityId", "getReadStatus$messaging_phoneRelease", "(Ljava/lang/String;)Ljava/lang/Boolean;", "getTemplate", "contentCardSchemaData", "Lcom/adobe/marketing/mobile/messaging/ContentCardSchemaData;", "getTemplate$messaging_phoneRelease", "isContentCard", "isContentCard$messaging_phoneRelease", "isInbox", "isInbox$messaging_phoneRelease", "setReadStatus", "", "setReadStatus$messaging_phoneRelease", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ContentCardSchemaDataUtils {
    public static final ContentCardSchemaDataUtils INSTANCE = new ContentCardSchemaDataUtils();
    private static final String READ_STATE_NAMED_COLLECTION = "MessagingReadStateCollection";
    private static final String SELF_TAG = "ContentCardSchemaDataUtils";

    private ContentCardSchemaDataUtils() {
    }

    private final NamedCollection getReadStateStoreCollection() {
        DataStoring dataStoreService = ServiceProvider.getInstance().getDataStoreService();
        if (dataStoreService != null) {
            return dataStoreService.getNamedCollection(READ_STATE_NAMED_COLLECTION);
        }
        return null;
    }

    public static /* synthetic */ AepUI getAepUI$messaging_phoneRelease$default(ContentCardSchemaDataUtils contentCardSchemaDataUtils, AepUITemplate aepUITemplate, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        return contentCardSchemaDataUtils.getAepUI$messaging_phoneRelease(aepUITemplate, bool);
    }

    public final AepUI<?, ?> getAepUI$messaging_phoneRelease(AepUITemplate uiTemplate, Boolean isRead) {
        Intrinsics.checkNotNullParameter(uiTemplate, "uiTemplate");
        if (uiTemplate instanceof SmallImageTemplate) {
            return new SmallImageUI((SmallImageTemplate) uiTemplate, new SmallImageCardUIState(false, false, isRead, 3, null));
        }
        if (uiTemplate instanceof LargeImageTemplate) {
            return new LargeImageUI((LargeImageTemplate) uiTemplate, new LargeImageCardUIState(false, false, isRead, 3, null));
        }
        if (uiTemplate instanceof ImageOnlyTemplate) {
            return new ImageOnlyUI((ImageOnlyTemplate) uiTemplate, new ImageOnlyCardUIState(false, false, isRead, 3, null));
        }
        Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Unsupported template type: " + uiTemplate.getClass().getSimpleName(), new Object[0]);
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final AepUI<?, ?> copyAepUI$messaging_phoneRelease(AepUI<?, ?> ui) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(ui, "ui");
        if (ui instanceof SmallImageUI) {
            SmallImageUI smallImageUI = (SmallImageUI) ui;
            return new SmallImageUI(smallImageUI.getTemplate(), smallImageUI.getState());
        }
        if (ui instanceof LargeImageUI) {
            LargeImageUI largeImageUI = (LargeImageUI) ui;
            return new LargeImageUI(largeImageUI.getTemplate(), largeImageUI.getState());
        }
        if (!(ui instanceof ImageOnlyUI)) {
            throw new NoWhenBranchMatchedException();
        }
        ImageOnlyUI imageOnlyUI = (ImageOnlyUI) ui;
        return new ImageOnlyUI(imageOnlyUI.getTemplate(), imageOnlyUI.getState());
    }

    public final AepUITemplate buildTemplate$messaging_phoneRelease(Proposition proposition) {
        ContentCardSchemaData contentCardSchemaData;
        Intrinsics.checkNotNullParameter(proposition, "proposition");
        if (isContentCard$messaging_phoneRelease(proposition) && (contentCardSchemaData = proposition.getItems().get(0).getContentCardSchemaData()) != null) {
            return INSTANCE.getTemplate$messaging_phoneRelease(contentCardSchemaData);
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
            String activityId = contentCardSchemaData.parent.getProposition().getActivityId();
            Map<String, Object> meta = contentCardSchemaData.getMeta();
            Object obj = meta != null ? meta.get(MessagingConstants.ContentCard.UIKeys.ADOBE) : null;
            Map map2 = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map2 != null ? map2.get(MessagingConstants.ContentCard.UIKeys.TEMPLATE) : null;
            if (Intrinsics.areEqual(obj2, AepUITemplateType.SMALL_IMAGE.getTypeName())) {
                ContentCardSchemaDataUtils contentCardSchemaDataUtils = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(activityId, "id");
                return contentCardSchemaDataUtils.createSmallImageTemplate(map, activityId);
            }
            if (Intrinsics.areEqual(obj2, AepUITemplateType.LARGE_IMAGE.getTypeName())) {
                ContentCardSchemaDataUtils contentCardSchemaDataUtils2 = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(activityId, "id");
                return contentCardSchemaDataUtils2.createLargeImageTemplate(map, activityId);
            }
            if (Intrinsics.areEqual(obj2, AepUITemplateType.IMAGE_ONLY.getTypeName())) {
                ContentCardSchemaDataUtils contentCardSchemaDataUtils3 = INSTANCE;
                Intrinsics.checkNotNullExpressionValue(activityId, "id");
                return contentCardSchemaDataUtils3.createImageOnlyTemplate(map, activityId);
            }
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Unsupported template type: " + obj2 + ". Skipping the content card.", new Object[0]);
            return null;
        } catch (Exception e) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to parse content card schema data: " + e.getMessage(), new Object[0]);
            return null;
        }
    }

    private final SmallImageTemplate createSmallImageTemplate(Map<String, ? extends Object> contentMap, String cardId) {
        AepText aepTextCreateAepText$messaging_phoneRelease = createAepText$messaging_phoneRelease(contentMap, "title", cardId);
        if (aepTextCreateAepText$messaging_phoneRelease == null || aepTextCreateAepText$messaging_phoneRelease.getContent().length() == 0) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Title is missing for SmallImage content card with id: " + cardId + ". Skipping the content card.", new Object[0]);
            return null;
        }
        return new SmallImageTemplate(cardId, aepTextCreateAepText$messaging_phoneRelease, createAepText$messaging_phoneRelease(contentMap, "body", cardId), createAepImage$messaging_phoneRelease(contentMap, cardId), getActionUrl$messaging_phoneRelease(contentMap, cardId), createAepButtonsList$messaging_phoneRelease(contentMap, cardId), createAepDismissButton$messaging_phoneRelease(contentMap, cardId));
    }

    private final LargeImageTemplate createLargeImageTemplate(Map<String, ? extends Object> contentMap, String cardId) {
        AepText aepTextCreateAepText$messaging_phoneRelease = createAepText$messaging_phoneRelease(contentMap, "title", cardId);
        if (aepTextCreateAepText$messaging_phoneRelease == null || aepTextCreateAepText$messaging_phoneRelease.getContent().length() == 0) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Title is missing for LargeImage content card with id: " + cardId + ". Skipping the content card.", new Object[0]);
            return null;
        }
        return new LargeImageTemplate(cardId, aepTextCreateAepText$messaging_phoneRelease, createAepText$messaging_phoneRelease(contentMap, "body", cardId), createAepImage$messaging_phoneRelease(contentMap, cardId), getActionUrl$messaging_phoneRelease(contentMap, cardId), createAepButtonsList$messaging_phoneRelease(contentMap, cardId), createAepDismissButton$messaging_phoneRelease(contentMap, cardId));
    }

    private final ImageOnlyTemplate createImageOnlyTemplate(Map<String, ? extends Object> contentMap, String cardId) {
        String url;
        AepImage aepImageCreateAepImage$messaging_phoneRelease = createAepImage$messaging_phoneRelease(contentMap, cardId);
        if (aepImageCreateAepImage$messaging_phoneRelease == null || (url = aepImageCreateAepImage$messaging_phoneRelease.getUrl()) == null || StringsKt.isBlank(url)) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Image is missing for ImageOnly content card with id: " + cardId + ". Skipping the content card.", new Object[0]);
            return null;
        }
        return new ImageOnlyTemplate(cardId, aepImageCreateAepImage$messaging_phoneRelease, getActionUrl$messaging_phoneRelease(contentMap, cardId), createAepDismissButton$messaging_phoneRelease(contentMap, cardId));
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

    public final AepText createAepText$messaging_phoneRelease(Map<String, ? extends Object> contentMap, String textKey, String cardId) {
        Intrinsics.checkNotNullParameter(contentMap, "contentMap");
        Intrinsics.checkNotNullParameter(textKey, "textKey");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, contentMap, textKey, null);
        if (mapOptTypedMap == null || mapOptTypedMap.isEmpty() || mapOptTypedMap.get("content") == null) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, textKey + " is null in content card with id " + cardId, new Object[0]);
            return null;
        }
        String strOptString = DataReader.optString(mapOptTypedMap, "content", null);
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(\n             …       null\n            )");
        return new AepText(strOptString);
    }

    public final AepImage createAepImage$messaging_phoneRelease(Map<String, ? extends Object> contentMap, String cardId) {
        Intrinsics.checkNotNullParameter(contentMap, "contentMap");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, contentMap, "image", null);
        if (mapOptTypedMap == null || mapOptTypedMap.isEmpty()) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Image is null in content card with id " + cardId, new Object[0]);
            return null;
        }
        return new AepImage(DataReader.optString(mapOptTypedMap, "url", null), DataReader.optString(mapOptTypedMap, MessagingConstants.ContentCard.UIKeys.DARK_URL, null));
    }

    public final List<AepButton> createAepButtonsList$messaging_phoneRelease(Map<String, ? extends Object> contentMap, String cardId) {
        Intrinsics.checkNotNullParameter(contentMap, "contentMap");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        List<Map<String, ? extends Object>> listOptTypedListOfMap = DataReader.optTypedListOfMap(Object.class, contentMap, "buttons", CollectionsKt.emptyList());
        if (listOptTypedListOfMap.isEmpty()) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Buttons are empty in content card with id " + cardId, new Object[0]);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map<String, ? extends Object> map : listOptTypedListOfMap) {
            String strOptString = DataReader.optString(map, MessagingConstants.ContentCard.UIKeys.INTERACT_ID, null);
            String strOptString2 = DataReader.optString(map, MessagingConstants.ContentCard.UIKeys.ACTION_URL, null);
            Intrinsics.checkNotNullExpressionValue(map, FooterTypeAttributes.BUTTON);
            AepText aepTextCreateAepText$messaging_phoneRelease = createAepText$messaging_phoneRelease(map, MessagingConstants.ContentCard.UIKeys.TEXT, cardId);
            if (strOptString == null || strOptString2 == null || aepTextCreateAepText$messaging_phoneRelease == null) {
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Button id, actionUrl or text is null for button in content card with id " + cardId, new Object[0]);
            } else {
                arrayList.add(new AepButton(strOptString, strOptString2, aepTextCreateAepText$messaging_phoneRelease));
            }
        }
        return arrayList;
    }

    public final AepIcon createAepDismissButton$messaging_phoneRelease(Map<String, ? extends Object> contentMap, String cardId) {
        Intrinsics.checkNotNullParameter(contentMap, "contentMap");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, contentMap, MessagingConstants.ContentCard.UIKeys.DISMISS_BTN, null);
        if (mapOptTypedMap == null || mapOptTypedMap.isEmpty()) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Dismiss button is null in content card with id " + cardId, new Object[0]);
            return null;
        }
        String strOptString = DataReader.optString(mapOptTypedMap, "style", "none");
        if (Intrinsics.areEqual(strOptString, MessagingConstants.ContentCard.UIKeys.SIMPLE)) {
            return new AepIcon(R.drawable.close_filled);
        }
        if (Intrinsics.areEqual(strOptString, MessagingConstants.ContentCard.UIKeys.CIRCLE)) {
            return new AepIcon(R.drawable.cancel_filled);
        }
        return null;
    }

    public final String getActionUrl$messaging_phoneRelease(Map<String, ? extends Object> contentMap, String cardId) {
        Intrinsics.checkNotNullParameter(contentMap, "contentMap");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        String strOptString = DataReader.optString(contentMap, MessagingConstants.ContentCard.UIKeys.ACTION_URL, null);
        String str = strOptString;
        if (str != null && !StringsKt.isBlank(str)) {
            return strOptString;
        }
        Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Action URL is null or empty in content card with id " + cardId, new Object[0]);
        return strOptString;
    }

    public final InboxTemplate createInboxTemplate$messaging_phoneRelease(Proposition proposition) {
        Intrinsics.checkNotNullParameter(proposition, "proposition");
        if (!isInbox$messaging_phoneRelease(proposition)) {
            return null;
        }
        SchemaData inboxSchemaData = proposition.getItems().get(0).getInboxSchemaData();
        Map<String, Object> content = inboxSchemaData != null ? inboxSchemaData.getContent() : null;
        String activityId = proposition.getActivityId();
        if (content == null || content.isEmpty()) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to create inbox template for id: " + activityId + ", content map is null or empty for Inbox.", new Object[0]);
            return null;
        }
        Intrinsics.checkNotNullExpressionValue(activityId, "inboxId");
        AepText aepTextCreateAepText$messaging_phoneRelease = createAepText$messaging_phoneRelease(content, MessagingConstants.Inbox.UIKeys.HEADING, activityId);
        AepInboxLayout aepInboxLayoutCreateAepInboxLayout$messaging_phoneRelease = createAepInboxLayout$messaging_phoneRelease(content, activityId);
        int iOptInt = DataReader.optInt(content, MessagingConstants.Inbox.UIKeys.CAPACITY, -1);
        if (aepTextCreateAepText$messaging_phoneRelease == null || aepTextCreateAepText$messaging_phoneRelease.getContent().length() == 0) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to create inbox template for id: " + activityId + ", heading is missing or empty.", new Object[0]);
            return null;
        }
        if (aepInboxLayoutCreateAepInboxLayout$messaging_phoneRelease == null) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to create inbox template for id: " + activityId + ", layout is missing or invalid.", new Object[0]);
            return null;
        }
        if (iOptInt <= 0) {
            Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to create inbox template for id: " + activityId + ", capacity is missing or invalid.", new Object[0]);
            return null;
        }
        Map<String, ? extends Object> mapOptTypedMap = DataReader.optTypedMap(Object.class, content, MessagingConstants.Inbox.UIKeys.EMPTY_STATE_SETTINGS, MapsKt.emptyMap());
        Map mapOptTypedMap2 = DataReader.optTypedMap(Object.class, content, MessagingConstants.Inbox.UIKeys.UNREAD_INDICATOR, MapsKt.emptyMap());
        Map mapOptTypedMap3 = DataReader.optTypedMap(Object.class, mapOptTypedMap2, MessagingConstants.Inbox.UIKeys.UNREAD_BG, MapsKt.emptyMap());
        Intrinsics.checkNotNullExpressionValue(mapOptTypedMap, MessagingConstants.Inbox.UIKeys.EMPTY_STATE_SETTINGS);
        AepText aepTextCreateAepText$messaging_phoneRelease2 = createAepText$messaging_phoneRelease(mapOptTypedMap, MessagingConstants.Inbox.UIKeys.MESSAGE, activityId);
        AepImage aepImageCreateAepImage$messaging_phoneRelease = createAepImage$messaging_phoneRelease(mapOptTypedMap, activityId);
        boolean zOptBoolean = DataReader.optBoolean(content, MessagingConstants.Inbox.UIKeys.IS_UNREAD_ENABLED, false);
        Map<String, String> mapOptStringMap = DataReader.optStringMap(mapOptTypedMap3, MessagingConstants.Inbox.UIKeys.CLR, MapsKt.emptyMap());
        Intrinsics.checkNotNullExpressionValue(mapOptStringMap, "optStringMap(\n          …tyMap()\n                )");
        AepColor aepColorCreateAepColor$messaging_phoneRelease = createAepColor$messaging_phoneRelease(mapOptStringMap, activityId);
        Map<String, ? extends Object> mapOptTypedMap4 = DataReader.optTypedMap(Object.class, mapOptTypedMap2, MessagingConstants.Inbox.UIKeys.UNREAD_ICON, MapsKt.emptyMap());
        Intrinsics.checkNotNullExpressionValue(mapOptTypedMap4, "optTypedMap(\n           …tyMap()\n                )");
        return new InboxTemplate(activityId, aepTextCreateAepText$messaging_phoneRelease, aepInboxLayoutCreateAepInboxLayout$messaging_phoneRelease, iOptInt, aepTextCreateAepText$messaging_phoneRelease2, aepImageCreateAepImage$messaging_phoneRelease, zOptBoolean, aepColorCreateAepColor$messaging_phoneRelease, createAepImage$messaging_phoneRelease(mapOptTypedMap4, activityId), createAlignment$messaging_phoneRelease(DataReader.optString(mapOptTypedMap2, MessagingConstants.Inbox.UIKeys.PLACEMENT, null)));
    }

    public final AepInboxLayout createAepInboxLayout$messaging_phoneRelease(Map<String, ? extends Object> contentMap, String inboxId) {
        Intrinsics.checkNotNullParameter(contentMap, "contentMap");
        Intrinsics.checkNotNullParameter(inboxId, "inboxId");
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, contentMap, MessagingConstants.Inbox.UIKeys.LAYOUT, null);
        if (mapOptTypedMap == null || mapOptTypedMap.isEmpty() || mapOptTypedMap.get(MessagingConstants.Inbox.UIKeys.ORIENTATION) == null) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Layout is null in inbox with id " + inboxId, new Object[0]);
            return null;
        }
        return AepInboxLayout.INSTANCE.from(DataReader.optString(mapOptTypedMap, MessagingConstants.Inbox.UIKeys.ORIENTATION, null));
    }

    public final AepColor createAepColor$messaging_phoneRelease(Map<String, ? extends Object> contentMap, String inboxId) {
        Intrinsics.checkNotNullParameter(contentMap, "contentMap");
        Intrinsics.checkNotNullParameter(inboxId, "inboxId");
        String strOptString = DataReader.optString(contentMap, MessagingConstants.Inbox.UIKeys.LIGHT, null);
        Color composeColor = strOptString != null ? ContentCardSchemaDataUtilsKt.toComposeColor(strOptString) : null;
        if (composeColor == null) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Light color is null or invalid in inbox with id " + inboxId, new Object[0]);
            return null;
        }
        String strOptString2 = DataReader.optString(contentMap, MessagingConstants.Inbox.UIKeys.DARK, null);
        return new AepColor(composeColor.unbox-impl(), strOptString2 != null ? ContentCardSchemaDataUtilsKt.toComposeColor(strOptString2) : null, null);
    }

    public final boolean isInbox$messaging_phoneRelease(Proposition proposition) {
        Intrinsics.checkNotNullParameter(proposition, "proposition");
        List<PropositionItem> items = proposition.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "proposition.items");
        if (!items.isEmpty()) {
            PropositionItem propositionItem = proposition.getItems().get(0);
            if ((propositionItem != null ? propositionItem.getSchema() : null) == SchemaType.INBOX) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Alignment createAlignment$messaging_phoneRelease(String alignment) {
        String lowerCase;
        if (alignment != null) {
            lowerCase = alignment.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            return null;
        }
        switch (lowerCase.hashCode()) {
            case -1681838926:
                if (lowerCase.equals("bottomleft")) {
                    return Alignment.Companion.getBottomStart();
                }
                return null;
            case -1139167524:
                if (lowerCase.equals("topleft")) {
                    return Alignment.Companion.getTopStart();
                }
                return null;
            case -948793881:
                if (lowerCase.equals("topright")) {
                    return Alignment.Companion.getTopEnd();
                }
                return null;
            case -591738159:
                if (lowerCase.equals("bottomright")) {
                    return Alignment.Companion.getBottomEnd();
                }
                return null;
            default:
                return null;
        }
    }

    public final void setReadStatus$messaging_phoneRelease(String activityId, boolean isRead) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        NamedCollection readStateStoreCollection = getReadStateStoreCollection();
        if (readStateStoreCollection != null) {
            readStateStoreCollection.setBoolean(activityId, isRead);
        }
    }

    public final Boolean getReadStatus$messaging_phoneRelease(String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        NamedCollection readStateStoreCollection = getReadStateStoreCollection();
        if (readStateStoreCollection != null) {
            return Boolean.valueOf(readStateStoreCollection.getBoolean(activityId, false));
        }
        return null;
    }
}
