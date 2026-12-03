package N1;

import K0.r;
import K0.y;
import N0.C0574a;
import N0.G;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.media3.ui.R$string;
import java.util.Locale;

/* JADX INFO: compiled from: DefaultTrackNameProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f3147a;

    public d(Resources resources) {
        this.f3147a = (Resources) C0574a.e(resources);
    }

    private String b(r rVar) {
        int i5 = rVar.f1884B;
        if (i5 == -1 || i5 < 1) {
            return "";
        }
        if (i5 == 1) {
            return this.f3147a.getString(R$string.exo_track_mono);
        }
        if (i5 == 2) {
            return this.f3147a.getString(R$string.exo_track_stereo);
        }
        if (i5 == 6 || i5 == 7) {
            return this.f3147a.getString(R$string.exo_track_surround_5_point_1);
        }
        return i5 != 8 ? this.f3147a.getString(R$string.exo_track_surround) : this.f3147a.getString(R$string.exo_track_surround_7_point_1);
    }

    private String c(r rVar) {
        int i5 = rVar.f1903i;
        return i5 == -1 ? "" : this.f3147a.getString(R$string.exo_track_bitrate, Float.valueOf(i5 / 1000000.0f));
    }

    private String d(r rVar) {
        return TextUtils.isEmpty(rVar.f1896b) ? "" : rVar.f1896b;
    }

    private String e(r rVar) {
        String strJ = j(f(rVar), h(rVar));
        return TextUtils.isEmpty(strJ) ? d(rVar) : strJ;
    }

    private String f(r rVar) {
        String str = rVar.f1898d;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = G.f3052a >= 21 ? Locale.forLanguageTag(str) : new Locale(str);
        Locale localeS = G.S();
        String displayName = localeForLanguageTag.getDisplayName(localeS);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            return displayName.substring(0, iOffsetByCodePoints).toUpperCase(localeS) + displayName.substring(iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    private String g(r rVar) {
        int i5 = rVar.f1914t;
        int i6 = rVar.f1915u;
        return (i5 == -1 || i6 == -1) ? "" : this.f3147a.getString(R$string.exo_track_resolution, Integer.valueOf(i5), Integer.valueOf(i6));
    }

    private String h(r rVar) {
        String string = (rVar.f1900f & 2) != 0 ? this.f3147a.getString(R$string.exo_track_role_alternate) : "";
        if ((rVar.f1900f & 4) != 0) {
            string = j(string, this.f3147a.getString(R$string.exo_track_role_supplementary));
        }
        if ((rVar.f1900f & 8) != 0) {
            string = j(string, this.f3147a.getString(R$string.exo_track_role_commentary));
        }
        return (rVar.f1900f & 1088) != 0 ? j(string, this.f3147a.getString(R$string.exo_track_role_closed_captions)) : string;
    }

    private static int i(r rVar) {
        int i5 = y.i(rVar.f1908n);
        if (i5 != -1) {
            return i5;
        }
        if (y.k(rVar.f1904j) != null) {
            return 2;
        }
        if (y.b(rVar.f1904j) != null) {
            return 1;
        }
        if (rVar.f1914t == -1 && rVar.f1915u == -1) {
            return (rVar.f1884B == -1 && rVar.f1885C == -1) ? -1 : 1;
        }
        return 2;
    }

    private String j(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.f3147a.getString(R$string.exo_item_list, string, str);
            }
        }
        return string;
    }

    @Override // N1.q
    public String a(r rVar) {
        String strJ;
        int i5 = i(rVar);
        if (i5 == 2) {
            strJ = j(h(rVar), g(rVar), c(rVar));
        } else {
            strJ = i5 == 1 ? j(e(rVar), b(rVar), c(rVar)) : e(rVar);
        }
        if (strJ.length() != 0) {
            return strJ;
        }
        String str = rVar.f1898d;
        return (str == null || str.trim().isEmpty()) ? this.f3147a.getString(R$string.exo_track_unknown) : this.f3147a.getString(R$string.exo_track_unknown_name, str);
    }
}
