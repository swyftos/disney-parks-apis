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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ujet_basicRelease"}, k = 2, mv = {1, 8, 0})
@JvmName(name = "EmailUtil")
public final class EmailUtil {
    public static final String a(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.ujet_email_message_template, Configuration.Companion.a().getI(), "<br/>", "Android ", Build.VERSION.RELEASE, Build.MANUFACTURER);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…EASE, Build.MANUFACTURER)");
        return "<br/><br/><br/>" + string;
    }

    public static final String b(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (SmartActionManager.g() + "<br/> <br/> ------- <br/>") + context.getString(SmartActionManager.h() ? R.string.ujet_psa_email_message_verified : R.string.ujet_psa_email_message_unverified);
    }

    public static final Spanned a(String messageBody) {
        Intrinsics.checkNotNullParameter(messageBody, "messageBody");
        Spanned spannedFromHtml = HtmlCompat.fromHtml(messageBody, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(messageBody, Ht…at.FROM_HTML_MODE_LEGACY)");
        return spannedFromHtml;
    }

    public static final void a(Activity context, String to, String subject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Uri uriBuild = new Uri.Builder().scheme("mailto").encodedOpaquePart(to + "?subject=" + Uri.encode(subject)).build();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{to});
        intent.putExtra("android.intent.extra.TEXT", a(a(context)));
        intent.putExtra("android.intent.extra.HTML_TEXT", a(context));
        if (subject.length() > 0) {
            intent.putExtra("android.intent.extra.SUBJECT", subject);
        }
        intent.setSelector(new Intent("android.intent.action.SENDTO", uriBuild));
        context.startActivity(Intent.createChooser(intent, context.getString(R.string.ujet_email_send_to)));
    }
}
