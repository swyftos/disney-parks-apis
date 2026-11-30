package c5;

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

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, c5.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f10439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f10440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Cursor f10441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Context f10442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f10443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected C0137a f10444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected DataSetObserver f10445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected c5.b f10446h;

    /* JADX INFO: renamed from: c5.a$a, reason: collision with other inner class name */
    private class C0137a extends ContentObserver {
        C0137a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z5) {
            a.this.h();
        }
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f10439a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f10439a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z5) {
        e(context, cursor, z5 ? 1 : 2);
    }

    public void a(Cursor cursor) {
        Cursor cursorI = i(cursor);
        if (cursorI != null) {
            cursorI.close();
        }
    }

    @Override // c5.b.a
    public Cursor b() {
        return this.f10441c;
    }

    public abstract CharSequence convertToString(Cursor cursor);

    public abstract void d(View view, Context context, Cursor cursor);

    void e(Context context, Cursor cursor, int i6) {
        if ((i6 & 1) == 1) {
            i6 |= 2;
            this.f10440b = true;
        } else {
            this.f10440b = false;
        }
        boolean z5 = cursor != null;
        this.f10441c = cursor;
        this.f10439a = z5;
        this.f10442d = context;
        this.f10443e = z5 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i6 & 2) == 2) {
            this.f10444f = new C0137a();
            this.f10445g = new b();
        } else {
            this.f10444f = null;
            this.f10445g = null;
        }
        if (z5) {
            C0137a c0137a = this.f10444f;
            if (c0137a != null) {
                cursor.registerContentObserver(c0137a);
            }
            DataSetObserver dataSetObserver = this.f10445g;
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
        if (!this.f10439a || (cursor = this.f10441c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i6, View view, ViewGroup viewGroup) {
        if (!this.f10439a) {
            return null;
        }
        this.f10441c.moveToPosition(i6);
        if (view == null) {
            view = f(this.f10442d, this.f10441c, viewGroup);
        }
        d(view, this.f10442d, this.f10441c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f10446h == null) {
            this.f10446h = new c5.b(this);
        }
        return this.f10446h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i6) {
        Cursor cursor;
        if (!this.f10439a || (cursor = this.f10441c) == null) {
            return null;
        }
        cursor.moveToPosition(i6);
        return this.f10441c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i6) {
        Cursor cursor;
        if (this.f10439a && (cursor = this.f10441c) != null && cursor.moveToPosition(i6)) {
            return this.f10441c.getLong(this.f10443e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        if (!this.f10439a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f10441c.moveToPosition(i6)) {
            if (view == null) {
                view = g(this.f10442d, this.f10441c, viewGroup);
            }
            d(view, this.f10442d, this.f10441c);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i6);
    }

    protected void h() {
        Cursor cursor;
        if (!this.f10440b || (cursor = this.f10441c) == null || cursor.isClosed()) {
            return;
        }
        this.f10439a = this.f10441c.requery();
    }

    public Cursor i(Cursor cursor) {
        Cursor cursor2 = this.f10441c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0137a c0137a = this.f10444f;
            if (c0137a != null) {
                cursor2.unregisterContentObserver(c0137a);
            }
            DataSetObserver dataSetObserver = this.f10445g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f10441c = cursor;
        if (cursor == null) {
            this.f10443e = -1;
            this.f10439a = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        C0137a c0137a2 = this.f10444f;
        if (c0137a2 != null) {
            cursor.registerContentObserver(c0137a2);
        }
        DataSetObserver dataSetObserver2 = this.f10445g;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f10443e = cursor.getColumnIndexOrThrow("_id");
        this.f10439a = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
