package U7;

import O7.l;
import Ua.C0462d;
import Ua.p;
import Ua.s;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import java.util.List;
import java.util.Locale;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.q;
import p079za.w;

/* JADX INFO: compiled from: UriExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\u0005\u001a\u0019\u0010\t\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u0005\u001a\u0019\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u0005\u001a\u0019\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\u0005\u001a\u0019\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\u0005\u001a\u0019\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u0005\u001a\u0019\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0013\u001a\u0004\u0018\u00010\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0010\u001a\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0010\u001a\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0017\u0010\u0010\u001a\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0010\u001a%\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0019*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u001a\u0010\u001b\"\u0015\u0010\u001e\u001a\u00020\u000e*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0015\u0010 \u001a\u00020\u000e*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001d\"\u0015\u0010\"\u001a\u00020\u000e*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b!\u0010\u001d\"\u0015\u0010$\u001a\u00020\u000e*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b#\u0010\u001d\"\u0015\u0010'\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b%\u0010&\"\u0015\u0010)\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b(\u0010&\"\u0015\u0010+\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b*\u0010&\"\u0015\u0010-\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b,\u0010&\"\u0015\u0010/\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b.\u0010&\"\u0015\u00101\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b0\u0010&\"\u0015\u00103\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b2\u0010&\"\u0017\u00107\u001a\u0004\u0018\u000104*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"Landroid/net/Uri;", "Landroid/content/Context;", "context", "", "A", "(Landroid/net/Uri;Landroid/content/Context;)Z", "s", "u", "w", "x", "y", "n", "z", "o", "", "j", "(Landroid/net/Uri;Landroid/content/Context;)Ljava/lang/String;", "", "parameterRes", "f", "(Landroid/net/Uri;Landroid/content/Context;I)Ljava/lang/String;", "i", "e", "h", "d", "Lza/q;", "l", "(Landroid/net/Uri;Landroid/content/Context;)Lza/q;", "k", "(Landroid/net/Uri;)Ljava/lang/String;", "user", "g", "password", "a", "basicAuth", "b", "excludedAuthUrl", "t", "(Landroid/net/Uri;)Z", "isPdf", "B", "isVideoFile", "m", "isAPPLink", "r", "isCallStandbyPass", "p", "isCallDisneyPremierAccess", "q", "isCallMobileOrder", "v", "isShowFacilityDetail", "LO7/l;", "c", "(Landroid/net/Uri;)LO7/l;", "facilityCategory", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class l1 {
    /* JADX WARN: Code duplicated, block: B:11:0x0046  */
    public static final boolean A(Uri uri, Context context) {
        String path;
        String string;
        String path2;
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        if (!C1346t.a(uri.getScheme(), context.getString(R.string.scheme)) || !C1346t.a(uri.getHost(), context.getString(R.string.host_name)) || (path2 = uri.getPath()) == null) {
            if (C1346t.a(uri.getScheme(), context.getString(R.string.scheme2)) && C1346t.a(uri.getHost(), context.getString(R.string.host_name2)) && (path = uri.getPath()) != null) {
                string = context.getString(R.string.tps_path_prefix2);
                C1346t.e(string, "getString(...)");
                if (s.N(path, string, false, 2, null)) {
                }
            }
            return false;
        }
        String string2 = context.getString(R.string.tps_path_prefix);
        C1346t.e(string2, "getString(...)");
        if (!s.N(path2, string2, false, 2, null)) {
            if (C1346t.a(uri.getScheme(), context.getString(R.string.scheme2))) {
                string = context.getString(R.string.tps_path_prefix2);
                C1346t.e(string, "getString(...)");
                if (s.N(path, string, false, 2, null)) {
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean B(Uri uri) {
        C1346t.f(uri, "<this>");
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return false;
        }
        String lowerCase = lastPathSegment.toLowerCase(Locale.ROOT);
        C1346t.e(lowerCase, "toLowerCase(...)");
        if (lowerCase != null) {
            return new p(".*\\.(mp4|mov)$").i(lowerCase);
        }
        return false;
    }

    public static final String a(Uri uri) {
        C1346t.f(uri, "<this>");
        String userInfo = uri.getUserInfo();
        if (userInfo == null) {
            return "";
        }
        byte[] bytes = userInfo.getBytes(C0462d.UTF_8);
        C1346t.e(bytes, "getBytes(...)");
        return "Basic " + Base64.encodeToString(bytes, 2);
    }

    public static final String b(Uri uri) {
        C1346t.f(uri, "<this>");
        String userInfo = uri.getUserInfo();
        if (userInfo != null) {
            String string = uri.toString();
            C1346t.e(string, "toString(...)");
            String strH = s.H(string, userInfo + "@", "", false, 4, null);
            if (strH != null) {
                return strH;
            }
        }
        String string2 = uri.toString();
        C1346t.e(string2, "toString(...)");
        return string2;
    }

    public static final l c(Uri uri) {
        C1346t.f(uri, "<this>");
        for (l lVar : l.values()) {
            if (C1346t.a(lVar.b(), uri.getQueryParameter("facilityCategory"))) {
                return lVar;
            }
        }
        return null;
    }

    public static final String d(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        return uri.getQueryParameter(context.getString(R.string.deep_link_link_type_facilityCode));
    }

    public static final String e(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        return uri.getQueryParameter(context.getString(R.string.deep_link_param_link_type));
    }

    public static final String f(Uri uri, Context context, int i) {
        String query;
        List listI0;
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        String strE = e(uri, context);
        if (strE == null) {
            return null;
        }
        String string = context.getString(i);
        C1346t.e(string, "getString(...)");
        if ((s.T(strE, string, false, 2, null) ? uri : null) == null || (query = uri.getQuery()) == null || (listI0 = s.I0(query, new String[]{string}, false, 0, 6, null)) == null) {
            return null;
        }
        return (String) C1321q.z0(listI0);
    }

    public static final String g(Uri uri) {
        List listI0;
        String str;
        C1346t.f(uri, "<this>");
        String userInfo = uri.getUserInfo();
        if (userInfo == null) {
            return "";
        }
        String str2 = s.T(userInfo, ":", false, 2, null) ? userInfo : null;
        return (str2 == null || (listI0 = s.I0(str2, new String[]{":"}, false, 0, 6, null)) == null || (str = (String) listI0.get(1)) == null) ? "" : str;
    }

    public static final String h(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        return uri.getQueryParameter(context.getString(R.string.deep_link_link_type_ride_photo_number));
    }

    public static final String i(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        String string = context.getString(R.string.deep_link_link_type_shopping_share);
        C1346t.e(string, "getString(...)");
        String string2 = uri.toString();
        C1346t.e(string2, "toString(...)");
        String str = (String) C1321q.z0(s.I0(string2, new String[]{string}, false, 0, 6, null));
        if (str != null) {
            return URLDecoder.decode(str, C0462d.UTF_8.name());
        }
        return null;
    }

    public static final String j(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        String string = uri.toString();
        C1346t.e(string, "toString(...)");
        String string2 = new Uri.Builder().scheme(context.getString(R.string.scheme)).authority(context.getString(R.string.host_name)).path(context.getString(R.string.tps_path_prefix)).build().toString();
        C1346t.e(string2, "toString(...)");
        String string3 = new Uri.Builder().scheme(context.getString(R.string.scheme2)).authority(context.getString(R.string.host_name2)).path(context.getString(R.string.tps_path_prefix2)).build().toString();
        C1346t.e(string3, "toString(...)");
        return context.getString(R.string.deep_link_landing_html) + s.z0(s.H(s.H(string, string2, "", false, 4, null), string3, "", false, 4, null), "/");
    }

    public static final String k(Uri uri) {
        List listI0;
        String str;
        C1346t.f(uri, "<this>");
        String userInfo = uri.getUserInfo();
        if (userInfo == null) {
            return "";
        }
        String str2 = s.T(userInfo, ":", false, 2, null) ? userInfo : null;
        return (str2 == null || (listI0 = s.I0(str2, new String[]{":"}, false, 0, 6, null)) == null || (str = (String) listI0.get(0)) == null) ? "" : str;
    }

    public static final q<Integer, Integer> l(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(context, uri);
            mediaPlayer.prepare();
            return w.a(Integer.valueOf(mediaPlayer.getVideoWidth()), Integer.valueOf(mediaPlayer.getVideoHeight()));
        } catch (Exception unused) {
            return w.a(0, 0);
        } finally {
            mediaPlayer.release();
        }
    }

    public static final boolean m(Uri uri) {
        C1346t.f(uri, "<this>");
        String string = uri.toString();
        C1346t.e(string, "toString(...)");
        return s.L(string, "inapp://", true);
    }

    public static final boolean n(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        return C1346t.a(e(uri, context), context.getString(R.string.deep_link_link_type_show_attraction_detail));
    }

    public static final boolean o(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        return C1346t.a(e(uri, context), context.getString(R.string.deep_link_link_type_braze_deeplink));
    }

    public static final boolean p(Uri uri) {
        C1346t.f(uri, "<this>");
        if (!m(uri)) {
            return false;
        }
        String string = uri.toString();
        C1346t.e(string, "toString(...)");
        return new p(".*callDisneyPremierAccess.*$").i(string);
    }

    public static final boolean q(Uri uri) {
        C1346t.f(uri, "<this>");
        if (!m(uri)) {
            return false;
        }
        String string = uri.toString();
        C1346t.e(string, "toString(...)");
        return new p(".*callMobileOrder.*$").i(string);
    }

    public static final boolean r(Uri uri) {
        C1346t.f(uri, "<this>");
        if (!m(uri)) {
            return false;
        }
        String string = uri.toString();
        C1346t.e(string, "toString(...)");
        return new p(".*callStandbyPass.*$").i(string);
    }

    public static final boolean s(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        return C1346t.a(e(uri, context), context.getString(R.string.deep_link_link_type_show_login_form));
    }

    public static final boolean t(Uri uri) {
        C1346t.f(uri, "<this>");
        String string = uri.toString();
        C1346t.e(string, "toString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        C1346t.e(lowerCase, "toLowerCase(...)");
        return new p(".*\\.pdf$").i(lowerCase);
    }

    public static final boolean u(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        String string = context.getString(R.string.deep_link_link_type_shopping_share);
        C1346t.e(string, "getString(...)");
        String strE = e(uri, context);
        return strE != null && s.T(strE, string, false, 2, null);
    }

    public static final boolean v(Uri uri) {
        C1346t.f(uri, "<this>");
        return m(uri) && s.z(uri.getHost(), "showFacilityDetail", true);
    }

    public static final boolean w(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        return C1346t.a(e(uri, context), context.getString(R.string.deep_link_link_type_show_photo_key_card));
    }

    public static final boolean x(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        return C1346t.a(e(uri, context), context.getString(R.string.deep_link_link_type_show_photo_map));
    }

    public static final boolean y(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        return C1346t.a(e(uri, context), context.getString(R.string.deep_link_link_type_show_ride_shot_scan));
    }

    public static final boolean z(Uri uri, Context context) {
        C1346t.f(uri, "<this>");
        C1346t.f(context, "context");
        return C1346t.a(e(uri, context), context.getString(R.string.deep_link_link_type_show_ticket_purchase));
    }
}
