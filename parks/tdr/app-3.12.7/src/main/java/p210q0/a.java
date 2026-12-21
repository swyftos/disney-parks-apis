package p210q0;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* JADX INFO: compiled from: CursorAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a extends BaseAdapter implements Filterable, q0.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f50260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f50261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Cursor f50262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Context f50263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f50264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected C0470a f50265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected DataSetObserver f50266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected p210q0.b f50267h;

    /* JADX INFO: renamed from: q0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CursorAdapter.java */
    private class C0470a extends ContentObserver {
        C0470a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            a.this.i();
        }
    }

    /* JADX INFO: compiled from: CursorAdapter.java */
    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f50260a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f50260a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z10) {
        f(context, cursor, z10 ? 1 : 2);
    }

    public void a(Cursor cursor) {
        Cursor cursorJ = j(cursor);
        if (cursorJ != null) {
            cursorJ.close();
        }
    }

    public abstract CharSequence b(Cursor cursor);

    @Override // q0.b.a
    public Cursor d() {
        return this.f50262c;
    }

    public abstract void e(View view, Context context, Cursor cursor);

    void f(Context context, Cursor cursor, int i10) {
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.f50261b = true;
        } else {
            this.f50261b = false;
        }
        boolean z10 = cursor != null;
        this.f50262c = cursor;
        this.f50260a = z10;
        this.f50263d = context;
        this.f50264e = z10 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i10 & 2) == 2) {
            this.f50265f = new C0470a();
            this.f50266g = new b();
        } else {
            this.f50265f = null;
            this.f50266g = null;
        }
        if (z10) {
            C0470a c0470a = this.f50265f;
            if (c0470a != null) {
                cursor.registerContentObserver(c0470a);
            }
            DataSetObserver dataSetObserver = this.f50266g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f50260a || (cursor = this.f50262c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f50260a) {
            return null;
        }
        this.f50262c.moveToPosition(i10);
        if (view == null) {
            view = g(this.f50263d, this.f50262c, viewGroup);
        }
        e(view, this.f50263d, this.f50262c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f50267h == null) {
            this.f50267h = new p210q0.b(this);
        }
        return this.f50267h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        Cursor cursor;
        if (!this.f50260a || (cursor = this.f50262c) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f50262c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        Cursor cursor;
        if (this.f50260a && (cursor = this.f50262c) != null && cursor.moveToPosition(i10)) {
            return this.f50262c.getLong(this.f50264e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f50260a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f50262c.moveToPosition(i10)) {
            if (view == null) {
                view = h(this.f50263d, this.f50262c, viewGroup);
            }
            e(view, this.f50263d, this.f50262c);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i10);
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void i() {
        Cursor cursor;
        if (!this.f50261b || (cursor = this.f50262c) == null || cursor.isClosed()) {
            return;
        }
        this.f50260a = this.f50262c.requery();
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.f50262c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0470a c0470a = this.f50265f;
            if (c0470a != null) {
                cursor2.unregisterContentObserver(c0470a);
            }
            DataSetObserver dataSetObserver = this.f50266g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f50262c = cursor;
        if (cursor == null) {
            this.f50264e = -1;
            this.f50260a = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        C0470a c0470a2 = this.f50265f;
        if (c0470a2 != null) {
            cursor.registerContentObserver(c0470a2);
        }
        DataSetObserver dataSetObserver2 = this.f50266g;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f50264e = cursor.getColumnIndexOrThrow("_id");
        this.f50260a = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
