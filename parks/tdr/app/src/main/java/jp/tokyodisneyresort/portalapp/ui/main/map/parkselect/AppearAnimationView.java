package jp.tokyodisneyresort.portalapp.ui.main.map.parkselect;

import U7.M;
import Ua.s;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.maps.model.f;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.ui.main.map.c;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.AppearAnimationView;
import jp.tokyodisneyresort.portalapp.ui.main.my.AvatarIconView;
import jp.tokyodisneyresort.portalapp.utils.I0;
import n0.Q;
import n0.b0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p058ta.h;
import p079za.G;
import x7.d1;

/* JADX INFO: compiled from: AppearAnimationView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/AppearAnimationView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "onAttachedToWindow", "()V", "", "isLoggedIn", "Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "userInfo", "d", "(ZLjp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;)V", "isInPark", "Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "render", "", "Lcom/google/android/gms/maps/model/f;", "restRooms", "g", "(ZLjp/tokyodisneyresort/portalapp/ui/main/map/c;Ljava/util/List;)V", "Lkotlin/Function0;", "a", "LKa/a;", "getOnCompletionListener", "()LKa/a;", "setOnCompletionListener", "(LKa/a;)V", "onCompletionListener", "Lx7/d1;", "b", "Lx7/d1;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class AppearAnimationView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Ka.a<G> onCompletionListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final d1 binding;

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/map/parkselect/AppearAnimationView$a", "Ln0/b0;", "Landroid/view/View;", "view", "Lza/G;", "c", "(Landroid/view/View;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements b0 {
        public void a(View view) {
            C1346t.f(view, "view");
        }

        public void b(View view) {
            C1346t.f(view, "view");
        }

        public void c(View view) {
            C1346t.f(view, "view");
            view.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/map/parkselect/AppearAnimationView$b", "Ln0/b0;", "Landroid/view/View;", "view", "Lza/G;", "c", "(Landroid/view/View;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements b0 {
        public void a(View view) {
            C1346t.f(view, "view");
        }

        public void b(View view) {
            C1346t.f(view, "view");
        }

        public void c(View view) {
            C1346t.f(view, "view");
            view.setVisibility(0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppearAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e(AppearAnimationView appearAnimationView) {
        appearAnimationView.onCompletionListener.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(boolean z, AppearAnimationView appearAnimationView, c cVar, List list) {
        if (z) {
            ImageButton myLocation = appearAnimationView.binding.z;
            C1346t.e(myLocation, "myLocation");
            if (myLocation.getVisibility() != 0) {
                Q.e(myLocation).e(1.0f).f(1.0f).b(1.0f).g(400L).h(new p033l9.a()).i(new a());
            }
        }
        ConstraintLayout switchMode = appearAnimationView.binding.A;
        C1346t.e(switchMode, "switchMode");
        if (switchMode.getVisibility() != 0) {
            Q.e(switchMode).e(1.0f).f(1.0f).b(1.0f).g(400L).h(new p033l9.a()).i(new b());
        }
        appearAnimationView.binding.y.h(cVar, list);
    }

    public final void d(boolean isLoggedIn, UserInfoRealmObject userInfo) {
        String strBn;
        String strCn = userInfo != null ? userInfo.cn() : null;
        AvatarIconView avatarIconView = this.binding.x.b;
        if (userInfo == null || (strBn = userInfo.bn()) == null) {
            strBn = "";
        }
        avatarIconView.a(strBn, isLoggedIn);
        this.binding.x.d.setText((!isLoggedIn || strCn == null || s.i0(strCn)) ? getContext().getString(R.string.label_my_tab_guest) : getContext().getString(R.string.label_user_name, strCn));
        this.binding.x.c.setText(isLoggedIn ? getContext().getString(R.string.label_my_tab_user_settings) : getContext().getString(R.string.label_my_tab_login_or_user_settings));
    }

    public final void g(final boolean isInPark, final c render, final List<f> restRooms) {
        C1346t.f(render, "render");
        C1346t.f(restRooms, "restRooms");
        LinearLayout dummyBottomSheet = this.binding.w;
        C1346t.e(dummyBottomSheet, "dummyBottomSheet");
        I0.e(dummyBottomSheet, false, false, 2, null);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: t9.c
            @Override // java.lang.Runnable
            public final void run() {
                AppearAnimationView.h(isInPark, this, render, restRooms);
            }
        }, 400L);
    }

    public final Ka.a<G> getOnCompletionListener() {
        return this.onCompletionListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        LinearLayout linearLayout = this.binding.w;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.height = getContext().getResources().getDimensionPixelSize(R.dimen.map_mode_bottom_sheet_peek_height) + M.n(this);
        linearLayout.setLayoutParams(layoutParams);
        this.binding.y.setOnCompletionListener(new Ka.a() { // from class: t9.a
            @Override // Ka.a
            public final Object invoke() {
                return AppearAnimationView.e(this.a);
            }
        });
        for (h hVar : h.values()) {
            TabLayout tabLayout = this.binding.B;
            tabLayout.e(tabLayout.A().p(hVar.getBackground()));
        }
        LinearLayout dummyBottomSheet = this.binding.w;
        C1346t.e(dummyBottomSheet, "dummyBottomSheet");
        I0.c(dummyBottomSheet, true, false);
    }

    public final void setOnCompletionListener(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onCompletionListener = aVar;
    }

    public /* synthetic */ AppearAnimationView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppearAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.onCompletionListener = new Ka.a() { // from class: t9.b
            @Override // Ka.a
            public final Object invoke() {
                return AppearAnimationView.f();
            }
        };
        d1 d1VarE = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_appear_animation_view, this, true);
        C1346t.e(d1VarE, "inflate(...)");
        this.binding = d1VarE;
    }
}
