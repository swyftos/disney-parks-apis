package net.zetetic.database;

import android.database.CursorIndexOutOfBoundsException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class MatrixCursor extends AbstractCursor {
    private final String[] k;
    private Object[] l;
    private int m;
    private final int n;

    public class RowBuilder {
    }

    public MatrixCursor(String[] strArr, int i) {
        this.m = 0;
        this.k = strArr;
        int length = strArr.length;
        this.n = length;
        this.l = new Object[length * (i < 1 ? 1 : i)];
    }

    private Object get(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.n)) {
            throw new CursorIndexOutOfBoundsException("Requested column: " + i + ", # of columns: " + this.n);
        }
        int i3 = this.a;
        if (i3 < 0) {
            throw new CursorIndexOutOfBoundsException("Before first row.");
        }
        if (i3 < this.m) {
            return this.l[(i3 * i2) + i];
        }
        throw new CursorIndexOutOfBoundsException("After last row.");
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        return this.k;
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public int getCount() {
        return this.m;
    }

    @Override // android.database.Cursor
    public double getDouble(int i) {
        Object obj = get(i);
        if (obj == null) {
            return 0.0d;
        }
        return obj instanceof Number ? ((Number) obj).doubleValue() : Double.parseDouble(obj.toString());
    }

    @Override // android.database.Cursor
    public float getFloat(int i) {
        Object obj = get(i);
        if (obj == null) {
            return 0.0f;
        }
        return obj instanceof Number ? ((Number) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    @Override // android.database.Cursor
    public int getInt(int i) {
        Object obj = get(i);
        if (obj == null) {
            return 0;
        }
        return obj instanceof Number ? ((Number) obj).intValue() : Integer.parseInt(obj.toString());
    }

    @Override // android.database.Cursor
    public long getLong(int i) {
        Object obj = get(i);
        if (obj == null) {
            return 0L;
        }
        return obj instanceof Number ? ((Number) obj).longValue() : Long.parseLong(obj.toString());
    }

    @Override // android.database.Cursor
    public short getShort(int i) {
        Object obj = get(i);
        if (obj == null) {
            return (short) 0;
        }
        return obj instanceof Number ? ((Number) obj).shortValue() : Short.parseShort(obj.toString());
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public String getString(int i) {
        Object obj = get(i);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    @Override // android.database.Cursor
    public int getType(int i) {
        return DatabaseUtils.c(get(i));
    }

    @Override // android.database.Cursor
    public boolean isNull(int i) {
        return get(i) == null;
    }

    @Override // net.zetetic.database.AbstractCursor
    public boolean onMove(int i, int i2) {
        return true;
    }

    public MatrixCursor(String[] strArr) {
        this(strArr, 16);
    }
}
