package com.disney.wdpro.support.permissions;

import android.content.Context;
import android.os.Build;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002\u0013\u0016B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\"\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020#0\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/disney/wdpro/support/permissions/b;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/support/permissions/a0;", "permissionsUtil", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/permissions/a0;Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/support/permissions/b$a;", "action", "", "f", "(Lcom/disney/wdpro/support/permissions/b$a;)V", "Ljm/h;", "target", "Ljm/f;", "permissions", "a", "(Ljm/h;Ljm/f;)V", "Lcom/disney/wdpro/support/permissions/a;", "b", "(Lcom/disney/wdpro/support/permissions/a;)V", "c", "()Lcom/disney/wdpro/support/permissions/b$a;", "", "d", "(Ljm/h;Lcom/disney/wdpro/support/permissions/b$a;)Z", "e", "(Ljm/h;)Z", "Landroid/content/Context;", "Lcom/disney/wdpro/support/permissions/a0;", "Lcom/disney/wdpro/analytics/k;", "", "", "bluetoothPromptAnalytics", "Ljava/util/Map;", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBluetoothSettingsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BluetoothSettingsHelper.kt\ncom/disney/wdpro/support/permissions/BluetoothSettingsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
public final class b {

    @NotNull
    public static final String ANALYTICS_CONNECT_MODAL = "tools/onboardtutorial/bluetoothcustomprompt/devicediscover";

    @NotNull
    public static final String ANALYTICS_ENABLE_MODAL = "tools/onboardtutorial/bluetoothcustomprompt/turnonbluetooth";

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private Map<a, String> bluetoothPromptAnalytics;

    @NotNull
    private final Context context;

    @NotNull
    private final a0 permissionsUtil;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/permissions/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "Connect", "Enable", "Scan", "Advertise", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        Connect,
        Enable,
        Scan,
        Advertise;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.support.permissions.b$b, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/permissions/b$b;", "", "<init>", "()V", "Lcom/disney/wdpro/support/permissions/b$a;", "action", "", "a", "(Lcom/disney/wdpro/support/permissions/b$a;)Z", "", "ANALYTICS_CONNECT_MODAL", "Ljava/lang/String;", "ANALYTICS_ENABLE_MODAL", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: com.disney.wdpro.support.permissions.b$b$a */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.Connect.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.Enable.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.Scan.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.Advertise.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final boolean a(@NotNull a action) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(action, "action");
            int i = a.$EnumSwitchMapping$0[action.ordinal()];
            if (i == 1) {
                return Build.VERSION.SDK_INT > 30;
            }
            if (i == 2) {
                return true;
            }
            if (i == 3) {
                return Build.VERSION.SDK_INT > 30;
            }
            if (i == 4) {
                return Build.VERSION.SDK_INT > 30;
            }
            throw new NoWhenBranchMatchedException();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Connect.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.Enable.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.Scan.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.Advertise.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public b(@NotNull Context context, @NotNull a0 a0Var, @NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(a0Var, "permissionsUtil");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.context = context;
        this.permissionsUtil = a0Var;
        this.analyticsHelper = kVar;
        this.bluetoothPromptAnalytics = MapsKt.mapOf(new Pair[]{TuplesKt.to(a.Connect, ANALYTICS_CONNECT_MODAL), TuplesKt.to(a.Enable, ANALYTICS_ENABLE_MODAL)});
    }

    private final void a(jm.h target, jm.f permissions) {
        this.permissionsUtil.f(target, permissions);
    }

    private final void b(com.disney.wdpro.support.permissions.a target) {
        this.permissionsUtil.g(target);
    }

    private final void f(a action) {
        String str;
        if (action == null || (str = this.bluetoothPromptAnalytics.get(action)) == null) {
            return;
        }
        this.analyticsHelper.d(str, b.class.getSimpleName(), MapsKt.emptyMap());
    }

    @Nullable
    public final a c() {
        Companion companion = INSTANCE;
        a aVar = a.Connect;
        if (companion.a(aVar) && !this.permissionsUtil.l(this.context, jm.f.BLUETOOTH_CONNECT)) {
            return aVar;
        }
        a aVar2 = a.Enable;
        if (companion.a(aVar2) && !this.permissionsUtil.j()) {
            return aVar2;
        }
        a aVar3 = a.Scan;
        if (companion.a(aVar3) && !this.permissionsUtil.l(this.context, jm.f.BLUETOOTH_SCAN)) {
            return aVar3;
        }
        a aVar4 = a.Advertise;
        if (!companion.a(aVar4) || this.permissionsUtil.l(this.context, jm.f.BLUETOOTH_ADVERTISE)) {
            return null;
        }
        return aVar4;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean d(@NotNull jm.h target, @NotNull a action) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(action, "action");
        f(action);
        int i = c.$EnumSwitchMapping$0[action.ordinal()];
        if (i == 1) {
            a(target, jm.f.BLUETOOTH_CONNECT);
        } else if (i == 2) {
            b((com.disney.wdpro.support.permissions.a) target);
        } else if (i == 3) {
            a(target, jm.f.BLUETOOTH_SCAN);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            a(target, jm.f.BLUETOOTH_ADVERTISE);
        }
        return true;
    }

    public final boolean e(@NotNull jm.h target) {
        Intrinsics.checkNotNullParameter(target, "target");
        a aVarC = c();
        if (aVarC != null) {
            return d(target, aVarC);
        }
        return false;
    }
}
