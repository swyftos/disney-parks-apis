package com.twilio.conversations;

import com.twilio.conversations.internal.StatusListenerForwarder;
import com.twilio.util.TwilioLogger;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class UserImpl implements User, Disposable {
    private static final TwilioLogger logger = TwilioLogger.getLogger((KClass<?>) JvmClassMappingKt.getKotlinClass(UserImpl.class));
    private boolean isDisposed = false;
    private long nativeHandle;

    private native void nativeDispose();

    private native String nativeGetAttributes();

    private native void nativeSetFriendlyName(String str, StatusListener statusListener);

    private native void nativeUpdateAttributes(String str, StatusListener statusListener);

    @Override // com.twilio.conversations.User
    public native String getFriendlyName();

    @Override // com.twilio.conversations.User
    public native String getIdentity();

    @Override // com.twilio.conversations.User
    public native boolean isNotifiable();

    @Override // com.twilio.conversations.User
    public native boolean isOnline();

    @Override // com.twilio.conversations.User
    public native boolean isSubscribed();

    @Override // com.twilio.conversations.User
    public native void unsubscribe();

    protected UserImpl(long j) {
        this.nativeHandle = j;
    }

    @Override // com.twilio.conversations.User
    public void setFriendlyName(String str, StatusListener statusListener) {
        checkDisposed("setFriendlyName");
        nativeSetFriendlyName(str, new StatusListenerForwarder(statusListener));
    }

    @Override // com.twilio.conversations.User
    public Attributes getAttributes() {
        checkDisposed("getAttributes");
        try {
            return Attributes.parse(nativeGetAttributes());
        } catch (JSONException e) {
            logger.e("Unable to parse user attributes", e);
            return Attributes.DEFAULT;
        }
    }

    @Override // com.twilio.conversations.User
    public void setAttributes(Attributes attributes, StatusListener statusListener) {
        checkDisposed("setAttributes");
        nativeUpdateAttributes(attributes.toString(), new StatusListenerForwarder(statusListener));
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
            logger.e("Attempt to use disposed object in UserInfo#" + str);
        }
    }
}
