package jp.tokyodisneyresort.portalapp.ui.main.map.parkselect;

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
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.google.android.gms.maps.model.C3101f;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;
import jp.tokyodisneyresort.portalapp.ui.main.ModeSwitchView;
import jp.tokyodisneyresort.portalapp.ui.main.map.c;
import jp.tokyodisneyresort.portalapp.ui.main.map.parkselect.AppearAnimationView;
import jp.tokyodisneyresort.portalapp.ui.main.my.AvatarIconView;
import jp.tokyodisneyresort.portalapp.utils.K0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p159m0.Q;
import p159m0.b0;
import p246sa.h;
import p256t7.AbstractC4906b1;
import p311xa.N;
import p337za.G;

/* JADX INFO: compiled from: AppearAnimationView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/parkselect/AppearAnimationView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "onAttachedToWindow", "()V", "", "isLoggedIn", "Ljp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;", "userInfo", "d", "(ZLjp/tokyodisneyresort/portalapp/domain/realm/UserInfoRealmObject;)V", "isInPark", "Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "render", "", "Lcom/google/android/gms/maps/model/f;", "restRooms", "g", "(ZLjp/tokyodisneyresort/portalapp/ui/main/map/c;Ljava/util/List;)V", "Lkotlin/Function0;", "a", "LKa/a;", "getOnCompletionListener", "()LKa/a;", "setOnCompletionListener", "(LKa/a;)V", "onCompletionListener", "Lt7/b1;", "b", "Lt7/b1;", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppearAnimationView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onCompletionListener;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final AbstractC4906b1 binding;

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/map/parkselect/AppearAnimationView$a", "Lm0/b0;", "Landroid/view/View;", "view", "Lza/G;", "c", "(Landroid/view/View;)V", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements b0 {
        @Override // p159m0.b0
        public void a(View view) {
            C4448t.f(view, "view");
        }

        @Override // p159m0.b0
        public void b(View view) {
            C4448t.f(view, "view");
        }

        @Override // p159m0.b0
        public void c(View view) {
            C4448t.f(view, "view");
            view.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: ViewExt.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/map/parkselect/AppearAnimationView$b", "Lm0/b0;", "Landroid/view/View;", "view", "Lza/G;", "c", "(Landroid/view/View;)V", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements b0 {
        @Override // p159m0.b0
        public void a(View view) {
            C4448t.f(view, "view");
        }

        @Override // p159m0.b0
        public void b(View view) {
            C4448t.f(view, "view");
        }

        @Override // p159m0.b0
        public void c(View view) {
            C4448t.f(view, "view");
            view.setVisibility(0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppearAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e(AppearAnimationView appearAnimationView) {
        appearAnimationView.onCompletionListener.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(boolean z10, AppearAnimationView appearAnimationView, c cVar, List list) {
        if (z10) {
            ImageButton myLocation = appearAnimationView.binding.f53170z;
            C4448t.e(myLocation, "myLocation");
            if (myLocation.getVisibility() != 0) {
                Q.e(myLocation).e(1.0f).f(1.0f).b(1.0f).g(400L).h(new p141k9.a()).i(new a());
            }
        }
        ModeSwitchView switchMode = appearAnimationView.binding.f53165A;
        C4448t.e(switchMode, "switchMode");
        if (switchMode.getVisibility() != 0) {
            Q.e(switchMode).e(1.0f).f(1.0f).b(1.0f).g(400L).h(new p141k9.a()).i(new b());
        }
        appearAnimationView.binding.f53169y.h(cVar, list);
    }

    public final void d(boolean isLoggedIn, UserInfoRealmObject userInfo) {
        String strHn;
        String strIn = userInfo != null ? userInfo.In() : null;
        AvatarIconView avatarIconView = this.binding.f53168x.f52956b;
        if (userInfo == null || (strHn = userInfo.Hn()) == null) {
            strHn = "";
        }
        avatarIconView.a(strHn, isLoggedIn);
        this.binding.f53168x.f52958d.setText((!isLoggedIn || strIn == null || s.i0(strIn)) ? getContext().getString(R$string.label_my_tab_guest) : getContext().getString(R$string.label_user_name, strIn));
        this.binding.f53168x.f52957c.setText(isLoggedIn ? getContext().getString(R$string.label_my_tab_user_settings) : getContext().getString(R$string.label_my_tab_login_or_user_settings));
    }

    public final void g(final boolean isInPark, final c render, final List<C3101f> restRooms) {
        C4448t.f(render, "render");
        C4448t.f(restRooms, "restRooms");
        LinearLayout dummyBottomSheet = this.binding.f53167w;
        C4448t.e(dummyBottomSheet, "dummyBottomSheet");
        K0.e(dummyBottomSheet, false, false, 2, null);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: s9.c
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
        LinearLayout linearLayout = this.binding.f53167w;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        layoutParams.height = getContext().getResources().getDimensionPixelSize(R$dimen.map_mode_bottom_sheet_peek_height) + N.n(this);
        linearLayout.setLayoutParams(layoutParams);
        this.binding.f53169y.setOnCompletionListener(new Ka.a() { // from class: s9.a
            @Override // Ka.a
            public final Object invoke() {
                return AppearAnimationView.e(this.f51580a);
            }
        });
        for (h hVar : h.values()) {
            TabLayout tabLayout = this.binding.f53166B;
            tabLayout.e(tabLayout.A().p(hVar.getBackground()));
        }
        LinearLayout dummyBottomSheet = this.binding.f53167w;
        C4448t.e(dummyBottomSheet, "dummyBottomSheet");
        K0.c(dummyBottomSheet, true, false);
    }

    public final void setOnCompletionListener(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onCompletionListener = aVar;
    }

    public /* synthetic */ AppearAnimationView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppearAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onCompletionListener = new Ka.a() { // from class: s9.b
            @Override // Ka.a
            public final Object invoke() {
                return AppearAnimationView.f();
            }
        };
        ViewDataBinding viewDataBindingE = f.e(LayoutInflater.from(context), R$layout.custom_appear_animation_view, this, true);
        C4448t.e(viewDataBindingE, "inflate(...)");
        this.binding = (AbstractC4906b1) viewDataBindingE;
    }
}
