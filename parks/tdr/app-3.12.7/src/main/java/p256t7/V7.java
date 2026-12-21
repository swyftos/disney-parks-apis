package p256t7;

import Z1.a;
import Z1.b;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.ui.main.my.AvatarIconView;

/* JADX INFO: compiled from: ListItemUserNameBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class V7 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConstraintLayout f52955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AvatarIconView f52956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f52957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f52958d;

    private V7(ConstraintLayout constraintLayout, AvatarIconView avatarIconView, TextView textView, TextView textView2) {
        this.f52955a = constraintLayout;
        this.f52956b = avatarIconView;
        this.f52957c = textView;
        this.f52958d = textView2;
    }

    public static V7 a(View view) {
        int i10 = R$id.avatar_icon;
        AvatarIconView avatarIconView = (AvatarIconView) b.a(view, i10);
        if (avatarIconView != null) {
            i10 = R$id.text_settings;
            TextView textView = (TextView) b.a(view, i10);
            if (textView != null) {
                i10 = R$id.text_user_name;
                TextView textView2 = (TextView) b.a(view, i10);
                if (textView2 != null) {
                    return new V7((ConstraintLayout) view, avatarIconView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }
}
