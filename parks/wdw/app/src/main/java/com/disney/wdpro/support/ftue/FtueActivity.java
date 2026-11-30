package com.disney.wdpro.support.ftue;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueActivity;", "Lcom/disney/wdpro/commons/d;", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "", "j1", "(Landroidx/fragment/app/Fragment;)V", "h1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/u1$c;", "viewModelProviderFactory", "Landroidx/lifecycle/u1$c;", "g1", "()Landroidx/lifecycle/u1$c;", "setViewModelProviderFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/support/permissions/m;", "locationSettings", "Lcom/disney/wdpro/support/permissions/m;", "getLocationSettings", "()Lcom/disney/wdpro/support/permissions/m;", "setLocationSettings", "(Lcom/disney/wdpro/support/permissions/m;)V", "Lcom/disney/wdpro/support/ftue/g;", "viewModel", "Lcom/disney/wdpro/support/ftue/g;", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FtueActivity extends com.disney.wdpro.commons.d {

    @NotNull
    public static final String ACTION_START_LOB = "ftue_start_lob";

    @NotNull
    public static final String ACTION_START_STEP_BY_STEP = "ftue_step_by_step";

    @NotNull
    public static final String EXTRA_IGNORE_OPTIONAL_PERMISSIONS = "ignoreOptionals";

    @NotNull
    public static final String EXTRA_LOB_ID = "feature";

    @NotNull
    public static final String EXTRA_PERMISSION_ID = "ftue_permission_id";

    @NotNull
    public static final String EXTRA_SUCCESS_URL = "success";

    @Inject
    @Named("locationSettingsDefault")
    public com.disney.wdpro.support.permissions.m locationSettings;
    private g viewModel;

    @Inject
    public u1.c viewModelProviderFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.support.ftue.FtueActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "lobId", "successUrl", "", FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Landroid/content/Intent;", "ACTION_START_LOB", "Ljava/lang/String;", "ACTION_START_STEP_BY_STEP", "EXTRA_LOB_ID", "EXTRA_SUCCESS_URL", "EXTRA_PERMISSION_ID", "EXTRA_IGNORE_OPTIONAL_PERMISSIONS", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFtueActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FtueActivity.kt\ncom/disney/wdpro/support/ftue/FtueActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                z = true;
            }
            return companion.a(context, str, str2, z);
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull String lobId, @Nullable String successUrl, boolean ignoreOptionals) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(lobId, "lobId");
            Intent intent = new Intent(context, (Class<?>) FtueActivity.class);
            intent.setAction(FtueActivity.ACTION_START_LOB);
            intent.putExtra(FtueActivity.EXTRA_LOB_ID, lobId);
            if (successUrl != null) {
                intent.putExtra(FtueActivity.EXTRA_SUCCESS_URL, successUrl);
            }
            intent.putExtra(FtueActivity.EXTRA_IGNORE_OPTIONAL_PERMISSIONS, ignoreOptionals);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[x.values().length];
            try {
                iArr[x.FULL_SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x.HALF_STACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[x.FULL_MULTIPLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[x.STEP_BY_STEP_SINGLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[x.STEP_BY_STEP_HALF.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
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

    private final void h1() {
        g gVar = this.viewModel;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            gVar = null;
        }
        gVar.r().observe(this, new c(new Function1() { // from class: com.disney.wdpro.support.ftue.f
            public final Object invoke(Object obj) {
                return FtueActivity.i1(this.a, (DocArg) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit i1(FtueActivity ftueActivity, DocArg docArg) throws NoWhenBranchMatchedException {
        Fragment fragmentA;
        int i = b.$EnumSwitchMapping$0[docArg.getType().ordinal()];
        if (i == 1) {
            fragmentA = t80.e.INSTANCE.a(docArg.getLob(), docArg.getSuccessUrl());
        } else if (i == 2) {
            ftueActivity.getWindow().getDecorView().setSystemUiVisibility(4);
            fragmentA = u80.f.INSTANCE.a(docArg.getLob(), docArg.getSuccessUrl());
        } else if (i == 3) {
            fragmentA = com.disney.wdpro.support.ftue.full_stack.multi.d.INSTANCE.a(docArg.getLob(), docArg.getSuccessUrl(), docArg.getIgnoreOptionals());
        } else if (i == 4) {
            fragmentA = w80.d.INSTANCE.a(docArg.getLob(), docArg.getSuccessUrl(), docArg.getPermissionId());
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            ftueActivity.getWindow().getDecorView().setSystemUiVisibility(4);
            fragmentA = v80.e.INSTANCE.a(docArg.getLob(), docArg.getSuccessUrl());
        }
        ftueActivity.j1(fragmentA);
        return Unit.INSTANCE;
    }

    private final void j1(Fragment fragment) {
        n0 n0VarR = getSupportFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
        n0VarR.w(h80.g.container, fragment, Reflection.getOrCreateKotlinClass(fragment.getClass()).getSimpleName());
        n0VarR.k();
    }

    @NotNull
    public final u1.c g1() {
        u1.c cVar = this.viewModelProviderFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelProviderFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(h80.i.ftue_activity);
        this.viewModel = (g) new u1(this, g1()).a(g.class);
        String action = getIntent().getAction();
        if (action == null) {
            action = ACTION_START_LOB;
        }
        String str = action;
        String stringExtra = getIntent().getStringExtra(EXTRA_LOB_ID);
        String stringExtra2 = getIntent().getStringExtra(EXTRA_PERMISSION_ID);
        String stringExtra3 = getIntent().getStringExtra(EXTRA_SUCCESS_URL);
        boolean booleanExtra = getIntent().getBooleanExtra(EXTRA_IGNORE_OPTIONAL_PERMISSIONS, true);
        try {
            if (stringExtra == null) {
                throw new IllegalStateException("no LOB, expecting feature parameter");
            }
            g gVar = this.viewModel;
            if (gVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                gVar = null;
            }
            gVar.s(str, stringExtra, stringExtra3, stringExtra2, booleanExtra);
            h1();
            overridePendingTransition(0, 0);
        } catch (Exception unused) {
            finish();
        }
    }
}
