package p000;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕϕόϕϕϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0541 implements InterfaceC0255 {

    /* JADX INFO: renamed from: ј04580458045804580458ј, reason: contains not printable characters */
    public static int f253904580458045804580458 = 7;

    /* JADX INFO: renamed from: јј0458јјј0458, reason: contains not printable characters */
    public static int f254004580458 = 2;

    /* JADX INFO: renamed from: јјј0458јј0458, reason: contains not printable characters */
    public static int f254104580458 = 1;

    /* JADX INFO: renamed from: јјјјјј0458, reason: contains not printable characters */
    public static int f25420458;

    /* JADX INFO: renamed from: О041EО041E041E041E041E, reason: contains not printable characters */
    private final Context f2543041E041E041E041E041E;

    /* JADX INFO: renamed from: ООО041E041E041E041E, reason: contains not printable characters */
    private final Logger f2544041E041E041E041E;

    public C0541(Context context) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1557040F040F040F040F("y IYt\"h", (char) (C0418.m1516046D046D046D() ^ 1672317474), (char) (C0419.m1520046D046D046D() ^ 402053629), (char) (C0418.m1516046D046D046D() ^ 1672317491)));
        this.f2543041E041E041E041E041E = context;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0541.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2544041E041E041E041E = logger;
    }

    /* JADX INFO: renamed from: ј04580458јјј0458, reason: contains not printable characters */
    public static int m2102045804580458() {
        return 19;
    }

    /* JADX INFO: renamed from: ј0458ј0458јј0458, reason: contains not printable characters */
    public static int m2103045804580458() {
        return 2;
    }

    /* JADX INFO: renamed from: ј0458јјјј0458, reason: contains not printable characters */
    public static int m210404580458() {
        return 1;
    }

    /* JADX INFO: renamed from: ѱ0471047104710471ѱѱ, reason: contains not printable characters */
    private final SharedPreferences m21050471047104710471(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(C0441.m1559040F040F040F("\u001a\u0015\u000b\u0018O\u0015\u0006", (char) (C0421.m1523046D046D046D046D() ^ (-2116079646)), (char) (C0420.m1522046D046D() ^ 831682820)), 0);
        char cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317462);
        int iM1516046D046D046D = C0418.m1516046D046D046D();
        if (((f253904580458045804580458 + m210404580458()) * f253904580458045804580458) % f254004580458 != f25420458) {
            f253904580458045804580458 = m2102045804580458();
            f25420458 = 9;
        }
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, C0441.m1559040F040F040F("JWW^Pda\u001cVUeE[Ug[[Hk_aaoc₤SF.#Gtt{m\u0002~9Y\\RToad\\jVj\\A", cM1516046D046D046D, (char) (iM1516046D046D046D ^ 1672317501)));
        return sharedPreferences;
    }

    /* JADX INFO: renamed from: ѱѱ047104710471ѱѱ, reason: contains not printable characters */
    private final boolean m2106047104710471(SharedPreferences sharedPreferences) {
        String strM1557040F040F040F040F = C0441.m1557040F040F040F040F("DHLFU\\WYKT[", (char) (C0421.m1523046D046D046D046D() ^ (-2116079804)), (char) (C0420.m1522046D046D() ^ 831683066), (char) (C0418.m1516046D046D046D() ^ 1672317492));
        int i = f253904580458045804580458;
        if (((f254104580458 + i) * i) % m2103045804580458() != f25420458) {
            f253904580458045804580458 = m2102045804580458();
            f25420458 = 95;
        }
        return sharedPreferences.getString(strM1557040F040F040F040F, null) != null && sharedPreferences.getString(C0441.m1559040F040F040F("in}Vq\u0007O{yr\u0006", (char) (C0420.m1522046D046D() ^ 831682947), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))), null) == null;
    }

    @Override // p000.InterfaceC0255
    /* JADX INFO: renamed from: Њ040A040A040AЊЊЊ */
    public InterfaceC0255.EnumC0256 mo1127040A040A040A() {
        SharedPreferences sharedPreferencesM21050471047104710471 = m21050471047104710471(this.f2543041E041E041E041E041E);
        if (!m2106047104710471(sharedPreferencesM21050471047104710471)) {
            return InterfaceC0255.EnumC0256.f855043B043B;
        }
        AbstractC0513 abstractC0513M2107047104710471 = m2107047104710471();
        AbstractC0513 abstractC0513M210804710471 = m210804710471(sharedPreferencesM21050471047104710471);
        int i = f253904580458045804580458;
        if (((f254104580458 + i) * i) % f254004580458 != f25420458) {
            f253904580458045804580458 = m2102045804580458();
            f25420458 = 64;
        }
        return C0540.m210104370437043704370437(abstractC0513M2107047104710471, abstractC0513M210804710471, sharedPreferencesM21050471047104710471) ? InterfaceC0255.EnumC0256.f856043B043B : InterfaceC0255.EnumC0256.f854043B043B043B;
    }

    /* JADX INFO: renamed from: ѱ0471ѱ04710471ѱѱ, reason: contains not printable characters */
    public final AbstractC0513 m2107047104710471() {
        int i = f253904580458045804580458;
        if (((f254104580458 + i) * i) % f254004580458 != f25420458) {
            f253904580458045804580458 = 16;
            f25420458 = m2102045804580458();
        }
        return new C0526(new C0529(this.f2543041E041E041E041E041E));
    }

    /* JADX INFO: renamed from: ѱѱѱ04710471ѱѱ, reason: contains not printable characters */
    public final AbstractC0513 m210804710471(SharedPreferences sharedPreferences) {
        char cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317525);
        char cM1520046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053425);
        int i = f253904580458045804580458;
        if ((i * (f254104580458 + i)) % f254004580458 != 0) {
            f253904580458045804580458 = m2102045804580458();
            f25420458 = m2102045804580458();
        }
        Intrinsics.checkParameterIsNotNull(sharedPreferences, C0441.m1557040F040F040F040F("R\u001a9\u0006\u0010\u007fsU4Sh", cM1516046D046D046D, cM1520046D046D046D, (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))));
        return new C0522(sharedPreferences);
    }
}
