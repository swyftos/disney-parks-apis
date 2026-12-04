package f8;

import L8.Y;
import Y8.E;
import android.content.Context;
import jp.tokyodisneyresort.portalapp.R$string;
import kotlin.Metadata;
import za.G;

/* JADX INFO: compiled from: PhotoPurchaseDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lf8/s;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "Lza/G;", "continueListener", "cancelListener", "f", "(Landroid/content/Context;LKa/a;LKa/a;)V", "completeListener", "j", "(Landroid/content/Context;LKa/a;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class s {
    public static final s a = new s();

    private s() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g(Context context, Y.a aVar) {
        kotlin.jvm.internal.t.f(aVar, "$this$build");
        aVar.f(context.getString(R$string.label_photo_pending_continue_description));
        aVar.d(false);
        String string = context.getString(R$string.label_photo_pending_continue_button);
        kotlin.jvm.internal.t.e(string, "getString(...)");
        aVar.a(string, Y.b.b);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h(Ka.a aVar, String str) {
        kotlin.jvm.internal.t.f(str, "it");
        aVar.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i(Ka.a aVar) {
        aVar.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k(Context context, Y.a aVar) {
        kotlin.jvm.internal.t.f(aVar, "$this$build");
        aVar.f(context.getString(R$string.label_photo_purchase_prompt_pending_description));
        aVar.d(false);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l(Ka.a aVar) {
        aVar.invoke();
        return G.a;
    }

    public final void f(final Context context, final Ka.a<G> continueListener, final Ka.a<G> cancelListener) {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(continueListener, "continueListener");
        kotlin.jvm.internal.t.f(cancelListener, "cancelListener");
        Y yB = Y.t.b(new Ka.l() { // from class: f8.n
            public final Object invoke(Object obj) {
                return s.g(context, (Y.a) obj);
            }
        });
        yB.o(new Ka.l() { // from class: f8.o
            public final Object invoke(Object obj) {
                return s.h(continueListener, (String) obj);
            }
        });
        yB.f0(new Ka.a() { // from class: f8.p
            public final Object invoke() {
                return s.i(cancelListener);
            }
        });
        X8.a.a.b(new E(yB, "OlcBlurDialogFragment"));
    }

    public final void j(final Context context, final Ka.a<G> completeListener) {
        kotlin.jvm.internal.t.f(context, "context");
        kotlin.jvm.internal.t.f(completeListener, "completeListener");
        Y yB = Y.t.b(new Ka.l() { // from class: f8.q
            public final Object invoke(Object obj) {
                return s.k(context, (Y.a) obj);
            }
        });
        yB.f0(new Ka.a() { // from class: f8.r
            public final Object invoke() {
                return s.l(completeListener);
            }
        });
        X8.a.a.b(new E(yB, "OlcBlurDialogFragment"));
    }
}
