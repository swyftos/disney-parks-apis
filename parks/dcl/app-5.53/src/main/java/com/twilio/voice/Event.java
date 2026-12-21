package com.twilio.voice;

import android.annotation.SuppressLint;
import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
class Event extends EventMetadata {
    private JSONObject payload;

    private Event(Builder builder) {
        this.productName = builder.productName;
        this.level = builder.level;
        this.groupName = builder.groupName;
        this.eventName = builder.eventName;
        this.payload = builder.payload;
        this.payloadType = builder.payloadType;
        this.timeStamp = builder.timeStamp;
        this.timestampMS = builder.timestampMS;
    }

    @SuppressLint({"SimpleDateFormat"})
    public JSONObject toJSONObject(Context context) throws Exception {
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(timeZone);
        this.timeStamp = simpleDateFormat.format(new Date());
        JSONObject jSONObjectJsonEnvelopePreparation = jsonEnvelopePreparation(this.productName, this.eventName, this.groupName);
        jSONObjectJsonEnvelopePreparation.put(PublisherMetadata.PUBLISHER_META_DATA, jsonPublisherMetadataPreparation(context));
        jSONObjectJsonEnvelopePreparation.put(EventKeys.PAYLOAD_TYPE, this.payloadType);
        jSONObjectJsonEnvelopePreparation.put(EventKeys.PAYLOAD, this.payload);
        return jSONObjectJsonEnvelopePreparation;
    }

    public JSONObject getPayload() {
        return this.payload;
    }

    public static class Builder {
        private String eventName;
        private String groupName;
        private Constants.SeverityLevel level;
        private JSONObject payload;
        private String payloadType;
        private String productName;
        private String timeStamp;
        private long timestampMS;

        @SuppressLint({"SimpleDateFormat"})
        Builder() {
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            simpleDateFormat.setTimeZone(timeZone);
            Date date = new Date();
            this.timeStamp = simpleDateFormat.format(date);
            this.timestampMS = date.getTime();
        }

        Builder productName(String str) {
            this.productName = str;
            return this;
        }

        Builder level(Constants.SeverityLevel severityLevel) {
            this.level = severityLevel;
            return this;
        }

        Builder groupName(String str) {
            this.groupName = str;
            return this;
        }

        Builder eventName(String str) {
            this.eventName = str;
            return this;
        }

        Builder payLoadType(String str) {
            this.payloadType = str;
            return this;
        }

        Builder payLoad(JSONObject jSONObject) {
            this.payload = jSONObject;
            return this;
        }

        Event build() {
            if (this.productName == null) {
                throw new NullPointerException("productName must not be null");
            }
            if (this.level == null) {
                throw new NullPointerException("level must not be null");
            }
            if (this.groupName == null) {
                throw new NullPointerException("groupName must not be null");
            }
            if (this.eventName == null) {
                throw new NullPointerException("eventName must not be null");
            }
            if (this.payloadType == null) {
                throw new NullPointerException("payloadType must not be null");
            }
            return new Event(this);
        }
    }
}
