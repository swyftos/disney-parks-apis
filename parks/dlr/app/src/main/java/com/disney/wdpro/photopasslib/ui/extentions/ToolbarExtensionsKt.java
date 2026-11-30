package com.disney.wdpro.photopasslib.ui.extentions;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.d;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.photopasslib.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a1\u0010\n\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u0006\u001a\u00020\u0005*\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\r\u001a'\u0010\n\u001a\u00020\u0005*\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0004\b\n\u0010\u000e\"\u0015\u0010\u0011\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/appcompat/app/d;", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "", "title", "", "setUpToolbar", "(Landroidx/appcompat/app/d;Landroidx/appcompat/widget/Toolbar;Ljava/lang/String;)V", "Lkotlin/Function0;", "navigationOnClickListener", "setUpToolbarWithClose", "(Landroidx/appcompat/app/d;Landroidx/appcompat/widget/Toolbar;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getExportedBasicToolbar", "(Landroidx/appcompat/app/d;)Landroidx/appcompat/widget/Toolbar;", "exportedBasicToolbar", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ToolbarExtensionsKt {
    @NotNull
    public static final Toolbar getExportedBasicToolbar(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Toolbar toolbarFindViewById = dVar.findViewById(R.id.basic_toolbar);
        Intrinsics.checkNotNullExpressionValue(toolbarFindViewById, "findViewById(...)");
        return toolbarFindViewById;
    }

    public static final void setUpToolbar(@NotNull d dVar, @NotNull Toolbar toolbar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(str, "title");
        dVar.setSupportActionBar(toolbar);
        androidx.appcompat.app.a supportActionBar = dVar.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.u(false);
            ((TextView) dVar.findViewById(R.id.toolbar_title)).setText(str);
        }
    }

    public static /* synthetic */ void setUpToolbar$default(d dVar, Toolbar toolbar, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        setUpToolbar(dVar, toolbar, str);
    }

    public static final void setUpToolbarWithClose(@NotNull final d dVar, @NotNull Toolbar toolbar, @NotNull String str, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function0, "navigationOnClickListener");
        toolbar.setNavigationIcon(androidx.core.content.a.getDrawable(toolbar.getContext(), R.drawable.ic_close_modal));
        dVar.setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.photopasslib.ui.extentions.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ToolbarExtensionsKt.setUpToolbarWithClose$lambda$0$0(dVar, function0, view);
            }
        });
        androidx.appcompat.app.a supportActionBar = dVar.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.u(false);
            supportActionBar.s(true);
            supportActionBar.t(true);
            ((TextView) dVar.findViewById(R.id.toolbar_title)).setText(str);
        }
    }

    public static /* synthetic */ void setUpToolbarWithClose$default(d dVar, Toolbar toolbar, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        setUpToolbarWithClose(dVar, toolbar, str, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpToolbarWithClose$lambda$0$0(d dVar, Function0 function0, View view) {
        dVar.getOnBackPressedDispatcher().l();
        function0.invoke();
    }

    public static final void setUpToolbar(@NotNull Fragment fragment, @NotNull String str) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "title");
        d activity = fragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        d dVar = activity;
        setUpToolbar(dVar, getExportedBasicToolbar(dVar), str);
    }

    public static final void setUpToolbarWithClose(@NotNull Fragment fragment, @NotNull String str, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function0, "navigationOnClickListener");
        d activity = fragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        d dVar = activity;
        setUpToolbarWithClose(dVar, getExportedBasicToolbar(dVar), str, function0);
    }
}
