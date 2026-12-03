package U7;

import O7.E0;
import O7.L;
import O7.k;
import Ua.s;
import android.content.Context;
import android.text.Spanned;
import io.realm.W;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Actor;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2;
import jp.tokyodisneyresort.portalapp.domain.data.CharacterSpecify;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingHour;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingSchedule;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: GreetingExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\f\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u0005*\u00020\b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\u0001*\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0013\u001a\u00020\u0005*\u00020\r2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0015\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016\u001a%\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010\u001e\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a-\u0010 \u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b \u0010!\u001a%\u0010#\u001a\u0004\u0018\u00010\r*\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b#\u0010$\u001a%\u0010%\u001a\u0004\u0018\u00010\r*\u00020\"2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b%\u0010$\u001a!\u0010&\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b&\u0010'\u001a!\u0010(\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b(\u0010'\u001a#\u0010)\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b)\u0010'\"\u001b\u0010-\u001a\b\u0012\u0004\u0012\u00020\r0**\u00020\u00008F¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0015\u00100\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b.\u0010/\"\u0017\u00103\u001a\u0004\u0018\u00010\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b1\u00102\"\u001b\u00105\u001a\b\u0012\u0004\u0012\u00020\u00050**\u00020\u00008F¢\u0006\u0006\u001a\u0004\b4\u0010,¨\u00066"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "", "shouldShowCondition", "Ljava/util/Date;", "targetDate", "", "i", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;ZLjava/util/Date;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingHour;", "Landroid/content/Context;", "context", "c", "(Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingHour;Landroid/content/Context;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingV5;", "w", "(Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingV5;)Z", "Landroid/text/Spanned;", "f", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;Landroid/content/Context;ZLjava/util/Date;)Landroid/text/Spanned;", "d", "(Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingV5;Landroid/content/Context;)Ljava/lang/String;", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;Landroid/content/Context;)Ljava/lang/String;", "", "u", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;ZLjava/util/Date;)Ljava/lang/Integer;", "Lg8/a;", "openState", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;Lg8/a;)Ljava/util/Date;", "x", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;Z)Z", "k", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;Landroid/content/Context;ZLjava/util/Date;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;", "n", "(Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;ZLjava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingV5;", "p", "r", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;Landroid/content/Context;Z)Ljava/lang/String;", "s", "h", "", "q", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;)Ljava/util/List;", "parkInOperatings", "m", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;)Z", "hasFacilityStatusMessage", "t", "(Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;)Ljava/lang/String;", "substituteMessage", "b", "characterNames", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class I {

    /* JADX INFO: compiled from: GreetingExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[k.values().length];
            try {
                iArr[k.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[k.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[k.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[k.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
            int[] iArr2 = new int[E0.values().length];
            try {
                iArr2[E0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[E0.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((GreetingOperatingHour) t).bn(), ((GreetingOperatingHour) t2).bn());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((GreetingOperatingHour) t).bn(), ((GreetingOperatingHour) t2).bn());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((GreetingOperatingV5) t).fn(), ((GreetingOperatingV5) t2).fn());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Integer.valueOf(((Actor) t).Zm()), Integer.valueOf(((Actor) t2).Zm()));
        }
    }

    public static final Date a(Greeting greeting, g8.a openState) {
        W wBn;
        List listT0;
        GreetingOperatingHour greetingOperatingHour;
        W wFn;
        Object next;
        C1346t.f(greeting, "<this>");
        C1346t.f(openState, "openState");
        if (!C1952v.m(greeting, openState)) {
            GreetingSchedule greetingScheduleIn = greeting.in();
            if (greetingScheduleIn == null || (wBn = greetingScheduleIn.bn()) == null || (listT0 = C1321q.T0(wBn, new b())) == null || (greetingOperatingHour = (GreetingOperatingHour) C1321q.n0(listT0)) == null) {
                return null;
            }
            return greetingOperatingHour.bn();
        }
        GreetingConditionV5 greetingConditionV5Bn = greeting.bn();
        if (greetingConditionV5Bn != null && (wFn = greetingConditionV5Bn.fn()) != null) {
            Iterator it = wFn.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Date dateFn = ((GreetingOperatingV5) next).fn();
                    do {
                        Object next2 = it.next();
                        Date dateFn2 = ((GreetingOperatingV5) next2).fn();
                        if (dateFn.compareTo(dateFn2) > 0) {
                            next = next2;
                            dateFn = dateFn2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            GreetingOperatingV5 greetingOperatingV5 = (GreetingOperatingV5) next;
            if (greetingOperatingV5 != null) {
                return greetingOperatingV5.fn();
            }
        }
        return null;
    }

    public static final List<String> b(Greeting greeting) {
        W wZm;
        List listT0;
        C1346t.f(greeting, "<this>");
        String strT = t(greeting);
        if (strT != null) {
            return C1321q.e(strT);
        }
        CharacterSpecify characterSpecifyAn = greeting.an();
        if (characterSpecifyAn == null || (wZm = characterSpecifyAn.Zm()) == null || (listT0 = C1321q.T0(wZm, new e())) == null) {
            return C1321q.k();
        }
        ArrayList arrayList = new ArrayList(C1321q.v(listT0, 10));
        Iterator it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(((Actor) it.next()).getName());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0023  */
    public static final String c(GreetingOperatingHour greetingOperatingHour, Context context) {
        String strA;
        C1346t.f(greetingOperatingHour, "<this>");
        C1346t.f(context, "context");
        Date dateBn = greetingOperatingHour.bn();
        String str = "";
        if (dateBn != null) {
            String string = context.getString(R.string.label_time);
            C1346t.e(string, "getString(...)");
            strA = M.a(dateBn, string);
            if (strA == null) {
                strA = "";
            }
        } else {
            strA = "";
        }
        Date dateZm = greetingOperatingHour.Zm();
        if (dateZm != null) {
            String string2 = context.getString(R.string.label_time);
            C1346t.e(string2, "getString(...)");
            String strA2 = M.a(dateZm, string2);
            if (strA2 != null) {
                str = strA2;
            }
        }
        if (greetingOperatingHour.dn()) {
            return context.getString(R.string.label_operating_time_sunset, strA);
        }
        if (greetingOperatingHour.bn() == null && greetingOperatingHour.Zm() == null) {
            return null;
        }
        return context.getString(R.string.label_operating_time, strA, str);
    }

    public static final String d(GreetingOperatingV5 greetingOperatingV5, Context context) {
        C1346t.f(greetingOperatingV5, "<this>");
        C1346t.f(context, "context");
        if (greetingOperatingV5.gn()) {
            String string = context.getString(R.string.end_time_sunset);
            C1346t.e(string, "getString(...)");
            return string;
        }
        Date dateZm = greetingOperatingV5.Zm();
        String string2 = context.getString(R.string.label_time);
        C1346t.e(string2, "getString(...)");
        return M.a(dateZm, string2);
    }

    public static final String e(Greeting greeting, Context context) {
        W wBn;
        C1346t.f(greeting, "<this>");
        C1346t.f(context, "context");
        String string = context.getString(R.string.label_operation_time_separator);
        C1346t.e(string, "getString(...)");
        GreetingSchedule greetingScheduleIn = greeting.in();
        if (greetingScheduleIn == null || (wBn = greetingScheduleIn.bn()) == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : wBn) {
            if (((GreetingOperatingHour) obj).bn() != null) {
                arrayList.add(obj);
            }
        }
        List<GreetingOperatingHour> listT0 = C1321q.T0(arrayList, new c());
        if (listT0 == null) {
            return "";
        }
        ArrayList arrayList2 = new ArrayList();
        for (GreetingOperatingHour greetingOperatingHour : listT0) {
            C1346t.c(greetingOperatingHour);
            String strC = c(greetingOperatingHour, context);
            if (strC != null) {
                arrayList2.add(strC);
            }
        }
        String strV0 = C1321q.v0(arrayList2, string, null, null, 0, null, null, 62, null);
        return strV0 != null ? strV0 : "";
    }

    public static final Spanned f(Greeting greeting, Context context, boolean z, Date targetDate) {
        Integer numU;
        C1346t.f(greeting, "<this>");
        C1346t.f(context, "context");
        C1346t.f(targetDate, "targetDate");
        if (m(greeting) || (numU = u(greeting, z, targetDate)) == null) {
            return null;
        }
        String string = context.getString(R.string.label_stand_by_time, Integer.valueOf(numU.intValue()));
        C1346t.e(string, "getString(...)");
        return l0.b.a(string, 63);
    }

    public static /* synthetic */ Spanned g(Greeting greeting, Context context, boolean z, Date date, int i, Object obj) {
        if ((i & 4) != 0) {
            date = new Date();
        }
        return f(greeting, context, z, date);
    }

    public static final String h(Greeting greeting, Context context, boolean z) {
        C1346t.f(greeting, "<this>");
        C1346t.f(context, "context");
        GreetingConditionV5 greetingConditionV5Bn = greeting.bn();
        if (greetingConditionV5Bn != null && !m(greeting)) {
            GreetingOperatingV5 greetingOperatingV5O = o(greetingConditionV5Bn, z, null, 2, null);
            if ((greetingOperatingV5O != null ? greetingOperatingV5O.an() : null) == L.c) {
                E0 e0Hn = greetingConditionV5Bn.hn();
                int i = e0Hn == null ? -1 : a.b[e0Hn.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        return null;
                    }
                    return context.getString(R.string.label_card_stand_by_time_fixed_at_attraction);
                }
                Integer numGn = greetingConditionV5Bn.gn();
                if (numGn != null) {
                    return context.getString(R.string.label_fastpass_select_attraction_waiting_time, Integer.valueOf(numGn.intValue()));
                }
            }
        }
        return null;
    }

    public static final String i(Greeting greeting, boolean z, Date targetDate) {
        GreetingOperatingV5 greetingOperatingV5P;
        C1346t.f(greeting, "<this>");
        C1346t.f(targetDate, "targetDate");
        if (!z) {
            return null;
        }
        if (m(greeting)) {
            GreetingConditionV5 greetingConditionV5Bn = greeting.bn();
            if (greetingConditionV5Bn != null) {
                return greetingConditionV5Bn.dn();
            }
            return null;
        }
        GreetingConditionV5 greetingConditionV5Bn2 = greeting.bn();
        if (greetingConditionV5Bn2 == null || (greetingOperatingV5P = p(greetingConditionV5Bn2, z, targetDate)) == null) {
            return null;
        }
        return greetingOperatingV5P.bn();
    }

    public static /* synthetic */ String j(Greeting greeting, boolean z, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        return i(greeting, z, date);
    }

    public static final String k(Greeting greeting, Context context, boolean z, Date targetDate) {
        C1346t.f(greeting, "<this>");
        C1346t.f(context, "context");
        C1346t.f(targetDate, "targetDate");
        GreetingConditionV5 greetingConditionV5Bn = greeting.bn();
        GreetingOperatingV5 greetingOperatingV5N = greetingConditionV5Bn != null ? n(greetingConditionV5Bn, z, targetDate) : null;
        if (z && greetingConditionV5Bn != null) {
            if (m(greeting)) {
                return greetingConditionV5Bn.dn();
            }
            if ((greetingOperatingV5N != null ? greetingOperatingV5N.an() : null) == L.c && greetingConditionV5Bn.hn() == E0.c) {
                return context.getString(R.string.label_details_stand_by_time_fixed_at_venue);
            }
        }
        return null;
    }

    public static /* synthetic */ String l(Greeting greeting, Context context, boolean z, Date date, int i, Object obj) {
        if ((i & 4) != 0) {
            date = new Date();
        }
        return k(greeting, context, z, date);
    }

    public static final boolean m(Greeting greeting) {
        C1346t.f(greeting, "<this>");
        GreetingConditionV5 greetingConditionV5Bn = greeting.bn();
        String strDn = greetingConditionV5Bn != null ? greetingConditionV5Bn.dn() : null;
        return !(strDn == null || s.i0(strDn));
    }

    public static final GreetingOperatingV5 n(GreetingConditionV5 greetingConditionV5, boolean z, Date targetDate) {
        C1346t.f(greetingConditionV5, "<this>");
        C1346t.f(targetDate, "targetDate");
        Object next = null;
        if (!z) {
            return null;
        }
        W wFn = greetingConditionV5.fn();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wFn) {
            GreetingOperatingV5 greetingOperatingV5 = (GreetingOperatingV5) obj;
            if (greetingOperatingV5.Zm().after(targetDate) || (targetDate.after(greetingOperatingV5.fn()) && greetingOperatingV5.gn())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((GreetingOperatingV5) obj2).an() != L.d) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Date dateFn = ((GreetingOperatingV5) next).fn();
                do {
                    Object next2 = it.next();
                    Date dateFn2 = ((GreetingOperatingV5) next2).fn();
                    if (dateFn.compareTo(dateFn2) > 0) {
                        next = next2;
                        dateFn = dateFn2;
                    }
                } while (it.hasNext());
            }
        }
        return (GreetingOperatingV5) next;
    }

    public static /* synthetic */ GreetingOperatingV5 o(GreetingConditionV5 greetingConditionV5, boolean z, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        return n(greetingConditionV5, z, date);
    }

    public static final GreetingOperatingV5 p(GreetingConditionV5 greetingConditionV5, boolean z, Date targetDate) {
        C1346t.f(greetingConditionV5, "<this>");
        C1346t.f(targetDate, "targetDate");
        Object next = null;
        if (!z) {
            return null;
        }
        W wFn = greetingConditionV5.fn();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wFn) {
            GreetingOperatingV5 greetingOperatingV5 = (GreetingOperatingV5) obj;
            if (greetingOperatingV5.Zm().after(targetDate) || (targetDate.after(greetingOperatingV5.fn()) && greetingOperatingV5.gn())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Date dateFn = ((GreetingOperatingV5) next).fn();
                do {
                    Object next2 = it.next();
                    Date dateFn2 = ((GreetingOperatingV5) next2).fn();
                    if (dateFn.compareTo(dateFn2) > 0) {
                        next = next2;
                        dateFn = dateFn2;
                    }
                } while (it.hasNext());
            }
        }
        return (GreetingOperatingV5) next;
    }

    public static final List<GreetingOperatingV5> q(Greeting greeting) {
        W wFn;
        List<GreetingOperatingV5> listT0;
        C1346t.f(greeting, "<this>");
        if (m(greeting)) {
            return C1321q.k();
        }
        GreetingConditionV5 greetingConditionV5Bn = greeting.bn();
        return (greetingConditionV5Bn == null || (wFn = greetingConditionV5Bn.fn()) == null || (listT0 = C1321q.T0(wFn, new d())) == null) ? C1321q.k() : listT0;
    }

    public static final String r(Greeting greeting, Context context, boolean z) {
        String strAn;
        CameramanConditionV2 cameramanConditionV2Zm;
        C1346t.f(greeting, "<this>");
        C1346t.f(context, "context");
        if (!z) {
            String string = context.getString(R.string.label_snap_photo_status_available);
            C1346t.c(string);
            return string;
        }
        GreetingConditionV5 greetingConditionV5Bn = greeting.bn();
        CameramanOperatingV2 cameramanOperatingV2B = (greetingConditionV5Bn == null || (cameramanConditionV2Zm = greetingConditionV5Bn.Zm()) == null) ? null : C1922f.b(cameramanConditionV2Zm, z, null, 2, null);
        if (cameramanOperatingV2B != null && (strAn = cameramanOperatingV2B.an()) != null) {
            String str = s.i0(strAn) ? null : strAn;
            if (str != null) {
                return str;
            }
        }
        String string2 = context.getString(R.string.label_snap_photo_status_suspended);
        C1346t.e(string2, "getString(...)");
        return string2;
    }

    public static final String s(Greeting greeting, Context context, boolean z) {
        C1346t.f(greeting, "<this>");
        C1346t.f(context, "context");
        if (!greeting.cn()) {
            return "";
        }
        if (!z) {
            if (!greeting.cn()) {
                return "";
            }
            String string = context.getString(R.string.label_target_entry_request);
            C1346t.e(string, "getString(...)");
            return string;
        }
        GreetingConditionV5 greetingConditionV5Bn = greeting.bn();
        k kVarBn = greetingConditionV5Bn != null ? greetingConditionV5Bn.bn() : null;
        int i = kVarBn == null ? -1 : a.a[kVarBn.ordinal()];
        if (i == -1) {
            if (!greeting.cn()) {
                return "";
            }
            String string2 = context.getString(R.string.label_target_entry_request);
            C1346t.e(string2, "getString(...)");
            return string2;
        }
        if (i == 1) {
            String string3 = context.getString(R.string.label_entry_request_accepting);
            C1346t.e(string3, "getString(...)");
            return string3;
        }
        if (i == 2) {
            String string4 = context.getString(R.string.label_entry_request_accepting_suspended);
            C1346t.e(string4, "getString(...)");
            return string4;
        }
        if (i == 3) {
            String string5 = context.getString(R.string.label_entry_request_accepting_ended);
            C1346t.e(string5, "getString(...)");
            return string5;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        String string6 = context.getString(R.string.label_entry_request_not_accept);
        C1346t.e(string6, "getString(...)");
        return string6;
    }

    public static final String t(Greeting greeting) {
        C1346t.f(greeting, "<this>");
        CharacterSpecify characterSpecifyAn = greeting.an();
        if (characterSpecifyAn != null) {
            return characterSpecifyAn.an();
        }
        return null;
    }

    public static final Integer u(Greeting greeting, boolean z, Date targetDate) {
        C1346t.f(greeting, "<this>");
        C1346t.f(targetDate, "targetDate");
        GreetingConditionV5 greetingConditionV5Bn = greeting.bn();
        if (greetingConditionV5Bn != null) {
            GreetingOperatingV5 greetingOperatingV5N = n(greetingConditionV5Bn, z, targetDate);
            if ((greetingOperatingV5N != null ? greetingOperatingV5N.an() : null) == L.c && greetingConditionV5Bn.hn() == E0.b) {
                return greetingConditionV5Bn.gn();
            }
        }
        return null;
    }

    public static /* synthetic */ Integer v(Greeting greeting, boolean z, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        return u(greeting, z, date);
    }

    public static final boolean w(GreetingOperatingV5 greetingOperatingV5) {
        C1346t.f(greetingOperatingV5, "<this>");
        return greetingOperatingV5.an() != L.d;
    }

    public static final boolean x(Greeting greeting, boolean z) {
        C1346t.f(greeting, "<this>");
        if (z) {
            return greeting.bn() != null;
        }
        return greeting.in() != null;
    }
}
