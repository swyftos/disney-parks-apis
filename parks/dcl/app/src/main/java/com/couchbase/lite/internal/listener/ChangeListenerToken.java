package com.couchbase.lite.internal.listener;

import com.couchbase.lite.ChangeListener;
import com.couchbase.lite.ListenerToken;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class ChangeListenerToken<T> extends ListenerToken {
    public static final ChangeListenerToken<Void> DUMMY = new ChangeListenerToken<Void>(new ChangeListener() { // from class: com.couchbase.lite.internal.listener.ChangeListenerToken$$ExternalSyntheticLambda1
        @Override // com.couchbase.lite.ChangeListener
        public final void changed(Object obj) {
            ChangeListenerToken.$r8$lambda$zDUIv7jmTQWM8SE3pe_zZQEuOqM((Void) obj);
        }
    }, null, new Fn.Consumer() { // from class: com.couchbase.lite.internal.listener.ChangeListenerToken$$ExternalSyntheticLambda2
        @Override // com.couchbase.lite.internal.utils.Fn.Consumer
        public final void accept(Object obj) {
            ChangeListenerToken.$r8$lambda$RkZgkyN9FCZDbrNBx1vCx46iCQ0((ListenerToken) obj);
        }
    }) { // from class: com.couchbase.lite.internal.listener.ChangeListenerToken.1
        @Override // com.couchbase.lite.internal.listener.ChangeListenerToken
        public void postChange(Void r1) {
        }

        @Override // com.couchbase.lite.internal.listener.ChangeListenerToken, com.couchbase.lite.ListenerToken
        public String toString() {
            return "Dummy Token!!";
        }
    };
    private String key;
    private final ChangeListener<T> listener;

    public static /* synthetic */ void $r8$lambda$RkZgkyN9FCZDbrNBx1vCx46iCQ0(ListenerToken listenerToken) {
    }

    public static /* synthetic */ void $r8$lambda$zDUIv7jmTQWM8SE3pe_zZQEuOqM(Void r0) {
    }

    public ChangeListenerToken(ChangeListener<T> changeListener, Executor executor, Fn.Consumer<ListenerToken> consumer) {
        super(executor, consumer);
        this.listener = (ChangeListener) Preconditions.assertNotNull(changeListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    @Override // com.couchbase.lite.ListenerToken
    public String toString() {
        return "ChangeListenerToken{@" + this.key + ": " + this.listener + super.toString() + "}";
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void postChange(final T t) {
        send(new Runnable() { // from class: com.couchbase.lite.internal.listener.ChangeListenerToken$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.listener.changed(t);
            }
        });
    }
}
