package co.ujet.android.common.util;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.Spanned;
import androidx.core.text.HtmlCompat;
import co.ujet.android.R;
import co.ujet.android.internal.Configuration;
import co.ujet.android.smartaction.manager.SmartActionManager;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ujet_basicRelease"}, k = 2, mv = {1, 8, 0})
@JvmName(name = "EmailUtil")
public final class EmailUtil {
    public static final String a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "context");
        String string = activity.getString(R.string.ujet_email_message_template, Configuration.Companion.a().getI(), "<br/>", "Android ", Build.VERSION.RELEASE, Build.MANUFACTURER);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…EASE, Build.MANUFACTURER)");
        return "<br/><br/><br/>" + string;
    }

    public static final String b(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "context");
        return (SmartActionManager.g() + "<br/> <br/> ------- <br/>") + activity.getString(SmartActionManager.h() ? R.string.ujet_psa_email_message_verified : R.string.ujet_psa_email_message_unverified);
    }

    public static final Spanned a(String str) {
        Intrinsics.checkNotNullParameter(str, "messageBody");
        Spanned spannedFromHtml = HtmlCompat.fromHtml(str, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(messageBody, Ht…at.FROM_HTML_MODE_LEGACY)");
        return spannedFromHtml;
    }

    public static final void a(Activity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "context");
        Intrinsics.checkNotNullParameter(str, "to");
        Intrinsics.checkNotNullParameter(str2, "subject");
        Uri uriBuild = new Uri.Builder().scheme("mailto").encodedOpaquePart(str + "?subject=" + Uri.encode(str2)).build();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{str});
        intent.putExtra("android.intent.extra.TEXT", a(a(activity)));
        intent.putExtra("android.intent.extra.HTML_TEXT", a(activity));
        if (str2.length() > 0) {
            intent.putExtra("android.intent.extra.SUBJECT", str2);
        }
        intent.setSelector(new Intent("android.intent.action.SENDTO", uriBuild));
        activity.startActivity(Intent.createChooser(intent, activity.getString(R.string.ujet_email_send_to)));
    }
}
