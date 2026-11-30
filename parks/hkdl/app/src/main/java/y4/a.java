package y4;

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

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class a extends BaseAdapter implements Filterable, y4.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f23960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f23961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Cursor f23962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Context f23963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f23964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected C0312a f23965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected DataSetObserver f23966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected y4.b f23967h;

    /* JADX INFO: renamed from: y4.a$a, reason: collision with other inner class name */
    private class C0312a extends ContentObserver {
        C0312a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z6) {
            a.this.h();
        }
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f23960a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f23960a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z6) {
        e(context, cursor, z6 ? 1 : 2);
    }

    public void a(Cursor cursor) {
        Cursor cursorI = i(cursor);
        if (cursorI != null) {
            cursorI.close();
        }
    }

    @Override // y4.b.a
    public Cursor b() {
        return this.f23962c;
    }

    public abstract CharSequence convertToString(Cursor cursor);

    public abstract void d(View view, Context context, Cursor cursor);

    void e(Context context, Cursor cursor, int i6) {
        if ((i6 & 1) == 1) {
            i6 |= 2;
            this.f23961b = true;
        } else {
            this.f23961b = false;
        }
        boolean z6 = cursor != null;
        this.f23962c = cursor;
        this.f23960a = z6;
        this.f23963d = context;
        this.f23964e = z6 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i6 & 2) == 2) {
            this.f23965f = new C0312a();
            this.f23966g = new b();
        } else {
            this.f23965f = null;
            this.f23966g = null;
        }
        if (z6) {
            C0312a c0312a = this.f23965f;
            if (c0312a != null) {
                cursor.registerContentObserver(c0312a);
            }
            DataSetObserver dataSetObserver = this.f23966g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View f(Context context, Cursor cursor, ViewGroup viewGroup);

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f23960a || (cursor = this.f23962c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i6, View view, ViewGroup viewGroup) {
        if (!this.f23960a) {
            return null;
        }
        this.f23962c.moveToPosition(i6);
        if (view == null) {
            view = f(this.f23963d, this.f23962c, viewGroup);
        }
        d(view, this.f23963d, this.f23962c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f23967h == null) {
            this.f23967h = new y4.b(this);
        }
        return this.f23967h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i6) {
        Cursor cursor;
        if (!this.f23960a || (cursor = this.f23962c) == null) {
            return null;
        }
        cursor.moveToPosition(i6);
        return this.f23962c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        Cursor cursor;
        if (this.f23960a && (cursor = this.f23962c) != null && cursor.moveToPosition(i6)) {
            return this.f23962c.getLong(this.f23964e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        if (!this.f23960a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f23962c.moveToPosition(i6)) {
            if (view == null) {
                view = g(this.f23963d, this.f23962c, viewGroup);
            }
            d(view, this.f23963d, this.f23962c);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i6);
    }

    protected void h() {
        Cursor cursor;
        if (!this.f23961b || (cursor = this.f23962c) == null || cursor.isClosed()) {
            return;
        }
        this.f23960a = this.f23962c.requery();
    }

    public Cursor i(Cursor cursor) {
        Cursor cursor2 = this.f23962c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0312a c0312a = this.f23965f;
            if (c0312a != null) {
                cursor2.unregisterContentObserver(c0312a);
            }
            DataSetObserver dataSetObserver = this.f23966g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f23962c = cursor;
        if (cursor == null) {
            this.f23964e = -1;
            this.f23960a = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        C0312a c0312a2 = this.f23965f;
        if (c0312a2 != null) {
            cursor.registerContentObserver(c0312a2);
        }
        DataSetObserver dataSetObserver2 = this.f23966g;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f23964e = cursor.getColumnIndexOrThrow("_id");
        this.f23960a = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
