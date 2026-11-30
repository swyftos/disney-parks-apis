package com.disney.wdpro.family_and_friends_ui.util;

import android.content.Context;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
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

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/VistaRadialLoaderFactory;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", AlertDialogFragment.MESSAGE, "Lcom/disney/wdpro/support/radial_spinner/g;", "createModel", "(Landroid/content/Context;Ljava/lang/String;)Lcom/disney/wdpro/support/radial_spinner/g;", "", "messageRef", "(Landroid/content/Context;I)Lcom/disney/wdpro/support/radial_spinner/g;", "tag", "className", "Lcom/disney/wdpro/support/radial_spinner/a;", "createReportModel", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/radial_spinner/a;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVistaRadialLoaderFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaRadialLoaderFactory.kt\ncom/disney/wdpro/family_and_friends_ui/util/VistaRadialLoaderFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
public final class VistaRadialLoaderFactory {

    @NotNull
    public static final VistaRadialLoaderFactory INSTANCE = new VistaRadialLoaderFactory();

    private VistaRadialLoaderFactory() {
    }

    @NotNull
    public final g createModel(@Nullable Context context, @Nullable String message) {
        i iVar;
        if (message != null) {
            iVar = new i(message, message, context != null ? Integer.valueOf(context.getColor(R.color.black)) : null);
        } else {
            iVar = null;
        }
        return new g("genie_loader.json", iVar, h.MEDIUM, f.STACKED, d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final com.disney.wdpro.support.radial_spinner.a createReportModel(@NotNull String tag, @NotNull String className) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(className, "className");
        return new com.disney.wdpro.support.radial_spinner.a(tag, className, t.c.PROFILE, t.b.FULL, MapsKt.emptyMap());
    }

    @NotNull
    public final g createModel(@Nullable Context context, int messageRef) {
        return createModel(context, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, messageRef, new String[0]));
    }
}
