package fj;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001T\b\u0007\u0018\u0000 Z2\u00020\u0001:\u00035\u001c8BC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b)\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b*\u0010(J\u000f\u0010+\u001a\u00020&H\u0002¢\u0006\u0004\b+\u0010(J\u000f\u0010,\u001a\u00020\u0012H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u001eH\u0003¢\u0006\u0004\b.\u0010/J!\u00103\u001a\u00020\u00122\u0006\u00101\u001a\u0002002\b\b\u0002\u00102\u001a\u00020\u001aH\u0002¢\u0006\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00107R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R$\u0010E\u001a\u00020\u001e2\u0006\u0010A\u001a\u00020\u001e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010/R$\u0010G\u001a\u00020\u001e2\u0006\u0010A\u001a\u00020\u001e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\b=\u0010/R$\u0010M\u001a\u00020H2\u0006\u0010A\u001a\u00020H8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010P\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010OR$\u0010S\u001a\u00020\u001e2\u0006\u0010A\u001a\u00020\u001e8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bQ\u0010C\u001a\u0004\bR\u0010/R\u0014\u0010V\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010UR\u0011\u0010Y\u001a\u00020W8F¢\u0006\u0006\u001a\u0004\bQ\u0010XR\u0011\u0010[\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\bZ\u0010(R\u0013\u0010\\\u001a\u0004\u0018\u00010&8F¢\u0006\u0006\u001a\u0004\bB\u0010(R\u0013\u0010]\u001a\u0004\u0018\u00010&8F¢\u0006\u0006\u001a\u0004\b?\u0010(R\u0011\u0010^\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\bF\u0010(R\u0011\u0010_\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\bI\u0010/R\u0011\u0010a\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b`\u0010(R\u0011\u0010c\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\bb\u0010(R\u0011\u0010f\u001a\u00020d8F¢\u0006\u0006\u001a\u0004\b8\u0010eR\u0011\u0010j\u001a\u00020g8F¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006k"}, d2 = {"Lfj/e;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/app/Application;", "application", "Landroid/util/DisplayMetrics;", "metrics", "Lgj/d;", "buildInformation", "Lfj/g;", "networkInfoProvider", "Lgj/b;", "buildConfigInstantiable", "Lgj/e;", "buildInstantiable", "<init>", "(Landroid/app/Application;Landroid/util/DisplayMetrics;Lgj/d;Lfj/g;Lgj/b;Lgj/e;)V", "Lfj/h;", "listener", ResidentOffersDataFactory.EMPTY_STRING, "u", "(Lfj/h;)V", "Lorg/json/JSONObject;", "r", "(Lgj/d;)Lorg/json/JSONObject;", "A", "()Lorg/json/JSONObject;", ResidentOffersDataFactory.EMPTY_STRING, "heatmapEnabled", "b", "(Z)Lorg/json/JSONObject;", ResidentOffersDataFactory.EMPTY_STRING, "pixels", "t", "(I)I", "Landroid/app/Activity;", "activity", "B", "(Landroid/app/Activity;)V", ResidentOffersDataFactory.EMPTY_STRING, "y", "()Ljava/lang/String;", "v", "x", "s", "w", "()V", "z", "()I", "Landroid/view/View;", "view", "allowWaitForAttach", "C", "(Landroid/view/View;Z)V", "a", "Landroid/app/Application;", "Landroid/util/DisplayMetrics;", "c", "Lgj/d;", "d", "()Lgj/d;", "Lfj/g;", "e", "Lgj/b;", "f", "Lgj/e;", "<set-?>", "g", "I", "l", "deviceWidth", "h", "deviceHeight", ResidentOffersDataFactory.EMPTY_STRING, "i", "F", "j", "()F", "deviceScale", "Lcj/c;", "Lcj/c;", "logger", "k", "o", "statusBarHeight", "fj/e$e", "Lfj/e$e;", "updateStatusBarOnViewAttached", "Lfj/e$b;", "()Lfj/e$b;", "deviceType", "m", "networkOperator", "deviceModel", "deviceManufacturer", "deviceOs", "deviceOsApi", "p", "userLanguage", "q", "userTimezone", "Lfj/d;", "()Lfj/d;", "activeConnectionType", "Lfj/e$c;", "n", "()Lfj/e$c;", "screenOrientation", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceInfo.kt\ncom/contentsquare/android/core/system/DeviceInfo\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,445:1\n107#2:446\n79#2,22:447\n1#3:469\n*S KotlinDebug\n*F\n+ 1 DeviceInfo.kt\ncom/contentsquare/android/core/system/DeviceInfo\n*L\n245#1:446\n245#1:447,22\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Application application;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final DisplayMetrics metrics;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final gj.d buildInformation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final g networkInfoProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final gj.b buildConfigInstantiable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final gj.e buildInstantiable;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int deviceWidth;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int deviceHeight;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private float deviceScale;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final cj.c logger;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int statusBarHeight;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final ViewOnAttachStateChangeListenerC0205e updateStatusBarOnViewAttached;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lfj/e$b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "PHONE", "TABLET", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum b {
        PHONE(4),
        TABLET(5);

        private final int value;

        b(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lfj/e$c;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "PORTRAIT", "LANDSCAPE", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum c {
        PORTRAIT(0),
        LANDSCAPE(1);

        private final int value;

        c(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/text/MatchResult;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lkotlin/text/MatchResult;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
    public static final class d extends Lambda implements Function1<MatchResult, String> {
        public static final d l = new d();

        public d() {
            super(1);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(MatchResult matchResult) {
            Intrinsics.checkNotNullParameter(matchResult, "it");
            return StringsKt.replace$default(matchResult.getValue(), ".", ResidentOffersDataFactory.EMPTY_STRING, false, 4, (Object) null);
        }
    }

    /* JADX INFO: renamed from: fj.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"fj/e$e", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", ResidentOffersDataFactory.EMPTY_STRING, "onViewAttachedToWindow", "(Landroid/view/View;)V", "v", "onViewDetachedFromWindow", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ViewOnAttachStateChangeListenerC0205e implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0205e() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            view.removeOnAttachStateChangeListener(this);
            e.this.C(view, false);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
        }
    }

    @JvmOverloads
    public e(Application application, DisplayMetrics displayMetrics, gj.d dVar, g gVar, gj.b bVar, gj.e eVar) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(displayMetrics, "metrics");
        Intrinsics.checkNotNullParameter(dVar, "buildInformation");
        Intrinsics.checkNotNullParameter(gVar, "networkInfoProvider");
        Intrinsics.checkNotNullParameter(bVar, "buildConfigInstantiable");
        Intrinsics.checkNotNullParameter(eVar, "buildInstantiable");
        this.application = application;
        this.metrics = displayMetrics;
        this.buildInformation = dVar;
        this.networkInfoProvider = gVar;
        this.buildConfigInstantiable = bVar;
        this.buildInstantiable = eVar;
        this.logger = new cj.c("DeviceInfo");
        this.statusBarHeight = z();
        w();
        this.updateStatusBarOnViewAttached = new ViewOnAttachStateChangeListenerC0205e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(View view, boolean allowWaitForAttach) {
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets != null) {
                this.statusBarHeight = rootWindowInsets.getInsets(WindowInsets.Type.statusBars()).top;
            } else {
                if (!allowWaitForAttach || view.isAttachedToWindow()) {
                    return;
                }
                view.addOnAttachStateChangeListener(this.updateStatusBarOnViewAttached);
            }
        }
    }

    private final String s() {
        Object obj = null;
        List list = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex("^[0-9]*|\\.[0-9]*"), new Regex("^\\.").replaceFirst(this.buildInstantiable.d(), "0."), 0, 2, (Object) null), d.l));
        Object orNull = CollectionsKt.getOrNull(list, 0);
        String str = (String) orNull;
        if (str == null || str.length() == 0) {
            orNull = null;
        }
        String str2 = (String) orNull;
        if (str2 == null) {
            str2 = "0";
        }
        Object orNull2 = CollectionsKt.getOrNull(list, 1);
        String str3 = (String) orNull2;
        if (str3 == null || str3.length() == 0) {
            orNull2 = null;
        }
        String str4 = (String) orNull2;
        if (str4 == null) {
            str4 = "0";
        }
        Object orNull3 = CollectionsKt.getOrNull(list, 2);
        String str5 = (String) orNull3;
        if (str5 != null && str5.length() != 0) {
            obj = orNull3;
        }
        String str6 = (String) obj;
        return str2 + '.' + str4 + '.' + (str6 != null ? str6 : "0");
    }

    private final String v() {
        String strC = this.buildInstantiable.c();
        String strB = this.buildInstantiable.b();
        if (strC == null || strC.length() == 0 || strB == null || strB.length() == 0) {
            return null;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = strC.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        String lowerCase2 = strB.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (!StringsKt.startsWith$default(lowerCase, lowerCase2, false, 2, (Object) null) || strC.length() <= strB.length()) {
            if (strC.length() <= 0) {
                return strC;
            }
            StringBuilder sb = new StringBuilder();
            String strValueOf = String.valueOf(strC.charAt(0));
            Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            sb.append((Object) upperCase);
            String strSubstring = strC.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            sb.append(strSubstring);
            return sb.toString();
        }
        String strSubstring2 = strC.substring(strB.length() + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
        int length = strSubstring2.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare(strSubstring2.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string = strSubstring2.subSequence(i, length + 1).toString();
        if (string.length() <= 0) {
            return string;
        }
        StringBuilder sb2 = new StringBuilder();
        String strValueOf2 = String.valueOf(string.charAt(0));
        Intrinsics.checkNotNull(strValueOf2, "null cannot be cast to non-null type java.lang.String");
        String upperCase2 = strValueOf2.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        sb2.append((Object) upperCase2);
        String strSubstring3 = string.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String).substring(startIndex)");
        sb2.append(strSubstring3);
        return sb2.toString();
    }

    private final void w() {
        WindowManager windowManager = (WindowManager) this.application.getSystemService("window");
        if (windowManager != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30) {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "windowManager.currentWindowMetrics");
                this.deviceHeight = currentWindowMetrics.getBounds().height();
                this.deviceWidth = currentWindowMetrics.getBounds().width();
                this.deviceScale = i >= 34 ? currentWindowMetrics.getDensity() : this.application.getResources().getDisplayMetrics().density;
            } else {
                windowManager.getDefaultDisplay().getRealMetrics(this.metrics);
                DisplayMetrics displayMetrics = this.metrics;
                this.deviceHeight = displayMetrics.heightPixels;
                this.deviceWidth = displayMetrics.widthPixels;
                this.deviceScale = displayMetrics.density;
            }
        }
        this.logger.f("DeviceWidth: " + this.deviceHeight + "  DeviceHeight: " + this.deviceWidth + "  DeviceScale: " + this.deviceScale);
    }

    private final String x() {
        String strB = this.buildInstantiable.b();
        if (strB == null || strB.length() == 0) {
            return null;
        }
        if (strB.length() <= 0) {
            return strB;
        }
        StringBuilder sb = new StringBuilder();
        String strValueOf = String.valueOf(strB.charAt(0));
        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        sb.append((Object) upperCase);
        String strSubstring = strB.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring);
        return sb.toString();
    }

    private final String y() {
        TelephonyManager telephonyManager = (TelephonyManager) this.application.getSystemService("phone");
        String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
        return networkOperatorName == null ? ResidentOffersDataFactory.EMPTY_STRING : networkOperatorName;
    }

    @SuppressLint({"InternalInsetResource", "DiscouragedApi"})
    private final int z() {
        try {
            int identifier = this.application.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                return this.application.getResources().getDimensionPixelSize(identifier);
            }
            this.logger.h("Failed to resolve status bar height for DeviceInfo.");
            return 0;
        } catch (Resources.NotFoundException e) {
            this.logger.i(e, "Failed to resolve status bar height for DeviceInfo.");
            return 0;
        }
    }

    @NotNull
    public final JSONObject A() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sf", this.buildConfigInstantiable.c() ? "debug" : "release");
            jSONObject.put("an", this.buildInformation.c());
            jSONObject.put("st", "sdk-android");
            return jSONObject;
        } catch (JSONException e) {
            this.logger.i(e, "Failed to get Type Origin json for event.");
            return jSONObject;
        }
    }

    @SuppressLint({"InternalInsetResource", "DiscouragedApi"})
    public final void B(Activity activity) {
        View decorView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.statusBarHeight = z();
        Window window = activity.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        C(decorView, true);
    }

    @NotNull
    public final JSONObject b(boolean heatmapEnabled) {
        JSONObject jSONObject = new JSONObject();
        try {
            int iT = t(this.deviceWidth);
            int iT2 = t(this.deviceHeight);
            jSONObject.put("w", iT);
            jSONObject.put("h", iT2);
            jSONObject.put("d", this.deviceScale);
            if (!heatmapEnabled) {
                return jSONObject;
            }
            jSONObject.put("ra", MathKt.roundToInt((iT2 * 1000.0f) / iT));
            jSONObject.put("sbh", t(this.statusBarHeight));
            return jSONObject;
        } catch (JSONException e) {
            this.logger.i(e, "Failed to process device resolution for bundle.");
            return jSONObject;
        }
    }

    @NotNull
    public final fj.d c() {
        return this.networkInfoProvider.getConnectionType();
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final gj.d getBuildInformation() {
        return this.buildInformation;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getDeviceHeight() {
        return this.deviceHeight;
    }

    @Nullable
    public final String f() {
        return x();
    }

    @Nullable
    public final String g() {
        return v();
    }

    @NotNull
    public final String h() {
        return s();
    }

    public final int i() {
        return this.buildInstantiable.a();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final float getDeviceScale() {
        return this.deviceScale;
    }

    @NotNull
    public final b k() {
        return this.application.getResources().getBoolean(pi.b.contentsquare_isTablet) ? b.TABLET : b.PHONE;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getDeviceWidth() {
        return this.deviceWidth;
    }

    @NotNull
    public final String m() {
        return y();
    }

    @NotNull
    public final c n() {
        return this.application.getResources().getConfiguration().orientation == 2 ? c.LANDSCAPE : c.PORTRAIT;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getStatusBarHeight() {
        return this.statusBarHeight;
    }

    @NotNull
    public final String p() {
        String string = Locale.getDefault().toString();
        Intrinsics.checkNotNullExpressionValue(string, "getDefault().toString()");
        return string;
    }

    @NotNull
    public final String q() {
        String id = TimeZone.getDefault().getID();
        Intrinsics.checkNotNullExpressionValue(id, "getDefault().id");
        return id;
    }

    @NotNull
    public final JSONObject r(gj.d buildInformation) {
        Intrinsics.checkNotNullParameter(buildInformation, "buildInformation");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sv", buildInformation.i());
            jSONObject.put("sb", buildInformation.h());
            jSONObject.put("av", buildInformation.d());
            jSONObject.put("ab", buildInformation.e());
            return jSONObject;
        } catch (JSONException e) {
            this.logger.i(e, "Failed to get json version Origin for DeviceInfo.");
            return jSONObject;
        }
    }

    public final int t(int pixels) {
        return (int) Math.rint(pixels / this.deviceScale);
    }

    public final void u(h listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.networkInfoProvider.k(listener);
    }

    public /* synthetic */ e(Application application, DisplayMetrics displayMetrics, gj.d dVar, g gVar, gj.b bVar, gj.e eVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(application, (i & 2) != 0 ? new DisplayMetrics() : displayMetrics, (i & 4) != 0 ? new gj.d(application) : dVar, (i & 8) != 0 ? new g(application, null, null, 6, null) : gVar, (i & 16) != 0 ? new gj.b() : bVar, (i & 32) != 0 ? new gj.e() : eVar);
    }
}
