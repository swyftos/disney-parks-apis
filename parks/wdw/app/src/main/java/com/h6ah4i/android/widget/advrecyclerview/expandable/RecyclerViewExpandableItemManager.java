package com.h6ah4i.android.widget.advrecyclerview.expandable;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import lf0.d;
import qf0.e;

/* JADX INFO: loaded from: classes36.dex */
public class RecyclerViewExpandableItemManager {
    private SavedState a;
    private RecyclerView b;
    private com.h6ah4i.android.widget.advrecyclerview.expandable.c c;
    private int f;
    private int g;
    private int h;
    private long e = -1;
    private boolean i = false;
    private RecyclerView.u d = new a();

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        final long[] a;

        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        SavedState(Parcel parcel) {
            this.a = parcel.createLongArray();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLongArray(this.a);
        }
    }

    class a implements RecyclerView.u {
        a() {
        }

        public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            return RecyclerViewExpandableItemManager.this.q(recyclerView, motionEvent);
        }

        public void onRequestDisallowInterceptTouchEvent(boolean z) {
        }

        public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        }
    }

    public interface b {
        void a(int i, boolean z, Object obj);
    }

    public interface c {
        void a(int i, boolean z, Object obj);
    }

    public RecyclerViewExpandableItemManager(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.a = (SavedState) parcelable;
        }
    }

    public static int j(long j) {
        return com.h6ah4i.android.widget.advrecyclerview.expandable.a.d(j);
    }

    private void k(RecyclerView recyclerView, MotionEvent motionEvent) {
        RecyclerView.g0 g0VarA = qf0.c.a(recyclerView, motionEvent.getX(), motionEvent.getY());
        this.g = (int) (motionEvent.getX() + 0.5f);
        this.h = (int) (motionEvent.getY() + 0.5f);
        if (g0VarA instanceof pf0.c) {
            this.e = g0VarA.getItemId();
        } else {
            this.e = -1L;
        }
    }

    private boolean l(RecyclerView recyclerView, MotionEvent motionEvent) {
        RecyclerView.g0 g0VarA;
        long j = this.e;
        int i = this.g;
        int i2 = this.h;
        this.e = -1L;
        this.g = 0;
        this.h = 0;
        if (j == -1 || motionEvent.getActionMasked() != 1 || this.b.isComputingLayout()) {
            return false;
        }
        int x = (int) (motionEvent.getX() + 0.5f);
        int y = (int) (motionEvent.getY() + 0.5f);
        int i3 = y - i2;
        if (Math.abs(x - i) < this.f && Math.abs(i3) < this.f && (g0VarA = qf0.c.a(recyclerView, motionEvent.getX(), motionEvent.getY())) != null && g0VarA.getItemId() == j) {
            int iB = e.b(this.b.getAdapter(), this.c, qf0.c.b(g0VarA));
            if (iB == -1) {
                return false;
            }
            View view = g0VarA.itemView;
            return this.c.r0(g0VarA, iB, x - (view.getLeft() + ((int) (view.getTranslationX() + 0.5f))), y - (view.getTop() + ((int) (view.getTranslationY() + 0.5f))));
        }
        return false;
    }

    public static boolean o(int i) {
        return d.a(i);
    }

    public void a(RecyclerView recyclerView) {
        if (p()) {
            throw new IllegalStateException("Accessing released object");
        }
        if (this.b != null) {
            throw new IllegalStateException("RecyclerView instance has already been set");
        }
        this.b = recyclerView;
        recyclerView.addOnItemTouchListener(this.d);
        this.f = ViewConfiguration.get(this.b.getContext()).getScaledTouchSlop();
    }

    public boolean b(int i) {
        return c(i, null);
    }

    public boolean c(int i, Object obj) {
        com.h6ah4i.android.widget.advrecyclerview.expandable.c cVar = this.c;
        return cVar != null && cVar.j0(i, false, obj);
    }

    public RecyclerView.h d(RecyclerView.h hVar) {
        if (!hVar.hasStableIds()) {
            throw new IllegalArgumentException("The passed adapter does not support stable IDs");
        }
        if (this.c != null) {
            throw new IllegalStateException("already have a wrapped adapter");
        }
        SavedState savedState = this.a;
        long[] jArr = savedState != null ? savedState.a : null;
        this.a = null;
        com.h6ah4i.android.widget.advrecyclerview.expandable.c cVar = new com.h6ah4i.android.widget.advrecyclerview.expandable.c(this, hVar, jArr);
        this.c = cVar;
        cVar.v0(null);
        this.c.u0(null);
        return this.c;
    }

    public void e() {
        com.h6ah4i.android.widget.advrecyclerview.expandable.c cVar = this.c;
        if (cVar != null) {
            cVar.l0();
        }
    }

    public boolean f(int i) {
        return g(i, null);
    }

    public boolean g(int i, Object obj) {
        com.h6ah4i.android.widget.advrecyclerview.expandable.c cVar = this.c;
        return cVar != null && cVar.m0(i, false, obj);
    }

    public boolean h() {
        return this.i;
    }

    public long i(int i) {
        com.h6ah4i.android.widget.advrecyclerview.expandable.c cVar = this.c;
        if (cVar == null) {
            return -1L;
        }
        return cVar.o0(i);
    }

    public boolean m() {
        return this.c.p0();
    }

    public boolean n(int i) {
        com.h6ah4i.android.widget.advrecyclerview.expandable.c cVar = this.c;
        return cVar != null && cVar.q0(i);
    }

    public boolean p() {
        return this.d == null;
    }

    boolean q(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.c == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            k(recyclerView, motionEvent);
        } else if (actionMasked == 1 || actionMasked == 3) {
            l(recyclerView, motionEvent);
            return false;
        }
        return false;
    }

    public void r() {
        RecyclerView.u uVar;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null && (uVar = this.d) != null) {
            recyclerView.removeOnItemTouchListener(uVar);
        }
        this.d = null;
        this.b = null;
        this.a = null;
    }
}
