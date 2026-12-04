package p068wa;

import Ka.l;
import L8.Y;
import O7.y0;
import Ua.s;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.M;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.w;

/* JADX INFO: compiled from: Tvc2Creator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJM\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u00102\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000fj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0010¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010!\u001a\u00020 2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001a¢\u0006\u0004\b\"\u0010#J#\u0010&\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001c0$¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020*2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lwa/P0;", "", "<init>", "()V", "", "url", "", "queryParameter", "e", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "LO7/y0;", "siteIdType", "facilityCodeForReservation", "Ljava/util/Date;", "useDate", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "i", "(LO7/y0;Ljava/lang/String;Ljava/util/Date;)Ljava/util/HashMap;", "j", "()Ljava/util/HashMap;", "facilityCode", "f", "(Ljava/lang/String;LO7/y0;Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Landroid/content/Intent;", "Lza/G;", "onCreateIntent", "m", "(Landroid/content/Context;Ljava/lang/String;LKa/l;)V", "Landroid/net/Uri;", "uri", "k", "(Landroid/content/Context;Landroid/net/Uri;LKa/l;)V", "Lkotlin/Function0;", "onOkListener", "n", "(Landroid/content/Context;LKa/a;)V", "p", "(Landroid/content/Context;)V", "LL8/Y;", "g", "(Landroid/content/Context;)LL8/Y;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class P0 {
    public static final P0 a = new P0();

    /* JADX INFO: compiled from: Tvc2Creator.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[y0.values().length];
            try {
                iArr[y0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y0.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y0.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[y0.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[y0.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[y0.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[y0.i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[y0.k.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            a = iArr;
        }
    }

    private P0() {
    }

    private final String e(String url, Map<String, String> queryParameter) {
        Uri uri = Uri.parse(url);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        for (Map.Entry<String, String> entry : queryParameter.entrySet()) {
            if (!uri.getQueryParameterNames().contains(entry.getKey()) && entry.getValue() != null) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        String string = builderBuildUpon.build().toString();
        C1346t.e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h(Context context, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(context.getString(R.string.label_external_browser_confirmation_message));
        String string = context.getString(R.string.label_dialog_button_ok);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.TERTIARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l(l lVar, Uri uri, String it) {
        C1346t.f(it, "it");
        lVar.invoke(new Intent("android.intent.action.VIEW", uri));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o(Ka.a aVar, String it) {
        C1346t.f(it, "it");
        aVar.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q(Context context, Y.a build) {
        C1346t.f(build, "$this$build");
        build.f(context.getString(R.string.label_web_view_url_not_found_error));
        return G.a;
    }

    public final String f(String url, y0 siteIdType, Date useDate, String facilityCode) {
        C1346t.f(url, "url");
        int i = siteIdType == null ? -1 : a.a[siteIdType.ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 7) {
            return e(url, M.k(w.a("useDate", useDate != null ? jp.tokyodisneyresort.portalapp.utils.M.a(useDate, "yyyyMMdd") : null), w.a("facilityCode", facilityCode)));
        }
        return url;
    }

    public final Y g(final Context context) {
        C1346t.f(context, "context");
        return Y.INSTANCE.b(new l() { // from class: wa.M0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return P0.h(context, (Y.a) obj);
            }
        });
    }

    public final HashMap<String, String> i(y0 siteIdType, String facilityCodeForReservation, Date useDate) {
        String str;
        HashMap<String, String> map = new HashMap<>();
        String strA = useDate != null ? jp.tokyodisneyresort.portalapp.utils.M.a(useDate, "yyyyMMdd") : null;
        switch (siteIdType == null ? -1 : a.a[siteIdType.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                map.put("X-PORTAL-AUTH", B7.a.a.f());
                if (strA != null) {
                    str = s.i0(strA) ? null : strA;
                    if (str != null) {
                        map.put("X-USE-DATE", str);
                    }
                }
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                map.put("X-PORTAL-AUTH", B7.a.a.f());
                if (strA != null) {
                    if (s.i0(strA)) {
                        strA = null;
                    }
                    if (strA != null) {
                        map.put("X-USE-DATE", strA);
                    }
                }
                if (facilityCodeForReservation != null) {
                    if (s.i0(facilityCodeForReservation)) {
                        facilityCodeForReservation = null;
                    }
                    if (facilityCodeForReservation != null) {
                        map.put("X-FACILITY-CODE", facilityCodeForReservation);
                    }
                }
                break;
            case 3:
                map.put("X-PORTAL-AUTH", B7.a.a.f());
                if (strA != null) {
                    if (s.i0(strA)) {
                        strA = null;
                    }
                    if (strA != null) {
                        map.put("X-USE-DATE", strA);
                    }
                }
                if (facilityCodeForReservation != null) {
                    if (s.i0(facilityCodeForReservation)) {
                        facilityCodeForReservation = null;
                    }
                    if (facilityCodeForReservation != null) {
                        map.put("X-FACILITY-CODE", facilityCodeForReservation);
                    }
                }
                break;
            case 4:
                map.put("X-PORTAL-AUTH", B7.a.a.f());
                if (strA != null) {
                    if (s.i0(strA)) {
                        strA = null;
                    }
                    if (strA != null) {
                        map.put("X-USE-DATE", strA);
                    }
                }
                if (facilityCodeForReservation != null) {
                    if (s.i0(facilityCodeForReservation)) {
                        facilityCodeForReservation = null;
                    }
                    if (facilityCodeForReservation != null) {
                        map.put("X-FACILITY-CODE", facilityCodeForReservation);
                    }
                }
                break;
            case 5:
                map.put("X-PORTAL-AUTH", B7.a.a.f());
                if (strA != null) {
                    str = s.i0(strA) ? null : strA;
                    if (str != null) {
                        map.put("X-USE-DATE", str);
                    }
                }
                break;
            case 6:
                map.put("X-PORTAL-AUTH", B7.a.a.f());
                break;
            case 7:
                map.put("X-PORTAL-AUTH", B7.a.a.f());
                if (strA != null) {
                    if (s.i0(strA)) {
                        strA = null;
                    }
                    if (strA != null) {
                        map.put("X-USE-DATE", strA);
                    }
                }
                if (facilityCodeForReservation != null) {
                    if (s.i0(facilityCodeForReservation)) {
                        facilityCodeForReservation = null;
                    }
                    if (facilityCodeForReservation != null) {
                        map.put("X-FACILITY-CODE", facilityCodeForReservation);
                    }
                }
                break;
            case 8:
                map.put("X-PORTAL-AUTH", B7.a.a.d());
                break;
            default:
                map.put("X-PORTAL-AUTH", B7.a.a.d());
                break;
        }
        return map;
    }

    public final HashMap<String, String> j() {
        HashMap<String, String> map = new HashMap<>();
        map.put("X-PORTAL-AUTH", B7.a.a.f());
        return map;
    }

    public final void k(Context context, final Uri uri, final l<? super Intent, G> onCreateIntent) {
        C1346t.f(context, "context");
        C1346t.f(uri, "uri");
        C1346t.f(onCreateIntent, "onCreateIntent");
        Y yG = g(context);
        yG.o(new l() { // from class: wa.L0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return P0.l(onCreateIntent, uri, (String) obj);
            }
        });
        X8.a.a.b(new ShowDialogEvent(yG, "OlcBlurDialogFragment"));
    }

    public final void m(Context context, String url, l<? super Intent, G> onCreateIntent) {
        C1346t.f(context, "context");
        C1346t.f(url, "url");
        C1346t.f(onCreateIntent, "onCreateIntent");
        Uri uri = Uri.parse(url);
        C1346t.e(uri, "parse(...)");
        k(context, uri, onCreateIntent);
    }

    public final void n(Context context, final Ka.a<G> onOkListener) {
        C1346t.f(context, "context");
        C1346t.f(onOkListener, "onOkListener");
        Y yG = g(context);
        yG.o(new l() { // from class: wa.O0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return P0.o(onOkListener, (String) obj);
            }
        });
        X8.a.a.b(new ShowDialogEvent(yG, "OlcBlurDialogFragment"));
    }

    public final void p(final Context context) {
        C1346t.f(context, "context");
        X8.a.a.b(new ShowDialogEvent(Y.INSTANCE.b(new l() { // from class: wa.N0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return P0.q(context, (Y.a) obj);
            }
        }), "OlcBlurDialogFragment"));
    }
}
