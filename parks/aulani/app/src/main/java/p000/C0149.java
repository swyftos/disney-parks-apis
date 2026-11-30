package p000;

import android.os.Build;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰααααΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0149 {

    /* JADX INFO: renamed from: й043904390439йй0439, reason: contains not printable characters */
    private static final String f5390439043904390439;

    /* JADX INFO: renamed from: й0439й0439йй0439, reason: contains not printable characters */
    private static final String f540043904390439;

    /* JADX INFO: renamed from: й0439йй0439й0439, reason: contains not printable characters */
    public static final C0150 f541043904390439 = new C0150(null);

    /* JADX INFO: renamed from: йй04390439йй0439, reason: contains not printable characters */
    private static final String f542043904390439;

    /* JADX INFO: renamed from: йййй0439й0439, reason: contains not printable characters */
    private static final String f54304390439;

    /* JADX INFO: renamed from: й04390439й0439й0439, reason: contains not printable characters */
    private final Set<Function3<String, String, String, Boolean>> f5440439043904390439;

    /* JADX INFO: renamed from: йй0439й0439й0439, reason: contains not printable characters */
    private final Logger f545043904390439;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.αΰααααΰ$αΰΰαααΰ, reason: contains not printable characters */
    public static final class C0150 {
        private C0150() {
        }

        public /* synthetic */ C0150(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* JADX INFO: renamed from: д0434ддд0434д, reason: contains not printable characters */
        private static /* synthetic */ void m81304340434() {
        }

        @JvmStatic
        /* JADX INFO: renamed from: дд0434дд0434д, reason: contains not printable characters */
        private static /* synthetic */ void m81404340434() {
        }

        @JvmStatic
        /* JADX INFO: renamed from: ддддд0434д, reason: contains not printable characters */
        private static /* synthetic */ void m8150434() {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    static {
        String lowerCase;
        String lowerCase2;
        f540043904390439 = C0441.m1559040F040F040F("88<f9*8", (char) (C0420.m1522046D046D() ^ 831682997), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)));
        String strM1559040F040F040F = C0441.m1559040F040F040F("<<Dn=.@", (char) (C0421.m1523046D046D046D046D() ^ (-2116079768)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)));
        f540043904390439 = strM1559040F040F040F;
        String str = Build.MANUFACTURER;
        if (str != null) {
            Intrinsics.checkExpressionValueIsNotNull(str, C0441.m1557040F040F040F040F("|Yn\u0010)\rI_\u000e;Mf\n5Sr\u0007:", (char) (C0419.m1520046D046D046D() ^ 402053407), (char) (C0421.m1523046D046D046D046D() ^ (-2116079750)), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
            if (str == null) {
                throw new TypeCastException(C0441.m1559040F040F040F("1912f+*89;Am15p54GIuKGxHJJ\nLTLM\u0002W]UK\u0007RJ`L\u001aYO]W\u001fEgf^d^", (char) (C0421.m1523046D046D046D046D() ^ (-2116079696)), (char) (C0418.m1516046D046D046D() ^ 1672317501)));
            }
            lowerCase = str.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, C0441.m1557040F040F040F040F("]MY^w8\"G\u0004Ra\u001a\u0015u;Da}\\\u00067Hg\u0001\tNkU`Q|\u0018\u0016G/Qsycx", (char) (C0420.m1522046D046D() ^ 831682869), (char) (C0420.m1522046D046D() ^ 831682925), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        } else {
            lowerCase = strM1559040F040F040F;
        }
        f542043904390439 = lowerCase;
        String str2 = Build.PRODUCT;
        if (str2 != null) {
            Intrinsics.checkExpressionValueIsNotNull(str2, C0441.m1557040F040F040F040F("-aVZS\u001eADB8J9K", (char) (C0421.m1523046D046D046D046D() ^ (-2116079693)), (char) (C0418.m1516046D046D046D() ^ 1672317599), (char) (C0419.m1520046D046D046D() ^ 402053599)));
            if (str2 == null) {
                throw new TypeCastException(C0441.m1559040F040F040F("gmgf\u001d_`l__g\u0012WY\u0017YJ[_\na[\u000f\\PN\u0010PZPS\u0006MQK?|F@T2}?3C;\u0005)=:484", (char) (C0420.m1522046D046D() ^ 831682950), (char) (C0419.m1520046D046D046D() ^ 402053595)));
            }
            lowerCase2 = str2.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase2, C0441.m1557040F040F040F040F("\u0015\u0018\\sN\u0013#MHKR>9\\+x\u0014EZ\u0018\n\u001ee\u0003JDWv\u00025hGE\u000b*`AK^u", (char) (C0419.m1520046D046D046D() ^ 402053559), (char) (C0421.m1523046D046D046D046D() ^ (-2116079637)), (char) (402053596 ^ C0419.m1520046D046D046D())));
        } else {
            lowerCase2 = strM1559040F040F040F;
        }
        f5390439043904390439 = lowerCase2;
        String str3 = Build.MODEL;
        if (str3 != null) {
            Intrinsics.checkExpressionValueIsNotNull(str3, C0441.m1557040F040F040F040F("EB\u0006Z\"3$u<\u0005[", (char) (C0419.m1520046D046D046D() ^ 402053543), (char) (C0418.m1516046D046D046D() ^ 1672317563), (char) (1672317490 ^ C0418.m1516046D046D046D())));
            if (str3 == null) {
                throw new TypeCastException(C0441.m1557040F040F040F040F("aK%\b\b.\u000f\\G+r\u00030u\u00117\u007ftZh\bcv\bsWX|l&\t\u001f@(\u0002W\\\nc=\u0013BA\u0019\u0011Nw\u007fkJ$\fQ", (char) (C0418.m1516046D046D046D() ^ 1672317624), (char) (C0419.m1520046D046D046D() ^ 402053630), (char) (C0419.m1520046D046D046D() ^ 402053597)));
            }
            strM1559040F040F040F = str3.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(strM1559040F040F040F, C0441.m1559040F040F040F("K\u0017\n\n\u0013>~\u0010;\u0005z\u000fxD\u0002u\u0002y?c\u0004\u0001vzr37|vRt{htDarc%%", (char) (C0419.m1520046D046D046D() ^ 402053511), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        }
        f54304390439 = strM1559040F040F040F;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0149() {
        Set set = null;
        this(set, 1, set);
    }

    public C0149(Set<? extends Function3<? super String, ? super String, ? super String, Boolean>> set) {
        Intrinsics.checkParameterIsNotNull(set, C0441.m1559040F040F040F("\n\"^\u0005\u000fiP~_\u0015\u0017>_j\nuGe\u0001(A\u001a;BG&", (char) (C0419.m1520046D046D046D() ^ 402053615), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))));
        this.f5440439043904390439 = set;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0149.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f545043904390439 = logger;
    }

    public /* synthetic */ C0149(Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SetsKt.setOf(new Function3<String, String, String, Boolean>() { // from class: νεββρλνλοϕγώγθθ.αΰααααΰ.1
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return Boolean.valueOf(m8120434043404340434((String) obj, (String) obj2, (String) obj3));
            }

            /* JADX INFO: renamed from: д0434043404340434дд, reason: contains not printable characters */
            public final boolean m8120434043404340434(String str, String str2, String str3) {
                Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("\u0010\u0005\u0013\u001b", (char) (C0421.m1523046D046D046D046D() ^ (-2116079777)), (char) (C0419.m1520046D046D046D() ^ 402053501), (char) (C0419.m1520046D046D046D() ^ 402053595)));
                Intrinsics.checkParameterIsNotNull(str2, C0441.m1559040F040F040F("^\u0003\u000f\u000f\u0015\u001f\u0012\u0013 \u001dH\u0018\u0010 \u000e\u0019\u0018&\u0016\"Vfr", (char) (C0421.m1523046D046D046D046D() ^ (-2116079623)), (char) (C0420.m1522046D046D() ^ 831682816)));
                Intrinsics.checkParameterIsNotNull(str3, C0441.m1559040F040F040F("qrnb", (char) (C0421.m1523046D046D046D046D() ^ (-2116079781)), (char) (C0420.m1522046D046D() ^ 831682823)));
                return Intrinsics.areEqual(str, C0441.m1559040F040F040F("\u0002\u0010|\u0014\u0003\b", (char) (C0419.m1520046D046D046D() ^ 402053383), (char) (C0419.m1520046D046D046D() ^ 402053586))) && Intrinsics.areEqual(str3, C0441.m1559040F040F040F("1;-w:|\t", (char) (C0420.m1522046D046D() ^ 831682889), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
            }
        }) : set);
    }

    /* JADX INFO: renamed from: д04340434дд0434д, reason: contains not printable characters */
    public final InterfaceC0183.EnumC0184 m810043404340434() {
        Set<Function3<String, String, String, Boolean>> set = this.f5440439043904390439;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                Function3 function3 = (Function3) it.next();
                String str = f542043904390439;
                String str2 = f54304390439;
                String str3 = f5390439043904390439;
                if (((Boolean) function3.invoke(str, str2, str3)).booleanValue()) {
                    new Object[]{str, str2, str3};
                    return InterfaceC0183.EnumC0184.f66004410441;
                }
            }
        }
        new Object[]{f542043904390439, f54304390439, f5390439043904390439};
        return InterfaceC0183.EnumC0184.f65904410441;
    }

    /* JADX INFO: renamed from: ддд0434д0434д, reason: contains not printable characters */
    public final Set<Function3<String, String, String, Boolean>> m81104340434() {
        return this.f5440439043904390439;
    }
}
