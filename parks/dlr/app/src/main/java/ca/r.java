package ca;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"UnsafeOptInUsageError"})
public class r {
    public static final ca.a.b a = new ca.a.b("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK");
    public static final ca.a.b b = new ca.a.b("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER");
    public static final ca.a.e c = new ca.a.e("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE");
    public static final ca.a.c d = new ca.a.c("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS");
    public static final ca.a.f e = new ca.a.f("START_SAFE_BROWSING", "START_SAFE_BROWSING");

    @Deprecated
    public static final ca.a.f f = new ca.a.f("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST");

    @Deprecated
    public static final ca.a.f g = new ca.a.f("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST");
    public static final ca.a.f h = new ca.a.f("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST");
    public static final ca.a.f i = new ca.a.f("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST");
    public static final ca.a.f j = new ca.a.f("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL");
    public static final ca.a.c k = new ca.a.c("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE");
    public static final ca.a.c l = new ca.a.c("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE");
    public static final ca.a.c m = new ca.a.c("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS");
    public static final ca.a.c n = new ca.a.c("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS");
    public static final ca.a.c o = new ca.a.c("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS");
    public static final ca.a.c p = new ca.a.c("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST");
    public static final ca.a.b q = new ca.a.b("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR");
    public static final ca.a.b r = new ca.a.b("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR");
    public static final ca.a.c s = new ca.a.c("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS");
    public static final ca.a.f t = new ca.a.f("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT");
    public static final ca.a.c u = new ca.a.c("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT");
    public static final ca.a.b v = new ca.a.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION");
    public static final ca.a.b w = new ca.a.b("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE");
    public static final ca.a.f x = new ca.a.f("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY");
    public static final ca.a.f y = new ca.a.f("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED");
    public static final ca.a.f z = new ca.a.f("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");
    public static final ca.a.b A = new ca.a.b("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE");
    public static final ca.a.b B = new ca.a.b("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE");
    public static final ca.a.d C = new ca.a.d("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER");
    public static final ca.a.b D = new ca.a.b("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK");
    public static final ca.a.b E = new ca.a.b("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL");
    public static final ca.a.b F = new ca.a.b("POST_WEB_MESSAGE", "POST_WEB_MESSAGE");
    public static final ca.a.b G = new ca.a.b("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE");
    public static final ca.a.e H = new ca.a.e("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT");
    public static final ca.a.e I = new ca.a.e("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT");
    public static final ca.a.h J = new ca.a.h("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER");
    public static final ca.a.h K = new ca.a.h("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE");
    public static final ca.a.g L = new ca.a.g("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE");
    public static final l.b M = new l.b("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");
    public static final l.a N = new l.a("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");
    public static final l.a O = new l.a("STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES", "STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES");
    public static final ca.a.h P = new ca.a.h("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE");
    public static final ca.a.i Q = new a("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
    public static final ca.a.d R = new ca.a.d("PROXY_OVERRIDE", "PROXY_OVERRIDE:3");
    public static final ca.a.d S = new ca.a.d("MULTI_PROCESS", "MULTI_PROCESS_QUERY");
    public static final ca.a.h T = new ca.a.h("FORCE_DARK", "FORCE_DARK");
    public static final ca.a.d U = new ca.a.d("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR");
    public static final ca.a.d V = new ca.a.d("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER");
    public static final ca.a.d W = new ca.a.d("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1");
    public static final ca.a.d X = new ca.a.d("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS");
    public static final ca.a.d Y = new ca.a.d("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER");
    public static final ca.a.d Z = new ca.a.d("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY");
    public static final ca.a.d a0 = new ca.a.d("GET_COOKIE_INFO", "GET_COOKIE_INFO");

    @Deprecated(forRemoval = true)
    public static final ca.a.d b0 = new ca.a.d("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST");
    public static final ca.a.d c0 = new ca.a.d("USER_AGENT_METADATA", "USER_AGENT_METADATA");
    public static final ca.a.d d0 = new b("USER_AGENT_METADATA_FORM_FACTORS", "USER_AGENT_METADATA");
    public static final ca.a.d e0 = new c("MULTI_PROFILE", "MULTI_PROFILE");
    public static final ca.a.d f0 = new ca.a.d("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR");
    public static final ca.a.d g0 = new ca.a.d("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS");
    public static final ca.a.d h0 = new ca.a.d("MUTE_AUDIO", "MUTE_AUDIO");
    public static final ca.a.d i0 = new ca.a.d("WEB_AUTHENTICATION", "WEB_AUTHENTICATION");
    public static final ca.a.d j0 = new ca.a.d("SPECULATIVE_LOADING_STATUS", "SPECULATIVE_LOADING");
    public static final ca.a.d k0 = new ca.a.d("BACK_FORWARD_CACHE", "BACK_FORWARD_CACHE");
    public static final ca.a.d l0 = new ca.a.d("BACK_FORWARD_CACHE_SETTINGS", "BACK_FORWARD_CACHE_SETTINGS");
    public static final ca.a.d m0 = new ca.a.d("DELETE_BROWSING_DATA", "WEB_STORAGE_DELETE_BROWSING_DATA");
    public static final ca.a.d n0 = new d("PREFETCH_URL_V5", "PREFETCH_URL_V5");
    public static final ca.a.d o0 = new ca.a.d("IMPLEMENTATION_ONLY_FEATURE", "ASYNC_WEBVIEW_STARTUP");
    public static final ca.a.d p0 = new ca.a.d("IMPLEMENTATION_ONLY_FEATURE", "ASYNC_WEBVIEW_STARTUP_ASYNC_STARTUP_LOCATIONS");
    public static final ca.a.d q0 = new ca.a.d("DEFAULT_TRAFFICSTATS_TAGGING", "DEFAULT_TRAFFICSTATS_TAGGING");
    public static final ca.a.d r0 = new ca.a.d("PRERENDER_URL_V2", "PRERENDER_URL_V3");
    public static final ca.a.d s0 = new ca.a.d("SPECULATIVE_LOADING_CONFIG_V2", "SPECULATIVE_LOADING_CONFIG_V2");
    public static final ca.a.d t0 = new ca.a.d("SAVE_STATE", "SAVE_STATE");
    public static final ca.a.d u0 = new ca.a.d("WEB_VIEW_NAVIGATION_CLIENT_BASIC_USAGE", "WEB_VIEW_NAVIGATION_CLIENT_BASIC_USAGE");
    public static final ca.a.d v0 = new ca.a.d("NAVIGATION_LISTENER_V1", "WEB_VIEW_NAVIGATION_LISTENER_V1");
    public static final ca.a.d w0 = new ca.a.d("PROVIDER_WEAKLY_REF_WEBVIEW", "PROVIDER_WEAKLY_REF_WEBVIEW");
    public static final ca.a.d x0 = new ca.a.d("PAYMENT_REQUEST", "PAYMENT_REQUEST");
    public static final ca.a.d y0 = new ca.a.d("WEBVIEW_BUILDER_EXPERIMENTAL_V1", "WEBVIEW_BUILDER_V1");
    public static final ca.a.d z0 = new ca.a.d("COOKIE_INTERCEPT", "COOKIE_INTERCEPT");
    public static final ca.a.d A0 = new ca.a.d("WARM_UP_RENDERER_PROCESS", "WARM_UP_RENDERER_PROCESS");
    public static final ca.a.d B0 = new ca.a.d("ORIGIN_MATCHED_HEADERS", "EXTRA_HEADER_FOR_ORIGINS");
    public static final ca.a.d C0 = new ca.a.d("CUSTOM_REQUEST_HEADERS", "CUSTOM_REQUEST_HEADERS");
    public static final l.a D0 = new l.a("STARTUP_FEATURE_SET_PROFILES_TO_LOAD", "STARTUP_FEATURE_SET_PROFILES_TO_LOAD");

    @Deprecated
    public static final l.a E0 = new l.a("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE");
    public static final l.a F0 = new l.a("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2");
    public static final ca.a.d G0 = new ca.a.d("PRECONNECT", "PRECONNECT");
    public static final ca.a.d H0 = new ca.a.d("ADD_QUIC_HINTS", "ADD_QUIC_HINTS_V1");
    public static final ca.a.d I0 = new ca.a.d("HYPERLINK_CONTEXT_MENU_ITEMS", "HYPERLINK_CONTEXT_MENU_ITEMS");

    class a extends ca.a.i {
        private final Pattern d;

        a(String str, String str2) {
            super(str, str2);
            this.d = Pattern.compile("\\A\\d+");
        }

        @Override // ca.a
        public boolean c() {
            return super.c();
        }
    }

    class b extends ca.a.d {
        b(String str, String str2) {
            super(str, str2);
        }

        @Override // ca.a
        public boolean c() {
            PackageInfo packageInfoC;
            return super.c() && (packageInfoC = ba.g.c()) != null && k4.a.a(packageInfoC) >= 636700000;
        }
    }

    class c extends ca.a.d {
        c(String str, String str2) {
            super(str, str2);
        }

        @Override // ca.a
        public boolean c() {
            if (super.c() && ba.h.a("MULTI_PROCESS")) {
                return ba.g.f();
            }
            return false;
        }
    }

    class d extends ca.a.d {
        d(String str, String str2) {
            super(str, str2);
        }

        @Override // ca.a
        public boolean c() {
            if (ba.h.a("MULTI_PROFILE")) {
                return super.c();
            }
            return false;
        }
    }

    public static UnsupportedOperationException a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static boolean b(String str) {
        return c(str, ca.a.d());
    }

    public static <T extends g> boolean c(String str, Collection<T> collection) {
        HashSet hashSet = new HashSet();
        for (T t2 : collection) {
            if (t2.a().equals(str)) {
                hashSet.add(t2);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature " + str);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((g) it.next()).isSupported()) {
                return true;
            }
        }
        return false;
    }
}
