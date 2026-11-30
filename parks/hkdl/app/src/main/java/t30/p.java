package t30;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u000eJ\u001d\u0010\u0015\u001a\u00020\b2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u000eJ\u001d\u0010\u0019\u001a\u00020\b2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0013¢\u0006\u0004\b\u0019\u0010\u0016J\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010!R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010#R\u0016\u0010\u000f\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0016\u0010\u0011\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010#R\u0016\u0010$\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lt30/p;", "", "Landroid/app/Activity;", "activity", "<init>", "(Landroid/app/Activity;)V", "", "cancellable", "", "e", "(Z)V", "", "title", "p", "(Ljava/lang/String;)V", "message", "n", "positiveBtn", "o", "Lkotlin/Function0;", "callBack", "l", "(Lkotlin/jvm/functions/Function0;)V", "cancelBtn", "m", "j", "q", "()V", "Landroid/app/Activity;", "Landroid/app/AlertDialog$Builder;", "builder", "Landroid/app/AlertDialog$Builder;", "onClickPositive", "Lkotlin/jvm/functions/Function0;", "onClickCancel", "Ljava/lang/String;", "neutralBtn", "Landroid/app/AlertDialog;", "dialog", "Landroid/app/AlertDialog;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class p {
    private Activity activity;
    private AlertDialog.Builder builder;
    private AlertDialog dialog;
    private String message;
    private String neutralBtn;
    private Function0<Unit> onClickCancel;
    private Function0<Unit> onClickPositive;
    private String positiveBtn;
    private String title;

    public p(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.builder = new AlertDialog.Builder(activity);
        this.onClickPositive = new Function0() { // from class: t30.n
            public final Object invoke() {
                return p.k();
            }
        };
        this.onClickCancel = new Function0() { // from class: t30.o
            public final Object invoke() {
                return p.i();
            }
        };
    }

    public static /* synthetic */ void f(p pVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        pVar.e(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(p pVar, DialogInterface dialogInterface, int i) {
        pVar.onClickPositive.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(p pVar, DialogInterface dialogInterface, int i) {
        pVar.onClickCancel.invoke();
        dialogInterface.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k() {
        return Unit.INSTANCE;
    }

    public final void e(boolean cancellable) {
        String str = this.title;
        String str2 = null;
        if (str != null) {
            AlertDialog.Builder builder = this.builder;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title");
                str = null;
            }
            builder.setTitle(str);
        }
        String str3 = this.message;
        if (str3 != null) {
            AlertDialog.Builder builder2 = this.builder;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("message");
                str3 = null;
            }
            builder2.setMessage(str3);
        }
        this.positiveBtn = f0.d(this.activity, "payment_delete_alert_positive_btn");
        this.neutralBtn = f0.d(this.activity, "payment_delete_alert_no_comma_cancel_btn");
        AlertDialog.Builder builder3 = this.builder;
        String str4 = this.positiveBtn;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positiveBtn");
            str4 = null;
        }
        builder3.setPositiveButton(str4, new DialogInterface.OnClickListener() { // from class: t30.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                p.g(this.a, dialogInterface, i);
            }
        });
        this.builder.setCancelable(true);
        if (cancellable) {
            AlertDialog.Builder builder4 = this.builder;
            String str5 = this.neutralBtn;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("neutralBtn");
            } else {
                str2 = str5;
            }
            builder4.setNegativeButton(str2, new DialogInterface.OnClickListener() { // from class: t30.m
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    p.h(this.a, dialogInterface, i);
                }
            });
        }
        AlertDialog alertDialogCreate = this.builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        this.dialog = alertDialogCreate;
    }

    public final void j(Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.onClickCancel = callBack;
    }

    public final void l(Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.onClickPositive = callBack;
    }

    public final void m(String cancelBtn) {
        Intrinsics.checkNotNullParameter(cancelBtn, "cancelBtn");
        this.neutralBtn = cancelBtn;
    }

    public final void n(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
    }

    public final void o(String positiveBtn) {
        Intrinsics.checkNotNullParameter(positiveBtn, "positiveBtn");
        this.positiveBtn = positiveBtn;
    }

    public final void p(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
    }

    public final void q() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            alertDialog = null;
        }
        alertDialog.show();
    }
}
