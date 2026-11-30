package com.disney.wdpro.facilityui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.viewmodels.i1;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FlexibleListActivity;", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "", "getLayoutResourceId", "()I", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/facilityui/viewmodels/i1;", "finderViewModel", "Lcom/disney/wdpro/facilityui/viewmodels/i1;", "Landroid/widget/TextView;", AlertDialogFragment.TITLE_TEXT, "Landroid/widget/TextView;", "backButton", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FlexibleListActivity extends com.disney.wdpro.support.activities.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String VIEW_MODEL_PARAM_KEY = "viewModelParamKey";
    private TextView backButton;
    private i1 finderViewModel;
    private TextView titleText;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.activities.FlexibleListActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/activities/FlexibleListActivity$a;", "", "<init>", "()V", "Lcom/disney/wdpro/facilityui/viewmodels/i1;", "T", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "clazz", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;", "", "VIEW_MODEL_PARAM_KEY", "Ljava/lang/String;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final <T extends i1> Intent a(@NotNull Context context, @NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intent intent = new Intent(context, (Class<?>) FlexibleListActivity.class);
            intent.putExtra(FlexibleListActivity.VIEW_MODEL_PARAM_KEY, clazz);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(FlexibleListActivity flexibleListActivity, View view) {
        flexibleListActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(FlexibleListActivity flexibleListActivity, String str) {
        TextView textView = flexibleListActivity.titleText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(AlertDialogFragment.TITLE_TEXT);
            textView = null;
        }
        textView.setText(str);
        return Unit.INSTANCE;
    }

    public int getLayoutResourceId() {
        return l2.activity_flexible_list;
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

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        View viewFindViewById = findViewById(j2.back_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.backButton = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(j2.titleText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.titleText = (TextView) viewFindViewById2;
        Serializable serializableExtra = getIntent().getSerializableExtra(VIEW_MODEL_PARAM_KEY);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type java.lang.Class<com.disney.wdpro.facilityui.viewmodels.FlexibleListViewModel>");
        Class cls = (Class) serializableExtra;
        this.finderViewModel = (i1) v1.f(this, getViewModelFactory()).a(cls);
        if (savedInstanceState == null) {
            ((com.disney.wdpro.commons.d) this).navigator.v(com.disney.wdpro.facilityui.fragments.o.INSTANCE.a(cls)).m().o(j2.fragment_container).navigate();
        }
        TextView textView = this.backButton;
        i1 i1Var = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backButton");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.activities.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FlexibleListActivity.Z(this.a, view);
            }
        });
        i1 i1Var2 = this.finderViewModel;
        if (i1Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("finderViewModel");
        } else {
            i1Var = i1Var2;
        }
        i1Var.K().observe(this, new b(new Function1() { // from class: com.disney.wdpro.facilityui.activities.f
            public final Object invoke(Object obj) {
                return FlexibleListActivity.a0(this.a, (String) obj);
            }
        }));
    }
}
