package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.transition.Transition;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: compiled from: MenuPopupWindow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class M extends K implements L {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private L f6728G;

    /* JADX INFO: compiled from: MenuPopupWindow.java */
    static class a {
        static void a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        static void b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    /* JADX INFO: compiled from: MenuPopupWindow.java */
    static class b {
        static void a(PopupWindow popupWindow, boolean z4) {
            popupWindow.setTouchModal(z4);
        }
    }

    /* JADX INFO: compiled from: MenuPopupWindow.java */
    public static class c extends H {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final int f6729n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final int f6730o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private L f6731p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private MenuItem f6732q;

        /* JADX INFO: compiled from: MenuPopupWindow.java */
        static class a {
            static int a(Configuration configuration) {
                return configuration.getLayoutDirection();
            }
        }

        public c(Context context, boolean z4) {
            super(context, z4);
            if (1 == a.a(context.getResources().getConfiguration())) {
                this.f6729n = 21;
                this.f6730o = 22;
            } else {
                this.f6729n = 22;
                this.f6730o = 21;
            }
        }

        @Override // androidx.appcompat.widget.H
        public /* bridge */ /* synthetic */ int d(int i5, int i6, int i7, int i8, int i9) {
            return super.d(i5, i6, i7, i8, i9);
        }

        @Override // androidx.appcompat.widget.H
        public /* bridge */ /* synthetic */ boolean e(MotionEvent motionEvent, int i5) {
            return super.e(motionEvent, i5);
        }

        @Override // androidx.appcompat.widget.H, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.H, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.H, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.H, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.H, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            androidx.appcompat.view.menu.f fVar;
            int headersCount;
            int iPointToPosition;
            int i5;
            if (this.f6731p != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    fVar = (androidx.appcompat.view.menu.f) headerViewListAdapter.getWrappedAdapter();
                } else {
                    fVar = (androidx.appcompat.view.menu.f) adapter;
                    headersCount = 0;
                }
                androidx.appcompat.view.menu.i item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i5 = iPointToPosition - headersCount) < 0 || i5 >= fVar.getCount()) ? null : fVar.getItem(i5);
                MenuItem menuItem = this.f6732q;
                if (menuItem != item) {
                    androidx.appcompat.view.menu.g gVarB = fVar.b();
                    if (menuItem != null) {
                        this.f6731p.o(gVarB, menuItem);
                    }
                    this.f6732q = item;
                    if (item != null) {
                        this.f6731p.e(gVarB, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i5, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i5 == this.f6729n) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i5 != this.f6730o) {
                return super.onKeyDown(i5, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (androidx.appcompat.view.menu.f) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (androidx.appcompat.view.menu.f) adapter).b().e(false);
            return true;
        }

        @Override // androidx.appcompat.widget.H, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(L l5) {
            this.f6731p = l5;
        }

        @Override // androidx.appcompat.widget.H, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    public M(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
    }

    public void R(Object obj) {
        a.a(this.f6679F, (Transition) obj);
    }

    public void S(Object obj) {
        a.b(this.f6679F, (Transition) obj);
    }

    public void T(L l5) {
        this.f6728G = l5;
    }

    public void U(boolean z4) {
        b.a(this.f6679F, z4);
    }

    @Override // androidx.appcompat.widget.L
    public void e(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        L l5 = this.f6728G;
        if (l5 != null) {
            l5.e(gVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.L
    public void o(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        L l5 = this.f6728G;
        if (l5 != null) {
            l5.o(gVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.K
    H s(Context context, boolean z4) {
        c cVar = new c(context, z4);
        cVar.setHoverListener(this);
        return cVar;
    }
}
