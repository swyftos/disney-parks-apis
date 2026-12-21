package com.disney.wdpro.commons.utils;

import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.localization.GlueTextModel;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GlueTextUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u000f\b\u0017\u0018\u0000 %2\u00020\u0001:\u0001%B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0012¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0012¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ/\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0016\u0010\u0012\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0011\"\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0012X\u0092D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\b8\u0012X\u0092D¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\b8\u0012X\u0092D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\b8\u0012X\u0092D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\b8\u0012X\u0092D¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0014\u0010 \u001a\u00020\b8\u0012X\u0092D¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0014\u0010!\u001a\u00020\b8\u0012X\u0092D¢\u0006\u0006\n\u0004\b!\u0010\u001bR\u0014\u0010\"\u001a\u00020\b8\u0012X\u0092D¢\u0006\u0006\n\u0004\b\"\u0010\u001bR\u0014\u0010#\u001a\u00020\b8\u0012X\u0092D¢\u0006\u0006\n\u0004\b#\u0010\u001bR\u0014\u0010$\u001a\u00020\b8\u0012X\u0092D¢\u0006\u0006\n\u0004\b$\u0010\u001b¨\u0006&"}, d2 = {"Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/analytics/CrashHelper;", "crashHelper", "<init>", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/analytics/CrashHelper;)V", "", "key", "getValueForKey", "(Ljava/lang/String;)Ljava/lang/String;", "reason", "", "analyticsLog", "(Ljava/lang/String;Ljava/lang/String;)Z", "getString", "", "formatArgs", "getStringFormatted", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/analytics/CrashHelper;", "", "DOT", BaseTLSIdentity.CERT_ATTRIBUTE_COUNTRY, "BLANK$1", "Ljava/lang/String;", "BLANK", "ANALYTICS_EVENT_TYPE", "ANALYTICS_STRING_FORMAT_ERROR", "ANALYTICS_EVENT_NAME", "ANALYTICS_KEY", "ANALYTICS_REASON", "ANALYTICS_REASON_MISSING_KEY", "ANALYTICS_REASON_MISSING_SECTION", "ANALYTICS_REASON_INVALID_KEY_FORMAT", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nGlueTextUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlueTextUtil.kt\ncom/disney/wdpro/commons/utils/GlueTextUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1#2:159\n*E\n"})
public class GlueTextUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile GlueTextUtil instance;
    private final String ANALYTICS_EVENT_NAME;
    private final String ANALYTICS_EVENT_TYPE;
    private final String ANALYTICS_KEY;
    private final String ANALYTICS_REASON;
    private final String ANALYTICS_REASON_INVALID_KEY_FORMAT;
    private final String ANALYTICS_REASON_MISSING_KEY;
    private final String ANALYTICS_REASON_MISSING_SECTION;
    private final String ANALYTICS_STRING_FORMAT_ERROR;

    /* JADX INFO: renamed from: BLANK$1, reason: from kotlin metadata */
    private final String BLANK;
    private final char DOT;
    private final CrashHelper crashHelper;
    private final LiveConfigurations liveConfigurations;

    @Inject
    public GlueTextUtil(LiveConfigurations liveConfigurations, CrashHelper crashHelper) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        this.liveConfigurations = liveConfigurations;
        this.crashHelper = crashHelper;
        instance = this;
        this.DOT = '.';
        this.BLANK = "";
        this.ANALYTICS_EVENT_TYPE = "GlueTextLocalization";
        this.ANALYTICS_STRING_FORMAT_ERROR = "StringFormatError";
        this.ANALYTICS_EVENT_NAME = "MissingLocalizeString";
        this.ANALYTICS_KEY = "key";
        this.ANALYTICS_REASON = "reason";
        this.ANALYTICS_REASON_MISSING_KEY = "MissingKey";
        this.ANALYTICS_REASON_MISSING_SECTION = "MissingSection";
        this.ANALYTICS_REASON_INVALID_KEY_FORMAT = "InvalidKeyFormat";
    }

    /* JADX INFO: compiled from: GlueTextUtil.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0016\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\b\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/commons/utils/GlueTextUtil$Companion;", "", "<init>", "()V", "", "key", "getStringStatic", "(Ljava/lang/String;)Ljava/lang/String;", "", "formatArgs", "getStringFormattedStatic", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "BLANK", "Ljava/lang/String;", "Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "instance", "Lcom/disney/wdpro/commons/utils/GlueTextUtil;", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final String getStringStatic(String key) {
            String string;
            Intrinsics.checkNotNullParameter(key, "key");
            GlueTextUtil glueTextUtil = GlueTextUtil.instance;
            return (glueTextUtil == null || (string = glueTextUtil.getString(key)) == null) ? "" : string;
        }

        @JvmStatic
        public final String getStringFormattedStatic(String key, Object... formatArgs) {
            String stringFormatted;
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
            GlueTextUtil glueTextUtil = GlueTextUtil.instance;
            return (glueTextUtil == null || (stringFormatted = glueTextUtil.getStringFormatted(key, Arrays.copyOf(formatArgs, formatArgs.length))) == null) ? "" : stringFormatted;
        }
    }

    public String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getValueForKey(key);
    }

    public String getStringFormatted(String key, Object... formatArgs) {
        Object objM1381constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        String valueForKey = getValueForKey(key);
        if (StringsKt.isBlank(valueForKey)) {
            return this.BLANK;
        }
        if (formatArgs.length == 0) {
            return valueForKey;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Object[] objArrCopyOf = Arrays.copyOf(formatArgs, formatArgs.length);
            String str = String.format(valueForKey, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
            objM1381constructorimpl = Result.m1381constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM1384exceptionOrNullimpl = Result.m1384exceptionOrNullimpl(objM1381constructorimpl);
        if (thM1384exceptionOrNullimpl != null) {
            CrashHelper crashHelper = this.crashHelper;
            String str2 = this.ANALYTICS_EVENT_TYPE;
            String str3 = this.ANALYTICS_STRING_FORMAT_ERROR;
            Pair pair = TuplesKt.to(this.ANALYTICS_KEY, key);
            String message = thM1384exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            crashHelper.recordCustomEvent(str2, str3, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("error", message)}));
            objM1381constructorimpl = this.BLANK;
        }
        return (String) objM1381constructorimpl;
    }

    private String getValueForKey(String key) {
        HashMap<String, Map<String, String>> glueTextMap;
        if (key == null) {
            return this.BLANK;
        }
        String str = null;
        if (!StringsKt.contains$default(key, this.DOT, false, 2, (Object) null)) {
            analyticsLog(key, this.ANALYTICS_REASON_INVALID_KEY_FORMAT);
            return this.BLANK;
        }
        List listSplit$default = StringsKt.split$default(key, new char[]{this.DOT}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            analyticsLog(key, this.ANALYTICS_REASON_INVALID_KEY_FORMAT);
            return this.BLANK;
        }
        GlueTextModel glueTextModel = this.liveConfigurations.getGlueTextModel();
        if (glueTextModel != null && (glueTextMap = glueTextModel.getGlueTextMap()) != null) {
            Intrinsics.checkNotNullExpressionValue(glueTextMap, "glueTextMap");
            Map<String, String> map = glueTextMap.get(listSplit$default.get(0));
            if (map == null || map.isEmpty()) {
                analyticsLog(key, this.ANALYTICS_REASON_MISSING_SECTION);
            } else {
                String str2 = (String) listSplit$default.get(1);
                if (map.containsKey(str2)) {
                    str = map.get(str2);
                } else {
                    analyticsLog(key, this.ANALYTICS_REASON_MISSING_KEY);
                }
            }
        }
        String str3 = str;
        return str3 == null ? this.BLANK : str3;
    }

    private boolean analyticsLog(String key, String reason) {
        return this.crashHelper.recordCustomEvent(this.ANALYTICS_EVENT_TYPE, this.ANALYTICS_EVENT_NAME, MapsKt.hashMapOf(new Pair[]{TuplesKt.to(this.ANALYTICS_KEY, key), TuplesKt.to(this.ANALYTICS_REASON, reason)}));
    }
}
