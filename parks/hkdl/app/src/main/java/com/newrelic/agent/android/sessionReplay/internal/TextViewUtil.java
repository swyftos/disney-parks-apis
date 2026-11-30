package com.newrelic.agent.android.sessionReplay.internal;

import android.text.Spannable;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public class TextViewUtil {
    private static final String TAG = "TextViewUtil";
    private static final AgentLog log = AgentLogManager.getAgentLog();

    public static String colorToRgbHex(int i) {
        return String.format("%06x", Integer.valueOf(i & 16777215));
    }

    public static Integer getFirstForegroundColorFromSpannable(Spannable spannable) {
        if (spannable == null) {
            return null;
        }
        try {
            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannable.getSpans(0, spannable.length(), ForegroundColorSpan.class);
            if (foregroundColorSpanArr != null && foregroundColorSpanArr.length > 0) {
                int foregroundColor = foregroundColorSpanArr[0].getForegroundColor();
                log.debug("TextViewUtil: Found " + foregroundColorSpanArr.length + " ForegroundColorSpan(s), using first color: " + String.format("#%08X", Integer.valueOf(foregroundColor)));
                return Integer.valueOf(foregroundColor);
            }
        } catch (Exception e) {
            log.error("TextViewUtil: Error extracting ForegroundColorSpan: " + e.getMessage());
        }
        return null;
    }

    public static int getTextColor(TextView textView) {
        Spannable reactNativeSpannable;
        Integer firstForegroundColorFromSpannable;
        if (textView == null) {
            return -16777216;
        }
        return (!isReactNativeTextView(textView) || (reactNativeSpannable = ReflectionUtils.getReactNativeSpannable(textView)) == null || (firstForegroundColorFromSpannable = getFirstForegroundColorFromSpannable(reactNativeSpannable)) == null) ? textView.getCurrentTextColor() : firstForegroundColorFromSpannable.intValue();
    }

    public static boolean isReactNativeTextView(TextView textView) {
        if (textView == null) {
            return false;
        }
        return textView.getClass().getName().equals("com.facebook.react.views.text.ReactTextView");
    }
}
