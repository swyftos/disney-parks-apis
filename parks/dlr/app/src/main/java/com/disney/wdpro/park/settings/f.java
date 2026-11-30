package com.disney.wdpro.park.settings;

import android.content.Context;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.n1;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.OrderingItem;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\u000f2\u001e\u0010\u000e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/park/settings/f;", "", "Ljavax/inject/Provider;", "Ljava/util/concurrent/ScheduledExecutorService;", "scheduledExecutorServiceProvider", "Lcom/disney/wdpro/park/dashboard/h;", "dashboardCache", "Landroid/content/Context;", "context", "<init>", "(Ljavax/inject/Provider;Lcom/disney/wdpro/park/dashboard/h;Landroid/content/Context;)V", "Lkotlin/Function1;", "", "", "action", "", "e", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/wdpro/support/dashboard/OrderingItem;", "oldOrderingItem", "j", "(Lcom/disney/wdpro/support/dashboard/OrderingItem;)V", "selectedAction", "g", "(Ljava/lang/String;)V", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/park/dashboard/h;", "removeAddEntry", "Ljava/lang/String;", "shuffleEntry", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDashboardSecretSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashboardSecretSettings.kt\ncom/disney/wdpro/park/settings/DashboardSecretSettings\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
public final class f {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.park.dashboard.h dashboardCache;

    @NotNull
    private final String removeAddEntry;

    @NotNull
    private final Provider<ScheduledExecutorService> scheduledExecutorServiceProvider;

    @NotNull
    private final String shuffleEntry;

    @Inject
    public f(@NotNull Provider<ScheduledExecutorService> provider, @Named(n1.DASHBOARD_CACHE) @NotNull com.disney.wdpro.park.dashboard.h hVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(provider, "scheduledExecutorServiceProvider");
        Intrinsics.checkNotNullParameter(hVar, "dashboardCache");
        Intrinsics.checkNotNullParameter(context, "context");
        this.scheduledExecutorServiceProvider = provider;
        this.dashboardCache = hVar;
        String string = context.getString(a7.settings_dashboard_reload_remove_add_entry);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.removeAddEntry = string;
        String string2 = context.getString(a7.settings_dashboard_reload_shuffle_entry);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.shuffleEntry = string2;
    }

    private final void e(final Function1<? super List<String>, ? extends List<String>> action) {
        ((ScheduledExecutorService) this.scheduledExecutorServiceProvider.get()).schedule(new Runnable() { // from class: com.disney.wdpro.park.settings.d
            @Override // java.lang.Runnable
            public final void run() {
                f.f(this.a, action);
            }
        }, 10000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(f fVar, Function1 function1) {
        CardItem cardItem = fVar.dashboardCache.get(CardItem.Module.ORDERING.getId());
        OrderingItem orderingItem = cardItem instanceof OrderingItem ? (OrderingItem) cardItem : null;
        if (orderingItem != null) {
            fVar.dashboardCache.upsert(new OrderingItem(orderingItem.getModuleId(), (String) null, (String) null, 0L, orderingItem.getFeature(), (String) null, (List) function1.invoke(orderingItem.getOrder()), 46, (DefaultConstructorMarker) null));
        }
        fVar.j(orderingItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List h(List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        return CollectionsKt.drop(list, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List i(List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        return CollectionsKt.shuffled(list);
    }

    private final void j(final OrderingItem oldOrderingItem) {
        ((ScheduledExecutorService) this.scheduledExecutorServiceProvider.get()).schedule(new Runnable() { // from class: com.disney.wdpro.park.settings.e
            @Override // java.lang.Runnable
            public final void run() {
                f.k(oldOrderingItem, this);
            }
        }, 10000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(OrderingItem orderingItem, f fVar) {
        if (orderingItem != null) {
            fVar.dashboardCache.upsert(orderingItem);
        }
    }

    public final void g(@NotNull String selectedAction) {
        Intrinsics.checkNotNullParameter(selectedAction, "selectedAction");
        if (Intrinsics.areEqual(selectedAction, this.removeAddEntry)) {
            e(new Function1() { // from class: com.disney.wdpro.park.settings.b
                public final Object invoke(Object obj) {
                    return f.h((List) obj);
                }
            });
        } else if (Intrinsics.areEqual(selectedAction, this.shuffleEntry)) {
            e(new Function1() { // from class: com.disney.wdpro.park.settings.c
                public final Object invoke(Object obj) {
                    return f.i((List) obj);
                }
            });
        }
    }
}
