package com.disney.wdpro.park.helpers;

import android.content.Context;
import android.location.Location;
import android.webkit.URLUtil;
import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import androidx.lifecycle.s0;
import com.disney.wdpro.commons.utils.t;
import com.disney.wdpro.commons.utils.x;
import com.disney.wdpro.facility.model.CTA;
import com.disney.wdpro.facility.model.DashboardCardModule;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.activities.hybrid.ContactUsHybridActivity;
import com.disney.wdpro.park.c7;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.dashboard.CardItem;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001GBG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001d2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0013¢\u0006\u0004\b$\u0010\u0015J\r\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020%2\b\b\u0002\u0010)\u001a\u00020%¢\u0006\u0004\b*\u0010+J1\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0.0-2\u0006\u0010,\u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b/\u00100JC\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0.2\u000e\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001012\u0006\u0010)\u001a\u00020%2\u0006\u0010,\u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b4\u00105JG\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0.2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\u001a2\b\u00109\u001a\u0004\u0018\u00010\u001a2\b\u0010:\u001a\u0004\u0018\u00010\u001a2\b\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010@R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010AR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010BR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010CR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010DR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010E¨\u0006H"}, d2 = {"Lcom/disney/wdpro/park/helpers/h;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/k;", "mapConfiguration", "Loo/g;", "dashboardRepository", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/park/c7;", "resortProvider", "Lcom/disney/wdpro/park/data/api/a;", "healthCheckApiClient", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/commons/k;Loo/g;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/google/common/base/p;Lcom/disney/wdpro/park/data/api/a;)V", "", "q", "()V", "", "l", "()J", "p", "", "f", "()Ljava/lang/String;", "Lcom/disney/wdpro/park/helpers/j;", "k", "()Lcom/disney/wdpro/park/helpers/j;", "healthState", "buttonId", "n", "(Lcom/disney/wdpro/park/helpers/j;Ljava/lang/String;)V", "m", "", "r", "()Z", "checkOnProperty", "userOnProperty", "i", "(ZZ)Ljava/lang/String;", ContactUsHybridActivity.CONTACT_US_URL_CATEGORY_PARAM, "Landroidx/lifecycle/m0;", "", "g", "(Ljava/lang/String;Ljava/lang/String;)Landroidx/lifecycle/m0;", "", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItems", "c", "(Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/facility/model/CTA;", "cta", "buttonType", "assetUrl", "cardTitle", "Lcom/disney/wdpro/support/dashboard/CardItem$Module;", "module", "e", "(Lcom/disney/wdpro/facility/model/CTA;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CardItem$Module;)Ljava/util/Map;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/commons/k;", "Loo/g;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/google/common/base/p;", "Lcom/disney/wdpro/park/data/api/a;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthCheckStateHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthCheckStateHelper.kt\ncom/disney/wdpro/park/helpers/HealthCheckStateHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,187:1\n1#2:188\n1669#3,8:189\n*S KotlinDebug\n*F\n+ 1 HealthCheckStateHelper.kt\ncom/disney/wdpro/park/helpers/HealthCheckStateHelper\n*L\n153#1:189,8\n*E\n"})
public final class h {

    @NotNull
    private static final String HEALTH_CHECK_EXPIRY = "health_check_expiry";

    @NotNull
    private static final String HEALTH_CHECK_MODULE_NAME = "Health Check";

    @NotNull
    private static final String HEALTH_CHECK_USER_STATE = "health_check_user_state";

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final oo.g dashboardRepository;

    @NotNull
    private final com.disney.wdpro.park.data.api.a healthCheckApiClient;

    @NotNull
    private final com.disney.wdpro.commons.monitor.l locationMonitor;

    @NotNull
    private final com.disney.wdpro.commons.k mapConfiguration;

    @NotNull
    private final com.google.common.base.p<c7> resortProvider;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[j.values().length];
            try {
                iArr[j.USER_CONFIRMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j.USER_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[j.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Inject
    public h(@NotNull Context context, @NotNull com.disney.wdpro.commons.monitor.l lVar, @NotNull com.disney.wdpro.commons.k kVar, @NotNull oo.g gVar, @NotNull AuthenticationManager authenticationManager, @NotNull com.google.common.base.p<c7> pVar, @NotNull com.disney.wdpro.park.data.api.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(kVar, "mapConfiguration");
        Intrinsics.checkNotNullParameter(gVar, "dashboardRepository");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(pVar, "resortProvider");
        Intrinsics.checkNotNullParameter(aVar, "healthCheckApiClient");
        this.context = context;
        this.locationMonitor = lVar;
        this.mapConfiguration = kVar;
        this.dashboardRepository = gVar;
        this.authenticationManager = authenticationManager;
        this.resortProvider = pVar;
        this.healthCheckApiClient = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(resortItem, "it");
        String facilityId = resortItem.getFacilityId();
        return facilityId == null ? "" : facilityId;
    }

    private final String f() {
        String expirationTime;
        DashboardCardModule dashboardCardModuleD = this.dashboardRepository.d(CardItem.Module.HEALTH_CHECK.getId(), this.authenticationManager.isUserAuthenticated(), r());
        return (dashboardCardModuleD == null || (expirationTime = dashboardCardModuleD.getExpirationTime()) == null) ? "" : expirationTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(p0 p0Var, h hVar, String str, String str2, List list) {
        p0Var.setValue(hVar.c(list, hVar.r(), str, str2));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ String j(h hVar, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = hVar.r();
        }
        return hVar.i(z, z2);
    }

    private final long l() {
        return x.i(this.context, HEALTH_CHECK_EXPIRY, 0L);
    }

    public static /* synthetic */ void o(h hVar, j jVar, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        hVar.n(jVar, str);
    }

    private final void p() {
        long timeInMillis;
        String strF = f();
        if (strF.length() > 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(com.disney.wdpro.commons.x.v());
            calendar.add(11, Integer.parseInt(strF));
            timeInMillis = calendar.getTimeInMillis();
        } else {
            timeInMillis = 0;
        }
        x.p(this.context, HEALTH_CHECK_EXPIRY, timeInMillis);
    }

    private final void q() {
        long jL = l();
        if (jL == 0) {
            p();
        } else if (com.disney.wdpro.commons.x.v().after(new Date(jL))) {
            x.s(this.context, HEALTH_CHECK_USER_STATE, "UNKNOWN");
            p();
        }
    }

    @NotNull
    public final Map<String, String> c(@Nullable List<? extends ResortItem> resortItems, boolean userOnProperty, @NotNull String category, @Nullable String buttonId) {
        Intrinsics.checkNotNullParameter(category, ContactUsHybridActivity.CONTACT_US_URL_CATEGORY_PARAM);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", category);
        linkedHashMap.put(com.disney.wdpro.park.analytics.a.ON_PROPERTY, userOnProperty ? "1" : "0");
        if (buttonId != null) {
            linkedHashMap.put("screen.variant", buttonId);
        }
        if (resortItems != null && (!resortItems.isEmpty())) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : resortItems) {
                if (hashSet.add(((ResortItem) obj).getFacilityId())) {
                    arrayList.add(obj);
                }
            }
            linkedHashMap.put(com.disney.wdpro.park.analytics.a.ENTITY_TYPE, CollectionsKt.joinToString$default(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.park.helpers.g
                public final Object invoke(Object obj2) {
                    return h.d((ResortItem) obj2);
                }
            }, 31, (Object) null));
        }
        return linkedHashMap;
    }

    @NotNull
    public final Map<String, String> e(@NotNull CTA cta, @NotNull String buttonType, @Nullable String assetUrl, @Nullable String cardTitle, @Nullable CardItem.Module module) {
        String id;
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", "Dashboard");
        linkedHashMap.put("action", "ModuleClick");
        linkedHashMap.put("assetid", assetUrl != null ? URLUtil.guessFileName(assetUrl, null, null) : "none");
        if (cardTitle != null) {
            linkedHashMap.put(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME, cardTitle);
        }
        linkedHashMap.put(com.disney.wdpro.park.analytics.a.LINK_TYPE, buttonType + ":" + cta.getText());
        if (module == null || (id = module.getId()) == null) {
            id = "None";
        }
        linkedHashMap.put(com.disney.wdpro.park.analytics.a.MODULE_ID, id);
        linkedHashMap.put("s.list1", ":Health Check");
        return linkedHashMap;
    }

    @NotNull
    public final m0<Map<String, String>> g(@NotNull final String category, @Nullable final String buttonId) {
        Intrinsics.checkNotNullParameter(category, ContactUsHybridActivity.CONTACT_US_URL_CATEGORY_PARAM);
        final p0 p0Var = new p0();
        c7 c7Var = (c7) this.resortProvider.h();
        m0<List<ResortItem>> m0VarA = c7Var != null ? c7Var.a() : null;
        if (m0VarA != null) {
            p0Var.addSource(m0VarA, new c(new Function1() { // from class: com.disney.wdpro.park.helpers.f
                public final Object invoke(Object obj) {
                    return h.h(p0Var, this, category, buttonId, (List) obj);
                }
            }));
            return p0Var;
        }
        p0Var.setValue(c(null, r(), category, buttonId));
        return p0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String i(boolean checkOnProperty, boolean userOnProperty) throws NoWhenBranchMatchedException {
        j jVarK = k();
        if (checkOnProperty && !userOnProperty && jVarK == j.UNKNOWN) {
            return "offPropertyImage";
        }
        int i = b.$EnumSwitchMapping$0[jVarK.ordinal()];
        if (i == 1) {
            return "confirmedImage";
        }
        if (i == 2) {
            return "deniedImage";
        }
        if (i == 3) {
            return "haventDecidedImage";
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final j k() {
        q();
        return j.valueOf(x.l(this.context, HEALTH_CHECK_USER_STATE, "UNKNOWN"));
    }

    public final void m() {
        o(this, j.UNKNOWN, null, 2, null);
        x.u(this.context, HEALTH_CHECK_EXPIRY);
    }

    public final void n(@NotNull j healthState, @Nullable String buttonId) {
        Intrinsics.checkNotNullParameter(healthState, "healthState");
        x.s(this.context, HEALTH_CHECK_USER_STATE, healthState.name());
        if (healthState == j.UNKNOWN || buttonId == null) {
            return;
        }
        this.healthCheckApiClient.c(buttonId, l());
    }

    public final boolean r() {
        Location locationC = this.locationMonitor.c(true);
        if (locationC != null) {
            return t.c(this.mapConfiguration.getDestinationPropertyBounds(), locationC);
        }
        return false;
    }
}
