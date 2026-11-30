package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
import androidx.appcompat.R;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class PopupMenu {
    private final View mAnchor;
    private final Context mContext;
    private View.OnTouchListener mDragListener;
    private final MenuBuilder mMenu;
    OnMenuItemClickListener mMenuItemClickListener;
    OnDismissListener mOnDismissListener;
    final MenuPopupHelper mPopup;

    public interface OnDismissListener {
        void onDismiss(PopupMenu r1);
    }

    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem r1);
    }

    public PopupMenu(Context r2, View r3) {
        this(r2, r3, 0);
    }

    public PopupMenu(Context r7, View r8, int r9) {
        this(r7, r8, r9, R.attr.popupMenuStyle, 0);
    }

    public PopupMenu(Context r8, View r9, int r10, int r11, int r12) {
        this.mContext = r8;
        this.mAnchor = r9;
        MenuBuilder r2 = new MenuBuilder(r8);
        this.mMenu = r2;
        r2.setCallback(new AnonymousClass1(this));
        MenuPopupHelper r0 = new MenuPopupHelper(r8, r2, r9, false, r11, r12);
        this.mPopup = r0;
        r0.setGravity(r10);
        r0.setOnDismissListener(new AnonymousClass2(this));
    }

    public void setGravity(int r1) {
        this.mPopup.setGravity(r1);
    }

    public int getGravity() {
        return this.mPopup.getGravity();
    }

    public View.OnTouchListener getDragToOpenListener() {
        if (this.mDragListener != null) goto L6;
        final View r1 = this.mAnchor;
        this.mDragListener = new AnonymousClass3(this, r1);
    L6:
        return this.mDragListener;
    }

    public Menu getMenu() {
        return this.mMenu;
    }

    public MenuInflater getMenuInflater() {
        return new SupportMenuInflater(this.mContext);
    }

    public void inflate(int r2) {
        getMenuInflater().inflate(r2, this.mMenu);
    }

    public void show() {
        this.mPopup.show();
    }

    public void dismiss() {
        this.mPopup.dismiss();
    }

    public void setOnMenuItemClickListener(OnMenuItemClickListener r1) {
        this.mMenuItemClickListener = r1;
    }

    public void setOnDismissListener(OnDismissListener r1) {
        this.mOnDismissListener = r1;
    }

    public void setForceShowIcon(boolean r1) {
        this.mPopup.setForceShowIcon(r1);
    }

    ListView getMenuListView() {
        if (this.mPopup.isShowing() == true) goto L7;
        return null;
    L7:
        return this.mPopup.getListView();
    }
}
