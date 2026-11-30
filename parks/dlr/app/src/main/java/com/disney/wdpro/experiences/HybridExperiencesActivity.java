package com.disney.wdpro.experiences;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.f0;
import com.disney.wdpro.experiences.plugins.DidReceiveTrackAction;
import com.disney.wdpro.experiences.plugins.DidReceiveTrackState;
import com.disney.wdpro.experiences.plugins.ExperiencesAnalyticsPlugin;
import com.disney.wdpro.experiences.plugins.h;
import com.disney.wdpro.experiences.plugins.i;
import com.disney.wdpro.experiences.plugins.k;
import com.disney.wdpro.experiences.plugins.l;
import com.disney.wdpro.experiences.plugins.n;
import com.disney.wdpro.experiences.plugins.o;
import com.disney.wdpro.httpclient.authentication.f;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.accesscontrol.AccessControlPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 R2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001SB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0014¢\u0006\u0004\b\u001a\u0010\bJ\u0019\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b&\u0010%J#\u0010*\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u000e2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J#\u0010,\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u000e2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b,\u0010+J7\u00102\u001a\u00020\t2\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010\u000e2\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J7\u00104\u001a\u00020\t2\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010\u000e2\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020(\u0018\u000100H\u0016¢\u0006\u0004\b4\u00103R\u0016\u00105\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006T"}, d2 = {"Lcom/disney/wdpro/experiences/HybridExperiencesActivity;", "Lcom/disney/wdpro/commons/d;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/pageEvents/PageEventsPlugin$PageEventsPluginListener;", "Lcom/disney/wdpro/experiences/plugins/i;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "<init>", "()V", "", "c0", "Lsn/c;", "e0", "()Lsn/c;", "", "swid", "b0", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "base", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "requestTokenReadyForSSOListener", "requestTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "getOneIDAccessTokenForSSO", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;)V", "commandParameters", "didReceiveClose", "(Ljava/lang/String;)V", "didReceiveError", "commandName", "", "data", "r", "(Ljava/lang/String;Ljava/lang/Object;)V", "z", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "stateTitle", "", "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "onReceivedTrackActionData", "originalContext", "Landroid/content/Context;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "Lsn/b;", "environmentController", "Lsn/b;", "Lcom/disney/wdpro/httpclient/authentication/f;", "authManager", "Lcom/disney/wdpro/httpclient/authentication/f;", "Z", "()Lcom/disney/wdpro/httpclient/authentication/f;", "setAuthManager", "(Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/experiences/plugins/h;", "logger", "Lcom/disney/wdpro/experiences/plugins/h;", "a0", "()Lcom/disney/wdpro/experiences/plugins/h;", "setLogger", "(Lcom/disney/wdpro/experiences/plugins/h;)V", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "ssoTokenUpdateListener", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Companion", "a", "experiences-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHybridExperiencesActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HybridExperiencesActivity.kt\ncom/disney/wdpro/experiences/HybridExperiencesActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,358:1\n1869#2,2:359\n1#3:361\n*S KotlinDebug\n*F\n+ 1 HybridExperiencesActivity.kt\ncom/disney/wdpro/experiences/HybridExperiencesActivity\n*L\n148#1:359,2\n*E\n"})
public final class HybridExperiencesActivity extends com.disney.wdpro.commons.d implements SSOPlugin.RequestTokenForSSOListener, SSOPlugin.GetOneIDAccessTokenForSSOListener, PageEventsPlugin.PageEventsPluginListener, i, WebAnalyticsPluginListener {

    @Inject
    public f authManager;

    @Nullable
    private HybridCoordinator coordinator;

    @Inject
    public h logger;
    private Context originalContext;

    @Nullable
    private SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;

    @Nullable
    private SSOPlugin ssoPlugin;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private final sn.b environmentController = new sn.b();

    @NotNull
    private final SSOPlugin.SSOTokenUpdateListener ssoTokenUpdateListener = new c();

    /* JADX INFO: renamed from: com.disney.wdpro.experiences.HybridExperiencesActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/experiences/HybridExperiencesActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "Lsn/c;", "experienceType", "Lcom/disney/wdpro/commons/i18n/a;", "locale", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Landroid/net/Uri;Lsn/c;Lcom/disney/wdpro/commons/i18n/a;)Landroid/content/Intent;", "experiences-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@Nullable Context context, @Nullable Uri uri, @NotNull sn.c experienceType, @NotNull com.disney.wdpro.commons.i18n.a locale) {
            Intrinsics.checkNotNullParameter(experienceType, "experienceType");
            Intrinsics.checkNotNullParameter(locale, "locale");
            Intent intentPutExtra = new Intent(context, (Class<?>) HybridExperiencesActivity.class).putExtra("QueryParams", uri).putExtra("ExperienceType", experienceType.name()).putExtra("locale", locale.toString());
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.experiences.HybridExperiencesActivity$loadHybridConfigURL$2", f = "HybridExperiencesActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $entryPointId;
        final /* synthetic */ Map<String, String> $tokens;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Map<String, String> map, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$entryPointId = str;
            this.$tokens = map;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HybridExperiencesActivity.this.new b(this.$entryPointId, this.$tokens, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HybridCoordinator hybridCoordinator = HybridExperiencesActivity.this.coordinator;
            if (hybridCoordinator != null) {
                hybridCoordinator.load(this.$entryPointId, this.$tokens);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/disney/wdpro/experiences/HybridExperiencesActivity$c", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;", "entryPointsConfig", "", "onTokenUpdateReady", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Lcom/wdpr/ee/ra/rahybrid/model/EntryPointsConfig;)V", "onTokenUpdateSuccess", "", "error", "onTokenUpdateFailure", "(Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;Ljava/lang/String;)V", "experiences-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements SSOPlugin.SSOTokenUpdateListener {
        c() {
        }

        public void onTokenUpdateFailure(SSOPlugin ssoPlugin, String error) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(error, "error");
        }

        public void onTokenUpdateReady(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        }

        public void onTokenUpdateSuccess(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        }
    }

    private final String b0(String swid) {
        try {
            String json = GsonInstrumentation.toJson(new Gson(), MapsKt.mapOf(TuplesKt.to("profile", MapsKt.mapOf(TuplesKt.to("swid", swid)))));
            Intrinsics.checkNotNull(json);
            return new Regex("\\s+").replace(json, "");
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c0() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        sn.c cVarE0 = e0();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String stringExtra = getIntent().getStringExtra("locale");
        if (stringExtra == null) {
            stringExtra = "";
        }
        linkedHashMap2.put("locale", stringExtra);
        Uri uri = (Uri) getIntent().getParcelableExtra("QueryParams", Uri.class);
        if (uri != null) {
            LogInstrumentation.d("ExperiencesLoadConfigUrl: uri", uri.toString());
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                if (Intrinsics.areEqual(str, "environmentOverride")) {
                    String queryParameter = uri.getQueryParameter(str);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    this.environmentController.c(queryParameter);
                } else {
                    String queryParameter2 = uri.getQueryParameter(str);
                    if (queryParameter2 == null) {
                        queryParameter2 = "";
                    }
                    linkedHashMap2.put(str, queryParameter2);
                }
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(linkedHashMap2.entrySet(), "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.experiences.a
            public final Object invoke(Object obj) {
                return HybridExperiencesActivity.d0((Map.Entry) obj);
            }
        }, 30, (Object) null);
        LogInstrumentation.d("ExperiencesLoadConfigUrl: queryString", strJoinToString$default);
        linkedHashMap.put("QueryParams", strJoinToString$default);
        linkedHashMap.put("EnvironmentURLSubdomain", this.environmentController.b());
        String entryPointId = cVarE0.getEntryPointId();
        LogInstrumentation.d("ExperiencesLoadConfigUrl: entryPointId", entryPointId);
        kotlinx.coroutines.i.d(f0.a(this), g1.b(), (r0) null, new b(entryPointId, linkedHashMap, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d0(Map.Entry entry) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        String str = (String) entry.getKey();
        String str2 = (String) entry.getValue();
        return URLEncoder.encode(str, "UTF-8") + "=" + URLEncoder.encode(str2, "UTF-8");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final sn.c e0() {
        Object obj;
        String stringExtra = getIntent().getStringExtra("ExperienceType");
        if (stringExtra == null) {
            return sn.c.VOTING;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(sn.c.valueOf(stringExtra));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        sn.c cVar = sn.c.VOTING;
        if (Result.isFailure-impl(obj)) {
            obj = cVar;
        }
        return (sn.c) obj;
    }

    @NotNull
    public final f Z() {
        f fVar = this.authManager;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authManager");
        return null;
    }

    @NotNull
    public final h a0() {
        h hVar = this.logger;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public void attachBaseContext(@NotNull Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super.attachBaseContext(base);
        this.originalContext = base;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void didReceiveClose(@Nullable String commandParameters) {
        a0().a(k.HYBRID_APP, l.PAGE_EVENTS_PLUGIN, com.disney.wdpro.experiences.plugins.b.INSTANCE, MapsKt.mapOf(TuplesKt.to("command", commandParameters)));
        finish();
    }

    public void didReceiveError(@Nullable String commandParameters) {
        a0().a(k.HYBRID_APP, l.PAGE_EVENTS_PLUGIN, com.disney.wdpro.experiences.plugins.d.INSTANCE, MapsKt.mapOf(TuplesKt.to("command", commandParameters)));
    }

    public void getOneIDAccessTokenForSSO(@Nullable SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        if (!Z().isUserAuthenticated()) {
            LogInstrumentation.d("SSOPlugin.GetOneIDAccessTokenReadyForSSOListener", "ERROR: getting AccessToken: No Access token or swid found.");
            if (getOneIDAccessTokenReadyForSSOListener != null) {
                getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO((String) null, (String) null);
                return;
            }
            return;
        }
        LogInstrumentation.d("SSOPlugin.GetOneIDAccessTokenReadyForSSOListener", "Requesting Access Token");
        String accessToken = Z().getAccessToken();
        String userSwid = Z().getUserSwid();
        if (userSwid != null) {
            String strB0 = b0(userSwid);
            if (getOneIDAccessTokenReadyForSSOListener != null) {
                getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO(accessToken, strB0);
            }
            h.b(a0(), k.HYBRID_APP, l.EXPERIENCES_ANALYTICS_PLUGIN, com.disney.wdpro.experiences.plugins.a.INSTANCE, null, 8, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.experiences.di.ExperiencesComponentProvider");
        rn.b bVarC = ((rn.c) application).c();
        if (bVarC != null) {
            bVarC.a(this);
        }
        setContentView(d.activity_main_hybrid_experiences_container);
        Object objFromJson = GsonInstrumentation.fromJson(new Gson(), new BufferedReader(new InputStreamReader(getResources().openRawResource(e.hybrid_config_experiences_app))), HybridWebConfig.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, (HybridWebConfig) objFromJson, CollectionsKt.mutableListOf(new Class[]{ExperiencesAnalyticsPlugin.class}), CollectionsKt.emptyList());
        this.coordinator = hybridCoordinatorMakeCoordinator;
        if (hybridCoordinatorMakeCoordinator != null) {
            AccessControlPlugin accessControlPlugin = hybridCoordinatorMakeCoordinator.getAccessControlPlugin();
            if (accessControlPlugin != null) {
                accessControlPlugin.setActivity(this);
            }
            getSupportFragmentManager().r().v(com.disney.wdpro.experiences.c.hybrid_plugin_frame_layout, hybridCoordinatorMakeCoordinator.getHybridFragment()).k();
        }
        Intrinsics.checkNotNull(hybridCoordinatorMakeCoordinator);
        SSOPlugin sSOPlugin = hybridCoordinatorMakeCoordinator.getSSOPlugin();
        this.ssoPlugin = sSOPlugin;
        if (sSOPlugin != null) {
            sSOPlugin.setRequestTokenForSSOListener(this);
        }
        SSOPlugin sSOPlugin2 = this.ssoPlugin;
        if (sSOPlugin2 != null) {
            sSOPlugin2.setGetOneIdAccessTokenForSSOListener(this);
        }
        SSOPlugin sSOPlugin3 = this.ssoPlugin;
        if (sSOPlugin3 != null) {
            sSOPlugin3.addSSOTokenUpdateListener(this.ssoTokenUpdateListener);
        }
        hybridCoordinatorMakeCoordinator.getPageEventsPlugin().setPageEventsPluginListener(this);
        hybridCoordinatorMakeCoordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        Plugin plugin = hybridCoordinatorMakeCoordinator.getPlugin(ExperiencesAnalyticsPlugin.INSTANCE.a());
        ExperiencesAnalyticsPlugin experiencesAnalyticsPlugin = plugin instanceof ExperiencesAnalyticsPlugin ? (ExperiencesAnalyticsPlugin) plugin : null;
        if (experiencesAnalyticsPlugin == null) {
            LogInstrumentation.d("ExperiencesAnalyticsPlugin", "ExperiencesAnalyticsPlugin failed to load");
        } else {
            experiencesAnalyticsPlugin.c(this);
            LogInstrumentation.d("ExperiencesAnalyticsPlugin", "ExperiencesAnalyticsPlugin loaded");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onReceivedTrackActionData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null) {
            contextDataMap = MapsKt.emptyMap();
        }
        if (stateTitle != null) {
            a0().a(k.HYBRID_APP, l.WEB_ANALYTICS_PLUGIN, new DidReceiveTrackAction(stateTitle), contextDataMap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onReceivedTrackStateData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null) {
            contextDataMap = MapsKt.emptyMap();
        }
        if (stateTitle != null) {
            a0().a(k.HYBRID_APP, l.WEB_ANALYTICS_PLUGIN, new DidReceiveTrackState(stateTitle), contextDataMap);
        }
    }

    protected void onStart() {
        super.onStart();
        c0();
    }

    @Override // com.disney.wdpro.experiences.plugins.i
    public void r(@Nullable String commandName, @Nullable Object data) {
        Map<String, ? extends Object> mapEmptyMap;
        if (commandName == null || (mapEmptyMap = MapsKt.mapOf(TuplesKt.to(commandName, data))) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        a0().a(k.HYBRID_APP, l.EXPERIENCES_ANALYTICS_PLUGIN, com.disney.wdpro.experiences.plugins.c.INSTANCE, mapEmptyMap);
    }

    public void requestTokenForSSO(@Nullable SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        this.requestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
        LogInstrumentation.d("SSOPlugin: RequestTokenReadyForSSOListener", "JWT Check");
        if (!Z().isUserAuthenticated()) {
            LogInstrumentation.d("SSOPlugin: RequestTokenReadyForSSOListener", "isUserAuthenticated=false");
            h.b(a0(), k.HYBRID_APP, l.EXPERIENCES_ANALYTICS_PLUGIN, o.INSTANCE, null, 8, null);
            return;
        }
        LogInstrumentation.d("SSOPlugin: RequestTokenReadyForSSOListener", "isUserAuthenticated=true");
        h hVarA0 = a0();
        k kVar = k.HYBRID_APP;
        l lVar = l.EXPERIENCES_ANALYTICS_PLUGIN;
        h.b(hVarA0, kVar, lVar, n.INSTANCE, null, 8, null);
        if (requestTokenReadyForSSOListener != null) {
            requestTokenReadyForSSOListener.onJWTReadyForSSO(Z().getAccessToken());
        }
        h.b(a0(), kVar, lVar, com.disney.wdpro.experiences.plugins.a.INSTANCE, null, 8, null);
    }

    @Override // com.disney.wdpro.experiences.plugins.i
    public void z(@Nullable String commandName, @Nullable Object data) {
        Map<String, ? extends Object> mapEmptyMap;
        if (commandName == null || (mapEmptyMap = MapsKt.mapOf(TuplesKt.to(commandName, data))) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        a0().a(k.HYBRID_APP, l.EXPERIENCES_ANALYTICS_PLUGIN, com.disney.wdpro.experiences.plugins.e.INSTANCE, mapEmptyMap);
    }
}
