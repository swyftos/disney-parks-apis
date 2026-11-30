package com.disney.wdpro.qr_core.ui;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ah\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u001d\u0010\u000f\u001a\u0019\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "viewGroup", "", "isCancelable", "isCancelableOutside", "", "title", "message", "Lkotlin/Function2;", "Landroid/app/Dialog;", "Landroid/view/View;", "", "Lkotlin/ExtensionFunctionType;", "cancelAction", "b", "(Landroid/content/Context;Landroid/view/ViewGroup;ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function2;)Landroid/app/Dialog;", "profile-qr-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class g {
    @NotNull
    public static final Dialog b(@NotNull Context context, @Nullable ViewGroup viewGroup, boolean z, boolean z2, @NotNull CharSequence charSequence, @NotNull CharSequence charSequence2, @NotNull final Function2<? super Dialog, ? super View, Unit> function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(charSequence, "title");
        Intrinsics.checkNotNullParameter(charSequence2, "message");
        Intrinsics.checkNotNullParameter(function2, "cancelAction");
        e50.a aVarC = e50.a.c(LayoutInflater.from(context), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(aVarC, "inflate(...)");
        final com.google.android.material.bottomsheet.a aVar = new com.google.android.material.bottomsheet.a(context);
        aVar.setContentView(aVarC.getRoot());
        aVar.setCancelable(z);
        aVar.setCanceledOnTouchOutside(z2);
        aVarC.qrDialogTitle.setText(charSequence);
        aVarC.qrDialogMessage.setText(charSequence2);
        aVarC.qrDialogButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.qr_core.ui.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.d(function2, aVar, view);
            }
        });
        return aVar;
    }

    public static /* synthetic */ Dialog c(Context context, ViewGroup viewGroup, boolean z, boolean z2, CharSequence charSequence, CharSequence charSequence2, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            viewGroup = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        if ((i & 16) != 0) {
            charSequence = "";
        }
        return b(context, viewGroup, z, z2, charSequence, (i & 32) != 0 ? "" : charSequence2, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(Function2 function2, com.google.android.material.bottomsheet.a aVar, View view) {
        Intrinsics.checkNotNull(view);
        function2.invoke(aVar, view);
    }
}
