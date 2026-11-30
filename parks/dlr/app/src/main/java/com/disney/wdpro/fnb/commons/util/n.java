package com.disney.wdpro.fnb.commons.util;

import android.content.Context;
import android.content.DialogInterface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0089\u0001\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/fnb/commons/util/n;", StringUtils.EMPTY, "<init>", "()V", "Landroid/content/Context;", "context", StringUtils.EMPTY, "title", fp.a.MESSAGE_KEY, "positiveButtonText", "Lkotlin/Function0;", StringUtils.EMPTY, "onPositiveButtonClick", "negativeButtonText", "onNegativeButtonClick", StringUtils.EMPTY, "cancelable", StringUtils.EMPTY, "icon", "iconAttribute", "e", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ZLjava/lang/Integer;Ljava/lang/Integer;)V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDialogUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogUtils.kt\ncom/disney/wdpro/fnb/commons/util/DialogUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
public final class n {
    public static final int $stable = 0;

    @NotNull
    public static final n INSTANCE = new n();

    private n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(Function0 function0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function0 function0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(dialogInterface, "<unused var>");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Function2 function2, DialogInterface dialogInterface, int i) {
        function2.invoke(dialogInterface, Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(Function2 function2, DialogInterface dialogInterface, int i) {
        function2.invoke(dialogInterface, Integer.valueOf(i));
    }

    public final void e(@Nullable Context context, @Nullable String title, @Nullable String message, @Nullable String positiveButtonText, @NotNull final Function0<Unit> onPositiveButtonClick, @Nullable String negativeButtonText, @Nullable final Function0<Unit> onNegativeButtonClick, boolean cancelable, @Nullable Integer icon, @Nullable Integer iconAttribute) {
        Intrinsics.checkNotNullParameter(onPositiveButtonClick, "onPositiveButtonClick");
        if (context == null) {
            return;
        }
        final Function2 function2 = new Function2() { // from class: com.disney.wdpro.fnb.commons.util.j
            public final Object invoke(Object obj, Object obj2) {
                return n.f(onPositiveButtonClick, (DialogInterface) obj, ((Integer) obj2).intValue());
            }
        };
        final Function2 function3 = onNegativeButtonClick != null ? new Function2() { // from class: com.disney.wdpro.fnb.commons.util.k
            public final Object invoke(Object obj, Object obj2) {
                return n.g(onNegativeButtonClick, (DialogInterface) obj, ((Integer) obj2).intValue());
            }
        } : null;
        androidx.appcompat.app.c.a aVar = new androidx.appcompat.app.c.a(context);
        aVar.setTitle(title);
        if (icon != null) {
            aVar.d(icon.intValue());
        }
        if (iconAttribute != null) {
            aVar.f(iconAttribute.intValue());
        }
        aVar.b(cancelable);
        aVar.h(message);
        if (positiveButtonText != null) {
            aVar.o(positiveButtonText, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.fnb.commons.util.l
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    n.h(function2, dialogInterface, i);
                }
            });
        }
        if (negativeButtonText != null) {
            aVar.j(negativeButtonText, function3 != null ? new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.fnb.commons.util.m
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    n.i(function3, dialogInterface, i);
                }
            } : null);
        }
        aVar.r();
    }
}
