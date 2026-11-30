package v9;

import android.annotation.SuppressLint;
import android.content.pm.PackageInfo;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SuppressLint({"UnsafeOptInUsageError"})
public class r {
    public static final v9.a.b a = new v9.a.b("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK");
    public static final v9.a.b b = new v9.a.b("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER");
    public static final v9.a.e c = new v9.a.e("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE");
    public static final v9.a.c d = new v9.a.c("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS");
    public static final v9.a.f e = new v9.a.f("START_SAFE_BROWSING", "START_SAFE_BROWSING");

    @Deprecated
    public static final v9.a.f f = new v9.a.f("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST");

    @Deprecated
    public static final v9.a.f g = new v9.a.f("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST");
    public static final v9.a.f h = new v9.a.f("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST");
    public static final v9.a.f i = new v9.a.f("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST");
    public static final v9.a.f j = new v9.a.f("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL");
    public static final v9.a.c k = new v9.a.c("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE");
    public static final v9.a.c l = new v9.a.c("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE");
    public static final v9.a.c m = new v9.a.c("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS");
    public static final v9.a.c n = new v9.a.c("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS");
    public static final v9.a.c o = new v9.a.c("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS");
    public static final v9.a.c p = new v9.a.c("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST");
    public static final v9.a.b q = new v9.a.b("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR");
    public static final v9.a.b r = new v9.a.b("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR");
    public static final v9.a.c s = new v9.a.c("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS");
    public static final v9.a.f t = new v9.a.f("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT");
    public static final v9.a.c u = new v9.a.c("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT");
    public static final v9.a.b v = new v9.a.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION");
    public static final v9.a.b w = new v9.a.b("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE");
    public static final v9.a.f x = new v9.a.f("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY");
    public static final v9.a.f y = new v9.a.f("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED");
    public static final v9.a.f z = new v9.a.f("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");
    public static final v9.a.b A = new v9.a.b("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE");
    public static final v9.a.b B = new v9.a.b("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE");
    public static final v9.a.d C = new v9.a.d("WEB_MESSAGE_ARRAY_BUFFER", "WEB_MESSAGE_ARRAY_BUFFER");
    public static final v9.a.b D = new v9.a.b("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK");
    public static final v9.a.b E = new v9.a.b("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL");
    public static final v9.a.b F = new v9.a.b("POST_WEB_MESSAGE", "POST_WEB_MESSAGE");
    public static final v9.a.b G = new v9.a.b("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE");
    public static final v9.a.e H = new v9.a.e("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT");
    public static final v9.a.e I = new v9.a.e("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT");
    public static final v9.a.h J = new v9.a.h("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER");
    public static final v9.a.h K = new v9.a.h("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE");
    public static final v9.a.g L = new v9.a.g("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE");
    public static final l.b M = new l.b("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");
    public static final l.a N = new l.a("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");
    public static final l.a O = new l.a("STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES", "STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES");
    public static final v9.a.h P = new v9.a.h("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE");
    public static final v9.a.i Q = new a("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
    public static final v9.a.d R = new v9.a.d("PROXY_OVERRIDE", "PROXY_OVERRIDE:3");
    public static final v9.a.d S = new v9.a.d("MULTI_PROCESS", "MULTI_PROCESS_QUERY");
    public static final v9.a.h T = new v9.a.h("FORCE_DARK", "FORCE_DARK");
    public static final v9.a.d U = new v9.a.d("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR");
    public static final v9.a.d V = new v9.a.d("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER");
    public static final v9.a.d W = new v9.a.d("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1");
    public static final v9.a.d X = new v9.a.d("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS");
    public static final v9.a.d Y = new v9.a.d("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER");
    public static final v9.a.d Z = new v9.a.d("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY");
    public static final v9.a.d a0 = new v9.a.d("GET_COOKIE_INFO", "GET_COOKIE_INFO");

    @Deprecated(forRemoval = com.baidu.mapauto.auth.net.a.c)
    public static final v9.a.d b0 = new v9.a.d("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST");
    public static final v9.a.d c0 = new v9.a.d("USER_AGENT_METADATA", "USER_AGENT_METADATA");
    public static final v9.a.d d0 = new b("USER_AGENT_METADATA_FORM_FACTORS", "USER_AGENT_METADATA");
    public static final v9.a.d e0 = new c("MULTI_PROFILE", "MULTI_PROFILE");
    public static final v9.a.d f0 = new v9.a.d("ATTRIBUTION_REGISTRATION_BEHAVIOR", "ATTRIBUTION_BEHAVIOR");
    public static final v9.a.d g0 = new v9.a.d("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", "WEBVIEW_INTEGRITY_API_STATUS");
    public static final v9.a.d h0 = new v9.a.d("MUTE_AUDIO", "MUTE_AUDIO");
    public static final v9.a.d i0 = new v9.a.d("WEB_AUTHENTICATION", "WEB_AUTHENTICATION");
    public static final v9.a.d j0 = new v9.a.d("SPECULATIVE_LOADING_STATUS", "SPECULATIVE_LOADING");
    public static final v9.a.d k0 = new v9.a.d("BACK_FORWARD_CACHE", "BACK_FORWARD_CACHE");
    public static final v9.a.d l0 = new v9.a.d("BACK_FORWARD_CACHE_SETTINGS", "BACK_FORWARD_CACHE_SETTINGS");
    public static final v9.a.d m0 = new v9.a.d("DELETE_BROWSING_DATA", "WEB_STORAGE_DELETE_BROWSING_DATA");
    public static final v9.a.d n0 = new d("PREFETCH_URL_V5", "PREFETCH_URL_V5");
    public static final v9.a.d o0 = new v9.a.d("IMPLEMENTATION_ONLY_FEATURE", "ASYNC_WEBVIEW_STARTUP");
    public static final v9.a.d p0 = new v9.a.d("IMPLEMENTATION_ONLY_FEATURE", "ASYNC_WEBVIEW_STARTUP_ASYNC_STARTUP_LOCATIONS");
    public static final v9.a.d q0 = new v9.a.d("DEFAULT_TRAFFICSTATS_TAGGING", "DEFAULT_TRAFFICSTATS_TAGGING");
    public static final v9.a.d r0 = new v9.a.d("PRERENDER_URL_V2", "PRERENDER_URL_V3");
    public static final v9.a.d s0 = new v9.a.d("SPECULATIVE_LOADING_CONFIG_V2", "SPECULATIVE_LOADING_CONFIG_V2");
    public static final v9.a.d t0 = new v9.a.d("SAVE_STATE", "SAVE_STATE");
    public static final v9.a.d u0 = new v9.a.d("WEB_VIEW_NAVIGATION_CLIENT_BASIC_USAGE", "WEB_VIEW_NAVIGATION_CLIENT_BASIC_USAGE");
    public static final v9.a.d v0 = new v9.a.d("NAVIGATION_LISTENER_V1", "WEB_VIEW_NAVIGATION_LISTENER_V1");
    public static final v9.a.d w0 = new v9.a.d("PROVIDER_WEAKLY_REF_WEBVIEW", "PROVIDER_WEAKLY_REF_WEBVIEW");
    public static final v9.a.d x0 = new v9.a.d("PAYMENT_REQUEST", "PAYMENT_REQUEST");
    public static final v9.a.d y0 = new v9.a.d("WEBVIEW_BUILDER_EXPERIMENTAL_V1", "WEBVIEW_BUILDER_V1");
    public static final v9.a.d z0 = new v9.a.d("COOKIE_INTERCEPT", "COOKIE_INTERCEPT");
    public static final v9.a.d A0 = new v9.a.d("WARM_UP_RENDERER_PROCESS", "WARM_UP_RENDERER_PROCESS");
    public static final v9.a.d B0 = new v9.a.d("ORIGIN_MATCHED_HEADERS", "EXTRA_HEADER_FOR_ORIGINS");
    public static final v9.a.d C0 = new v9.a.d("CUSTOM_REQUEST_HEADERS", "CUSTOM_REQUEST_HEADERS");
    public static final l.a D0 = new l.a("STARTUP_FEATURE_SET_PROFILES_TO_LOAD", "STARTUP_FEATURE_SET_PROFILES_TO_LOAD");

    @Deprecated
    public static final l.a E0 = new l.a("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE");
    public static final l.a F0 = new l.a("STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2", "STARTUP_FEATURE_SET_UI_THREAD_STARTUP_MODE_V2");
    public static final v9.a.d G0 = new v9.a.d("PRECONNECT", "PRECONNECT");
    public static final v9.a.d H0 = new v9.a.d("ADD_QUIC_HINTS", "ADD_QUIC_HINTS_V1");
    public static final v9.a.d I0 = new v9.a.d("HYPERLINK_CONTEXT_MENU_ITEMS", "HYPERLINK_CONTEXT_MENU_ITEMS");

    class a extends v9.a.i {
        private final Pattern d;

        a(String str, String str2) {
            super(str, str2);
            this.d = Pattern.compile("\\A\\d+");
        }

        @Override // v9.a
        public boolean c() {
            return super.c();
        }
    }

    class b extends v9.a.d {
        b(String str, String str2) {
            super(str, str2);
        }

        @Override // v9.a
        public boolean c() {
            PackageInfo packageInfoC;
            return super.c() && (packageInfoC = u9.g.c()) != null && g4.a.a(packageInfoC) >= 636700000;
        }
    }

    class c extends v9.a.d {
        c(String str, String str2) {
            super(str, str2);
        }

        @Override // v9.a
        public boolean c() {
            if (super.c() && u9.h.a("MULTI_PROCESS")) {
                return u9.g.f();
            }
            return false;
        }
    }

    class d extends v9.a.d {
        d(String str, String str2) {
            super(str, str2);
        }

        @Override // v9.a
        public boolean c() {
            if (u9.h.a("MULTI_PROFILE")) {
                return super.c();
            }
            return false;
        }
    }

    public static UnsupportedOperationException a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static boolean b(String str) {
        return c(str, v9.a.d());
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
