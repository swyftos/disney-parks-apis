package com.go.disney.disneycruise.chat.utils;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.chat.R$dimen;
import disney.com.stickies.lib.EmoMain;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatUtils {
    private static final CharSequence ELLIPSIZE = "…";

    private ChatUtils() {
    }

    public static String getEllipsizeText(List<String> contactList, TextPaint textPaint, float textWidth) throws StringIndexOutOfBoundsException {
        String ellipsizeString = getEllipsizeString(TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, contactList), textPaint, textWidth);
        String[] strArrSplit = ellipsizeString.split(AnalyticsConstants.ANALYTICS_DELIMITER);
        if (contactList.size() <= 1 || TextUtils.isEmpty(ellipsizeString)) {
            return ellipsizeString;
        }
        if (strArrSplit.length == 1) {
            String strConcat = String.valueOf(ELLIPSIZE).concat("+").concat(String.valueOf(contactList.size() - 1));
            String str = strArrSplit[0];
            return str.substring(0, (str.length() - strConcat.length()) - 1).concat(strConcat);
        }
        String str2 = strArrSplit[strArrSplit.length - 1];
        CharSequence charSequence = ELLIPSIZE;
        if (!str2.contains(charSequence)) {
            return TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, strArrSplit);
        }
        String strConcat2 = String.valueOf(charSequence).concat("+").concat(String.valueOf(contactList.size() - (strArrSplit.length - 1)));
        if (strConcat2.length() < strArrSplit[strArrSplit.length - 1].length()) {
            strArrSplit[strArrSplit.length - 1] = strConcat2;
        } else if (strArrSplit.length > 2) {
            strArrSplit = (String[]) Arrays.copyOf(strArrSplit, strArrSplit.length - 1);
            strArrSplit[strArrSplit.length - 1] = String.valueOf(charSequence).concat("+").concat(String.valueOf(contactList.size() - (strArrSplit.length - 1)));
        } else {
            return ellipsizeString.substring(0, (strArrSplit[0].length() - strConcat2.length()) - 1).concat(strConcat2);
        }
        return TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, strArrSplit);
    }

    private static String getEllipsizeString(String originalString, TextPaint textPaint, float textWidth) {
        return TextUtils.ellipsize(originalString, textPaint, textWidth, TextUtils.TruncateAt.END).toString();
    }

    public static CharSequence parseEmojis(Context context, CharSequence text) {
        if (!EmoMain.isInitialized() || !EmoMain.hasEmosInCharSequence(text)) {
            return text;
        }
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(R$dimen.emoji_scale_factor, typedValue, true);
        return EmoMain.emoCodeToCharSequence(text, typedValue.getFloat());
    }

    public static String joinList(List<String> list) {
        return TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, list);
    }

    public static String getWorkgroup(String chatId) {
        String[] strArrSplit = chatId.split("[0-9]");
        if (strArrSplit.length > 0) {
            return strArrSplit[0];
        }
        return "";
    }

    public static String getDeskName(String workgroupId) {
        String[] strArrSplit = workgroupId.split("@");
        if (strArrSplit.length > 0) {
            return strArrSplit[0];
        }
        return "";
    }
}
