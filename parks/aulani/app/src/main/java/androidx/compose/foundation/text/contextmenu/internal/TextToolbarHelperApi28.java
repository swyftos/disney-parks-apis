package androidx.compose.foundation.text.contextmenu.internal;

import android.R;
import android.app.RemoteAction;
import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.textclassifier.TextClassification;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tJ.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J&\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/internal/TextToolbarHelperApi28;", "", "<init>", "()V", "addMenuItem", "", "menu", "Landroid/view/Menu;", "orderId", "", "context", "Landroid/content/Context;", "textClassification", "Landroid/view/textclassifier/TextClassification;", "index", "isPrimary", "", "remoteAction", "Landroid/app/RemoteAction;", "addLegacyMenuItem", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class TextToolbarHelperApi28 {
    public static final TextToolbarHelperApi28 INSTANCE = null;

    public static /* synthetic */ boolean $r8$lambda$M_rkU7uqGb03JU96eI2NxrfId3U(Context r0, TextClassification r1, MenuItem r2) {
        return addLegacyMenuItem$lambda$1(r0, r1, r2);
    }

    public static /* synthetic */ boolean $r8$lambda$OCruGXIU9Y1A_I_6aQoNH5DBTWw(RemoteAction r0, MenuItem r1) {
        return addMenuItem$lambda$0(r0, r1);
    }

    static {
        INSTANCE = new TextToolbarHelperApi28();
    }

    private TextToolbarHelperApi28() {
    }

    public final void addMenuItem(Menu r2, int r3, Context r4, TextClassification r5, int r6) {
        if (r6 >= 0) goto L5;
        addLegacyMenuItem(r2, r3, r4, r5);
        return;
    L5:
        if (r6 != 0) goto L7;
        boolean r0 = true;
    L8:
        RemoteAction r7 = r5.getActions().get(r6);
        addMenuItem(r2, r3, r4, r0, r7);
        return;
    L7:
        r0 = false;
        goto L8
    }

    public final void addMenuItem(Menu r4, int r5, Context r6, boolean r7, final RemoteAction r8) {
        int r3 = 0;
        if (r7 == false) goto L5;
        int r1 = 16908353;
    L6:
        MenuItem r9 = r4.add(R.id.textAssist, r1, r5, r8.getTitle());
        if (r7 == false) goto L9;
        r3 = 2;
    L9:
        r9.setShowAsAction(r3);
        if (r7 == false) goto L12;
    L13:
        r9.setIcon(r8.getIcon().loadDrawable(r6));
    L14:
        r9.setOnMenuItemClickListener(new TextToolbarHelperApi28$$ExternalSyntheticLambda1(r8));
        return;
    L12:
        if (r8.shouldShowIcon() == false) goto L14;
    L5:
        r1 = 0;
        goto L6
    }

    private static final boolean addMenuItem$lambda$0(RemoteAction r0, MenuItem r1) {
        TextClassificationHelperApi28.INSTANCE.sendPendingIntent(r0.getActionIntent());
        return true;
    }

    public final void addLegacyMenuItem(Menu r2, int r3, final Context r4, final TextClassification r5) {
        MenuItem r1 = r2.add(R.id.textAssist, R.id.textAssist, r3, r5.getLabel());
        r1.setShowAsAction(2);
        r1.setIcon(r5.getIcon());
        r1.setOnMenuItemClickListener(new TextToolbarHelperApi28$$ExternalSyntheticLambda0(r4, r5));
    }

    private static final boolean addLegacyMenuItem$lambda$1(Context r0, TextClassification r1, MenuItem r2) {
        TextClassificationHelperApi28.INSTANCE.sendLegacyIntent(r0, r1);
        return true;
    }
}
