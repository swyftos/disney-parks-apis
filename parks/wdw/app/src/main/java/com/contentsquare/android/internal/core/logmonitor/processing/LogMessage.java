package com.contentsquare.android.internal.core.logmonitor.processing;

import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zi.b;

/* JADX INFO: loaded from: classes13.dex */
@Serializable
public final class LogMessage {

    @NotNull
    public static final a Companion = new a();

    @JvmField
    @NotNull
    public static final KSerializer<Object>[] r = {com.contentsquare.android.internal.core.logmonitor.processing.a.Companion.serializer(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};

    @Nullable
    public final com.contentsquare.android.internal.core.logmonitor.processing.a a;

    @NotNull
    public final String b;

    @Nullable
    public final LogContext c;

    @Nullable
    public final LogError d;

    @Nullable
    public final LogXpf e;

    @Nullable
    public final Integer f;

    @NotNull
    public final String g;

    @NotNull
    public final String h;

    @Nullable
    public final Long i;

    @NotNull
    public final String j;

    @NotNull
    public final String k;

    @NotNull
    public final String l;

    @NotNull
    public final String m;

    @NotNull
    public final String n;

    @NotNull
    public final String o;

    @NotNull
    public final String p;

    @NotNull
    public final String q;

    public static final class a {
        @NotNull
        public final KSerializer<LogMessage> serializer() {
            return LogMessage$$serializer.INSTANCE;
        }
    }

    public LogMessage() {
        this((com.contentsquare.android.internal.core.logmonitor.processing.a) null, (String) null, (LogContext) null, (LogXpf) null, 31);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
    public LogMessage(int i, com.contentsquare.android.internal.core.logmonitor.processing.a aVar, String str, LogContext logContext, LogError logError, LogXpf logXpf, @SerialName("pid") Integer num, @SerialName("application") String str2, @SerialName("version") String str3, @SerialName("date") Long l, @SerialName("device_model") String str4, @SerialName("os_type") String str5, @SerialName("os_version") String str6, @SerialName("os_api") String str7, @SerialName("bundle_id") String str8, @SerialName("build_version") String str9, @SerialName("app_version") String str10, @SerialName("app_build_version") String str11) {
        b configuration;
        JsonConfig.ProjectConfiguration projectConfigurationB;
        Integer numValueOf = null;
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = aVar;
        }
        if ((i & 2) == 0) {
            this.b = ResidentOffersDataFactory.EMPTY_STRING;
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
            this.g = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            this.g = str2;
        }
        if ((i & 128) == 0) {
            this.h = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            this.h = str3;
        }
        if ((i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) == 0) {
            this.i = null;
        } else {
            this.i = l;
        }
        if ((i & 512) == 0) {
            this.j = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            this.j = str4;
        }
        if ((i & 1024) == 0) {
            this.k = "android";
        } else {
            this.k = str5;
        }
        if ((i & RecyclerView.n.FLAG_MOVED) == 0) {
            this.l = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            this.l = str6;
        }
        if ((i & RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) == 0) {
            this.m = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            this.m = str7;
        }
        if ((i & 8192) == 0) {
            this.n = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            this.n = str8;
        }
        if ((i & 16384) == 0) {
            this.o = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            this.o = str9;
        }
        if ((32768 & i) == 0) {
            this.p = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            this.p = str10;
        }
        if ((i & 65536) == 0) {
            this.q = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            this.q = str11;
        }
        pi.a.Companion companion = pi.a.INSTANCE;
        pi.a aVarA = companion.a();
        if (aVarA != null && (configuration = aVarA.getConfiguration()) != null && (projectConfigurationB = configuration.b()) != null) {
            numValueOf = Integer.valueOf(projectConfigurationB.getCsProjectId());
        }
        this.f = numValueOf;
        pi.a aVarA2 = companion.a();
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

    public LogMessage(@Nullable com.contentsquare.android.internal.core.logmonitor.processing.a aVar, @NotNull String str, @Nullable LogContext logContext, @Nullable LogError logError, @Nullable LogXpf logXpf) {
        b configuration;
        JsonConfig.ProjectConfiguration projectConfigurationB;
        Intrinsics.checkNotNullParameter(str, "stacktrace");
        this.a = aVar;
        this.b = str;
        this.c = logContext;
        this.d = logError;
        this.e = logXpf;
        this.g = ResidentOffersDataFactory.EMPTY_STRING;
        this.h = ResidentOffersDataFactory.EMPTY_STRING;
        this.j = ResidentOffersDataFactory.EMPTY_STRING;
        this.k = "android";
        this.l = ResidentOffersDataFactory.EMPTY_STRING;
        this.m = ResidentOffersDataFactory.EMPTY_STRING;
        this.n = ResidentOffersDataFactory.EMPTY_STRING;
        this.o = ResidentOffersDataFactory.EMPTY_STRING;
        this.p = ResidentOffersDataFactory.EMPTY_STRING;
        this.q = ResidentOffersDataFactory.EMPTY_STRING;
        pi.a.Companion companion = pi.a.INSTANCE;
        pi.a aVarA = companion.a();
        this.f = (aVarA == null || (configuration = aVarA.getConfiguration()) == null || (projectConfigurationB = configuration.b()) == null) ? null : Integer.valueOf(projectConfigurationB.getCsProjectId());
        pi.a aVarA2 = companion.a();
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
        this((i & 1) != 0 ? null : aVar, (i & 2) != 0 ? ResidentOffersDataFactory.EMPTY_STRING : str, (i & 4) != 0 ? null : logContext, (LogError) null, (i & 16) != 0 ? null : logXpf);
    }
}
