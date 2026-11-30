package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentCardMapper.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0001J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u0005J\u0017\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000fJ\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005H\u0001J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006H\u0001J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\bH\u0001R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardMapper;", "", "()V", "contentCardSchemaDataMap", "", "", "Lcom/adobe/marketing/mobile/messaging/ContentCardSchemaData;", "inboxPropositionItemMap", "Lcom/adobe/marketing/mobile/messaging/PropositionItem;", "clear", "", "getContentCardSchemaData", "activityId", "getInboxPropositionItem", "inboxId", "getInboxPropositionItem$messaging_phoneRelease", "removeContentCardSchemaData", "storeContentCardSchemaData", "contentCardSchemaData", "storeInboxPropositionItem", "propositionItem", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ContentCardMapper {
    private final Map<String, ContentCardSchemaData> contentCardSchemaDataMap;
    private final Map<String, PropositionItem> inboxPropositionItemMap;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<ContentCardMapper> instance$delegate = LazyKt.lazy(new Function0<ContentCardMapper>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardMapper$Companion$instance$2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ContentCardMapper m132invoke() {
            return new ContentCardMapper(null);
        }
    });

    public /* synthetic */ ContentCardMapper(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final ContentCardMapper getInstance() {
        return INSTANCE.getInstance();
    }

    private ContentCardMapper() {
        this.contentCardSchemaDataMap = new HashMap();
        this.inboxPropositionItemMap = new HashMap();
    }

    /* JADX INFO: compiled from: ContentCardMapper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardMapper$Companion;", "", "()V", "instance", "Lcom/adobe/marketing/mobile/messaging/ContentCardMapper;", "getInstance$annotations", "getInstance", "()Lcom/adobe/marketing/mobile/messaging/ContentCardMapper;", "instance$delegate", "Lkotlin/Lazy;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        private Companion() {
        }

        public final ContentCardMapper getInstance() {
            return (ContentCardMapper) ContentCardMapper.instance$delegate.getValue();
        }
    }

    public final ContentCardSchemaData getContentCardSchemaData(String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        if (activityId.length() == 0) {
            return null;
        }
        return this.contentCardSchemaDataMap.get(activityId);
    }

    public final void storeContentCardSchemaData(ContentCardSchemaData contentCardSchemaData) {
        Intrinsics.checkNotNullParameter(contentCardSchemaData, "contentCardSchemaData");
        if (contentCardSchemaData.parent.propositionReference == null) {
            return;
        }
        Map<String, ContentCardSchemaData> map = this.contentCardSchemaDataMap;
        String activityId = contentCardSchemaData.parent.getProposition().getActivityId();
        Intrinsics.checkNotNullExpressionValue(activityId, "contentCardSchemaData.pa…nt.proposition.activityId");
        map.put(activityId, contentCardSchemaData);
    }

    public final void removeContentCardSchemaData(String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        this.contentCardSchemaDataMap.remove(activityId);
    }

    public final void storeInboxPropositionItem(String inboxId, PropositionItem propositionItem) {
        Intrinsics.checkNotNullParameter(inboxId, "inboxId");
        Intrinsics.checkNotNullParameter(propositionItem, "propositionItem");
        if (inboxId.length() == 0) {
            return;
        }
        this.inboxPropositionItemMap.put(inboxId, propositionItem);
    }

    public final PropositionItem getInboxPropositionItem$messaging_phoneRelease(String inboxId) {
        Intrinsics.checkNotNullParameter(inboxId, "inboxId");
        if (inboxId.length() == 0) {
            return null;
        }
        return this.inboxPropositionItemMap.get(inboxId);
    }

    public final void clear() {
        this.contentCardSchemaDataMap.clear();
        this.inboxPropositionItemMap.clear();
    }
}
