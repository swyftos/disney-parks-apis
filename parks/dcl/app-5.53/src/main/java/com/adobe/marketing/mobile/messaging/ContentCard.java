package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.MessagingEdgeEventType;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Deprecated
public class ContentCard {
    private static final String SELF_TAG = "ContentCard";
    private String actionTitle;
    private String actionUrl;
    private String body;
    private String imageUrl;
    SoftReference<ContentCardSchemaData> parent;
    private String title;

    private ContentCard() {
    }

    static class Builder {
        private final ContentCard contentCard;
        private boolean didBuild;

        Builder(String str, String str2) {
            ContentCard contentCard = new ContentCard();
            this.contentCard = contentCard;
            contentCard.title = StringUtils.isNullOrEmpty(str) ? "" : str;
            contentCard.body = StringUtils.isNullOrEmpty(str2) ? "" : str2;
            contentCard.imageUrl = "";
            contentCard.actionUrl = "";
            contentCard.actionTitle = "";
            this.didBuild = false;
        }

        Builder setImageUrl(String str) {
            throwIfAlreadyBuilt();
            this.contentCard.imageUrl = str;
            return this;
        }

        Builder setActionUrl(String str) {
            throwIfAlreadyBuilt();
            this.contentCard.actionUrl = str;
            return this;
        }

        Builder setActionTitle(String str) {
            throwIfAlreadyBuilt();
            this.contentCard.actionTitle = str;
            return this;
        }

        Builder setParent(ContentCardSchemaData contentCardSchemaData) {
            throwIfAlreadyBuilt();
            this.contentCard.parent = new SoftReference<>(contentCardSchemaData);
            return this;
        }

        ContentCard build() {
            if (StringUtils.isNullOrEmpty(this.contentCard.title) || StringUtils.isNullOrEmpty(this.contentCard.body)) {
                return null;
            }
            throwIfAlreadyBuilt();
            this.didBuild = true;
            return this.contentCard;
        }

        private void throwIfAlreadyBuilt() {
            if (this.didBuild) {
                throw new UnsupportedOperationException("Attempted to call methods on FeedItem.Builder after build() was invoked.");
            }
        }
    }

    public String getTitle() {
        return this.title;
    }

    public String getBody() {
        return this.body;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getActionUrl() {
        return this.actionUrl;
    }

    public String getActionTitle() {
        return this.actionTitle;
    }

    public void track(String str, MessagingEdgeEventType messagingEdgeEventType) {
        SoftReference<ContentCardSchemaData> softReference = this.parent;
        if (softReference == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to track ContentCard, parent schema object is unavailable.", new Object[0]);
        } else {
            softReference.get().track(str, messagingEdgeEventType);
        }
    }
}
