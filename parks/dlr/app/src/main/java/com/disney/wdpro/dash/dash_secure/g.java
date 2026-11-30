package com.disney.wdpro.dash.dash_secure;

import android.content.Context;
import com.couchbase.lite.Database;
import com.disney.wdpro.dine.util.DineCrashHelper;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0004\u0018\u0000 F2\u00020\u0001:\u0001+Br\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0017\u0010\u0016\u001a\u0013\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0014¢\u0006\u0002\b\u00150\u00130\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\"H\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020\"H\u0016¢\u0006\u0004\b)\u0010&J\u000f\u0010*\u001a\u00020\"H\u0016¢\u0006\u0004\b*\u0010&J\u0017\u0010+\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b+\u0010$J\u0017\u0010,\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b,\u0010$J\u000f\u0010-\u001a\u00020\"H\u0016¢\u0006\u0004\b-\u0010&J\u0011\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00108R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00109R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010:R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010;R%\u0010\u0016\u001a\u0013\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0014¢\u0006\u0002\b\u00150\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010<R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010=R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010>R\u001c\u0010@\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b@\u0010A\u0012\u0004\bB\u0010&R\u001c\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/g;", "Lcom/disney/wdpro/dash/dash_secure/f;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/dash/couchbase/j;", "couchBaseEnvironment", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "Lcom/disney/wdpro/dash/dash_secure/e;", "dashSecureConfig", "Lcom/disney/wdpro/dash/couchbase/m;", "databaseManager", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Ljava/util/Optional;", "", "Lcom/disney/wdpro/dash/couchbase/n;", "Lkotlin/jvm/JvmSuppressWildcards;", "collectionChangeListeners", "Lcom/disney/wdpro/dash/dash_secure/f0;", "sessionProvider", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/dash/couchbase/j;Lcom/disney/wdpro/commons/i18n/a;Lcom/disney/wdpro/dash/dash_secure/e;Lcom/disney/wdpro/dash/couchbase/m;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/commons/n;Ljava/util/Optional;Lcom/disney/wdpro/dash/dash_secure/f0;Lcom/disney/wdpro/commons/x;)V", "", "b", "()Ljava/lang/String;", "Lcom/disney/wdpro/dash/dash_secure/j;", "listener", "", "k", "(Lcom/disney/wdpro/dash/dash_secure/j;)V", "i", "()V", "j", "l", "d", "e", "a", "c", "h", "Lcom/disney/wdpro/dash/couchbase/w;", "g", "()Lcom/disney/wdpro/dash/couchbase/w;", "", "f", "()Z", "Landroid/content/Context;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/dash/couchbase/j;", "Lcom/disney/wdpro/commons/i18n/a;", "Lcom/disney/wdpro/dash/dash_secure/e;", "Lcom/disney/wdpro/dash/couchbase/m;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/commons/n;", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/f0;", "Lcom/disney/wdpro/commons/x;", "", "isDBAvailable", "I", "isDBAvailable$annotations", "", "onAvailableListeners", "Ljava/util/Set;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDashSecureFactoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashSecureFactoryImpl.kt\ncom/disney/wdpro/dash/dash_secure/DashSecureFactoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,317:1\n1563#2:318\n1634#2,3:319\n1869#2,2:322\n1869#2,2:325\n1869#2,2:327\n1869#2,2:329\n1#3:324\n*S KotlinDebug\n*F\n+ 1 DashSecureFactoryImpl.kt\ncom/disney/wdpro/dash/dash_secure/DashSecureFactoryImpl\n*L\n71#1:318\n71#1:319,3\n158#1:322,2\n176#1:325,2\n183#1:327,2\n190#1:329,2\n*E\n"})
public final class g implements f {

    @NotNull
    private static final String SESSION_ID_HEADER_KEY = "Set-Cookie";

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final Optional<Set<com.disney.wdpro.dash.couchbase.n>> collectionChangeListeners;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.j couchBaseEnvironment;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final DashSecureConfig dashSecureConfig;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.m databaseManager;

    @NotNull
    private final com.disney.wdpro.commons.i18n.a disneyLocale;
    private int isDBAvailable;

    @NotNull
    private final Set<j> onAvailableListeners;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @NotNull
    private final f0 sessionProvider;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @Inject
    public g(@NotNull Context context, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.dash.couchbase.j jVar, @NotNull com.disney.wdpro.commons.i18n.a aVar, @NotNull DashSecureConfig dashSecureConfig, @NotNull com.disney.wdpro.dash.couchbase.m mVar, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull com.disney.wdpro.commons.n nVar, @NotNull Optional<Set<com.disney.wdpro.dash.couchbase.n>> optional, @NotNull f0 f0Var, @NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(jVar, "couchBaseEnvironment");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(mVar, "databaseManager");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(optional, "collectionChangeListeners");
        Intrinsics.checkNotNullParameter(f0Var, "sessionProvider");
        Intrinsics.checkNotNullParameter(xVar, DineCrashHelper.DINE_RESERVATION_TIME);
        this.context = context;
        this.crashHelper = oVar;
        this.couchBaseEnvironment = jVar;
        this.disneyLocale = aVar;
        this.dashSecureConfig = dashSecureConfig;
        this.databaseManager = mVar;
        this.authenticationManager = fVar;
        this.parkAppConfiguration = nVar;
        this.collectionChangeListeners = optional;
        this.sessionProvider = f0Var;
        this.time = xVar;
        this.onAvailableListeners = new LinkedHashSet();
    }

    private final String b() throws InvalidKeySpecException {
        String strE = lm.e.INSTANCE.e(this.authenticationManager.getUserSwid() + this.parkAppConfiguration.f(), "com.disney.wdpro.commons");
        this.authenticationManager.getUserSwid();
        this.parkAppConfiguration.f();
        return strE;
    }

    private final void i() {
        this.isDBAvailable = 1;
        for (j jVar : this.onAvailableListeners) {
            if (jVar != null) {
                jVar.onDatabaseAvailable();
            }
        }
    }

    private final void j() {
        this.isDBAvailable = 3;
        for (j jVar : this.onAvailableListeners) {
            if (jVar != null) {
                jVar.onFailedDatabaseInitialization();
            }
        }
    }

    private final void k(j listener) {
        Integer numValueOf = Integer.valueOf(this.isDBAvailable);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (iIntValue == 1) {
                if (listener != null) {
                    listener.onDatabaseAvailable();
                }
            } else if (iIntValue == 2) {
                if (listener != null) {
                    listener.onDatabaseRemoved();
                }
            } else if (iIntValue == 3 && listener != null) {
                listener.onFailedDatabaseInitialization();
            }
        }
    }

    private final void l() {
        this.isDBAvailable = 2;
        for (j jVar : this.onAvailableListeners) {
            if (jVar != null) {
                jVar.onDatabaseRemoved();
            }
        }
    }

    @Override // com.disney.wdpro.dash.dash_secure.f
    public void a(@NotNull j listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onAvailableListeners.add(listener);
        k(listener);
    }

    @Override // com.disney.wdpro.dash.dash_secure.f
    public void c(@NotNull j listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onAvailableListeners.remove(listener);
    }

    @Override // com.disney.wdpro.dash.dash_secure.f
    public void d() {
        try {
            this.authenticationManager.isUserAuthenticated();
            this.authenticationManager.getUserSwid();
            nm.b.b(this.dashSecureConfig);
            com.disney.wdpro.dash.couchbase.w.c cVarO = new com.disney.wdpro.dash.couchbase.w.c(this.context, this.crashHelper).B(this.dashSecureConfig.getDatabaseName()).A().x().I(180000).H().L(this.couchBaseEnvironment.getPrivateSessionUrl()).K(this.sessionProvider).O(this.couchBaseEnvironment.getPrivateSyncGatewayUrl());
            List<com.disney.wdpro.dash.couchbase.i> listA = this.dashSecureConfig.a();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
            for (com.disney.wdpro.dash.couchbase.i iVar : listA) {
                String userSwid = this.authenticationManager.getUserSwid();
                Intrinsics.checkNotNull(userSwid);
                arrayList.add(h.c(iVar, userSwid, null, 2, null));
            }
            com.disney.wdpro.dash.couchbase.w.c cVarQ = cVarO.z(arrayList).G(this.disneyLocale.a(), this.disneyLocale.c()).E(b()).F().Q(this.time);
            if (this.collectionChangeListeners.isPresent()) {
                cVarQ.C(this.collectionChangeListeners.get());
            }
            com.disney.wdpro.dash.couchbase.w wVarY = cVarQ.y();
            this.databaseManager.a(this.dashSecureConfig.getDatabaseName(), wVarY);
            com.disney.wdpro.dash.couchbase.y.INSTANCE.a().d(wVarY);
            this.dashSecureConfig.getDatabaseName();
            wVarY.k0();
            i();
        } catch (Exception unused) {
            j();
        }
    }

    @Override // com.disney.wdpro.dash.dash_secure.f
    public void e() {
        Object obj;
        Unit unit = null;
        com.disney.wdpro.dash.couchbase.y.INSTANCE.a().d(null);
        com.disney.wdpro.dash.couchbase.w wVarG = g();
        if (wVarG != null) {
            try {
                Result.Companion companion = Result.Companion;
                Database databaseH = wVarG.H();
                if (databaseH != null) {
                    databaseH.delete();
                    unit = Unit.INSTANCE;
                }
                obj = Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.getMessage();
            }
            Result.box-impl(obj);
        }
        this.databaseManager.g(this.dashSecureConfig.getDatabaseName());
        l();
    }

    @Override // com.disney.wdpro.dash.dash_secure.f
    public boolean f() {
        return this.isDBAvailable == 1;
    }

    @Override // com.disney.wdpro.dash.dash_secure.f
    @Nullable
    public com.disney.wdpro.dash.couchbase.w g() {
        return this.databaseManager.e(this.dashSecureConfig.getDatabaseName());
    }

    @Override // com.disney.wdpro.dash.dash_secure.f
    public void h() {
        Iterator<T> it = this.onAvailableListeners.iterator();
        while (it.hasNext()) {
            k((j) it.next());
        }
    }
}
