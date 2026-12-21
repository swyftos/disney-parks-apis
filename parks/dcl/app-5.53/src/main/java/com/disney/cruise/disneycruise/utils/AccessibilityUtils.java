package com.disney.cruise.disneycruise.utils;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.disney.cruise.disneycruise.cache.VoyageData;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AccessibilityUtils {
    public static void setViewContentDescription(Context context, View view, int fieldDescription, int emptyDescription, int descriptionWithValue, String value) {
        setViewContentDescription(context, view, context.getString(fieldDescription), emptyDescription, descriptionWithValue, value);
    }

    public static void setViewContentDescription(Context context, View view, String fieldDescription, int emptyDescription, int descriptionWithValue, String value) {
        if (TextUtils.isEmpty(value)) {
            view.setContentDescription(context.getString(emptyDescription, fieldDescription));
        } else {
            view.setContentDescription(context.getString(descriptionWithValue, fieldDescription, value));
        }
    }

    public static String splitIntoCharacters(String word) {
        if (word == null) {
            return null;
        }
        return TextUtils.join(",", word.split(""));
    }

    public static void setDialogTitleContentDescription(Dialog dialog, String contentDescription) {
        if (!dialog.isShowing()) {
            throw new RuntimeException("Dialog must be showing to change title's content description");
        }
        View viewFindViewById = dialog.getWindow().findViewById(R.id.alertTitle);
        if (viewFindViewById != null) {
            viewFindViewById.setContentDescription(viewFindViewById.getContext().getString(R.string.accessibility_alert_title_description, contentDescription));
        }
    }

    public static String getVoyageDayDescription(String originalDate) {
        Date localDate = DateUtils.parseLocalDate(originalDate);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(VoyageData.getInstance().getEmbarkationDate());
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(localDate);
        calendar2.set(1, calendar.get(1));
        return DateUtils.formatDisplayDateLong(calendar2.getTime());
    }
}
