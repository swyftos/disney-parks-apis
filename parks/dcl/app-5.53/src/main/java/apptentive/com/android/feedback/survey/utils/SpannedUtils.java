package apptentive.com.android.feedback.survey.utils;

import android.text.Spanned;
import android.text.SpannedString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpannedUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\t\u001a\u00020\u0004J!\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0000\u001a\u0004\b\u0003\u0010\u0001¨\u0006\f"}, d2 = {"Lapptentive/com/android/feedback/survey/utils/SpannedUtils;", "", "()V", "convertToSpanned", "Landroid/text/Spanned;", "source", "", "convertToString", "spanned", "emptySpanned", "isSpannedNotNullOrEmpty", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SpannedUtils {
    public static final SpannedUtils INSTANCE = new SpannedUtils();

    private SpannedUtils() {
    }

    public final Spanned emptySpanned() {
        SpannedString spannedStringValueOf = SpannedString.valueOf("");
        Intrinsics.checkNotNullExpressionValue(spannedStringValueOf, "valueOf(this)");
        return spannedStringValueOf;
    }

    public final boolean isSpannedNotNullOrEmpty(Spanned spanned) {
        return true ^ (spanned == null || spanned.length() == 0);
    }

    public final String convertToString(Spanned spanned) {
        return String.valueOf(spanned);
    }

    public final Spanned convertToSpanned(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        SpannedString spannedStringValueOf = SpannedString.valueOf(source);
        Intrinsics.checkNotNullExpressionValue(spannedStringValueOf, "valueOf(this)");
        return spannedStringValueOf;
    }
}
