package dl0;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import n1.b3;
import n1.w3;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "entryId", MessageBundle.TITLE_ENTRY, "Landroid/net/Uri;", "uri", "", "b", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class m2 {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void b(@NotNull String str, @NotNull String str2, @Nullable Uri uri, @Nullable n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final String str3;
        final String str4;
        final Uri uri2;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(str2, MessageBundle.TITLE_ENTRY);
        n1.m mVarA = mVar.A(-1426024187);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(uri) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1426024187, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.SystemMessageWebViewEntry (SystemMessageWebViewEntry.kt:14)");
            }
            int i3 = i2 << 3;
            str3 = str;
            str4 = str2;
            uri2 = uri;
            a2.f(false, str3, str4, uri2, null, mVarA, (i3 & 112) | 6 | (i3 & 896) | (i3 & 7168), 16);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            str3 = str;
            str4 = str2;
            uri2 = uri;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: dl0.l2
                public final Object invoke(Object obj, Object obj2) {
                    return m2.c(str3, str4, uri2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit c(String str, String str2, Uri uri, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        b(str, str2, uri, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
