package androidx.browser.browseractions;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;
import androidx.browser.R;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Deprecated
class BrowserActionsFallbackMenuUi implements AdapterView.OnItemClickListener {
    private static final String TAG = "BrowserActionskMenuUi";
    private BrowserActionsFallbackMenuDialog mBrowserActionsDialog;
    final Context mContext;
    private final List<BrowserActionItem> mMenuItems;
    BrowserActionsFallMenuUiListener mMenuUiListener;
    final Uri mUri;

    interface BrowserActionsFallMenuUiListener {
        void onMenuShown(View r1);
    }

    BrowserActionsFallbackMenuUi(Context r1, Uri r2, List<BrowserActionItem> r3) {
        this.mContext = r1;
        this.mUri = r2;
        this.mMenuItems = buildFallbackMenuItemList(r3);
    }

    void setMenuUiListener(BrowserActionsFallMenuUiListener r1) {
        this.mMenuUiListener = r1;
    }

    private List<BrowserActionItem> buildFallbackMenuItemList(List<BrowserActionItem> r5) {
        ArrayList r0 = new ArrayList();
        r0.add(new BrowserActionItem(this.mContext.getString(R.string.fallback_menu_item_open_in_browser), buildOpenInBrowserAction()));
        r0.add(new BrowserActionItem(this.mContext.getString(R.string.fallback_menu_item_copy_link), buildCopyAction()));
        r0.add(new BrowserActionItem(this.mContext.getString(R.string.fallback_menu_item_share_link), buildShareAction()));
        r0.addAll(r5);
        return r0;
    }

    private PendingIntent buildOpenInBrowserAction() {
        Intent r0 = new Intent("android.intent.action.VIEW", this.mUri);
        return PendingIntent.getActivity(this.mContext, 0, r0, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
    }

    private PendingIntent buildShareAction() {
        Intent r0 = new Intent("android.intent.action.SEND");
        r0.putExtra("android.intent.extra.TEXT", this.mUri.toString());
        r0.setType("text/plain");
        return PendingIntent.getActivity(this.mContext, 0, r0, AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
    }

    private Runnable buildCopyAction() {
        return new AnonymousClass1(this);
    }

    public void displayMenu() {
        final View r0 = LayoutInflater.from(this.mContext).inflate(R.layout.browser_actions_context_menu_page, null);
        BrowserActionsFallbackMenuDialog r1 = new BrowserActionsFallbackMenuDialog(this.mContext, initMenuView(r0));
        this.mBrowserActionsDialog = r1;
        r1.setContentView(r0);
        if (this.mMenuUiListener == null) goto L5;
        this.mBrowserActionsDialog.setOnShowListener(new AnonymousClass2(this, r0));
    L5:
        this.mBrowserActionsDialog.show();
    }

    private BrowserActionsFallbackMenuView initMenuView(View r5) {
        BrowserActionsFallbackMenuView r0 = (BrowserActionsFallbackMenuView) r5.findViewById(R.id.browser_actions_menu_view);
        final TextView r1 = (TextView) r5.findViewById(R.id.browser_actions_header_text);
        r1.setText(this.mUri.toString());
        r1.setOnClickListener(new AnonymousClass3(this, r1));
        ListView r6 = (ListView) r5.findViewById(R.id.browser_actions_menu_items);
        r6.setAdapter(new BrowserActionsFallbackMenuAdapter(this.mMenuItems, this.mContext));
        r6.setOnItemClickListener(this);
        return r0;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> r1, View r2, int r3, long r4) {
        BrowserActionItem r5 = this.mMenuItems.get(r3);
        if (r5.getAction() == null) goto L9;
        r5.getAction().send();     // Catch: PendingIntent.CanceledException -> L6
    L11:
        BrowserActionsFallbackMenuDialog r0 = this.mBrowserActionsDialog;
        if (r0 != null) goto L15;
        Log.e(TAG, "Cannot dismiss dialog, it has already been dismissed.");
        return;
    L15:
        r0.dismiss();
        return;
    L6:
        e = move-exception;
        Log.e(TAG, "Failed to send custom item action", e);
        goto L11
    L9:
        if (r5.getRunnableAction() == null) goto L11;
        r5.getRunnableAction().run();
        goto L11
    }
}
