package com.disney.wdpro.dash.dash_secure;

import android.content.Context;
import com.couchbase.lite.Database;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0004\u0018\u0000 F2\u00020\u0001:\u0001+Br\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0017\u0010\u0016\u001a\u0013\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0014¢\u0006\u0002\b\u00150\u00130\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\"H\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010&J\u000f\u0010)\u001a\u00020\"H\u0016¢\u0006\u0004\b)\u0010&J\u000f\u0010*\u001a\u00020\"H\u0016¢\u0006\u0004\b*\u0010&J\u0017\u0010+\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b+\u0010$J\u0017\u0010,\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b,\u0010$J\u000f\u0010-\u001a\u00020\"H\u0016¢\u0006\u0004\b-\u0010&J\u0011\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00107R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00108R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00109R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010:R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010;R%\u0010\u0016\u001a\u0013\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0014¢\u0006\u0002\b\u00150\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010<R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010=R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010>R\u001c\u0010@\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b@\u0010A\u0012\u0004\bB\u0010&R\u001c\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/d;", "Lcom/disney/wdpro/dash/dash_secure/c;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lqm/n;", "crashHelper", "Lep/j;", "couchBaseEnvironment", "Lso/a;", "disneyLocale", "Lcom/disney/wdpro/dash/dash_secure/b;", "dashSecureConfig", "Lep/m;", "databaseManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Ljava/util/Optional;", "", "Lep/n;", "Lkotlin/jvm/JvmSuppressWildcards;", "collectionChangeListeners", "Lcom/disney/wdpro/dash/dash_secure/c0;", "sessionProvider", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Landroid/content/Context;Lqm/n;Lep/j;Lso/a;Lcom/disney/wdpro/dash/dash_secure/b;Lep/m;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/commons/n;Ljava/util/Optional;Lcom/disney/wdpro/dash/dash_secure/c0;Lcom/disney/wdpro/commons/x;)V", "", "h", "()Ljava/lang/String;", "Lcom/disney/wdpro/dash/dash_secure/g;", "listener", "", "k", "(Lcom/disney/wdpro/dash/dash_secure/g;)V", "i", "()V", "j", "l", "c", "d", "a", "b", "g", "Lep/w;", "f", "()Lep/w;", "", "e", "()Z", "Landroid/content/Context;", "Lqm/n;", "Lep/j;", "Lso/a;", "Lcom/disney/wdpro/dash/dash_secure/b;", "Lep/m;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/commons/n;", "Ljava/util/Optional;", "Lcom/disney/wdpro/dash/dash_secure/c0;", "Lcom/disney/wdpro/commons/x;", "", "isDBAvailable", "I", "isDBAvailable$annotations", "", "onAvailableListeners", "Ljava/util/Set;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDashSecureFactoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashSecureFactoryImpl.kt\ncom/disney/wdpro/dash/dash_secure/DashSecureFactoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,317:1\n1563#2:318\n1634#2,3:319\n1869#2,2:322\n1869#2,2:325\n1869#2,2:327\n1869#2,2:329\n1#3:324\n*S KotlinDebug\n*F\n+ 1 DashSecureFactoryImpl.kt\ncom/disney/wdpro/dash/dash_secure/DashSecureFactoryImpl\n*L\n71#1:318\n71#1:319,3\n158#1:322,2\n176#1:325,2\n183#1:327,2\n190#1:329,2\n*E\n"})
public final class d implements c {
    private final AuthenticationManager authenticationManager;
    private final Optional<Set<ln0.n>> collectionChangeListeners;
    private final Context context;
    private final ln0.j couchBaseEnvironment;
    private final qm.n crashHelper;
    private final DashSecureConfig dashSecureConfig;
    private final ln0.m databaseManager;
    private final so.a disneyLocale;
    private int isDBAvailable;
    private final Set<g> onAvailableListeners;
    private final com.disney.wdpro.commons.n parkAppConfiguration;
    private final c0 sessionProvider;
    private final com.disney.wdpro.commons.x time;

    @Inject
    public d(Context context, qm.n nVar, ln0.j jVar, so.a aVar, DashSecureConfig dashSecureConfig, ln0.m mVar, AuthenticationManager authenticationManager, com.disney.wdpro.commons.n nVar2, Optional<Set<ln0.n>> optional, c0 c0Var, com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(jVar, "couchBaseEnvironment");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        Intrinsics.checkNotNullParameter(dashSecureConfig, "dashSecureConfig");
        Intrinsics.checkNotNullParameter(mVar, "databaseManager");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(nVar2, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(optional, "collectionChangeListeners");
        Intrinsics.checkNotNullParameter(c0Var, "sessionProvider");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.context = context;
        this.crashHelper = nVar;
        this.couchBaseEnvironment = jVar;
        this.disneyLocale = aVar;
        this.dashSecureConfig = dashSecureConfig;
        this.databaseManager = mVar;
        this.authenticationManager = authenticationManager;
        this.parkAppConfiguration = nVar2;
        this.collectionChangeListeners = optional;
        this.sessionProvider = c0Var;
        this.time = xVar;
        this.onAvailableListeners = new LinkedHashSet();
    }

    private final String h() throws InvalidKeySpecException {
        String strE = ap.e.INSTANCE.e(this.authenticationManager.getUserSwid() + this.parkAppConfiguration.f(), "com.disney.wdpro.commons");
        this.authenticationManager.getUserSwid();
        this.parkAppConfiguration.f();
        return strE;
    }

    private final void i() {
        this.isDBAvailable = 1;
        for (g gVar : this.onAvailableListeners) {
            if (gVar != null) {
                gVar.onDatabaseAvailable();
            }
        }
    }

    private final void j() {
        this.isDBAvailable = 3;
        for (g gVar : this.onAvailableListeners) {
            if (gVar != null) {
                gVar.onFailedDatabaseInitialization();
            }
        }
    }

    private final void k(g listener) {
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
        for (g gVar : this.onAvailableListeners) {
            if (gVar != null) {
                gVar.onDatabaseRemoved();
            }
        }
    }

    @Override // com.disney.wdpro.dash.dash_secure.c
    public void a(g listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onAvailableListeners.add(listener);
        k(listener);
    }

    @Override // com.disney.wdpro.dash.dash_secure.c
    public void b(g listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onAvailableListeners.remove(listener);
    }

    @Override // com.disney.wdpro.dash.dash_secure.c
    public void c() {
        try {
            this.authenticationManager.isUserAuthenticated();
            this.authenticationManager.getUserSwid();
            gp.b.b(this.dashSecureConfig);
            ep.w.c cVarP = new ep.w.c(this.context, this.crashHelper).B(this.dashSecureConfig.getDatabaseName()).A().x().J(180000).I().M(this.couchBaseEnvironment.getPrivateSessionUrl()).L(this.sessionProvider).P(this.couchBaseEnvironment.getPrivateSyncGatewayUrl());
            List<ln0.i> listA = this.dashSecureConfig.a();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
            for (ln0.i iVar : listA) {
                String userSwid = this.authenticationManager.getUserSwid();
                Intrinsics.checkNotNull(userSwid);
                arrayList.add(e.c(iVar, userSwid, null, 2, null));
            }
            ep.w.c cVarR = cVarP.z(arrayList).H(this.disneyLocale.a(), this.disneyLocale.c()).E(h()).G().R(this.time);
            if (this.collectionChangeListeners.isPresent()) {
                cVarR.C(this.collectionChangeListeners.get());
            }
            ln0.w wVarY = cVarR.y();
            this.databaseManager.a(this.dashSecureConfig.getDatabaseName(), wVarY);
            ln0.y.INSTANCE.a().d(wVarY);
            this.dashSecureConfig.getDatabaseName();
            wVarY.j0();
            i();
        } catch (Exception unused) {
            j();
        }
    }

    @Override // com.disney.wdpro.dash.dash_secure.c
    public void d() {
        Object obj;
        Unit unit = null;
        ln0.y.INSTANCE.a().d(null);
        ln0.w wVarF = f();
        if (wVarF != null) {
            try {
                Result.Companion companion = Result.Companion;
                Database databaseH = wVarF.H();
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
        this.databaseManager.f(this.dashSecureConfig.getDatabaseName());
        l();
    }

    @Override // com.disney.wdpro.dash.dash_secure.c
    public boolean e() {
        return this.isDBAvailable == 1;
    }

    @Override // com.disney.wdpro.dash.dash_secure.c
    public ln0.w f() {
        return this.databaseManager.d(this.dashSecureConfig.getDatabaseName());
    }

    @Override // com.disney.wdpro.dash.dash_secure.c
    public void g() {
        Iterator<T> it = this.onAvailableListeners.iterator();
        while (it.hasNext()) {
            k((g) it.next());
        }
    }
}
