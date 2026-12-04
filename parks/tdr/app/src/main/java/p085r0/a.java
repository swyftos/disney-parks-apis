package p085r0;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a extends BaseAdapter implements Filterable, r0.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f19663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f19664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Cursor f19665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Context f19666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f19667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected C0204a f19668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected DataSetObserver f19669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected p085r0.b f19670h;

    /* JADX INFO: renamed from: r0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CursorAdapter.java */
    private class C0204a extends ContentObserver {
        C0204a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z4) {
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
            aVar.f19663a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f19663a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z4) {
        f(context, cursor, z4 ? 1 : 2);
    }

    public void a(Cursor cursor) {
        Cursor cursorJ = j(cursor);
        if (cursorJ != null) {
            cursorJ.close();
        }
    }

    public abstract CharSequence b(Cursor cursor);

    @Override // r0.b.a
    public Cursor d() {
        return this.f19665c;
    }

    public abstract void e(View view, Context context, Cursor cursor);

    void f(Context context, Cursor cursor, int i5) {
        if ((i5 & 1) == 1) {
            i5 |= 2;
            this.f19664b = true;
        } else {
            this.f19664b = false;
        }
        boolean z4 = cursor != null;
        this.f19665c = cursor;
        this.f19663a = z4;
        this.f19666d = context;
        this.f19667e = z4 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i5 & 2) == 2) {
            this.f19668f = new C0204a();
            this.f19669g = new b();
        } else {
            this.f19668f = null;
            this.f19669g = null;
        }
        if (z4) {
            C0204a c0204a = this.f19668f;
            if (c0204a != null) {
                cursor.registerContentObserver(c0204a);
            }
            DataSetObserver dataSetObserver = this.f19669g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f19663a || (cursor = this.f19665c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i5, View view, ViewGroup viewGroup) {
        if (!this.f19663a) {
            return null;
        }
        this.f19665c.moveToPosition(i5);
        if (view == null) {
            view = g(this.f19666d, this.f19665c, viewGroup);
        }
        e(view, this.f19666d, this.f19665c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f19670h == null) {
            this.f19670h = new p085r0.b(this);
        }
        return this.f19670h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i5) {
        Cursor cursor;
        if (!this.f19663a || (cursor = this.f19665c) == null) {
            return null;
        }
        cursor.moveToPosition(i5);
        return this.f19665c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i5) {
        Cursor cursor;
        if (this.f19663a && (cursor = this.f19665c) != null && cursor.moveToPosition(i5)) {
            return this.f19665c.getLong(this.f19667e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i5, View view, ViewGroup viewGroup) {
        if (!this.f19663a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f19665c.moveToPosition(i5)) {
            if (view == null) {
                view = h(this.f19666d, this.f19665c, viewGroup);
            }
            e(view, this.f19666d, this.f19665c);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i5);
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void i() {
        Cursor cursor;
        if (!this.f19664b || (cursor = this.f19665c) == null || cursor.isClosed()) {
            return;
        }
        this.f19663a = this.f19665c.requery();
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.f19665c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0204a c0204a = this.f19668f;
            if (c0204a != null) {
                cursor2.unregisterContentObserver(c0204a);
            }
            DataSetObserver dataSetObserver = this.f19669g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f19665c = cursor;
        if (cursor == null) {
            this.f19667e = -1;
            this.f19663a = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        C0204a c0204a2 = this.f19668f;
        if (c0204a2 != null) {
            cursor.registerContentObserver(c0204a2);
        }
        DataSetObserver dataSetObserver2 = this.f19669g;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f19667e = cursor.getColumnIndexOrThrow("_id");
        this.f19663a = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
