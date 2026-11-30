package jq0;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.opp.dine.data.services.order.model.GuestMetadata;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u0004\u0018\u00010\f2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR(\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n0\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lcom/inmobile/sse/datacollection/core/TelephonyCoreDataProvider;", "Lcom/inmobile/sse/datacollection/providers/DataProvider;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", "propertyName", "getSystemProperty", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/inmobile/sse/datacollection/providers/DataIdentifier;", OrionDeepLinkConstants.ID_KEY, "", "provide", "(Lcom/inmobile/sse/datacollection/providers/DataIdentifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "dataProvided", "Ljava/util/List;", "getDataProvided", "()Ljava/util/List;", "Landroid/telephony/TelephonyManager;", "tm", "Landroid/telephony/TelephonyManager;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTelephonyCoreDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelephonyCoreDataProvider.kt\ncom/inmobile/sse/datacollection/core/TelephonyCoreDataProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
public final class f implements e {
    public static int c = 42;
    public static int d = 1;
    public static int e = 2;
    public static int f;

    @NotNull
    private final List<o<String>> a;

    @Nullable
    private final TelephonyManager b;

    public f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        rrdmyaixwdidvtq.a aVar = rrdmyaixwdidvtq.a.a;
        this.a = CollectionsKt.listOf(new o[]{aVar.m(), aVar.s(), aVar.d(), aVar.h(), aVar.D(), aVar.n()});
        Object systemService = context.getSystemService(GuestMetadata.PHONE);
        this.b = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
    }

    public static int a() {
        return 1;
    }

    public static int b() {
        return 2;
    }

    public static int e() {
        return 63;
    }

    public static int f() {
        return 0;
    }

    private final String g(String str) throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
        Class<?> cls = Class.forName("android.os.SystemProperties");
        int i = c;
        if ((i * (d + i)) % e != 0) {
            c = 29;
            f = 65;
        }
        Object objInvoke = cls.getMethod("get", String.class).invoke(cls, str);
        if (objInvoke instanceof String) {
            return (String) objInvoke;
        }
        return null;
    }

    @Override // jq0.e
    @NotNull
    public List<o<String>> c() {
        int i = c;
        if ((i * (d + i)) % b() != 0) {
            c = e();
            d = 64;
        }
        int i2 = c;
        if ((i2 * (d + i2)) % e != 0) {
            c = e();
            d = e();
        }
        return this.a;
    }

    @Override // jq0.e
    @Nullable
    public Object d(@NotNull o<?> oVar, @NotNull Continuation<Object> continuation) {
        TelephonyManager telephonyManager;
        Integer numBoxInt;
        String strG;
        String strG2;
        rrdmyaixwdidvtq.a aVar = rrdmyaixwdidvtq.a.a;
        if (Intrinsics.areEqual(oVar, aVar.s())) {
            TelephonyManager telephonyManager2 = this.b;
            if (telephonyManager2 != null && telephonyManager2.getPhoneType() == 1 && this.b.getSimState() == 5) {
                String simOperator = this.b.getSimOperator();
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
            TelephonyManager telephonyManager3 = this.b;
            if (telephonyManager3 != null && telephonyManager3.getPhoneType() == 2 && (strG2 = g("ro.cdma.home.operator.numeric")) != null) {
                if (strG2.length() <= 3) {
                    strG2 = null;
                }
                if (strG2 != null) {
                    String strSubstring2 = strG2.substring(0, 3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    return strSubstring2;
                }
            }
            return null;
        }
        if (Intrinsics.areEqual(oVar, aVar.m())) {
            TelephonyManager telephonyManager4 = this.b;
            if (telephonyManager4 != null && telephonyManager4.getPhoneType() == 1 && this.b.getSimState() == 5) {
                int i = c;
                if (((d + i) * i) % e != f) {
                    if ((i * (a() + i)) % b() != 0) {
                        c = 41;
                        f = e();
                    }
                    c = 0;
                    f = 31;
                }
                return this.b.getSimCountryIso();
            }
            TelephonyManager telephonyManager5 = this.b;
            if (telephonyManager5 != null) {
                int phoneType = telephonyManager5.getPhoneType();
                int i2 = c;
                if ((i2 * (a() + i2)) % e != 0) {
                    c = 27;
                    f = 81;
                }
                if (phoneType == 2) {
                    return g("gsm.operator.iso-country");
                }
            }
            return null;
        }
        if (Intrinsics.areEqual(oVar, aVar.d())) {
            TelephonyManager telephonyManager6 = this.b;
            if (telephonyManager6 != null && telephonyManager6.getPhoneType() == 1 && this.b.getSimState() == 5) {
                String simOperator2 = this.b.getSimOperator();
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
            TelephonyManager telephonyManager7 = this.b;
            if (telephonyManager7 != null && telephonyManager7.getPhoneType() == 2 && (strG = g("ro.cdma.home.operator.numeric")) != null) {
                int i3 = c;
                if (((d + i3) * i3) % e != f()) {
                    c = e();
                    f = 27;
                }
                if (strG.length() <= 3) {
                    strG = null;
                }
                if (strG != null) {
                    String strSubstring4 = strG.substring(3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "this as java.lang.String).substring(startIndex)");
                    return strSubstring4;
                }
            }
            return null;
        }
        if (Intrinsics.areEqual(oVar, aVar.D())) {
            TelephonyManager telephonyManager8 = this.b;
            numBoxInt = telephonyManager8 != null ? Boxing.boxInt(telephonyManager8.getPhoneType()) : null;
            if (numBoxInt != null && numBoxInt.intValue() == 1) {
                return "GSM";
            }
            if (numBoxInt != null && numBoxInt.intValue() == 2) {
                return "CDMA";
            }
            return (numBoxInt != null && numBoxInt.intValue() == 3) ? "SIP" : OrionExperienceAnalyticsConstants.VALUE_PAGE_VARIANT_UNKNOWN;
        }
        if (!Intrinsics.areEqual(oVar, aVar.n())) {
            if (!Intrinsics.areEqual(oVar, aVar.h()) || (telephonyManager = this.b) == null) {
                return null;
            }
            return telephonyManager.getNetworkOperatorName();
        }
        TelephonyManager telephonyManager9 = this.b;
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
        return (numBoxInt != null && numBoxInt.intValue() == 5) ? "Ready" : OrionExperienceAnalyticsConstants.VALUE_PAGE_VARIANT_UNKNOWN;
    }
}
