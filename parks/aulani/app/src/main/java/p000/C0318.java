package p000;

import android.content.Context;
import com.assaabloy.mobilekeys.api.EventParameters;
import com.mixpanel.android.mpmetrics.MixpanelAPI;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϏϏϏϏκκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0318 implements InterfaceC0305 {

    /* JADX INFO: renamed from: л043B043B043B043Bл043B, reason: contains not printable characters */
    private final boolean f1043043B043B043B043B043B;

    /* JADX INFO: renamed from: л043B043Bлл043B043B, reason: contains not printable characters */
    private final String f1044043B043B043B043B;

    /* JADX INFO: renamed from: л043Bл043B043Bл043B, reason: contains not printable characters */
    private final C0230 f1045043B043B043B043B;

    /* JADX INFO: renamed from: л043Bл043Bл043B043B, reason: contains not printable characters */
    private final List<InterfaceC0298> f1046043B043B043B043B;

    /* JADX INFO: renamed from: л043Bллл043B043B, reason: contains not printable characters */
    private final InterfaceC0583 f1047043B043B043B;

    /* JADX INFO: renamed from: лл043B043B043Bл043B, reason: contains not printable characters */
    private final MixpanelAPI f1048043B043B043B043B;

    /* JADX INFO: renamed from: лл043Bлл043B043B, reason: contains not printable characters */
    private final InterfaceC0568 f1049043B043B043B;

    /* JADX INFO: renamed from: ллл043Bл043B043B, reason: contains not printable characters */
    private final EventParameters f1050043B043B043B;

    /* JADX INFO: renamed from: ллллл043B043B, reason: contains not printable characters */
    private final Logger f1051043B043B;

    /* JADX INFO: renamed from: лллллл043B, reason: contains not printable characters */
    private static final String f1042043B = C0441.m1557040F040F040F040F("VUU\u007fO}QGyyEFuHFAF=><nmmh7=g;hcf2", (char) (C0418.m1516046D046D046D() ^ 1672317496), (char) (C0421.m1523046D046D046D046D() ^ (-2116079760)), (char) (C0418.m1516046D046D046D() ^ 1672317494));

    /* JADX INFO: renamed from: л043Bлллл043B, reason: contains not printable characters */
    private static final String f1035043B043B = C0441.m1559040F040F040F("\u001eLKyG9D;", (char) (C0418.m1516046D046D046D() ^ 1672317463), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)));

    /* JADX INFO: renamed from: лл043Bллл043B, reason: contains not printable characters */
    private static final String f1038043B043B = C0441.m1557040F040F040F040F("I]\n\bp0/yBY4", (char) (C0420.m1522046D046D() ^ 831682821), (char) (C0418.m1516046D046D046D() ^ 1672317598), (char) (C0419.m1520046D046D046D() ^ 402053598));

    /* JADX INFO: renamed from: л043B043Bллл043B, reason: contains not printable characters */
    private static final String f1032043B043B043B = C0441.m1559040F040F040F("Xhvxovv)q}{\u0003~", (char) (C0418.m1516046D046D046D() ^ 1672317494), (char) (C0418.m1516046D046D046D() ^ 1672317494));

    /* JADX INFO: renamed from: ллл043Bлл043B, reason: contains not printable characters */
    private static final String f1040043B043B = C0441.m1557040F040F040F040F("}\u001a\u0019\u001dG\u000b\u000b\u0019\t\u0006\u0016\u0006\u0004", (char) (C0420.m1522046D046D() ^ 831683040), (char) (C0419.m1520046D046D046D() ^ 402053545), (char) (C0420.m1522046D046D() ^ 831682818));

    /* JADX INFO: renamed from: л043Bл043Bлл043B, reason: contains not printable characters */
    private static final String f1033043B043B043B = C0441.m1559040F040F040F("Rhvxoqi\u001d]q[bdXXaY", (char) (C0421.m1523046D046D046D046D() ^ (-2116079731)), (char) (C0419.m1520046D046D046D() ^ 402053599));

    /* JADX INFO: renamed from: лл043B043Bлл043B, reason: contains not printable characters */
    private static final String f1036043B043B043B = C0441.m1559040F040F040F("{&/#-+++$.5", (char) (C0421.m1523046D046D046D046D() ^ (-2116079681)), (char) (C0420.m1522046D046D() ^ 831682822));

    /* JADX INFO: renamed from: л043B043B043Bлл043B, reason: contains not printable characters */
    private static final String f1030043B043B043B043B = C0441.m1557040F040F040F040F("a\")N\fs`E", (char) (C0420.m1522046D046D() ^ 831683056), (char) (C0418.m1516046D046D046D() ^ 1672317451), (char) (C0419.m1520046D046D046D() ^ 402053598));

    /* JADX INFO: renamed from: лллл043Bл043B, reason: contains not printable characters */
    private static final String f1041043B043B = C0441.m1557040F040F040F040F("M:{V\\\u000e_-/k\u0005\u00165n", (char) (C0421.m1523046D046D046D046D() ^ (-2116079652)), (char) (C0420.m1522046D046D() ^ 831682933), (char) (C0419.m1520046D046D046D() ^ 402053592));

    /* JADX INFO: renamed from: л043Bлл043Bл043B, reason: contains not printable characters */
    private static final String f1034043B043B043B = C0441.m1557040F040F040F040F("-wPZh&\u0001AG", (char) (C0421.m1523046D046D046D046D() ^ (-2116079633)), (char) (C0419.m1520046D046D046D() ^ 402053489), (char) (C0419.m1520046D046D046D() ^ 402053598));

    /* JADX INFO: renamed from: лл043Bл043Bл043B, reason: contains not printable characters */
    private static final String f1037043B043B043B = C0441.m1559040F040F040F("Qsq\u0006xytv\u0002{7y\n\u000b", (char) (C0418.m1516046D046D046D() ^ 1672317676), (char) (C0420.m1522046D046D() ^ 831682825));

    /* JADX INFO: renamed from: л043B043Bл043Bл043B, reason: contains not printable characters */
    private static final String f1031043B043B043B043B = C0441.m1557040F040F040F040F("i\u001b\u0018\u0018\u0012\u000f@\u0005\u0015\u0003\u000b\u0010:\u0010y\u0004\fz", (char) (C0420.m1522046D046D() ^ 831682959), (char) (C0420.m1522046D046D() ^ 831682997), (char) (C0419.m1520046D046D046D() ^ 402053594));

    /* JADX INFO: renamed from: ллл043B043Bл043B, reason: contains not printable characters */
    public static final C0319 f1039043B043B043B = new C0319(null);

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κϏϏϏϏκκ$κκκκκϏκ, reason: contains not printable characters */
    public static final class C0319 {
        private C0319() {
        }

        public /* synthetic */ C0319(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ѱ047104710471ѱѱ0471, reason: contains not printable characters */
        public final boolean m12410471047104710471() {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0318(Context context, InterfaceC0583 interfaceC0583, InterfaceC0568 interfaceC0568, String str, EventParameters eventParameters, List<? extends InterfaceC0298> list) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1557040F040F040F040F("uO{o\u000enX", (char) (C0418.m1516046D046D046D() ^ 1672317478), (char) (C0419.m1520046D046D046D() ^ 402053399), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        Intrinsics.checkParameterIsNotNull(interfaceC0583, C0441.m1557040F040F040F040F("nn~pijLhnqeq", (char) (C0419.m1520046D046D046D() ^ 402053624), (char) (C0418.m1516046D046D046D() ^ 1672317465), (char) (C0419.m1520046D046D046D() ^ 402053594)));
        Intrinsics.checkParameterIsNotNull(interfaceC0568, C0441.m1557040F040F040F040F("o\f@h\u0004,JU\u001c.fz}Hh\f9V\t", (char) (C0419.m1520046D046D046D() ^ 402053541), (char) (C0418.m1516046D046D046D() ^ 1672317586), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("\u001c,-*(#\"6,33", (char) (C0420.m1522046D046D() ^ 831682950), (char) (C0421.m1523046D046D046D046D() ^ (-2116079767)), (char) (C0418.m1516046D046D046D() ^ 1672317488)));
        Intrinsics.checkParameterIsNotNull(eventParameters, C0441.m1557040F040F040F040F(":L<FM*<N>KDTFTV", (char) (C0418.m1516046D046D046D() ^ 1672317648), (char) (C0421.m1523046D046D046D046D() ^ (-2116079797)), (char) (C0419.m1520046D046D046D() ^ 402053595)));
        Intrinsics.checkParameterIsNotNull(list, C0441.m1557040F040F040F040F("l|9j_\"D\\-TV''.H", (char) (C0419.m1520046D046D046D() ^ 402053472), (char) (C0421.m1523046D046D046D046D() ^ (-2116079735)), (char) (C0420.m1522046D046D() ^ 831682821)));
        this.f1047043B043B043B = interfaceC0583;
        this.f1049043B043B043B = interfaceC0568;
        this.f1044043B043B043B043B = str;
        this.f1050043B043B043B = eventParameters;
        this.f1046043B043B043B043B = list;
        this.f1045043B043B043B043B = new C0230(m12330471047104710471(interfaceC0583), C0571.m220304450445(context));
        this.f1048043B043B043B043B = m12360471047104710471(context);
        boolean zM123104710471047104710471 = m123104710471047104710471(context);
        this.f1043043B043B043B043B043B = zM123104710471047104710471;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0318.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f1051043B043B = logger;
        Boolean.valueOf(zM123104710471047104710471);
        Boolean.valueOf(false);
        mo116304710471();
    }

    /* JADX INFO: renamed from: ѱ0471047104710471ѱ0471, reason: contains not printable characters */
    private final boolean m123104710471047104710471(Context context) {
        return m1240047104710471(context.getApplicationInfo().flags, 2);
    }

    /* JADX INFO: renamed from: ѱ0471ѱ04710471ѱ0471, reason: contains not printable characters */
    private final String m12330471047104710471(InterfaceC0583 interfaceC0583) {
        return interfaceC0583.mo222004450445() + '|' + interfaceC0583.mo222704450445() + '|' + interfaceC0583.mo2230044504450445() + '|' + interfaceC0583.mo22140445044504450445();
    }

    /* JADX INFO: renamed from: ѱ0471ѱѱѱ04710471, reason: contains not printable characters */
    private final Map<String, Object> m1235047104710471(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put(C0441.m1559040F040F040F("Dlsemige\\di", (char) (C0419.m1520046D046D046D() ^ 402053476), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))), str);
        }
        linkedHashMap.put(C0441.m1557040F040F040F040F("C{C4*\u0012Bg", (char) (C0421.m1523046D046D046D046D() ^ (-2116079707)), (char) (C0418.m1516046D046D046D() ^ 1672317451), (char) (C0420.m1522046D046D() ^ 831682821)), "");
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: ѱѱ047104710471ѱ0471, reason: contains not printable characters */
    private final MixpanelAPI m12360471047104710471(Context context) {
        MixpanelAPI mixpanelAPI = MixpanelAPI.getInstance(context, C0441.m1559040F040F040F("\u0006K\\-(\u0015;4\u0017I\u00124\u0010s|\u001c?+\b|nI\"$B3?ln[1`", (char) (C0421.m1523046D046D046D046D() ^ (-2116079683)), (char) (C0420.m1522046D046D() ^ 831682824)));
        Intrinsics.checkExpressionValueIsNotNull(mixpanelAPI, C0441.m1559040F040F040F("5Rb[M[S[1A;![Zj@fln\\j`c'cppwi}z3(]RPka]ZU_;", (char) (C0418.m1516046D046D046D() ^ 1672317523), (char) (C0420.m1522046D046D() ^ 831682818)));
        return mixpanelAPI;
    }

    /* JADX INFO: renamed from: ѱѱѱѱѱ04710471, reason: contains not printable characters */
    private final void m123904710471(InterfaceC0309 interfaceC0309, Function1<? super InterfaceC0309, Unit> function1) {
        List<InterfaceC0298> list = this.f1046043B043B043B043B;
        Iterable<InterfaceC0309> iterableM652047C047C047C047C = C0094.m652047C047C047C047C(interfaceC0309);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            iterableM652047C047C047C047C = ((InterfaceC0298) it.next()).mo10990471047104710471(iterableM652047C047C047C047C);
        }
        Iterator<InterfaceC0309> it2 = iterableM652047C047C047C047C.iterator();
        while (it2.hasNext()) {
            function1.invoke(it2.next());
        }
    }

    @Override // p000.InterfaceC0305
    /* JADX INFO: renamed from: ѱ04710471ѱѱѱ0471 */
    public void mo1160047104710471(InterfaceC0309 interfaceC0309) {
        Intrinsics.checkParameterIsNotNull(interfaceC0309, C0441.m1557040F040F040F040F("k>|W-", (char) (C0421.m1523046D046D046D046D() ^ (-2116079780)), (char) (C0419.m1520046D046D046D() ^ 402053397), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        m123904710471(interfaceC0309, new C0301(this));
    }

    @Override // p000.InterfaceC0305
    /* JADX INFO: renamed from: ѱ0471ѱ0471ѱѱ0471 */
    public void mo1161047104710471(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("\u0013\u001d&\u001a\u001c\u001a\u001a\u001a\u000b\u0015\u001c", (char) (C0420.m1522046D046D() ^ 831682988), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        this.f1048043B043B043B043B.registerSuperPropertiesMap(m1235047104710471(str));
        if (this.f1045043B043B043B043B.m1102045504550455(i)) {
            mo1160047104710471(new C0299(i));
        }
    }

    @Override // p000.InterfaceC0305
    /* JADX INFO: renamed from: ѱ0471ѱѱѱѱ0471 */
    public void mo116204710471(InterfaceC0309.EnumC0310 enumC0310) {
        Intrinsics.checkParameterIsNotNull(enumC0310, C0441.m1559040F040F040F("\u0012$\u0014\u001e%\u0006,$\u001a", (char) (C0419.m1520046D046D046D() ^ 402053602), (char) (C0420.m1522046D046D() ^ 831682825)));
        this.f1048043B043B043B043B.timeEvent(enumC0310.getF995042F());
    }

    @Override // p000.InterfaceC0305
    /* JADX INFO: renamed from: ѱѱ0471ѱѱѱ0471 */
    public void mo116304710471() {
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(C0441.m1559040F040F040F("|+*X&\u0018#\u001a", (char) (C0421.m1523046D046D046D046D() ^ (-2116079643)), (char) (C0418.m1516046D046D046D() ^ 1672317488)), this.f1044043B043B043B043B), TuplesKt.to(C0441.m1557040F040F040F040F("\u0006|\nD!\u0016\t\u0010kw|", (char) (C0418.m1516046D046D046D() ^ 1672317573), (char) (C0420.m1522046D046D() ^ 831682822), (char) (C0419.m1520046D046D046D() ^ 402053596)), this.f1047043B043B043B.mo22140445044504450445()), TuplesKt.to(C0441.m1557040F040F040F040F("\"Ou\u0015>^zgAi!BS", (char) (C0420.m1522046D046D() ^ 831682995), (char) (C0418.m1516046D046D046D() ^ 1672317585), (char) (831682822 ^ C0420.m1522046D046D())), m12330471047104710471(this.f1047043B043B043B)), TuplesKt.to(C0441.m1557040F040F040F040F("@\u0002$94Y(@\\,In2", (char) (C0419.m1520046D046D046D() ^ 402053431), (char) (C0420.m1522046D046D() ^ 831682928), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))), Boolean.valueOf(this.f1047043B043B043B.mo22170445044504450445())), TuplesKt.to(C0441.m1557040F040F040F040F("\r5=WT\u0014RJ[", (char) (C0420.m1522046D046D() ^ 831683015), (char) (C0421.m1523046D046D046D046D() ^ (-2116079699)), (char) (C0418.m1516046D046D046D() ^ 1672317491)), Boolean.valueOf(f1039043B043B043B.m12410471047104710471())), TuplesKt.to(C0441.m1557040F040F040F040F("<^\\pcd_alf\"dtu", (char) (C0421.m1523046D046D046D046D() ^ (-2116079794)), (char) (C0419.m1520046D046D046D() ^ 402053456), (char) (C0418.m1516046D046D046D() ^ 1672317492)), Boolean.valueOf(this.f1043043B043B043B043B043B))});
        Short shCustomEventValue = this.f1050043B043B043B.customEventValue();
        if (shCustomEventValue != null) {
            mapMutableMapOf.put(C0441.m1557040F040F040F040F("8H..b{t\u0011REdD\u001a:2NGM", (char) (C0418.m1516046D046D046D() ^ 1672317553), (char) (C0421.m1523046D046D046D046D() ^ (-2116079795)), (char) (C0419.m1520046D046D046D() ^ 402053598)), Short.valueOf(shCustomEventValue.shortValue()));
        } else {
            this.f1048043B043B043B043B.unregisterSuperProperty(C0441.m1557040F040F040F040F("\u001cDh\u000fo\u0014kWNr\"\u000e^[k\\\f1", (char) (C0418.m1516046D046D046D() ^ 1672317459), (char) (C0421.m1523046D046D046D046D() ^ (-2116079694)), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        }
        this.f1048043B043B043B043B.registerSuperPropertiesMap(mapMutableMapOf);
    }

    /* JADX INFO: renamed from: ѱѱѱ04710471ѱ0471, reason: contains not printable characters */
    public final boolean m1240047104710471(int i, int i2) {
        return (i & i2) != 0;
    }

    @Override // p000.InterfaceC0305
    /* JADX INFO: renamed from: ѱѱѱ0471ѱѱ0471 */
    public void mo116404710471(String str) {
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("@\u0001<fk R\tk,e", (char) (C0419.m1520046D046D046D() ^ 402053630), (char) (C0419.m1520046D046D046D() ^ 402053394), (char) (C0420.m1522046D046D() ^ 831682822)));
        this.f1048043B043B043B043B.registerSuperPropertiesMap(m1235047104710471(str));
    }
}
