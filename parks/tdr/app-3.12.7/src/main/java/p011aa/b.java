package p011aa;

import Ka.l;
import L7.U;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import io.realm.W;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderItem;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import jp.tokyodisneyresort.portalapp.utils.C4369e0;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.R0;
import p337za.G;
import p337za.k;

/* JADX INFO: compiled from: PhotoPurchaseHistoryAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR6\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000f0&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Laa/b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Laa/b$a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "o", "(Landroid/view/ViewGroup;I)Laa/b$a;", "holder", "position", "Lza/G;", "m", "(Laa/b$a;I)V", "getItemCount", "()I", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/view/LayoutInflater;", "b", "Landroid/view/LayoutInflater;", "layoutInflater", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderHistory;", "value", "c", "Ljava/util/List;", "l", "()Ljava/util/List;", "q", "(Ljava/util/List;)V", "orderHistories", "Lkotlin/Function1;", "d", "LKa/l;", "k", "()LKa/l;", "p", "(LKa/l;)V", "onClickListener", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends RecyclerView.h<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends PhotoOrderHistory> orderHistories;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private l<? super PhotoOrderHistory, G> onClickListener;

    /* JADX INFO: compiled from: PhotoPurchaseHistoryAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\b\u001a\u0004\b\u0015\u0010\u000fR\u001b\u0010\u0018\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0017\u0010\u000fR\u001b\u0010\u001a\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0019\u0010\u000f¨\u0006\u001b"}, d2 = {"Laa/b$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "a", "Lza/k;", "e", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "historyLayout", "Landroid/widget/TextView;", "b", "j", "()Landroid/widget/TextView;", "purchaseType", "c", "g", "orderDateTimeLabel", "d", "f", "orderDateTime", "i", "orderNumberLabel", "h", "orderNumber", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final k historyLayout;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final k purchaseType;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final k orderDateTimeLabel;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final k orderDateTime;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final k orderNumberLabel;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final k orderNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            C4448t.f(view, "view");
            this.historyLayout = C4382l.f(this, R$id.history_layout);
            this.purchaseType = C4382l.f(this, R$id.purchase_type);
            this.orderDateTimeLabel = C4382l.f(this, R$id.order_datetime_label);
            this.orderDateTime = C4382l.f(this, R$id.order_datetime);
            this.orderNumberLabel = C4382l.f(this, R$id.order_number_label);
            this.orderNumber = C4382l.f(this, R$id.order_number);
        }

        public final ConstraintLayout e() {
            return (ConstraintLayout) this.historyLayout.getValue();
        }

        public final TextView f() {
            return (TextView) this.orderDateTime.getValue();
        }

        public final TextView g() {
            return (TextView) this.orderDateTimeLabel.getValue();
        }

        public final TextView h() {
            return (TextView) this.orderNumber.getValue();
        }

        public final TextView i() {
            return (TextView) this.orderNumberLabel.getValue();
        }

        public final TextView j() {
            return (TextView) this.purchaseType.getValue();
        }
    }

    /* JADX INFO: renamed from: aa.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PhotoPurchaseHistoryAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0176b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14825a;

        static {
            int[] iArr = new int[U.values().length];
            try {
                iArr[U.CD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U.DL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14825a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f14827b;

        public c(a aVar) {
            this.f14827b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b.this.k().invoke(b.this.l().get(this.f14827b.getAdapterPosition()));
        }
    }

    public b(Context context) {
        C4448t.f(context, "context");
        this.context = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C4448t.e(layoutInflaterFrom, "from(...)");
        this.layoutInflater = layoutInflaterFrom;
        this.orderHistories = C4423q.k();
        this.onClickListener = new l() { // from class: aa.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return b.n((PhotoOrderHistory) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n(PhotoOrderHistory photoOrderHistory) {
        C4448t.f(photoOrderHistory, "<unused var>");
        return G.f62060a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        return this.orderHistories.size();
    }

    public final l<PhotoOrderHistory, G> k() {
        return this.onClickListener;
    }

    public final List<PhotoOrderHistory> l() {
        return this.orderHistories;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, int position) {
        String string;
        W<RealmString> wGn;
        C4448t.f(holder, "holder");
        PhotoOrderHistory photoOrderHistory = this.orderHistories.get(position);
        TextView textViewJ = holder.j();
        PhotoOrderItem photoOrderItemJn = photoOrderHistory.Jn();
        String strA = null;
        U uFn = photoOrderItemJn != null ? photoOrderItemJn.Fn() : null;
        int i10 = uFn == null ? -1 : C0176b.f14825a[uFn.ordinal()];
        int size = 0;
        if (i10 == 1) {
            Context context = this.context;
            int i11 = R$string.label_purchase_type_cd;
            PhotoOrderItem photoOrderItemJn2 = photoOrderHistory.Jn();
            string = context.getString(i11, Integer.valueOf(photoOrderItemJn2 != null ? photoOrderItemJn2.In() : 0));
        } else if (i10 != 2) {
            string = "";
        } else {
            Context context2 = this.context;
            int i12 = R$string.label_purchase_type_dl;
            PhotoOrderItem photoOrderItemJn3 = photoOrderHistory.Jn();
            if (photoOrderItemJn3 != null && (wGn = photoOrderItemJn3.Gn()) != null) {
                size = wGn.size();
            }
            string = context2.getString(i12, Integer.valueOf(size));
        }
        textViewJ.setText(string);
        TextView textViewF = holder.f();
        Date dateLn = photoOrderHistory.Ln();
        if (dateLn != null) {
            String string2 = this.context.getString(R$string.label_purchase_datetime_format);
            C4448t.e(string2, "getString(...)");
            strA = O.a(dateLn, string2);
        }
        textViewF.setText(strA);
        holder.h().setText(photoOrderHistory.Mn());
        if (C4369e0.f46862a.c()) {
            holder.i().setWidth(R0.c(R$dimen.size_78_dp, this.context));
            holder.g().setWidth(R0.c(R$dimen.size_78_dp, this.context));
        } else {
            holder.i().setWidth(R0.c(R$dimen.size_92_dp, this.context));
            holder.g().setWidth(R0.c(R$dimen.size_92_dp, this.context));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        View viewInflate = this.layoutInflater.inflate(R$layout.list_item_photo_purchase_history, parent, false);
        C4448t.e(viewInflate, "inflate(...)");
        a aVar = new a(viewInflate);
        aVar.e().setOnClickListener(new c(aVar));
        return aVar;
    }

    public final void p(l<? super PhotoOrderHistory, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickListener = lVar;
    }

    public final void q(List<? extends PhotoOrderHistory> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.orderHistories, value)) {
            return;
        }
        this.orderHistories = value;
        notifyDataSetChanged();
    }
}
