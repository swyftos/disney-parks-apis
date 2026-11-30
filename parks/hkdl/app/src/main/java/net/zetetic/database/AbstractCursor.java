package net.zetetic.database;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObservable;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class AbstractCursor implements Cursor {
    protected boolean b;
    protected ContentResolver c;
    private Uri d;
    private ContentObserver f;
    private boolean g;
    private final Object e = new Object();
    private final DataSetObservable h = new DataSetObservable();
    private final ContentObservable i = new ContentObservable();
    private Bundle j = Bundle.EMPTY;
    protected int a = -1;

    protected static class SelfContentObserver extends ContentObserver {
        WeakReference<AbstractCursor> a;

        public SelfContentObserver(AbstractCursor abstractCursor) {
            super(null);
            this.a = new WeakReference<>(abstractCursor);
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return false;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            AbstractCursor abstractCursor = this.a.get();
            if (abstractCursor != null) {
                abstractCursor.b(false);
            }
        }
    }

    protected void a() {
        if (-1 == this.a || getCount() == this.a) {
            throw new CursorIndexOutOfBoundsException(this.a, getCount());
        }
    }

    protected void b(boolean z) {
        synchronized (this.e) {
            try {
                this.i.dispatchChange(z, null);
                Uri uri = this.d;
                if (uri != null && z) {
                    this.c.notifyChange(uri, this.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b = true;
        this.i.unregisterAll();
        f();
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
        String string = getString(i);
        if (string == null) {
            charArrayBuffer.sizeCopied = 0;
            return;
        }
        char[] cArr = charArrayBuffer.data;
        if (cArr == null || cArr.length < string.length()) {
            charArrayBuffer.data = string.toCharArray();
        } else {
            string.getChars(0, string.length(), cArr, 0);
        }
        charArrayBuffer.sizeCopied = string.length();
    }

    @Override // android.database.Cursor
    public void deactivate() {
        f();
    }

    protected void f() {
        ContentObserver contentObserver = this.f;
        if (contentObserver != null) {
            this.c.unregisterContentObserver(contentObserver);
            this.g = false;
        }
        this.h.notifyInvalidated();
    }

    protected void finalize() {
        ContentObserver contentObserver = this.f;
        if (contentObserver != null && this.g) {
            this.c.unregisterContentObserver(contentObserver);
        }
        try {
            if (this.b) {
                return;
            }
            close();
        } catch (Exception unused) {
        }
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int i) {
        throw new UnsupportedOperationException("getBlob is not supported");
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        return getColumnNames().length;
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            Logger.c("Cursor", "requesting column name with table name -- " + str, new Exception());
            str = str.substring(iLastIndexOf + 1);
        }
        String[] columnNames = getColumnNames();
        int length = columnNames.length;
        for (int i = 0; i < length; i++) {
            if (columnNames[i].equalsIgnoreCase(str)) {
                return i;
            }
        }
        return -1;
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String str) {
        int columnIndex = getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist");
    }

    @Override // android.database.Cursor
    public String getColumnName(int i) {
        return getColumnNames()[i];
    }

    @Override // android.database.Cursor
    public abstract String[] getColumnNames();

    @Override // android.database.Cursor
    public abstract int getCount();

    @Override // android.database.Cursor
    public Bundle getExtras() {
        return this.j;
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        Uri uri;
        synchronized (this.e) {
            uri = this.d;
        }
        return uri;
    }

    @Override // android.database.Cursor
    public final int getPosition() {
        return this.a;
    }

    @Override // android.database.Cursor
    public abstract String getString(int i);

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        return false;
    }

    @Override // android.database.Cursor
    public final boolean isAfterLast() {
        return getCount() == 0 || this.a == getCount();
    }

    @Override // android.database.Cursor
    public final boolean isBeforeFirst() {
        return getCount() == 0 || this.a == -1;
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        return this.b;
    }

    @Override // android.database.Cursor
    public final boolean isFirst() {
        return this.a == 0 && getCount() != 0;
    }

    @Override // android.database.Cursor
    public final boolean isLast() {
        int count = getCount();
        return this.a == count + (-1) && count != 0;
    }

    @Override // android.database.Cursor
    public final boolean move(int i) {
        return moveToPosition(this.a + i);
    }

    @Override // android.database.Cursor
    public final boolean moveToFirst() {
        return moveToPosition(0);
    }

    @Override // android.database.Cursor
    public final boolean moveToLast() {
        return moveToPosition(getCount() - 1);
    }

    @Override // android.database.Cursor
    public final boolean moveToNext() {
        return moveToPosition(this.a + 1);
    }

    @Override // android.database.Cursor
    public final boolean moveToPosition(int i) {
        int count = getCount();
        if (i >= count) {
            this.a = count;
            return false;
        }
        if (i < 0) {
            this.a = -1;
            return false;
        }
        int i2 = this.a;
        if (i == i2) {
            return true;
        }
        boolean zOnMove = onMove(i2, i);
        if (zOnMove) {
            this.a = i;
            return zOnMove;
        }
        this.a = -1;
        return zOnMove;
    }

    @Override // android.database.Cursor
    public final boolean moveToPrevious() {
        return moveToPosition(this.a - 1);
    }

    public abstract boolean onMove(int i, int i2);

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
        this.i.registerObserver(contentObserver);
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.h.registerObserver(dataSetObserver);
    }

    @Override // android.database.Cursor
    public boolean requery() {
        ContentObserver contentObserver = this.f;
        if (contentObserver != null && !this.g) {
            this.c.registerContentObserver(this.d, true, contentObserver);
            this.g = true;
        }
        this.h.notifyChanged();
        return true;
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle bundle) {
        return Bundle.EMPTY;
    }

    @Override // android.database.Cursor
    public void setExtras(Bundle bundle) {
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        this.j = bundle;
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
        synchronized (this.e) {
            try {
                this.d = uri;
                this.c = contentResolver;
                ContentObserver contentObserver = this.f;
                if (contentObserver != null) {
                    contentResolver.unregisterContentObserver(contentObserver);
                }
                SelfContentObserver selfContentObserver = new SelfContentObserver(this);
                this.f = selfContentObserver;
                this.c.registerContentObserver(this.d, true, selfContentObserver);
                this.g = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
        if (this.b) {
            return;
        }
        this.i.unregisterObserver(contentObserver);
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.h.unregisterObserver(dataSetObserver);
    }
}
