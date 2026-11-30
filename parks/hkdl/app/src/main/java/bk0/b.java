package bk0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.i0;
import g1.r0;
import g1.u7;
import g3.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import pk0.k;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lbk0/b;", "", "<init>", "()V", "Lbk0/a;", "a", "(Landroidx/compose/runtime/Composer;I)Lbk0/a;", "Lg3/z2;", "b", "(Landroidx/compose/runtime/Composer;I)Lg3/z2;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {
    public static final b a = new b();

    private b() {
    }

    public final FallbackMessageColors a(Composer composer, int i) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-598374790, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.fallbackmessage.FallbackMessageDefaults.defaultColors (FallbackMessageDialog.kt:81)");
        }
        u7 u7Var = u7.a;
        int i2 = u7.b;
        long background = k.j(u7Var, composer, i2).getFallback().getBackground();
        long confirmationText = k.j(u7Var, composer, i2).getFallback().getConfirmationText();
        long confirmationButton = k.j(u7Var, composer, i2).getFallback().getConfirmationButton();
        long confirmationButtonText = k.j(u7Var, composer, i2).getFallback().getConfirmationButtonText();
        i0.a aVar = i0.b;
        FallbackMessageColors fallbackMessageColors = new FallbackMessageColors(background, confirmationText, new r0(confirmationButton, confirmationButtonText, aVar.i(), aVar.i(), (DefaultConstructorMarker) null), null);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return fallbackMessageColors;
    }

    public final z2 b(Composer composer, int i) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-882558245, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.fallbackmessage.FallbackMessageDefaults.defaultTextStyle (FallbackMessageDialog.kt:93)");
        }
        z2 z2VarA = u7.a.e(composer, u7.b).A();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return z2VarA;
    }
}
