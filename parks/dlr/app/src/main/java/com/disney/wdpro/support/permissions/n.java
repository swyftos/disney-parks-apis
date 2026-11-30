package com.disney.wdpro.support.permissions;

import android.content.Context;
import android.os.Build;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u0014\u000fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/support/permissions/n;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/support/permissions/a0;", "permissionsUtil", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/permissions/a0;Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/support/permissions/n$a;", "action", "", "d", "(Lcom/disney/wdpro/support/permissions/n$a;)V", "a", "()Lcom/disney/wdpro/support/permissions/n$a;", "Ljm/h;", "target", "", "b", "(Ljm/h;Lcom/disney/wdpro/support/permissions/n$a;)Z", "c", "(Ljm/h;)Z", "Landroid/content/Context;", "Lcom/disney/wdpro/support/permissions/a0;", "Lcom/disney/wdpro/analytics/k;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationsSettingsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationsSettingsHelper.kt\ncom/disney/wdpro/support/permissions/NotificationsSettingsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
public final class n {

    @NotNull
    public static final String ANALYTICS_ALLOW_MODAL = "tools/onboardtutorial/notificationscustomprompt/allownotifications";

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final Context context;

    @NotNull
    private final a0 permissionsUtil;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/support/permissions/n$a;", "", "<init>", "(Ljava/lang/String;I)V", "Enable", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        Enable;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.permissions.n$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/permissions/n$b;", "", "<init>", "()V", "", "a", "()Z", "", "ANALYTICS_ALLOW_MODAL", "Ljava/lang/String;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return Build.VERSION.SDK_INT >= 33;
        }

        private Companion() {
        }
    }

    public n(@NotNull Context context, @NotNull a0 a0Var, @NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(a0Var, "permissionsUtil");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.context = context;
        this.permissionsUtil = a0Var;
        this.analyticsHelper = kVar;
    }

    private final void d(a action) {
        if (action != null) {
            this.analyticsHelper.d(ANALYTICS_ALLOW_MODAL, n.class.getSimpleName(), MapsKt.emptyMap());
        }
    }

    @Nullable
    public final a a() {
        if ((!this.permissionsUtil.l(this.context, jm.f.NOTIFICATIONS)) && INSTANCE.a()) {
            return a.Enable;
        }
        return null;
    }

    public final boolean b(@NotNull jm.h target, @NotNull a action) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(action, "action");
        d(action);
        this.permissionsUtil.f(target, jm.f.NOTIFICATIONS);
        return true;
    }

    public final boolean c(@NotNull jm.h target) {
        Intrinsics.checkNotNullParameter(target, "target");
        a aVarA = a();
        if (aVarA != null) {
            return b(target, aVarA);
        }
        return false;
    }
}
