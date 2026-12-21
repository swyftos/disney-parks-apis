package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview;

import Ka.l;
import Tb.c;
import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.Z1;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: OnlineCheckInGroupToolbar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u000e¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/customview/OnlineCheckInGroupToolbar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/Function0;", "Lza/G;", "onNavigationClick", "setNavigationOnClickListener", "(LKa/a;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;", "onlineCheckInGroup", "setKeyAssignList", "(Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGroup;)V", "J", "()V", "Lt7/Z1;", "y", "Lt7/Z1;", "binding", "z", "LKa/a;", "getOnOnlineCheckInGroupAssignListener", "()LKa/a;", "setOnOnlineCheckInGroupAssignListener", "onOnlineCheckInGroupAssignListener", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnlineCheckInGroupToolbar extends ConstraintLayout {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final Z1 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onOnlineCheckInGroupAssignListener;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ OnlineCheckInGroupToolbar f45575b;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.customview.OnlineCheckInGroupToolbar$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0410a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45576a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f45577b;

            public C0410a(View view, a aVar) {
                this.f45576a = view;
                this.f45577b = aVar;
            }

            public final void a(Long l10) {
                this.f45576a.setOnClickListener(this.f45577b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public a(View view, OnlineCheckInGroupToolbar onlineCheckInGroupToolbar) {
            this.f45574a = view;
            this.f45575b = onlineCheckInGroupToolbar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45574a.setOnClickListener(null);
            c.y(s1.o(this.f45574a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new C0410a(this.f45574a, this)));
            this.f45575b.getOnOnlineCheckInGroupAssignListener().invoke();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInGroupToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(Ka.a aVar, View view) {
        aVar.invoke();
    }

    public final void J() {
        OnlineCheckInAssignLayout layoutOnlineCheckInAssign = this.binding.f53090w;
        C4448t.e(layoutOnlineCheckInAssign, "layoutOnlineCheckInAssign");
        layoutOnlineCheckInAssign.setVisibility(8);
    }

    public final Ka.a<G> getOnOnlineCheckInGroupAssignListener() {
        return this.onOnlineCheckInGroupAssignListener;
    }

    public final void setKeyAssignList(OnlineCheckinGroup onlineCheckInGroup) {
        C4448t.f(onlineCheckInGroup, "onlineCheckInGroup");
        OnlineCheckInAssignLayout layoutOnlineCheckInAssign = this.binding.f53090w;
        C4448t.e(layoutOnlineCheckInAssign, "layoutOnlineCheckInAssign");
        layoutOnlineCheckInAssign.setVisibility(0);
        this.binding.f53090w.setOnlineCheckInGroup(onlineCheckInGroup);
        OnlineCheckInAssignLayout layoutOnlineCheckInAssign2 = this.binding.f53090w;
        C4448t.e(layoutOnlineCheckInAssign2, "layoutOnlineCheckInAssign");
        layoutOnlineCheckInAssign2.setOnClickListener(new a(layoutOnlineCheckInAssign2, this));
    }

    public final void setNavigationOnClickListener(final Ka.a<G> onNavigationClick) {
        C4448t.f(onNavigationClick, "onNavigationClick");
        this.binding.f53091x.setNavigationOnClickListener(new View.OnClickListener() { // from class: G9.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnlineCheckInGroupToolbar.L(onNavigationClick, view);
            }
        });
    }

    public final void setOnOnlineCheckInGroupAssignListener(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onOnlineCheckInGroupAssignListener = aVar;
    }

    public /* synthetic */ OnlineCheckInGroupToolbar(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? R.attr.toolbarStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineCheckInGroupToolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onOnlineCheckInGroupAssignListener = new Ka.a() { // from class: G9.d
            @Override // Ka.a
            public final Object invoke() {
                return OnlineCheckInGroupToolbar.K();
            }
        };
        this.binding = (Z1) f.e(LayoutInflater.from(context), R$layout.custom_online_check_in_group_toolbar, this, true);
    }
}
