package com.threatmetrix.TrustDefender;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes6.dex */
public class kmkmmm extends BroadcastReceiver {

    /* JADX INFO: renamed from: b04480448ш044804480448, reason: contains not printable characters */
    public static int f1844b04480448044804480448 = 0;

    /* JADX INFO: renamed from: b0448ш0448044804480448, reason: contains not printable characters */
    public static int f1845b04480448044804480448 = 2;

    /* JADX INFO: renamed from: b0448шш044804480448, reason: contains not printable characters */
    private static final String f1846b0448044804480448;

    /* JADX INFO: renamed from: bш04480448044804480448, reason: contains not printable characters */
    public static int f1847b04480448044804480448 = 59;

    /* JADX INFO: renamed from: bшш0448044804480448, reason: contains not printable characters */
    public static int f1848b0448044804480448 = 1;

    /* JADX INFO: renamed from: bш0448ш044804480448, reason: contains not printable characters */
    public TrustDefender f1849b0448044804480448;

    static {
        if (((m6565b042F042F() + f1848b0448044804480448) * m6565b042F042F()) % f1845b04480448044804480448 != m6562b042F042F042F042F042F042F()) {
            f1847b04480448044804480448 = 96;
            f1844b04480448044804480448 = m6565b042F042F();
        }
        String strM6355b041D041D041D = kkmkkk.m6355b041D041D041D(kmkmmm.class);
        int i = f1847b04480448044804480448;
        if ((i * (f1848b0448044804480448 + i)) % f1845b04480448044804480448 != 0) {
            f1847b04480448044804480448 = m6565b042F042F();
            f1844b04480448044804480448 = m6565b042F042F();
        }
        f1846b0448044804480448 = strM6355b041D041D041D;
    }

    private kmkmmm(TrustDefender trustDefender) {
        this.f1849b0448044804480448 = trustDefender;
    }

    /* JADX INFO: renamed from: b042F042F042F042F042FЯ042F, reason: contains not printable characters */
    public static int m6562b042F042F042F042F042F042F() {
        return 0;
    }

    /* JADX INFO: renamed from: b042FЯЯЯЯ042F042F, reason: contains not printable characters */
    public static int m6563b042F042F042F() {
        return 1;
    }

    /* JADX INFO: renamed from: bЯ042FЯЯЯ042F042F, reason: contains not printable characters */
    public static void m6564b042F042F042F(TrustDefender trustDefender, kkxkxx.kkkxxx kkkxxxVar) throws Exception {
        Class cls = Character.TYPE;
        if (kkkxxxVar != null) {
            int i = 3;
            if (kkkxxxVar.f1802b041B041B041B != null) {
                IntentFilter intentFilter = new IntentFilter();
                try {
                    String str = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0002ϬϫLON]ϦϥFIHWϠ", SafeJsonPrimitive.NULL_CHAR, (char) 3), String.class, cls, cls, cls).invoke(null, "\u001f+ -)\"\u001cd\u001f#(\u0018 %]\u0010\u0011!\u0015\u001a\u0018Vziwihp\u0001om", '*', (char) 24, (char) 2);
                    if (((m6565b042F042F() + f1848b0448044804480448) * m6565b042F042F()) % f1845b04480448044804480448 != f1844b04480448044804480448) {
                        f1844b04480448044804480448 = 98;
                    }
                    intentFilter.addAction(str);
                    try {
                        intentFilter.addAction((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("wͣ͢BEDS͜͝<?>M͗", (char) 29, (char) 204, (char) 2), String.class, cls, cls, cls).invoke(null, "/=4CA<8\u0003?EL>HO\n>ASIPP\u00117(8,-7I:23", (char) 166, Character.valueOf(Typography.amp), (char) 3));
                        kkkxxxVar.f1802b041B041B041B.registerReceiver(new kmkmmm(trustDefender), intentFilter);
                        return;
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            }
            while (true) {
                try {
                    int[] iArr = new int[-1];
                } catch (Exception unused) {
                    while (true) {
                        try {
                            i /= 0;
                        } catch (Exception unused2) {
                        }
                    }
                }
            }
        }
        try {
            kkmkkk.wtf(f1846b0448044804480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3֜\u0003\b\t\u001a֢֣֡\n\u000f\u0010!֨", Typography.section, (char) 1), String.class, cls, cls).invoke(null, "\u001fG?@t9FFM?SP", Character.valueOf(Typography.section), (char) 1));
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    /* JADX INFO: renamed from: bЯЯЯЯЯ042F042F, reason: contains not printable characters */
    public static int m6565b042F042F() {
        return 88;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Exception {
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("0Ԛԛ\u0001\u0006\u0007\u0018Ԡԡ\u0007\f\r\u001eԦ", (char) 166, Typography.amp, (char) 3);
        Class cls = Character.TYPE;
        try {
            if (((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "\u001b'\u001c)%\u001e\u0018`\u001b\u001f$\u0014\u001c!Y\f\r\u001d\u0011\u0016\u0014Rvesedl|ka`", 'w', '1', (char) 1)).equals(intent.getAction())) {
                if (((f1847b04480448044804480448 + m6563b042F042F042F()) * f1847b04480448044804480448) % f1845b04480448044804480448 != m6562b042F042F042F042F042F042F()) {
                    f1847b04480448044804480448 = m6565b042F042F();
                    f1844b04480448044804480448 = m6565b042F042F();
                }
                this.f1849b0448044804480448.m5980b044B044B044B044B044B044B();
                return;
            }
            try {
                String str = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(" ЊЉjml{ЄЃdgfuϾ", '*', (char) 24, (char) 2), String.class, cls, cls, cls).invoke(null, "\u0016$\u001b*(#\u001fi&,3%/6p%(:077w\u001e\u000f\u001f\u0013\u0014\u001e0!!", (char) 149, (char) 224, (char) 0);
                String action = intent.getAction();
                int i = f1847b04480448044804480448;
                if (((f1848b0448044804480448 + i) * i) % f1845b04480448044804480448 != m6562b042F042F042F042F042F042F()) {
                    f1847b04480448044804480448 = 88;
                    f1844b04480448044804480448 = m6565b042F042F();
                }
                if (str.equals(action)) {
                    this.f1849b0448044804480448.m5988b044B044B044B044B();
                }
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        } catch (Exception e4) {
            throw e4;
        }
    }
}
