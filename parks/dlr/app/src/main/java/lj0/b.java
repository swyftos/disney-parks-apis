package lj0;

import androidx.compose.ui.graphics.i0;
import i1.q0;
import i1.z7;
import j3.g3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zj0.k;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Llj0/b;", "", "<init>", "()V", "Llj0/a;", "a", "(Ln1/m;I)Llj0/a;", "Lj3/g3;", "b", "(Ln1/m;I)Lj3/g3;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    @NotNull
    public static final b a = new b();

    private b() {
    }

    @NotNull
    public final FallbackMessageColors a(@Nullable m mVar, int i) {
        if (w.P()) {
            w.Y(-598374790, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.fallbackmessage.FallbackMessageDefaults.defaultColors (FallbackMessageDialog.kt:81)");
        }
        z7 z7Var = z7.a;
        int i2 = z7.b;
        long background = k.j(z7Var, mVar, i2).getFallback().getBackground();
        long confirmationText = k.j(z7Var, mVar, i2).getFallback().getConfirmationText();
        long confirmationButton = k.j(z7Var, mVar, i2).getFallback().getConfirmationButton();
        long confirmationButtonText = k.j(z7Var, mVar, i2).getFallback().getConfirmationButtonText();
        i0.a aVar = i0.b;
        FallbackMessageColors fallbackMessageColors = new FallbackMessageColors(background, confirmationText, new q0(confirmationButton, confirmationButtonText, aVar.j(), aVar.j(), (DefaultConstructorMarker) null), null);
        if (w.P()) {
            w.X();
        }
        return fallbackMessageColors;
    }

    @NotNull
    public final g3 b(@Nullable m mVar, int i) {
        if (w.P()) {
            w.Y(-882558245, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.fallbackmessage.FallbackMessageDefaults.defaultTextStyle (FallbackMessageDialog.kt:93)");
        }
        g3 g3VarC = z7.a.e(mVar, z7.b).C();
        if (w.P()) {
            w.X();
        }
        return g3VarC;
    }
}
