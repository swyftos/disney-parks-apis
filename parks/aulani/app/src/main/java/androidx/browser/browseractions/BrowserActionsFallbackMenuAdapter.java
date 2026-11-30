package androidx.browser.browseractions;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.browser.R;
import androidx.core.content.res.ResourcesCompat;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Deprecated
class BrowserActionsFallbackMenuAdapter extends BaseAdapter {
    private final Context mContext;
    private final List<BrowserActionItem> mMenuItems;

    static class ViewHolderItem {
        final ImageView mIcon;
        final TextView mText;

        ViewHolderItem(ImageView r1, TextView r2) {
            this.mIcon = r1;
            this.mText = r2;
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int r1) {
        return r1;
    }

    BrowserActionsFallbackMenuAdapter(List<BrowserActionItem> r1, Context r2) {
        this.mMenuItems = r1;
        this.mContext = r2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mMenuItems.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int r1) {
        return this.mMenuItems.get(r1);
    }

    @Override // android.widget.Adapter
    public View getView(int r4, View r5, ViewGroup r6) {
        BrowserActionItem r7 = this.mMenuItems.get(r4);
        if (r5 != null) goto L10;
        r5 = LayoutInflater.from(this.mContext).inflate(R.layout.browser_actions_context_menu_row, null);
        ImageView r0 = (ImageView) r5.findViewById(R.id.browser_actions_menu_item_icon);
        TextView r1 = (TextView) r5.findViewById(R.id.browser_actions_menu_item_text);
        if (r0 == null) goto L9;
        if (r1 == null) goto L9;
        final ViewHolderItem r2 = new ViewHolderItem(r0, r1);
        r5.setTag(r2);
    L11:
        final String r3 = r7.getTitle();
        r2.mText.setText(r3);
        if (r7.getIconId() == 0) goto L16;
        Drawable r8 = ResourcesCompat.getDrawable(this.mContext.getResources(), r7.getIconId(), null);
        r2.mIcon.setImageDrawable(r8);
        return r5;
    L16:
        if (r7.getIconUri() == null) goto L19;
        final ListenableFuture<Bitmap> r9 = BrowserServiceFileProvider.loadBitmap(this.mContext.getContentResolver(), r7.getIconUri());
        r9.addListener(new AnonymousClass1(this, r3, r2, r9), new AnonymousClass2(this));
        return r5;
    L19:
        r2.mIcon.setImageBitmap(null);
        r2.mIcon.setVisibility(4);
        return r5;
    L9:
        throw new IllegalStateException("Browser Actions fallback UI does not contain necessary Views.");
    L10:
        r2 = (ViewHolderItem) r5.getTag();
        goto L11
    }
}
