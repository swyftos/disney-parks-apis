package k70;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.lifecycle.e0;
import com.disney.wdpro.support.permissions.m;
import com.disney.wdpro.support.permissions.n;
import h.i;
import h.j;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import jm.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001-B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000f\u001a\u00020\u000b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\t\u0012\u00070\f¢\u0006\u0002\b\r0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0011\u001a\u00020\u00012\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\t\u0012\u00070\f¢\u0006\u0002\b\r0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\f\u0018\u00010\u0019¢\u0006\u0004\b\u001e\u0010\u001fJU\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0 0\u001c2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\"\b\u0002\u0010\u001b\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0019¢\u0006\u0004\b!\u0010\u001fJC\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001c2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\f\u0018\u00010\u0019¢\u0006\u0004\b#\u0010\u001fJU\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0 0\u001c2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\"\b\u0002\u0010\u001b\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0019¢\u0006\u0004\b$\u0010\u001fJC\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001c2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u0019¢\u0006\u0004\b%\u0010\u001fJM\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0 0\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\"\b\u0002\u0010\u001b\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0019¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+¨\u0006."}, d2 = {"Lk70/g;", "", "Lcom/disney/wdpro/support/permissions/m;", "locationSettingsHelper", "Lcom/disney/wdpro/support/permissions/b;", "bluetoothSettingsHelper", "Lcom/disney/wdpro/support/permissions/n;", "notificationsSettingsHelper", "<init>", "(Lcom/disney/wdpro/support/permissions/m;Lcom/disney/wdpro/support/permissions/b;Lcom/disney/wdpro/support/permissions/n;)V", "", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "isGranted", "v", "(Ljava/util/Map;)Ljava/lang/String;", "u", "(Ljava/util/Map;)Ljava/lang/Object;", "Ljm/h;", "launcher", "Landroidx/lifecycle/e0;", "owner", "Lg/f;", "registry", "Lkotlin/Function1;", "Landroidx/activity/result/ActivityResult;", "listener", "Lg/c;", "Landroidx/activity/result/IntentSenderRequest;", "n", "(Ljm/h;Landroidx/lifecycle/e0;Lg/f;Lkotlin/jvm/functions/Function1;)Lg/c;", "", "l", "Landroid/content/Intent;", "i", "g", "q", "", "s", "(Landroidx/lifecycle/e0;Lg/f;Lkotlin/jvm/functions/Function1;)Lg/c;", "Lcom/disney/wdpro/support/permissions/m;", "Lcom/disney/wdpro/support/permissions/b;", "Lcom/disney/wdpro/support/permissions/n;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g {

    @NotNull
    private static final String BLUETOOTH_PERMISSION_KEY = "bluetoothPermission";

    @NotNull
    private static final String BLUETOOTH_SERVICE_KEY = "bluetoothService";

    @NotNull
    private static final String LOCATION_PERMISSION_KEY = "locationPermission";

    @NotNull
    private static final String LOCATION_SERVICE_KEY = "locationService";

    @NotNull
    private static final String NOTIFICATIONS_PERMISSION_KEY = "notificationsPermission";

    @NotNull
    private static final String PERMISSION_KEY = "permission";

    @NotNull
    private final com.disney.wdpro.support.permissions.b bluetoothSettingsHelper;

    @NotNull
    private final m locationSettingsHelper;

    @NotNull
    private final n notificationsSettingsHelper;
    public static final int $stable = 8;

    @Inject
    public g(@NotNull m mVar, @NotNull com.disney.wdpro.support.permissions.b bVar, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(mVar, "locationSettingsHelper");
        Intrinsics.checkNotNullParameter(bVar, "bluetoothSettingsHelper");
        Intrinsics.checkNotNullParameter(nVar, "notificationsSettingsHelper");
        this.locationSettingsHelper = mVar;
        this.bluetoothSettingsHelper = bVar;
        this.notificationsSettingsHelper = nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(g gVar, Function1 function1, h hVar, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        gVar.v(map);
        Objects.toString(gVar.u(map));
        if (function1 != null) {
            if (((Boolean) function1.invoke(map)).booleanValue()) {
                gVar.bluetoothSettingsHelper.e(hVar);
            }
        } else {
            Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(map.entrySet());
            if (entry == null || !((Boolean) entry.getValue()).booleanValue()) {
                return;
            }
            gVar.bluetoothSettingsHelper.e(hVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ g.c j(g gVar, h hVar, e0 e0Var, g.f fVar, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        return gVar.i(hVar, e0Var, fVar, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(Function1 function1, g gVar, h hVar, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        ActivityResult.c.a(activityResult.b());
        if (function1 != null) {
            if (((Boolean) function1.invoke(activityResult)).booleanValue()) {
                gVar.bluetoothSettingsHelper.e(hVar);
            }
        } else if (activityResult.b() == -1) {
            gVar.bluetoothSettingsHelper.e(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(g gVar, Function1 function1, h hVar, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        gVar.v(map);
        Objects.toString(gVar.u(map));
        if (function1 != null) {
            if (((Boolean) function1.invoke(map)).booleanValue()) {
                gVar.locationSettingsHelper.m(hVar);
            }
        } else {
            Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(map.entrySet());
            if (entry == null || !((Boolean) entry.getValue()).booleanValue()) {
                return;
            }
            gVar.locationSettingsHelper.m(hVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ g.c o(g gVar, h hVar, e0 e0Var, g.f fVar, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        return gVar.n(hVar, e0Var, fVar, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(Function1 function1, g gVar, h hVar, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        ActivityResult.c.a(activityResult.b());
        if (function1 != null) {
            if (((Boolean) function1.invoke(activityResult)).booleanValue()) {
                gVar.locationSettingsHelper.m(hVar);
            }
        } else if (activityResult.b() == -1) {
            gVar.locationSettingsHelper.m(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(Function1 function1, g gVar, h hVar, boolean z) {
        if (function1 != null) {
            if (((Boolean) function1.invoke(Boolean.valueOf(z))).booleanValue()) {
                gVar.notificationsSettingsHelper.c(hVar);
            }
        } else if (z) {
            gVar.notificationsSettingsHelper.c(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(g gVar, Function1 function1, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        gVar.v(map);
        Objects.toString(gVar.u(map));
        if (function1 != null) {
            function1.invoke(map);
        }
    }

    private final Object u(Map<String, Boolean> isGranted) {
        Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(isGranted.entrySet());
        if (entry == null) {
            return "Empty";
        }
        Boolean bool = (Boolean) entry.getValue();
        bool.booleanValue();
        return bool;
    }

    private final String v(Map<String, Boolean> isGranted) {
        String str;
        Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(isGranted.entrySet());
        return (entry == null || (str = (String) entry.getKey()) == null) ? "Empty Permissions" : str;
    }

    @NotNull
    public final g.c<String[]> g(@NotNull final h launcher, @NotNull e0 owner, @NotNull g.f registry, @Nullable final Function1<? super Map<String, Boolean>, Boolean> listener) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(registry, "registry");
        return registry.n(BLUETOOTH_PERMISSION_KEY, owner, new h.g(), new g.a() { // from class: k70.f
            public final void a(Object obj) {
                g.h(this.a, listener, launcher, (Map) obj);
            }
        });
    }

    @NotNull
    public final g.c<Intent> i(@NotNull final h launcher, @NotNull e0 owner, @NotNull g.f registry, @Nullable final Function1<? super ActivityResult, Boolean> listener) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(registry, "registry");
        return registry.n(BLUETOOTH_SERVICE_KEY, owner, new i(), new g.a() { // from class: k70.c
            public final void a(Object obj) {
                g.k(listener, this, launcher, (ActivityResult) obj);
            }
        });
    }

    @NotNull
    public final g.c<String[]> l(@NotNull final h launcher, @NotNull e0 owner, @NotNull g.f registry, @Nullable final Function1<? super Map<String, Boolean>, Boolean> listener) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(registry, "registry");
        return registry.n(LOCATION_PERMISSION_KEY, owner, new h.g(), new g.a() { // from class: k70.d
            public final void a(Object obj) {
                g.m(this.a, listener, launcher, (Map) obj);
            }
        });
    }

    @NotNull
    public final g.c<IntentSenderRequest> n(@NotNull final h launcher, @NotNull e0 owner, @NotNull g.f registry, @Nullable final Function1<? super ActivityResult, Boolean> listener) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(registry, "registry");
        return registry.n(LOCATION_SERVICE_KEY, owner, new j(), new g.a() { // from class: k70.a
            public final void a(Object obj) {
                g.p(listener, this, launcher, (ActivityResult) obj);
            }
        });
    }

    @NotNull
    public final g.c<String> q(@NotNull final h launcher, @NotNull e0 owner, @NotNull g.f registry, @Nullable final Function1<? super Boolean, Boolean> listener) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(registry, "registry");
        return registry.n(NOTIFICATIONS_PERMISSION_KEY, owner, new h.h(), new g.a() { // from class: k70.e
            public final void a(Object obj) {
                g.r(listener, this, launcher, ((Boolean) obj).booleanValue());
            }
        });
    }

    @NotNull
    public final g.c<String[]> s(@NotNull e0 owner, @NotNull g.f registry, @Nullable final Function1<? super Map<String, Boolean>, Unit> listener) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(registry, "registry");
        return registry.n(PERMISSION_KEY, owner, new h.g(), new g.a() { // from class: k70.b
            public final void a(Object obj) {
                g.t(this.a, listener, (Map) obj);
            }
        });
    }
}
