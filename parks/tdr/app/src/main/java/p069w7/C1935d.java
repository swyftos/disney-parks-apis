package p069w7;

import L8.o0;
import O7.N;
import S9.R0;
import android.content.Context;
import com.braze.Braze;
import com.braze.BrazeUser;
import com.braze.events.IValueCallback;
import com.braze.models.outgoing.BrazeProperties;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.U;
import kotlin.jvm.internal.t;
import org.json.JSONException;
import org.json.JSONObject;
import ta.e;
import ta.h;

/* JADX INFO: renamed from: w7.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BrazeLogCustomUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010#\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u001f¢\u0006\u0004\b'\u0010(J'\u0010+\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b+\u0010,J'\u0010-\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b-\u0010,J\u001f\u00100\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b2\u00101J\u001f\u00103\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b3\u00101J\u001f\u00104\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b4\u00101J\u001d\u00107\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u001d\u00109\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00106\u001a\u000205¢\u0006\u0004\b9\u00108¨\u0006:"}, d2 = {"Lw7/d;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lw7/b;", "screenName", "Lza/G;", "k", "(Landroid/content/Context;Lw7/b;)V", "", "facilityCode", "l", "(Landroid/content/Context;Lw7/b;Ljava/lang/String;)V", "Lta/e;", "type", "p", "(Landroid/content/Context;Lta/e;)V", "Lta/h;", "tab", "n", "(Landroid/content/Context;Lta/h;)V", "m", "iconCharacterName", "i", "(Landroid/content/Context;Ljava/lang/String;)V", "", "index", "s", "(Landroid/content/Context;I)V", "", "isSelectMode", "LS9/R0;", "listType", "o", "(Landroid/content/Context;Ljava/lang/Boolean;LS9/R0;)V", "analyticsName", "isStartFromTakeOver", "q", "(Landroid/content/Context;Ljava/lang/String;Z)V", "LO7/N;", "parkType", "c", "(Landroid/content/Context;LO7/N;Ljava/lang/String;)V", "f", "LP7/a;", "facility", "h", "(Landroid/content/Context;LP7/a;)V", "d", "e", "g", "LL8/o0;", "takeOverType", "r", "(Landroid/content/Context;LL8/o0;)V", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1935d {
    public static final C1935d a = new C1935d();

    /* JADX INFO: renamed from: w7.d$a */
    /* JADX INFO: compiled from: BrazeLogCustomUtil.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.c.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[e.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[e.h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[e.i.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
            int[] iArr2 = new int[h.values().length];
            try {
                iArr2[h.d.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[h.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[h.f.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[h.g.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            b = iArr2;
            int[] iArr3 = new int[o0.values().length];
            try {
                iArr3[o0.g.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[o0.h.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[o0.i.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[o0.j.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[o0.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[o0.k.ordinal()] = 6;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[o0.l.ordinal()] = 7;
            } catch (NoSuchFieldError unused18) {
            }
            c = iArr3;
        }
    }

    private C1935d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(String str, BrazeUser brazeUser) {
        t.f(brazeUser, "brazeUser");
        BrazeUser.setCustomAttribute$default(brazeUser, "icon_character_nm", str, false, 4, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b(Context context, o0 takeOverType) throws NoWhenBranchMatchedException {
        String str;
        t.f(context, "context");
        t.f(takeOverType, "takeOverType");
        switch (a.c[takeOverType.ordinal()]) {
            case 1:
                str = "TakeOver_DisneyPremierAccess";
                break;
            case 2:
                str = "TakeOver_Entryrequest";
                break;
            case 3:
                str = "TakeOver_PartyGroup";
                break;
            case 4:
                str = "TakeOver_PriorityPass";
                break;
            case 5:
                str = "TakeOver_DisneyMobileOrder";
                break;
            case 6:
                str = "TakeOver_Palpalooza4";
                break;
            case 7:
                str = "TakeOver_S25";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        U u = U.a;
        String str2 = String.format(EnumC1932a.TAKE_OVER_CLICK.getValue(), Arrays.copyOf(new Object[]{str}, 1));
        t.e(str2, "format(...)");
        Braze.Companion.getInstance(context).logCustomEvent(str2);
    }

    public final void c(Context context, N parkType, String facilityCode) {
        t.f(context, "context");
        t.f(facilityCode, "facilityCode");
        if (parkType == null) {
            return;
        }
        String str = parkType.getValue() + "_" + facilityCode + "_ENTRY";
        String str2 = parkType.getValue() + "_ENTRY";
        Braze.Companion companion = Braze.Companion;
        companion.getInstance(context).logCustomEvent(str);
        companion.getInstance(context).logCustomEvent(str2);
    }

    public final void d(Context context, P7.a facility) {
        t.f(context, "context");
        if (facility == null) {
            return;
        }
        String str = facility.getParkType().getValue() + "_" + facility.a4() + "_DPA";
        String str2 = facility.getParkType().getValue() + "_DPA";
        Braze.Companion companion = Braze.Companion;
        companion.getInstance(context).logCustomEvent(str);
        companion.getInstance(context).logCustomEvent(str2);
    }

    public final void e(Context context, P7.a facility) {
        t.f(context, "context");
        if (facility == null) {
            return;
        }
        String str = facility.getParkType().getValue() + "_" + facility.a4() + "_P-PASS";
        String str2 = facility.getParkType().getValue() + "_P-PASS";
        Braze.Companion companion = Braze.Companion;
        companion.getInstance(context).logCustomEvent(str);
        companion.getInstance(context).logCustomEvent(str2);
    }

    public final void f(Context context, N parkType, String facilityCode) {
        t.f(context, "context");
        t.f(facilityCode, "facilityCode");
        if (parkType == null) {
            return;
        }
        String str = parkType.getValue() + "_" + facilityCode + "_RIDE-SHOT";
        String str2 = parkType.getValue() + "_RIDE-SHOT";
        Braze.Companion companion = Braze.Companion;
        companion.getInstance(context).logCustomEvent(str);
        companion.getInstance(context).logCustomEvent(str2);
    }

    public final void g(Context context, P7.a facility) {
        t.f(context, "context");
        if (facility == null) {
            return;
        }
        String str = facility.getParkType().getValue() + "_" + facility.a4() + "_QR";
        String str2 = facility.getParkType().getValue() + "_QR";
        Braze.Companion companion = Braze.Companion;
        companion.getInstance(context).logCustomEvent(str);
        companion.getInstance(context).logCustomEvent(str2);
    }

    public final void h(Context context, P7.a facility) {
        t.f(context, "context");
        if (facility == null) {
            return;
        }
        String str = facility.getParkType().getValue() + "_" + facility.a4() + "_SB-PASS";
        String str2 = facility.getParkType().getValue() + "_SB-PASS";
        Braze.Companion companion = Braze.Companion;
        companion.getInstance(context).logCustomEvent(str);
        companion.getInstance(context).logCustomEvent(str2);
    }

    public final void i(Context context, final String iconCharacterName) throws JSONException {
        t.f(context, "context");
        t.f(iconCharacterName, "iconCharacterName");
        Braze.Companion companion = Braze.Companion;
        Braze companion2 = companion.getInstance(context);
        JSONObject jSONObjectPut = new JSONObject().put("icon_character_nm", iconCharacterName);
        t.e(jSONObjectPut, "put(...)");
        companion2.logCustomEvent("CHG_ICON", new BrazeProperties(jSONObjectPut));
        companion.getInstance(context).getCurrentUser(new IValueCallback() { // from class: w7.c
            public final void onSuccess(Object obj) {
                C1935d.j(iconCharacterName, (BrazeUser) obj);
            }
        });
    }

    public final void k(Context context, EnumC1933b screenName) {
        t.f(context, "context");
        t.f(screenName, "screenName");
        Braze.Companion.getInstance(context).logCustomEvent(screenName.getValue());
    }

    public final void l(Context context, EnumC1933b screenName, String facilityCode) {
        t.f(context, "context");
        t.f(screenName, "screenName");
        t.f(facilityCode, "facilityCode");
        Braze.Companion.getInstance(context).logCustomEvent(screenName.getValue() + "_" + facilityCode);
    }

    public final void m(Context context, h tab) {
        EnumC1933b enumC1933b;
        t.f(context, "context");
        t.f(tab, "tab");
        int i = a.b[tab.ordinal()];
        if (i == 1) {
            enumC1933b = EnumC1933b.PLAY_FILTER;
        } else if (i == 2) {
            enumC1933b = EnumC1933b.EAT_FILTER;
        } else if (i == 3) {
            enumC1933b = EnumC1933b.BUY_FILTER;
        } else if (i != 4) {
            return;
        } else {
            enumC1933b = EnumC1933b.OTHER_FILTER;
        }
        k(context, enumC1933b);
    }

    public final void n(Context context, h tab) {
        EnumC1933b enumC1933b;
        t.f(context, "context");
        t.f(tab, "tab");
        int i = a.b[tab.ordinal()];
        if (i == 1) {
            enumC1933b = EnumC1933b.PLAY_LIST;
        } else if (i == 2) {
            enumC1933b = EnumC1933b.EAT_LIST;
        } else if (i == 3) {
            enumC1933b = EnumC1933b.BUY_LIST;
        } else if (i != 4) {
            return;
        } else {
            enumC1933b = EnumC1933b.OTHER_LIST;
        }
        k(context, enumC1933b);
    }

    public final void o(Context context, Boolean isSelectMode, R0 listType) {
        t.f(context, "context");
        Boolean bool = Boolean.TRUE;
        if (t.a(isSelectMode, bool) && listType == R0.a) {
            k(context, EnumC1933b.PHOTO_SELECT_LIST_PURCHASE);
            return;
        }
        if (t.a(isSelectMode, bool) && listType == R0.b) {
            k(context, EnumC1933b.PHOTO_SELECT_LIST_DOWNLOAD);
            return;
        }
        Boolean bool2 = Boolean.FALSE;
        if (t.a(isSelectMode, bool2) && listType == R0.a) {
            k(context, EnumC1933b.PHOTO_LIST_PURCHASE);
            return;
        }
        if (t.a(isSelectMode, bool2) && listType == R0.b) {
            k(context, EnumC1933b.PHOTO_LIST_DOWNLOAD);
        } else if (listType == R0.c) {
            k(context, EnumC1933b.PHOTO_LIST_NO_CONTENTS);
        }
    }

    public final void p(Context context, e type) {
        EnumC1933b enumC1933b;
        t.f(context, "context");
        t.f(type, "type");
        switch (a.a[type.ordinal()]) {
            case 1:
                enumC1933b = EnumC1933b.RESERVATION_DETAIL_RESTAURANT;
                break;
            case 2:
                enumC1933b = EnumC1933b.RESERVATION_DETAIL_SHOW;
                break;
            case 3:
                enumC1933b = EnumC1933b.RESERVATION_DETAIL_HOTEL;
                break;
            case 4:
                enumC1933b = EnumC1933b.RESERVATION_DETAIL_SHOW_RESTAURANT;
                break;
            case 5:
                enumC1933b = EnumC1933b.RESERVATION_DETAIL_BBQ;
                break;
            case 6:
                enumC1933b = EnumC1933b.RESERVATION_DETAIL_GREETING;
                break;
            case 7:
                enumC1933b = EnumC1933b.RESERVATION_DETAIL_PROGRAM;
                break;
            default:
                return;
        }
        k(context, enumC1933b);
    }

    public final void q(Context context, String analyticsName, boolean isStartFromTakeOver) {
        t.f(context, "context");
        t.f(analyticsName, "analyticsName");
        String value = (isStartFromTakeOver ? EnumC1933b.SPOTLIGHT_DETAIL_FROM_TAKE_OVER : EnumC1933b.SPOTLIGHT_DETAIL_FROM_MY_TAB).getValue();
        U u = U.a;
        String str = String.format(value, Arrays.copyOf(new Object[]{analyticsName}, 1));
        t.e(str, "format(...)");
        Braze.Companion.getInstance(context).logCustomEvent(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void r(Context context, o0 takeOverType) throws NoWhenBranchMatchedException {
        String str;
        t.f(context, "context");
        t.f(takeOverType, "takeOverType");
        switch (a.c[takeOverType.ordinal()]) {
            case 1:
                str = "TakeOver_DisneyPremierAccess";
                break;
            case 2:
                str = "TakeOver_Entryrequest";
                break;
            case 3:
                str = "TakeOver_PartyGroup";
                break;
            case 4:
                str = "TakeOver_PriorityPass";
                break;
            case 5:
                str = "TakeOver_DisneyMobileOrder";
                break;
            case 6:
                str = "TakeOver_Palpalooza4";
                break;
            case 7:
                str = "TakeOver_S25";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        U u = U.a;
        String str2 = String.format(EnumC1933b.TAKE_OVER.getValue(), Arrays.copyOf(new Object[]{str}, 1));
        t.e(str2, "format(...)");
        Braze.Companion.getInstance(context).logCustomEvent(str2);
    }

    public final void s(Context context, int index) {
        EnumC1933b enumC1933b;
        t.f(context, "context");
        if (index == 0) {
            enumC1933b = EnumC1933b.TUTORIAL_1;
        } else if (index == 1) {
            enumC1933b = EnumC1933b.TUTORIAL_2;
        } else if (index == 2) {
            enumC1933b = EnumC1933b.TUTORIAL_3;
        } else if (index != 3) {
            return;
        } else {
            enumC1933b = EnumC1933b.TUTORIAL_4;
        }
        k(context, enumC1933b);
    }
}
