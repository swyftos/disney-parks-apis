package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: MyRecyclerViewHolders.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0018\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u000fR\u001c\u0010\u001d\u001a\n \u001a*\u0004\u0018\u00010\u00190\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\n¨\u0006#"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/B4;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$p;", "item", "Lza/G;", "e", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/y$p;)V", "Landroid/widget/TextView;", "a", "Lza/k;", "h", "()Landroid/widget/TextView;", "userName", "Ljp/tokyodisneyresort/portalapp/ui/main/my/AvatarIconView;", "b", "f", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/AvatarIconView;", "avatar", "c", "i", "userSettings", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "d", "Landroid/content/Context;", "context", "Ljp/tokyodisneyresort/portalapp/ui/main/my/y$p;", "g", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/y$p;", "j", "userInfoItem", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class B4 extends RecyclerView.F {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p079za.k userName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final p079za.k avatar;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final p079za.k userSettings;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private AbstractC1257y.UserInfoItem userInfoItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B4(View view) {
        super(view);
        C1346t.f(view, "view");
        this.userName = C1287j.f(this, R.id.text_user_name);
        this.avatar = C1287j.f(this, R.id.avatar_icon);
        this.userSettings = C1287j.f(this, R.id.text_settings);
        this.context = view.getContext();
    }

    public final void e(AbstractC1257y.UserInfoItem item) {
        String avatarAnimationUrl;
        C1346t.f(item, "item");
        this.userInfoItem = item;
        f().a(item.getAvatarUrl(), item.getIsLoggedIn());
        if (item.getIsLoggedIn()) {
            h().setText(Ua.s.i0(item.getUserName()) ? this.context.getString(R.string.label_my_tab_guest) : this.context.getString(R.string.label_user_name, item.getUserName()));
            i().setText(this.context.getString(R.string.label_my_tab_user_settings));
        } else {
            h().setText(this.context.getString(R.string.label_my_tab_guest));
            i().setText(this.context.getString(R.string.label_my_tab_login_or_user_settings));
        }
        if (!item.getIsReplayEventAnimation() || (avatarAnimationUrl = item.getAvatarAnimationUrl()) == null) {
            return;
        }
        f().c(avatarAnimationUrl);
    }

    public final AvatarIconView f() {
        return (AvatarIconView) this.avatar.getValue();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final AbstractC1257y.UserInfoItem getUserInfoItem() {
        return this.userInfoItem;
    }

    public final TextView h() {
        return (TextView) this.userName.getValue();
    }

    public final TextView i() {
        return (TextView) this.userSettings.getValue();
    }

    public final void j(AbstractC1257y.UserInfoItem userInfoItem) {
        this.userInfoItem = userInfoItem;
    }
}
