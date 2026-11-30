package org.antlr.v4.runtime.misc;

import java.awt.Window;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.Typography;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class Utils {
    public static <T> String join(Iterator<T> it, String str) {
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public static <T> String join(T[] tArr, String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tArr.length; i++) {
            sb.append(tArr[i]);
            if (i < tArr.length - 1) {
                sb.append(str);
            }
        }
        return sb.toString();
    }

    public static int numNonnull(Object[] objArr) {
        if (objArr == null) {
            return 0;
        }
        int i = 0;
        for (Object obj : objArr) {
            if (obj != null) {
                i++;
            }
        }
        return i;
    }

    public static <T> void removeAllElements(Collection<T> collection, T t) {
        if (collection == null) {
            return;
        }
        while (collection.contains(t)) {
            collection.remove(t);
        }
    }

    public static String escapeWhitespace(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (c == ' ' && z) {
                sb.append(Typography.middleDot);
            } else if (c == '\t') {
                sb.append("\\t");
            } else if (c == '\n') {
                sb.append("\\n");
            } else if (c == '\r') {
                sb.append("\\r");
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static void writeFile(String str, String str2) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(str));
        try {
            bufferedWriter.write(str2);
        } finally {
            bufferedWriter.close();
        }
    }

    public static void waitForClose(final Window window) throws InterruptedException {
        final Object obj = new Object();
        Thread thread = new Thread() { // from class: org.antlr.v4.runtime.misc.Utils.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                synchronized (obj) {
                    while (window.isVisible()) {
                        try {
                            obj.wait(500L);
                        } catch (InterruptedException unused) {
                        }
                    }
                }
            }
        };
        thread.start();
        window.addWindowListener(new WindowAdapter() { // from class: org.antlr.v4.runtime.misc.Utils.2
            public void windowClosing(WindowEvent windowEvent) {
                synchronized (obj) {
                    window.setVisible(false);
                    obj.notify();
                }
            }
        });
        thread.join();
    }

    public static Map<String, Integer> toMap(String[] strArr) {
        HashMap map = new HashMap();
        for (int i = 0; i < strArr.length; i++) {
            map.put(strArr[i], Integer.valueOf(i));
        }
        return map;
    }

    public static char[] toCharArray(IntegerList integerList) {
        if (integerList == null) {
            return null;
        }
        char[] cArr = new char[integerList.size()];
        for (int i = 0; i < integerList.size(); i++) {
            cArr[i] = (char) integerList.get(i);
        }
        return cArr;
    }
}
