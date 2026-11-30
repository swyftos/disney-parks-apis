package androidx.constraintlayout.motion.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@SuppressLint({"LogConditional"})
public class a {
    public static String a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "()";
    }

    public static String b() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
    }

    public static String c(Context context, int i6) {
        if (i6 == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i6);
        } catch (Exception unused) {
            return "?" + i6;
        }
    }

    public static String d(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public static String e(MotionLayout motionLayout, int i6) {
        return f(motionLayout, i6, -1);
    }

    public static String f(MotionLayout motionLayout, int i6, int i7) {
        int length;
        if (i6 == -1) {
            return "UNDEFINED";
        }
        String resourceEntryName = motionLayout.getContext().getResources().getResourceEntryName(i6);
        if (i7 == -1) {
            return resourceEntryName;
        }
        if (resourceEntryName.length() > i7) {
            resourceEntryName = resourceEntryName.replaceAll("([^_])[aeiou]+", "$1");
        }
        if (resourceEntryName.length() <= i7 || (length = resourceEntryName.replaceAll("[^_]", "").length()) <= 0) {
            return resourceEntryName;
        }
        return resourceEntryName.replaceAll(CharBuffer.allocate((resourceEntryName.length() - i7) / length).toString().replace((char) 0, '.') + "_", "_");
    }

    public static void g(String str, String str2, int i6) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        int iMin = Math.min(i6, stackTrace.length - 1);
        String str3 = " ";
        for (int i7 = 1; i7 <= iMin; i7++) {
            StackTraceElement stackTraceElement = stackTrace[i7];
            StringBuilder sb = new StringBuilder();
            sb.append(".(");
            sb.append(stackTrace[i7].getFileName());
            sb.append(":");
            sb.append(stackTrace[i7].getLineNumber());
            sb.append(") ");
            sb.append(stackTrace[i7].getMethodName());
            str3 = str3 + " ";
        }
    }
}
