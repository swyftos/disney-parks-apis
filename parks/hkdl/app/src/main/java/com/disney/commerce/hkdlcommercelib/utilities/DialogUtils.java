package com.disney.commerce.hkdlcommercelib.utilities;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/utilities/DialogUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DialogUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJB\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/utilities/DialogUtils$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "showSimpleDialog", C4Constants.LogDomain.DEFAULT, "context", "Landroid/content/Context;", "title", C4Constants.LogDomain.DEFAULT, "message", "buttonText", "callback", "Landroid/content/DialogInterface$OnClickListener;", "showTwoOptionDialog", "positiveBtnText", "positiveBtnCallback", "negativeButtonText", "negativeBtnCallback", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void showSimpleDialog$default(Companion companion, Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, int i, Object obj) {
            if ((i & 2) != 0) {
                str = C4Constants.LogDomain.DEFAULT;
            }
            if ((i & 4) != 0) {
                str2 = C4Constants.LogDomain.DEFAULT;
            }
            companion.showSimpleDialog(context, str, str2, str3, onClickListener);
        }

        public static /* synthetic */ void showTwoOptionDialog$default(Companion companion, Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2, int i, Object obj) {
            if ((i & 2) != 0) {
                str = C4Constants.LogDomain.DEFAULT;
            }
            if ((i & 4) != 0) {
                str2 = C4Constants.LogDomain.DEFAULT;
            }
            companion.showTwoOptionDialog(context, str, str2, str3, onClickListener, str4, onClickListener2);
        }

        public final void showSimpleDialog(Context context, String title, String message, String buttonText, DialogInterface.OnClickListener callback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(callback, "callback");
            AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.TWDCAlertDialogTheme);
            if (title.length() > 0) {
                builder.setTitle(title);
            }
            if (message.length() > 0) {
                builder.setMessage(message);
            }
            builder.setPositiveButton(buttonText, callback);
            builder.show();
        }

        public final void showTwoOptionDialog(Context context, String title, String message, String positiveBtnText, DialogInterface.OnClickListener positiveBtnCallback, String negativeButtonText, DialogInterface.OnClickListener negativeBtnCallback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(positiveBtnText, "positiveBtnText");
            Intrinsics.checkNotNullParameter(positiveBtnCallback, "positiveBtnCallback");
            Intrinsics.checkNotNullParameter(negativeButtonText, "negativeButtonText");
            Intrinsics.checkNotNullParameter(negativeBtnCallback, "negativeBtnCallback");
            AlertDialog.Builder builder = new AlertDialog.Builder(context, R.style.TWDCAlertDialogTheme);
            if (title.length() > 0) {
                builder.setTitle(title);
            }
            if (message.length() > 0) {
                builder.setMessage(message);
            }
            builder.setPositiveButton(positiveBtnText, positiveBtnCallback);
            builder.setNegativeButton(negativeButtonText, negativeBtnCallback);
            builder.show();
        }

        private Companion() {
        }
    }
}
