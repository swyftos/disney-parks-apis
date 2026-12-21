package rrdmyaixwdidvtq;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰνννΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012R\"\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/inmobile/sse/datacollection/core/TelephonyCoreDataProvider;", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "dataProvided", "", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", "", "getDataProvided", "()Ljava/util/List;", "tm", "Landroid/telephony/TelephonyManager;", "getSystemProperty", "propertyName", "provide", "", AnalyticsConstants.EVENT_ID, "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nTelephonyCoreDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelephonyCoreDataProvider.kt\ncom/inmobile/sse/datacollection/core/TelephonyCoreDataProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
public final class C0077 implements InterfaceC0074 {

    /* JADX INFO: renamed from: у0443у0443у0443у, reason: contains not printable characters */
    public static int f153044304430443 = 2;

    /* JADX INFO: renamed from: у0443ууу0443у, reason: contains not printable characters */
    public static int f15404430443 = 42;

    /* JADX INFO: renamed from: уу04430443у0443у, reason: contains not printable characters */
    public static int f155044304430443 = 0;

    /* JADX INFO: renamed from: уу0443уу0443у, reason: contains not printable characters */
    public static int f15604430443 = 1;

    /* JADX INFO: renamed from: ѓ0453ѓ0453ѓ0453ѓ, reason: contains not printable characters */
    private final TelephonyManager f157045304530453;

    /* JADX INFO: renamed from: ѓѓѓ0453ѓ0453ѓ, reason: contains not printable characters */
    private final List<C0114<String>> f15804530453;

    public C0077(Context context) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        C0058 c0058 = C0058.f80453045304530453;
        this.f15804530453 = CollectionsKt.listOf(new C0114[]{c0058.m190504230423(), c0058.m1911042304230423(), c0058.m18960423042304230423(), c0058.m19000423042304230423(), c0058.m19220423(), c0058.m190604230423()});
        Object systemService = context.getSystemService("phone");
        this.f157045304530453 = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
    }

    /* JADX INFO: renamed from: у044304430443у0443у, reason: contains not printable characters */
    public static int m20350443044304430443() {
        return 1;
    }

    /* JADX INFO: renamed from: у04430443уу0443у, reason: contains not printable characters */
    public static int m2036044304430443() {
        return 2;
    }

    /* JADX INFO: renamed from: ууу0443у0443у, reason: contains not printable characters */
    public static int m203704430443() {
        return 63;
    }

    /* JADX INFO: renamed from: уууу04430443у, reason: contains not printable characters */
    public static int m203804430443() {
        return 0;
    }

    /* JADX INFO: renamed from: є0454єєєєє, reason: contains not printable characters */
    private final String m20390454(String str) throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
        Class<?> cls = Class.forName("android.os.SystemProperties");
        int i = f15404430443;
        if ((i * (f15604430443 + i)) % f153044304430443 != 0) {
            f15404430443 = 29;
            f155044304430443 = 65;
        }
        Object objInvoke = cls.getMethod("get", String.class).invoke(cls, str);
        if (objInvoke instanceof String) {
            return (String) objInvoke;
        }
        return null;
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0074
    /* JADX INFO: renamed from: Х042504250425ХХХ */
    public Object mo2021042504250425(C0114<?> c0114, Continuation<Object> continuation) {
        TelephonyManager telephonyManager;
        Integer numBoxInt;
        String strM20390454;
        String strM20390455;
        C0058 c0058 = C0058.f80453045304530453;
        if (Intrinsics.areEqual(c0114, c0058.m1911042304230423())) {
            TelephonyManager telephonyManager2 = this.f157045304530453;
            if (telephonyManager2 != null && telephonyManager2.getPhoneType() == 1 && this.f157045304530453.getSimState() == 5) {
                String simOperator = this.f157045304530453.getSimOperator();
                if (simOperator != null) {
                    if (simOperator.length() <= 3) {
                        simOperator = null;
                    }
                    if (simOperator != null) {
                        String strSubstring = simOperator.substring(0, 3);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        return strSubstring;
                    }
                }
                return null;
            }
            TelephonyManager telephonyManager3 = this.f157045304530453;
            if (telephonyManager3 != null && telephonyManager3.getPhoneType() == 2 && (strM20390455 = m20390454("ro.cdma.home.operator.numeric")) != null) {
                if (strM20390455.length() <= 3) {
                    strM20390455 = null;
                }
                if (strM20390455 != null) {
                    String strSubstring2 = strM20390455.substring(0, 3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    return strSubstring2;
                }
            }
            return null;
        }
        if (Intrinsics.areEqual(c0114, c0058.m190504230423())) {
            TelephonyManager telephonyManager4 = this.f157045304530453;
            if (telephonyManager4 != null && telephonyManager4.getPhoneType() == 1 && this.f157045304530453.getSimState() == 5) {
                int i = f15404430443;
                if (((f15604430443 + i) * i) % f153044304430443 != f155044304430443) {
                    if ((i * (m20350443044304430443() + i)) % m2036044304430443() != 0) {
                        f15404430443 = 41;
                        f155044304430443 = m203704430443();
                    }
                    f15404430443 = 0;
                    f155044304430443 = 31;
                }
                return this.f157045304530453.getSimCountryIso();
            }
            TelephonyManager telephonyManager5 = this.f157045304530453;
            if (telephonyManager5 != null) {
                int phoneType = telephonyManager5.getPhoneType();
                int i2 = f15404430443;
                if ((i2 * (m20350443044304430443() + i2)) % f153044304430443 != 0) {
                    f15404430443 = 27;
                    f155044304430443 = 81;
                }
                if (phoneType == 2) {
                    return m20390454("gsm.operator.iso-country");
                }
            }
            return null;
        }
        if (Intrinsics.areEqual(c0114, c0058.m18960423042304230423())) {
            TelephonyManager telephonyManager6 = this.f157045304530453;
            if (telephonyManager6 != null && telephonyManager6.getPhoneType() == 1 && this.f157045304530453.getSimState() == 5) {
                String simOperator2 = this.f157045304530453.getSimOperator();
                if (simOperator2 != null) {
                    if (simOperator2.length() <= 3) {
                        simOperator2 = null;
                    }
                    if (simOperator2 != null) {
                        String strSubstring3 = simOperator2.substring(3);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String).substring(startIndex)");
                        return strSubstring3;
                    }
                }
                return null;
            }
            TelephonyManager telephonyManager7 = this.f157045304530453;
            if (telephonyManager7 != null && telephonyManager7.getPhoneType() == 2 && (strM20390454 = m20390454("ro.cdma.home.operator.numeric")) != null) {
                int i3 = f15404430443;
                if (((f15604430443 + i3) * i3) % f153044304430443 != m203804430443()) {
                    f15404430443 = m203704430443();
                    f155044304430443 = 27;
                }
                if (strM20390454.length() <= 3) {
                    strM20390454 = null;
                }
                if (strM20390454 != null) {
                    String strSubstring4 = strM20390454.substring(3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "this as java.lang.String).substring(startIndex)");
                    return strSubstring4;
                }
            }
            return null;
        }
        if (Intrinsics.areEqual(c0114, c0058.m19220423())) {
            TelephonyManager telephonyManager8 = this.f157045304530453;
            numBoxInt = telephonyManager8 != null ? Boxing.boxInt(telephonyManager8.getPhoneType()) : null;
            if (numBoxInt != null && numBoxInt.intValue() == 1) {
                return "GSM";
            }
            if (numBoxInt != null && numBoxInt.intValue() == 2) {
                return "CDMA";
            }
            return (numBoxInt != null && numBoxInt.intValue() == 3) ? "SIP" : "Unknown";
        }
        if (!Intrinsics.areEqual(c0114, c0058.m190604230423())) {
            if (!Intrinsics.areEqual(c0114, c0058.m19000423042304230423()) || (telephonyManager = this.f157045304530453) == null) {
                return null;
            }
            return telephonyManager.getNetworkOperatorName();
        }
        TelephonyManager telephonyManager9 = this.f157045304530453;
        numBoxInt = telephonyManager9 != null ? Boxing.boxInt(telephonyManager9.getSimState()) : null;
        if (numBoxInt != null && numBoxInt.intValue() == 1) {
            return "Absent";
        }
        if (numBoxInt != null && numBoxInt.intValue() == 2) {
            return "Pin Required";
        }
        if (numBoxInt != null && numBoxInt.intValue() == 3) {
            return "Puk Required";
        }
        if (numBoxInt != null && numBoxInt.intValue() == 4) {
            return "Network Locked";
        }
        return (numBoxInt != null && numBoxInt.intValue() == 5) ? "Ready" : "Unknown";
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0074
    /* JADX INFO: renamed from: ХХ04250425ХХХ */
    public List<C0114<String>> mo202204250425() {
        int i = f15404430443;
        if ((i * (f15604430443 + i)) % m2036044304430443() != 0) {
            f15404430443 = m203704430443();
            f15604430443 = 64;
        }
        int i2 = f15404430443;
        if ((i2 * (f15604430443 + i2)) % f153044304430443 != 0) {
            f15404430443 = m203704430443();
            f15604430443 = m203704430443();
        }
        return this.f15804530453;
    }
}
