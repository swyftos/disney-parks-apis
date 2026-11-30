package co.ujet.android.common.util;

import android.util.Patterns;
import android.webkit.URLUtil;
import co.ujet.android.app.chat.LinkableElement;
import java.util.ArrayList;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public class MessageUtil {
    public static ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Patterns.EMAIL_ADDRESS.matcher(str);
        while (matcher.find()) {
            LinkableElement.Builder builder = new LinkableElement.Builder();
            builder.a.a = 2;
            String text = str.substring(matcher.start(), matcher.end());
            Intrinsics.checkNotNullParameter(text, "text");
            LinkableElement linkableElement = builder.a;
            linkableElement.b = text;
            arrayList.add(linkableElement);
        }
        ArrayList arrayList2 = new ArrayList();
        Matcher matcher2 = Patterns.WEB_URL.matcher(str);
        while (matcher2.find()) {
            String text2 = str.substring(matcher2.start(), matcher2.end());
            if (URLUtil.isValidUrl(text2)) {
                LinkableElement.Builder builder2 = new LinkableElement.Builder();
                builder2.a.a = 1;
                Intrinsics.checkNotNullParameter(text2, "text");
                LinkableElement linkableElement2 = builder2.a;
                linkableElement2.b = text2;
                arrayList2.add(linkableElement2);
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }
}
