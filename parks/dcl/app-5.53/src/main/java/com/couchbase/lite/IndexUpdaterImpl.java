package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4IndexUpdater;
import com.couchbase.lite.internal.fleece.FLEncoder;
import com.couchbase.lite.internal.fleece.FLValue;
import com.couchbase.lite.internal.fleece.MRoot;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.JSONUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
class IndexUpdaterImpl implements IndexUpdater, AutoCloseable {
    private C4IndexUpdater c4Updater;
    private final IndexUpdaterContext context;
    final Object lock = new Object();

    IndexUpdaterImpl(C4IndexUpdater c4IndexUpdater, Database database) {
        this.c4Updater = c4IndexUpdater;
        this.context = new IndexUpdaterContext(database, this);
    }

    @Override // com.couchbase.lite.IndexUpdater
    public void setVector(List<Float> list, final int i) throws Exception {
        final float[] fArr;
        assertInBounds(i);
        if (list == null) {
            fArr = null;
        } else {
            float[] fArr2 = new float[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                fArr2[i2] = list.get(i2).floatValue();
            }
            fArr = fArr2;
        }
        try {
            withLockedC4Updater(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.IndexUpdaterImpl$$ExternalSyntheticLambda1
                @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
                public final void accept(Object obj) throws Exception {
                    ((C4IndexUpdater) obj).setVector(i, fArr);
                }
            });
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    @Override // com.couchbase.lite.IndexUpdater
    public void skipVector(final int i) throws Exception {
        assertInBounds(i);
        withLockedC4Updater(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.IndexUpdaterImpl$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                ((C4IndexUpdater) obj).skipVector(i);
            }
        });
    }

    @Override // com.couchbase.lite.IndexUpdater
    public void finish() throws CouchbaseLiteException {
        try {
            synchronized (this.context.getDbLock()) {
                withLockedC4Updater(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.IndexUpdaterImpl$$ExternalSyntheticLambda0
                    @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
                    public final void accept(Object obj) throws Exception {
                        IndexUpdaterImpl.m438$r8$lambda$zYCp4Ns6vW1h6FtgTsJqUqhZTc(this.f$0, (C4IndexUpdater) obj);
                    }
                });
            }
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e);
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$zYCp4Ns6vW1h6Ft-gTsJqUqhZTc, reason: not valid java name */
    public static /* synthetic */ void m438$r8$lambda$zYCp4Ns6vW1h6FtgTsJqUqhZTc(IndexUpdaterImpl indexUpdaterImpl, C4IndexUpdater c4IndexUpdater) throws Exception {
        indexUpdaterImpl.getClass();
        c4IndexUpdater.finish();
        indexUpdaterImpl.release();
    }

    @Override // com.couchbase.lite.ArrayInterface
    public int count() {
        return getOpenC4Updater().getCount();
    }

    @Override // com.couchbase.lite.IndexUpdater, java.lang.AutoCloseable
    public void close() throws Exception {
        C4IndexUpdater c4IndexUpdaterRelease;
        synchronized (this.lock) {
            c4IndexUpdaterRelease = release();
        }
        if (c4IndexUpdaterRelease != null) {
            c4IndexUpdaterRelease.close();
        }
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Object getValue(int i) {
        return getValueAt(i);
    }

    @Override // com.couchbase.lite.ArrayInterface
    public int getInt(int i) {
        FLValue fLValueAt = getFLValueAt(i);
        if (fLValueAt == null) {
            return 0;
        }
        return (int) fLValueAt.asInt();
    }

    @Override // com.couchbase.lite.ArrayInterface
    public long getLong(int i) {
        FLValue fLValueAt = getFLValueAt(i);
        if (fLValueAt == null) {
            return 0L;
        }
        return fLValueAt.asInt();
    }

    @Override // com.couchbase.lite.ArrayInterface
    public float getFloat(int i) {
        FLValue fLValueAt = getFLValueAt(i);
        if (fLValueAt == null) {
            return 0.0f;
        }
        return fLValueAt.asFloat();
    }

    @Override // com.couchbase.lite.ArrayInterface
    public double getDouble(int i) {
        FLValue fLValueAt = getFLValueAt(i);
        if (fLValueAt == null) {
            return 0.0d;
        }
        return fLValueAt.asDouble();
    }

    @Override // com.couchbase.lite.ArrayInterface
    public boolean getBoolean(int i) {
        FLValue fLValueAt = getFLValueAt(i);
        return fLValueAt != null && fLValueAt.asBool();
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Number getNumber(int i) {
        return CBLConverter.asNumber(getValueAt(i));
    }

    @Override // com.couchbase.lite.ArrayInterface
    public String getString(int i) {
        Object valueAt = getValueAt(i);
        if (valueAt instanceof String) {
            return (String) valueAt;
        }
        return null;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Date getDate(int i) {
        return JSONUtils.toDate(getString(i));
    }

    @Override // com.couchbase.lite.ArrayInterface
    public Blob getBlob(int i) {
        Object valueAt = getValueAt(i);
        if (valueAt instanceof Blob) {
            return (Blob) valueAt;
        }
        return null;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public ArrayInterface getArray(int i) {
        Object valueAt = getValueAt(i);
        if (valueAt instanceof ArrayInterface) {
            return (ArrayInterface) valueAt;
        }
        return null;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public DictionaryInterface getDictionary(int i) {
        Object valueAt = getValueAt(i);
        if (valueAt instanceof DictionaryInterface) {
            return (DictionaryInterface) valueAt;
        }
        return null;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public List<Object> toList() {
        int iCount = count();
        ArrayList arrayList = new ArrayList(iCount);
        for (int i = 0; i < iCount; i++) {
            arrayList.add(getValueAt(i));
        }
        return arrayList;
    }

    @Override // com.couchbase.lite.ArrayInterface
    public String toJSON() throws CouchbaseLiteException {
        int iCount = count();
        try {
            FLEncoder.JSONEncoder jSONEncoder = FLEncoder.getJSONEncoder();
            try {
                jSONEncoder.beginArray(iCount);
                for (int i = 0; i < iCount; i++) {
                    jSONEncoder.writeValue(getFLValueAt(i));
                }
                jSONEncoder.endArray();
                String strFinishJSON = jSONEncoder.finishJSON();
                jSONEncoder.close();
                return strFinishJSON;
            } catch (Throwable th) {
                if (jSONEncoder != null) {
                    try {
                        jSONEncoder.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (LiteCoreException e) {
            throw CouchbaseLiteException.convertException(e, "Cannot encode updater: " + this);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<Object> iterator() {
        return toList().iterator();
    }

    boolean isClosed() {
        boolean z;
        synchronized (this.lock) {
            z = this.c4Updater == null;
        }
        return z;
    }

    private Object getValueAt(int i) {
        FLValue fLValueAt = getFLValueAt(i);
        if (fLValueAt == null) {
            return null;
        }
        return new MRoot(this.context, fLValueAt, false).asNative();
    }

    private FLValue getFLValueAt(int i) {
        FLValue valueAt;
        assertInBounds(i);
        synchronized (this.lock) {
            valueAt = getOpenC4Updater().getValueAt(i);
        }
        return valueAt;
    }

    private void assertInBounds(int i) {
        if (i < 0 || i >= count()) {
            throw new ArrayIndexOutOfBoundsException("index " + i + " is not 0 <= index < " + count());
        }
    }

    private <E extends Exception> void withLockedC4Updater(Fn.ConsumerThrows<C4IndexUpdater, E> consumerThrows) throws Exception {
        synchronized (this.lock) {
            consumerThrows.accept(getOpenC4Updater());
        }
    }

    private C4IndexUpdater getOpenC4Updater() {
        C4IndexUpdater c4IndexUpdater = this.c4Updater;
        if (c4IndexUpdater != null) {
            return c4IndexUpdater;
        }
        throw new CouchbaseLiteError("Attempt to use an updater after it has been closed");
    }

    private C4IndexUpdater release() {
        C4IndexUpdater c4IndexUpdater = this.c4Updater;
        this.c4Updater = null;
        return c4IndexUpdater;
    }
}
