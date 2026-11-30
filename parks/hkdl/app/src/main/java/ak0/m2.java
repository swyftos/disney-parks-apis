package ak0;

import android.net.Uri;
import androidx.compose.runtime.Composer;
import com.twobigears.audio360.AudioEngine;
import k1.d3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "entryId", "title", "Landroid/net/Uri;", "uri", "", "b", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class m2 {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void b(String str, String str2, Uri uri, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final String str3;
        final String str4;
        final Uri uri2;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(str2, "title");
        Composer composerD = composer.D(-1426024187);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(uri) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1426024187, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemMessageWebViewEntry (SystemMessageWebViewEntry.kt:14)");
            }
            int i3 = i2 << 3;
            str3 = str;
            str4 = str2;
            uri2 = uri;
            a2.f(false, str3, str4, uri2, null, composerD, (i3 & 112) | 6 | (i3 & 896) | (i3 & 7168), 16);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            str3 = str;
            str4 = str2;
            uri2 = uri;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.l2
                public final Object invoke(Object obj, Object obj2) {
                    return m2.c(str3, str4, uri2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit c(String str, String str2, Uri uri, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        b(str, str2, uri, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
