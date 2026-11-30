package net.zetetic.database;

import android.database.CharArrayBuffer;
import android.database.StaleDataException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public abstract class AbstractWindowedCursor extends AbstractCursor {
    protected CursorWindow k;

    @Override // net.zetetic.database.AbstractCursor
    protected void a() {
        super.a();
        if (this.k == null) {
            throw new StaleDataException("Attempting to access a closed CursorWindow.Most probable cause: cursor is deactivated prior to calling this method.");
        }
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
        this.k.k(this.a, i, charArrayBuffer);
    }

    @Override // net.zetetic.database.AbstractCursor
    protected void f() {
        super.f();
        i();
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public byte[] getBlob(int i) {
        a();
        return this.k.q(this.a, i);
    }

    @Override // android.database.Cursor
    public double getDouble(int i) {
        a();
        return this.k.s(this.a, i);
    }

    @Override // android.database.Cursor
    public float getFloat(int i) {
        a();
        return this.k.y(this.a, i);
    }

    @Override // android.database.Cursor
    public int getInt(int i) {
        a();
        return this.k.A(this.a, i);
    }

    @Override // android.database.Cursor
    public long getLong(int i) {
        a();
        return this.k.B(this.a, i);
    }

    @Override // android.database.Cursor
    public short getShort(int i) {
        a();
        return this.k.O(this.a, i);
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public String getString(int i) {
        a();
        return this.k.T(this.a, i);
    }

    @Override // android.database.Cursor
    public int getType(int i) {
        return this.k.V(this.a, i);
    }

    protected void i() {
        CursorWindow cursorWindow = this.k;
        if (cursorWindow != null) {
            cursorWindow.close();
            this.k = null;
        }
    }

    @Override // android.database.Cursor
    public boolean isNull(int i) {
        return this.k.V(this.a, i) == 0;
    }

    public CursorWindow k() {
        return this.k;
    }

    public void l(CursorWindow cursorWindow) {
        if (cursorWindow != this.k) {
            i();
            this.k = cursorWindow;
        }
    }
}
