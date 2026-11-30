package t8;

import android.content.res.Resources;
import android.text.TextUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import h6.q0;
import java.util.Locale;

/* JADX INFO: loaded from: classes13.dex */
public class d implements x {
    private final Resources a;

    public d(Resources resources) {
        this.a = (Resources) com.google.common.base.s.s(resources);
    }

    private String b(androidx.media3.common.a aVar) {
        int i = aVar.G;
        if (i == -1 || i < 1) {
            return ResidentOffersDataFactory.EMPTY_STRING;
        }
        if (i == 1) {
            return this.a.getString(u.exo_track_mono);
        }
        if (i == 2) {
            return this.a.getString(u.exo_track_stereo);
        }
        if (i == 6 || i == 7) {
            return this.a.getString(u.exo_track_surround_5_point_1);
        }
        return i != 8 ? this.a.getString(u.exo_track_surround) : this.a.getString(u.exo_track_surround_7_point_1);
    }

    private String c(androidx.media3.common.a aVar) {
        int i = aVar.j;
        return i == -1 ? ResidentOffersDataFactory.EMPTY_STRING : this.a.getString(u.exo_track_bitrate, Float.valueOf(i / 1000000.0f));
    }

    private String d(androidx.media3.common.a aVar) {
        return TextUtils.isEmpty(aVar.b) ? ResidentOffersDataFactory.EMPTY_STRING : aVar.b;
    }

    private String e(androidx.media3.common.a aVar) {
        String strJ = j(f(aVar), h(aVar));
        return TextUtils.isEmpty(strJ) ? d(aVar) : strJ;
    }

    private String f(androidx.media3.common.a aVar) {
        String str = aVar.d;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return ResidentOffersDataFactory.EMPTY_STRING;
        }
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        Locale localeZ = q0.Z();
        String displayName = localeForLanguageTag.getDisplayName(localeZ);
        if (TextUtils.isEmpty(displayName)) {
            return ResidentOffersDataFactory.EMPTY_STRING;
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            return displayName.substring(0, iOffsetByCodePoints).toUpperCase(localeZ) + displayName.substring(iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    private String g(androidx.media3.common.a aVar) {
        int i = aVar.v;
        int i2 = aVar.w;
        return (i == -1 || i2 == -1) ? ResidentOffersDataFactory.EMPTY_STRING : this.a.getString(u.exo_track_resolution, Integer.valueOf(i), Integer.valueOf(i2));
    }

    private String h(androidx.media3.common.a aVar) {
        String string = (aVar.f & 2) != 0 ? this.a.getString(u.exo_track_role_alternate) : ResidentOffersDataFactory.EMPTY_STRING;
        if ((aVar.f & 4) != 0) {
            string = j(string, this.a.getString(u.exo_track_role_supplementary));
        }
        if ((aVar.f & 8) != 0) {
            string = j(string, this.a.getString(u.exo_track_role_commentary));
        }
        return (aVar.f & 1088) != 0 ? j(string, this.a.getString(u.exo_track_role_closed_captions)) : string;
    }

    private static int i(androidx.media3.common.a aVar) {
        int iK = e6.v.k(aVar.o);
        if (iK != -1) {
            return iK;
        }
        if (e6.v.n(aVar.k) != null) {
            return 2;
        }
        if (e6.v.c(aVar.k) != null) {
            return 1;
        }
        if (aVar.v == -1 && aVar.w == -1) {
            return (aVar.G == -1 && aVar.H == -1) ? -1 : 1;
        }
        return 2;
    }

    private String j(String... strArr) {
        String string = ResidentOffersDataFactory.EMPTY_STRING;
        for (String str : strArr) {
            if (!str.isEmpty()) {
                string = TextUtils.isEmpty(string) ? str : this.a.getString(u.exo_item_list, string, str);
            }
        }
        return string;
    }

    @Override // t8.x
    public String a(androidx.media3.common.a aVar) {
        String strJ;
        int i = i(aVar);
        if (i == 2) {
            strJ = j(h(aVar), g(aVar), c(aVar));
        } else {
            strJ = i == 1 ? j(e(aVar), b(aVar), c(aVar)) : e(aVar);
        }
        if (!strJ.isEmpty()) {
            return strJ;
        }
        String str = aVar.d;
        return (str == null || str.trim().isEmpty()) ? this.a.getString(u.exo_track_unknown) : this.a.getString(u.exo_track_unknown_name, str);
    }
}
