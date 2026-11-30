package com.disney.wdpro.support.permissions;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated(message = "not supported after 7.13, this will be resurrected to use runNextAction() only")
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 *2\u00020\u0001:\u0003+,$B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010$\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0017¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)¨\u0006-"}, d2 = {"Lcom/disney/wdpro/support/permissions/m;", "Lcom/disney/wdpro/support/permissions/c0;", "Lcom/disney/wdpro/support/permissions/a0;", "permissionsUtil", "", "useBackgroundPermission", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/support/permissions/a0;ZLcom/disney/wdpro/analytics/k;)V", "Landroid/content/Context;", "context", "i", "(Landroid/content/Context;)Z", "h", "Lcom/disney/wdpro/support/permissions/m$a;", "k", "(Landroid/content/Context;)Lcom/disney/wdpro/support/permissions/m$a;", "Ljm/h;", "target", "action", "l", "(Ljm/h;Lcom/disney/wdpro/support/permissions/m$a;)Z", "launcher", "", "g", "(Ljm/h;)V", "m", "(Ljm/h;)Z", "Landroidx/fragment/app/Fragment;", "fragment", "", "settingsRequestCode", "permissionRequestCode", "Lcom/disney/wdpro/support/permissions/s;", "permissionsListener", "b", "(Landroidx/fragment/app/Fragment;IILcom/disney/wdpro/support/permissions/s;)V", "j", "Lcom/disney/wdpro/support/permissions/a0;", "Z", "Lcom/disney/wdpro/analytics/k;", "Companion", "c", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationSettingsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationSettingsHelper.kt\ncom/disney/wdpro/support/permissions/LocationSettingsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n1#2:185\n*E\n"})
public final class m implements c0 {

    @NotNull
    public static final String ANALYTICS_PROMPT_MODAL_1 = "tools/onboardtutorial/locationcustomprompt/modal";

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final a0 permissionsUtil;
    private final boolean useBackgroundPermission;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/permissions/m$a;", "", "<init>", "(Ljava/lang/String;I)V", "Enable", "Foreground", "Background", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum a {
        Enable,
        Foreground,
        Background;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    @Deprecated(message = "redundant after other deprecations")
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0083\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/permissions/m$c;", "Lcom/disney/wdpro/support/permissions/c;", "", "obj", "", "requestCode", "Lcom/disney/wdpro/support/permissions/s;", "permissionsListener", "<init>", "(Lcom/disney/wdpro/support/permissions/m;Ljava/lang/Object;ILcom/disney/wdpro/support/permissions/s;)V", "target", "Ljm/f;", "permissions", "", "a", "(Ljava/lang/Object;ILjm/f;)V", "onSuccess", "()V", "Ljava/lang/Object;", "I", "Lcom/disney/wdpro/support/permissions/s;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class c implements com.disney.wdpro.support.permissions.c {

        @NotNull
        private final Object obj;

        @Nullable
        private final s permissionsListener;
        private final int requestCode;
        final /* synthetic */ m this$0;

        public c(@NotNull m mVar, Object obj, @Nullable int i, s sVar) {
            Intrinsics.checkNotNullParameter(obj, "obj");
            this.this$0 = mVar;
            this.obj = obj;
            this.requestCode = i;
            this.permissionsListener = sVar;
        }

        private final void a(Object target, int requestCode, jm.f permissions) {
            this.this$0.analyticsHelper.d(m.ANALYTICS_PROMPT_MODAL_1, c.class.getSimpleName(), MapsKt.emptyMap());
            if (target instanceof Activity) {
                this.this$0.permissionsUtil.d((Activity) target, requestCode, this.permissionsListener, permissions);
            } else if (target instanceof Fragment) {
                this.this$0.permissionsUtil.e((Fragment) target, requestCode, this.permissionsListener, permissions);
            } else {
                Objects.toString(target);
            }
        }

        @Override // com.disney.wdpro.support.permissions.c
        public void onSuccess() {
            Context context;
            Object obj = this.obj;
            if (obj instanceof Activity) {
                context = (Context) obj;
            } else {
                context = obj instanceof Fragment ? ((Fragment) obj).getContext() : null;
            }
            if (context != null) {
                m mVar = this.this$0;
                Object obj2 = this.obj;
                s sVar = this.permissionsListener;
                if (sVar != null && (sVar instanceof Fragment)) {
                    obj2 = sVar;
                }
                if (!mVar.i(context)) {
                    Reflection.getOrCreateKotlinClass(obj2.getClass()).getSimpleName();
                    a(obj2, this.requestCode, jm.f.LOCATION);
                } else {
                    if (mVar.h(context)) {
                        return;
                    }
                    Reflection.getOrCreateKotlinClass(this.obj.getClass()).getSimpleName();
                    a(obj2, this.requestCode, jm.f.BACKGROUND_LOCATION);
                }
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Enable.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.Foreground.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.Background.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public m(@NotNull a0 a0Var, boolean z, @NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(a0Var, "permissionsUtil");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.permissionsUtil = a0Var;
        this.useBackgroundPermission = z;
        this.analyticsHelper = kVar;
    }

    private final void g(jm.h launcher) {
        if (launcher instanceof l) {
            a0.c(this.permissionsUtil, (l) launcher, null, 2, null);
            return;
        }
        throw new UnsupportedOperationException("LocationServiceLauncher not implemented by launcher:" + launcher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h(Context context) {
        return this.useBackgroundPermission ? this.permissionsUtil.l(context, jm.f.BACKGROUND_LOCATION) : i(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i(Context context) {
        return this.permissionsUtil.l(context, jm.f.LOCATION);
    }

    private final a k(Context context) {
        if (!this.permissionsUtil.k(context)) {
            return a.Enable;
        }
        if (!i(context)) {
            return a.Foreground;
        }
        if (h(context) || !this.useBackgroundPermission) {
            return null;
        }
        return a.Background;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean l(jm.h target, a action) throws NoWhenBranchMatchedException {
        int i = d.$EnumSwitchMapping$0[action.ordinal()];
        if (i == 1) {
            g(target);
        } else if (i == 2) {
            this.permissionsUtil.f(target, jm.f.LOCATION);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.permissionsUtil.f(target, jm.f.BACKGROUND_LOCATION);
        }
        return true;
    }

    @Override // com.disney.wdpro.support.permissions.c0
    @Deprecated(message = "not supported after 7.13. Please use runNextAction()")
    public void b(@NotNull Fragment fragment, int settingsRequestCode, int permissionRequestCode, @Nullable s permissionsListener) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Context context = fragment.getContext();
        if (context != null) {
            this.permissionsUtil.a(context, settingsRequestCode, new c(this, fragment, permissionRequestCode, permissionsListener), true);
        }
    }

    public boolean j(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.permissionsUtil.k(context)) {
            return i(context);
        }
        return false;
    }

    public final boolean m(@NotNull jm.h target) {
        Intrinsics.checkNotNullParameter(target, "target");
        a aVarK = k(target.asContext());
        if (aVarK != null) {
            return l(target, aVarK);
        }
        return false;
    }
}
