package t30;

import android.content.Context;
import android.view.View;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import r30.DisplayCard;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u000f\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u0004\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007\u001a#\u0010\u0010\u001a\u0004\u0018\u00010\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\n\u001a\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\n\u001a'\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u001a\u001a\u00020\u0000*\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010 \u001a\u00020\u0000*\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b \u0010\u001b\u001a\u0019\u0010!\u001a\u00020\u0000*\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\u001b\u001a\u0015\u0010#\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$\u001a\u0015\u0010'\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010+\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u00040)2\u0006\u0010*\u001a\u00020\u0000¢\u0006\u0004\b+\u0010,\u001a\u001f\u0010.\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u00040)2\u0006\u0010-\u001a\u00020\u0000¢\u0006\u0004\b.\u0010,\u001a\u0011\u0010/\u001a\u00020\u000e*\u00020\u0004¢\u0006\u0004\b/\u00100\u001a\u0011\u00102\u001a\u00020\u000e*\u000201¢\u0006\u0004\b2\u00103\u001a\u0011\u00104\u001a\u00020\u000e*\u000201¢\u0006\u0004\b4\u00103\u001a/\u00107\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020\u00042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00040)2\b\b\u0002\u00106\u001a\u00020\u000eH\u0000¢\u0006\u0004\b7\u00108\u001a\u001d\u0010:\u001a\u00020\u000e*\u0002012\b\b\u0002\u00109\u001a\u00020\u000eH\u0000¢\u0006\u0004\b:\u0010;¨\u0006<"}, d2 = {"", "s", "()Ljava/lang/String;", "q", "Lr30/b;", "card", "l", "(Lr30/b;)Ljava/lang/String;", "cardIconName", "k", "(Ljava/lang/String;)Ljava/lang/String;", "j", "Lg30/b;", "issuer", "", "isDisneyVisa", "m", "(Lg30/b;Ljava/lang/Boolean;)Ljava/lang/String;", "dateString", "g", "h", "inputPattern", "outputPattern", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/View;", "n", "(Landroid/view/View;Lr30/b;)Ljava/lang/String;", "", "r", "(Landroid/view/View;Lr30/b;)Ljava/lang/CharSequence;", "displayCard", "o", "p", "", "c", "(Lr30/b;)V", "", "points", "i", "(D)Ljava/lang/String;", "", "token", "t", "(Ljava/util/List;Ljava/lang/String;)Z", "nickname", "u", "v", "(Lr30/b;)Z", "Lv30/c;", "d", "(Lv30/c;)Z", "e", "list", "prepend", "a", "(Lr30/b;Ljava/util/List;Z)V", "isEmpty", "w", "(Lv30/c;Z)Z", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardHelper.kt\ncom/disney/wdpro/paymentsui/utils/CardHelperKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,281:1\n1#2:282\n1761#3,3:283\n1761#3,3:286\n774#3:289\n865#3,2:290\n774#3:292\n865#3,2:293\n*S KotlinDebug\n*F\n+ 1 CardHelper.kt\ncom/disney/wdpro/paymentsui/utils/CardHelperKt\n*L\n216#1:283,3\n220#1:286,3\n228#1:289\n228#1:290,2\n234#1:292\n234#1:293,2\n*E\n"})
public final class d {

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[g30.b.values().length];
            try {
                iArr[g30.b.AMX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g30.b.MAS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g30.b.DNN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g30.b.VIS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[g30.b.DIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[g30.b.JCB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[g30.b.CUP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void a(DisplayCard displayCard, List<DisplayCard> list, boolean z) {
        Object next;
        Intrinsics.checkNotNullParameter(displayCard, "card");
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DisplayCard) next).getDetails().o(), displayCard.getDetails().o()));
        DisplayCard displayCard2 = (DisplayCard) next;
        if (displayCard2 == null) {
            if (z) {
                list.add(0, displayCard);
                return;
            } else {
                list.add(displayCard);
                return;
            }
        }
        if (!z) {
            list.set(list.indexOf(displayCard2), displayCard);
        } else {
            list.remove(list.indexOf(displayCard2));
            list.add(0, displayCard);
        }
    }

    public static /* synthetic */ void b(DisplayCard displayCard, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        a(displayCard, list, z);
    }

    public static final void c(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "card");
        com.disney.wdpro.payments.models.c details = displayCard.getDetails();
        details.i(displayCard.getIssuer());
        details.J(displayCard.getDisplayNumber());
        if (displayCard.getDetails().f()) {
            details.g0(false);
            details.j(true);
            details.b0(e.INSTANCE.q());
        } else if (displayCard.getIsCardOnFile()) {
            details.g0(true);
        }
    }

    public static final boolean d(v30.c cVar) {
        int size;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        List list = (List) cVar.I0().getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((DisplayCard) obj).getDetails().e() == g30.a.CREDIT_CARD) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        return size >= e.INSTANCE.x().b();
    }

    public static final boolean e(v30.c cVar) {
        int size;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        List list = (List) cVar.I0().getValue();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((DisplayCard) obj).getDetails().e() == g30.a.GIFT_CARD) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        return size >= e.INSTANCE.x().m();
    }

    private static final String f(String str, String str2, String str3) {
        try {
            Date date = new SimpleDateFormat(str2, Locale.getDefault()).parse(str);
            String str4 = date != null ? new SimpleDateFormat(str3, Locale.getDefault()).format(date) : null;
            return str4 == null ? "" : str4;
        } catch (ParseException unused) {
            return "";
        }
    }

    public static final String g(String str) {
        Intrinsics.checkNotNullParameter(str, "dateString");
        return f(str, "MMyy", "MM/yyyy");
    }

    public static final String h(String str) {
        Intrinsics.checkNotNullParameter(str, "dateString");
        return f(str, "MMyy", "MM/yy");
    }

    public static final String i(double d) {
        String str = new DecimalFormat("0.##").format(d);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final String j(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "card");
        g30.b issuer = displayCard.getIssuer();
        switch (issuer == null ? -1 : a.$EnumSwitchMapping$0[issuer.ordinal()]) {
            case MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE /* 1 */:
                return "payment_credit_card_amex";
            case 2:
                return "payment_mastercard";
            case ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION /* 3 */:
                return "payment_discover_card";
            case 4:
                return displayCard.getIsDisneyVisa() ? "payment_save_dvic_header" : "payment_visa_card";
            case 5:
                return "payment_diners_club_card";
            case 6:
                return "payment_jcb_card";
            case 7:
                return "payment_credit_china_union_pay";
            default:
                return null;
        }
    }

    public static final String k(String str) {
        Intrinsics.checkNotNullParameter(str, "cardIconName");
        return e.INSTANCE.y(str, "m");
    }

    public static final String l(DisplayCard displayCard) {
        String lowerCase;
        String strName;
        String strName2;
        Intrinsics.checkNotNullParameter(displayCard, "card");
        g30.b issuer = displayCard.getIssuer();
        Map<String, String> mapM = e.INSTANCE.m("m");
        String lowerCase2 = null;
        if (issuer == null || (strName2 = issuer.name()) == null) {
            lowerCase = null;
        } else {
            lowerCase = strName2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (Intrinsics.areEqual(lowerCase, "vis")) {
            return displayCard.getIsDisneyVisa() ? mapM.get("dvis") : mapM.get("vis");
        }
        if (issuer != null && (strName = issuer.name()) != null) {
            lowerCase2 = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        }
        return mapM.get(lowerCase2);
    }

    public static final String m(g30.b bVar, Boolean bool) {
        switch (bVar == null ? -1 : a.$EnumSwitchMapping$0[bVar.ordinal()]) {
            case MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE /* 1 */:
                return "payment_credit_card_amex";
            case 2:
                return "payment_mastercard";
            case ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION /* 3 */:
                return "payment_discover_card";
            case 4:
                return Intrinsics.areEqual(bool, Boolean.TRUE) ? "payment_save_dvic_header" : "payment_visa_card";
            case 5:
                return "payment_diners_club_card";
            case 6:
                return "payment_jcb_card";
            case 7:
                return "payment_credit_china_union_pay";
            default:
                return null;
        }
    }

    public static final String n(View view, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(displayCard, "card");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return f0.d(context, "payment_token_credit_card_prefix") + " " + StringsKt.takeLast(displayCard.getDisplayNumber(), 4);
    }

    public static final String o(View view, DisplayCard displayCard) {
        String strG;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strN = n(view, displayCard);
        String strQ = displayCard.getDetails().q();
        if (strQ == null || (strG = g(strQ)) == null) {
            strG = "";
        }
        return f0.e(context, "payment_item_wallet_card_tokenized_number_plus_expiry_date", strN, strG);
    }

    public static final String p(View view, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        k70.d dVar = new k70.d(view.getContext());
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        dVar.e(f0.d(context, "payment_ending_in"));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s", Arrays.copyOf(new Object[]{StringsKt.takeLast(displayCard.getDisplayNumber(), 4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String strReplace = new Regex("[0-9](?!$)").replace(str, "$0 ");
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        dVar.e(StringsKt.replace$default(strReplace, "0", f0.d(context2, "payment_zero"), false, 4, (Object) null));
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        dVar.e(f0.d(context3, "payment_accessibility_expiration"));
        String strQ = displayCard.getDetails().q();
        dVar.e(strQ != null ? g(strQ) : null);
        String string = dVar.toString();
        Intrinsics.checkNotNullExpressionValue(string, "with(...)");
        return string;
    }

    public static final String q() {
        return e.INSTANCE.m("m").get("GIFT_CARD");
    }

    public static final CharSequence r(View view, DisplayCard displayCard) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(displayCard, "card");
        String strJ = j(displayCard);
        if (strJ == null) {
            return "";
        }
        if (Intrinsics.areEqual(strJ, "payment_save_dvic_header")) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            strReplace$default = f0.j(context, strJ, new Object[0]);
        } else {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String strD = f0.d(context2, strJ);
            Context context3 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            strReplace$default = StringsKt.replace$default(strD, f0.d(context3, "payment_card_prefix_with_whitespace"), "", false, 4, (Object) null);
        }
        return strReplace$default != null ? strReplace$default : "";
    }

    public static final String s() {
        return e.INSTANCE.m("m").get("REWARDS_CARD");
    }

    public static final boolean t(List<DisplayCard> list, String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "token");
        List<DisplayCard> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((DisplayCard) it.next()).getDetails().o(), str)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean u(List<DisplayCard> list, String str) {
        String lowerCase;
        String strR;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "nickname");
        List<DisplayCard> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            com.disney.wdpro.payments.models.c details = ((DisplayCard) it.next()).getDetails();
            if (details == null || (strR = details.r()) == null) {
                lowerCase = null;
            } else {
                lowerCase = strR.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            String lowerCase2 = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, lowerCase2)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean v(DisplayCard displayCard) {
        String strTake;
        String strQ;
        String strTakeLast;
        String strQ2;
        Intrinsics.checkNotNullParameter(displayCard, "<this>");
        e eVar = e.INSTANCE;
        com.disney.wdpro.payments.models.c details = displayCard.getDetails();
        String str = "00";
        if (details == null || (strQ2 = details.q()) == null || (strTake = StringsKt.take(strQ2, 2)) == null) {
            strTake = "00";
        }
        com.disney.wdpro.payments.models.c details2 = displayCard.getDetails();
        if (details2 != null && (strQ = details2.q()) != null && (strTakeLast = StringsKt.takeLast(strQ, 2)) != null) {
            str = strTakeLast;
        }
        return !eVar.x0(strTake, str);
    }

    public static final boolean w(v30.c cVar, boolean z) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        if (cVar.g0().isEmpty() == z && j.f(cVar.F0(), g30.b.SV) > 0 && e.INSTANCE.x().p()) {
            return true;
        }
        return j.f(cVar.F0(), g30.b.GC) > 0 && e.INSTANCE.x().l();
    }

    public static /* synthetic */ boolean x(v30.c cVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return w(cVar, z);
    }
}
