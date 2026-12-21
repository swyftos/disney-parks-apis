package p243s7;

import K8.p0;
import L7.N;
import R9.R0;
import android.content.Context;
import com.braze.Braze;
import com.braze.BrazeUser;
import com.braze.events.IValueCallback;
import com.braze.models.outgoing.BrazeProperties;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.U;
import p246sa.e;
import p246sa.h;

/* JADX INFO: renamed from: s7.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BrazeLogCustomUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010#\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u001f¢\u0006\u0004\b'\u0010(J'\u0010+\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b+\u0010,J'\u0010-\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b-\u0010,J\u001f\u00100\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b2\u00101J\u001f\u00103\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b3\u00101J\u001f\u00104\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b4\u00101J\u001d\u00107\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u001d\u00109\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00106\u001a\u000205¢\u0006\u0004\b9\u00108¨\u0006:"}, d2 = {"Ls7/d;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ls7/b;", "screenName", "Lza/G;", "k", "(Landroid/content/Context;Ls7/b;)V", "", "facilityCode", "l", "(Landroid/content/Context;Ls7/b;Ljava/lang/String;)V", "Lsa/e;", "type", "p", "(Landroid/content/Context;Lsa/e;)V", "Lsa/h;", "tab", "n", "(Landroid/content/Context;Lsa/h;)V", "m", "iconCharacterName", "i", "(Landroid/content/Context;Ljava/lang/String;)V", "", "index", "s", "(Landroid/content/Context;I)V", "", "isSelectMode", "LR9/R0;", "listType", "o", "(Landroid/content/Context;Ljava/lang/Boolean;LR9/R0;)V", "analyticsName", "isStartFromTakeOver", "q", "(Landroid/content/Context;Ljava/lang/String;Z)V", "LL7/N;", "parkType", "c", "(Landroid/content/Context;LL7/N;Ljava/lang/String;)V", "f", "LM7/a;", "facility", "h", "(Landroid/content/Context;LM7/a;)V", "d", "e", "g", "LK8/p0;", "takeOverType", "r", "(Landroid/content/Context;LK8/p0;)V", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4877d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4877d f51552a = new C4877d();

    /* JADX INFO: renamed from: s7.d$a */
    /* JADX INFO: compiled from: BrazeLogCustomUtil.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f51554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f51555c;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.RESTAURANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.SHOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.HOTEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.SHOW_RESTAURANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[e.BBQ.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[e.GREETING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[e.PROGRAM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f51553a = iArr;
            int[] iArr2 = new int[h.values().length];
            try {
                iArr2[h.f51667d.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[h.f51668e.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[h.f51669f.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[h.f51670g.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            f51554b = iArr2;
            int[] iArr3 = new int[p0.values().length];
            try {
                iArr3[p0.PREMIER_ACCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[p0.ENTRY_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[p0.EXPERIENCE_SHARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[p0.PRIORITY_PASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[p0.DISNEY_MOBILE_ORDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[p0.PALPALOOZA.ordinal()] = 6;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[p0.TDS25.ordinal()] = 7;
            } catch (NoSuchFieldError unused18) {
            }
            f51555c = iArr3;
        }
    }

    private C4877d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(String str, BrazeUser brazeUser) {
        C4448t.f(brazeUser, "brazeUser");
        BrazeUser.setCustomAttribute$default(brazeUser, "icon_character_nm", str, false, 4, null);
    }

    public final void b(Context context, p0 takeOverType) {
        String str;
        C4448t.f(context, "context");
        C4448t.f(takeOverType, "takeOverType");
        switch (a.f51555c[takeOverType.ordinal()]) {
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
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "TakeOver_Palpalooza4";
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "TakeOver_S25";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        U u10 = U.f47262a;
        String str2 = String.format(EnumC4874a.TAKE_OVER_CLICK.getValue(), Arrays.copyOf(new Object[]{str}, 1));
        C4448t.e(str2, "format(...)");
        Braze.INSTANCE.getInstance(context).logCustomEvent(str2);
    }

    public final void c(Context context, N parkType, String facilityCode) {
        C4448t.f(context, "context");
        C4448t.f(facilityCode, "facilityCode");
        if (parkType == null) {
            return;
        }
        String str = parkType.getValue() + "_" + facilityCode + "_ENTRY";
        String str2 = parkType.getValue() + "_ENTRY";
        Braze.Companion companion = Braze.INSTANCE;
        companion.getInstance(context).logCustomEvent(str);
        companion.getInstance(context).logCustomEvent(str2);
    }

    public final void d(Context context, M7.a facility) {
        C4448t.f(context, "context");
        if (facility == null) {
            return;
        }
        String str = facility.getParkType().getValue() + "_" + facility.a4() + "_DPA";
        String str2 = facility.getParkType().getValue() + "_DPA";
        Braze.Companion companion = Braze.INSTANCE;
        companion.getInstance(context).logCustomEvent(str);
        companion.getInstance(context).logCustomEvent(str2);
    }

    public final void e(Context context, M7.a facility) {
        C4448t.f(context, "context");
        if (facility == null) {
            return;
        }
        String str = facility.getParkType().getValue() + "_" + facility.a4() + "_P-PASS";
        String str2 = facility.getParkType().getValue() + "_P-PASS";
        Braze.Companion companion = Braze.INSTANCE;
        companion.getInstance(context).logCustomEvent(str);
        companion.getInstance(context).logCustomEvent(str2);
    }

    public final void f(Context context, N parkType, String facilityCode) {
        C4448t.f(context, "context");
        C4448t.f(facilityCode, "facilityCode");
        if (parkType == null) {
            return;
        }
        String str = parkType.getValue() + "_" + facilityCode + "_RIDE-SHOT";
        String str2 = parkType.getValue() + "_RIDE-SHOT";
        Braze.Companion companion = Braze.INSTANCE;
        companion.getInstance(context).logCustomEvent(str);
        companion.getInstance(context).logCustomEvent(str2);
    }

    public final void g(Context context, M7.a facility) {
        C4448t.f(context, "context");
        if (facility == null) {
            return;
        }
        String str = facility.getParkType().getValue() + "_" + facility.a4() + "_QR";
        String str2 = facility.getParkType().getValue() + "_QR";
        Braze.Companion companion = Braze.INSTANCE;
        companion.getInstance(context).logCustomEvent(str);
        companion.getInstance(context).logCustomEvent(str2);
    }

    public final void h(Context context, M7.a facility) {
        C4448t.f(context, "context");
        if (facility == null) {
            return;
        }
        String str = facility.getParkType().getValue() + "_" + facility.a4() + "_SB-PASS";
        String str2 = facility.getParkType().getValue() + "_SB-PASS";
        Braze.Companion companion = Braze.INSTANCE;
        companion.getInstance(context).logCustomEvent(str);
        companion.getInstance(context).logCustomEvent(str2);
    }

    public final void i(Context context, final String iconCharacterName) throws JSONException {
        C4448t.f(context, "context");
        C4448t.f(iconCharacterName, "iconCharacterName");
        Braze.Companion companion = Braze.INSTANCE;
        Braze companion2 = companion.getInstance(context);
        JSONObject jSONObjectPut = new JSONObject().put("icon_character_nm", iconCharacterName);
        C4448t.e(jSONObjectPut, "put(...)");
        companion2.logCustomEvent("CHG_ICON", new BrazeProperties(jSONObjectPut));
        companion.getInstance(context).getCurrentUser(new IValueCallback() { // from class: s7.c
            @Override // com.braze.events.IValueCallback
            public final void onSuccess(Object obj) {
                C4877d.j(iconCharacterName, (BrazeUser) obj);
            }
        });
    }

    public final void k(Context context, EnumC4875b screenName) {
        C4448t.f(context, "context");
        C4448t.f(screenName, "screenName");
        Braze.INSTANCE.getInstance(context).logCustomEvent(screenName.getValue());
    }

    public final void l(Context context, EnumC4875b screenName, String facilityCode) {
        C4448t.f(context, "context");
        C4448t.f(screenName, "screenName");
        C4448t.f(facilityCode, "facilityCode");
        Braze.INSTANCE.getInstance(context).logCustomEvent(screenName.getValue() + "_" + facilityCode);
    }

    public final void m(Context context, h tab) {
        EnumC4875b enumC4875b;
        C4448t.f(context, "context");
        C4448t.f(tab, "tab");
        int i10 = a.f51554b[tab.ordinal()];
        if (i10 == 1) {
            enumC4875b = EnumC4875b.PLAY_FILTER;
        } else if (i10 == 2) {
            enumC4875b = EnumC4875b.EAT_FILTER;
        } else if (i10 == 3) {
            enumC4875b = EnumC4875b.BUY_FILTER;
        } else if (i10 != 4) {
            return;
        } else {
            enumC4875b = EnumC4875b.OTHER_FILTER;
        }
        k(context, enumC4875b);
    }

    public final void n(Context context, h tab) {
        EnumC4875b enumC4875b;
        C4448t.f(context, "context");
        C4448t.f(tab, "tab");
        int i10 = a.f51554b[tab.ordinal()];
        if (i10 == 1) {
            enumC4875b = EnumC4875b.PLAY_LIST;
        } else if (i10 == 2) {
            enumC4875b = EnumC4875b.EAT_LIST;
        } else if (i10 == 3) {
            enumC4875b = EnumC4875b.BUY_LIST;
        } else if (i10 != 4) {
            return;
        } else {
            enumC4875b = EnumC4875b.OTHER_LIST;
        }
        k(context, enumC4875b);
    }

    public final void o(Context context, Boolean isSelectMode, R0 listType) {
        C4448t.f(context, "context");
        Boolean bool = Boolean.TRUE;
        if (C4448t.a(isSelectMode, bool) && listType == R0.PURCHASE) {
            k(context, EnumC4875b.PHOTO_SELECT_LIST_PURCHASE);
            return;
        }
        if (C4448t.a(isSelectMode, bool) && listType == R0.DOWNLOAD) {
            k(context, EnumC4875b.PHOTO_SELECT_LIST_DOWNLOAD);
            return;
        }
        Boolean bool2 = Boolean.FALSE;
        if (C4448t.a(isSelectMode, bool2) && listType == R0.PURCHASE) {
            k(context, EnumC4875b.PHOTO_LIST_PURCHASE);
            return;
        }
        if (C4448t.a(isSelectMode, bool2) && listType == R0.DOWNLOAD) {
            k(context, EnumC4875b.PHOTO_LIST_DOWNLOAD);
        } else if (listType == R0.EMPTY) {
            k(context, EnumC4875b.PHOTO_LIST_NO_CONTENTS);
        }
    }

    public final void p(Context context, e type) {
        EnumC4875b enumC4875b;
        C4448t.f(context, "context");
        C4448t.f(type, "type");
        switch (a.f51553a[type.ordinal()]) {
            case 1:
                enumC4875b = EnumC4875b.RESERVATION_DETAIL_RESTAURANT;
                break;
            case 2:
                enumC4875b = EnumC4875b.RESERVATION_DETAIL_SHOW;
                break;
            case 3:
                enumC4875b = EnumC4875b.RESERVATION_DETAIL_HOTEL;
                break;
            case 4:
                enumC4875b = EnumC4875b.RESERVATION_DETAIL_SHOW_RESTAURANT;
                break;
            case 5:
                enumC4875b = EnumC4875b.RESERVATION_DETAIL_BBQ;
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                enumC4875b = EnumC4875b.RESERVATION_DETAIL_GREETING;
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                enumC4875b = EnumC4875b.RESERVATION_DETAIL_PROGRAM;
                break;
            default:
                return;
        }
        k(context, enumC4875b);
    }

    public final void q(Context context, String analyticsName, boolean isStartFromTakeOver) {
        C4448t.f(context, "context");
        C4448t.f(analyticsName, "analyticsName");
        String value = (isStartFromTakeOver ? EnumC4875b.SPOTLIGHT_DETAIL_FROM_TAKE_OVER : EnumC4875b.SPOTLIGHT_DETAIL_FROM_MY_TAB).getValue();
        U u10 = U.f47262a;
        String str = String.format(value, Arrays.copyOf(new Object[]{analyticsName}, 1));
        C4448t.e(str, "format(...)");
        Braze.INSTANCE.getInstance(context).logCustomEvent(str);
    }

    public final void r(Context context, p0 takeOverType) {
        String str;
        C4448t.f(context, "context");
        C4448t.f(takeOverType, "takeOverType");
        switch (a.f51555c[takeOverType.ordinal()]) {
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
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "TakeOver_Palpalooza4";
                break;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "TakeOver_S25";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        U u10 = U.f47262a;
        String str2 = String.format(EnumC4875b.TAKE_OVER.getValue(), Arrays.copyOf(new Object[]{str}, 1));
        C4448t.e(str2, "format(...)");
        Braze.INSTANCE.getInstance(context).logCustomEvent(str2);
    }

    public final void s(Context context, int index) {
        EnumC4875b enumC4875b;
        C4448t.f(context, "context");
        if (index == 0) {
            enumC4875b = EnumC4875b.TUTORIAL_1;
        } else if (index == 1) {
            enumC4875b = EnumC4875b.TUTORIAL_2;
        } else if (index == 2) {
            enumC4875b = EnumC4875b.TUTORIAL_3;
        } else if (index != 3) {
            return;
        } else {
            enumC4875b = EnumC4875b.TUTORIAL_4;
        }
        k(context, enumC4875b);
    }
}
