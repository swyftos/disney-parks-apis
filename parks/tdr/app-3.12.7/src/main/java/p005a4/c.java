package p005a4;

import p144kotlin.Metadata;
import p314y0.e;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: OneIDTrackerEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\bM\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\bj\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bP¨\u0006Q"}, d2 = {"La4/c;", "", "", "actionName", "La4/n$b;", "throttle", "<init>", "(Ljava/lang/String;ILjava/lang/String;La4/n$b;)V", "g", "()La4/n$b;", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "La4/n$b;", "c", "d", "e", "f", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "V", "W", "X", "Y", "Z", "i0", "j0", "k0", "l0", "m0", "n0", "o0", "p0", "q0", "r0", "s0", "t0", "u0", "v0", "w0", "x0", "y0", "z0", "A0", "B0", "C0", "D0", "E0", "F0", "G0", "H0", "I0", "J0", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final c f14623A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final c f14624A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final c f14625B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final c f14626B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final c f14627C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final c f14628C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final c f14629D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final c f14630D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final c f14631E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final c f14632E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final c f14633F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final c f14634F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final c f14635G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final c f14636G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final c f14637H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final c f14638H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final c f14639I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final c f14640I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final c f14641J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public static final c f14642J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    private static final /* synthetic */ c[] f14643K0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final c f14644V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final c f14645W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final c f14646X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final c f14647Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final c f14648Z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f14649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f14650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f14651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f14652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f14653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f14654h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f14655i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final c f14656i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f14657j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final c f14658j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f14659k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final c f14660k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f14661l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final c f14662l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f14663m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final c f14664m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f14665n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final c f14666n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f14667o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final c f14668o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final c f14669p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final c f14670p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final c f14671q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final c f14672q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final c f14673r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final c f14674r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final c f14675s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final c f14676s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final c f14677t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final c f14678t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final c f14679u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final c f14680u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final c f14681v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final c f14682v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final c f14683w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final c f14684w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final c f14685x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final c f14686x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final c f14687y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final c f14688y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final c f14689z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final c f14690z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String actionName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n.b throttle;

    static {
        n.b bVar = n.b.NONE;
        f14649c = new c("API_BEGIN_RECOVERY", 0, "api:begin:recovery", bVar);
        f14650d = new c("API_COMPLETE_RECOVERY", 1, "api:complete:recovery", bVar);
        f14651e = new c("API_GET_EDITABLE_PROFILE_FIELDS", 2, "api:get:editableprofilefields", bVar);
        n.b bVar2 = n.b.HIGH;
        f14652f = new c("API_GET_GUEST", 3, "api:get:guest", bVar2);
        f14653g = new c("API_GET_GUESTFLOW", 4, "api:get:guestflow", bVar);
        f14654h = new c("API_GET_GUEST_SYNC", 5, "api:get:guest:sync", bVar2);
        f14655i = new c("API_GET_IDENTITYFLOWCONFIG", 6, "api:get:identityflowconfig", bVar);
        f14657j = new c("API_GET_INLINE_NEWSLETTERS", 7, "api:get:inlinenewsletters", bVar);
        f14659k = new c("API_GET_LOGGED_IN_STATUS", 8, "api:get:loggedinstatus", bVar2);
        f14661l = new c("API_GET_REGISTER_FLOW_CONFIG", 9, "api:get:registerflowconfig", bVar);
        f14663m = new c("API_GET_SITECONFIG", 10, "api:get:siteconfig", bVar);
        f14665n = new c("API_GET_SWID", 11, "api:get:swid", bVar2);
        n.b bVar3 = n.b.NORMAL;
        f14667o = new c("API_GET_TOKEN", 12, "api:get:token", bVar3);
        f14669p = new c("API_GET_TRUST_STATE_STATUS", 13, "api:get:truststatestatus", bVar2);
        f14671q = new c("API_GET_UNID", 14, "api:get:unid", bVar3);
        f14673r = new c("API_GET_UNID_ASYNC", 15, "api:get:unid:async", bVar3);
        f14675s = new c("API_GET_PASSWORD_SCORE", 16, "api:get:passwordscore", bVar2);
        f14677t = new c("API_INIT", 17, "api:init", bVar);
        f14679u = new c("API_LAUNCH_EMAIL_VERIFICATION", 18, "api:launch:emailverification", bVar);
        f14681v = new c("API_LAUNCH_IDENTITYFLOW", 19, "api:launch:identityflow", bVar);
        f14683w = new c("API_LAUNCH_LOGIN", 20, "api:launch:login", bVar);
        f14685x = new c("API_LAUNCH_NEWSLETTERS", 21, "api:launch:newsletters", bVar);
        f14687y = new c("API_LAUNCH_PROFILE", 22, "api:launch:profile", bVar);
        f14689z = new c("API_LAUNCH_REAUTH", 23, "api:launch:reauth", bVar);
        f14623A = new c("API_LAUNCH_REGISTRATION", 24, "api:launch:registration", bVar);
        f14625B = new c("API_LOGIN", 25, "api:login", bVar);
        f14627C = new c("API_LOGOUT", 26, "api:logout", bVar);
        f14629D = new c("API_REGISTER", 27, "api:register", bVar);
        f14631E = new c("API_RESOLVE_PPU", 28, "api:resolve:ppu", bVar);
        f14633F = new c("API_SET_DEFAULT_OPTIONS", 29, "api:set:defaultoptions", bVar2);
        f14635G = new c("API_SET_DELEGATE", 30, "api:set:delegate", bVar2);
        f14637H = new c("API_SET_EDITABLE_PROFILE_FIELDS", 31, "api:set:editableprofilefields", bVar);
        f14639I = new c("API_SET_INLINE_NEWSLETTERS", 32, "api:set:inlinenewsletters", bVar);
        f14641J = new c("API_UPDATE_MARKETING", 33, "api:update:marketing", bVar);
        f14644V = new c("API_VALIDATE_OTP", 34, "api:validate:otp", bVar);
        f14645W = new c("EVENT_CREATE", 35, "event:create", bVar);
        f14646X = new c("EVENT_EXTERNAL_LINK", 36, "event:externallink", bVar);
        f14647Y = new c("EVENT_INITIALIZED", 37, "event:initialized", bVar3);
        f14648Z = new c("EVENT_LAUNCH_EXPIRED_SESSION", 38, "event:launch:expiredsession", bVar);
        f14656i0 = new c("EVENT_LAUNCH_PPU", 39, "event:launch:ppu", bVar);
        f14658j0 = new c("EVENT_LOGIN", 40, "event:login", bVar);
        f14660k0 = new c("LOG_BIOMETRIC_CHECK", 41, "log:biometric:check", bVar);
        f14662l0 = new c("LOG_BIOMETRIC_OPTOUT", 42, "log:biometric:optout", bVar);
        f14664m0 = new c("LOG_CLEAR_STORAGE", 43, "log:clear:storage", bVar);
        f14666n0 = new c("LOG_ERROR_RESUME_COROUTINE", 44, "log:error:resumecoroutine", bVar);
        f14668o0 = new c("LOG_EXTERNAL_REFRESH", 45, "log:external:refresh", bVar);
        f14670p0 = new c("LOG_GET_BUNDLE", 46, "log:get:bundle", bVar3);
        f14672q0 = new c("LOG_GET_CONFIG_CACHED", 47, "log:get:config:cached", bVar3);
        f14674r0 = new c("LOG_GET_CONFIG_DATA", 48, "log:get:config:data", bVar3);
        f14676s0 = new c("LOG_INSTALL", 49, "log:install", bVar);
        f14678t0 = new c("LOG_INSTANTIATE_WEBVIEW", 50, "log:instantiate:webview", bVar);
        f14680u0 = new c("LOG_LIGHTBOX_TIMEOUT", 51, "log:lightbox:timeout", bVar);
        f14682v0 = new c("LOG_MIGRATE", 52, "log:migrate", bVar);
        f14684w0 = new c("SERVICE_CLICKBACK_CHANGE_PASSWORD", 53, "service:clickback:changepassword", bVar);
        f14686x0 = new c("SERVICE_DOWNLOAD_BUNDLE", 54, "service:download:bundle", bVar3);
        f14688y0 = new c("SERVICE_DOWNLOAD_CONFIG", 55, "service:download:config", bVar3);
        f14690z0 = new c("SERVICE_GUESTFLOW", 56, "service:guestflow", bVar);
        f14624A0 = new c("SERVICE_LOGIN", 57, "service:login", bVar);
        f14626B0 = new c("SERVICE_LOGIN_RECOVERY", 58, "service:login:recovery", bVar);
        f14628C0 = new c("SERVICE_LOGOUT", 59, "service:logout", bVar);
        f14630D0 = new c("SERVICE_OTP_REDEEM", 60, "service:otpredeem", bVar);
        f14632E0 = new c("SERVICE_REFRESH_GUEST", 61, "service:refresh:guest", bVar);
        f14634F0 = new c("SERVICE_REFRESH_TOKEN", 62, "service:refresh:token", bVar);
        f14636G0 = new c("SERVICE_REGISTER", 63, "service:register", bVar);
        f14638H0 = new c("SERVICE_OTP_RECOVERY", 64, "service:otprecovery", bVar);
        f14640I0 = new c("SERVICE_UPDATE_GUEST", 65, "service:update:guest", bVar);
        f14642J0 = new c("SERVICE_UPDATE_MARKETING", 66, "service:update:marketing", bVar);
        f14643K0 = a();
    }

    private c(String str, int i10, String str2, n.b bVar) {
        super(str, i10);
        this.actionName = str2;
        this.throttle = bVar;
    }

    private static final /* synthetic */ c[] a() {
        return new c[]{f14649c, f14650d, f14651e, f14652f, f14653g, f14654h, f14655i, f14657j, f14659k, f14661l, f14663m, f14665n, f14667o, f14669p, f14671q, f14673r, f14675s, f14677t, f14679u, f14681v, f14683w, f14685x, f14687y, f14689z, f14623A, f14625B, f14627C, f14629D, f14631E, f14633F, f14635G, f14637H, f14639I, f14641J, f14644V, f14645W, f14646X, f14647Y, f14648Z, f14656i0, f14658j0, f14660k0, f14662l0, f14664m0, f14666n0, f14668o0, f14670p0, f14672q0, f14674r0, f14676s0, f14678t0, f14680u0, f14682v0, f14684w0, f14686x0, f14688y0, f14690z0, f14624A0, f14626B0, f14628C0, f14630D0, f14632E0, f14634F0, f14636G0, f14638H0, f14640I0, f14642J0};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f14643K0.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getActionName() {
        return this.actionName;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final n.b getThrottle() {
        return this.throttle;
    }
}
