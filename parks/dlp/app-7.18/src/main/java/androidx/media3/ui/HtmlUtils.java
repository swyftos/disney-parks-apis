package androidx.media3.ui;

import android.graphics.Color;
import androidx.media3.common.util.Util;
import com.amazonaws.services.s3.model.InstructionFileId;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
abstract class HtmlUtils {
    public static String toCssRgba(int i) {
        return Util.formatInvariant("rgba(%d,%d,%d,%.3f)", new Object[]{Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Double.valueOf(((double) Color.alpha(i)) / 255.0d)});
    }

    public static String cssAllClassDescendantsSelector(String str) {
        return InstructionFileId.DOT + str + ",." + str + " *";
    }
}
