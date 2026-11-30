package c2;

import android.view.View;
import android.view.autofill.AutofillManager;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lc2/l;", "Landroid/view/autofill/AutofillManager$AutofillCallback;", "<init>", "()V", "Landroid/view/View;", "view", "", "virtualId", NotificationCompat.CATEGORY_EVENT, "", "onAutofillEvent", "(Landroid/view/View;II)V", "Lc2/a;", "autofill", "a", "(Lc2/a;)V", "b", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l extends AutofillManager.AutofillCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l f10263a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10264b = 8;

    private l() {
    }

    public final void a(@NotNull a autofill) {
        autofill.getAutofillManager().registerCallback(this);
    }

    public final void b(@NotNull a autofill) {
        autofill.getAutofillManager().unregisterCallback(this);
    }

    @Override // android.view.autofill.AutofillManager.AutofillCallback
    public void onAutofillEvent(@NotNull View view, int virtualId, int event) {
        super.onAutofillEvent(view, virtualId, event);
    }
}
