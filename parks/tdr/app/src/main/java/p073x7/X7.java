package p073x7;

import a2.a;
import a2.b;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.main.my.AvatarIconView;

/* JADX INFO: compiled from: ListItemUserNameBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class X7 implements a {
    private final ConstraintLayout a;
    public final AvatarIconView b;
    public final TextView c;
    public final TextView d;

    private X7(ConstraintLayout constraintLayout, AvatarIconView avatarIconView, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = avatarIconView;
        this.c = textView;
        this.d = textView2;
    }

    public static X7 a(View view) {
        int i = R$id.avatar_icon;
        AvatarIconView avatarIconViewA = b.a(view, i);
        if (avatarIconViewA != null) {
            i = R$id.text_settings;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R$id.text_user_name;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new X7((ConstraintLayout) view, avatarIconViewA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
