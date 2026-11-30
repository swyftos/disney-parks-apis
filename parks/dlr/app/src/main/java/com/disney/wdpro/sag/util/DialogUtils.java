package com.disney.wdpro.sag.util;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J|\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/sag/util/DialogUtils;", "", "<init>", "()V", "showDialog", "", "context", "Landroid/content/Context;", "title", "", "message", "positiveButtonText", "onPositiveButtonClick", "Lkotlin/Function0;", "negativeButtonText", "onNegativeButtonClick", "cancelable", "", "icon", "", "iconAttribute", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDialogUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogUtils.kt\ncom/disney/wdpro/sag/util/DialogUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,56:1\n1#2:57\n*E\n"})
public final class DialogUtils {
    public static final int $stable = 0;

    @NotNull
    public static final DialogUtils INSTANCE = new DialogUtils();

    private DialogUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showDialog$default(DialogUtils dialogUtils, Context context, String str, String str2, String str3, Function0 function0, String str4, Function0 function1, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = "";
        }
        if ((i3 & 4) != 0) {
            str2 = "";
        }
        if ((i3 & 8) != 0) {
            str3 = "";
        }
        if ((i3 & 32) != 0) {
            str4 = null;
        }
        if ((i3 & 64) != 0) {
            function1 = null;
        }
        if ((i3 & 128) != 0) {
            z = false;
        }
        if ((i3 & 256) != 0) {
            i = R.drawable.ic_dialog_alert;
        }
        if ((i3 & 512) != 0) {
            i2 = R.attr.alertDialogIcon;
        }
        dialogUtils.showDialog(context, str, str2, str3, function0, str4, function1, z, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDialog$lambda$0(Function0 function0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDialog$lambda$1$0(Function0 function0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDialog$lambda$2$0(Function2 function2, DialogInterface dialogInterface, int i) {
        function2.invoke(dialogInterface, Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDialog$lambda$2$1$0(Function2 function2, DialogInterface dialogInterface, int i) {
        function2.invoke(dialogInterface, Integer.valueOf(i));
    }

    public final void showDialog(@Nullable Context context, @Nullable String title, @Nullable String message, @NotNull String positiveButtonText, @NotNull final Function0<Unit> onPositiveButtonClick, @Nullable String negativeButtonText, @Nullable final Function0<Unit> onNegativeButtonClick, boolean cancelable, int icon, int iconAttribute) {
        Intrinsics.checkNotNullParameter(positiveButtonText, "positiveButtonText");
        Intrinsics.checkNotNullParameter(onPositiveButtonClick, "onPositiveButtonClick");
        if (context == null) {
            return;
        }
        final Function2 function2 = new Function2() { // from class: com.disney.wdpro.sag.util.a
            public final Object invoke(Object obj, Object obj2) {
                return DialogUtils.showDialog$lambda$0(onPositiveButtonClick, (DialogInterface) obj, ((Integer) obj2).intValue());
            }
        };
        final Function2 function3 = onNegativeButtonClick != null ? new Function2() { // from class: com.disney.wdpro.sag.util.b
            public final Object invoke(Object obj, Object obj2) {
                return DialogUtils.showDialog$lambda$1$0(onNegativeButtonClick, (DialogInterface) obj, ((Integer) obj2).intValue());
            }
        } : null;
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(context, com.disney.wdpro.sag.R.style.MobileCheckoutAlertDialogTheme);
        aVar.setTitle(title);
        aVar.d(icon);
        aVar.f(iconAttribute);
        aVar.b(cancelable);
        aVar.h(message);
        aVar.o(positiveButtonText, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.sag.util.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DialogUtils.showDialog$lambda$2$0(function2, dialogInterface, i);
            }
        });
        if (negativeButtonText != null) {
            aVar.j(negativeButtonText, function3 != null ? new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.sag.util.d
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DialogUtils.showDialog$lambda$2$1$0(function3, dialogInterface, i);
                }
            } : null);
        }
        androidx.appcompat.app.c cVarCreate = aVar.create();
        cVarCreate.requestWindowFeature(1);
        cVarCreate.show();
    }
}
