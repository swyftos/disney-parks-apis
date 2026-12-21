package io.cucumber.datatable.dependency.difflib;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class StringUtills {
    public static <T> String join(Iterable<T> iterable, String str) {
        Iterator<T> it = iterable.iterator();
        if (!it.hasNext()) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer(String.valueOf(it.next()));
        while (it.hasNext()) {
            stringBuffer.append(str);
            stringBuffer.append(String.valueOf(it.next()));
        }
        return stringBuffer.toString();
    }

    public static String expandTabs(String str) {
        return str.replace("\t", "    ");
    }

    public static String htmlEntites(String str) {
        return str.replace("<", "&lt;").replace(">", "&gt;");
    }

    public static String normalize(String str) {
        return expandTabs(htmlEntites(str));
    }

    public static List<String> normalize(List<String> list) {
        LinkedList linkedList = new LinkedList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(normalize(it.next()));
        }
        return linkedList;
    }

    public static List<String> wrapText(List<String> list, int i) {
        LinkedList linkedList = new LinkedList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(wrapText(it.next(), i));
        }
        return linkedList;
    }

    public static String wrapText(String str, int i) {
        int length = str.length();
        int i2 = i;
        int i3 = 0;
        while (length > i2) {
            StringBuilder sb = new StringBuilder();
            int i4 = (4 * i3) + i2;
            sb.append((Object) str.subSequence(0, i4));
            sb.append("<br>");
            sb.append(str.substring(i4));
            str = sb.toString();
            i2 += i;
            i3++;
        }
        return str;
    }
}
