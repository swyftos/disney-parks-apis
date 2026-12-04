package L8;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import x7.N6;

/* JADX INFO: renamed from: L8.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BottomSheetCategorySelectRecyclerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 *2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013+B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0007R6\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R.\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006,"}, d2 = {"LL8/e;", "Landroidx/recyclerview/widget/q;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "LL8/e$a;", "LM8/d;", "serviceType", "<init>", "(LM8/d;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)LL8/e$a;", "holder", "position", "Lza/G;", "r", "(LL8/e$a;I)V", "c", "LM8/d;", "getService", "()LM8/d;", "setService", "service", "", "value", "d", "Ljava/util/List;", "p", "()Ljava/util/List;", "u", "(Ljava/util/List;)V", "categoryTypeList", "Lkotlin/Function1;", "e", "LKa/l;", "q", "()LKa/l;", "v", "(LKa/l;)V", "onCategorySelectedListener", "f", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0364e extends androidx.recyclerview.widget.q<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b, a> {
    private static final b g = new b();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private M8.d service;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List<? extends jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> categoryTypeList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Ka.l<? super jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b, p079za.G> onCategorySelectedListener;

    /* JADX INFO: renamed from: L8.e$a */
    /* JADX INFO: compiled from: BottomSheetCategorySelectRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LL8/e$a;", "LL8/a;", "Lx7/N6;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "LM8/d;", "serviceType", "", "showBottomBorder", "Lza/G;", "h", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LM8/d;Z)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends AbstractC0360a<N6> {

        /* JADX INFO: renamed from: L8.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BottomSheetCategorySelectRecyclerAdapter.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class C0029a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[M8.d.values().length];
                try {
                    iArr[M8.d.STANDBY_PASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[M8.d.PREMIER_ACCESS.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[M8.d.ENTRY_REQUEST.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[M8.d.PRIORITY_PASS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[M8.d.MOBILE_ORDER.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewGroup parent) {
            super(parent, R.layout.list_item_bottom_sheet_category_select_view);
            C1346t.f(parent, "parent");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p079za.G i(boolean z, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, M8.d dVar, a aVar, N6 bind) {
            C1346t.f(bind, "$this$bind");
            View border = bind.w;
            C1346t.e(border, "border");
            border.setVisibility(z ? 0 : 8);
            bind.x.setImageResource(bVar.getCta());
            int i = C0029a.a[dVar.ordinal()];
            if (i == 1) {
                bind.z.setText(((RecyclerView.F) aVar).itemView.getContext().getString(bVar.getStandbyPassCategory()));
            } else if (i == 2) {
                bind.z.setText(((RecyclerView.F) aVar).itemView.getContext().getString(bVar.getPremierAccessCategory()));
            } else if (i == 3) {
                bind.z.setText(((RecyclerView.F) aVar).itemView.getContext().getString(bVar.getStandbyPassCategory()));
            } else if (i != 4 && i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            return p079za.G.a;
        }

        public final void h(final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, final M8.d serviceType, final boolean showBottomBorder) {
            C1346t.f(type, "type");
            C1346t.f(serviceType, "serviceType");
            e(new Ka.l() { // from class: L8.d
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return C0364e.a.i(showBottomBorder, type, serviceType, this, (N6) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: L8.e$b */
    /* JADX INFO: compiled from: BottomSheetCategorySelectRecyclerAdapter.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"L8/e$b", "Landroidx/recyclerview/widget/h$f;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "oldItem", "newItem", "", "d", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Z", "e", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends androidx.recyclerview.widget.h.f<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> {
        b() {
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b oldItem, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return oldItem.getPremierAccessCategory() == newItem.getPremierAccessCategory();
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b oldItem, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b newItem) {
            C1346t.f(oldItem, "oldItem");
            C1346t.f(newItem, "newItem");
            return oldItem == newItem;
        }
    }

    /* JADX INFO: renamed from: L8.e$d */
    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        final /* synthetic */ a b;

        public d(a aVar) {
            this.b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C0364e.this.q().invoke(C0364e.this.p().get(this.b.getAdapterPosition()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0364e(M8.d serviceType) {
        super(g);
        C1346t.f(serviceType, "serviceType");
        this.service = serviceType;
        this.categoryTypeList = C1321q.k();
        this.onCategorySelectedListener = new Ka.l() { // from class: L8.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C0364e.s((jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G s(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b it) {
        C1346t.f(it, "it");
        return p079za.G.a;
    }

    public final List<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> p() {
        return this.categoryTypeList;
    }

    public final Ka.l<jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b, p079za.G> q() {
        return this.onCategorySelectedListener;
    }

    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a holder, int position) {
        C1346t.f(holder, "holder");
        holder.h(this.categoryTypeList.get(position), this.service, position < getItemCount() - 1);
    }

    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup parent, int viewType) {
        C1346t.f(parent, "parent");
        a aVar = new a(parent);
        View itemView = ((RecyclerView.F) aVar).itemView;
        C1346t.e(itemView, "itemView");
        itemView.setOnClickListener(new d(aVar));
        return aVar;
    }

    public final void u(List<? extends jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.categoryTypeList, value)) {
            return;
        }
        this.categoryTypeList = value;
        m(value);
    }

    public final void v(Ka.l<? super jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b, p079za.G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onCategorySelectedListener = lVar;
    }
}
