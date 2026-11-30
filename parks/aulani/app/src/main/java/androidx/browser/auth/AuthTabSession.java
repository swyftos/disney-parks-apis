package androidx.browser.auth;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.os.IBinder;
import android.support.customtabs.IAuthTabCallback;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class AuthTabSession {
    private final IAuthTabCallback mCallback;
    private final ComponentName mComponentName;
    private final PendingIntent mId;

    public static class PendingSession {
        private final AuthTabCallback mCallback;
        private final Executor mExecutor;
        private final PendingIntent mId;

        public PendingSession(PendingIntent r1, Executor r2, AuthTabCallback r3) {
            this.mId = r1;
            this.mExecutor = r2;
            this.mCallback = r3;
        }

        public PendingIntent getId() {
            return this.mId;
        }

        public Executor getExecutor() {
            return this.mExecutor;
        }

        public AuthTabCallback getCallback() {
            return this.mCallback;
        }
    }

    public AuthTabSession(IAuthTabCallback r1, ComponentName r2, PendingIntent r3) {
        this.mCallback = r1;
        this.mComponentName = r2;
        this.mId = r3;
    }

    IBinder getBinder() {
        return this.mCallback.asBinder();
    }

    ComponentName getComponentName() {
        return this.mComponentName;
    }

    PendingIntent getId() {
        return this.mId;
    }
}
