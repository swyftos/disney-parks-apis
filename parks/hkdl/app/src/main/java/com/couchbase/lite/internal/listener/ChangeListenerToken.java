package com.couchbase.lite.internal.listener;

import com.couchbase.lite.ChangeListener;
import com.couchbase.lite.ListenerToken;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class ChangeListenerToken<T> extends ListenerToken {
    public static final ChangeListenerToken<Void> DUMMY = new ChangeListenerToken<Void>(new ChangeListener() { // from class: com.couchbase.lite.internal.listener.b
        @Override // com.couchbase.lite.ChangeListener
        public final void changed(Object obj) {
            ChangeListenerToken.f((Void) obj);
        }
    }, null, new Fn.Consumer() { // from class: com.couchbase.lite.internal.listener.c
        @Override // com.couchbase.lite.internal.utils.Fn.Consumer
        public final void accept(Object obj) {
            ChangeListenerToken.b((ListenerToken) obj);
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

    public ChangeListenerToken(ChangeListener<T> changeListener, Executor executor, Fn.Consumer<ListenerToken> consumer) {
        super(executor, consumer);
        this.listener = (ChangeListener) Preconditions.assertNotNull(changeListener, "listener");
    }

    public static /* synthetic */ void b(ListenerToken listenerToken) {
    }

    public static /* synthetic */ void f(Void r0) {
    }

    public String getKey() {
        return this.key;
    }

    public void postChange(final T t) {
        send(new Runnable() { // from class: com.couchbase.lite.internal.listener.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.listener.changed(t);
            }
        });
    }

    public void setKey(String str) {
        this.key = str;
    }

    @Override // com.couchbase.lite.ListenerToken
    public String toString() {
        return "ChangeListenerToken{@" + this.key + ": " + this.listener + super.toString() + "}";
    }
}
