package p311xa;

import L7.EnumC1439f;
import L7.EnumC1461v;
import L7.EnumC1462w;
import L7.G;
import Ua.s;
import X6.b;
import X6.c;
import android.content.Context;
import com.densowave.qrdecodelib.BuildConfig;
import io.realm.W;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$raw;
import jp.tokyodisneyresort.portalapp.domain.realm.OnlineCheckInNoticeInfo;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import jp.tokyodisneyresort.portalapp.utils.r;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.q;

/* JADX INFO: compiled from: SmartKeyExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0011\u0010\t\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0011\u0010\n\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\n\u0010\u0003\u001a\u0019\u0010\r\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0011\u0010\u0012\u001a\u00020\u000f*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0011\"\u0015\u0010\u0016\u001a\u00020\u0001*\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u0015\u0010\u0018\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0003\"\u0015\u0010\u001a\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0003\"\u0015\u0010\u001e\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0015\u0010 \u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001d\"\u0015\u0010\"\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b!\u0010\u001d\"\u0015\u0010$\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b#\u0010\u001d\"\u0015\u0010&\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b%\u0010\u001d\"\u0015\u0010(\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b'\u0010\u001d\"\u0015\u0010*\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b)\u0010\u001d\"\u0015\u0010,\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b+\u0010\u001d\"\u0015\u0010.\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b-\u0010\u001d\"\u0015\u00100\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b/\u0010\u001d\"\u0015\u00102\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b1\u0010\u001d\"\u0015\u00104\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b3\u0010\u001d\"\u0015\u00106\u001a\u00020\u001b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b5\u0010\u001d\"\u0017\u0010:\u001a\u00020\u001b*\u0004\u0018\u0001078F¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "", "F", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)Z", "Ljava/util/Date;", "date", "E", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;Ljava/util/Date;)Z", "B", "A", "D", "Landroid/content/Context;", "context", "h", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;Landroid/content/Context;)Z", "", "s", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)Ljava/lang/String;", "t", "LL7/G;", "C", "(LL7/G;)Z", "isAttention", "p", "existsHotelMap", "q", "hasUnreadNotice", "", "i", "(Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;)I", "backgroundRes", "k", "cardHotelLogoRes", "m", "cardKeyHotelLogoRes", "o", "cardStatusTextColorRes", "n", "cardStatusBackgroundColorRes", "j", "cardBackgroundRes", "x", "textColor", "u", "magicSoundRes", "w", "searchSoundRes", "z", "unlockSuccessSoundRes", "y", "unlockErrorSoundRes", "l", "cardKeyBackgroundRes", "v", "mapBackgroundColorRes", "LL7/w;", "r", "(LL7/w;)I", "imageResource", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a1 {

    /* JADX INFO: compiled from: SmartKeyExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f60603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f60604c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f60605d;

        static {
            int[] iArr = new int[G.values().length];
            try {
                iArr[G.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[G.PRECHECKIN_ENABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[G.SYSTEM_CHECKIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[G.TOUCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[G.CHECKIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[G.ATTENTION_SYSTEM_CHECKIN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[G.ATTENTION_TOUCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[G.ROOM_CHANGE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[G.DEPARTURE_CHANGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[G.DONE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[G.INVALID.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f60602a = iArr;
            int[] iArr2 = new int[EnumC1461v.values().length];
            try {
                iArr2[EnumC1461v.DCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[EnumC1461v.DAH.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[EnumC1461v.DHM.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[EnumC1461v.TDH.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[EnumC1461v.TSH.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[EnumC1461v.FSH.ordinal()] = 6;
            } catch (NoSuchFieldError unused17) {
            }
            f60603b = iArr2;
            int[] iArr3 = new int[EnumC1439f.values().length];
            try {
                iArr3[EnumC1439f.DISCOVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[EnumC1439f.WISH.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            f60604c = iArr3;
            int[] iArr4 = new int[EnumC1462w.values().length];
            try {
                iArr4[EnumC1462w.F.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[EnumC1462w.L.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[EnumC1462w.R.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr4[EnumC1462w.D.ordinal()] = 4;
            } catch (NoSuchFieldError unused23) {
            }
            f60605d = iArr4;
        }
    }

    public static final boolean A(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        G gUn = smartKeyRealmObject.Un();
        switch (gUn == null ? -1 : a.f60602a[gUn.ordinal()]) {
            case 1:
                if (smartKeyRealmObject.Fn()) {
                    return D(smartKeyRealmObject);
                }
                return false;
            case 2:
            case 3:
            case 4:
            case 5:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return D(smartKeyRealmObject);
            case e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
                return (smartKeyRealmObject.Xn() == null && smartKeyRealmObject.Wn() == null) || D(smartKeyRealmObject);
            default:
                return false;
        }
    }

    public static final boolean B(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        G gUn = smartKeyRealmObject.Un();
        switch (gUn == null ? -1 : a.f60602a[gUn.ordinal()]) {
            case e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
                return (smartKeyRealmObject.Xn() == null || smartKeyRealmObject.Wn() == null) ? false : true;
            default:
                return false;
        }
    }

    public static final boolean C(G g10) {
        C4448t.f(g10, "<this>");
        int i10 = a.f60602a[g10.ordinal()];
        return i10 == 6 || i10 == 7;
    }

    public static final boolean D(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        return r.b().getTime() <= smartKeyRealmObject.Jn().getTime();
    }

    public static final boolean E(SmartKeyRealmObject smartKeyRealmObject, Date date) {
        C4448t.f(smartKeyRealmObject, "<this>");
        C4448t.f(date, "date");
        q qVar = (smartKeyRealmObject.Un() != G.DONE || smartKeyRealmObject.Xn() == null || smartKeyRealmObject.Wn() == null) ? new q(smartKeyRealmObject.In(), smartKeyRealmObject.Jn()) : new q(smartKeyRealmObject.Xn(), smartKeyRealmObject.Wn());
        Date date2 = (Date) qVar.a();
        Date date3 = (Date) qVar.b();
        return (date2 == null || date3 == null || ((date.compareTo(date2) < 0 || date.compareTo(date3) > 0) && !C5737p.l(date2, date))) ? false : true;
    }

    public static final boolean F(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        G gUn = smartKeyRealmObject.Un();
        switch (gUn == null ? -1 : a.f60602a[gUn.ordinal()]) {
            case 1:
                return smartKeyRealmObject.Fn();
            case 2:
            case 3:
            case 4:
            case 5:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
            case e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
                return true;
            default:
                return false;
        }
    }

    private static final int a(SmartKeyRealmObject smartKeyRealmObject) {
        EnumC1439f enumC1439fGn = smartKeyRealmObject.Gn();
        int i10 = enumC1439fGn == null ? -1 : a.f60604c[enumC1439fGn.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? R$drawable.image_oc_card_background_dch : R$drawable.image_oc_card_background_dch_wish;
        }
        return R$drawable.image_oc_card_background_dch_discover;
    }

    private static final int b(SmartKeyRealmObject smartKeyRealmObject) {
        EnumC1439f enumC1439fGn = smartKeyRealmObject.Gn();
        int i10 = enumC1439fGn == null ? -1 : a.f60604c[enumC1439fGn.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return R$drawable.image_oc_card_key_background_dch_discover_standard;
        }
        if (i10 == 2) {
            return R$drawable.image_oc_card_key_background_dch_wish_standard;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final int c(SmartKeyRealmObject smartKeyRealmObject) {
        EnumC1439f enumC1439fGn = smartKeyRealmObject.Gn();
        int i10 = enumC1439fGn == null ? -1 : a.f60604c[enumC1439fGn.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return R$raw.oc_se_magic_dch_discovery;
        }
        if (i10 == 2) {
            return R$raw.oc_se_magic_dch_wish;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final int d(SmartKeyRealmObject smartKeyRealmObject) {
        EnumC1439f enumC1439fGn = smartKeyRealmObject.Gn();
        int i10 = enumC1439fGn == null ? -1 : a.f60604c[enumC1439fGn.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return R$color.dch_discover_map_color;
        }
        if (i10 == 2) {
            return R$color.dch_wish_map_color;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final int e(SmartKeyRealmObject smartKeyRealmObject) {
        EnumC1439f enumC1439fGn = smartKeyRealmObject.Gn();
        int i10 = enumC1439fGn == null ? -1 : a.f60604c[enumC1439fGn.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return R$raw.oc_se_search_dch_discovery;
        }
        if (i10 == 2) {
            return R$raw.oc_se_search_dch_wish;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final int f(SmartKeyRealmObject smartKeyRealmObject) {
        EnumC1439f enumC1439fGn = smartKeyRealmObject.Gn();
        int i10 = enumC1439fGn == null ? -1 : a.f60604c[enumC1439fGn.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return R$raw.oc_se_unlock_error;
        }
        if (i10 == 2) {
            return R$raw.oc_se_unlock_error_dch_wish;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final int g(SmartKeyRealmObject smartKeyRealmObject) {
        EnumC1439f enumC1439fGn = smartKeyRealmObject.Gn();
        int i10 = enumC1439fGn == null ? -1 : a.f60604c[enumC1439fGn.ordinal()];
        if (i10 == -1 || i10 == 1) {
            return R$raw.oc_se_unlock_success_dch_discovery;
        }
        if (i10 == 2) {
            return R$raw.oc_se_unlock_success_dch_wish;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean h(SmartKeyRealmObject smartKeyRealmObject, Context context) {
        C4448t.f(smartKeyRealmObject, "<this>");
        C4448t.f(context, "context");
        Long lTn = smartKeyRealmObject.Tn();
        if (lTn == null) {
            return false;
        }
        long jLongValue = lTn.longValue();
        c cVar = new c(context);
        try {
            return b.f(cVar.getReadableDatabase(), jLongValue) != null;
        } finally {
            cVar.close();
        }
    }

    public static final int i(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        switch (enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()]) {
            case BuildConfig.VERSION_CODE /* -1 */:
            case 2:
                return R$drawable.image_background_dah;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return R$drawable.image_background_dch;
            case 3:
                return R$drawable.image_background_dhm;
            case 4:
                return R$drawable.image_background_tdh;
            case 5:
                return R$drawable.image_background_tsh;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return R$drawable.image_background_fsh;
        }
    }

    public static final int j(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        switch (enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()]) {
            case BuildConfig.VERSION_CODE /* -1 */:
            case 2:
                return R$drawable.image_oc_card_background_dah;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return a(smartKeyRealmObject);
            case 3:
                return R$drawable.image_oc_card_background_dhm;
            case 4:
                return R$drawable.image_oc_card_background_tdh;
            case 5:
                return R$drawable.image_oc_card_background_tsh;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return R$drawable.image_oc_card_background_fsh;
        }
    }

    public static final int k(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        switch (enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()]) {
            case BuildConfig.VERSION_CODE /* -1 */:
            case 2:
                return R$drawable.image_oc_card_logo_dah;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return R$drawable.image_oc_card_logo_dch;
            case 3:
                return R$drawable.image_oc_card_logo_dhm;
            case 4:
                return R$drawable.image_oc_card_logo_tdh;
            case 5:
                return R$drawable.image_oc_card_logo_tsh;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return R$drawable.image_oc_card_logo_fsh;
        }
    }

    public static final int l(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        if (smartKeyRealmObject.bo()) {
            EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
            switch (enumC1461vNn != null ? a.f60603b[enumC1461vNn.ordinal()] : -1) {
                case BuildConfig.VERSION_CODE /* -1 */:
                case 2:
                    return R$drawable.image_oc_card_key_background_dah_vip;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    return b(smartKeyRealmObject);
                case 3:
                    return R$drawable.image_oc_card_key_background_dhm_vip;
                case 4:
                    return R$drawable.image_oc_card_key_background_tdh_vip;
                case 5:
                    return R$drawable.image_oc_card_key_background_tsh_standard;
                case e.STRING_SET_FIELD_NUMBER /* 6 */:
                    return R$drawable.image_oc_card_key_background_fsh_vip;
            }
        }
        EnumC1461v enumC1461vNn2 = smartKeyRealmObject.Nn();
        switch (enumC1461vNn2 != null ? a.f60603b[enumC1461vNn2.ordinal()] : -1) {
            case BuildConfig.VERSION_CODE /* -1 */:
            case 2:
                return R$drawable.image_oc_card_key_background_dah_standard;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return b(smartKeyRealmObject);
            case 3:
                return R$drawable.image_oc_card_key_background_dhm_standard;
            case 4:
                return R$drawable.image_oc_card_key_background_tdh_standard;
            case 5:
                return R$drawable.image_oc_card_key_background_tsh_standard;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return R$drawable.image_oc_card_key_background_fsh_standard;
        }
    }

    public static final int m(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        switch (enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()]) {
            case BuildConfig.VERSION_CODE /* -1 */:
            case 2:
                return R$drawable.image_oc_card_key_logo_dah;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return R$drawable.image_oc_card_key_logo_dch;
            case 3:
                return R$drawable.image_oc_card_key_logo_dhm;
            case 4:
                return R$drawable.image_oc_card_key_logo_tdh;
            case 5:
                return R$drawable.image_oc_card_key_logo_tsh;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return R$drawable.image_oc_card_key_logo_fsh;
        }
    }

    public static final int n(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        switch (enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()]) {
            case BuildConfig.VERSION_CODE /* -1 */:
            case 2:
                return R$color.dah_status_color;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return R$color.dch_status_color;
            case 3:
                return R$color.dhm_status_color;
            case 4:
                return R$color.tdh_status_color;
            case 5:
                return R$color.tsh_status_color;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return R$color.fsh_status_color;
        }
    }

    public static final int o(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        switch (enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()]) {
            case BuildConfig.VERSION_CODE /* -1 */:
            case 2:
                return R$color.dah;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return R$color.dch;
            case 3:
                return R$color.dhm;
            case 4:
                return R$color.tdh;
            case 5:
                return R$color.tsh;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return R$color.fsh;
        }
    }

    public static final boolean p(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        return !s.i0(smartKeyRealmObject.Rn()) && smartKeyRealmObject.Pn() > -1 && smartKeyRealmObject.Qn() > -1 && smartKeyRealmObject.Zn() > 0;
    }

    public static final boolean q(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        W<OnlineCheckInNoticeInfo> wYn = smartKeyRealmObject.Yn();
        if (wYn != null && wYn.isEmpty()) {
            return false;
        }
        Iterator<OnlineCheckInNoticeInfo> it = wYn.iterator();
        while (it.hasNext()) {
            if (!it.next().In()) {
                return true;
            }
        }
        return false;
    }

    public static final int r(EnumC1462w enumC1462w) {
        int i10 = enumC1462w == null ? -1 : a.f60605d[enumC1462w.ordinal()];
        if (i10 == -1) {
            return 0;
        }
        if (i10 == 1) {
            return R$drawable.icon_direction_arrow_up;
        }
        if (i10 == 2) {
            return R$drawable.icon_direction_arrow_left;
        }
        if (i10 == 3) {
            return R$drawable.icon_direction_arrow_right;
        }
        if (i10 == 4) {
            return R$drawable.icon_direction_arrow_down;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String s(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        if ((enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()]) == 1) {
            EnumC1439f enumC1439fGn = smartKeyRealmObject.Gn();
            if (enumC1439fGn != null) {
                return enumC1439fGn.getValue();
            }
            return null;
        }
        EnumC1461v enumC1461vNn2 = smartKeyRealmObject.Nn();
        if (enumC1461vNn2 != null) {
            return enumC1461vNn2.getValue();
        }
        return null;
    }

    public static final String t(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        return (enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()]) == 1 ? p230r7.c.f51053a.k() : "v1";
    }

    public static final int u(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        int i10 = enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()];
        if (i10 == 1) {
            return c(smartKeyRealmObject);
        }
        if (i10 != 5) {
            return i10 != 6 ? R$raw.oc_se_magic : R$raw.oc_se_magic_fsh;
        }
        return R$raw.oc_se_magic_tsh;
    }

    public static final int v(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        switch (enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()]) {
            case BuildConfig.VERSION_CODE /* -1 */:
            case 2:
                return R$color.dah_map_color;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return d(smartKeyRealmObject);
            case 3:
                return R$color.dhm_map_color;
            case 4:
                return R$color.tdh_map_color;
            case 5:
                return R$color.tsh_map_color;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return smartKeyRealmObject.bo() ? R$color.fsh_lux_map_color : R$color.fsh_dx_map_color;
        }
    }

    public static final int w(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        int i10 = enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()];
        if (i10 == 1) {
            return e(smartKeyRealmObject);
        }
        if (i10 != 5) {
            return i10 != 6 ? R$raw.oc_se_search : R$raw.oc_se_search_fsh;
        }
        return R$raw.oc_se_search_tsh;
    }

    public static final int x(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        switch (enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()]) {
            case BuildConfig.VERSION_CODE /* -1 */:
            case 2:
                return R$color.dah;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return R$color.dch;
            case 3:
                return R$color.dhm;
            case 4:
                return R$color.tdh;
            case 5:
                return R$color.tsh;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return R$color.fsh;
        }
    }

    public static final int y(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        int i10 = enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()];
        if (i10 == 1) {
            return f(smartKeyRealmObject);
        }
        if (i10 != 5) {
            return i10 != 6 ? R$raw.oc_se_unlock_error : R$raw.oc_se_unlock_error_fsh;
        }
        return R$raw.oc_se_unlock_error_tsh;
    }

    public static final int z(SmartKeyRealmObject smartKeyRealmObject) {
        C4448t.f(smartKeyRealmObject, "<this>");
        EnumC1461v enumC1461vNn = smartKeyRealmObject.Nn();
        int i10 = enumC1461vNn == null ? -1 : a.f60603b[enumC1461vNn.ordinal()];
        if (i10 == 1) {
            return g(smartKeyRealmObject);
        }
        if (i10 != 5) {
            return i10 != 6 ? R$raw.oc_se_unlock_success : R$raw.oc_se_unlock_success_fsh;
        }
        return R$raw.oc_se_unlock_success_tsh;
    }
}
