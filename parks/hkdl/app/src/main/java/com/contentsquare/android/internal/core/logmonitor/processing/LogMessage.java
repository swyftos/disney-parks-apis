package com.contentsquare.android.internal.core.logmonitor.processing;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import xi.b;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Serializable
public final class LogMessage {
    public static final a Companion = new a();

    @JvmField
    public static final KSerializer<Object>[] r = {com.contentsquare.android.internal.core.logmonitor.processing.a.Companion.serializer(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    public final com.contentsquare.android.internal.core.logmonitor.processing.a a;
    public final String b;
    public final LogContext c;
    public final LogError d;
    public final LogXpf e;
    public final Integer f;
    public final String g;
    public final String h;
    public final Long i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;

    public static final class a {
        public final KSerializer<LogMessage> serializer() {
            return LogMessage$$serializer.INSTANCE;
        }
    }

    public LogMessage() {
        this((com.contentsquare.android.internal.core.logmonitor.processing.a) null, (String) null, (LogContext) null, (LogXpf) null, 31);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public LogMessage(int i, com.contentsquare.android.internal.core.logmonitor.processing.a aVar, String str, LogContext logContext, LogError logError, LogXpf logXpf, @SerialName(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID) Integer num, @SerialName("application") String str2, @SerialName("version") String str3, @SerialName("date") Long l, @SerialName("device_model") String str4, @SerialName("os_type") String str5, @SerialName("os_version") String str6, @SerialName("os_api") String str7, @SerialName("bundle_id") String str8, @SerialName("build_version") String str9, @SerialName("app_version") String str10, @SerialName("app_build_version") String str11) {
        b configuration;
        JsonConfig.ProjectConfiguration projectConfigurationB;
        Integer numValueOf = null;
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = aVar;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = logContext;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = logError;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = logXpf;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
        if ((i & 64) == 0) {
            this.g = "";
        } else {
            this.g = str2;
        }
        if ((i & BmTrackAnimation.TRACK_MOVE_FORWARD) == 0) {
            this.h = "";
        } else {
            this.h = str3;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = l;
        }
        if ((i & 512) == 0) {
            this.j = "";
        } else {
            this.j = str4;
        }
        if ((i & BmLocated.HALF_TOP) == 0) {
            this.k = "android";
        } else {
            this.k = str5;
        }
        if ((i & 2048) == 0) {
            this.l = "";
        } else {
            this.l = str6;
        }
        if ((i & 4096) == 0) {
            this.m = "";
        } else {
            this.m = str7;
        }
        if ((i & BmLocated.HALF_RIGHT) == 0) {
            this.n = "";
        } else {
            this.n = str8;
        }
        if ((i & 16384) == 0) {
            this.o = "";
        } else {
            this.o = str9;
        }
        if ((32768 & i) == 0) {
            this.p = "";
        } else {
            this.p = str10;
        }
        if ((i & 65536) == 0) {
            this.q = "";
        } else {
            this.q = str11;
        }
        ni.a.Companion companion = ni.a.INSTANCE;
        ni.a aVarA = companion.a();
        if (aVarA != null && (configuration = aVarA.getConfiguration()) != null && (projectConfigurationB = configuration.b()) != null) {
            numValueOf = Integer.valueOf(projectConfigurationB.getCsProjectId());
        }
        this.f = numValueOf;
        ni.a aVarA2 = companion.a();
        if (aVarA2 != null) {
            this.g = aVarA2.e().getBuildInformation().c();
            this.p = aVarA2.e().getBuildInformation().d();
            this.q = String.valueOf(aVarA2.e().getBuildInformation().e());
            this.n = aVarA2.e().getBuildInformation().b();
            this.h = aVarA2.e().getBuildInformation().i();
            this.o = String.valueOf(aVarA2.e().getBuildInformation().h());
            this.j = aVarA2.e().f() + ' ' + aVarA2.e().g();
            this.l = aVarA2.e().h();
            this.m = String.valueOf(aVarA2.e().i());
        }
        this.i = Long.valueOf(System.currentTimeMillis());
    }

    public LogMessage(com.contentsquare.android.internal.core.logmonitor.processing.a aVar, String str, LogContext logContext, LogError logError, LogXpf logXpf) {
        b configuration;
        JsonConfig.ProjectConfiguration projectConfigurationB;
        Intrinsics.checkNotNullParameter(str, "stacktrace");
        this.a = aVar;
        this.b = str;
        this.c = logContext;
        this.d = logError;
        this.e = logXpf;
        this.g = "";
        this.h = "";
        this.j = "";
        this.k = "android";
        this.l = "";
        this.m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        ni.a.Companion companion = ni.a.INSTANCE;
        ni.a aVarA = companion.a();
        this.f = (aVarA == null || (configuration = aVarA.getConfiguration()) == null || (projectConfigurationB = configuration.b()) == null) ? null : Integer.valueOf(projectConfigurationB.getCsProjectId());
        ni.a aVarA2 = companion.a();
        if (aVarA2 != null) {
            this.g = aVarA2.e().getBuildInformation().c();
            this.p = aVarA2.e().getBuildInformation().d();
            this.q = String.valueOf(aVarA2.e().getBuildInformation().e());
            this.n = aVarA2.e().getBuildInformation().b();
            this.h = aVarA2.e().getBuildInformation().i();
            this.o = String.valueOf(aVarA2.e().getBuildInformation().h());
            this.j = aVarA2.e().f() + ' ' + aVarA2.e().g();
            this.l = aVarA2.e().h();
            this.m = String.valueOf(aVarA2.e().i());
        }
        this.i = Long.valueOf(System.currentTimeMillis());
    }

    public /* synthetic */ LogMessage(com.contentsquare.android.internal.core.logmonitor.processing.a aVar, String str, LogContext logContext, LogXpf logXpf, int i) {
        this((i & 1) != 0 ? null : aVar, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : logContext, (LogError) null, (i & 16) != 0 ? null : logXpf);
    }
}
