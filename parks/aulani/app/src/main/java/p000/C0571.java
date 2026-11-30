package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.MobileKeysApi;
import com.assaabloy.mobilekeys.api.ble.BleSupportHelper;
import com.assaabloy.mobilekeys.api.hce.HceService;
import com.assaabloy.mobilekeys.api.util.AndroidComponentUtil;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.GeneralSecurityException;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.Marker;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχϖϖχχϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0571 implements InterfaceC0583 {

    /* JADX INFO: renamed from: Ж04160416Ж041604160416, reason: contains not printable characters */
    private SharedPreferences f264904160416041604160416;

    /* JADX INFO: renamed from: Ж0416ЖЖ041604160416, reason: contains not printable characters */
    private final Context f26500416041604160416;

    /* JADX INFO: renamed from: ЖЖ0416Ж041604160416, reason: contains not printable characters */
    private long f26510416041604160416;

    /* JADX INFO: renamed from: ЖЖ0416Ж0416Ж0416, reason: contains not printable characters */
    public static final String f2643041604160416 = C0441.m1559040F040F040F("\u0011m:\u001a\u00054`s !tu'\u00153\u0018\\D", (char) (C0421.m1523046D046D046D046D() ^ (-2116079867)), (char) (C0419.m1520046D046D046D() ^ 402053598));

    /* JADX INFO: renamed from: Ж04160416Ж0416Ж0416, reason: contains not printable characters */
    public static final String f26350416041604160416 = C0441.m1557040F040F040F040F(")*3-AESG", (char) (C0420.m1522046D046D() ^ 831683012), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)));

    /* JADX INFO: renamed from: ЖЖЖ04160416Ж0416, reason: contains not printable characters */
    public static final String f2645041604160416 = C0441.m1559040F040F040F("6<:9BKNG:OE?\u0011\u0015\u0017", (char) (C0418.m1516046D046D046D() ^ 1672317469), (char) (C0419.m1520046D046D046D() ^ 402053597));

    /* JADX INFO: renamed from: Ж0416Ж04160416Ж0416, reason: contains not printable characters */
    public static final String f26370416041604160416 = C0441.m1559040F040F040F(",-))\u001d)*\u001e\u0019&\u0007$\u0015\"u\u0010\u0011", (char) (C0419.m1520046D046D046D() ^ 402053625), (char) (C0418.m1516046D046D046D() ^ 1672317495));

    /* JADX INFO: renamed from: ЖЖ041604160416Ж0416, reason: contains not printable characters */
    public static final String f26410416041604160416 = C0441.m1557040F040F040F040F("\u0016\u0015\b\u0017l\t\f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079785)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079735)), (char) (C0420.m1522046D046D() ^ 831682816));

    /* JADX INFO: renamed from: Ж0416041604160416Ж0416, reason: contains not printable characters */
    public static final String f263304160416041604160416 = C0441.m1559040F040F040F("\u001cJ\u0005", (char) (C0419.m1520046D046D046D() ^ 402053519), (char) (C0420.m1522046D046D() ^ 831682821));

    /* JADX INFO: renamed from: ЖЖЖЖЖ04160416, reason: contains not printable characters */
    public static final String f264804160416 = C0441.m1559040F040F040F("+%#')2*", (char) (C0421.m1523046D046D046D046D() ^ (-2116079631)), (char) (C0418.m1516046D046D046D() ^ 1672317494));

    /* JADX INFO: renamed from: Ж0416ЖЖЖ04160416, reason: contains not printable characters */
    public static final String f2640041604160416 = C0441.m1557040F040F040F040F("wS\u001f[\u0012\u0018\u0010\u0015[ku\u0016(\tR]-L-n", (char) (C0421.m1523046D046D046D046D() ^ (-2116079652)), (char) (C0419.m1520046D046D046D() ^ 402053505), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840)));

    /* JADX INFO: renamed from: ЖЖ0416ЖЖ04160416, reason: contains not printable characters */
    public static final String f2644041604160416 = C0441.m1559040F040F040F("CF:BF@'BWR0SQSIWZPM\\/YO", (char) (C0418.m1516046D046D046D() ^ 1672317664), (char) (C0419.m1520046D046D046D() ^ 402053593));

    /* JADX INFO: renamed from: Ж04160416ЖЖ04160416, reason: contains not printable characters */
    public static final String f26360416041604160416 = C0441.m1559040F040F040F("\t~\u0012\u0014a\b\u0011\u0005\tv\u000b\u0001\u007f\u007fU\u0003pr", (char) (C0420.m1522046D046D() ^ 831682844), (char) (C0418.m1516046D046D046D() ^ 1672317493));

    /* JADX INFO: renamed from: ЖЖЖ0416Ж04160416, reason: contains not printable characters */
    public static final String f2646041604160416 = C0441.m1557040F040F040F040F("\u0004w\t\tf\f\u007fscwzq", (char) (C0418.m1516046D046D046D() ^ 1672317524), (char) (C0421.m1523046D046D046D046D() ^ (-2116079661)), (char) (1672317493 ^ C0418.m1516046D046D046D()));

    /* JADX INFO: renamed from: Ж0416Ж0416Ж04160416, reason: contains not printable characters */
    public static final String f26380416041604160416 = C0441.m1559040F040F040F("0$55\u0005-4&.*(&\u001d%*", (char) (C0419.m1520046D046D046D() ^ 402053607), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)));

    /* JADX INFO: renamed from: ЖЖ04160416Ж04160416, reason: contains not printable characters */
    public static final String f26420416041604160416 = C0441.m1557040F040F040F040F("\u001e?W~\u0014*'LK\rp\u001f", (char) (C0420.m1522046D046D() ^ 831682908), (char) (C0420.m1522046D046D() ^ 831682887), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834)));

    /* JADX INFO: renamed from: Ж041604160416Ж04160416, reason: contains not printable characters */
    private static final String f263404160416041604160416 = C0441.m1559040F040F040F("gbcm_qin`?YXZZ\\", (char) (C0419.m1520046D046D046D() ^ 402053538), (char) (C0420.m1522046D046D() ^ 831682817));

    /* JADX INFO: renamed from: Ж0416ЖЖ0416Ж0416, reason: contains not printable characters */
    private static final Logger f2639041604160416 = LoggerFactory.getLogger((Class<?>) C0571.class);

    /* JADX INFO: renamed from: ЖЖЖЖ041604160416, reason: contains not printable characters */
    private static boolean f2647041604160416 = false;

    public C0571(Context context) throws Throwable {
        try {
            this.f26510416041604160416 = ((Long) Class.forName(C0441.m1559040F040F040F("cqhwupl7y~:`\b\u0003\u0005v\u007fV\u0001\u0005y\u0003", (char) (C0419.m1520046D046D046D() ^ 402053412), (char) (C0420.m1522046D046D() ^ 831682822))).getMethod(C0441.m1559040F040F040F("\u0017\u001d\u0011\u001f!\u0012\u0010|\u000f\n\u0014\u001b\u000f\u0012\t", (char) (C0418.m1516046D046D046D() ^ 1672317486), (char) (C0420.m1522046D046D() ^ 831682820)), new Class[0]).invoke(null, new Object[0])).longValue();
            this.f26500416041604160416 = context;
            if (!f2647041604160416) {
                m22000445044504450445();
            }
            mo220704450445044504450445();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: х04450445хх04450445, reason: contains not printable characters */
    public static SharedPreferences m21980445044504450445(Context context, String str, String str2) throws GeneralSecurityException, IOException {
        return EncryptedSharedPreferences.create(context, str2, new MasterKey.Builder(context, str).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
    }

    /* JADX INFO: renamed from: х04450445ххх0445, reason: contains not printable characters */
    private SharedPreferences m2199044504450445() {
        return this.f26500416041604160416.getSharedPreferences(C0441.m1559040F040F040F("\u001ac$\u0014~4.\tK:\u0011\u0015<KL<ZE\u001a ", (char) (C0419.m1520046D046D046D() ^ 402053427), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))), 0);
    }

    /* JADX INFO: renamed from: х0445х044504450445х, reason: contains not printable characters */
    private void m22000445044504450445() {
        if (this.f26500416041604160416.getSharedPreferences(C0441.m1559040F040F040F("PQMMAMNB=J+H9F\u001a45", (char) (C0419.m1520046D046D046D() ^ 402053487), (char) (C0418.m1516046D046D046D() ^ 1672317488)), 0).contains(C0441.m1559040F040F040F("6\u000f\u0011<G\u0006q", (char) (C0419.m1520046D046D046D() ^ 402053531), (char) (C0420.m1522046D046D() ^ 831682821)))) {
            m2199044504450445().edit().putBoolean(C0441.m1559040F040F040F("dcVe;WZ", (char) (C0419.m1520046D046D046D() ^ 402053612), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))), this.f26500416041604160416.getSharedPreferences(C0441.m1559040F040F040F("ab^^R^_SN[<YJW+EF", (char) (C0420.m1522046D046D() ^ 831683014), (char) (C0419.m1520046D046D046D() ^ 402053592)), 0).getBoolean(C0441.m1557040F040F040F040F("\u0019\u007fc!f+\u001d", (char) (C0419.m1520046D046D046D() ^ 402053511), (char) (C0421.m1523046D046D046D046D() ^ (-2116079862)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))), false)).commit();
            this.f26500416041604160416.getSharedPreferences(C0441.m1557040F040F040F040F("4511%12&!.\u000f,\u001d*}\u0018\u0019", (char) (C0419.m1520046D046D046D() ^ 402053592), (char) (C0418.m1516046D046D046D() ^ 1672317580), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))), 0).edit().clear().commit();
            m22010445044504450445(this.f26500416041604160416, C0441.m1557040F040F040F040F("3\u001dCM\r\u0012'\u007fms*9,u\".%", (char) (C0420.m1522046D046D() ^ 831682882), (char) (C0418.m1516046D046D046D() ^ 1672317440), (char) (C0420.m1522046D046D() ^ 831682819)), f2639041604160416);
        }
        if (this.f26500416041604160416.getSharedPreferences(C0441.m1559040F040F040F("\u000e\u0011\u000b\r~\r\f\u0002z\nV|vuz\u0004\u0003{", (char) (C0419.m1520046D046D046D() ^ 402053434), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))), 0).contains(C0441.m1557040F040F040F040F("P\ncm6\u0013!Y", (char) (C0420.m1522046D046D() ^ 831683051), (char) (C0421.m1523046D046D046D046D() ^ (-2116079762)), (char) (C0420.m1522046D046D() ^ 831682823)))) {
            m2199044504450445().edit().putLong(C0441.m1559040F040F040F("_ecbktwp", (char) (C0418.m1516046D046D046D() ^ 1672317513), (char) ((-2116079837) ^ C0421.m1523046D046D046D046D())), this.f26500416041604160416.getSharedPreferences(C0441.m1557040F040F040F040F("ehfh^loebqBhfenwzs", (char) (C0418.m1516046D046D046D() ^ 1672317569), (char) (C0420.m1522046D046D() ^ 831683008), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))), 0).getLong(C0441.m1557040F040F040F040F("}\u0004\u0002\u0001\n\u0013\u0016\u000f", (char) (C0420.m1522046D046D() ^ 831682876), (char) (C0421.m1523046D046D046D046D() ^ (-2116079740)), (char) (1672317488 ^ C0418.m1516046D046D046D())), -1L)).commit();
            this.f26500416041604160416.getSharedPreferences(C0441.m1557040F040F040F040F("ghddXdeYTa0TPMT[\\S", (char) (C0421.m1523046D046D046D046D() ^ (-2116079725)), (char) (C0420.m1522046D046D() ^ 831682989), (char) (C0420.m1522046D046D() ^ 831682817)), 0).edit().clear().commit();
            m22010445044504450445(this.f26500416041604160416, C0441.m1559040F040F040F("\u0005\b\u0006\b}\f\u000f\u0005\u0002\u0011a\b\u0006\u0005\u000e\u0017\u001a\u0013", (char) (C0418.m1516046D046D046D() ^ 1672317607), (char) (C0420.m1522046D046D() ^ 831682818)), f2639041604160416);
        }
    }

    /* JADX INFO: renamed from: хх0445044504450445х, reason: contains not printable characters */
    public static void m22010445044504450445(Context context, String str, Logger logger) {
        File file = new File(context.getFilesDir().getParent() + File.separator + C0441.m1559040F040F040F("OC;K=;5EF88D", (char) (C0418.m1516046D046D046D() ^ 1672317591), (char) (C0418.m1516046D046D046D() ^ 1672317491)), GeneratedOutlineSupport.outline0(str, C0441.m1559040F040F040F("V\"\u0018\u0018", (char) (C0421.m1523046D046D046D046D() ^ (-2116079859)), (char) (C0419.m1520046D046D046D() ^ 402053593))));
        if (!file.exists() || file.delete()) {
            return;
        }
        file.getAbsolutePath();
    }

    /* JADX INFO: renamed from: хх0445х0445х0445, reason: contains not printable characters */
    private String m2202044504450445(String str) {
        return str + C0441.m1559040F040F040F(Marker.ANY_NON_NULL_MARKER, (char) (C0420.m1522046D046D() ^ 831682918), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))) + C0441.m1557040F040F040F040F("\t\u000b2\"\fz^\u0013n>(\u0015", (char) (C0418.m1516046D046D046D() ^ 1672317615), (char) (C0418.m1516046D046D046D() ^ 1672317551), (char) (C0420.m1522046D046D() ^ 831682819));
    }

    /* JADX INFO: renamed from: ххх0445хх0445, reason: contains not printable characters */
    public static SharedPreferences m220304450445(Context context) {
        return context.getSharedPreferences(C0441.m1559040F040F040F(",-\u001f%'\u001f\u0004\u001d0)\u0005&\"\"\u0016\"#\u0017\u0012\u001f", (char) (C0418.m1516046D046D046D() ^ 1672317557), (char) (C0419.m1520046D046D046D() ^ 402053596)), 0);
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: Њ040A040AЊЊЊЊ, reason: contains not printable characters */
    public boolean mo2204040A040A() {
        return AndroidComponentUtil.isComponentEnabled(this.f26500416041604160416, HceService.class);
    }

    /* JADX INFO: renamed from: Њ040AЊЊЊЊЊ, reason: contains not printable characters */
    public void m2205040A(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        m2199044504450445().unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: ЊЊ040AЊЊЊЊ, reason: contains not printable characters */
    public void mo2206040A(String str) {
        m2199044504450445().edit().putString(C0441.m1559040F040F040F("\u0010\u0014\u0010\r\u0014\u001b\u001c\u0013\u0004\u0017\u000b\u0003RTT", (char) (C0419.m1520046D046D046D() ^ 402053385), (char) (C0418.m1516046D046D046D() ^ 1672317491)), str).commit();
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: х04450445044504450445х, reason: contains not printable characters */
    public void mo220704450445044504450445() {
        if (C0575.f2661043F043F || !C0089.m643042A042A(this.f26500416041604160416)) {
            return;
        }
        C0575.m2244040A040A040A();
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: х0445044504450445х0445, reason: contains not printable characters */
    public String mo220804450445044504450445() {
        return m2199044504450445().getString(C0441.m1559040F040F040F("{\u0002\u007f~\b\u0011\u0014\ro\u0005ztFJL", (char) (C0421.m1523046D046D046D046D() ^ (-2116079811)), (char) (C0418.m1516046D046D046D() ^ 1672317493)), null);
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: х044504450445х04450445, reason: contains not printable characters */
    public String mo220904450445044504450445() {
        return C0441.m1557040F040F040F040F("\f;o", (char) (C0421.m1523046D046D046D046D() ^ (-2116079775)), (char) (C0419.m1520046D046D046D() ^ 402053608), (char) (C0420.m1522046D046D() ^ 831682823));
    }

    /* JADX INFO: renamed from: х044504450445хх0445, reason: contains not printable characters */
    public InterfaceC0305 m22100445044504450445() {
        return MobileKeysApi.getInstance().getMobileKeys().mo90804190419();
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: х04450445х044504450445, reason: contains not printable characters */
    public void mo221104450445044504450445(String str) {
        m2216044504450445().edit().putString(C0441.m1559040F040F040F("pduuEmtfnjhf]ej", (char) (C0419.m1520046D046D046D() ^ 402053491), (char) (C0418.m1516046D046D046D() ^ 1672317488)), str).commit();
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: х04450445х0445х0445, reason: contains not printable characters */
    public long mo22120445044504450445(String str) {
        return m2199044504450445().getLong(m2202044504450445(str), -1L);
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: х0445х0445044504450445, reason: contains not printable characters */
    public void mo221304450445044504450445(String str, long j) {
        m2199044504450445().edit().putLong(m2202044504450445(str), j).commit();
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: х0445х04450445х0445, reason: contains not printable characters */
    public String mo22140445044504450445() {
        return C0441.m1559040F040F040F("Lt)Cb.\u0005]", (char) (C0420.m1522046D046D() ^ 831682963), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840)));
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: х0445х0445х04450445, reason: contains not printable characters */
    public boolean mo22150445044504450445() {
        NfcAdapter defaultAdapter;
        NfcManager nfcManager = (NfcManager) this.f26500416041604160416.getSystemService(C0441.m1559040F040F040F("RIE", (char) (C0421.m1523046D046D046D046D() ^ (-2116079624)), (char) (C0420.m1522046D046D() ^ 831682820)));
        return (nfcManager == null || (defaultAdapter = nfcManager.getDefaultAdapter()) == null || !defaultAdapter.isEnabled()) ? false : true;
    }

    /* JADX INFO: renamed from: х0445х0445хх0445, reason: contains not printable characters */
    public SharedPreferences m2216044504450445() {
        if (this.f264904160416041604160416 == null) {
            try {
                this.f264904160416041604160416 = m2226044504450445();
            } catch (IOException | GeneralSecurityException e) {
                InterfaceC0305 interfaceC0305M22100445044504450445 = m22100445044504450445();
                String str = C0441.m1559040F040F040F("o\u001a\u0010 ( %\u0017\u0017S\b\u001e\u0018*\u001e\u001eZ\f/#%%3'1'*e\b+,/>?6<6o\u00173<@::vAGy\u001fASGBE)GOTJX\u0007", (char) (C0421.m1523046D046D046D046D() ^ (-2116079824)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837))) + e;
                if (interfaceC0305M22100445044504450445 != null) {
                    interfaceC0305M22100445044504450445.mo1160047104710471(new C0313(e, C0313.EnumC0315.f1003043B043B));
                }
                this.f264904160416041604160416 = m2199044504450445();
            }
        }
        return this.f264904160416041604160416;
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: х0445хх044504450445, reason: contains not printable characters */
    public boolean mo22170445044504450445() {
        return C0575.f2661043F043F;
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: х0445хх0445х0445, reason: contains not printable characters */
    public String mo2218044504450445() {
        return m2216044504450445().getString(C0441.m1559040F040F040F("&\u001a++~#*\u001c&\u0012$\u0018\u001d\u001bn\u001a\u000e\u000e", (char) (C0420.m1522046D046D() ^ 831682851), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))), null);
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: х0445ххх04450445, reason: contains not printable characters */
    public boolean mo2219044504450445() throws Throwable {
        try {
            return ((PackageManager) Class.forName(C0441.m1559040F040F040F("JXO^\\WS\u001eDQQXJT[\u0016<iipbvs", (char) (C0418.m1516046D046D046D() ^ 1672317532), (char) (C0418.m1516046D046D046D() ^ 1672317493))).getMethod(C0441.m1559040F040F040F("XUc>NOVKPM4GSEJGS", (char) (C0420.m1522046D046D() ^ 831683014), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))), new Class[0]).invoke(this.f26500416041604160416, new Object[0])).hasSystemFeature(C0441.m1557040F040F040F040F("ta9)\beBm\nbU)\u001ek^3]}W6b\u0001]A", (char) (C0420.m1522046D046D() ^ 831682962), (char) (C0419.m1520046D046D046D() ^ 402053435), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: х0445хххх0445, reason: contains not printable characters */
    public String mo222004450445() {
        return Build.MANUFACTURER;
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: хх04450445044504450445, reason: contains not printable characters */
    public void mo222104450445044504450445(boolean z) {
        m2199044504450445().edit().putBoolean(C0441.m1559040F040F040F("he`l`tfmaBVW[]Y", (char) (C0421.m1523046D046D046D046D() ^ (-2116079840)), (char) (C0418.m1516046D046D046D() ^ 1672317492)), z).commit();
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: хх044504450445х0445, reason: contains not printable characters */
    public long mo22220445044504450445() {
        return m2199044504450445().getLong(C0441.m1557040F040F040F040F("agedmvyr", (char) (C0421.m1523046D046D046D046D() ^ (-2116079707)), (char) (C0419.m1520046D046D046D() ^ 402053465), (char) (C0418.m1516046D046D046D() ^ 1672317488)), -1L);
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: хх04450445х04450445, reason: contains not printable characters */
    public String mo22230445044504450445() throws Throwable {
        try {
            try {
                return ((PackageManager) Class.forName(C0441.m1559040F040F040F("&4+:83/y0==D6@G\u0002\u0018EEL>RO", (char) (C0420.m1522046D046D() ^ 831683011), (char) (C0418.m1516046D046D046D() ^ 1672317494))).getMethod(C0441.m1559040F040F040F("R+\b?8m\u000e#z<&\u0018voU=\u0012", (char) (C0418.m1516046D046D046D() ^ 1672317661), (char) (C0419.m1520046D046D046D() ^ 402053598)), new Class[0]).invoke(this.f26500416041604160416, new Object[0])).getPackageInfo(C0441.m1559040F040F040F("W[Q\u0019_V[P\\][TbX[%gi_iil`hlfcsm3ylz\u007fsnq", (char) (C0419.m1520046D046D046D() ^ 402053564), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833))), 0).versionName;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (PackageManager.NameNotFoundException unused) {
            return C0441.m1559040F040F040F("=759;D<", (char) (C0421.m1523046D046D046D046D() ^ (-2116079677)), (char) (C0420.m1522046D046D() ^ 831682818));
        }
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: хх04450445хх0445, reason: contains not printable characters */
    public String mo2224044504450445() {
        return m2216044504450445().getString(C0441.m1557040F040F040F040F("z{z{\t\b\u0013\u0007\u0001{t|", (char) (C0420.m1522046D046D() ^ 831682951), (char) (C0420.m1522046D046D() ^ 831683008), (char) (C0418.m1516046D046D046D() ^ 1672317493)), null);
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: хх0445х044504450445, reason: contains not printable characters */
    public long mo22250445044504450445() throws Throwable {
        try {
            return ((Long) Class.forName(C0441.m1557040F040F040F040F("w\u0006|\f\n\u0005\u0001K\u000e\u0013Nt\u001c\u0017\u0019\u000b\u0014j\u0015\u0019\u000e\u0017", (char) (C0419.m1520046D046D046D() ^ 402053443), (char) (C0418.m1516046D046D046D() ^ 1672317622), (char) (C0420.m1522046D046D() ^ 831682820))).getMethod(C0441.m1557040F040F040F040F("/7-=A44#74@I?D=", (char) (C0421.m1523046D046D046D046D() ^ (-2116079822)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079768)), (char) (C0419.m1520046D046D046D() ^ 402053599)), new Class[0]).invoke(null, new Object[0])).longValue() - this.f26510416041604160416;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    /* JADX INFO: renamed from: хх0445хх04450445, reason: contains not printable characters */
    public SharedPreferences m2226044504450445() throws GeneralSecurityException, IOException {
        return m21980445044504450445(this.f26500416041604160416, C0441.m1559040F040F040F("\u0011\u0019\r(\u0018\u0019\u000b\u000b#\u0004\u000e\n\u0001\u0012\u001d\u0010\u0001\n\r", (char) (C0418.m1516046D046D046D() ^ 1672317522), (char) (C0418.m1516046D046D046D() ^ 1672317488)), C0441.m1559040F040F040F("}:]\u0003\u001cW'\u007fdpQ\u0010aR=fKPr\u0007\u0019lE", (char) (C0421.m1523046D046D046D046D() ^ (-2116079819)), (char) (C0419.m1520046D046D046D() ^ 402053598)));
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: хх0445ххх0445, reason: contains not printable characters */
    public String mo222704450445() {
        return Build.MODEL;
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: ххх0445044504450445, reason: contains not printable characters */
    public void mo22280445044504450445(String str) {
        SharedPreferences.Editor editorEdit = m2216044504450445().edit();
        (str == null ? editorEdit.remove(C0441.m1557040F040F040F040F("Lf)K*-\u000b_:4C\\.={K}\u000f", (char) (C0419.m1520046D046D046D() ^ 402053579), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836)), (char) (C0419.m1520046D046D046D() ^ 402053598))) : editorEdit.putString(C0441.m1559040F040F040F("\u007f-m\u000bw_G\u0013b_t\b^S\u007f\u000f>I", (char) (C0420.m1522046D046D() ^ 831682962), (char) (C0420.m1522046D046D() ^ 831682821)), str)).commit();
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: ххх044504450445х, reason: contains not printable characters */
    public boolean mo2229044504450445() {
        return BleSupportHelper.supportsBle(this.f26500416041604160416);
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: ххх04450445х0445, reason: contains not printable characters */
    public String mo2230044504450445() {
        return GeneratedOutlineSupport.outline1(C0441.m1557040F040F040F040F("\u00167Qr\u0014Cb1", (char) (C0418.m1516046D046D046D() ^ 1672317598), (char) (C0421.m1523046D046D046D046D() ^ (-2116079815)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)))).append(Build.VERSION.RELEASE).toString();
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: ххх0445х04450445, reason: contains not printable characters */
    public boolean mo2231044504450445() {
        return m2199044504450445().getBoolean(C0441.m1559040F040F040F("|yx\u0005t\t~\u0006\u0006f~\u007f\u007f\u0002\u0002", (char) (C0420.m1522046D046D() ^ 831682831), (char) (C0420.m1522046D046D() ^ 831682818)), false);
    }

    /* JADX INFO: renamed from: хххх044504450445, reason: contains not printable characters */
    public void m2232044504450445(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        m2199044504450445().registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: хххх0445х0445, reason: contains not printable characters */
    public String mo223304450445() {
        return m2216044504450445().getString(C0441.m1559040F040F040F("THYY)QXJRNLJAIN", (char) (C0418.m1516046D046D046D() ^ 1672317631), (char) (C0421.m1523046D046D046D046D() ^ (-2116079834))), null);
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: ххххх04450445, reason: contains not printable characters */
    public String mo223404450445() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f26500416041604160416.getSystemService(C0441.m1557040F040F040F040F("lcig]", (char) (C0420.m1522046D046D() ^ 831682958), (char) (C0418.m1516046D046D046D() ^ 1672317630), (char) (C0421.m1523046D046D046D046D() ^ (-2116079836))));
        return (telephonyManager == null || telephonyManager.getSimOperatorName().isEmpty()) ? C0441.m1559040F040F040F("\u0002yuww~t", (char) (C0418.m1516046D046D046D() ^ 1672317660), (char) (C0420.m1522046D046D() ^ 831682819)) : telephonyManager.getSimOperatorName();
    }

    @Override // p000.InterfaceC0583
    /* JADX INFO: renamed from: хххххх0445, reason: contains not printable characters */
    public String mo22350445() {
        String string = UUID.randomUUID().toString();
        m2216044504450445().edit().putString(C0441.m1559040F040F040F("@CDGVWdZVSNX", (char) (C0418.m1516046D046D046D() ^ 1672317578), (char) (C0420.m1522046D046D() ^ 831682822)), string).commit();
        return string;
    }
}
