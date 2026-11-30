package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.Message;
import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.ui.InAppMessage;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.UIService;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.DefaultPresentationUtilityProvider;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class PresentableMessageMapper {
    private static final Map<String, Message> presentableMessageMap = new HashMap();

    private static class PresentableMessageMapperSingleton {
        private static final PresentableMessageMapper INSTANCE = new PresentableMessageMapper();

        private PresentableMessageMapperSingleton() {
        }
    }

    static PresentableMessageMapper getInstance() {
        return PresentableMessageMapperSingleton.INSTANCE;
    }

    private PresentableMessageMapper() {
    }

    Message createMessage(MessagingExtension messagingExtension, PropositionItem propositionItem, Map<String, String> map, PropositionInfo propositionInfo) throws IllegalStateException, MessageRequiredFieldMissingException {
        Message messageFindExistingInternalMessage = findExistingInternalMessage(propositionItem);
        if (messageFindExistingInternalMessage != null) {
            return messageFindExistingInternalMessage;
        }
        InternalMessage internalMessage = new InternalMessage(messagingExtension, propositionItem, map, propositionInfo);
        presentableMessageMap.put(((InAppMessage) internalMessage.aepMessage.getInAppMessage()).getId(), internalMessage);
        return internalMessage;
    }

    private Message findExistingInternalMessage(PropositionItem propositionItem) {
        if (propositionItem == null) {
            return null;
        }
        for (Message message : presentableMessageMap.values()) {
            if (message.getId().equals(propositionItem.getItemId())) {
                return message;
            }
        }
        return null;
    }

    void clearPresentableMessageMap() {
        presentableMessageMap.clear();
    }

    Message getMessageFromPresentableId(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return null;
        }
        return presentableMessageMap.get(str);
    }

    static class InternalMessage implements Message {
        private static final int FILL_SCREEN = 100;
        private static final String SELF_TAG = "Message";
        private final Presentable<InAppMessage> aepMessage;
        private boolean autoTrack;
        private final String id;
        private final MessagingExtension messagingExtension;
        private final Map<String, Object> metadata;
        PropositionInfo propositionInfo;

        private InternalMessage(MessagingExtension messagingExtension, PropositionItem propositionItem, Map<String, String> map, PropositionInfo propositionInfo) throws IllegalStateException, MessageRequiredFieldMissingException {
            String str;
            this.autoTrack = true;
            this.messagingExtension = messagingExtension;
            this.propositionInfo = propositionInfo;
            UIService uIService = ServiceProvider.getInstance().getUIService();
            if (uIService == null) {
                Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "The UIService is unavailable. Aborting in-app message creation.", new Object[0]);
                throw new IllegalStateException("The UIService is unavailable");
            }
            if (propositionItem == null) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to create an in-app message, PropositionItem is null.", new Object[0]);
                throw new MessageRequiredFieldMissingException("Required field: \"PropositionItem\" is null.");
            }
            this.id = propositionItem.getItemId();
            SchemaType schema = propositionItem.getSchema();
            if (SchemaType.INAPP != schema) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Required field \"schema\" is (%s) should be of type (%s).", schema, "https://ns.adobe.com/personalization/message/in-app");
                throw new MessageRequiredFieldMissingException("Required field: \"schema\" is not equal to \"https://ns.adobe.com/personalization/message/in-app\".");
            }
            InAppSchemaData inAppSchemaData = propositionItem.getInAppSchemaData();
            if (inAppSchemaData == null) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "In-app message proposition item data is null or empty.", new Object[0]);
                throw new MessageRequiredFieldMissingException("Required field: in-app message proposition item \"data\" is null or empty.");
            }
            Map<String, Object> meta = inAppSchemaData.getMeta();
            this.metadata = meta;
            if (MapUtils.isNullOrEmpty(meta)) {
                str = "No in-app message custom metadata found in the proposition payload.";
            } else {
                str = "Found in-app message custom metadata in the proposition payload.";
            }
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, str, new Object[0]);
            try {
                String str2 = (String) inAppSchemaData.getContent();
                if (StringUtils.isNullOrEmpty(str2)) {
                    Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to create an in-app message, the html payload is null or empty.", new Object[0]);
                    throw new MessageRequiredFieldMissingException("Required field: in-app message \"content\" is null or empty.");
                }
                this.aepMessage = uIService.create(new InAppMessage(InAppMessageSettingsFromMap(inAppSchemaData.getMobileParameters(), str2, map), new MessagingFullscreenEventListener()), new DefaultPresentationUtilityProvider());
            } catch (ClassCastException unused) {
                Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to create an in-app message, in-app message content is not of type String.", new Object[0]);
                throw new MessageRequiredFieldMissingException("Required field: in-app message content is not of type String.");
            }
        }

        @Override // com.adobe.marketing.mobile.Message
        public Map<String, Object> getMetadata() {
            Map<String, Object> map = this.metadata;
            return map != null ? map : Collections.emptyMap();
        }

        @Override // com.adobe.marketing.mobile.Message
        public void track(String str, MessagingEdgeEventType messagingEdgeEventType) {
            if (messagingEdgeEventType == null) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to send a proposition interaction, MessagingEdgeEventType was null.", new Object[0]);
                return;
            }
            if (this.propositionInfo == null) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to send a proposition interaction (%s), PropositionInfo is not found for message (%s)", messagingEdgeEventType.getPropositionEventType(), this.id);
                return;
            }
            if (this.messagingExtension == null) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to send a proposition interaction (%s), MessagingExtension is not found for message (%s)", messagingEdgeEventType.getPropositionEventType(), this.id);
                return;
            }
            if (str == null) {
                str = "";
            }
            this.messagingExtension.sendPropositionInteraction(new PropositionInteraction(messagingEdgeEventType, str, this.propositionInfo, null, null).getPropositionInteractionXDM());
        }

        @Override // com.adobe.marketing.mobile.Message
        public void recordDisplay() {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "recording message display in history", new Object[0]);
            recordEventHistory(null, MessagingEdgeEventType.DISPLAY);
        }

        @Override // com.adobe.marketing.mobile.Message
        public void show() {
            Presentable<InAppMessage> presentable = this.aepMessage;
            if (presentable != null) {
                presentable.show();
            }
        }

        @Override // com.adobe.marketing.mobile.Message
        public void dismiss() {
            Presentable<InAppMessage> presentable = this.aepMessage;
            if (presentable != null) {
                presentable.dismiss();
            }
        }

        void trigger() {
            if (this.aepMessage != null) {
                if (this.autoTrack) {
                    track(null, MessagingEdgeEventType.TRIGGER);
                }
                recordEventHistory(null, MessagingEdgeEventType.TRIGGER);
            }
        }

        @Override // com.adobe.marketing.mobile.Message
        public String getId() {
            return this.id;
        }

        @Override // com.adobe.marketing.mobile.Message
        public boolean getAutoTrack() {
            return this.autoTrack;
        }

        @Override // com.adobe.marketing.mobile.Message
        public void setAutoTrack(boolean z) {
            this.autoTrack = z;
        }

        void recordEventHistory(String str, MessagingEdgeEventType messagingEdgeEventType) {
            PropositionInfo propositionInfo = this.propositionInfo;
            if (propositionInfo == null || StringUtils.isNullOrEmpty(propositionInfo.activityId)) {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to write event history event %s, proposition info is not available for message %s", messagingEdgeEventType != null ? messagingEdgeEventType.toString() : "'unknown'", this.id);
            } else {
                PropositionHistory.record(this.propositionInfo.activityId, messagingEdgeEventType, str);
            }
        }

        private InAppMessageSettings InAppMessageSettingsFromMap(Map<String, Object> map, String str, Map<String, String> map2) {
            int iOptInt = DataReader.optInt(map, OTUXParamsKeys.OT_UX_WIDTH, 100);
            int iOptInt2 = DataReader.optInt(map, "maxWidth", Integer.MAX_VALUE);
            int iOptInt3 = DataReader.optInt(map, OTUXParamsKeys.OT_UX_HEIGHT, 100);
            InAppMessageSettings.MessageAlignment messageAlignmentValueOf = InAppMessageSettings.MessageAlignment.valueOf(DataReader.optString(map, "verticalAlign", "center").toUpperCase());
            int iOptInt4 = DataReader.optInt(map, "verticalInset", 0);
            InAppMessageSettings.MessageAlignment messageAlignmentValueOf2 = InAppMessageSettings.MessageAlignment.valueOf(DataReader.optString(map, "horizontalAlign", "center").toUpperCase());
            int iOptInt5 = DataReader.optInt(map, "horizontalInset", 0);
            InAppMessageSettings.MessageAnimation messageAnimationValueOf = InAppMessageSettings.MessageAnimation.valueOf(DataReader.optString(map, "displayAnimation", "none").toUpperCase());
            InAppMessageSettings.MessageAnimation messageAnimationValueOf2 = InAppMessageSettings.MessageAnimation.valueOf(DataReader.optString(map, "dismissAnimation", "none").toUpperCase());
            String strOptString = DataReader.optString(map, "backdropColor", "#FFFFFF");
            float fOptFloat = DataReader.optFloat(map, "backdropOpacity", 0.0f);
            float fOptFloat2 = DataReader.optFloat(map, "cornerRadius", 0.0f);
            boolean zOptBoolean = DataReader.optBoolean(map, "uiTakeover", true);
            boolean zOptBoolean2 = DataReader.optBoolean(map, "fitToContent", false);
            return new InAppMessageSettings.Builder().content(str).width(iOptInt).height(iOptInt3).maxWidth(iOptInt2).verticalInset(iOptInt4).horizontalInset(iOptInt5).verticalAlignment(messageAlignmentValueOf).horizontalAlignment(messageAlignmentValueOf2).displayAnimation(messageAnimationValueOf).dismissAnimation(messageAnimationValueOf2).backgroundColor(strOptString).backdropOpacity(fOptFloat).cornerRadius(fOptFloat2).shouldTakeOverUi(zOptBoolean).shouldFitToContent(zOptBoolean2).gestureMap(DataReader.optStringMap(map, "gestures", new HashMap())).assetMap(map2).build();
        }
    }
}
