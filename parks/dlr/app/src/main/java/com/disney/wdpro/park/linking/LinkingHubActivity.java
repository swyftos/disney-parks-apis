package com.disney.wdpro.park.linking;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.support.linking.CameraActivity;
import com.disney.wdpro.support.widget.LoadingSpinner;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001a\u0010\bR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/disney/wdpro/park/linking/LinkingHubActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "Landroid/content/Intent;", "targetIntent", "", "a0", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "kotlin.jvm.PlatformType", "getToolbar", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "", "getLayoutResourceId", "()I", "requestCode", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "intent", "onNewIntent", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/park/linking/b0;", "linkingViewModel", "Lcom/disney/wdpro/park/linking/b0;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinkingHubActivity extends com.disney.wdpro.support.activities.f {
    public static final int GUEST_LINKED_RESULT_CODE = 100300;

    @NotNull
    private static final String LINKING_ERROR_BANNER = "LINKING_ERROR_BANNER_TAG";
    public static final int LINK_GUEST_REQUEST_CODE = 100301;

    @NotNull
    private static final String TAB_BUNDLE_KEY = "tabBundleKey";
    private b0 linkingViewModel;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.linking.LinkingHubActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/park/linking/LinkingHubActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "tabType", "vid", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "TAB_BUNDLE_KEY", "Ljava/lang/String;", "LINKING_ERROR_BANNER", "", "GUEST_LINKED_RESULT_CODE", "I", "LINK_GUEST_REQUEST_CODE", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent a(@NotNull Context context, @Nullable String tabType, @Nullable String vid) {
            y70.c cVar;
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) LinkingHubActivity.class);
            if (Intrinsics.areEqual(tabType, "scan")) {
                cVar = y70.c.SCAN_VIEW;
            } else {
                cVar = Intrinsics.areEqual(tabType, "manual_entry") ? y70.c.MANUAL_ENTRY_VIEW : y70.c.CAMERA_VIEW;
            }
            intent.putExtra(LinkingHubActivity.TAB_BUNDLE_KEY, (Serializable) cVar);
            if (vid != null) {
                intent.putExtra("vid", vid);
            }
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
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

    private final void a0(Intent targetIntent) {
        y70.c serializableExtra = targetIntent.getSerializableExtra(TAB_BUNDLE_KEY);
        b0 b0Var = null;
        y70.c cVar = serializableExtra instanceof y70.c ? serializableExtra : null;
        String stringExtra = targetIntent.getStringExtra("vid");
        if (stringExtra != null) {
            b0 b0Var2 = this.linkingViewModel;
            if (b0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
                b0Var2 = null;
            }
            b0Var2.R(MapsKt.mapOf(TuplesKt.to("vid", stringExtra)));
        }
        if (cVar != null) {
            b0 b0Var3 = this.linkingViewModel;
            if (b0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            } else {
                b0Var = b0Var3;
            }
            b0Var.S(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(ConstraintLayout constraintLayout, LoadingSpinner loadingSpinner, Boolean bool) {
        if (bool.booleanValue()) {
            constraintLayout.setVisibility(0);
            loadingSpinner.u();
        } else {
            constraintLayout.setVisibility(8);
            loadingSpinner.t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(LinkingHubActivity linkingHubActivity, String str) {
        com.disney.wdpro.support.dialog.c.e();
        com.disney.wdpro.support.dialog.c.n(new com.disney.wdpro.support.dialog.c.b(str, LINKING_ERROR_BANNER, linkingHubActivity).g(), linkingHubActivity.getSupportFragmentManager(), LINKING_ERROR_BANNER);
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context, @Nullable String str, @Nullable String str2) {
        return INSTANCE.a(context, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit d0(LinkingHubActivity linkingHubActivity, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            linkingHubActivity.setResult(GUEST_LINKED_RESULT_CODE);
        }
        return Unit.INSTANCE;
    }

    public int getLayoutResourceId() {
        return y6.activity_linking_hub;
    }

    public final SnowballHeader getToolbar() {
        return findViewById(w6.toolbar);
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        String stringExtra;
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode != CameraActivity.Companion.b() || resultCode != 0 || data == null || (stringExtra = data.getStringExtra("CODE_RESULT")) == null) {
            return;
        }
        b0 b0Var = this.linkingViewModel;
        if (b0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            b0Var = null;
        }
        b0Var.P(stringExtra);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        final ConstraintLayout constraintLayoutFindViewById = findViewById(w6.linkingSpinner);
        final LoadingSpinner loadingSpinnerFindViewById = constraintLayoutFindViewById.findViewById(w6.spinner);
        this.linkingViewModel = (b0) v1.f(this, getViewModelFactory()).a(b0.class);
        if (savedInstanceState == null) {
            ((com.disney.wdpro.commons.d) this).navigator.v(new x()).m().o(w6.fragment_container).navigate();
        }
        b0 b0Var = this.linkingViewModel;
        b0 b0Var2 = null;
        if (b0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            b0Var = null;
        }
        b0Var.H().observe(this, new s0() { // from class: com.disney.wdpro.park.linking.f
            public final void onChanged(Object obj) {
                LinkingHubActivity.b0(constraintLayoutFindViewById, loadingSpinnerFindViewById, (Boolean) obj);
            }
        });
        b0 b0Var3 = this.linkingViewModel;
        if (b0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
            b0Var3 = null;
        }
        b0Var3.E().observe(this, new b(new Function1() { // from class: com.disney.wdpro.park.linking.g
            public final Object invoke(Object obj) {
                return LinkingHubActivity.c0(this.a, (String) obj);
            }
        }));
        b0 b0Var4 = this.linkingViewModel;
        if (b0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkingViewModel");
        } else {
            b0Var2 = b0Var4;
        }
        b0Var2.J().observe(this, new b(new Function1() { // from class: com.disney.wdpro.park.linking.h
            public final Object invoke(Object obj) {
                return LinkingHubActivity.d0(this.a, (Boolean) obj);
            }
        }));
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        a0(intent);
    }

    protected void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*com.disney.wdpro.commons.d*/.onNewIntent(intent);
        a0(intent);
    }
}
