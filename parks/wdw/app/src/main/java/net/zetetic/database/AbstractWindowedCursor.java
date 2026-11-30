package net.zetetic.database;

import android.database.CharArrayBuffer;
import android.database.StaleDataException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractWindowedCursor extends AbstractCursor {
    protected CursorWindow k;

    public CursorWindow E() {
        return this.k;
    }

    public void F(CursorWindow cursorWindow) {
        if (cursorWindow != this.k) {
            q();
            this.k = cursorWindow;
        }
    }

    @Override // net.zetetic.database.AbstractCursor
    protected void b() {
        super.b();
        if (this.k == null) {
            throw new StaleDataException("Attempting to access a closed CursorWindow.Most probable cause: cursor is deactivated prior to calling this method.");
        }
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
        this.k.F(this.a, i, charArrayBuffer);
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public byte[] getBlob(int i) {
        b();
        return this.k.K(this.a, i);
    }

    @Override // android.database.Cursor
    public double getDouble(int i) {
        b();
        return this.k.M(this.a, i);
    }

    @Override // android.database.Cursor
    public float getFloat(int i) {
        b();
        return this.k.Q(this.a, i);
    }

    @Override // android.database.Cursor
    public int getInt(int i) {
        b();
        return this.k.U(this.a, i);
    }

    @Override // android.database.Cursor
    public long getLong(int i) {
        b();
        return this.k.V(this.a, i);
    }

    @Override // android.database.Cursor
    public short getShort(int i) {
        b();
        return this.k.d0(this.a, i);
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public String getString(int i) {
        b();
        return this.k.j0(this.a, i);
    }

    @Override // android.database.Cursor
    public int getType(int i) {
        return this.k.m0(this.a, i);
    }

    @Override // android.database.Cursor
    public boolean isNull(int i) {
        return this.k.m0(this.a, i) == 0;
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
}
