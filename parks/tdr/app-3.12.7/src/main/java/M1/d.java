package M1;

import J0.r;
import J0.y;
import M0.C1466a;
import M0.G;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.media3.ui.R$string;
import java.util.Locale;

/* JADX INFO: compiled from: DefaultTrackNameProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f7494a;

    public d(Resources resources) {
        this.f7494a = (Resources) C1466a.e(resources);
    }

    private String b(r rVar) {
        int i10 = rVar.f3439B;
        if (i10 == -1 || i10 < 1) {
            return "";
        }
        if (i10 == 1) {
            return this.f7494a.getString(R$string.exo_track_mono);
        }
        if (i10 == 2) {
            return this.f7494a.getString(R$string.exo_track_stereo);
        }
        if (i10 == 6 || i10 == 7) {
            return this.f7494a.getString(R$string.exo_track_surround_5_point_1);
        }
        return i10 != 8 ? this.f7494a.getString(R$string.exo_track_surround) : this.f7494a.getString(R$string.exo_track_surround_7_point_1);
    }

    private String c(r rVar) {
        int i10 = rVar.f3458i;
        return i10 == -1 ? "" : this.f7494a.getString(R$string.exo_track_bitrate, Float.valueOf(i10 / 1000000.0f));
    }

    private String d(r rVar) {
        return TextUtils.isEmpty(rVar.f3451b) ? "" : rVar.f3451b;
    }

    private String e(r rVar) {
        String strJ = j(f(rVar), h(rVar));
        return TextUtils.isEmpty(strJ) ? d(rVar) : strJ;
    }

    private String f(r rVar) {
        String str = rVar.f3453d;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = G.f7399a >= 21 ? Locale.forLanguageTag(str) : new Locale(str);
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
        int i10 = rVar.f3469t;
        int i11 = rVar.f3470u;
        return (i10 == -1 || i11 == -1) ? "" : this.f7494a.getString(R$string.exo_track_resolution, Integer.valueOf(i10), Integer.valueOf(i11));
    }

    private String h(r rVar) {
        String string = (rVar.f3455f & 2) != 0 ? this.f7494a.getString(R$string.exo_track_role_alternate) : "";
        if ((rVar.f3455f & 4) != 0) {
            string = j(string, this.f7494a.getString(R$string.exo_track_role_supplementary));
        }
        if ((rVar.f3455f & 8) != 0) {
            string = j(string, this.f7494a.getString(R$string.exo_track_role_commentary));
        }
        return (rVar.f3455f & 1088) != 0 ? j(string, this.f7494a.getString(R$string.exo_track_role_closed_captions)) : string;
    }

    private static int i(r rVar) {
        int i10 = y.i(rVar.f3463n);
        if (i10 != -1) {
            return i10;
        }
        if (y.k(rVar.f3459j) != null) {
            return 2;
        }
        if (y.b(rVar.f3459j) != null) {
            return 1;
        }
        if (rVar.f3469t == -1 && rVar.f3470u == -1) {
            return (rVar.f3439B == -1 && rVar.f3440C == -1) ? -1 : 1;
        }
        return 2;
    }

    private String j(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.f7494a.getString(R$string.exo_item_list, string, str);
            }
        }
        return string;
    }

    @Override // M1.q
    public String a(r rVar) {
        String strJ;
        int i10 = i(rVar);
        if (i10 == 2) {
            strJ = j(h(rVar), g(rVar), c(rVar));
        } else {
            strJ = i10 == 1 ? j(e(rVar), b(rVar), c(rVar)) : e(rVar);
        }
        if (strJ.length() != 0) {
            return strJ;
        }
        String str = rVar.f3453d;
        return (str == null || str.trim().isEmpty()) ? this.f7494a.getString(R$string.exo_track_unknown) : this.f7494a.getString(R$string.exo_track_unknown_name, str);
    }
}
