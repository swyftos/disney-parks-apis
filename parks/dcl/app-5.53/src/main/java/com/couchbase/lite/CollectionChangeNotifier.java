package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4DocumentChange;
import com.couchbase.lite.internal.listener.ChangeNotifier;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
final class CollectionChangeNotifier extends ChangeNotifier<CollectionChange> implements AutoCloseable {
    private static final int MAX_CHANGES = 1000;
    private static final int REQUESTED_CHANGES = 100;
    private ChangeNotifier.C4ChangeProducer<C4DocumentChange> c4Observer;
    private final Collection collection;

    CollectionChangeNotifier(Collection collection) {
        this.collection = (Collection) Preconditions.assertNotNull(collection, "collection");
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.collection.getDbLock()) {
            try {
                ChangeNotifier.C4ChangeProducer<C4DocumentChange> c4ChangeProducer = this.c4Observer;
                if (c4ChangeProducer != null) {
                    c4ChangeProducer.close();
                }
                this.c4Observer = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void start(final Fn.Consumer<Runnable> consumer) throws CouchbaseLiteException {
        synchronized (this.collection.getDbLock()) {
            this.c4Observer = this.collection.createCollectionObserver(new Runnable() { // from class: com.couchbase.lite.CollectionChangeNotifier$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    CollectionChangeNotifier.$r8$lambda$1DONvIQaBqzyw2Q2dmCaaPF1G30(this.f$0, consumer);
                }
            });
        }
    }

    public static /* synthetic */ void $r8$lambda$1DONvIQaBqzyw2Q2dmCaaPF1G30(final CollectionChangeNotifier collectionChangeNotifier, Fn.Consumer consumer) {
        collectionChangeNotifier.getClass();
        consumer.accept(new Runnable() { // from class: com.couchbase.lite.CollectionChangeNotifier$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.collectionChanged();
            }
        });
    }

    void run(ChangeNotifier.C4ChangeProducer<C4DocumentChange> c4ChangeProducer) {
        synchronized (this.collection.getDbLock()) {
            this.c4Observer = c4ChangeProducer;
        }
        collectionChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void collectionChanged() {
        synchronized (this.collection.getDbLock()) {
            try {
                ChangeNotifier.C4ChangeProducer<C4DocumentChange> c4ChangeProducer = this.c4Observer;
                if (this.collection.isOpenLocked() && c4ChangeProducer != null) {
                    ArrayList arrayList = new ArrayList();
                    boolean z = false;
                    while (true) {
                        List<C4DocumentChange> changes = c4ChangeProducer.getChanges(100);
                        if (changes == null) {
                            postChanges(arrayList);
                            return;
                        }
                        List listFilterToList = Fn.filterToList(changes, new Fn.NullablePredicate() { // from class: com.couchbase.lite.CollectionChangeNotifier$$ExternalSyntheticLambda1
                            @Override // com.couchbase.lite.internal.utils.Fn.NullablePredicate
                            public final boolean test(Object obj) {
                                return CollectionChangeNotifier.$r8$lambda$IEVPBNZpRtCv4qzpUuPL0r0J2Bw((C4DocumentChange) obj);
                            }
                        });
                        if (!listFilterToList.isEmpty()) {
                            boolean zIsExternal = ((C4DocumentChange) listFilterToList.get(0)).isExternal();
                            if (arrayList.size() + listFilterToList.size() > 1000 || z != zIsExternal) {
                                postChanges(arrayList);
                                arrayList = new ArrayList();
                            }
                            arrayList.addAll(Fn.mapToList(listFilterToList, new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.CollectionChangeNotifier$$ExternalSyntheticLambda2
                                @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
                                public final Object apply(Object obj) {
                                    return ((C4DocumentChange) obj).getDocID();
                                }
                            }));
                            z = zIsExternal;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ boolean $r8$lambda$IEVPBNZpRtCv4qzpUuPL0r0J2Bw(C4DocumentChange c4DocumentChange) {
        return c4DocumentChange != null;
    }

    private void postChanges(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        postChange(new CollectionChange(this.collection, list));
    }
}
