package net.zetetic.database;

import android.database.CharArrayBuffer;
import android.database.StaleDataException;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class AbstractWindowedCursor extends AbstractCursor {
    protected CursorWindow k;

    @Override // net.zetetic.database.AbstractCursor
    protected void b() {
        super.b();
        if (this.k == null) {
            throw new StaleDataException("Attempting to access a closed CursorWindow.Most probable cause: cursor is deactivated prior to calling this method.");
        }
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
        this.k.w(this.a, i, charArrayBuffer);
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public byte[] getBlob(int i) {
        b();
        return this.k.H(this.a, i);
    }

    @Override // android.database.Cursor
    public double getDouble(int i) {
        b();
        return this.k.K(this.a, i);
    }

    @Override // android.database.Cursor
    public float getFloat(int i) {
        b();
        return this.k.O(this.a, i);
    }

    @Override // android.database.Cursor
    public int getInt(int i) {
        b();
        return this.k.P(this.a, i);
    }

    @Override // android.database.Cursor
    public long getLong(int i) {
        b();
        return this.k.Q(this.a, i);
    }

    @Override // android.database.Cursor
    public short getShort(int i) {
        b();
        return this.k.Y(this.a, i);
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public String getString(int i) {
        b();
        return this.k.c0(this.a, i);
    }

    @Override // android.database.Cursor
    public int getType(int i) {
        return this.k.d0(this.a, i);
    }

    @Override // android.database.Cursor
    public boolean isNull(int i) {
        return this.k.d0(this.a, i) == 0;
    }

    @Override // net.zetetic.database.AbstractCursor
    protected void n() {
        super.n();
        q();
    }

    protected void q() {
        CursorWindow cursorWindow = this.k;
        if (cursorWindow != null) {
            cursorWindow.close();
            this.k = null;
        }
    }

    public CursorWindow u() {
        return this.k;
    }

    public void w(CursorWindow cursorWindow) {
        if (cursorWindow != this.k) {
            q();
            this.k = cursorWindow;
        }
    }
}
