package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentCardMapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0007\u001a\u00020\bH\u0001¢\u0006\u0002\b\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0005H\u0001J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0006H\u0001R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardMapper;", "", "()V", "contentCardSchemaDataMap", "", "", "Lcom/adobe/marketing/mobile/messaging/ContentCardSchemaData;", "clear", "", "clear$messaging_phoneRelease", "getContentCardSchemaData", "propositionId", "removeContentCardSchemaData", "storeContentCardSchemaData", "contentCardSchemaData", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ContentCardMapper {
    private final Map<String, ContentCardSchemaData> contentCardSchemaDataMap;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<ContentCardMapper> instance$delegate = LazyKt.lazy(new Function0<ContentCardMapper>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardMapper$Companion$instance$2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final ContentCardMapper m383invoke() {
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
    }

    /* JADX INFO: compiled from: ContentCardMapper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardMapper$Companion;", "", "()V", "instance", "Lcom/adobe/marketing/mobile/messaging/ContentCardMapper;", "getInstance$annotations", "getInstance", "()Lcom/adobe/marketing/mobile/messaging/ContentCardMapper;", "instance$delegate", "Lkotlin/Lazy;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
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

    public final ContentCardSchemaData getContentCardSchemaData(String propositionId) {
        Intrinsics.checkNotNullParameter(propositionId, "propositionId");
        if (StringUtils.isNullOrEmpty(propositionId)) {
            return null;
        }
        return this.contentCardSchemaDataMap.get(propositionId);
    }

    @JvmName(name = "storeContentCardSchemaData")
    public final void storeContentCardSchemaData(ContentCardSchemaData contentCardSchemaData) {
        Intrinsics.checkNotNullParameter(contentCardSchemaData, "contentCardSchemaData");
        PropositionItem propositionItem = contentCardSchemaData.parent;
        if (propositionItem.propositionReference == null) {
            return;
        }
        Map<String, ContentCardSchemaData> map = this.contentCardSchemaDataMap;
        String uniqueId = propositionItem.getProposition().getUniqueId();
        Intrinsics.checkNotNullExpressionValue(uniqueId, "contentCardSchemaData.parent.proposition.uniqueId");
        map.put(uniqueId, contentCardSchemaData);
    }

    @JvmName(name = "removeContentCardSchemaData")
    public final void removeContentCardSchemaData(String propositionId) {
        Intrinsics.checkNotNullParameter(propositionId, "propositionId");
        this.contentCardSchemaDataMap.remove(propositionId);
    }

    public final void clear$messaging_phoneRelease() {
        this.contentCardSchemaDataMap.clear();
    }
}
