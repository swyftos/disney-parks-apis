package U7;

import O7.G;
import O7.f;
import O7.v;
import O7.w;
import Ua.s;
import android.content.Context;
import b7.b;
import b7.c;
import io.realm.W;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.utils.C1294p;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;
import p079za.q;

/* JADX INFO: renamed from: ya.Y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SmartKeyExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0011\u0010\t\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0011\u0010\n\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\n\u0010\u0003\u001a\u0019\u0010\r\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u000f*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0011\"\u0015\u0010\u0016\u001a\u00020\u0001*\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u0015\u0010\u0018\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0003\"\u0015\u0010\u001a\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0003\"\u0015\u0010\u001e\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0015\u0010 \u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001d\"\u0015\u0010\"\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b!\u0010\u001d\"\u0015\u0010$\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b#\u0010\u001d\"\u0015\u0010&\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b%\u0010\u001d\"\u0015\u0010(\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b'\u0010\u001d\"\u0015\u0010*\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b)\u0010\u001d\"\u0015\u0010,\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b+\u0010\u001d\"\u0015\u0010.\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b-\u0010\u001d\"\u0015\u00100\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b/\u0010\u001d\"\u0015\u00102\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b1\u0010\u001d\"\u0015\u00104\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b3\u0010\u001d\"\u0015\u00106\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b5\u0010\u001d\"\u0017\u0010:\u001a\u00020\u001b*\u0004\u0018\u0001078F¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "", "F", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)Z", "Ljava/util/Date;", "date", "E", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;Ljava/util/Date;)Z", "B", "A", "D", "Landroid/content/Context;", "context", "h", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;Landroid/content/Context;)Z", "", "s", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)Ljava/lang/String;", "t", "LO7/G;", "C", "(LO7/G;)Z", "isAttention", "p", "existsHotelMap", "q", "hasUnreadNotice", "", "i", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)I", "backgroundRes", "k", "cardHotelLogoRes", "m", "cardKeyHotelLogoRes", "o", "cardStatusTextColorRes", "n", "cardStatusBackgroundColorRes", "j", "cardBackgroundRes", "x", "textColor", "u", "magicSoundRes", "w", "searchSoundRes", "z", "unlockSuccessSoundRes", "y", "unlockErrorSoundRes", "l", "cardKeyBackgroundRes", "v", "mapBackgroundColorRes", "LO7/w;", "r", "(LO7/w;)I", "imageResource", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1913Y0 {

    /* JADX INFO: renamed from: ya.Y0$a */
    /* JADX INFO: compiled from: SmartKeyExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[G.values().length];
            try {
                iArr[G.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[G.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[G.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[G.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[G.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[G.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[G.h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[G.j.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[G.k.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[G.i.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[G.l.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            a = iArr;
            int[] iArr2 = new int[v.values().length];
            try {
                iArr2[v.f.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[v.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[v.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[v.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[v.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[v.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused17) {
            }
            b = iArr2;
            int[] iArr3 = new int[f.values().length];
            try {
                iArr3[f.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[f.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            c = iArr3;
            int[] iArr4 = new int[w.values().length];
            try {
                iArr4[w.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[w.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[w.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr4[w.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused23) {
            }
            d = iArr4;
        }
    }

    public static final boolean A(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        G gOn = smartKeyRealmObject.on();
        switch (gOn == null ? -1 : a.a[gOn.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                if (smartKeyRealmObject.Zm()) {
                    return D(smartKeyRealmObject);
                }
                return false;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return D(smartKeyRealmObject);
            case 8:
            case 9:
            case 10:
                return (smartKeyRealmObject.rn() == null && smartKeyRealmObject.qn() == null) || D(smartKeyRealmObject);
            default:
                return false;
        }
    }

    public static final boolean B(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        G gOn = smartKeyRealmObject.on();
        switch (gOn == null ? -1 : a.a[gOn.ordinal()]) {
            case 8:
            case 9:
            case 10:
                return (smartKeyRealmObject.rn() == null || smartKeyRealmObject.qn() == null) ? false : true;
            default:
                return false;
        }
    }

    public static final boolean C(G g) {
        C1346t.f(g, "<this>");
        int i = a.a[g.ordinal()];
        return i == 6 || i == 7;
    }

    public static final boolean D(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        return C1294p.b().getTime() <= smartKeyRealmObject.dn().getTime();
    }

    public static final boolean E(SmartKeyRealmObject smartKeyRealmObject, Date date) {
        C1346t.f(smartKeyRealmObject, "<this>");
        C1346t.f(date, "date");
        q qVar = (smartKeyRealmObject.on() != G.i || smartKeyRealmObject.rn() == null || smartKeyRealmObject.qn() == null) ? new q(smartKeyRealmObject.cn(), smartKeyRealmObject.dn()) : new q(smartKeyRealmObject.rn(), smartKeyRealmObject.qn());
        Date date2 = (Date) qVar.a();
        Date date3 = (Date) qVar.b();
        return (date2 == null || date3 == null || ((date.compareTo(date2) < 0 || date.compareTo(date3) > 0) && !C1940p.l(date2, date))) ? false : true;
    }

    public static final boolean F(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        G gOn = smartKeyRealmObject.on();
        switch (gOn == null ? -1 : a.a[gOn.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return smartKeyRealmObject.Zm();
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return true;
            default:
                return false;
        }
    }

    private static final int a(SmartKeyRealmObject smartKeyRealmObject) {
        f fVarAn = smartKeyRealmObject.an();
        int i = fVarAn == null ? -1 : a.c[fVarAn.ordinal()];
        if (i != 1) {
            return i != 2 ? R.drawable.image_oc_card_background_dch : R.drawable.image_oc_card_background_dch_wish;
        }
        return R.drawable.image_oc_card_background_dch_discover;
    }

    private static final int b(SmartKeyRealmObject smartKeyRealmObject) {
        f fVarAn = smartKeyRealmObject.an();
        int i = fVarAn == null ? -1 : a.c[fVarAn.ordinal()];
        if (i == -1 || i == 1) {
            return R.drawable.image_oc_card_key_background_dch_discover_standard;
        }
        if (i == 2) {
            return R.drawable.image_oc_card_key_background_dch_wish_standard;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final int c(SmartKeyRealmObject smartKeyRealmObject) {
        f fVarAn = smartKeyRealmObject.an();
        int i = fVarAn == null ? -1 : a.c[fVarAn.ordinal()];
        if (i == -1 || i == 1) {
            return R.raw.oc_se_magic_dch_discovery;
        }
        if (i == 2) {
            return R.raw.oc_se_magic_dch_wish;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final int d(SmartKeyRealmObject smartKeyRealmObject) {
        f fVarAn = smartKeyRealmObject.an();
        int i = fVarAn == null ? -1 : a.c[fVarAn.ordinal()];
        if (i == -1 || i == 1) {
            return R.color.dch_discover_map_color;
        }
        if (i == 2) {
            return R.color.dch_wish_map_color;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final int e(SmartKeyRealmObject smartKeyRealmObject) {
        f fVarAn = smartKeyRealmObject.an();
        int i = fVarAn == null ? -1 : a.c[fVarAn.ordinal()];
        if (i == -1 || i == 1) {
            return R.raw.oc_se_search_dch_discovery;
        }
        if (i == 2) {
            return R.raw.oc_se_search_dch_wish;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final int f(SmartKeyRealmObject smartKeyRealmObject) {
        f fVarAn = smartKeyRealmObject.an();
        int i = fVarAn == null ? -1 : a.c[fVarAn.ordinal()];
        if (i == -1 || i == 1) {
            return R.raw.oc_se_unlock_error;
        }
        if (i == 2) {
            return R.raw.oc_se_unlock_error_dch_wish;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final int g(SmartKeyRealmObject smartKeyRealmObject) {
        f fVarAn = smartKeyRealmObject.an();
        int i = fVarAn == null ? -1 : a.c[fVarAn.ordinal()];
        if (i == -1 || i == 1) {
            return R.raw.oc_se_unlock_success_dch_discovery;
        }
        if (i == 2) {
            return R.raw.oc_se_unlock_success_dch_wish;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean h(SmartKeyRealmObject smartKeyRealmObject, Context context) {
        C1346t.f(smartKeyRealmObject, "<this>");
        C1346t.f(context, "context");
        Long lNn = smartKeyRealmObject.nn();
        if (lNn == null) {
            return false;
        }
        long jLongValue = lNn.longValue();
        c cVar = new c(context);
        try {
            return b.f(cVar.getReadableDatabase(), jLongValue) != null;
        } finally {
            cVar.close();
        }
    }

    public static final int i(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        switch (vVarHn == null ? -1 : a.b[vVarHn.ordinal()]) {
            case -1:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return R.drawable.image_background_dah;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
            default:
                throw new NoWhenBranchMatchedException();
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return R.drawable.image_background_dch;
            case 3:
                return R.drawable.image_background_dhm;
            case 4:
                return R.drawable.image_background_tdh;
            case 5:
                return R.drawable.image_background_tsh;
            case 6:
                return R.drawable.image_background_fsh;
        }
    }

    public static final int j(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        switch (vVarHn == null ? -1 : a.b[vVarHn.ordinal()]) {
            case -1:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return R.drawable.image_oc_card_background_dah;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
            default:
                throw new NoWhenBranchMatchedException();
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return a(smartKeyRealmObject);
            case 3:
                return R.drawable.image_oc_card_background_dhm;
            case 4:
                return R.drawable.image_oc_card_background_tdh;
            case 5:
                return R.drawable.image_oc_card_background_tsh;
            case 6:
                return R.drawable.image_oc_card_background_fsh;
        }
    }

    public static final int k(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        switch (vVarHn == null ? -1 : a.b[vVarHn.ordinal()]) {
            case -1:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return R.drawable.image_oc_card_logo_dah;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
            default:
                throw new NoWhenBranchMatchedException();
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return R.drawable.image_oc_card_logo_dch;
            case 3:
                return R.drawable.image_oc_card_logo_dhm;
            case 4:
                return R.drawable.image_oc_card_logo_tdh;
            case 5:
                return R.drawable.image_oc_card_logo_tsh;
            case 6:
                return R.drawable.image_oc_card_logo_fsh;
        }
    }

    public static final int l(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        if (smartKeyRealmObject.vn()) {
            v vVarHn = smartKeyRealmObject.hn();
            switch (vVarHn != null ? a.b[vVarHn.ordinal()] : -1) {
                case -1:
                case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                    return R.drawable.image_oc_card_key_background_dah_vip;
                case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
                default:
                    throw new NoWhenBranchMatchedException();
                case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                    return b(smartKeyRealmObject);
                case 3:
                    return R.drawable.image_oc_card_key_background_dhm_vip;
                case 4:
                    return R.drawable.image_oc_card_key_background_tdh_vip;
                case 5:
                    return R.drawable.image_oc_card_key_background_tsh_standard;
                case 6:
                    return R.drawable.image_oc_card_key_background_fsh_vip;
            }
        }
        v vVarHn2 = smartKeyRealmObject.hn();
        switch (vVarHn2 != null ? a.b[vVarHn2.ordinal()] : -1) {
            case -1:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return R.drawable.image_oc_card_key_background_dah_standard;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
            default:
                throw new NoWhenBranchMatchedException();
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return b(smartKeyRealmObject);
            case 3:
                return R.drawable.image_oc_card_key_background_dhm_standard;
            case 4:
                return R.drawable.image_oc_card_key_background_tdh_standard;
            case 5:
                return R.drawable.image_oc_card_key_background_tsh_standard;
            case 6:
                return R.drawable.image_oc_card_key_background_fsh_standard;
        }
    }

    public static final int m(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        switch (vVarHn == null ? -1 : a.b[vVarHn.ordinal()]) {
            case -1:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return R.drawable.image_oc_card_key_logo_dah;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
            default:
                throw new NoWhenBranchMatchedException();
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return R.drawable.image_oc_card_key_logo_dch;
            case 3:
                return R.drawable.image_oc_card_key_logo_dhm;
            case 4:
                return R.drawable.image_oc_card_key_logo_tdh;
            case 5:
                return R.drawable.image_oc_card_key_logo_tsh;
            case 6:
                return R.drawable.image_oc_card_key_logo_fsh;
        }
    }

    public static final int n(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        switch (vVarHn == null ? -1 : a.b[vVarHn.ordinal()]) {
            case -1:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return R.color.dah_status_color;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
            default:
                throw new NoWhenBranchMatchedException();
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return R.color.dch_status_color;
            case 3:
                return R.color.dhm_status_color;
            case 4:
                return R.color.tdh_status_color;
            case 5:
                return R.color.tsh_status_color;
            case 6:
                return R.color.fsh_status_color;
        }
    }

    public static final int o(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        switch (vVarHn == null ? -1 : a.b[vVarHn.ordinal()]) {
            case -1:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return R.color.dah;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
            default:
                throw new NoWhenBranchMatchedException();
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return R.color.dch;
            case 3:
                return R.color.dhm;
            case 4:
                return R.color.tdh;
            case 5:
                return R.color.tsh;
            case 6:
                return R.color.fsh;
        }
    }

    public static final boolean p(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        return !s.i0(smartKeyRealmObject.ln()) && smartKeyRealmObject.jn() > -1 && smartKeyRealmObject.kn() > -1 && smartKeyRealmObject.tn() > 0;
    }

    public static final boolean q(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        W wSn = smartKeyRealmObject.sn();
        if (wSn != null && wSn.isEmpty()) {
            return false;
        }
        Iterator it = wSn.iterator();
        while (it.hasNext()) {
            if (!((OnlineCheckInNoticeInfo) it.next()).cn()) {
                return true;
            }
        }
        return false;
    }

    public static final int r(w wVar) {
        int i = wVar == null ? -1 : a.d[wVar.ordinal()];
        if (i == -1) {
            return 0;
        }
        if (i == 1) {
            return R.drawable.icon_direction_arrow_up;
        }
        if (i == 2) {
            return R.drawable.icon_direction_arrow_left;
        }
        if (i == 3) {
            return R.drawable.icon_direction_arrow_right;
        }
        if (i == 4) {
            return R.drawable.icon_direction_arrow_down;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String s(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        if ((vVarHn == null ? -1 : a.b[vVarHn.ordinal()]) == 1) {
            f fVarAn = smartKeyRealmObject.an();
            if (fVarAn != null) {
                return fVarAn.b();
            }
            return null;
        }
        v vVarHn2 = smartKeyRealmObject.hn();
        if (vVarHn2 != null) {
            return vVarHn2.b();
        }
        return null;
    }

    public static final String t(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        return (vVarHn == null ? -1 : a.b[vVarHn.ordinal()]) == 1 ? v8.b.a.c() : "v1";
    }

    public static final int u(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        int i = vVarHn == null ? -1 : a.b[vVarHn.ordinal()];
        if (i == 1) {
            return c(smartKeyRealmObject);
        }
        if (i != 5) {
            return i != 6 ? R.raw.oc_se_magic : R.raw.oc_se_magic_fsh;
        }
        return R.raw.oc_se_magic_tsh;
    }

    public static final int v(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        switch (vVarHn == null ? -1 : a.b[vVarHn.ordinal()]) {
            case -1:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return R.color.dah_map_color;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
            default:
                throw new NoWhenBranchMatchedException();
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return d(smartKeyRealmObject);
            case 3:
                return R.color.dhm_map_color;
            case 4:
                return R.color.tdh_map_color;
            case 5:
                return R.color.tsh_map_color;
            case 6:
                return smartKeyRealmObject.vn() ? R.color.fsh_lux_map_color : R.color.fsh_dx_map_color;
        }
    }

    public static final int w(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        int i = vVarHn == null ? -1 : a.b[vVarHn.ordinal()];
        if (i == 1) {
            return e(smartKeyRealmObject);
        }
        if (i != 5) {
            return i != 6 ? R.raw.oc_se_search : R.raw.oc_se_search_fsh;
        }
        return R.raw.oc_se_search_tsh;
    }

    public static final int x(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        switch (vVarHn == null ? -1 : a.b[vVarHn.ordinal()]) {
            case -1:
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                return R.color.dah;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY /* 0 */:
            default:
                throw new NoWhenBranchMatchedException();
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                return R.color.dch;
            case 3:
                return R.color.dhm;
            case 4:
                return R.color.tdh;
            case 5:
                return R.color.tsh;
            case 6:
                return R.color.fsh;
        }
    }

    public static final int y(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        int i = vVarHn == null ? -1 : a.b[vVarHn.ordinal()];
        if (i == 1) {
            return f(smartKeyRealmObject);
        }
        if (i != 5) {
            return i != 6 ? R.raw.oc_se_unlock_error : R.raw.oc_se_unlock_error_fsh;
        }
        return R.raw.oc_se_unlock_error_tsh;
    }

    public static final int z(SmartKeyRealmObject smartKeyRealmObject) {
        C1346t.f(smartKeyRealmObject, "<this>");
        v vVarHn = smartKeyRealmObject.hn();
        int i = vVarHn == null ? -1 : a.b[vVarHn.ordinal()];
        if (i == 1) {
            return g(smartKeyRealmObject);
        }
        if (i != 5) {
            return i != 6 ? R.raw.oc_se_unlock_success : R.raw.oc_se_unlock_success_fsh;
        }
        return R.raw.oc_se_unlock_success_tsh;
    }
}
