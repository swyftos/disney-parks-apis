package com.twilio.conversations;

import com.twilio.util.TwilioLogger;
import java.util.List;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
final class Participants implements Disposable {
    private static final TwilioLogger logger = TwilioLogger.getLogger((KClass<?>) JvmClassMappingKt.getKotlinClass(Participants.class));
    private boolean isDisposed = false;
    private long nativeHandle;

    native void nativeAddByAddress(String str, String str2, String str3, StatusListener statusListener);

    native void nativeAddByIdentity(String str, String str2, StatusListener statusListener);

    native void nativeDispose();

    native Participant nativeGetMember(String str);

    native Participant nativeGetMemberBySid(String str);

    native List<Participant> nativeGetMembersList();

    native void nativeRemove(Participant participant, StatusListener statusListener);

    native void nativeRemoveByIdentity(String str, StatusListener statusListener);

    protected Participants(long j) {
        this.nativeHandle = j;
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
            logger.e("Attempt to use disposed object in Participants#" + str);
        }
    }
}
