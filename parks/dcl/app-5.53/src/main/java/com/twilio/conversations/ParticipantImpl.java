package com.twilio.conversations;

import com.twilio.conversations.internal.CallbackListenerForwarder;
import com.twilio.conversations.internal.DateUtils;
import com.twilio.conversations.internal.StatusListenerForwarder;
import com.twilio.util.TwilioLogger;
import java.util.Date;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class ParticipantImpl implements Participant, Disposable {
    private static final TwilioLogger logger = TwilioLogger.getLogger((KClass<?>) JvmClassMappingKt.getKotlinClass(ParticipantImpl.class));
    private boolean isDisposed = false;
    private long nativeHandle;

    private native void nativeDispose();

    private native void nativeGetAndSubscribeUser(CallbackListener<User> callbackListener);

    private native String nativeGetAttributes();

    private native Conversation nativeGetChannel();

    private native Long nativeGetLastConsumedMessageIndex();

    private native String nativeGetLastConsumptionTimestamp();

    private native void nativeRemove(StatusListener statusListener);

    private native void nativeUpdateAttributes(String str, StatusListener statusListener);

    @Override // com.twilio.conversations.Participant
    public native String getChannel();

    @Override // com.twilio.conversations.Participant
    public native String getDateCreated();

    @Override // com.twilio.conversations.Participant
    public native String getDateUpdated();

    @Override // com.twilio.conversations.Participant
    public native String getIdentity();

    @Override // com.twilio.conversations.Participant
    public native String getSid();

    protected ParticipantImpl(long j) {
        this.nativeHandle = j;
    }

    @Override // com.twilio.conversations.Participant
    public Long getLastReadMessageIndex() {
        checkDisposed("getLastReadMessageIndex");
        return nativeGetLastConsumedMessageIndex();
    }

    @Override // com.twilio.conversations.Participant
    public String getLastReadTimestamp() {
        checkDisposed("getLastReadTimestamp");
        return nativeGetLastConsumptionTimestamp();
    }

    @Override // com.twilio.conversations.Participant
    public Date getDateCreatedAsDate() {
        checkDisposed("getDateCreatedAsDate");
        return DateUtils.parseIso8601DateTime(getDateCreated());
    }

    @Override // com.twilio.conversations.Participant
    public Date getDateUpdatedAsDate() {
        checkDisposed("getDateUpdatedAsDate");
        return DateUtils.parseIso8601DateTime(getDateUpdated());
    }

    @Override // com.twilio.conversations.Participant
    public Conversation getConversation() {
        checkDisposed("getConversation");
        return nativeGetChannel();
    }

    @Override // com.twilio.conversations.Participant
    public Attributes getAttributes() {
        checkDisposed("getAttributes");
        try {
            return Attributes.parse(nativeGetAttributes());
        } catch (JSONException e) {
            logger.e("Unable to parse participant attributes", e);
            return Attributes.DEFAULT;
        }
    }

    @Override // com.twilio.conversations.Participant
    public void setAttributes(Attributes attributes, StatusListener statusListener) {
        checkDisposed("setAttributes");
        nativeUpdateAttributes(attributes.toString(), new StatusListenerForwarder(statusListener));
    }

    @Override // com.twilio.conversations.Participant
    public void getAndSubscribeUser(CallbackListener<User> callbackListener) {
        checkDisposed("getAndSubscribeUser");
        nativeGetAndSubscribeUser(new CallbackListenerForwarder(callbackListener));
    }

    @Override // com.twilio.conversations.Participant
    public void remove(StatusListener statusListener) {
        checkDisposed("remove");
        nativeRemove(new StatusListenerForwarder(statusListener));
    }

    @Override // com.twilio.conversations.Disposable
    public void dispose() {
        synchronized (this) {
            try {
                checkDisposed("dispose");
                if (!this.isDisposed) {
                    nativeDispose();
                }
                this.nativeHandle = 0L;
                this.isDisposed = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void checkDisposed(String str) {
        if (this.isDisposed) {
            logger.e("Attempt to use disposed object in Participant#" + str);
        }
    }
}
