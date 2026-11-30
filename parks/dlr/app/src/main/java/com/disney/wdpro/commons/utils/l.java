package com.disney.wdpro.commons.utils;

import androidx.collection.u0;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.facility.localization.GlueTextDataMap;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\f\n\u0002\b\u0011\b\u0017\u0018\u0000 42\u00020\u0001:\u00015B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\rJ\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0018\u0010\u0011J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0016\u0010\u001d\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u001c\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010 \u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0016\u0010\u001d\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u001c\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010)R\u0014\u0010,\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010)R\u0014\u0010-\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010)R\u0014\u0010.\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010)R\u0014\u0010/\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010)R\u0014\u00100\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010)R\u0014\u00101\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b1\u0010)R\u0014\u00102\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b2\u0010)R\u0014\u00103\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u0010)¨\u00066"}, d2 = {"Lcom/disney/wdpro/commons/utils/l;", "", "Lcom/disney/wdpro/commons/repository/b;", "glueTextProvider", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/n;", "appConfig", "<init>", "(Lcom/disney/wdpro/commons/repository/b;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/n;)V", "", "key", "i", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "glueTextDataMap", "j", "(Ljava/lang/String;Lcom/disney/wdpro/facility/localization/GlueTextDataMap;)Ljava/lang/String;", "reason", "", "b", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/localization/GlueTextDataMap;)Z", "c", "model", "d", "default", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "formatArgs", "g", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "f", "(Ljava/lang/String;Lcom/disney/wdpro/facility/localization/GlueTextDataMap;[Ljava/lang/Object;)Ljava/lang/String;", "Lcom/disney/wdpro/commons/repository/b;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/n;", "", "DOT", "C", "BLANK$1", "Ljava/lang/String;", "BLANK", "ANALYTICS_EVENT_TYPE", "ANALYTICS_STRING_FORMAT_ERROR", "ANALYTICS_EVENT_NAME", "ANALYTICS_KEY", "ANALYTICS_SOURCE", "ANALYTICS_REASON", "ANALYTICS_REASON_MISSING_KEY", "ANALYTICS_REASON_MISSING_SECTION", "ANALYTICS_REASON_INVALID_KEY_FORMAT", "Companion", "a", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGlueTextUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlueTextUtil.kt\ncom/disney/wdpro/commons/utils/GlueTextUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
public class l {

    @NotNull
    private static final String BLANK = "";

    @Nullable
    private static volatile l instance;

    @NotNull
    private final String ANALYTICS_EVENT_NAME;

    @NotNull
    private final String ANALYTICS_EVENT_TYPE;

    @NotNull
    private final String ANALYTICS_KEY;

    @NotNull
    private final String ANALYTICS_REASON;

    @NotNull
    private final String ANALYTICS_REASON_INVALID_KEY_FORMAT;

    @NotNull
    private final String ANALYTICS_REASON_MISSING_KEY;

    @NotNull
    private final String ANALYTICS_REASON_MISSING_SECTION;

    @NotNull
    private final String ANALYTICS_SOURCE;

    @NotNull
    private final String ANALYTICS_STRING_FORMAT_ERROR;

    /* JADX INFO: renamed from: BLANK$1, reason: from kotlin metadata */
    @NotNull
    private final String BLANK;
    private final char DOT;

    @NotNull
    private final com.disney.wdpro.commons.n appConfig;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.commons.repository.b glueTextProvider;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final u0<String> loggedKeys = new u0<>(0, 1, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: com.disney.wdpro.commons.utils.l$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u0010\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000f\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0016\u0010\u0010\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000f\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/commons/utils/l$a;", "", "<init>", "()V", "", "key", "c", "(Ljava/lang/String;)Ljava/lang/String;", "default", "e", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "model", "d", "(Ljava/lang/String;Lcom/disney/wdpro/facility/localization/GlueTextDataMap;)Ljava/lang/String;", "", "formatArgs", "b", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "glueTextDataMap", "a", "(Ljava/lang/String;Lcom/disney/wdpro/facility/localization/GlueTextDataMap;[Ljava/lang/Object;)Ljava/lang/String;", "BLANK", "Ljava/lang/String;", "Lcom/disney/wdpro/commons/utils/l;", "instance", "Lcom/disney/wdpro/commons/utils/l;", "Landroidx/collection/u0;", "loggedKeys", "Landroidx/collection/u0;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final String a(@NotNull String key, @Nullable GlueTextDataMap glueTextDataMap, @NotNull Object... formatArgs) {
            String strF;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
            l lVar = l.instance;
            return (lVar == null || (strF = lVar.f(key, glueTextDataMap, Arrays.copyOf(formatArgs, formatArgs.length))) == null) ? "" : strF;
        }

        @JvmStatic
        @NotNull
        public final String b(@NotNull String key, @NotNull Object... formatArgs) {
            String strG;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
            l lVar = l.instance;
            return (lVar == null || (strG = lVar.g(key, Arrays.copyOf(formatArgs, formatArgs.length))) == null) ? "" : strG;
        }

        @JvmStatic
        @NotNull
        public final String c(@NotNull String key) {
            String strC;
            Intrinsics.checkNotNullParameter(key, "key");
            l lVar = l.instance;
            return (lVar == null || (strC = lVar.c(key)) == null) ? "" : strC;
        }

        @JvmStatic
        @NotNull
        public final String d(@NotNull String key, @Nullable GlueTextDataMap model) {
            String strD;
            Intrinsics.checkNotNullParameter(key, "key");
            l lVar = l.instance;
            return (lVar == null || (strD = lVar.d(key, model)) == null) ? "" : strD;
        }

        @JvmStatic
        @NotNull
        public final String e(@NotNull String key, @Nullable String str) {
            String strE;
            Intrinsics.checkNotNullParameter(key, "key");
            l lVar = l.instance;
            return (lVar == null || (strE = lVar.e(key, str)) == null) ? "" : strE;
        }

        private Companion() {
        }
    }

    @Inject
    public l(@NotNull com.disney.wdpro.commons.repository.b bVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(bVar, "glueTextProvider");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(nVar, "appConfig");
        this.glueTextProvider = bVar;
        this.crashHelper = oVar;
        this.appConfig = nVar;
        instance = this;
        this.DOT = '.';
        this.BLANK = "";
        this.ANALYTICS_EVENT_TYPE = "GlueTextLocalization";
        this.ANALYTICS_STRING_FORMAT_ERROR = "StringFormatError";
        this.ANALYTICS_EVENT_NAME = "MissingLocalizeString";
        this.ANALYTICS_KEY = "key";
        this.ANALYTICS_SOURCE = "source";
        this.ANALYTICS_REASON = "reason";
        this.ANALYTICS_REASON_MISSING_KEY = "MissingKey";
        this.ANALYTICS_REASON_MISSING_SECTION = "MissingSection";
        this.ANALYTICS_REASON_INVALID_KEY_FORMAT = "InvalidKeyFormat";
    }

    private final boolean b(String key, String reason, GlueTextDataMap glueTextDataMap) {
        String simpleName = glueTextDataMap != null ? glueTextDataMap.getClass().getSimpleName() : "";
        u0<String> u0Var = loggedKeys;
        synchronized (u0Var) {
            try {
                if (u0Var.c() > 100) {
                    u0Var.m();
                }
                if (!u0Var.h(key)) {
                    return false;
                }
                Unit unit = Unit.INSTANCE;
                if (!this.appConfig.j()) {
                    StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                    Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                    ArraysKt.joinToString$default(stackTrace, StringUtils.NEW_LINE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                }
                return this.crashHelper.recordCustomEvent(this.ANALYTICS_EVENT_TYPE, this.ANALYTICS_EVENT_NAME, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(this.ANALYTICS_KEY, key), TuplesKt.to(this.ANALYTICS_SOURCE, simpleName), TuplesKt.to(this.ANALYTICS_REASON, reason)}));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final String h(@NotNull String str, @Nullable GlueTextDataMap glueTextDataMap) {
        return INSTANCE.d(str, glueTextDataMap);
    }

    private final String i(String key) {
        return j(key, this.glueTextProvider.e());
    }

    private final String j(String key, GlueTextDataMap glueTextDataMap) {
        Map glueTextMap;
        if (key == null) {
            return this.BLANK;
        }
        Object obj = null;
        if (!StringsKt.contains$default((CharSequence) key, this.DOT, false, 2, (Object) null)) {
            b(key, this.ANALYTICS_REASON_INVALID_KEY_FORMAT, glueTextDataMap);
            return this.BLANK;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) key, new char[]{this.DOT}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            b(key, this.ANALYTICS_REASON_INVALID_KEY_FORMAT, glueTextDataMap);
            return this.BLANK;
        }
        if (glueTextDataMap != null && (glueTextMap = glueTextDataMap.getGlueTextMap()) != null) {
            Map map = (Map) glueTextMap.get(listSplit$default.get(0));
            if (map == null || map.isEmpty()) {
                b(key, this.ANALYTICS_REASON_MISSING_SECTION, glueTextDataMap);
            } else {
                String str = (String) listSplit$default.get(1);
                if (map.containsKey(str)) {
                    obj = map.get(str);
                } else {
                    b(key, this.ANALYTICS_REASON_MISSING_KEY, glueTextDataMap);
                }
            }
        }
        String str2 = (String) obj;
        return str2 == null ? this.BLANK : str2;
    }

    @NotNull
    public final String c(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return i(key);
    }

    @NotNull
    public final String d(@NotNull String key, @Nullable GlueTextDataMap model) {
        Intrinsics.checkNotNullParameter(key, "key");
        return j(key, model);
    }

    @NotNull
    public final String e(@NotNull String key, @Nullable String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strI = i(key);
        if (strI == null || StringsKt.isBlank(strI)) {
            return str == null ? this.BLANK : str;
        }
        return strI;
    }

    @NotNull
    public final String f(@NotNull String key, @Nullable GlueTextDataMap glueTextDataMap, @NotNull Object... formatArgs) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        String strJ = j(key, glueTextDataMap);
        if (StringsKt.isBlank(strJ)) {
            return this.BLANK;
        }
        if (formatArgs.length == 0) {
            return strJ;
        }
        try {
            Result.Companion companion = Result.Companion;
            Object[] objArrCopyOf = Arrays.copyOf(formatArgs, formatArgs.length);
            String str = String.format(strJ, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            obj = Result.constructor-impl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            String simpleName = glueTextDataMap != null ? glueTextDataMap.getClass().getSimpleName() : "";
            com.disney.wdpro.analytics.o oVar = this.crashHelper;
            String str2 = this.ANALYTICS_EVENT_TYPE;
            String str3 = this.ANALYTICS_STRING_FORMAT_ERROR;
            Pair pair = TuplesKt.to(this.ANALYTICS_KEY, key);
            Pair pair2 = TuplesKt.to(this.ANALYTICS_SOURCE, simpleName);
            String message = th2.getMessage();
            oVar.recordCustomEvent(str2, str3, MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("error", message != null ? message : "")}));
            obj = this.BLANK;
        }
        return (String) obj;
    }

    @NotNull
    public final String g(@NotNull String key, @NotNull Object... formatArgs) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        return f(key, this.glueTextProvider.e(), Arrays.copyOf(formatArgs, formatArgs.length));
    }
}
