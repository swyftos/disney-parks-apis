package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend;

import Ka.l;
import L8.AbstractC0360a;
import O3.i;
import O7.v;
import U7.C1913Y0;
import U7.J;
import U7.d1;
import U7.q1;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.q;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInRoomNumberView;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.D7;
import x7.F7;
import x7.H7;
import x7.t7;

/* JADX INFO: compiled from: RouteStepListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 I2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00050\u0004:\u000540:2JB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0016\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010/R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010@\u001a\b\u0012\u0004\u0012\u00020\f0\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R.\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006K"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e;", "Landroidx/recyclerview/widget/q;", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lqa/e;", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$e;", "<init>", "()V", "", "roomNumber", "LO7/v;", "hotelCode", "Lza/G;", "B", "(Ljava/lang/Integer;LO7/v;)V", "", "startPoint", "", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;", "routeDataList", "Lkotlin/Function0;", "commitCallback", "C", "(Ljava/lang/String;Ljava/util/List;LKa/a;)V", "position", "", "t", "(I)Z", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "LL8/a;", "Landroidx/databinding/ViewDataBinding;", "w", "(Landroid/view/ViewGroup;I)LL8/a;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "", "a", "(I)J", "v", "(Landroid/view/ViewGroup;)Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$e;", "viewholder", "u", "(Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$e;I)V", "c", "Ljava/lang/Integer;", "d", "LO7/v;", "e", "Ljava/lang/String;", "s", "()Ljava/lang/String;", "setStartPoint", "(Ljava/lang/String;)V", "f", "LKa/a;", "r", "()LKa/a;", "z", "(LKa/a;)V", "onRouteHeaderClickListener", "Lkotlin/Function1;", "g", "LKa/l;", "getOnRouteStepClickListener", "()LKa/l;", "A", "(LKa/l;)V", "onRouteStepClickListener", "h", "b", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class e extends q<b, RecyclerView.F> implements p049qa.e<C0137e> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Integer roomNumber;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private v hotelCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String startPoint;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Ka.a<G> onRouteHeaderClickListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private l<? super HotelRoomGuideRouteStep, G> onRouteStepClickListener;

    /* JADX INFO: compiled from: RouteStepListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$a", "Landroidx/recyclerview/widget/h$f;", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b;", "oldItem", "newItem", "", "e", "(Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b;Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b;)Z", "d", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends h.f<b> {
        a() {
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(b oldItem, b newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return true;
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(b oldItem, b newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            if (oldItem.getClass() != newItem.getClass()) {
                return false;
            }
            return C1346t.a(oldItem, newItem);
        }
    }

    /* JADX INFO: compiled from: RouteStepListAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$c;", "LL8/a;", "Lx7/D7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$b;", "roomInfo", "Lza/G;", "h", "(Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$b;)V", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "b", "Landroid/content/Context;", "context", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c extends AbstractC0360a<D7> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Context context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ViewGroup parent) {
            super(parent, R.layout.list_item_online_check_in_room_info);
            C1346t.f(parent, "parent");
            this.context = ((RecyclerView.F) this).itemView.getContext();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(b.RoomInfo roomInfo, D7 bind) {
            C1346t.f(bind, "$this$bind");
            OnlineCheckInRoomNumberView.K(bind.x, roomInfo.getRoomNumber(), roomInfo.getHotelCode(), null, 4, null);
            return G.a;
        }

        public final void h(final b.RoomInfo roomInfo) {
            C1346t.f(roomInfo, "roomInfo");
            e(new l() { // from class: E9.B
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.c.i(roomInfo, (D7) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: RouteStepListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$d;", "LL8/a;", "Lx7/H7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends AbstractC0360a<H7> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ViewGroup parent) {
            super(parent, R.layout.list_item_online_check_in_route_empty);
            C1346t.f(parent, "parent");
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RouteStepListAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\f\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$e;", "LL8/a;", "Lx7/t7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "", "type", "Lkotlin/Function0;", "Lza/G;", "onRouteHeaderClickListener", "i", "(Ljava/lang/String;LKa/a;)V", "", "isSticky", "m", "(Z)V", "", "k", "()I", "b", "Ljava/lang/Boolean;", "l", "()Ljava/lang/Boolean;", "setSticky", "(Ljava/lang/Boolean;)V", "c", "I", "heightDiffPx", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0137e extends AbstractC0360a<t7> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private Boolean isSticky;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final int heightDiffPx;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e$e$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements View.OnClickListener {
            final /* synthetic */ View a;
            final /* synthetic */ Ka.a b;

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class C0138a implements l<Long, G> {
                final /* synthetic */ View a;
                final /* synthetic */ a b;

                public C0138a(View view, a aVar) {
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

            public a(View view, Ka.a aVar) {
                this.a = view;
                this.b = aVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                this.a.setOnClickListener(null);
                Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0138a(this.a, this)));
                this.b.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0137e(ViewGroup parent) {
            super(parent, R.layout.list_item_minimum_attend_route_list_sub_header);
            C1346t.f(parent, "parent");
            this.heightDiffPx = (int) (32 * ((RecyclerView.F) this).itemView.getContext().getResources().getDisplayMetrics().density);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G j(String str, C0137e c0137e, Ka.a aVar, t7 bind) {
            C1346t.f(bind, "$this$bind");
            if (str == null) {
                ConstraintLayout headerLayout = bind.w;
                C1346t.e(headerLayout, "headerLayout");
                headerLayout.setVisibility(8);
                ConstraintLayout stickyLayout = bind.A;
                C1346t.e(stickyLayout, "stickyLayout");
                stickyLayout.setVisibility(8);
            }
            bind.z.setText(str);
            bind.y.setText(str);
            View itemView = ((RecyclerView.F) c0137e).itemView;
            C1346t.e(itemView, "itemView");
            itemView.setOnClickListener(new a(itemView, aVar));
            return G.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G n(C0137e c0137e, boolean z, t7 bind) {
            C1346t.f(bind, "$this$bind");
            ConstraintLayout headerLayout = c0137e.f().w;
            C1346t.e(headerLayout, "headerLayout");
            headerLayout.setVisibility(!z ? 0 : 8);
            ConstraintLayout stickyLayout = c0137e.f().A;
            C1346t.e(stickyLayout, "stickyLayout");
            stickyLayout.setVisibility(z ? 0 : 8);
            return G.a;
        }

        public final void i(final String type, final Ka.a<G> onRouteHeaderClickListener) {
            C1346t.f(onRouteHeaderClickListener, "onRouteHeaderClickListener");
            e(new l() { // from class: E9.D
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.C0137e.j(type, this, onRouteHeaderClickListener, (t7) obj);
                }
            });
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getHeightDiffPx() {
            return this.heightDiffPx;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final Boolean getIsSticky() {
            return this.isSticky;
        }

        public final void m(final boolean isSticky) {
            if (C1346t.a(this.isSticky, Boolean.valueOf(isSticky))) {
                return;
            }
            this.isSticky = Boolean.valueOf(isSticky);
            e(new l() { // from class: E9.C
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.C0137e.n(this.a, isSticky, (t7) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: RouteStepListAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$f;", "LL8/a;", "Lx7/F7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$c;", "routeStep", "Lkotlin/Function1;", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;", "Lza/G;", "onRouteStepClickListener", "h", "(Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$c;LKa/l;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f extends AbstractC0360a<F7> {

        /* JADX INFO: compiled from: RouteStepListAdapter.kt */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$f$a", "LN3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LO3/i;", "target", "", "isFirstResource", "k", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LO3/i;Z)Z", "resource", "Lx3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LO3/i;Lx3/a;Z)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements N3.h<Drawable> {
            final /* synthetic */ ImageView a;
            final /* synthetic */ l<HotelRoomGuideRouteStep, G> b;
            final /* synthetic */ b.RouteStep c;

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
            public static final class ViewOnClickListenerC0139a implements View.OnClickListener {
                final /* synthetic */ View a;
                final /* synthetic */ l b;
                final /* synthetic */ b.RouteStep c;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e$f$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: LambdaListeners.kt */
                @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
                public static final class C0140a implements l<Long, G> {
                    final /* synthetic */ View a;
                    final /* synthetic */ ViewOnClickListenerC0139a b;

                    public C0140a(View view, ViewOnClickListenerC0139a viewOnClickListenerC0139a) {
                        this.a = view;
                        this.b = viewOnClickListenerC0139a;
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

                public ViewOnClickListenerC0139a(View view, l lVar, b.RouteStep routeStep) {
                    this.a = view;
                    this.b = lVar;
                    this.c = routeStep;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    this.a.setOnClickListener(null);
                    Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new C0140a(this.a, this)));
                    this.b.invoke(this.c.getRouteData());
                }
            }

            a(ImageView imageView, l<? super HotelRoomGuideRouteStep, G> lVar, b.RouteStep routeStep) {
                this.a = imageView;
                this.b = lVar;
                this.c = routeStep;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean f(Drawable resource, Object model, i<Drawable> target, x3.a dataSource, boolean isFirstResource) {
                C1346t.f(resource, "resource");
                C1346t.f(model, "model");
                C1346t.f(dataSource, "dataSource");
                ImageView imageView = this.a;
                C1346t.c(imageView);
                imageView.setOnClickListener(new ViewOnClickListenerC0139a(imageView, this.b, this.c));
                return false;
            }

            public boolean k(GlideException e, Object model, i<Drawable> target, boolean isFirstResource) {
                C1346t.f(target, "target");
                return false;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ViewGroup parent) {
            super(parent, R.layout.list_item_online_check_in_route);
            C1346t.f(parent, "parent");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(b.RouteStep routeStep, l lVar, F7 bind) {
            C1346t.f(bind, "$this$bind");
            bind.x.setImageResource(C1913Y0.r(routeStep.getRouteData().bn()));
            bind.z.setText(routeStep.getRouteData().Zm());
            ImageView imageView = bind.w;
            imageView.setOnClickListener(null);
            C1346t.c(imageView);
            J.n(imageView, routeStep.getRouteData().en(), 4, new com.bumptech.glide.load.resource.bitmap.i(), 0, new a(imageView, lVar, routeStep), 8, null);
            TextView floorLevelText = bind.y;
            C1346t.e(floorLevelText, "floorLevelText");
            d1.k(floorLevelText, R.string.label_online_check_in_floor_number, routeStep.getRouteData().an());
            return G.a;
        }

        public final void h(final b.RouteStep routeStep, final l<? super HotelRoomGuideRouteStep, G> onRouteStepClickListener) {
            C1346t.f(routeStep, "routeStep");
            C1346t.f(onRouteStepClickListener, "onRouteStepClickListener");
            e(new l() { // from class: E9.E
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.f.i(routeStep, onRouteStepClickListener, (F7) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Integer.valueOf(((HotelRoomGuideRouteStep) t).fn()), Integer.valueOf(((HotelRoomGuideRouteStep) t2).fn()));
        }
    }

    public e() {
        super(new a());
        this.onRouteHeaderClickListener = new Ka.a() { // from class: E9.y
            @Override // Ka.a
            public final Object invoke() {
                return jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.x();
            }
        };
        this.onRouteStepClickListener = new l() { // from class: E9.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.y((HotelRoomGuideRouteStep) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(Ka.a aVar) {
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y(HotelRoomGuideRouteStep hotelRoomGuideRouteStep) {
        C1346t.f(hotelRoomGuideRouteStep, "<unused var>");
        return G.a;
    }

    public final void A(l<? super HotelRoomGuideRouteStep, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onRouteStepClickListener = lVar;
    }

    public final void B(Integer roomNumber, v hotelCode) {
        this.roomNumber = roomNumber;
        this.hotelCode = hotelCode;
    }

    public final void C(String startPoint, List<? extends HotelRoomGuideRouteStep> routeDataList, final Ka.a<G> commitCallback) {
        this.startPoint = startPoint;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b.RoomInfo(this.roomNumber, this.hotelCode));
        if (routeDataList == null || routeDataList.isEmpty()) {
            arrayList.add(b.a.a);
        } else {
            Iterator it = C1321q.T0(routeDataList, new g()).iterator();
            while (it.hasNext()) {
                arrayList.add(new b.RouteStep((HotelRoomGuideRouteStep) it.next()));
            }
        }
        n(C1321q.c1(arrayList), new Runnable() { // from class: E9.A
            @Override // java.lang.Runnable
            public final void run() {
                jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.D(commitCallback);
            }
        });
    }

    @Override // p049qa.e
    public long a(int position) {
        b bVar = (b) j().get(position);
        if (bVar instanceof b.RoomInfo) {
            return -1L;
        }
        if ((bVar instanceof b.RouteStep) || (bVar instanceof b.a)) {
            return 0L;
        }
        throw new NoWhenBranchMatchedException();
    }

    public int getItemViewType(int position) {
        b bVar = (b) j().get(position);
        if (bVar instanceof b.RoomInfo) {
            return 1;
        }
        if (bVar instanceof b.RouteStep) {
            return 2;
        }
        if (bVar instanceof b.a) {
            return 3;
        }
        throw new NoWhenBranchMatchedException();
    }

    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C1346t.f(holder, "holder");
        b bVar = (b) j().get(position);
        if (bVar instanceof b.RoomInfo) {
            ((c) holder).h((b.RoomInfo) bVar);
        } else if (bVar instanceof b.RouteStep) {
            ((f) holder).h((b.RouteStep) bVar, this.onRouteStepClickListener);
        } else if (!(bVar instanceof b.a)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final Ka.a<G> r() {
        return this.onRouteHeaderClickListener;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getStartPoint() {
        return this.startPoint;
    }

    public final boolean t(int position) {
        if (position < 0 || position >= j().size()) {
            return false;
        }
        return j().get(position) instanceof b.RouteStep;
    }

    @Override // p049qa.e
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void g(C0137e viewholder, int position) {
        C1346t.f(viewholder, "viewholder");
        viewholder.i(this.startPoint, this.onRouteHeaderClickListener);
    }

    @Override // p049qa.e
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public C0137e f(ViewGroup parent) {
        C1346t.f(parent, "parent");
        return new C0137e(parent);
    }

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public AbstractC0360a<ViewDataBinding> onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        if (viewType == 1) {
            return new c(parent);
        }
        if (viewType == 2) {
            return new f(parent);
        }
        if (viewType == 3) {
            return new d(parent);
        }
        throw new IllegalArgumentException("Unknown viewType");
    }

    public final void z(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onRouteHeaderClickListener = aVar;
    }
}
