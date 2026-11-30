package androidx.compose.foundation.text.contextmenu;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope_androidKt;
import androidx.compose.foundation.text.contextmenu.data.ProcessTextKey;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.ui.text.TextRange;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: ProcessText.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"addProcessedTextContextMenuItems", "", "Landroidx/compose/foundation/text/contextmenu/builder/TextContextMenuBuilderScope;", "context", "Landroid/content/Context;", "editable", "", "text", "", "selection", "Landroidx/compose/ui/text/TextRange;", "addProcessedTextContextMenuItems-UAq72N0", "(Landroidx/compose/foundation/text/contextmenu/builder/TextContextMenuBuilderScope;Landroid/content/Context;ZLjava/lang/CharSequence;J)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ProcessText_androidKt {
    /* JADX INFO: renamed from: $r8$lambda$-28ZNRgCRtPWMpTRUfhavPtzQ3E, reason: not valid java name */
    public static /* synthetic */ Unit m1661$r8$lambda$28ZNRgCRtPWMpTRUfhavPtzQ3E(Context r0, ResolveInfo r1, boolean r2, CharSequence r3, long r4, TextContextMenuSession r6) {
        return addProcessedTextContextMenuItems_UAq72N0$lambda$1$lambda$0(r0, r1, r2, r3, r4, r6);
    }

    /* JADX INFO: renamed from: addProcessedTextContextMenuItems-UAq72N0, reason: not valid java name */
    public static final void m1662addProcessedTextContextMenuItemsUAq72N0(TextContextMenuBuilderScope r18, Context r19, final boolean r20, final CharSequence r21, final long r22) {
        if (ComposeFoundationFlags.isSmartSelectionEnabled == true) goto L5;
        return;
    L5:
        if (TextRange.getCollapsed-impl(r22) == false) goto L7;
        return;
    L7:
        if (r21.length() != 0) goto L9;
        return;
    L9:
        PackageManager r0 = r19.getPackageManager();
        final Context r3 = r19;
        List<ResolveInfo> r1 = ProcessTextApi23Impl.INSTANCE.queryProcessTextActivities(r3);
        if (r1.isEmpty() == true) goto L20;
        r18.separator();
        int r9 = r1.size();
        int r10 = 0;
    L13:
        if (r10 >= r9) goto L15;
        final ResolveInfo r4 = r1.get(r10);
        TextContextMenuBuilderScope_androidKt.item$default(r18, new ProcessTextKey(r10), r4.loadLabel(r0).toString(), 0, new ProcessText_androidKt$$ExternalSyntheticLambda0(r3, r4, r20, r21, r22), 4, null);
        r10 = r10 + 1;
        r3 = r19;
        goto L13
    L15:
        r18.separator();
        return;
    }

    private static final Unit addProcessedTextContextMenuItems_UAq72N0$lambda$1$lambda$0(Context r1, ResolveInfo r2, boolean r3, CharSequence r4, long r5, TextContextMenuSession r7) {
        ProcessTextApi23Impl.INSTANCE.getOnClickProcessTextItem().invoke(r1, r2, Boolean.valueOf(r3), r4, TextRange.box-impl(r5));
        r7.close();
        return Unit.INSTANCE;
    }
}
