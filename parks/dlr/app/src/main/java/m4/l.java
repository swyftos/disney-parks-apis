package m4;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.text.TextUtils;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class l extends k {
    private static Typeface k(String str) {
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }

    @Override // m4.k
    protected Font i(u4.g.b bVar) {
        Typeface typefaceK;
        Font fontJ;
        String strB = bVar.b();
        if (strB == null || (typefaceK = k(strB)) == null || (fontJ = j.j(typefaceK)) == null) {
            return null;
        }
        if (TextUtils.isEmpty(bVar.e())) {
            return fontJ;
        }
        try {
            return new Font.Builder(fontJ).setFontVariationSettings(bVar.e()).build();
        } catch (IOException unused) {
            return null;
        }
    }
}
