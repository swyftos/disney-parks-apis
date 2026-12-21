package K8;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$layout;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p256t7.L6;

/* JADX INFO: renamed from: K8.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BottomSheetCategorySelectRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 *2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013+B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0007R6\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R.\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006,"}, d2 = {"LK8/e;", "Landroidx/recyclerview/widget/q;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "LK8/e$a;", "LL8/d;", "serviceType", "<init>", "(LL8/d;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)LK8/e$a;", "holder", "position", "Lza/G;", "r", "(LK8/e$a;I)V", "c", "LL8/d;", "getService", "()LL8/d;", "setService", "service", "", "value", "d", "Ljava/util/List;", "p", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "categoryTypeList", "Lkotlin/Function1;", "e", "LKa/l;", "q", "()LKa/l;", "v", "(LKa/l;)V", "onCategorySelectedListener", "f", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0974e extends androidx.recyclerview.widget.q<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b, a> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f4966g = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private L8.d service;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private List<? extends jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> categoryTypeList;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b, p337za.G> onCategorySelectedListener;

    /* JADX INFO: renamed from: K8.e$a */
    /* JADX INFO: compiled from: BottomSheetCategorySelectRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LK8/e$a;", "LK8/a;", "Lt7/L6;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "LL8/d;", "serviceType", "", "showBottomBorder", "Lza/G;", "h", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LL8/d;Z)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractC0970a<L6> {

        /* JADX INFO: renamed from: K8.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BottomSheetCategorySelectRecyclerAdapter.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0073a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f4970a;

            static {
                int[] iArr = new int[L8.d.values().length];
                try {
                    iArr[L8.d.STANDBY_PASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[L8.d.PREMIER_ACCESS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[L8.d.ENTRY_REQUEST.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[L8.d.PRIORITY_PASS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[L8.d.MOBILE_ORDER.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f4970a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewGroup parent) {
            super(parent, R$layout.list_item_bottom_sheet_category_select_view);
            C4448t.f(parent, "parent");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p337za.G i(boolean z10, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, L8.d dVar, a aVar, L6 bind) {
            C4448t.f(bind, "$this$bind");
            View border = bind.f52394w;
            C4448t.e(border, "border");
            border.setVisibility(z10 ? 0 : 8);
            bind.f52395x.setImageResource(bVar.getCta());
            int i10 = C0073a.f4970a[dVar.ordinal()];
            if (i10 == 1) {
                bind.f52397z.setText(aVar.itemView.getContext().getString(bVar.getStandbyPassCategory()));
            } else if (i10 == 2) {
                bind.f52397z.setText(aVar.itemView.getContext().getString(bVar.getPremierAccessCategory()));
            } else if (i10 == 3) {
                bind.f52397z.setText(aVar.itemView.getContext().getString(bVar.getStandbyPassCategory()));
            } else if (i10 != 4 && i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            return p337za.G.f62060a;
        }

        public final void h(final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, final L8.d serviceType, final boolean showBottomBorder) {
            C4448t.f(type, "type");
            C4448t.f(serviceType, "serviceType");
            e(new Ka.l() { // from class: K8.d
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C0974e.a.i(showBottomBorder, type, serviceType, this, (L6) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: K8.e$b */
    /* JADX INFO: compiled from: BottomSheetCategorySelectRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"K8/e$b", "Landroidx/recyclerview/widget/h$f;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "oldItem", "newItem", "", "d", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Z", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends androidx.recyclerview.widget.h.f<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> {
        b() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b oldItem, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b newItem) {
            C4448t.f(oldItem, "oldItem");
            C4448t.f(newItem, "newItem");
            return oldItem.getPremierAccessCategory() == newItem.getPremierAccessCategory();
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b oldItem, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b newItem) {
            C4448t.f(oldItem, "oldItem");
            C4448t.f(newItem, "newItem");
            return oldItem == newItem;
        }
    }

    /* JADX INFO: renamed from: K8.e$d */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f4972b;

        public d(a aVar) {
            this.f4972b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C0974e.this.q().invoke(C0974e.this.p().get(this.f4972b.getAdapterPosition()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0974e(L8.d serviceType) {
        super(f4966g);
        C4448t.f(serviceType, "serviceType");
        this.service = serviceType;
        this.categoryTypeList = C4423q.k();
        this.onCategorySelectedListener = new Ka.l() { // from class: K8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C0974e.s((jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G s(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b it) {
        C4448t.f(it, "it");
        return p337za.G.f62060a;
    }

    public final List<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> p() {
        return this.categoryTypeList;
    }

    public final Ka.l<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b, p337za.G> q() {
        return this.onCategorySelectedListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, int position) {
        C4448t.f(holder, "holder");
        holder.h(this.categoryTypeList.get(position), this.service, position < getGlobalSize() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        a aVar = new a(parent);
        View itemView = aVar.itemView;
        C4448t.e(itemView, "itemView");
        itemView.setOnClickListener(new d(aVar));
        return aVar;
    }

    public final void u(List<? extends jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.categoryTypeList, value)) {
            return;
        }
        this.categoryTypeList = value;
        m(value);
    }

    public final void v(Ka.l<? super jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onCategorySelectedListener = lVar;
    }
}
