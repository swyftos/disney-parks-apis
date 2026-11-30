package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Build;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.internal.statistics.ValidEventFilter;
import com.newrelic.agent.android.instrumentation.AsyncTaskInstrumentation;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏκϏκκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0261 implements InterfaceC0275 {

    /* JADX INFO: renamed from: л043B043Bл043B043Bл, reason: contains not printable characters */
    private final InterfaceC0605 f868043B043B043B043B;

    /* JADX INFO: renamed from: л043Bл043B043B043Bл, reason: contains not printable characters */
    private final Executor f869043B043B043B043B;

    /* JADX INFO: renamed from: л043Bлл043B043Bл, reason: contains not printable characters */
    private ValidEventFilter f870043B043B043B;

    /* JADX INFO: renamed from: лл043Bл043B043Bл, reason: contains not printable characters */
    private final SharedPreferences f871043B043B043B;

    /* JADX INFO: renamed from: ллл043B043B043Bл, reason: contains not printable characters */
    private final String f872043B043B043B;

    /* JADX INFO: renamed from: лл043B043Bл043Bл, reason: contains not printable characters */
    private static final String f866043B043B043B = C0441.m1557040F040F040F040F("<N>HO0EPNTUNH'TTMQP", (char) (C0419.m1520046D046D046D() ^ 402053630), (char) (C0421.m1523046D046D046D046D() ^ (-2116079852)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835)));

    /* JADX INFO: renamed from: л043B043B043Bл043Bл, reason: contains not printable characters */
    private static final String f864043B043B043B043B = C0441.m1559040F040F040F("VhXbi#eYf_n", (char) (C0418.m1516046D046D046D() ^ 1672317659), (char) (C0418.m1516046D046D046D() ^ 1672317494));

    /* JADX INFO: renamed from: лллл043B043Bл, reason: contains not printable characters */
    public static final C0262 f867043B043B = new C0262(null);

    /* JADX INFO: renamed from: л043Bл043Bл043Bл, reason: contains not printable characters */
    private static final Logger f865043B043B043B = LoggerFactory.getLogger((Class<?>) C0261.class);

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϏκϏκκ$κϏϏκϏκκ, reason: contains not printable characters */
    public static final class C0262 {
        private C0262() {
        }

        public /* synthetic */ C0262(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ѱ0471ѱ0471ѱ0471ѱ, reason: contains not printable characters */
        public final String m1142047104710471(String str, String str2) {
            String strM114304710471 = m114304710471(str2);
            try {
                URL url = new URL(str);
                return new URI(url.getProtocol(), null, url.getHost(), url.getPort(), url.getPath() + strM114304710471, null, null).toURL().toExternalForm();
            } catch (MalformedURLException | URISyntaxException unused) {
                Logger unused2 = C0261.f865043B043B043B;
                return null;
            }
        }

        /* JADX INFO: renamed from: ѱѱѱ0471ѱ0471ѱ, reason: contains not printable characters */
        private final String m114304710471(String str) {
            return GeneratedOutlineSupport.outline1(C0441.m1559040F040F040F("\u0016&\u0014\u001c!X\u0019\u000b\u0016\r\u001aT", (char) (C0418.m1516046D046D046D() ^ 1672317523), (char) (C0420.m1522046D046D() ^ 831682819))).append(Build.MANUFACTURER).append('/').append(Build.MODEL).append('/').append(Build.VERSION.RELEASE).append(C0441.m1559040F040F040F("<\u000b\u00159a%{m(P", (char) (C0421.m1523046D046D046D046D() ^ (-2116079844)), (char) (C0419.m1520046D046D046D() ^ 402053587))).append(str).append('/').toString();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C0261(Context context, String str) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F(":ECH8JE", (char) (C0419.m1520046D046D046D() ^ 402053384), (char) (C0420.m1522046D046D() ^ 831682819)));
        Intrinsics.checkParameterIsNotNull(str, C0441.m1559040F040F040F("3A@;70-?386", (char) (C0420.m1522046D046D() ^ 831682916), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        SharedPreferences sharedPreferencesM220304450445 = C0571.m220304450445(context);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferencesM220304450445, C0441.m1557040F040F040F040F("nm}Np\u0003vqt`\u0004\u0002\u0004y\b\u000b\u0001}\rB~\f\f\u0013\u0005\u0019\u0016K", (char) (C0419.m1520046D046D046D() ^ 402053552), (char) (C0421.m1523046D046D046D046D() ^ (-2116079807)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));
        Executor executor = null;
        Object[] objArr = 0 == true ? 1 : 0;
        this(context, str, sharedPreferencesM220304450445, new C0586(null, 0, 0, 0, false, 31, null), objArr, executor, 48, null);
    }

    public C0261(Context context, String str, SharedPreferences sharedPreferences, InterfaceC0605 interfaceC0605, String str2, Executor executor) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1557040F040F040F040F("-b]fSWK", (char) (C0419.m1520046D046D046D() ^ 402053441), (char) (C0421.m1523046D046D046D046D() ^ (-2116079816)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))));
        Intrinsics.checkParameterIsNotNull(str, C0441.m1557040F040F040F040F("KYXSOHEWKPN", (char) (C0419.m1520046D046D046D() ^ 402053471), (char) (C0418.m1516046D046D046D() ^ 1672317477), (char) (C0420.m1522046D046D() ^ 831682818)));
        Intrinsics.checkParameterIsNotNull(sharedPreferences, C0441.m1559040F040F040F(", \u0018(\u001a\u0018\u0003$\u0016\u0016\u0014 \u0012\u001a\u000e\u000f\u001c", (char) (C0421.m1523046D046D046D046D() ^ (-2116079645)), (char) (C0419.m1520046D046D046D() ^ 402053596)));
        Intrinsics.checkParameterIsNotNull(interfaceC0605, C0441.m1559040F040F040F("q~\u007f|Pzxu\u007f\u0007", (char) (C0418.m1516046D046D046D() ^ 1672317552), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))));
        Intrinsics.checkParameterIsNotNull(executor, C0441.m1559040F040F040F("au_^uumq", (char) (C0419.m1520046D046D046D() ^ 402053409), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
        this.f871043B043B043B = sharedPreferences;
        this.f868043B043B043B043B = interfaceC0605;
        this.f872043B043B043B = str2;
        this.f869043B043B043B043B = executor;
        Set<String> stringSet = sharedPreferences.getStringSet(C0441.m1557040F040F040F040F("9K;EL-BMKQRKE$QQJNM", (char) (C0421.m1523046D046D046D046D() ^ (-2116079662)), (char) (C0418.m1516046D046D046D() ^ 1672317550), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))), m11350471047104710471());
        if (stringSet == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(stringSet, C0441.m1559040F040F040F("ukewkkX{oqq\u007fs}sv\u0006A{z\u000bj\r\f₿`uI>\u0004\u0006\b\u0004\u0019\u0011\u001ak\u001e\u000e\u0018\u001fq\u0016\u001a#\u0015#ZST", (char) (C0419.m1520046D046D046D() ^ 402053616), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828))));
        this.f870043B043B043B = new ValidEventFilter(stringSet);
        m1139047104710471();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0261(Context context, String str, SharedPreferences sharedPreferences, InterfaceC0605 interfaceC0605, String str2, Executor executor, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 16) != 0) {
            C0262 c0262 = f867043B043B;
            String strM9170457 = C0175.m9170457(context);
            Intrinsics.checkExpressionValueIsNotNull(strM9170457, C0441.m1557040F040F040F040F("=P\\TIIUJPOE3OH\tA>L\u00197H9(D=w2=;@0B=p", (char) (C0418.m1516046D046D046D() ^ 1672317478), (char) (C0420.m1522046D046D() ^ 831682938), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
            str2 = c0262.m1142047104710471(strM9170457, str);
        }
        String str3 = str2;
        if ((i & 32) != 0) {
            executor = AsyncTask.THREAD_POOL_EXECUTOR;
            Intrinsics.checkExpressionValueIsNotNull(executor, C0441.m1559040F040F040F("\u0014\u0007\u0010\u0002|~\u0019\t\u0007\u0006\u0002\u0014x\u000bvs\u0005\u0003|~", (char) (C0418.m1516046D046D046D() ^ 1672317579), (char) (C0420.m1522046D046D() ^ 831682823)));
        }
        this(context, str, sharedPreferences, interfaceC0605, str3, executor);
    }

    /* JADX INFO: renamed from: ѱ04710471ѱ04710471ѱ, reason: contains not printable characters */
    private final Set<String> m11350471047104710471() {
        HashSet hashSet = new HashSet();
        for (InterfaceC0309.EnumC0310 enumC0310 : InterfaceC0309.EnumC0310.values()) {
            hashSet.add(enumC0310.getF995042F());
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: ѱѱ0471ѱ04710471ѱ, reason: contains not printable characters */
    private final void m1138047104710471(AsyncTask<Void, Void, ?> asyncTask) {
        Executor executor = this.f869043B043B043B043B;
        Void[] voidArr = new Void[0];
        if (asyncTask instanceof AsyncTask) {
            AsyncTaskInstrumentation.executeOnExecutor(asyncTask, executor, voidArr);
        } else {
            asyncTask.executeOnExecutor(executor, voidArr);
        }
    }

    /* JADX INFO: renamed from: ѱѱѱ047104710471ѱ, reason: contains not printable characters */
    private final void m1139047104710471() {
        String str = this.f872043B043B043B;
        if (str != null) {
            m1138047104710471(C0092.m648042A042A042A042A(this.f868043B043B043B043B.mo2265040A040A040A040A(str, InterfaceC0605.EnumC0606.f2727043F043F043F, null), C0235.f81704690469, new C0265(this)));
        }
    }

    @Override // p000.InterfaceC0298
    /* JADX INFO: renamed from: ѱ04710471047104710471ѱ, reason: merged with bridge method [inline-methods] */
    public List<InterfaceC0309> mo10990471047104710471(Iterable<? extends InterfaceC0309> iterable) {
        Intrinsics.checkParameterIsNotNull(iterable, C0441.m1559040F040F040F("l~nx\u007f\u007f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079709)), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        return InterfaceC0275.C0276.m116504550455(this, iterable);
    }

    @Override // p000.InterfaceC0275
    /* JADX INFO: renamed from: ѱ0471ѱ047104710471ѱ */
    public InterfaceC0309 mo11060471047104710471(InterfaceC0309 interfaceC0309) {
        Intrinsics.checkParameterIsNotNull(interfaceC0309, C0441.m1557040F040F040F040F("j\u000b\r%6", (char) (C0419.m1520046D046D046D() ^ 402053537), (char) (C0419.m1520046D046D046D() ^ 402053578), (char) (C0419.m1520046D046D046D() ^ 402053597)));
        if (this.f870043B043B043B.getEvents().contains(interfaceC0309.getF965042F042F().getF995042F())) {
            return interfaceC0309;
        }
        return null;
    }
}
