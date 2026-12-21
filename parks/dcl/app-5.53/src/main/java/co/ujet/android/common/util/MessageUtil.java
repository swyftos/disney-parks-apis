package co.ujet.android.common.util;

import android.util.Patterns;
import android.webkit.URLUtil;
import co.ujet.android.app.chat.LinkableElement;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.ArrayList;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class MessageUtil {
    public static ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Patterns.EMAIL_ADDRESS.matcher(str);
        while (matcher.find()) {
            LinkableElement.Builder builder = new LinkableElement.Builder();
            builder.a.a = 2;
            String strSubstring = str.substring(matcher.start(), matcher.end());
            Intrinsics.checkNotNullParameter(strSubstring, MessagingConstants.ContentCard.UIKeys.TEXT);
            LinkableElement linkableElement = builder.a;
            linkableElement.b = strSubstring;
            arrayList.add(linkableElement);
        }
        ArrayList arrayList2 = new ArrayList();
        Matcher matcher2 = Patterns.WEB_URL.matcher(str);
        while (matcher2.find()) {
            String strSubstring2 = str.substring(matcher2.start(), matcher2.end());
            if (URLUtil.isValidUrl(strSubstring2)) {
                LinkableElement.Builder builder2 = new LinkableElement.Builder();
                builder2.a.a = 1;
                Intrinsics.checkNotNullParameter(strSubstring2, MessagingConstants.ContentCard.UIKeys.TEXT);
                LinkableElement linkableElement2 = builder2.a;
                linkableElement2.b = strSubstring2;
                arrayList2.add(linkableElement2);
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }
}
