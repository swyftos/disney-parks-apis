package s4;

import android.text.Spannable;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.webkit.WebView;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import t4.f;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f21817a = new String[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Comparator<a> f21818b = new Comparator() { // from class: s4.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return b.a((b.a) obj, (b.a) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        URLSpan f21819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f21820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f21822d;

        a() {
        }
    }

    public static /* synthetic */ int a(a aVar, a aVar2) {
        int i6 = aVar.f21821c;
        int i7 = aVar2.f21821c;
        if (i6 < i7) {
            return -1;
        }
        if (i6 > i7) {
            return 1;
        }
        return Integer.compare(aVar2.f21822d, aVar.f21822d);
    }

    public static boolean b(Spannable spannable, int i6) {
        Spannable spannable2;
        if (i()) {
            return Linkify.addLinks(spannable, i6);
        }
        if (i6 == 0) {
            return false;
        }
        URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class);
        for (int length = uRLSpanArr.length - 1; length >= 0; length--) {
            spannable.removeSpan(uRLSpanArr[length]);
        }
        if ((i6 & 4) != 0) {
            Linkify.addLinks(spannable, 4);
        }
        ArrayList<a> arrayList = new ArrayList();
        if ((i6 & 1) != 0) {
            spannable2 = spannable;
            e(arrayList, spannable2, f.f21979h, new String[]{"http://", "https://", "rtsp://"}, Linkify.sUrlMatchFilter, null);
        } else {
            spannable2 = spannable;
        }
        if ((i6 & 2) != 0) {
            e(arrayList, spannable2, f.f21980i, new String[]{"mailto:"}, null, null);
        }
        if ((i6 & 8) != 0) {
            f(arrayList, spannable2);
        }
        h(arrayList, spannable2);
        if (arrayList.size() == 0) {
            return false;
        }
        for (a aVar : arrayList) {
            if (aVar.f21819a == null) {
                c(aVar.f21820b, aVar.f21821c, aVar.f21822d, spannable2);
            }
        }
        return true;
    }

    private static void c(String str, int i6, int i7, Spannable spannable) {
        spannable.setSpan(new URLSpan(str), i6, i7, 33);
    }

    private static String d(String str) {
        return WebView.findAddress(str);
    }

    private static void e(ArrayList<a> arrayList, Spannable spannable, Pattern pattern, String[] strArr, Linkify.MatchFilter matchFilter, Linkify.TransformFilter transformFilter) {
        Matcher matcher = pattern.matcher(spannable);
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            String strGroup = matcher.group(0);
            if (matchFilter == null || matchFilter.acceptMatch(spannable, iStart, iEnd)) {
                if (strGroup != null) {
                    a aVar = new a();
                    aVar.f21820b = g(strGroup, strArr, matcher, transformFilter);
                    aVar.f21821c = iStart;
                    aVar.f21822d = iEnd;
                    arrayList.add(aVar);
                }
            }
        }
    }

    private static void f(ArrayList<a> arrayList, Spannable spannable) {
        int iIndexOf;
        String string = spannable.toString();
        int i6 = 0;
        while (true) {
            try {
                String strD = d(string);
                if (strD != null && (iIndexOf = string.indexOf(strD)) >= 0) {
                    a aVar = new a();
                    int length = strD.length() + iIndexOf;
                    aVar.f21821c = iIndexOf + i6;
                    i6 += length;
                    aVar.f21822d = i6;
                    string = string.substring(length);
                    try {
                        aVar.f21820b = "geo:0,0?q=" + URLEncoder.encode(strD, "UTF-8");
                        arrayList.add(aVar);
                    } catch (UnsupportedEncodingException unused) {
                    }
                }
                return;
            } catch (UnsupportedOperationException unused2) {
                return;
            }
        }
    }

    private static String g(String str, String[] strArr, Matcher matcher, Linkify.TransformFilter transformFilter) {
        boolean z6;
        if (transformFilter != null) {
            str = transformFilter.transformUrl(matcher, str);
        }
        String str2 = str;
        int length = strArr.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                z6 = false;
                break;
            }
            String str3 = strArr[i6];
            if (str2.regionMatches(true, 0, str3, 0, str3.length())) {
                z6 = true;
                if (!str2.regionMatches(false, 0, str3, 0, str3.length())) {
                    str2 = str3 + str2.substring(str3.length());
                    break;
                }
                break;
            }
            i6++;
        }
        if (z6 || strArr.length <= 0) {
            return str2;
        }
        return strArr[0] + str2;
    }

    private static void h(ArrayList<a> arrayList, Spannable spannable) {
        int i6;
        int i7 = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
            a aVar = new a();
            aVar.f21819a = uRLSpan;
            aVar.f21821c = spannable.getSpanStart(uRLSpan);
            aVar.f21822d = spannable.getSpanEnd(uRLSpan);
            arrayList.add(aVar);
        }
        Collections.sort(arrayList, f21818b);
        int size = arrayList.size();
        while (i7 < size - 1) {
            a aVar2 = arrayList.get(i7);
            int i8 = i7 + 1;
            a aVar3 = arrayList.get(i8);
            int i9 = aVar2.f21821c;
            int i10 = aVar3.f21821c;
            if (i9 <= i10 && (i6 = aVar2.f21822d) > i10) {
                int i11 = aVar3.f21822d;
                int i12 = (i11 > i6 && i6 - i9 <= i11 - i10) ? i6 - i9 < i11 - i10 ? i7 : -1 : i8;
                if (i12 != -1) {
                    Object obj = arrayList.get(i12).f21819a;
                    if (obj != null) {
                        spannable.removeSpan(obj);
                    }
                    arrayList.remove(i12);
                    size--;
                }
            }
            i7 = i8;
        }
    }

    private static boolean i() {
        return true;
    }
}
