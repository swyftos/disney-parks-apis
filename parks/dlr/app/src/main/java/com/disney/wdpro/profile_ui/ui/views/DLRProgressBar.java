package com.disney.wdpro.profile_ui.ui.views;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0012\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/views/DLRProgressBar;", "Landroid/app/ProgressDialog;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "loaderMessage", "", "setLoaderMessage", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "configureLoader", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDLRProgressBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DLRProgressBar.kt\ncom/disney/wdpro/profile_ui/ui/views/DLRProgressBar\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
public final class DLRProgressBar extends ProgressDialog {

    @NotNull
    private static final String LOADER_TAG = "RoomPinGuestLoader";

    @Nullable
    private String loaderMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DLRProgressBar(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void configureLoader(VistaRadialLoader loader) {
        String strResolveGlueTextFromRes = this.loaderMessage;
        if (strResolveGlueTextFromRes == null) {
            strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.profile_loader_spinner_loading, new String[0]);
        }
        loader.i(new g("genie_loader.json", new i(strResolveGlueTextFromRes, strResolveGlueTextFromRes, Integer.valueOf(getContext().getColor(R.color.black))), h.MEDIUM, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a(LOADER_TAG, DLRProgressBar.class.getSimpleName(), t.c.PROFILE, t.b.FULL, MapsKt.emptyMap()));
        loader.u();
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setContentView(R.layout.dialog_custom_progress_bar);
        VistaRadialLoader vistaRadialLoader = (VistaRadialLoader) findViewById(R.id.dialog_loader);
        if (vistaRadialLoader != null) {
            configureLoader(vistaRadialLoader);
        }
    }

    public final void setLoaderMessage(@Nullable String loaderMessage) {
        this.loaderMessage = loaderMessage;
    }
}
