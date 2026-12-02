package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview;

import Ka.l;
import Tb.c;
import U7.q1;
import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.b2;

/* JADX INFO: compiled from: OnlineCheckInGroupToolbar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u000e¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/customview/OnlineCheckInGroupToolbar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function0;", "Lza/G;", "onNavigationClick", "setNavigationOnClickListener", "(LKa/a;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "setKeyAssignList", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "I", "()V", "Lx7/b2;", "y", "Lx7/b2;", "binding", "z", "LKa/a;", "getOnOnlineCheckInGroupAssignListener", "()LKa/a;", "setOnOnlineCheckInGroupAssignListener", "onOnlineCheckInGroupAssignListener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class OnlineCheckInGroupToolbar extends ConstraintLayout {

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final b2 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private Ka.a<G> onOnlineCheckInGroupAssignListener;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ OnlineCheckInGroupToolbar b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class C0141a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ a b;

            public C0141a(View view, a aVar) {
                this.a = view;
                this.b = aVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public a(View view, OnlineCheckInGroupToolbar onlineCheckInGroupToolbar) {
            this.a = view;
            this.b = onlineCheckInGroupToolbar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0141a(this.a, this)));
            this.b.getOnOnlineCheckInGroupAssignListener().invoke();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInGroupToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(Ka.a aVar, View view) {
        aVar.invoke();
    }

    public final void I() {
        OnlineCheckInAssignLayout layoutOnlineCheckInAssign = this.binding.w;
        C1346t.e(layoutOnlineCheckInAssign, "layoutOnlineCheckInAssign");
        layoutOnlineCheckInAssign.setVisibility(8);
    }

    public final Ka.a<G> getOnOnlineCheckInGroupAssignListener() {
        return this.onOnlineCheckInGroupAssignListener;
    }

    public final void setKeyAssignList(OnlineCheckinGroup onlineCheckInGroup) {
        C1346t.f(onlineCheckInGroup, "onlineCheckInGroup");
        OnlineCheckInAssignLayout layoutOnlineCheckInAssign = this.binding.w;
        C1346t.e(layoutOnlineCheckInAssign, "layoutOnlineCheckInAssign");
        layoutOnlineCheckInAssign.setVisibility(0);
        this.binding.w.setOnlineCheckInGroup(onlineCheckInGroup);
        OnlineCheckInAssignLayout layoutOnlineCheckInAssign2 = this.binding.w;
        C1346t.e(layoutOnlineCheckInAssign2, "layoutOnlineCheckInAssign");
        layoutOnlineCheckInAssign2.setOnClickListener(new a(layoutOnlineCheckInAssign2, this));
    }

    public final void setNavigationOnClickListener(final Ka.a<G> onNavigationClick) {
        C1346t.f(onNavigationClick, "onNavigationClick");
        this.binding.x.setNavigationOnClickListener(new View.OnClickListener() { // from class: H9.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnlineCheckInGroupToolbar.K(onNavigationClick, view);
            }
        });
    }

    public final void setOnOnlineCheckInGroupAssignListener(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onOnlineCheckInGroupAssignListener = aVar;
    }

    public /* synthetic */ OnlineCheckInGroupToolbar(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? R.attr.toolbarStyle : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckInGroupToolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.onOnlineCheckInGroupAssignListener = new Ka.a() { // from class: H9.d
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInGroupToolbar.J();
            }
        };
        this.binding = f.e(LayoutInflater.from(context), jp.tokyodisneyresort.portalapp.R.layout.custom_online_check_in_group_toolbar, this, true);
    }
}
