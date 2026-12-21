package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4DocumentObserver;
import com.couchbase.lite.internal.listener.ChangeNotifier;
import com.couchbase.lite.internal.utils.Fn;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
final class DocumentChangeNotifier extends ChangeNotifier<DocumentChange> implements AutoCloseable {
    private C4DocumentObserver c4Observer;
    private final Collection collection;
    private final String docID;

    DocumentChangeNotifier(Collection collection, String str) {
        this.collection = collection;
        this.docID = str;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.collection.getDbLock()) {
            try {
                C4DocumentObserver c4DocumentObserver = this.c4Observer;
                if (c4DocumentObserver != null) {
                    c4DocumentObserver.close();
                }
                this.c4Observer = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void start(final Fn.Consumer<Runnable> consumer) throws CouchbaseLiteException {
        synchronized (this.collection.getDbLock()) {
            this.c4Observer = this.collection.createDocumentObserver(this.docID, new Runnable() { // from class: com.couchbase.lite.DocumentChangeNotifier$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DocumentChangeNotifier.$r8$lambda$PWk5yZZMqXs31sPwQAPF6F2TW_E(this.f$0, consumer);
                }
            });
        }
    }

    public static /* synthetic */ void $r8$lambda$PWk5yZZMqXs31sPwQAPF6F2TW_E(final DocumentChangeNotifier documentChangeNotifier, Fn.Consumer consumer) {
        documentChangeNotifier.getClass();
        consumer.accept(new Runnable() { // from class: com.couchbase.lite.DocumentChangeNotifier$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.documentChanged();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void documentChanged() {
        postChange(new DocumentChange(this.collection, this.docID));
    }
}
