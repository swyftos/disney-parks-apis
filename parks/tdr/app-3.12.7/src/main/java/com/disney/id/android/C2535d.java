package com.disney.id.android;

import U3.C1869d;
import java.net.URL;
import java.util.Locale;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.properties.ObservableProperty;

/* JADX INFO: renamed from: com.disney.id.android.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Config.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u0000 &2\u00020\u0001:\u0001\u0012B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0012\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0019\u0010\"R+\u0010\n\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010$\u001a\u0004\b \u0010%\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/id/android/d;", "", "Lcom/disney/id/android/p$c;", "environment", "", "clientId", "language", "Ljava/net/URL;", "cssOverrideUrl", "Lcom/disney/id/android/p$d;", "logLevel", "<init>", "(Lcom/disney/id/android/p$c;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;Lcom/disney/id/android/p$d;)V", "languagePreference", "", "h", "(Ljava/lang/String;)Z", "LX3/a;", "a", "LX3/a;", "f", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "b", "Lcom/disney/id/android/p$c;", "c", "()Lcom/disney/id/android/p$c;", "Ljava/lang/String;", "()Ljava/lang/String;", "d", "e", "Ljava/net/URL;", "()Ljava/net/URL;", "<set-?>", "Lkotlin/properties/d;", "()Lcom/disney/id/android/p$d;", "g", "(Lcom/disney/id/android/p$d;)V", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class C2535d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final C2552p.c environment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String clientId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String language;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final URL cssOverrideUrl;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p144kotlin.properties.d logLevel;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final /* synthetic */ Qa.m<Object>[] f25820h = {p144kotlin.jvm.internal.O.d(new p144kotlin.jvm.internal.A(C2535d.class, "logLevel", "getLogLevel()Lcom/disney/id/android/OneID$LogLevel;", 0))};

    /* JADX INFO: renamed from: com.disney.id.android.d$b */
    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/id/android/d$b", "Lkotlin/properties/b;", "LQa/m;", "property", "oldValue", "newValue", "Lza/G;", "afterChange", "(LQa/m;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class b extends ObservableProperty<C2552p.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2535d f25827a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, C2535d c2535d) {
            super(obj);
            this.f25827a = c2535d;
        }

        @Override // p144kotlin.properties.ObservableProperty
        protected void afterChange(Qa.m<?> property, C2552p.d oldValue, C2552p.d newValue) {
            C4448t.f(property, "property");
            this.f25827a.f().f(newValue);
        }
    }

    public C2535d(C2552p.c environment, String clientId, String language, URL url, C2552p.d logLevel) throws EmptyStringArgument, InvalidLanguageFormat {
        C4448t.f(environment, "environment");
        C4448t.f(clientId, "clientId");
        C4448t.f(language, "language");
        C4448t.f(logLevel, "logLevel");
        p144kotlin.properties.a aVar = p144kotlin.properties.a.f47295a;
        this.logLevel = new b(logLevel, this);
        C1869d.a().j(this);
        if (Ua.s.i0(clientId)) {
            throw new EmptyStringArgument("The clientId is blank or empty");
        }
        if (!h(language)) {
            throw new InvalidLanguageFormat("The language passed in is invalid.");
        }
        this.environment = environment;
        Locale ROOT = Locale.ROOT;
        C4448t.e(ROOT, "ROOT");
        String upperCase = clientId.toUpperCase(ROOT);
        C4448t.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
        this.clientId = upperCase;
        this.language = language;
        this.cssOverrideUrl = url;
        g(logLevel);
    }

    private final boolean h(String languagePreference) {
        return new Ua.p("^[a-z]{2}-[A-Z]{2}$").i(languagePreference);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final URL getCssOverrideUrl() {
        return this.cssOverrideUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final C2552p.c getEnvironment() {
        return this.environment;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    public final C2552p.d e() {
        return (C2552p.d) this.logLevel.getValue(this, f25820h[0]);
    }

    public final X3.a f() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public final void g(C2552p.d dVar) {
        C4448t.f(dVar, "<set-?>");
        this.logLevel.setValue(this, f25820h[0], dVar);
    }

    public /* synthetic */ C2535d(C2552p.c cVar, String str, String str2, URL url, C2552p.d dVar, int i10, C4440k c4440k) {
        this(cVar, str, (i10 & 4) != 0 ? "en-US" : str2, (i10 & 8) != 0 ? null : url, (i10 & 16) != 0 ? X3.b.INSTANCE.a() : dVar);
    }
}
