package jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend;

import K8.AbstractC0970a;
import Ka.l;
import L7.EnumC1461v;
import N3.i;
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
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep;
import jp.tokyodisneyresort.portalapp.ui.onlinecheckin.OnlineCheckInRoomNumberView;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5055r7;
import p256t7.B7;
import p256t7.D7;
import p256t7.F7;
import p311xa.K;
import p311xa.a1;
import p311xa.f1;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: RouteStepListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 I2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00050\u0004:\u000540:2JB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0016\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010/R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R(\u0010@\u001a\b\u0012\u0004\u0012\u00020\f0\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R.\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006K"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e;", "Landroidx/recyclerview/widget/q;", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lpa/e;", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$e;", "<init>", "()V", "", "roomNumber", "LL7/v;", "hotelCode", "Lza/G;", "B", "(Ljava/lang/Integer;LL7/v;)V", "", "startPoint", "", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;", "routeDataList", "Lkotlin/Function0;", "commitCallback", "C", "(Ljava/lang/String;Ljava/util/List;LKa/a;)V", "position", "", "t", "(I)Z", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "LK8/a;", "Landroidx/databinding/ViewDataBinding;", "w", "(Landroid/view/ViewGroup;I)LK8/a;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "", "a", "(I)J", "v", "(Landroid/view/ViewGroup;)Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$e;", "viewholder", "u", "(Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$e;I)V", "c", "Ljava/lang/Integer;", "d", "LL7/v;", "e", "Ljava/lang/String;", "s", "()Ljava/lang/String;", "setStartPoint", "(Ljava/lang/String;)V", "f", "LKa/a;", "r", "()LKa/a;", "z", "(LKa/a;)V", "onRouteHeaderClickListener", "Lkotlin/Function1;", "g", "LKa/l;", "getOnRouteStepClickListener", "()LKa/l;", "A", "(LKa/l;)V", "onRouteStepClickListener", "h", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends q<b, RecyclerView.F> implements p207pa.e<C0406e> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Integer roomNumber;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private EnumC1461v hotelCode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String startPoint;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onRouteHeaderClickListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private l<? super HotelRoomGuideRouteStep, G> onRouteStepClickListener;

    /* JADX INFO: compiled from: RouteStepListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$a", "Landroidx/recyclerview/widget/h$f;", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b;", "oldItem", "newItem", "", "e", "(Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b;Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b;)Z", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends h.f<b> {
        a() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(b oldItem, b newItem) {
            C4448t.f(oldItem, "oldItem");
            C4448t.f(newItem, "newItem");
            return true;
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(b oldItem, b newItem) {
            C4448t.f(oldItem, "oldItem");
            C4448t.f(newItem, "newItem");
            if (oldItem.getClass() != newItem.getClass()) {
                return false;
            }
            return C4448t.a(oldItem, newItem);
        }
    }

    /* JADX INFO: compiled from: RouteStepListAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$c;", "LK8/a;", "Lt7/B7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$b;", "roomInfo", "Lza/G;", "h", "(Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$b;)V", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "b", "Landroid/content/Context;", "context", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends AbstractC0970a<B7> {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Context context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ViewGroup parent) {
            super(parent, R$layout.list_item_online_check_in_room_info);
            C4448t.f(parent, "parent");
            this.context = this.itemView.getContext();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(b.RoomInfo roomInfo, B7 bind) {
            C4448t.f(bind, "$this$bind");
            OnlineCheckInRoomNumberView.L(bind.f51959x, roomInfo.getRoomNumber(), roomInfo.getHotelCode(), null, 4, null);
            return G.f62060a;
        }

        public final void h(final b.RoomInfo roomInfo) {
            C4448t.f(roomInfo, "roomInfo");
            e(new l() { // from class: D9.B
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.c.i(roomInfo, (B7) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: RouteStepListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$d;", "LK8/a;", "Lt7/F7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends AbstractC0970a<F7> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ViewGroup parent) {
            super(parent, R$layout.list_item_online_check_in_route_empty);
            C4448t.f(parent, "parent");
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RouteStepListAdapter.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\f\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$e;", "LK8/a;", "Lt7/r7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "", "type", "Lkotlin/Function0;", "Lza/G;", "onRouteHeaderClickListener", "i", "(Ljava/lang/String;LKa/a;)V", "", "isSticky", "m", "(Z)V", "", "k", "()I", "b", "Ljava/lang/Boolean;", "l", "()Ljava/lang/Boolean;", "setSticky", "(Ljava/lang/Boolean;)V", "c", "I", "heightDiffPx", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0406e extends AbstractC0970a<AbstractC5055r7> {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private Boolean isSticky;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int heightDiffPx;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e$e$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45525a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Ka.a f45526b;

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class C0407a implements l<Long, G> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f45527a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ a f45528b;

                public C0407a(View view, a aVar) {
                    this.f45527a = view;
                    this.f45528b = aVar;
                }

                public final void a(Long l10) {
                    this.f45527a.setOnClickListener(this.f45528b);
                }

                @Override // Ka.l
                public /* bridge */ /* synthetic */ G invoke(Long l10) {
                    a(l10);
                    return G.f62060a;
                }
            }

            public a(View view, Ka.a aVar) {
                this.f45525a = view;
                this.f45526b = aVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v10) {
                this.f45525a.setOnClickListener(null);
                Tb.c.y(s1.o(this.f45525a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new C0407a(this.f45525a, this)));
                this.f45526b.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0406e(ViewGroup parent) {
            super(parent, R$layout.list_item_minimum_attend_route_list_sub_header);
            C4448t.f(parent, "parent");
            this.heightDiffPx = (int) (32 * this.itemView.getContext().getResources().getDisplayMetrics().density);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G j(String str, C0406e c0406e, Ka.a aVar, AbstractC5055r7 bind) {
            C4448t.f(bind, "$this$bind");
            if (str == null) {
                ConstraintLayout headerLayout = bind.f54027w;
                C4448t.e(headerLayout, "headerLayout");
                headerLayout.setVisibility(8);
                ConstraintLayout stickyLayout = bind.f54026A;
                C4448t.e(stickyLayout, "stickyLayout");
                stickyLayout.setVisibility(8);
            }
            bind.f54030z.setText(str);
            bind.f54029y.setText(str);
            View itemView = c0406e.itemView;
            C4448t.e(itemView, "itemView");
            itemView.setOnClickListener(new a(itemView, aVar));
            return G.f62060a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G n(C0406e c0406e, boolean z10, AbstractC5055r7 bind) {
            C4448t.f(bind, "$this$bind");
            ConstraintLayout headerLayout = c0406e.f().f54027w;
            C4448t.e(headerLayout, "headerLayout");
            headerLayout.setVisibility(!z10 ? 0 : 8);
            ConstraintLayout stickyLayout = c0406e.f().f54026A;
            C4448t.e(stickyLayout, "stickyLayout");
            stickyLayout.setVisibility(z10 ? 0 : 8);
            return G.f62060a;
        }

        public final void i(final String type, final Ka.a<G> onRouteHeaderClickListener) {
            C4448t.f(onRouteHeaderClickListener, "onRouteHeaderClickListener");
            e(new l() { // from class: D9.D
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.C0406e.j(type, this, onRouteHeaderClickListener, (AbstractC5055r7) obj);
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
            if (C4448t.a(this.isSticky, Boolean.valueOf(isSticky))) {
                return;
            }
            this.isSticky = Boolean.valueOf(isSticky);
            e(new l() { // from class: D9.C
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.C0406e.n(this.f1705a, isSticky, (AbstractC5055r7) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: RouteStepListAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$f;", "LK8/a;", "Lt7/D7;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$c;", "routeStep", "Lkotlin/Function1;", "Ljp/tokyodisneyresort/portalapp/domain/data/HotelRoomGuideRouteStep;", "Lza/G;", "onRouteStepClickListener", "h", "(Ljp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/b$c;LKa/l;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends AbstractC0970a<D7> {

        /* JADX INFO: compiled from: RouteStepListAdapter.kt */
        @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J9\u0010\u000b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/onlinecheckin/attend/e$f$a", "LM3/h;", "Landroid/graphics/drawable/Drawable;", "Lcom/bumptech/glide/load/engine/GlideException;", "e", "", "model", "LN3/i;", "target", "", "isFirstResource", "d", "(Lcom/bumptech/glide/load/engine/GlideException;Ljava/lang/Object;LN3/i;Z)Z", "resource", "Lw3/a;", "dataSource", "a", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Object;LN3/i;Lw3/a;Z)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements M3.h<Drawable> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ImageView f45529a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l<HotelRoomGuideRouteStep, G> f45530b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b.RouteStep f45531c;

            /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LambdaListeners.kt */
            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class ViewOnClickListenerC0408a implements View.OnClickListener {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f45532a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ l f45533b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ b.RouteStep f45534c;

                /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e$f$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: LambdaListeners.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class C0409a implements l<Long, G> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ View f45535a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ ViewOnClickListenerC0408a f45536b;

                    public C0409a(View view, ViewOnClickListenerC0408a viewOnClickListenerC0408a) {
                        this.f45535a = view;
                        this.f45536b = viewOnClickListenerC0408a;
                    }

                    public final void a(Long l10) {
                        this.f45535a.setOnClickListener(this.f45536b);
                    }

                    @Override // Ka.l
                    public /* bridge */ /* synthetic */ G invoke(Long l10) {
                        a(l10);
                        return G.f62060a;
                    }
                }

                public ViewOnClickListenerC0408a(View view, l lVar, b.RouteStep routeStep) {
                    this.f45532a = view;
                    this.f45533b = lVar;
                    this.f45534c = routeStep;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v10) {
                    this.f45532a.setOnClickListener(null);
                    Tb.c.y(s1.o(this.f45532a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new C0409a(this.f45532a, this)));
                    this.f45533b.invoke(this.f45534c.getRouteData());
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(ImageView imageView, l<? super HotelRoomGuideRouteStep, G> lVar, b.RouteStep routeStep) {
                this.f45529a = imageView;
                this.f45530b = lVar;
                this.f45531c = routeStep;
            }

            @Override // M3.h
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean b(Drawable resource, Object model, i<Drawable> target, p291w3.a dataSource, boolean isFirstResource) {
                C4448t.f(resource, "resource");
                C4448t.f(model, "model");
                C4448t.f(dataSource, "dataSource");
                ImageView imageView = this.f45529a;
                C4448t.c(imageView);
                imageView.setOnClickListener(new ViewOnClickListenerC0408a(imageView, this.f45530b, this.f45531c));
                return false;
            }

            @Override // M3.h
            public boolean d(GlideException e10, Object model, i<Drawable> target, boolean isFirstResource) {
                C4448t.f(target, "target");
                return false;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ViewGroup parent) {
            super(parent, R$layout.list_item_online_check_in_route);
            C4448t.f(parent, "parent");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G i(b.RouteStep routeStep, l lVar, D7 bind) {
            C4448t.f(bind, "$this$bind");
            bind.f52030x.setImageResource(a1.r(routeStep.getRouteData().Hn()));
            bind.f52032z.setText(routeStep.getRouteData().Fn());
            ImageView imageView = bind.f52029w;
            imageView.setOnClickListener(null);
            C4448t.c(imageView);
            K.n(imageView, routeStep.getRouteData().Kn(), 4, new com.bumptech.glide.load.resource.bitmap.i(), 0, new a(imageView, lVar, routeStep), 8, null);
            TextView floorLevelText = bind.f52031y;
            C4448t.e(floorLevelText, "floorLevelText");
            f1.k(floorLevelText, R$string.label_online_check_in_floor_number, routeStep.getRouteData().Gn());
            return G.f62060a;
        }

        public final void h(final b.RouteStep routeStep, final l<? super HotelRoomGuideRouteStep, G> onRouteStepClickListener) {
            C4448t.f(routeStep, "routeStep");
            C4448t.f(onRouteStepClickListener, "onRouteStepClickListener");
            e(new l() { // from class: D9.E
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.f.i(routeStep, onRouteStepClickListener, (D7) obj);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Integer.valueOf(((HotelRoomGuideRouteStep) t10).Ln()), Integer.valueOf(((HotelRoomGuideRouteStep) t11).Ln()));
        }
    }

    public e() {
        super(new a());
        this.onRouteHeaderClickListener = new Ka.a() { // from class: D9.y
            @Override // Ka.a
            public final Object invoke() {
                return jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.x();
            }
        };
        this.onRouteStepClickListener = new l() { // from class: D9.z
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
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y(HotelRoomGuideRouteStep hotelRoomGuideRouteStep) {
        C4448t.f(hotelRoomGuideRouteStep, "<unused var>");
        return G.f62060a;
    }

    public final void A(l<? super HotelRoomGuideRouteStep, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onRouteStepClickListener = lVar;
    }

    public final void B(Integer roomNumber, EnumC1461v hotelCode) {
        this.roomNumber = roomNumber;
        this.hotelCode = hotelCode;
    }

    public final void C(String startPoint, List<? extends HotelRoomGuideRouteStep> routeDataList, final Ka.a<G> commitCallback) {
        this.startPoint = startPoint;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b.RoomInfo(this.roomNumber, this.hotelCode));
        if (routeDataList == null || routeDataList.isEmpty()) {
            arrayList.add(b.a.f45506a);
        } else {
            Iterator it = C4423q.T0(routeDataList, new g()).iterator();
            while (it.hasNext()) {
                arrayList.add(new b.RouteStep((HotelRoomGuideRouteStep) it.next()));
            }
        }
        n(C4423q.c1(arrayList), new Runnable() { // from class: D9.A
            @Override // java.lang.Runnable
            public final void run() {
                jp.tokyodisneyresort.portalapp.ui.onlinecheckin.attend.e.D(commitCallback);
            }
        });
    }

    @Override // p207pa.e
    public long a(int position) {
        b bVar = j().get(position);
        if (bVar instanceof b.RoomInfo) {
            return -1L;
        }
        if ((bVar instanceof b.RouteStep) || (bVar instanceof b.a)) {
            return 0L;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int position) {
        b bVar = j().get(position);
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

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C4448t.f(holder, "holder");
        b bVar = j().get(position);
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

    @Override // p207pa.e
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void g(C0406e viewholder, int position) {
        C4448t.f(viewholder, "viewholder");
        viewholder.i(this.startPoint, this.onRouteHeaderClickListener);
    }

    @Override // p207pa.e
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public C0406e f(ViewGroup parent) {
        C4448t.f(parent, "parent");
        return new C0406e(parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public AbstractC0970a<ViewDataBinding> onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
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
        C4448t.f(aVar, "<set-?>");
        this.onRouteHeaderClickListener = aVar;
    }
}
