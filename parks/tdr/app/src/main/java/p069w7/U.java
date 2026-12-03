package p069w7;

import Ka.l;
import L8.o0;
import O7.C;
import O7.ClientAnalyticsEvent;
import O7.ClientAnalyticsScreen;
import O7.EnumC0719l;
import O7.EnumC0729v;
import O7.I0;
import O7.y0;
import S9.R0;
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
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import ta.f;
import ta.h;
import ya.X0;
import za.G;
import za.q;
import za.w;

/* JADX INFO: compiled from: GaTracker.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0092\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001f\u0010\u0018J\u0017\u0010\"\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b(\u0010'J\u0015\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J!\u00101\u001a\u00020\u000e2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u001d\u00105\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J!\u0010;\u001a\u00020\u000e2\u0006\u00108\u001a\u0002072\n\b\u0002\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u000e2\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b?\u0010@J\u0015\u0010B\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\b¢\u0006\u0004\bB\u0010\u0018J\u001d\u0010D\u001a\u00020\u000e2\u0006\u0010C\u001a\u00020\b2\u0006\u0010A\u001a\u00020\b¢\u0006\u0004\bD\u0010\u001dJ\r\u0010E\u001a\u00020\u000e¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\u000e2\b\u0010G\u001a\u0004\u0018\u00010/¢\u0006\u0004\bH\u0010IJ\u001f\u0010L\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010J¢\u0006\u0004\bL\u0010MJ\u0015\u0010O\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020)¢\u0006\u0004\bO\u0010,J\u0015\u0010R\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bR\u0010SJ\u0015\u0010V\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bV\u0010WJ\u001f\u0010Y\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bY\u0010\u001dJ/\u0010\\\u001a\u00020\u000e2\u0006\u0010Z\u001a\u00020\b2\u0006\u0010[\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010J¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\u000e2\b\u0010K\u001a\u0004\u0018\u00010J¢\u0006\u0004\b^\u0010_J\u001f\u0010a\u001a\u00020\u000e2\u0006\u0010`\u001a\u00020-2\b\u0010K\u001a\u0004\u0018\u00010J¢\u0006\u0004\ba\u0010bJ\u001f\u0010d\u001a\u00020\u000e2\u0006\u0010c\u001a\u00020-2\b\u0010K\u001a\u0004\u0018\u00010J¢\u0006\u0004\bd\u0010bJ\u0017\u0010f\u001a\u00020\u000e2\b\u0010e\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bf\u0010\u0018J\r\u0010g\u001a\u00020\u000e¢\u0006\u0004\bg\u0010FJ\r\u0010h\u001a\u00020\u000e¢\u0006\u0004\bh\u0010FJ\r\u0010i\u001a\u00020\u000e¢\u0006\u0004\bi\u0010FJ\r\u0010j\u001a\u00020\u000e¢\u0006\u0004\bj\u0010FJ\r\u0010k\u001a\u00020\u000e¢\u0006\u0004\bk\u0010FJ\r\u0010l\u001a\u00020\u000e¢\u0006\u0004\bl\u0010FJ\r\u0010m\u001a\u00020\u000e¢\u0006\u0004\bm\u0010FJ\r\u0010n\u001a\u00020\u000e¢\u0006\u0004\bn\u0010FJ\u0015\u0010o\u001a\u00020\u000e2\u0006\u0010[\u001a\u00020\b¢\u0006\u0004\bo\u0010\u0018J\r\u0010p\u001a\u00020\u000e¢\u0006\u0004\bp\u0010FJ\u0015\u0010r\u001a\u00020\u000e2\u0006\u0010q\u001a\u00020\b¢\u0006\u0004\br\u0010\u0018J\r\u0010s\u001a\u00020\u000e¢\u0006\u0004\bs\u0010FJ\r\u0010t\u001a\u00020\u000e¢\u0006\u0004\bt\u0010FJ\u0017\u0010u\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bu\u0010\u0018J\u0017\u0010v\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bv\u0010\u0018J\u0017\u0010w\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\bw\u0010\u0018J\u0015\u0010y\u001a\u00020\u000e2\u0006\u0010x\u001a\u00020\b¢\u0006\u0004\by\u0010\u0018J\r\u0010z\u001a\u00020\u000e¢\u0006\u0004\bz\u0010FJ\r\u0010{\u001a\u00020\u000e¢\u0006\u0004\b{\u0010FJ\r\u0010|\u001a\u00020\u000e¢\u0006\u0004\b|\u0010FJ\u0015\u0010~\u001a\u00020\u000e2\u0006\u0010}\u001a\u00020)¢\u0006\u0004\b~\u0010,J\u0016\u0010\u007f\u001a\u00020\u000e2\u0006\u0010`\u001a\u00020-¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u000f\u0010\u0081\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0081\u0001\u0010FJ\u000f\u0010\u0082\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0082\u0001\u0010FJ\u0018\u0010\u0084\u0001\u001a\u00020\u000e2\u0007\u0010\u0083\u0001\u001a\u00020\b¢\u0006\u0005\b\u0084\u0001\u0010\u0018J\u000f\u0010\u0085\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0085\u0001\u0010FJ\u000f\u0010\u0086\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0086\u0001\u0010FJ\u000f\u0010\u0087\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0087\u0001\u0010FJ\u000f\u0010\u0088\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0088\u0001\u0010FJ\u000f\u0010\u0089\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0089\u0001\u0010FJ\u000f\u0010\u008a\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u008a\u0001\u0010FJ\u0019\u0010\u008c\u0001\u001a\u00020\u000e2\u0007\u0010\u008b\u0001\u001a\u00020-¢\u0006\u0006\b\u008c\u0001\u0010\u0080\u0001J\u0017\u0010\u008d\u0001\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\b¢\u0006\u0005\b\u008d\u0001\u0010\u0018J\u000f\u0010\u008e\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u008e\u0001\u0010FJ\u0019\u0010\u008f\u0001\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0005\b\u008f\u0001\u0010\u0018J\u0019\u0010\u0090\u0001\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0005\b\u0090\u0001\u0010\u0018J\u0017\u0010\u0091\u0001\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\b¢\u0006\u0005\b\u0091\u0001\u0010\u0018R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001¨\u0006\u009a\u0001"}, d2 = {"Lw7/U;", "", "Landroid/content/Context;", "context", "LA7/a;", "clientAnalyticsLogic", "<init>", "(Landroid/content/Context;LA7/a;)V", "", "category", "action", "label", "", "value", "Lza/G;", "U", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "eventName", "Lkotlin/Function1;", "Lw7/U$a;", "build", "C0", "(Ljava/lang/String;LKa/l;)V", "B0", "(Ljava/lang/String;)V", "screenName", "w1", "analyticsName", "Y", "(Ljava/lang/String;Ljava/lang/String;)V", "url", "S1", "LO7/y0;", "siteIdType", "R1", "(LO7/y0;)V", "Lta/h;", "tab", "q0", "(Lta/h;)V", "y0", "", "destinationId", "p0", "(I)V", "", "selectMode", "LS9/R0;", "listType", "r1", "(Ljava/lang/Boolean;LS9/R0;)V", "Lh9/b;", "filterPredicator", "r0", "(Lta/h;Lh9/b;)V", "LO7/I0;", "ownershipType", "Lta/f;", "scanType", "G1", "(LO7/I0;Lta/f;)V", "Landroid/content/Intent;", "intent", "K0", "(Landroid/content/Intent;)V", "maLabel", "R", "maTarget", "P", "J0", "()V", "photoListType", "Z0", "(LS9/R0;)V", "LO7/v;", "hotelCode", "U0", "(Ljava/lang/String;LO7/v;)V", "id", "T0", "LO7/C;", "onlineCheckInGuideCode", "M0", "(LO7/C;)V", "LL8/o0;", "takeOverType", "F1", "(LL8/o0;)V", "targetName", "X0", "contentName", "actionName", "V0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LO7/v;)V", "R0", "(LO7/v;)V", "isSuccess", "P0", "(ZLO7/v;)V", "isError", "N0", "swId", "x1", "T", "O1", "P1", "Q1", "D0", "F0", "G0", "H0", "D1", "z0", "goodsCode", "J1", "L1", "b0", "B1", "z1", "Z", "facilityId", "h1", "n1", "p1", "l1", "number", "g1", "e1", "(Z)V", "c1", "j1", "linkType", "W", "N1", "j0", "f0", "l0", "h0", "d0", "isAssigned", "w0", "u1", "y1", "t1", "s1", "n0", "a", "Landroid/content/Context;", "b", "LA7/a;", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "c", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "firebaseAnalytics", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Xa.a clientAnalyticsLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FirebaseAnalytics firebaseAnalytics;

    /* JADX INFO: compiled from: GaTracker.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR)\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lw7/U$a;", "", "<init>", "()V", "", "paramKey", "paramValue", "Lza/G;", "b", "(Ljava/lang/String;Ljava/lang/String;)V", "", "Lza/q;", "a", "Ljava/util/List;", "()Ljava/util/List;", "stringParamList", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final List<q<String, String>> stringParamList = new ArrayList();

        public final List<q<String, String>> a() {
            return this.stringParamList;
        }

        public final void b(String paramKey, String paramValue) {
            t.f(paramKey, "paramKey");
            t.f(paramValue, "paramValue");
            this.stringParamList.add(w.a(paramKey, paramValue));
        }
    }

    /* JADX INFO: compiled from: GaTracker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;
        public static final /* synthetic */ int[] e;
        public static final /* synthetic */ int[] f;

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
            a = iArr;
            int[] iArr2 = new int[h.values().length];
            try {
                iArr2[h.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[h.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[h.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[h.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[h.g.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            b = iArr2;
            int[] iArr3 = new int[EnumC0719l.values().length];
            try {
                iArr3[EnumC0719l.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC0719l.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EnumC0719l.GREETING.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            c = iArr3;
            int[] iArr4 = new int[I0.values().length];
            try {
                iArr4[I0.PURCHASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[I0.QR_CODE_READING.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            d = iArr4;
            int[] iArr5 = new int[R0.values().length];
            try {
                iArr5[R0.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr5[R0.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            e = iArr5;
            int[] iArr6 = new int[o0.values().length];
            try {
                iArr6[o0.g.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr6[o0.h.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr6[o0.i.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr6[o0.j.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr6[o0.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr6[o0.k.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr6[o0.l.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            f = iArr6;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((FacilityFilterGroup) t).cn(), ((FacilityFilterGroup) t2).cn());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((FacilityFilter) t).N9()), Long.valueOf(((FacilityFilter) t2).N9()));
        }
    }

    public U(Context context, Xa.a aVar) {
        t.f(context, "context");
        t.f(aVar, "clientAnalyticsLogic");
        this.context = context;
        this.clientAnalyticsLogic = aVar;
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        t.e(firebaseAnalytics, "getInstance(...)");
        this.firebaseAnalytics = firebaseAnalytics;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A0(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("area", "in_park");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A1(String str, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("action", "cancel");
        if (str != null) {
            aVar.b("facility_name", str);
        }
        aVar.b("app_screen", "StandbyPass_StandbyPassCancelSelect");
        return G.a;
    }

    private final void B0(String eventName) {
        this.firebaseAnalytics.a(eventName, null);
        V(this, eventName, "", null, null, 12, null);
    }

    private final void C0(String eventName, l<? super a, G> build) {
        a aVar = new a();
        build.invoke(aVar);
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        D5.a aVar2 = new D5.a();
        Iterator<T> it = aVar.a().iterator();
        while (it.hasNext()) {
            q qVar = (q) it.next();
            aVar2.b((String) qVar.a(), (String) qVar.b());
        }
        firebaseAnalytics.a(eventName, aVar2.getA());
        List<q<String, String>> listA = aVar.a();
        ArrayList<q> arrayList = new ArrayList();
        for (Object obj : listA) {
            if (!t.a((String) ((q) obj).a(), "app_screen")) {
                arrayList.add(obj);
            }
        }
        for (q qVar2 : arrayList) {
            V(this, eventName, (String) qVar2.a(), (String) qVar2.b(), null, 8, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C1(String str, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("action", "get");
        if (str != null) {
            aVar.b("facility_name", str);
        }
        aVar.b("app_screen", "StandbyPass_Confirmation");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("app_screen", "Login");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E1(String str, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("action", str);
        return G.a;
    }

    public static /* synthetic */ void H1(U u, I0 i0, f fVar, int i, Object obj) {
        if ((i & 2) != 0) {
            fVar = null;
        }
        u.G1(i0, fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("content_name", "pin");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I1(String str, String str2, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("action", "add");
        aVar.b("method", str);
        if (str2 != null) {
            aVar.b("app_screen", str2);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K1(String str, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("goods_code", str);
        aVar.b("app_screen", "ParkShopping_BarcodeScan");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(String str, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("target", "push");
        aVar.b("content_name", str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M1(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("content_name", "feature");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O0(boolean z, EnumC0729v enumC0729v, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        String str = z ? "fail" : "success";
        aVar.b("method", "animation");
        aVar.b("status", str);
        aVar.b("app_screen", "OnlineCheckIn_Before_Key_Download_" + enumC0729v);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(String str, String str2, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("target", str);
        aVar.b("content_name", str2);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q0(boolean z, EnumC0729v enumC0729v, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        String str = z ? "success" : "fail";
        aVar.b("method", "standard");
        aVar.b("status", str);
        aVar.b("app_screen", "OnlineCheckIn_Before_Key_Download_" + enumC0729v);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(String str, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("target", "push");
        aVar.b("content_name", str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S0(EnumC0729v enumC0729v, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("method", "standard");
        aVar.b("action", "start");
        aVar.b("app_screen", "OnlineCheckIn_Before_Key_Download_" + enumC0729v);
        return G.a;
    }

    private final void U(String category, String action, String label, Long value) {
        Xa.a.f(this.clientAnalyticsLogic, this.context, null, new ClientAnalyticsEvent(category, action, label, value != null ? value.toString() : null), 2, null);
    }

    static /* synthetic */ void V(U u, String str, String str2, String str3, Long l, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        u.U(str, str2, str3, l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G W0(String str, String str2, String str3, EnumC0729v enumC0729v, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("content_name", str);
        aVar.b("action", str2);
        aVar.b("app_screen", str3 + enumC0729v);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(String str, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("action", str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Y0(String str, String str2, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("content_name", "room_key");
        aVar.b("target", str);
        if (str2 != null) {
            aVar.b("app_screen", "Reserve_Detail_Hotel_" + str2);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a0(String str, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("action", "get");
        if (str != null) {
            aVar.b("facility_name", str);
        }
        aVar.b("app_screen", "DisneyPremierAccess_Get");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a1(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("content_name", "photo_selectButton");
        aVar.b("action", "purchase");
        aVar.b("app_screen", "Onlinephoto_MyPhoto_Purchase");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b1(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("content_name", "photo_selectButton");
        aVar.b("action", "download");
        aVar.b("app_screen", "Onlinephoto_MyPhoto_Download");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c0(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("action", "start");
        aVar.b("app_screen", "EntryRequest_Confirmation");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d1(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("action", "stop");
        aVar.b("app_screen", "Onlinephoto_PhotoSelect_Download");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e0(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("target", "group");
        aVar.b("action", "delete");
        aVar.b("app_screen", "PartyGroup_MemberList");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f1(boolean z, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("status", z ? "success" : "fail");
        aVar.b("app_screen", "Onlinephoto_PhotoSelect_Download");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g0(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("target", "member");
        aVar.b("action", "join");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i0(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("target", "member");
        aVar.b("action", "delete");
        aVar.b("app_screen", "PartyGroup_MemberList");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i1(String str, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("content_name", "pin_inPhotoMap");
        aVar.b("facility_id", str);
        aVar.b("app_screen", "Onlinephoto_PhotoMap");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k0(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("target", "member");
        aVar.b("action", "invite");
        aVar.b("app_screen", "PartyGroup_MemberList");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k1(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("content_name", "reorder_button");
        aVar.b("app_screen", "Onlinephoto_Order_History_Detail");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("target", "member");
        aVar.b("action", "leave");
        aVar.b("app_screen", "PartyGroup_MemberList");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m1(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("action", "cancel");
        aVar.b("app_screen", "Onlinephoto_RideshotScan");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(String str, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("url", str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o1(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("action", "scan");
        aVar.b("status", "not_uploaded");
        aVar.b("app_screen", "Onlinephoto_RideshotScan");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q1(a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("action", "tie");
        aVar.b("app_screen", "Onlinephoto_RideshotScan");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence s0(h9.b bVar, EnumC0719l enumC0719l) {
        String str;
        t.f(enumC0719l, "facilityCategory");
        int i = b.c[enumC0719l.ordinal()];
        if (i == 1) {
            str = "*アトラクション";
        } else if (i != 2) {
            str = i != 3 ? "" : "*キャラクターグリーティング";
        } else {
            str = "*パレード/ショー";
        }
        return str + kotlin.collections.q.v0(kotlin.collections.q.T0(bVar.c(enumC0719l), new c()), "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new l() { // from class: w7.K
            public final Object invoke(Object obj) {
                return U.t0((FacilityFilterGroup) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence t0(FacilityFilterGroup facilityFilterGroup) {
        t.f(facilityFilterGroup, "facilityFilterGroup");
        kotlin.jvm.internal.U u = kotlin.jvm.internal.U.a;
        String str = String.format("[%1$s]", Arrays.copyOf(new Object[]{facilityFilterGroup.bn()}, 1));
        t.e(str, "format(...)");
        return str + kotlin.collections.q.v0(kotlin.collections.q.T0(facilityFilterGroup.getFilters(), new d()), "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new l() { // from class: w7.M
            public final Object invoke(Object obj) {
                return U.u0((FacilityFilter) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence u0(FacilityFilter facilityFilter) {
        return facilityFilter.Zm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v0(String str, String str2, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("search_term", str);
        aVar.b("app_screen", str2);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v1(String str, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("target", "custom_banner");
        aVar.b("content_name", str);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0(boolean z, a aVar) {
        t.f(aVar, "$this$logParamsEvent");
        aVar.b("action", z ? "assign" : "assign_cancel");
        aVar.b("app_screen", "FutureMultiExperience_AssignMember");
        return G.a;
    }

    public final void B1(final String analyticsName) {
        C0("standby_pass", new l() { // from class: w7.e
            public final Object invoke(Object obj) {
                return U.C1(analyticsName, (U.a) obj);
            }
        });
    }

    public final void D0() {
        C0("login", new l() { // from class: w7.z
            public final Object invoke(Object obj) {
                return U.E0((U.a) obj);
            }
        });
    }

    public final void D1(final String actionName) {
        t.f(actionName, "actionName");
        C0("tab", new l() { // from class: w7.h
            public final Object invoke(Object obj) {
                return U.E1(actionName, (U.a) obj);
            }
        });
    }

    public final void F0() {
        B0("logout");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void F1(o0 takeOverType) throws NoWhenBranchMatchedException {
        String str;
        t.f(takeOverType, "takeOverType");
        switch (b.f[takeOverType.ordinal()]) {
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
            case 6:
                str = "TakeOver_Palpalooza4";
                break;
            case 7:
                str = "TakeOver_S25";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        w1(str);
    }

    public final void G0() {
        B0("full_screen");
    }

    public final void G1(I0 ownershipType, f scanType) {
        final String str;
        t.f(ownershipType, "ownershipType");
        int i = b.d[ownershipType.ordinal()];
        final String str2 = null;
        if (i != 1) {
            str = i != 2 ? null : "scan";
        } else {
            str = "select";
        }
        I0 i0 = I0.QR_CODE_READING;
        if (ownershipType == i0 && scanType == f.a) {
            str2 = "ParkShopping_TicketScan";
        } else if (ownershipType == i0 && scanType == f.b) {
            str2 = "EntryRequest_TicketScan";
        } else if (ownershipType == i0 && scanType == f.c) {
            str2 = "StandbyPass_TicketScan";
        } else if (ownershipType == i0 && scanType == f.d) {
            str2 = "DisneyPremierAccess_TicketScan";
        } else if (ownershipType == i0 && scanType == f.f) {
            str2 = "PriorityPass_TicketScan";
        } else if (ownershipType == i0 && (scanType == f.g || scanType == f.h)) {
            str2 = "DisneyMobileOrder_TicketScan";
        }
        if (str != null) {
            C0("ticket", new l() { // from class: w7.T
                public final Object invoke(Object obj) {
                    return U.I1(str, str2, (U.a) obj);
                }
            });
        }
    }

    public final void H0() {
        C0("select_content", new l() { // from class: w7.E
            public final Object invoke(Object obj) {
                return U.I0((U.a) obj);
            }
        });
    }

    public final void J0() {
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        D5.a aVar = new D5.a();
        aVar.b("target", "smc_push");
        aVar.b("content_name", "mobileOrder");
        firebaseAnalytics.a("open", aVar.getA());
    }

    public final void J1(final String goodsCode) {
        t.f(goodsCode, "goodsCode");
        C0("scan", new l() { // from class: w7.H
            public final Object invoke(Object obj) {
                return U.K1(goodsCode, (U.a) obj);
            }
        });
    }

    public final void K0(Intent intent) {
        final String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("key_analytics_label")) == null) {
            return;
        }
        C0("open", new l() { // from class: w7.Q
            public final Object invoke(Object obj) {
                return U.L0(stringExtra, (U.a) obj);
            }
        });
    }

    public final void L1() {
        C0("close", new l() { // from class: w7.f
            public final Object invoke(Object obj) {
                return U.M1((U.a) obj);
            }
        });
    }

    public final void M0(C onlineCheckInGuideCode) {
        t.f(onlineCheckInGuideCode, "onlineCheckInGuideCode");
        w1("OnlineCheckIn_Guide_" + onlineCheckInGuideCode);
    }

    public final void N0(final boolean isError, final EnumC0729v hotelCode) {
        if (hotelCode == null) {
            return;
        }
        C0("key_download", new l() { // from class: w7.I
            public final Object invoke(Object obj) {
                return U.O0(isError, hotelCode, (U.a) obj);
            }
        });
    }

    public final void N1() {
        B0("share");
    }

    public final void O1() {
        B0("tutorial_begin");
    }

    public final void P(final String maTarget, final String maLabel) {
        t.f(maTarget, "maTarget");
        t.f(maLabel, "maLabel");
        C0("ma_app_action", new l() { // from class: w7.k
            public final Object invoke(Object obj) {
                return U.Q(maTarget, maLabel, (U.a) obj);
            }
        });
    }

    public final void P0(final boolean isSuccess, final EnumC0729v hotelCode) {
        if (hotelCode == null) {
            return;
        }
        C0("key_download", new l() { // from class: w7.N
            public final Object invoke(Object obj) {
                return U.Q0(isSuccess, hotelCode, (U.a) obj);
            }
        });
    }

    public final void P1() {
        B0("tutorial_complete");
    }

    public final void Q1() {
        B0("skip");
    }

    public final void R(final String maLabel) {
        t.f(maLabel, "maLabel");
        C0("ma_app_action", new l() { // from class: w7.A
            public final Object invoke(Object obj) {
                return U.S(maLabel, (U.a) obj);
            }
        });
    }

    public final void R0(final EnumC0729v hotelCode) {
        if (hotelCode == null) {
            return;
        }
        C0("key_download", new l() { // from class: w7.s
            public final Object invoke(Object obj) {
                return U.S0(hotelCode, (U.a) obj);
            }
        });
    }

    public final void R1(y0 siteIdType) {
        String str;
        switch (siteIdType == null ? -1 : b.a[siteIdType.ordinal()]) {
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
            case 6:
                str = "TVC2_ReserveHistory";
                break;
            default:
                return;
        }
        w1(str);
    }

    public final void S1(String url) {
        String str;
        if (t.a(url, X0.a(y0.APP_USE))) {
            str = "Manual";
        } else if (t.a(url, X0.a(y0.APP_FAQ))) {
            str = "FAQ";
        } else if (t.a(url, X0.a(y0.APP_INQUIRY))) {
            str = "ContactUs";
        } else if (t.a(url, X0.a(y0.APP_PRIVACY))) {
            str = "PrivacyPolicy";
        } else if (t.a(url, X0.a(y0.APP_TERM))) {
            str = "TermsOfService";
        } else if (t.a(url, X0.a(y0.APP_THEME_PARK_TERMS_OF_USE))) {
            str = "ThemeParkTermsOfUse";
        } else if (t.a(url, X0.a(y0.PHOTO_AGREEMENT))) {
            str = "Agreements_OnlinePhoto";
        } else if (t.a(url, X0.a(y0.APP_PREMIER_ACCESS_AGREEMENT))) {
            str = "Agreements_DisneyPremierAccess";
        } else if (t.a(url, X0.a(y0.PHOTO_SCT))) {
            str = "SpecifiedCommercialTransactionsAct_OnlinePhoto";
        } else if (t.a(url, X0.a(y0.APP_PREMIER_ACCESS_SCT))) {
            str = "SpecifiedCommercialTransactionsAct_DisneyPremierAccess";
        } else if (t.a(url, X0.a(y0.APP_MOBILE_ORDER_AGREEMENT))) {
            str = "Agreements_DisneyMobileOrder";
        } else if (t.a(url, X0.a(y0.APP_MOBILE_ORDER_SCT))) {
            str = "SpecifiedCommercialTransactionsAct_DisneyMobileOrder";
        } else if (t.a(url, X0.a(y0.APP_LEGAL))) {
            str = "Restriction";
        } else if (!t.a(url, X0.a(y0.APP_COPYRIGHT))) {
            return;
        } else {
            str = "Copyright";
        }
        w1(str);
    }

    public final void T() {
        this.firebaseAnalytics.b(null);
    }

    public final void T0(int id) {
        w1("OnlineCheckIn_Notice_" + id);
    }

    public final void U0(String screenName, EnumC0729v hotelCode) {
        t.f(screenName, "screenName");
        if (hotelCode == null) {
            return;
        }
        w1(screenName + hotelCode);
    }

    public final void V0(final String contentName, final String actionName, final String screenName, final EnumC0729v hotelCode) {
        t.f(contentName, "contentName");
        t.f(actionName, "actionName");
        t.f(screenName, "screenName");
        if (hotelCode == null) {
            return;
        }
        C0("select_content", new l() { // from class: w7.t
            public final Object invoke(Object obj) {
                return U.W0(contentName, actionName, screenName, hotelCode, (U.a) obj);
            }
        });
    }

    public final void W(final String linkType) {
        t.f(linkType, "linkType");
        C0("dynamic_link_open", new l() { // from class: w7.D
            public final Object invoke(Object obj) {
                return U.X(linkType, (U.a) obj);
            }
        });
    }

    public final void X0(final String targetName, final String analyticsName) {
        t.f(targetName, "targetName");
        C0("select_content", new l() { // from class: w7.x
            public final Object invoke(Object obj) {
                return U.Y0(targetName, analyticsName, (U.a) obj);
            }
        });
    }

    public final void Y(String screenName, String analyticsName) {
        t.f(screenName, "screenName");
        t.f(analyticsName, "analyticsName");
        w1(screenName + analyticsName);
    }

    public final void Z(final String analyticsName) {
        C0("disney_premier_access", new l() { // from class: w7.l
            public final Object invoke(Object obj) {
                return U.a0(analyticsName, (U.a) obj);
            }
        });
    }

    public final void Z0(R0 photoListType) {
        int i = photoListType == null ? -1 : b.e[photoListType.ordinal()];
        if (i == 1) {
            C0("select_content", new l() { // from class: w7.q
                public final Object invoke(Object obj) {
                    return U.a1((U.a) obj);
                }
            });
        } else {
            if (i != 2) {
                return;
            }
            C0("select_content", new l() { // from class: w7.r
                public final Object invoke(Object obj) {
                    return U.b1((U.a) obj);
                }
            });
        }
    }

    public final void b0() {
        C0("entry_request", new l() { // from class: w7.v
            public final Object invoke(Object obj) {
                return U.c0((U.a) obj);
            }
        });
    }

    public final void c1() {
        C0("online_photo_download", new l() { // from class: w7.n
            public final Object invoke(Object obj) {
                return U.d1((U.a) obj);
            }
        });
    }

    public final void d0() {
        C0("experience_sharing", new l() { // from class: w7.w
            public final Object invoke(Object obj) {
                return U.e0((U.a) obj);
            }
        });
    }

    public final void e1(final boolean isSuccess) {
        C0("online_photo_download", new l() { // from class: w7.B
            public final Object invoke(Object obj) {
                return U.f1(isSuccess, (U.a) obj);
            }
        });
    }

    public final void f0() {
        C0("experience_sharing", new l() { // from class: w7.u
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
        C0("experience_sharing", new l() { // from class: w7.F
            public final Object invoke(Object obj) {
                return U.i0((U.a) obj);
            }
        });
    }

    public final void h1(final String facilityId) {
        t.f(facilityId, "facilityId");
        C0("select_content", new l() { // from class: w7.g
            public final Object invoke(Object obj) {
                return U.i1(facilityId, (U.a) obj);
            }
        });
    }

    public final void j0() {
        C0("experience_sharing", new l() { // from class: w7.S
            public final Object invoke(Object obj) {
                return U.k0((U.a) obj);
            }
        });
    }

    public final void j1() {
        C0("select_content", new l() { // from class: w7.P
            public final Object invoke(Object obj) {
                return U.k1((U.a) obj);
            }
        });
    }

    public final void l0() {
        C0("experience_sharing", new l() { // from class: w7.p
            public final Object invoke(Object obj) {
                return U.m0((U.a) obj);
            }
        });
    }

    public final void l1() {
        C0("rideshot", new l() { // from class: w7.C
            public final Object invoke(Object obj) {
                return U.m1((U.a) obj);
            }
        });
    }

    public final void n0(final String url) {
        t.f(url, "url");
        C0("external_browser_open", new l() { // from class: w7.y
            public final Object invoke(Object obj) {
                return U.o0(url, (U.a) obj);
            }
        });
    }

    public final void n1() {
        C0("rideshot", new l() { // from class: w7.m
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
        w1(str);
    }

    public final void p1() {
        C0("rideshot", new l() { // from class: w7.O
            public final Object invoke(Object obj) {
                return U.q1((U.a) obj);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void q0(h tab) throws NoWhenBranchMatchedException {
        String str;
        t.f(tab, "tab");
        int i = b.b[tab.ordinal()];
        if (i == 1) {
            str = "Filter_My";
        } else if (i == 2) {
            str = "Filter_Play";
        } else if (i == 3) {
            str = "Filter_Eat";
        } else if (i == 4) {
            str = "Filter_Buy";
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str = "Filter_GuestService";
        }
        w1(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void r0(h tab, final h9.b filterPredicator) throws NoWhenBranchMatchedException {
        String str;
        final String str2;
        t.f(tab, "tab");
        t.f(filterPredicator, "filterPredicator");
        int[] iArr = b.b;
        int i = iArr[tab.ordinal()];
        if (i == 1 || i == 2) {
            str = "Play";
        } else if (i == 3) {
            str = "Eat";
        } else if (i == 4) {
            str = "Buy";
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str = "GuestService";
        }
        final String str3 = str + kotlin.collections.q.v0(filterPredicator.b(), "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new l() { // from class: w7.i
            public final Object invoke(Object obj) {
                return U.s0(filterPredicator, (EnumC0719l) obj);
            }
        }, 30, (Object) null);
        int i2 = iArr[tab.ordinal()];
        if (i2 == 1) {
            str2 = "Filter_My";
        } else if (i2 == 2) {
            str2 = "Filter_Play";
        } else if (i2 == 3) {
            str2 = "Filter_Eat";
        } else if (i2 == 4) {
            str2 = "Filter_Buy";
        } else {
            if (i2 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str2 = "Filter_GuestService";
        }
        C0("search", new l() { // from class: w7.j
            public final Object invoke(Object obj) {
                return U.v0(str3, str2, (U.a) obj);
            }
        });
    }

    public final void r1(Boolean selectMode, R0 listType) {
        Boolean bool = Boolean.TRUE;
        if (t.a(selectMode, bool) && listType == R0.a) {
            w1("Onlinephoto_PhotoSelect_Purchase");
            return;
        }
        if (t.a(selectMode, bool) && listType == R0.b) {
            w1("Onlinephoto_PhotoSelect_Download");
            return;
        }
        Boolean bool2 = Boolean.FALSE;
        if (t.a(selectMode, bool2) && listType == R0.a) {
            w1("Onlinephoto_MyPhoto_Purchase");
            return;
        }
        if (t.a(selectMode, bool2) && listType == R0.b) {
            w1("Onlinephoto_MyPhoto_Download");
        } else if (listType == R0.c) {
            w1("Onlinephoto_MyPhoto_None");
        }
    }

    public final void s1(String analyticsName) {
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        D5.a aVar = new D5.a();
        aVar.b("action", "cancel");
        if (analyticsName != null) {
            aVar.b("facility_name", analyticsName);
        }
        aVar.b("app_screen", "PriorityPass_PriorityPassCancelSelect");
        firebaseAnalytics.a("priority_pass", aVar.getA());
    }

    public final void t1(String analyticsName) {
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        D5.a aVar = new D5.a();
        aVar.b("action", "get");
        if (analyticsName != null) {
            aVar.b("facility_name", analyticsName);
        }
        aVar.b("app_screen", "PriorityPass_Confirmation");
        firebaseAnalytics.a("priority_pass", aVar.getA());
    }

    public final void u1(final String maLabel) {
        t.f(maLabel, "maLabel");
        C0("ma_app_action", new l() { // from class: w7.J
            public final Object invoke(Object obj) {
                return U.v1(maLabel, (U.a) obj);
            }
        });
    }

    public final void w0(final boolean isAssigned) {
        C0("feature_multi_experience", new l() { // from class: w7.G
            public final Object invoke(Object obj) {
                return U.x0(isAssigned, (U.a) obj);
            }
        });
    }

    public final void w1(String screenName) {
        t.f(screenName, "screenName");
        Xa.a.f(this.clientAnalyticsLogic, this.context, new ClientAnalyticsScreen(screenName), null, 4, null);
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        D5.a aVar = new D5.a();
        aVar.b("screen_name", screenName);
        firebaseAnalytics.a("screen_view", aVar.getA());
    }

    public final void x1(String swId) {
        FirebaseAnalytics firebaseAnalytics = this.firebaseAnalytics;
        if (swId == null) {
            return;
        }
        firebaseAnalytics.b(swId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void y0(h tab) throws NoWhenBranchMatchedException {
        String str;
        t.f(tab, "tab");
        int i = b.b[tab.ordinal()];
        if (i == 1) {
            str = "List_My";
        } else if (i == 2) {
            str = "List_Play";
        } else if (i == 3) {
            str = "List_Eat";
        } else if (i == 4) {
            str = "List_Buy";
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str = "List_GuestService";
        }
        w1(str);
    }

    public final void y1() {
        B0("skip_splash");
    }

    public final void z0() {
        C0("location", new l() { // from class: w7.L
            public final Object invoke(Object obj) {
                return U.A0((U.a) obj);
            }
        });
    }

    public final void z1(final String analyticsName) {
        C0("standby_pass", new l() { // from class: w7.o
            public final Object invoke(Object obj) {
                return U.A1(analyticsName, (U.a) obj);
            }
        });
    }
}
