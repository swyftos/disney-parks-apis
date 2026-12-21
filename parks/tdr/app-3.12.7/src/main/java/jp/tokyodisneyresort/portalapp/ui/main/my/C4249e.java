package jp.tokyodisneyresort.portalapp.ui.main.my;

import K8.AbstractC0970a;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p256t7.V6;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DateSelectBottomSheetDialogAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R.\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010#\u001a\u0004\u0018\u00010\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/e;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Ljp/tokyodisneyresort/portalapp/ui/main/my/e$a;", "<init>", "()V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "n", "(Landroid/view/ViewGroup;I)Ljp/tokyodisneyresort/portalapp/ui/main/my/e$a;", "holder", "position", "Lza/G;", "l", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/e$a;I)V", "Lkotlin/Function1;", "a", "LKa/l;", "k", "()LKa/l;", "p", "(LKa/l;)V", "onClickListener", "", "", "b", "Ljava/util/List;", "getDateStringList", "()Ljava/util/List;", "o", "(Ljava/util/List;)V", "dateStringList", "value", "c", "Ljava/lang/Integer;", "getSelectPosition", "()Ljava/lang/Integer;", "q", "(Ljava/lang/Integer;)V", "selectPosition", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4249e extends RecyclerView.h<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super Integer, p337za.G> onClickListener = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.d
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return C4249e.m(((Integer) obj).intValue());
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<String> dateStringList = C4423q.k();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Integer selectPosition;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.e$a */
    /* JADX INFO: compiled from: DateSelectBottomSheetDialogAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/e$a;", "LK8/a;", "Lt7/V6;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractC0970a<V6> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewGroup parent) {
            super(parent, R$layout.list_item_date_select_bottom_sheet);
            C4448t.f(parent, "parent");
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.e$b */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f45023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C4249e f45024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f45025c;

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.e$b$a */
        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Ka.l<Long, p337za.G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f45026a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f45027b;

            public a(View view, b bVar) {
                this.f45026a = view;
                this.f45027b = bVar;
            }

            public final void a(Long l10) {
                this.f45026a.setOnClickListener(this.f45027b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p337za.G invoke(Long l10) {
                a(l10);
                return p337za.G.f62060a;
            }
        }

        public b(View view, C4249e c4249e, int i10) {
            this.f45023a = view;
            this.f45024b = c4249e;
            this.f45025c = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f45023a.setOnClickListener(null);
            Tb.c.y(p311xa.s1.o(this.f45023a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f45023a, this)));
            this.f45024b.q(Integer.valueOf(this.f45025c));
            this.f45024b.k().invoke(Integer.valueOf(this.f45025c));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G m(int i10) {
        return p337za.G.f62060a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        return this.dateStringList.size();
    }

    public final Ka.l<Integer, p337za.G> k() {
        return this.onClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, int position) {
        C4448t.f(holder, "holder");
        holder.f().f52954x.setText(this.dateStringList.get(position));
        ImageView imageCheck = holder.f().f52953w;
        C4448t.e(imageCheck, "imageCheck");
        Integer num = this.selectPosition;
        imageCheck.setVisibility(num != null && position == num.intValue() ? 0 : 8);
        View itemView = holder.itemView;
        C4448t.e(itemView, "itemView");
        itemView.setOnClickListener(new b(itemView, this, position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        return new a(parent);
    }

    public final void o(List<String> list) {
        C4448t.f(list, "<set-?>");
        this.dateStringList = list;
    }

    public final void p(Ka.l<? super Integer, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickListener = lVar;
    }

    public final void q(Integer num) {
        if (C4448t.a(this.selectPosition, num)) {
            return;
        }
        this.selectPosition = num;
        notifyDataSetChanged();
    }
}
