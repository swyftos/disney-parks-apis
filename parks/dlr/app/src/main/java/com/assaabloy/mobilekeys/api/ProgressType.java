package com.assaabloy.mobilekeys.api;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.assaabloy.mobilekeys.api.internal.e;
import com.assaabloy.mobilekeys.endpointApi.dto.SeosCommandType;
import com.e.b.q;
import java.lang.reflect.Method;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class ProgressType {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final /* synthetic */ ProgressType[] $VALUES;
    public static final ProgressType ENDPOINT_SETUP;
    public static final ProgressType ENDPOINT_TEARDOWN;
    public static final ProgressType ENDPOINT_UPDATE;
    public static final ProgressType MOBILE_KEY_ISSUE;
    public static final ProgressType MOBILE_KEY_REVOKE;
    public static final ProgressType MOBILE_KEY_UPDATE;
    public static final ProgressType UNKNOWN;
    private static long a;
    private static int b;
    private static int c;
    private static int d;
    private static int e;
    private final SeosCommandType commandType;

    private static String $$c(short s, int i, short s2) {
        byte[] bArr = $$a;
        int i2 = s * 2;
        int i3 = 108 - s2;
        int i4 = i + 4;
        byte[] bArr2 = new byte[i2 + 1];
        int i5 = -1;
        if (bArr == null) {
            i3 = i4 + (-i2);
            i4 = i4;
        }
        while (true) {
            i5++;
            int i10 = i4 + 1;
            bArr2[i5] = (byte) i3;
            if (i5 == i2) {
                return new String(bArr2, 0);
            }
            i3 += -bArr[i10];
            i4 = i10;
        }
    }

    private static /* synthetic */ ProgressType[] $values() {
        ProgressType[] progressTypeArr;
        int i = e;
        int i2 = i + 41;
        d = i2 % 128;
        if (i2 % 2 == 0) {
            progressTypeArr = new ProgressType[82];
            progressTypeArr[1] = ENDPOINT_SETUP;
            progressTypeArr[0] = ENDPOINT_TEARDOWN;
            progressTypeArr[3] = ENDPOINT_UPDATE;
            progressTypeArr[3] = MOBILE_KEY_UPDATE;
            progressTypeArr[5] = MOBILE_KEY_ISSUE;
            progressTypeArr[2] = MOBILE_KEY_REVOKE;
            progressTypeArr[95] = UNKNOWN;
        } else {
            progressTypeArr = new ProgressType[]{ENDPOINT_SETUP, ENDPOINT_TEARDOWN, ENDPOINT_UPDATE, MOBILE_KEY_UPDATE, MOBILE_KEY_ISSUE, MOBILE_KEY_REVOKE, UNKNOWN};
        }
        int i3 = i + 33;
        d = i3 % 128;
        if (i3 % 2 != 0) {
            return progressTypeArr;
        }
        throw null;
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        b = 0;
        c = 1;
        e = 0;
        d = 1;
        b();
        ENDPOINT_SETUP = new ProgressType("ENDPOINT_SETUP", 0, null);
        ENDPOINT_TEARDOWN = new ProgressType("ENDPOINT_TEARDOWN", 1, SeosCommandType.UNINSTALL);
        ENDPOINT_UPDATE = new ProgressType("ENDPOINT_UPDATE", 2, SeosCommandType.MIGRATE);
        MOBILE_KEY_UPDATE = new ProgressType("MOBILE_KEY_UPDATE", 3, SeosCommandType.UPDATE);
        MOBILE_KEY_ISSUE = new ProgressType("MOBILE_KEY_ISSUE", 4, SeosCommandType.ISSUE);
        MOBILE_KEY_REVOKE = new ProgressType("MOBILE_KEY_REVOKE", 5, SeosCommandType.REVOKE);
        Object[] objArr = new Object[1];
        f("㊉鎉\ue24f퇠㋜ŧ을晎硆仾跁", ViewConfiguration.getLongPressTimeout() >> 16, objArr);
        UNKNOWN = new ProgressType(((String) objArr[0]).intern(), 6, null);
        $VALUES = $values();
        b = (c + 93) % 128;
    }

    private ProgressType(String str, int i, SeosCommandType seosCommandType) {
        super(str, i);
        this.commandType = seosCommandType;
    }

    static void b() {
        a = -3905597058784840097L;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    private static void f(String str, int i, Object[] objArr) throws Throwable {
        Object charArray;
        int i2 = $10 + 17;
        $11 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 31 / 0;
            if (str != null) {
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
        } else if (str != null) {
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        q qVar = new q();
        char[] cArrA = q.a(a ^ (-8505602535158831873L), (char[]) charArray, i);
        qVar.b = 4;
        $10 = ($11 + 51) % 128;
        while (true) {
            int i4 = qVar.b;
            if (i4 >= cArrA.length) {
                objArr[0] = new String(cArrA, 4, cArrA.length - 4);
                return;
            }
            $10 = ($11 + 49) % 128;
            int i5 = i4 - 4;
            qVar.e = i5;
            try {
                Object[] objArr2 = {Long.valueOf(cArrA[i4] ^ cArrA[i4 % 4]), Long.valueOf(i5), Long.valueOf(a)};
                Object objE = e.e(-783806121);
                if (objE == null) {
                    int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 1983;
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 19;
                    char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                    byte b2 = (byte) 0;
                    byte b3 = (byte) (b2 - 1);
                    String str$$c = $$c(b2, b3, (byte) (b3 + 1));
                    Class cls = Long.TYPE;
                    objE = e.a(modifierMetaStateMask, scrollDefaultDelay, maxKeyCode, 1999382606, false, str$$c, new Class[]{cls, cls, cls});
                }
                cArrA[i4] = ((Character) ((Method) objE).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {qVar, qVar};
                Object objE2 = e.e(-113631497);
                if (objE2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 - 1);
                    objE2 = e.a(2079 - (KeyEvent.getMaxKeyCode() >> 16), View.MeasureSpec.getMode(0) + 20, (char) (56877 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 1600006126, false, $$c(b4, b5, (byte) (-b5)), new Class[]{Object.class, Object.class});
                }
                ((Method) objE2).invoke(null, objArr3);
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
    }

    public static ProgressType fromCommandType(SeosCommandType seosCommandType) throws CloneNotSupportedException {
        ProgressType[] progressTypeArrValues;
        int length;
        int i;
        int i2 = e + 17;
        d = i2 % 128;
        if (i2 % 2 == 0) {
            progressTypeArrValues = values();
            length = progressTypeArrValues.length;
            i = 1;
        } else {
            progressTypeArrValues = values();
            length = progressTypeArrValues.length;
            i = 0;
        }
        while (i < length) {
            ProgressType progressType = progressTypeArrValues[i];
            if (seosCommandType == progressType.commandType) {
                int i3 = d + 85;
                e = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 43 / 0;
                }
                return progressType;
            }
            i++;
        }
        return UNKNOWN;
    }

    static void init$0() {
        $$a = new byte[]{82, -4, 11, 56};
        $$b = 25;
    }

    public static ProgressType valueOf(String str) {
        d = (e + 77) % 128;
        ProgressType progressType = (ProgressType) Enum.valueOf(ProgressType.class, str);
        e = (d + 91) % 128;
        return progressType;
    }

    public static ProgressType[] values() throws CloneNotSupportedException {
        int i = e + 41;
        d = i % 128;
        if (i % 2 != 0) {
            return (ProgressType[]) $VALUES.clone();
        }
        $VALUES.clone();
        throw null;
    }
}
