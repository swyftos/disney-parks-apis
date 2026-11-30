package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.EventSource;
import com.adobe.marketing.mobile.EventType;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.launch.rulesengine.RuleConsequence;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DataReaderException;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.disney.id.android.Guest;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class PropositionItem implements Serializable {
    private static final String SELF_TAG = "PropositionItem";
    private Map<String, Object> itemData;
    private String itemId;
    SoftReference<Proposition> propositionReference;
    private SchemaType schema;

    public PropositionItem(String str, SchemaType schemaType, Map<String, Object> map) throws MessageRequiredFieldMissingException {
        if (StringUtils.isNullOrEmpty(str) || schemaType == null || map == null) {
            throw new MessageRequiredFieldMissingException("Id, schema or itemData is missing");
        }
        this.itemId = str;
        this.schema = schemaType;
        this.itemData = map;
    }

    public String getItemId() {
        return this.itemId;
    }

    public SchemaType getSchema() {
        return this.schema;
    }

    public Map<String, Object> getItemData() {
        return this.itemData;
    }

    Proposition getProposition() {
        return this.propositionReference.get();
    }

    public void track(MessagingEdgeEventType messagingEdgeEventType) {
        track(null, messagingEdgeEventType, null);
    }

    public void track(String str, MessagingEdgeEventType messagingEdgeEventType, List<String> list) {
        if (this.propositionReference != null) {
            PropositionHistory.record(getProposition().getActivityId(), messagingEdgeEventType, str);
        }
        Map<String, Object> mapGenerateInteractionXdm = generateInteractionXdm(str, messagingEdgeEventType, list);
        if (mapGenerateInteractionXdm == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Cannot track proposition interaction for item (%s), could not generate interactions XDM.", this.itemId);
            return;
        }
        HashMap map = new HashMap();
        map.put("trackpropositions", true);
        map.put("propositioninteraction", mapGenerateInteractionXdm);
        MobileCore.dispatchEvent(new Event.Builder("Track propositions", EventType.MESSAGING, EventSource.REQUEST_CONTENT).setEventData(map).build());
    }

    public Map<String, Object> generateInteractionXdm(MessagingEdgeEventType messagingEdgeEventType) {
        return generateInteractionXdm(null, messagingEdgeEventType, null);
    }

    public Map<String, Object> generateInteractionXdm(String str, MessagingEdgeEventType messagingEdgeEventType, List<String> list) {
        if (this.propositionReference == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Cannot generate interaction XDM for item (%s), proposition reference is not available.", this.itemId);
            return null;
        }
        return new PropositionInteraction(messagingEdgeEventType, str, PropositionInfo.createFromProposition(getProposition()), this.itemId, list).getPropositionInteractionXDM();
    }

    public Map<String, Object> getJsonContentMap() {
        JsonContentSchemaData jsonContentSchemaData;
        if (this.schema.equals(SchemaType.JSON_CONTENT) && (jsonContentSchemaData = (JsonContentSchemaData) createSchemaData(SchemaType.JSON_CONTENT)) != null) {
            return jsonContentSchemaData.getJsonObjectContent();
        }
        return null;
    }

    public List<Map<String, Object>> getJsonContentArrayList() {
        JsonContentSchemaData jsonContentSchemaData;
        if (this.schema.equals(SchemaType.JSON_CONTENT) && (jsonContentSchemaData = (JsonContentSchemaData) createSchemaData(SchemaType.JSON_CONTENT)) != null) {
            return jsonContentSchemaData.getJsonArrayContent();
        }
        return null;
    }

    public String getHtmlContent() {
        HtmlContentSchemaData htmlContentSchemaData;
        if (this.schema.equals(SchemaType.HTML_CONTENT) && (htmlContentSchemaData = (HtmlContentSchemaData) createSchemaData(SchemaType.HTML_CONTENT)) != null) {
            return htmlContentSchemaData.getContent();
        }
        return null;
    }

    public InAppSchemaData getInAppSchemaData() {
        if (this.schema.equals(SchemaType.INAPP)) {
            return (InAppSchemaData) createSchemaData(SchemaType.INAPP);
        }
        return null;
    }

    public ContentCardSchemaData getContentCardSchemaData() {
        if (!this.schema.equals(SchemaType.CONTENT_CARD)) {
            return null;
        }
        ContentCardSchemaData contentCardSchemaData = (ContentCardSchemaData) createSchemaData(SchemaType.CONTENT_CARD);
        if (contentCardSchemaData != null) {
            contentCardSchemaData.parent = this;
        }
        return contentCardSchemaData;
    }

    @Deprecated
    public FeedItemSchemaData getFeedItemSchemaData() {
        if (!this.schema.equals(SchemaType.FEED)) {
            return null;
        }
        FeedItemSchemaData feedItemSchemaData = (FeedItemSchemaData) createSchemaData(SchemaType.FEED);
        if (feedItemSchemaData != null) {
            feedItemSchemaData.parent = this;
        }
        return feedItemSchemaData;
    }

    public InboxContentSchemaData getInboxSchemaData() {
        if (this.schema.equals(SchemaType.INBOX)) {
            return (InboxContentSchemaData) createSchemaData(SchemaType.INBOX);
        }
        return null;
    }

    EventHistoryOperationSchemaData getEventHistoryOperationSchemaData() {
        if (this.schema.equals(SchemaType.EVENT_HISTORY_OPERATION)) {
            return (EventHistoryOperationSchemaData) createSchemaData(SchemaType.EVENT_HISTORY_OPERATION);
        }
        return null;
    }

    private SchemaData createSchemaData(SchemaType schemaType) {
        if (MapUtils.isNullOrEmpty(this.itemData)) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Cannot decode content, PropositionItem data is null or empty.", new Object[0]);
            return null;
        }
        JSONObject jSONObject = new JSONObject(this.itemData);
        switch (AnonymousClass1.$SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[schemaType.ordinal()]) {
            case 1:
                return new HtmlContentSchemaData(jSONObject);
            case 2:
                return new JsonContentSchemaData(jSONObject);
            case 3:
                return new InAppSchemaData(jSONObject);
            case 4:
                return new FeedItemSchemaData(jSONObject);
            case 5:
                return new ContentCardSchemaData(jSONObject);
            case 6:
                return new EventHistoryOperationSchemaData(jSONObject);
            case OTResponseCode.CORRUPTED_DATA_RESPONSE /* 7 */:
                return new InboxContentSchemaData(jSONObject);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.PropositionItem$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType;

        static {
            int[] iArr = new int[SchemaType.values().length];
            $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType = iArr;
            try {
                iArr[SchemaType.HTML_CONTENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.JSON_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.INAPP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.FEED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.CONTENT_CARD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.EVENT_HISTORY_OPERATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$adobe$marketing$mobile$messaging$SchemaType[SchemaType.INBOX.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    static PropositionItem fromRuleConsequence(RuleConsequence ruleConsequence) {
        if (ruleConsequence == null) {
            return null;
        }
        Map<String, Object> detail = ruleConsequence.getDetail();
        if (MapUtils.isNullOrEmpty(detail)) {
            return null;
        }
        return fromRuleConsequenceDetail(detail);
    }

    static PropositionItem fromRuleConsequenceDetail(Map<String, Object> map) {
        try {
            String string = DataReader.getString(map, "id");
            SchemaType schemaTypeFromString = SchemaType.fromString(DataReader.getString(map, "schema"));
            Map typedMap = DataReader.getTypedMap(Object.class, map, Guest.DATA);
            if (MapUtils.isNullOrEmpty(typedMap)) {
                Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Cannot create PropositionItem, event data is null or empty.", new Object[0]);
                return null;
            }
            return new PropositionItem(string, schemaTypeFromString, typedMap);
        } catch (MessageRequiredFieldMissingException | DataReaderException e) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "Exception caught while attempting to create a PropositionItem from an event data map: %s", e.getLocalizedMessage());
            return null;
        }
    }

    static PropositionItem fromSchemaConsequenceEvent(Event event) {
        if (event == null || MapUtils.isNullOrEmpty(event.getEventData())) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "fromRuleConsequenceEvent - Cannot create PropositionItem, event data is null or empty.", new Object[0]);
            return null;
        }
        Map mapOptTypedMap = DataReader.optTypedMap(Object.class, event.getEventData(), "triggeredconsequence", null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap)) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "fromRuleConsequenceEvent - Cannot create PropositionItem, consequence is null or empty.", new Object[0]);
            return null;
        }
        if (!DataReader.optString(mapOptTypedMap, "type", "").equals("schema")) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "fromRuleConsequenceEvent - Cannot create PropositionItem, consequence is not of type 'schema'", new Object[0]);
            return null;
        }
        Map mapOptTypedMap2 = DataReader.optTypedMap(Object.class, mapOptTypedMap, "detail", null);
        if (MapUtils.isNullOrEmpty(mapOptTypedMap2)) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "fromRuleConsequenceEvent - Cannot create PropositionItem, consequence detail is null or empty.", new Object[0]);
            return null;
        }
        return fromRuleConsequenceDetail(mapOptTypedMap2);
    }

    Map<String, Object> toEventData() {
        HashMap map = new HashMap();
        if (MapUtils.isNullOrEmpty(this.itemData)) {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "PropositionItem content is null or empty, cannot create event data map.", new Object[0]);
            return map;
        }
        map.put("id", this.itemId);
        map.put("schema", this.schema.toString());
        map.put(Guest.DATA, this.itemData);
        return map;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        this.itemId = objectInputStream.readUTF();
        this.schema = SchemaType.fromString(objectInputStream.readUTF());
        this.itemData = (Map) objectInputStream.readObject();
        this.propositionReference = new SoftReference<>((Proposition) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeUTF(this.itemId);
        objectOutputStream.writeUTF(this.schema.toString());
        objectOutputStream.writeObject(this.itemData);
        objectOutputStream.writeObject(this.propositionReference.get());
    }
}
