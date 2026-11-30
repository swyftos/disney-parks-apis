package com.disney.wdpro.park.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.commons.utils.x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001\u0018B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0010j\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e`\u00112\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/park/analytics/t;", "Lse/c;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/analytics/o;)V", "Lkotlin/Result;", "", "g", "()Ljava/lang/Object;", "", "referrerURL", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "f", "(Ljava/lang/String;)Ljava/util/HashMap;", "d", "()V", "", "responseCode", "a", "(I)V", "b", "Landroid/content/Context;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/analytics/o;", "Lse/a;", "referrerClient", "Lse/a;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class t implements se.c {

    @NotNull
    private static final String ACTION_INSTALL_REFERRER = "install_referrer";

    @NotNull
    private static final String KEY_INSTALL_REFERRER = "install_referrer";

    @NotNull
    private static final String TAG_INSTALL_REFERRER_CLICK_TIME = "install_referrer_click_time";

    @NotNull
    private static final String TAG_INSTALL_REFERRER_INSTALL_TIME = "install_referrer_install_time";

    @NotNull
    private static final String TAG_INSTALL_REFERRER_INSTANT_EXPERIENCE = "install_referrer_instant_experience";

    @NotNull
    private static final String TAG_INSTALL_REFERRER_URL = "install_referrer_url";

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final Context context;

    @NotNull
    private com.disney.wdpro.analytics.o crashHelper;
    private se.a referrerClient;
    public static final int $stable = 8;

    @Inject
    public t(@NotNull Context context, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.context = context;
        this.analyticsHelper = kVar;
        this.crashHelper = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(t tVar) {
        se.a aVarA = se.a.c(tVar.context).a();
        Intrinsics.checkNotNullExpressionValue(aVarA, "build(...)");
        tVar.referrerClient = aVarA;
        if (aVarA == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referrerClient");
            aVarA = null;
        }
        aVarA.d(tVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HashMap<String, String> f(String referrerURL) {
        HashMap<String, String> map = new HashMap<>();
        Iterator it = StringsKt.split$default(referrerURL, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt.split$default((String) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2) {
                map.put(listSplit$default.get(0), listSplit$default.get(1));
            }
        }
        return map;
    }

    private final Object g() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            se.a aVar = this.referrerClient;
            se.a aVar2 = null;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("referrerClient");
                aVar = null;
            }
            se.d dVarB = aVar.b();
            HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(TAG_INSTALL_REFERRER_URL, dVarB.d()), TuplesKt.to(TAG_INSTALL_REFERRER_CLICK_TIME, String.valueOf(dVarB.e())), TuplesKt.to(TAG_INSTALL_REFERRER_INSTALL_TIME, String.valueOf(dVarB.b())), TuplesKt.to(TAG_INSTALL_REFERRER_INSTANT_EXPERIENCE, String.valueOf(dVarB.a()))});
            String strD = dVarB.d();
            Intrinsics.checkNotNullExpressionValue(strD, "getInstallReferrer(...)");
            mapHashMapOf.putAll(f(strD));
            x.s(this.context, "install_referrer", dVarB.d());
            this.analyticsHelper.b("install_referrer", mapHashMapOf);
            se.a aVar3 = this.referrerClient;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("referrerClient");
            } else {
                aVar2 = aVar3;
            }
            aVar2.a();
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.getMessage();
            this.crashHelper.recordHandledException(new o("Error processing referrer", th2));
        }
        return obj;
    }

    public void a(int responseCode) {
        if (responseCode != 0) {
            return;
        }
        g();
    }

    public void b() {
        se.a aVar = this.referrerClient;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("referrerClient");
            aVar = null;
        }
        aVar.d(this);
    }

    public final void d() {
        if (TextUtils.isEmpty(x.l(this.context, "install_referrer", (String) null))) {
            ThreadsKt.thread$default(false, false, (ClassLoader) null, (String) null, 0, new Function0() { // from class: com.disney.wdpro.park.analytics.s
                public final Object invoke() {
                    return t.e(this.a);
                }
            }, 31, (Object) null);
        }
    }
}
