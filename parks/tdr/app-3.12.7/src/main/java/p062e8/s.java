package p062e8;

import K8.Z;
import Ka.a;
import Ka.l;
import X8.ShowDialogEvent;
import android.content.Context;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: PhotoPurchaseDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Le8/s;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "Lza/G;", "continueListener", "cancelListener", "f", "(Landroid/content/Context;LKa/a;LKa/a;)V", "completeListener", "j", "(Landroid/content/Context;LKa/a;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f33103a = new s();

    private s() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g(Context context, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(context.getString(R$string.label_photo_pending_continue_description));
        build.d(false);
        String string = context.getString(R$string.label_photo_pending_continue_button);
        C4448t.e(string, "getString(...)");
        build.a(string, Z.b.PRIMARY);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h(a aVar, String it) {
        C4448t.f(it, "it");
        aVar.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i(a aVar) {
        aVar.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k(Context context, Z.a build) {
        C4448t.f(build, "$this$build");
        build.f(context.getString(R$string.label_photo_purchase_prompt_pending_description));
        build.d(false);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l(a aVar) {
        aVar.invoke();
        return G.f62060a;
    }

    public final void f(final Context context, final a<G> continueListener, final a<G> cancelListener) {
        C4448t.f(context, "context");
        C4448t.f(continueListener, "continueListener");
        C4448t.f(cancelListener, "cancelListener");
        Z zB = Z.INSTANCE.b(new l() { // from class: e8.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.g(context, (Z.a) obj);
            }
        });
        zB.p(new l() { // from class: e8.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.h(continueListener, (String) obj);
            }
        });
        zB.f0(new a() { // from class: e8.p
            @Override // Ka.a
            public final Object invoke() {
                return s.i(cancelListener);
            }
        });
        W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
    }

    public final void j(final Context context, final a<G> completeListener) {
        C4448t.f(context, "context");
        C4448t.f(completeListener, "completeListener");
        Z zB = Z.INSTANCE.b(new l() { // from class: e8.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return s.k(context, (Z.a) obj);
            }
        });
        zB.f0(new a() { // from class: e8.r
            @Override // Ka.a
            public final Object invoke() {
                return s.l(completeListener);
            }
        });
        W8.a.f12775a.b(new ShowDialogEvent(zB, "OlcBlurDialogFragment"));
    }
}
