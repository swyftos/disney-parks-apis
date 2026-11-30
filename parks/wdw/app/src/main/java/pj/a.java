package pj;

import ak.a4;
import ak.a9;
import ak.ik;
import ak.j5;
import ak.l4;
import ak.n2;
import ak.oe;
import ak.pg;
import ak.q7;
import ak.ub;
import ak.wa;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import dj.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vi.b;
import zi.c;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u000eJM\u0010%\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J)\u00102\u001a\u00020\f\"\b\b\u0000\u0010/*\u00020#2\u0006\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00028\u0000H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b5\u0010\tJ\u000f\u00106\u001a\u00020\u0007H\u0016¢\u0006\u0004\b6\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020'088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010<R\u0016\u0010@\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0016\u0010D\u001a\u0004\u0018\u00010A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0016\u0010G\u001a\u0004\u0018\u00010;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0016\u0010K\u001a\u0004\u0018\u00010H8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lpj/a;", "Lvi/b;", "Ldj/d$b;", "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "flag", ResidentOffersDataFactory.EMPTY_STRING, "n", "(Ljava/lang/String;)Z", "Lwi/a;", "crash", ResidentOffersDataFactory.EMPTY_STRING, "h", "(Lwi/a;)V", "Lwi/b;", "networkEvent", "e", "(Lwi/b;)V", "j", ResidentOffersDataFactory.EMPTY_STRING, "k", "()Ljava/util/List;", ResidentOffersDataFactory.EMPTY_STRING, "crashData", "m", "([B)V", "b", "Lvi/b$c;", "logLevel", "description", "errorType", "errorMessage", "stacktrace", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "additional", "d", "(Lvi/b$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "Lvi/b$a;", "listener", "i", "(Lvi/b$a;)V", "Ldj/c;", "key", "l", "(Ldj/c;)V", "T", "name", "value", "g", "(Ljava/lang/String;Ljava/lang/Object;)V", "featureFlag", "a", "c", "()Z", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/util/List;", "configurationListeners", "Lqi/a;", "Lqi/a;", "lazyScreenViewTracker", "getUserId", "()Ljava/lang/String;", "userId", ResidentOffersDataFactory.EMPTY_STRING, "getSessionId", "()Ljava/lang/Integer;", "sessionId", "f", "()Lqi/a;", "screenViewTracker", "Lzi/b;", "getConfiguration", "()Lzi/b;", "configuration", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nErrorAnalysisLibraryInterfaceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorAnalysisLibraryInterfaceImpl.kt\ncom/contentsquare/android/error/analysis/internal/ErrorAnalysisLibraryInterfaceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,184:1\n1855#2,2:185\n*S KotlinDebug\n*F\n+ 1 ErrorAnalysisLibraryInterfaceImpl.kt\ncom/contentsquare/android/error/analysis/internal/ErrorAnalysisLibraryInterfaceImpl\n*L\n147#1:185,2\n*E\n"})
public final class a implements b, d.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final List<b.a> configurationListeners = new ArrayList();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private qi.a lazyScreenViewTracker;

    /* JADX INFO: renamed from: pj.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class C0285a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.c.values().length];
            try {
                iArr[b.c.WARN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.c.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.c.CRITICAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public a() {
        d preferencesStore;
        pi.a aVarA = pi.a.INSTANCE.a();
        if (aVarA == null || (preferencesStore = aVarA.getPreferencesStore()) == null) {
            return;
        }
        preferencesStore.n(this);
    }

    private final boolean n(String flag) {
        return c.a(pi.a.INSTANCE.a(), flag);
    }

    @Override // vi.b
    public boolean a(@NotNull String featureFlag) {
        oe oeVarL;
        Intrinsics.checkNotNullParameter(featureFlag, "featureFlag");
        wj.b bVarI = wj.b.i();
        if (bVarI == null || (oeVarL = bVarI.l()) == null || !oeVarL.f || oeVarL.g) {
            return false;
        }
        return n(featureFlag);
    }

    @Override // vi.b
    public void b(@NotNull wi.a crash) {
        Intrinsics.checkNotNullParameter(crash, "crash");
        qj.a.a.e(crash.getData());
    }

    @Override // vi.b
    public boolean c() {
        d preferencesStore;
        pi.a aVarA = pi.a.INSTANCE.a();
        if (aVarA == null || (preferencesStore = aVarA.getPreferencesStore()) == null) {
            return false;
        }
        return preferencesStore.b(dj.c.LOCAL_LOG_VISUALIZER_MODE, false);
    }

    @Override // vi.b
    public void d(@NotNull b.c logLevel, @NotNull String description, @NotNull String errorType, @NotNull String errorMessage, @NotNull String stacktrace, @Nullable Map<String, ? extends Object> additional) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(stacktrace, "stacktrace");
        int i = C0285a.a[logLevel.ordinal()];
        if (i == 1) {
            ub.a.a(description, additional);
        } else if (i == 2) {
            ub.a.b(description, errorType, errorMessage, stacktrace, additional);
        } else {
            if (i != 3) {
                return;
            }
            ub.a.c(description, stacktrace, additional);
        }
    }

    @Override // vi.b
    public void e(@NotNull wi.b networkEvent) {
        Intrinsics.checkNotNullParameter(networkEvent, "networkEvent");
        pg.k.getClass();
        pg pgVar = pg.l;
        if (pgVar != null) {
            l4 l4Var = new l4(networkEvent);
            Intrinsics.checkNotNullParameter(l4Var, "event");
            n2 n2Var = pgVar.a;
            Intrinsics.checkNotNullParameter(l4Var, "newEvent");
            StringBuilder sb = new StringBuilder();
            sb.append("API Error Details - " + l4Var.b.getHttpMethod() + ' ' + l4Var.b.getStatusCode() + ' ' + l4Var.b.getUrl());
            l4.d(", Request Headers", sb, l4Var.b.getCustomRequestHeaders(), l4Var.b.k());
            l4.d(", Response Headers", sb, l4Var.b.getCustomResponseHeaders(), l4Var.b.l());
            l4.d(", Request Body Attributes", sb, l4Var.b.getRequestBodyAttributes(), l4Var.b.m());
            l4.d(", Response Body Attributes", sb, l4Var.b.getResponseBodyAttributes(), l4Var.b.n());
            if (l4Var.b.getRequestBody() != null) {
                sb.append(", Request Body: (encrypted)");
            }
            if (l4Var.b.getResponseBody() != null) {
                sb.append(", Response Body: (encrypted)");
            }
            if (l4Var.b.getQueryParameters() != null) {
                sb.append(", Query Parameters (encrypted)");
            }
            l4Var.c.f(sb.toString());
            a9 a9Var = n2Var.a;
            synchronized (a9Var) {
                Intrinsics.checkNotNullParameter(l4Var, "event");
                a9Var.a.add(l4Var);
            }
        }
    }

    @Override // vi.b
    @Nullable
    public qi.a f() {
        pi.a aVarA = pi.a.INSTANCE.a();
        d preferencesStore = aVarA != null ? aVarA.getPreferencesStore() : null;
        if (this.lazyScreenViewTracker == null && preferencesStore != null) {
            this.lazyScreenViewTracker = new qi.a(preferencesStore);
        }
        return this.lazyScreenViewTracker;
    }

    @Override // vi.b
    public <T> void g(@NotNull String name, @NotNull T value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        tj.a.a.d(name, value);
    }

    @Override // vi.b
    @Nullable
    public zi.b getConfiguration() {
        pi.a aVarA = pi.a.INSTANCE.a();
        if (aVarA != null) {
            return aVarA.getConfiguration();
        }
        return null;
    }

    @Override // vi.b
    @Nullable
    public Integer getSessionId() {
        ej.c cVarM;
        wj.b bVarI = wj.b.i();
        if (bVarI == null || (cVarM = bVarI.m()) == null) {
            return null;
        }
        return Integer.valueOf(cVarM.getSessionId());
    }

    @Override // vi.b
    @Nullable
    public String getUserId() {
        ej.c cVarM;
        wj.b bVarI = wj.b.i();
        if (bVarI == null || (cVarM = bVarI.m()) == null) {
            return null;
        }
        return cVarM.getUserId();
    }

    /* JADX WARN: Type inference failed for: r8v4, types: [ak.vk, java.lang.Object] */
    @Override // vi.b
    public void h(@NotNull wi.a crash) {
        Intrinsics.checkNotNullParameter(crash, "crash");
        pg.k.getClass();
        pg pgVar = pg.l;
        if (pgVar != null) {
            long timestamp = crash.getTimestamp();
            long jH = crash.getData().h();
            long jI = crash.getData().i();
            String strH = crash.getData().g().h();
            Intrinsics.checkNotNullExpressionValue(strH, "crash.data.context.errorSource");
            j5 j5Var = new j5(timestamp, jH, jI, strH);
            Intrinsics.checkNotNullParameter(j5Var, "event");
            pgVar.j.c(j5Var);
        }
    }

    @Override // vi.b
    public void i(@NotNull b.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.configurationListeners.add(listener);
    }

    @Override // vi.b
    public void j(@NotNull wi.b networkEvent) {
        ik ikVarF;
        Intrinsics.checkNotNullParameter(networkEvent, "networkEvent");
        wj.c cVarC = wj.c.c();
        if (cVarC == null || (ikVarF = cVarC.f()) == null) {
            return;
        }
        wa waVar = ikVarF.a;
        Intrinsics.checkNotNullParameter(networkEvent, "event");
        q7 q7VarD = waVar.k.d();
        Intrinsics.checkNotNullExpressionValue(q7VarD, "csApplicationModule.eventsBuildersFactory");
        a4.a aVar = (a4.a) q7.b(q7VarD, 21);
        aVar.l = networkEvent.getHttpMethod();
        aVar.k = networkEvent.getUrl();
        aVar.o = networkEvent.getStatusCode();
        aVar.m = networkEvent.getRequestTime();
        aVar.n = networkEvent.getResponseTime();
        aVar.p = networkEvent.getSource();
        aVar.q = networkEvent.j();
        aVar.r = networkEvent.n();
        waVar.c.a(aVar);
    }

    @Override // vi.b
    @NotNull
    public List<String> k() {
        return qj.a.a.b();
    }

    @Override // dj.d.b
    public void l(@NotNull dj.c key) {
        Intrinsics.checkNotNullParameter(key, "key");
        for (b.a aVar : this.configurationListeners) {
            if (key == dj.c.RAW_CONFIGURATION_AS_JSON || key == dj.c.TRACKING_ENABLE) {
                aVar.c(key);
            }
        }
    }

    @Override // vi.b
    public void m(@NotNull byte[] crashData) {
        Intrinsics.checkNotNullParameter(crashData, "crashData");
        qj.a.a.d(crashData);
    }
}
