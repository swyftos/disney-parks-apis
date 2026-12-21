package p243s7;

import K8.p0;
import Ka.l;
import L7.C;
import L7.ClientAnalyticsEvent;
import L7.ClientAnalyticsScreen;
import L7.EnumC1451l;
import L7.EnumC1461v;
import L7.I0;
import L7.y0;
import R9.R0;
import Ua.s;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilter;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import p089g9.FacilityFilterPredicator;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p246sa.f;
import p246sa.h;
import p311xa.Z0;
import p314y0.e;
import p337za.G;
import p337za.q;
import p337za.w;

/* JADX INFO: compiled from: GaTracker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0092\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010 \u001a\u00020\u000e2\b\u0010\u001f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b \u0010\u0018J\u0017\u0010#\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b)\u0010(J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J!\u00102\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b2\u00103J\u001d\u00106\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%2\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J!\u0010<\u001a\u00020\u000e2\u0006\u00109\u001a\u0002082\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u000e2\b\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\b¢\u0006\u0004\bC\u0010\u0018J\u001d\u0010E\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020\b2\u0006\u0010B\u001a\u00020\b¢\u0006\u0004\bE\u0010\u001cJ\r\u0010F\u001a\u00020\u000e¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u000e2\b\u0010H\u001a\u0004\u0018\u000100¢\u0006\u0004\bI\u0010JJ\u001f\u0010M\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\b2\b\u0010L\u001a\u0004\u0018\u00010K¢\u0006\u0004\bM\u0010NJ\u0015\u0010P\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020*¢\u0006\u0004\bP\u0010-J\u0015\u0010S\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bS\u0010TJ\u0015\u0010W\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\u001f\u0010Z\u001a\u00020\u000e2\u0006\u0010Y\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bZ\u0010\u001cJ/\u0010\\\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010[\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\b\u0010L\u001a\u0004\u0018\u00010K¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\u000e2\b\u0010L\u001a\u0004\u0018\u00010K¢\u0006\u0004\b^\u0010_J\u001f\u0010a\u001a\u00020\u000e2\u0006\u0010`\u001a\u00020.2\b\u0010L\u001a\u0004\u0018\u00010K¢\u0006\u0004\ba\u0010bJ\u001f\u0010d\u001a\u00020\u000e2\u0006\u0010c\u001a\u00020.2\b\u0010L\u001a\u0004\u0018\u00010K¢\u0006\u0004\bd\u0010bJ\u0017\u0010f\u001a\u00020\u000e2\b\u0010e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bf\u0010\u0018J\r\u0010g\u001a\u00020\u000e¢\u0006\u0004\bg\u0010GJ\r\u0010h\u001a\u00020\u000e¢\u0006\u0004\bh\u0010GJ\r\u0010i\u001a\u00020\u000e¢\u0006\u0004\bi\u0010GJ\r\u0010j\u001a\u00020\u000e¢\u0006\u0004\bj\u0010GJ\r\u0010k\u001a\u00020\u000e¢\u0006\u0004\bk\u0010GJ\r\u0010l\u001a\u00020\u000e¢\u0006\u0004\bl\u0010GJ\r\u0010m\u001a\u00020\u000e¢\u0006\u0004\bm\u0010GJ\r\u0010n\u001a\u00020\u000e¢\u0006\u0004\bn\u0010GJ\u0015\u0010o\u001a\u00020\u000e2\u0006\u0010[\u001a\u00020\b¢\u0006\u0004\bo\u0010\u0018J\r\u0010p\u001a\u00020\u000e¢\u0006\u0004\bp\u0010GJ\u0015\u0010r\u001a\u00020\u000e2\u0006\u0010q\u001a\u00020\b¢\u0006\u0004\br\u0010\u0018J\r\u0010s\u001a\u00020\u000e¢\u0006\u0004\bs\u0010GJ\r\u0010t\u001a\u00020\u000e¢\u0006\u0004\bt\u0010GJ\u0017\u0010u\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bu\u0010\u0018J\u0017\u0010v\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bv\u0010\u0018J\u0017\u0010w\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bw\u0010\u0018J\u0015\u0010y\u001a\u00020\u000e2\u0006\u0010x\u001a\u00020\b¢\u0006\u0004\by\u0010\u0018J\r\u0010z\u001a\u00020\u000e¢\u0006\u0004\bz\u0010GJ\r\u0010{\u001a\u00020\u000e¢\u0006\u0004\b{\u0010GJ\r\u0010|\u001a\u00020\u000e¢\u0006\u0004\b|\u0010GJ\u0015\u0010~\u001a\u00020\u000e2\u0006\u0010}\u001a\u00020*¢\u0006\u0004\b~\u0010-J\u0016\u0010\u007f\u001a\u00020\u000e2\u0006\u0010`\u001a\u00020.¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u000f\u0010\u0081\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0081\u0001\u0010GJ\u000f\u0010\u0082\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0082\u0001\u0010GJ\u0018\u0010\u0084\u0001\u001a\u00020\u000e2\u0007\u0010\u0083\u0001\u001a\u00020\b¢\u0006\u0005\b\u0084\u0001\u0010\u0018J\u000f\u0010\u0085\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0085\u0001\u0010GJ\u000f\u0010\u0086\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0086\u0001\u0010GJ\u000f\u0010\u0087\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0087\u0001\u0010GJ\u000f\u0010\u0088\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0088\u0001\u0010GJ\u000f\u0010\u0089\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0089\u0001\u0010GJ\u000f\u0010\u008a\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u008a\u0001\u0010GJ\u0019\u0010\u008c\u0001\u001a\u00020\u000e2\u0007\u0010\u008b\u0001\u001a\u00020.¢\u0006\u0006\b\u008c\u0001\u0010\u0080\u0001J\u0017\u0010\u008d\u0001\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\b¢\u0006\u0005\b\u008d\u0001\u0010\u0018J\u000f\u0010\u008e\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u008e\u0001\u0010GJ\u0019\u0010\u008f\u0001\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\b¢\u0006\u0005\b\u008f\u0001\u0010\u0018J\u0019\u0010\u0090\u0001\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\b¢\u0006\u0005\b\u0090\u0001\u0010\u0018J\u0017\u0010\u0091\u0001\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\b¢\u0006\u0005\b\u0091\u0001\u0010\u0018R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001¨\u0006\u009a\u0001"}, d2 = {"Ls7/U;", "", "Landroid/content/Context;", "context", "Lw7/a;", "clientAnalyticsLogic", "<init>", "(Landroid/content/Context;Lw7/a;)V", "", "category", "action", "label", "", "value", "Lza/G;", "U", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "eventName", "Lkotlin/Function1;", "Ls7/U$a;", "build", "C0", "(Ljava/lang/String;LKa/l;)V", "B0", "(Ljava/lang/String;)V", "screenName", "contentName", "w1", "(Ljava/lang/String;Ljava/lang/String;)V", "analyticsName", "Y", "url", "T1", "LL7/y0;", "siteIdType", "S1", "(LL7/y0;)V", "Lsa/h;", "tab", "q0", "(Lsa/h;)V", "y0", "", "destinationId", "p0", "(I)V", "", "selectMode", "LR9/R0;", "listType", "r1", "(Ljava/lang/Boolean;LR9/R0;)V", "Lg9/b;", "filterPredicator", "r0", "(Lsa/h;Lg9/b;)V", "LL7/I0;", "ownershipType", "Lsa/f;", "scanType", "H1", "(LL7/I0;Lsa/f;)V", "Landroid/content/Intent;", "intent", "K0", "(Landroid/content/Intent;)V", "maLabel", "R", "maTarget", "P", "J0", "()V", "photoListType", "Z0", "(LR9/R0;)V", "LL7/v;", "hotelCode", "U0", "(Ljava/lang/String;LL7/v;)V", "id", "T0", "LL7/C;", "onlineCheckInGuideCode", "M0", "(LL7/C;)V", "LK8/p0;", "takeOverType", "G1", "(LK8/p0;)V", "targetName", "X0", "actionName", "V0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LL7/v;)V", "R0", "(LL7/v;)V", "isSuccess", "P0", "(ZLL7/v;)V", "isError", "N0", "swId", "y1", "T", "P1", "Q1", "R1", "D0", "F0", "G0", "H0", "E1", "z0", "goodsCode", "K1", "M1", "b0", "C1", "A1", "Z", "facilityId", "h1", "n1", "p1", "l1", "number", "g1", "e1", "(Z)V", "c1", "j1", "linkType", "W", "O1", "j0", "f0", "l0", "h0", "d0", "isAssigned", "w0", "u1", "z1", "t1", "s1", "n0", "a", "Landroid/content/Context;", "b", "Lw7/a;", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "c", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "firebaseAnalytics", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p295w7.a clientAnalyticsLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final FirebaseAnalytics firebaseAnalytics;

    /* JADX INFO: compiled from: GaTracker.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR)\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0010"}, d2 = {"Ls7/U$a;", "", "<init>", "()V", "", "paramKey", "paramValue", "Lza/G;", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "", "Lza/q;", "a", "Ljava/util/List;", "()Ljava/util/List;", "stringParamList", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final List<q<String, String>> stringParamList = new ArrayList();

        public final List<q<String, String>> a() {
            return this.stringParamList;
        }

        public final void b(String paramKey, String paramValue) {
            C4448t.f(paramKey, "paramKey");
            C4448t.f(paramValue, "paramValue");
            this.stringParamList.add(w.a(paramKey, paramValue));
        }
    }

    /* JADX INFO: compiled from: GaTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f51375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f51376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f51377d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int[] f51378e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int[] f51379f;

        static {
            int[] iArr = new int[y0.values().length];
            try {
                iArr[y0.TVC2_BUY_TICKET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y0.TVC2_RES_RESTAURANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y0.TVC2_RES_SHOWRESTAURANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[y0.TVC2_RES_HOTEL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[y0.TVC2_RES_PACKAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[y0.TVC2_RES_ORDER_LIST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f51374a = iArr;
            int[] iArr2 = new int[h.values().length];
            try {
                iArr2[h.f51666c.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[h.f51667d.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[h.f51668e.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[h.f51669f.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[h.f51670g.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            f51375b = iArr2;
            int[] iArr3 = new int[EnumC1451l.values().length];
            try {
                iArr3[EnumC1451l.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC1451l.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EnumC1451l.GREETING.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            f51376c = iArr3;
            int[] iArr4 = new int[I0.values().length];
            try {
                iArr4[I0.PURCHASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[I0.QR_CODE_READING.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            f51377d = iArr4;
            int[] iArr5 = new int[R0.values().length];
            try {
                iArr5[R0.PURCHASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr5[R0.DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            f51378e = iArr5;
            int[] iArr6 = new int[p0.values().length];
            try {
                iArr6[p0.PREMIER_ACCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr6[p0.ENTRY_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr6[p0.EXPERIENCE_SHARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr6[p0.PRIORITY_PASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr6[p0.DISNEY_MOBILE_ORDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr6[p0.PALPALOOZA.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr6[p0.TDS25.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            f51379f = iArr6;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(((FacilityFilterGroup) t10).In(), ((FacilityFilterGroup) t11).In());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Long.valueOf(((FacilityFilter) t10).U9()), Long.valueOf(((FacilityFilter) t11).U9()));
        }
    }

    public U(Context context, p295w7.a clientAnalyticsLogic) {
        C4448t.f(context, "context");
        C4448t.f(clientAnalyticsLogic, "clientAnalyticsLogic");
        this.context = context;
        this.clientAnalyticsLogic = clientAnalyticsLogic;
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        C4448t.e(firebaseAnalytics, "getInstance(...)");
        this.firebaseAnalytics = firebaseAnalytics;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A0(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("area", "in_park");
        return G.f62060a;
    }

    private final void B0(String eventName) {
        this.firebaseAnalytics.a(eventName, null);
        V(this, eventName, "", null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B1(String str, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("action", "cancel");
        if (str != null) {
            logParamsEvent.b("facility_name", str);
        }
        logParamsEvent.b("app_screen", "StandbyPass_StandbyPassCancelSelect");
        return G.f62060a;
    }

    private final void C0(String eventName, l<? super a, G> build) {
        a aVar = new a();
        build.invoke(aVar);
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        A5.a aVar2 = new A5.a();
        Iterator<T> it = aVar.a().iterator();
        while (it.hasNext()) {
            q qVar = (q) it.next();
            aVar2.b((String) qVar.a(), (String) qVar.b());
        }
        firebaseAnalytics.a(eventName, aVar2.getF188a());
        List<q<String, String>> listA = aVar.a();
        ArrayList<q> arrayList = new ArrayList();
        for (Object obj : listA) {
            if (!C4448t.a((String) ((q) obj).a(), "app_screen")) {
                arrayList.add(obj);
            }
        }
        for (q qVar2 : arrayList) {
            V(this, eventName, (String) qVar2.a(), (String) qVar2.b(), null, 8, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D1(String str, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("action", "get");
        if (str != null) {
            logParamsEvent.b("facility_name", str);
        }
        logParamsEvent.b("app_screen", "StandbyPass_Confirmation");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("app_screen", "Login");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F1(String str, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("action", str);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("content_name", "pin");
        return G.f62060a;
    }

    public static /* synthetic */ void I1(U u10, I0 i10, f fVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fVar = null;
        }
        u10.H1(i10, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J1(String str, String str2, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("action", "add");
        logParamsEvent.b("method", str);
        if (str2 != null) {
            logParamsEvent.b("app_screen", str2);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(String str, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("target", "push");
        logParamsEvent.b("content_name", str);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L1(String str, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("goods_code", str);
        logParamsEvent.b("app_screen", "ParkShopping_BarcodeScan");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N1(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("content_name", "feature");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O0(boolean z10, EnumC1461v enumC1461v, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        String str = z10 ? "fail" : "success";
        logParamsEvent.b("method", "animation");
        logParamsEvent.b("status", str);
        logParamsEvent.b("app_screen", "OnlineCheckIn_Before_Key_Download_" + enumC1461v);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(String str, String str2, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("target", str);
        logParamsEvent.b("content_name", str2);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q0(boolean z10, EnumC1461v enumC1461v, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        String str = z10 ? "success" : "fail";
        logParamsEvent.b("method", "standard");
        logParamsEvent.b("status", str);
        logParamsEvent.b("app_screen", "OnlineCheckIn_Before_Key_Download_" + enumC1461v);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(String str, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("target", "push");
        logParamsEvent.b("content_name", str);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S0(EnumC1461v enumC1461v, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("method", "standard");
        logParamsEvent.b("action", "start");
        logParamsEvent.b("app_screen", "OnlineCheckIn_Before_Key_Download_" + enumC1461v);
        return G.f62060a;
    }

    private final void U(String category, String action, String label, Long value) {
        p295w7.a.f(this.clientAnalyticsLogic, this.context, null, new ClientAnalyticsEvent(category, action, label, value != null ? value.toString() : null), 2, null);
    }

    static /* synthetic */ void V(U u10, String str, String str2, String str3, Long l10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            l10 = null;
        }
        u10.U(str, str2, str3, l10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W0(String str, String str2, String str3, EnumC1461v enumC1461v, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("content_name", str);
        logParamsEvent.b("action", str2);
        logParamsEvent.b("app_screen", str3 + enumC1461v);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(String str, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("action", str);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y0(String str, String str2, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("content_name", "room_key");
        logParamsEvent.b("target", str);
        if (str2 != null) {
            logParamsEvent.b("app_screen", "Reserve_Detail_Hotel_" + str2);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(String str, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("action", "get");
        if (str != null) {
            logParamsEvent.b("facility_name", str);
        }
        logParamsEvent.b("app_screen", "DisneyPremierAccess_Get");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a1(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("content_name", "photo_selectButton");
        logParamsEvent.b("action", "purchase");
        logParamsEvent.b("app_screen", "Onlinephoto_MyPhoto_Purchase");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("content_name", "photo_selectButton");
        logParamsEvent.b("action", "download");
        logParamsEvent.b("app_screen", "Onlinephoto_MyPhoto_Download");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("action", "start");
        logParamsEvent.b("app_screen", "EntryRequest_Confirmation");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d1(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("action", "stop");
        logParamsEvent.b("app_screen", "Onlinephoto_PhotoSelect_Download");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("target", "group");
        logParamsEvent.b("action", "delete");
        logParamsEvent.b("app_screen", "PartyGroup_MemberList");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f1(boolean z10, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("status", z10 ? "success" : "fail");
        logParamsEvent.b("app_screen", "Onlinephoto_PhotoSelect_Download");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("target", "member");
        logParamsEvent.b("action", "join");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("target", "member");
        logParamsEvent.b("action", "delete");
        logParamsEvent.b("app_screen", "PartyGroup_MemberList");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i1(String str, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("content_name", "pin_inPhotoMap");
        logParamsEvent.b("facility_id", str);
        logParamsEvent.b("app_screen", "Onlinephoto_PhotoMap");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k0(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("target", "member");
        logParamsEvent.b("action", "invite");
        logParamsEvent.b("app_screen", "PartyGroup_MemberList");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k1(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("content_name", "reorder_button");
        logParamsEvent.b("app_screen", "Onlinephoto_Order_History_Detail");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("target", "member");
        logParamsEvent.b("action", "leave");
        logParamsEvent.b("app_screen", "PartyGroup_MemberList");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m1(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("action", "cancel");
        logParamsEvent.b("app_screen", "Onlinephoto_RideshotScan");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(String str, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("url", str);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o1(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("action", "scan");
        logParamsEvent.b("status", "not_uploaded");
        logParamsEvent.b("app_screen", "Onlinephoto_RideshotScan");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q1(a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("action", "tie");
        logParamsEvent.b("app_screen", "Onlinephoto_RideshotScan");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence s0(FacilityFilterPredicator bVar, EnumC1451l facilityCategory) {
        String str;
        C4448t.f(facilityCategory, "facilityCategory");
        int i10 = b.f51376c[facilityCategory.ordinal()];
        if (i10 == 1) {
            str = "*アトラクション";
        } else if (i10 != 2) {
            str = i10 != 3 ? "" : "*キャラクターグリーティング";
        } else {
            str = "*パレード/ショー";
        }
        return str + C4423q.v0(C4423q.T0(bVar.c(facilityCategory), new c()), "", null, null, 0, null, new l() { // from class: s7.K
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.t0((FacilityFilterGroup) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence t0(FacilityFilterGroup facilityFilterGroup) {
        C4448t.f(facilityFilterGroup, "facilityFilterGroup");
        p144kotlin.jvm.internal.U u10 = p144kotlin.jvm.internal.U.f47262a;
        String str = String.format("[%1$s]", Arrays.copyOf(new Object[]{facilityFilterGroup.Hn()}, 1));
        C4448t.e(str, "format(...)");
        return str + C4423q.v0(C4423q.T0(facilityFilterGroup.getFilters(), new d()), "|", null, null, 0, null, new l() { // from class: s7.M
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.u0((FacilityFilter) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence u0(FacilityFilter facilityFilter) {
        return facilityFilter.Fn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v0(String str, String str2, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("search_term", str);
        logParamsEvent.b("app_screen", str2);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v1(String str, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("target", "custom_banner");
        logParamsEvent.b("content_name", str);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0(boolean z10, a logParamsEvent) {
        C4448t.f(logParamsEvent, "$this$logParamsEvent");
        logParamsEvent.b("action", z10 ? "assign" : "assign_cancel");
        logParamsEvent.b("app_screen", "FutureMultiExperience_AssignMember");
        return G.f62060a;
    }

    public static /* synthetic */ void x1(U u10, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        u10.w1(str, str2);
    }

    public final void A1(final String analyticsName) {
        C0("standby_pass", new l() { // from class: s7.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.B1(analyticsName, (U.a) obj);
            }
        });
    }

    public final void C1(final String analyticsName) {
        C0("standby_pass", new l() { // from class: s7.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.D1(analyticsName, (U.a) obj);
            }
        });
    }

    public final void D0() {
        C0("login", new l() { // from class: s7.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.E0((U.a) obj);
            }
        });
    }

    public final void E1(final String actionName) {
        C4448t.f(actionName, "actionName");
        C0("tab", new l() { // from class: s7.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.F1(actionName, (U.a) obj);
            }
        });
    }

    public final void F0() {
        B0("logout");
    }

    public final void G0() {
        B0("full_screen");
    }

    public final void G1(p0 takeOverType) {
        String str;
        C4448t.f(takeOverType, "takeOverType");
        switch (b.f51379f[takeOverType.ordinal()]) {
            case 1:
                str = "TakeOver_DisneyPremierAccess";
                break;
            case 2:
                str = "TakeOver_Entryrequest";
                break;
            case 3:
                str = "TakeOver_PartyGroup";
                break;
            case 4:
                str = "TakeOver_PriorityPass";
                break;
            case 5:
                str = "TakeOver_DisneyMobileOrder";
                break;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "TakeOver_Palpalooza4";
                break;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "TakeOver_S25";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        x1(this, str, null, 2, null);
    }

    public final void H0() {
        C0("select_content", new l() { // from class: s7.E
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.I0((U.a) obj);
            }
        });
    }

    public final void H1(I0 ownershipType, f scanType) {
        final String str;
        C4448t.f(ownershipType, "ownershipType");
        int i10 = b.f51377d[ownershipType.ordinal()];
        final String str2 = null;
        if (i10 != 1) {
            str = i10 != 2 ? null : "scan";
        } else {
            str = "select";
        }
        I0 i11 = I0.QR_CODE_READING;
        if (ownershipType == i11 && scanType == f.TPS) {
            str2 = "ParkShopping_TicketScan";
        } else if (ownershipType == i11 && scanType == f.ENTRY_REQUEST) {
            str2 = "EntryRequest_TicketScan";
        } else if (ownershipType == i11 && scanType == f.FASTPASS) {
            str2 = "StandbyPass_TicketScan";
        } else if (ownershipType == i11 && scanType == f.PREMIER_ACCESS) {
            str2 = "DisneyPremierAccess_TicketScan";
        } else if (ownershipType == i11 && scanType == f.PRIORITY_PASS) {
            str2 = "PriorityPass_TicketScan";
        } else if (ownershipType == i11 && (scanType == f.MOBILE_ORDER || scanType == f.MOBILE_ORDER_PARK)) {
            str2 = "DisneyMobileOrder_TicketScan";
        }
        if (str != null) {
            C0("ticket", new l() { // from class: s7.T
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return U.J1(str, str2, (U.a) obj);
                }
            });
        }
    }

    public final void J0() {
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        A5.a aVar = new A5.a();
        aVar.b("target", "smc_push");
        aVar.b("content_name", "mobileOrder");
        firebaseAnalytics.a("open", aVar.getF188a());
    }

    public final void K0(Intent intent) {
        final String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("key_analytics_label")) == null) {
            return;
        }
        C0("open", new l() { // from class: s7.Q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.L0(stringExtra, (U.a) obj);
            }
        });
    }

    public final void K1(final String goodsCode) {
        C4448t.f(goodsCode, "goodsCode");
        C0("scan", new l() { // from class: s7.H
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.L1(goodsCode, (U.a) obj);
            }
        });
    }

    public final void M0(C onlineCheckInGuideCode) {
        C4448t.f(onlineCheckInGuideCode, "onlineCheckInGuideCode");
        x1(this, "OnlineCheckIn_Guide_" + onlineCheckInGuideCode, null, 2, null);
    }

    public final void M1() {
        C0("close", new l() { // from class: s7.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.N1((U.a) obj);
            }
        });
    }

    public final void N0(final boolean isError, final EnumC1461v hotelCode) {
        if (hotelCode == null) {
            return;
        }
        C0("key_download", new l() { // from class: s7.I
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.O0(isError, hotelCode, (U.a) obj);
            }
        });
    }

    public final void O1() {
        B0("share");
    }

    public final void P(final String maTarget, final String maLabel) {
        C4448t.f(maTarget, "maTarget");
        C4448t.f(maLabel, "maLabel");
        C0("ma_app_action", new l() { // from class: s7.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.Q(maTarget, maLabel, (U.a) obj);
            }
        });
    }

    public final void P0(final boolean isSuccess, final EnumC1461v hotelCode) {
        if (hotelCode == null) {
            return;
        }
        C0("key_download", new l() { // from class: s7.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.Q0(isSuccess, hotelCode, (U.a) obj);
            }
        });
    }

    public final void P1() {
        B0("tutorial_begin");
    }

    public final void Q1() {
        B0("tutorial_complete");
    }

    public final void R(final String maLabel) {
        C4448t.f(maLabel, "maLabel");
        C0("ma_app_action", new l() { // from class: s7.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.S(maLabel, (U.a) obj);
            }
        });
    }

    public final void R0(final EnumC1461v hotelCode) {
        if (hotelCode == null) {
            return;
        }
        C0("key_download", new l() { // from class: s7.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.S0(hotelCode, (U.a) obj);
            }
        });
    }

    public final void R1() {
        B0("skip");
    }

    public final void S1(y0 siteIdType) {
        String str;
        switch (siteIdType == null ? -1 : b.f51374a[siteIdType.ordinal()]) {
            case 1:
                str = "TVC2_Ticket";
                break;
            case 2:
                str = "TVC2_Restaurant";
                break;
            case 3:
                str = "TVC2_ShowRestaurant";
                break;
            case 4:
                str = "TVC2_Hotel";
                break;
            case 5:
                str = "TVC2_VacationPackage";
                break;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "TVC2_ReserveHistory";
                break;
            default:
                return;
        }
        x1(this, str, null, 2, null);
    }

    public final void T() {
        this.firebaseAnalytics.b(null);
    }

    public final void T0(int id) {
        x1(this, "OnlineCheckIn_Notice_" + id, null, 2, null);
    }

    public final void T1(String url) {
        String str;
        if (C4448t.a(url, Z0.a(y0.APP_USE))) {
            str = "Manual";
        } else if (C4448t.a(url, Z0.a(y0.APP_FAQ))) {
            str = "FAQ";
        } else if (C4448t.a(url, Z0.a(y0.APP_INQUIRY))) {
            str = "ContactUs";
        } else if (C4448t.a(url, Z0.a(y0.APP_PRIVACY))) {
            str = "PrivacyPolicy";
        } else if (C4448t.a(url, Z0.a(y0.APP_TERM))) {
            str = "TermsOfService";
        } else if (C4448t.a(url, Z0.a(y0.APP_THEME_PARK_TERMS_OF_USE))) {
            str = "ThemeParkTermsOfUse";
        } else if (C4448t.a(url, Z0.a(y0.PHOTO_AGREEMENT))) {
            str = "Agreements_OnlinePhoto";
        } else if (C4448t.a(url, Z0.a(y0.APP_PREMIER_ACCESS_AGREEMENT))) {
            str = "Agreements_DisneyPremierAccess";
        } else if (C4448t.a(url, Z0.a(y0.PHOTO_SCT))) {
            str = "SpecifiedCommercialTransactionsAct_OnlinePhoto";
        } else if (C4448t.a(url, Z0.a(y0.APP_PREMIER_ACCESS_SCT))) {
            str = "SpecifiedCommercialTransactionsAct_DisneyPremierAccess";
        } else if (C4448t.a(url, Z0.a(y0.APP_MOBILE_ORDER_AGREEMENT))) {
            str = "Agreements_DisneyMobileOrder";
        } else if (C4448t.a(url, Z0.a(y0.APP_MOBILE_ORDER_SCT))) {
            str = "SpecifiedCommercialTransactionsAct_DisneyMobileOrder";
        } else if (C4448t.a(url, Z0.a(y0.APP_LEGAL))) {
            str = "Restriction";
        } else if (!C4448t.a(url, Z0.a(y0.APP_COPYRIGHT))) {
            return;
        } else {
            str = "Copyright";
        }
        x1(this, str, null, 2, null);
    }

    public final void U0(String screenName, EnumC1461v hotelCode) {
        C4448t.f(screenName, "screenName");
        if (hotelCode == null) {
            return;
        }
        x1(this, screenName + hotelCode, null, 2, null);
    }

    public final void V0(final String contentName, final String actionName, final String screenName, final EnumC1461v hotelCode) {
        C4448t.f(contentName, "contentName");
        C4448t.f(actionName, "actionName");
        C4448t.f(screenName, "screenName");
        if (hotelCode == null) {
            return;
        }
        C0("select_content", new l() { // from class: s7.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.W0(contentName, actionName, screenName, hotelCode, (U.a) obj);
            }
        });
    }

    public final void W(final String linkType) {
        C4448t.f(linkType, "linkType");
        C0("dynamic_link_open", new l() { // from class: s7.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.X(linkType, (U.a) obj);
            }
        });
    }

    public final void X0(final String targetName, final String analyticsName) {
        C4448t.f(targetName, "targetName");
        C0("select_content", new l() { // from class: s7.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.Y0(targetName, analyticsName, (U.a) obj);
            }
        });
    }

    public final void Y(String screenName, String analyticsName) {
        C4448t.f(screenName, "screenName");
        C4448t.f(analyticsName, "analyticsName");
        x1(this, screenName + analyticsName, null, 2, null);
    }

    public final void Z(final String analyticsName) {
        C0("disney_premier_access", new l() { // from class: s7.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.a0(analyticsName, (U.a) obj);
            }
        });
    }

    public final void Z0(R0 photoListType) {
        int i10 = photoListType == null ? -1 : b.f51378e[photoListType.ordinal()];
        if (i10 == 1) {
            C0("select_content", new l() { // from class: s7.q
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return U.a1((U.a) obj);
                }
            });
        } else {
            if (i10 != 2) {
                return;
            }
            C0("select_content", new l() { // from class: s7.r
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return U.b1((U.a) obj);
                }
            });
        }
    }

    public final void b0() {
        C0("entry_request", new l() { // from class: s7.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.c0((U.a) obj);
            }
        });
    }

    public final void c1() {
        C0("online_photo_download", new l() { // from class: s7.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.d1((U.a) obj);
            }
        });
    }

    public final void d0() {
        C0("experience_sharing", new l() { // from class: s7.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.e0((U.a) obj);
            }
        });
    }

    public final void e1(final boolean isSuccess) {
        C0("online_photo_download", new l() { // from class: s7.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.f1(isSuccess, (U.a) obj);
            }
        });
    }

    public final void f0() {
        C0("experience_sharing", new l() { // from class: s7.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.g0((U.a) obj);
            }
        });
    }

    public final void g1(int number) {
        Bundle bundle = new Bundle();
        bundle.putString("action", "start");
        bundle.putInt("number", number);
        bundle.putString("app_screen", "Onlinephoto_PhotoSelect_Download");
        this.firebaseAnalytics.a("online_photo_download", bundle);
        V(this, "action", "start", null, null, 12, null);
        V(this, "number", String.valueOf(number), null, null, 12, null);
    }

    public final void h0() {
        C0("experience_sharing", new l() { // from class: s7.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.i0((U.a) obj);
            }
        });
    }

    public final void h1(final String facilityId) {
        C4448t.f(facilityId, "facilityId");
        C0("select_content", new l() { // from class: s7.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.i1(facilityId, (U.a) obj);
            }
        });
    }

    public final void j0() {
        C0("experience_sharing", new l() { // from class: s7.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.k0((U.a) obj);
            }
        });
    }

    public final void j1() {
        C0("select_content", new l() { // from class: s7.P
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.k1((U.a) obj);
            }
        });
    }

    public final void l0() {
        C0("experience_sharing", new l() { // from class: s7.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.m0((U.a) obj);
            }
        });
    }

    public final void l1() {
        C0("rideshot", new l() { // from class: s7.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.m1((U.a) obj);
            }
        });
    }

    public final void n0(final String url) {
        C4448t.f(url, "url");
        C0("external_browser_open", new l() { // from class: s7.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.o0(url, (U.a) obj);
            }
        });
    }

    public final void n1() {
        C0("rideshot", new l() { // from class: s7.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.o1((U.a) obj);
            }
        });
    }

    public final void p0(int destinationId) {
        String str;
        if (destinationId == R$id.refactoredFastPassTicketSelectFragment) {
            str = "StandbyPass_TicketSelect";
        } else if (destinationId == R$id.standbyPassFacilitySelectFragment) {
            str = "StandbyPass_AttractionSelect";
        } else if (destinationId == R$id.standbyPassFacilityDetailFragment) {
            str = "StandbyPass_StandbyPassDetail";
        } else if (destinationId == R$id.refactoredFastPassConflictFragment) {
            str = "Reserve_Conflict";
        } else if (destinationId != R$id.refactoredFastPassConfirmFragment) {
            return;
        } else {
            str = "StandbyPass_Confirmation";
        }
        x1(this, str, null, 2, null);
    }

    public final void p1() {
        C0("rideshot", new l() { // from class: s7.O
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.q1((U.a) obj);
            }
        });
    }

    public final void q0(h tab) {
        String str;
        C4448t.f(tab, "tab");
        int i10 = b.f51375b[tab.ordinal()];
        if (i10 == 1) {
            str = "Filter_My";
        } else if (i10 == 2) {
            str = "Filter_Play";
        } else if (i10 == 3) {
            str = "Filter_Eat";
        } else if (i10 == 4) {
            str = "Filter_Buy";
        } else {
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str = "Filter_GuestService";
        }
        x1(this, str, null, 2, null);
    }

    public final void r0(h tab, final FacilityFilterPredicator filterPredicator) {
        String str;
        final String str2;
        C4448t.f(tab, "tab");
        C4448t.f(filterPredicator, "filterPredicator");
        int[] iArr = b.f51375b;
        int i10 = iArr[tab.ordinal()];
        if (i10 == 1 || i10 == 2) {
            str = "Play";
        } else if (i10 == 3) {
            str = "Eat";
        } else if (i10 == 4) {
            str = "Buy";
        } else {
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str = "GuestService";
        }
        final String str3 = str + C4423q.v0(filterPredicator.b(), "", null, null, 0, null, new l() { // from class: s7.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.s0(filterPredicator, (EnumC1451l) obj);
            }
        }, 30, null);
        int i11 = iArr[tab.ordinal()];
        if (i11 == 1) {
            str2 = "Filter_My";
        } else if (i11 == 2) {
            str2 = "Filter_Play";
        } else if (i11 == 3) {
            str2 = "Filter_Eat";
        } else if (i11 == 4) {
            str2 = "Filter_Buy";
        } else {
            if (i11 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "Filter_GuestService";
        }
        C0("search", new l() { // from class: s7.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.v0(str3, str2, (U.a) obj);
            }
        });
    }

    public final void r1(Boolean selectMode, R0 listType) {
        Boolean bool = Boolean.TRUE;
        if (C4448t.a(selectMode, bool) && listType == R0.PURCHASE) {
            x1(this, "Onlinephoto_PhotoSelect_Purchase", null, 2, null);
            return;
        }
        if (C4448t.a(selectMode, bool) && listType == R0.DOWNLOAD) {
            x1(this, "Onlinephoto_PhotoSelect_Download", null, 2, null);
            return;
        }
        Boolean bool2 = Boolean.FALSE;
        if (C4448t.a(selectMode, bool2) && listType == R0.PURCHASE) {
            x1(this, "Onlinephoto_MyPhoto_Purchase", null, 2, null);
            return;
        }
        if (C4448t.a(selectMode, bool2) && listType == R0.DOWNLOAD) {
            x1(this, "Onlinephoto_MyPhoto_Download", null, 2, null);
        } else if (listType == R0.EMPTY) {
            x1(this, "Onlinephoto_MyPhoto_None", null, 2, null);
        }
    }

    public final void s1(String analyticsName) {
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        A5.a aVar = new A5.a();
        aVar.b("action", "cancel");
        if (analyticsName != null) {
            aVar.b("facility_name", analyticsName);
        }
        aVar.b("app_screen", "PriorityPass_PriorityPassCancelSelect");
        firebaseAnalytics.a("priority_pass", aVar.getF188a());
    }

    public final void t1(String analyticsName) {
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        A5.a aVar = new A5.a();
        aVar.b("action", "get");
        if (analyticsName != null) {
            aVar.b("facility_name", analyticsName);
        }
        aVar.b("app_screen", "PriorityPass_Confirmation");
        firebaseAnalytics.a("priority_pass", aVar.getF188a());
    }

    public final void u1(final String maLabel) {
        C4448t.f(maLabel, "maLabel");
        C0("ma_app_action", new l() { // from class: s7.J
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.v1(maLabel, (U.a) obj);
            }
        });
    }

    public final void w0(final boolean isAssigned) {
        C0("feature_multi_experience", new l() { // from class: s7.G
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.x0(isAssigned, (U.a) obj);
            }
        });
    }

    public final void w1(String screenName, String contentName) {
        C4448t.f(screenName, "screenName");
        p295w7.a.f(this.clientAnalyticsLogic, this.context, new ClientAnalyticsScreen(screenName), null, 4, null);
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        A5.a aVar = new A5.a();
        aVar.b("screen_name", screenName);
        if (contentName != null && !s.i0(contentName)) {
            aVar.b("content_name", contentName);
        }
        firebaseAnalytics.a("screen_view", aVar.getF188a());
    }

    public final void y0(h tab) {
        String str;
        C4448t.f(tab, "tab");
        int i10 = b.f51375b[tab.ordinal()];
        if (i10 == 1) {
            str = "List_My";
        } else if (i10 == 2) {
            str = "List_Play";
        } else if (i10 == 3) {
            str = "List_Eat";
        } else if (i10 == 4) {
            str = "List_Buy";
        } else {
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str = "List_GuestService";
        }
        x1(this, str, null, 2, null);
    }

    public final void y1(String swId) {
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        if (swId == null) {
            return;
        }
        firebaseAnalytics.b(swId);
    }

    public final void z0() {
        C0("location", new l() { // from class: s7.L
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return U.A0((U.a) obj);
            }
        });
    }

    public final void z1() {
        B0("skip_splash");
    }
}
