package p009p0;

import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.ui.e;
import androidx.compose.ui.platform.v2;
import g2.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import r2.b;
import r2.c;
import r2.d;
import r2.f;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/e;", "Lp0/s2;", "state", "Lg2/i;", "focusManager", "b", "(Landroidx/compose/ui/e;Lp0/s2;Lg2/i;)Landroidx/compose/ui/e;", "Lr2/b;", "", "keyCode", "", "c", "(Landroid/view/KeyEvent;I)Z", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class u3 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function1<b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f20974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s2 f20975b;

        a(i iVar, s2 s2Var) {
            this.f20974a = iVar;
            this.f20975b = s2Var;
        }

        public final Boolean a(KeyEvent keyEvent) {
            InputDevice device = keyEvent.getDevice();
            boolean zO = false;
            if (device != null && device.supportsSource(513) && !device.isVirtual() && c.e(d.b(keyEvent), c.INSTANCE.a()) && keyEvent.getSource() != 257) {
                if (u3.c(keyEvent, 19)) {
                    zO = this.f20974a.o(androidx.compose.ui.focus.d.INSTANCE.h());
                } else if (u3.c(keyEvent, 20)) {
                    zO = this.f20974a.o(androidx.compose.ui.focus.d.INSTANCE.a());
                } else if (u3.c(keyEvent, 21)) {
                    zO = this.f20974a.o(androidx.compose.ui.focus.d.INSTANCE.d());
                } else if (u3.c(keyEvent, 22)) {
                    zO = this.f20974a.o(androidx.compose.ui.focus.d.INSTANCE.g());
                } else if (u3.c(keyEvent, 23)) {
                    v2 keyboardController = this.f20975b.getKeyboardController();
                    if (keyboardController != null) {
                        keyboardController.show();
                    }
                    zO = true;
                }
            }
            return Boolean.valueOf(zO);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((b) obj).getNativeKeyEvent());
        }
    }

    @NotNull
    public static final e b(@NotNull e eVar, @NotNull s2 s2Var, @NotNull i iVar) {
        return androidx.compose.ui.input.key.a.b(eVar, new a(iVar, s2Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(KeyEvent keyEvent, int i6) {
        return f.b(d.a(keyEvent)) == i6;
    }
}
