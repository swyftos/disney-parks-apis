package com.twilio.voice;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Instrumented
class Registration {
    private static final String VERSION = "3";
    private final String channelType;
    private final RegistrationData data;
    private final MessageTypes messageTypes = new MessageTypes();
    private final String version = VERSION;

    public Registration(String str, String str2) {
        this.channelType = str;
        this.data = new RegistrationData(str2);
    }

    @Instrumented
    private class MessageTypes {
        private final String CALL_TYPE;

        private MessageTypes() {
            this.CALL_TYPE = VoiceConstants.MESSAGE_TYPE_CALL;
        }

        public JSONArray toJson() {
            try {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(0, VoiceConstants.MESSAGE_TYPE_CALL);
                return jSONArray;
            } catch (JSONException e) {
                LogInstrumentation.e(getClass().getSimpleName(), e.toString());
                return null;
            }
        }
    }

    @Instrumented
    private class RegistrationData {
        String registrationId;

        public RegistrationData(String str) {
            this.registrationId = str;
        }

        public JSONObject toJson() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("registration_id", this.registrationId);
                return jSONObject;
            } catch (Exception e) {
                LogInstrumentation.e(getClass().getSimpleName(), e.toString());
                return null;
            }
        }
    }

    public JSONObject toJson() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("channel_type", this.channelType);
            jSONObject.put("message_types", this.messageTypes.toJson());
            jSONObject.put(EventKeys.DATA, this.data.toJson());
            jSONObject.put("version", this.version);
            return jSONObject;
        } catch (Exception e) {
            LogInstrumentation.e(getClass().getSimpleName(), e.toString());
            return null;
        }
    }
}
