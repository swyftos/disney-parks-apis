package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4BlobStore;
import com.couchbase.lite.internal.core.C4Database;
import com.couchbase.lite.internal.utils.Preconditions;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class BaseDatabase {
    private C4Database c4Database;
    private final Object dbLock = new Object();
    private String path;

    protected void assertOpenChecked() throws CouchbaseLiteException {
        if (!isOpenLocked()) {
            throw new CouchbaseLiteException(com.couchbase.lite.internal.logging.Log.lookupStandardMessage("DBClosedOrCollectionDeleted"), CBLError.Domain.CBLITE, 6);
        }
    }

    protected void assertOpenUnchecked() {
        if (!isOpenLocked()) {
            throw new CouchbaseLiteError(com.couchbase.lite.internal.logging.Log.lookupStandardMessage("DBClosedOrCollectionDeleted"));
        }
    }

    protected C4BlobStore getBlobStore() throws LiteCoreException {
        C4BlobStore blobStore;
        synchronized (getDbLock()) {
            blobStore = getOpenC4DbLocked().getBlobStore();
        }
        return blobStore;
    }

    protected C4Database getC4DbOrThrowLocked() throws CouchbaseLiteException {
        assertOpenChecked();
        return (C4Database) Preconditions.assertNotNull(this.c4Database, "c4db");
    }

    protected Object getDbLock() {
        return this.dbLock;
    }

    protected String getDbPath() {
        String str;
        synchronized (getDbLock()) {
            str = this.path;
        }
        return str;
    }

    @SuppressFBWarnings({"NP_NONNULL_RETURN_VIOLATION"})
    C4Database getOpenC4Database() {
        C4Database openC4DbLocked;
        synchronized (getDbLock()) {
            openC4DbLocked = getOpenC4DbLocked();
        }
        return openC4DbLocked;
    }

    protected C4Database getOpenC4DbLocked() {
        assertOpenUnchecked();
        return (C4Database) Preconditions.assertNotNull(this.c4Database, "c4db");
    }

    protected boolean isOpen() {
        boolean zIsOpenLocked;
        synchronized (this.dbLock) {
            zIsOpenLocked = isOpenLocked();
        }
        return zIsOpenLocked;
    }

    protected boolean isOpenLocked() {
        return this.c4Database != null;
    }

    protected void setC4DatabaseLocked(C4Database c4Database) {
        this.c4Database = c4Database;
        if (c4Database != null) {
            this.path = c4Database.getDbPath();
        }
    }
}
