package p310x9;

import Ka.l;
import Qa.m;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.ui.news.a;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.C4389s;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.A;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.properties.ObservableProperty;
import p337za.G;
import p337za.k;

/* JADX INFO: compiled from: NewsListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR7\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000f0&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Lx9/O;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "position", "Lza/G;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "getItemCount", "()I", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/view/LayoutInflater;", "b", "Landroid/view/LayoutInflater;", "layoutInflater", "", "Ljp/tokyodisneyresort/portalapp/ui/news/a;", "<set-?>", "c", "Lkotlin/properties/d;", "k", "()Ljava/util/List;", "n", "(Ljava/util/List;)V", "newsList", "Lkotlin/Function1;", "d", "LKa/l;", "l", "()LKa/l;", "o", "(LKa/l;)V", "onClickListener", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class O extends RecyclerView.h<RecyclerView.F> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final /* synthetic */ m<Object>[] f60475e = {p144kotlin.jvm.internal.O.d(new A(O.class, "newsList", "getNewsList()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p144kotlin.properties.d newsList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private l<? super jp.tokyodisneyresort.portalapp.ui.news.a, G> onClickListener;

    /* JADX INFO: compiled from: NewsListAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\u000fR\u001b\u0010\u0017\u001a\u00020\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\b\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lx9/O$a;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Landroid/view/View;", "view", "<init>", "(Lx9/O;Landroid/view/View;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "a", "Lza/k;", "f", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "newsLayout", "Landroid/widget/TextView;", "b", "getTitle", "()Landroid/widget/TextView;", "title", "c", "g", "startAt", "d", "e", "()Landroid/view/View;", "newIcon", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a extends RecyclerView.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final k newsLayout;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final k title;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final k startAt;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final k newIcon;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ O f60484e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(O o10, View view) {
            super(view);
            C4448t.f(view, "view");
            this.f60484e = o10;
            this.newsLayout = C4382l.f(this, R$id.news_layout);
            this.title = C4382l.f(this, R$id.title);
            this.startAt = C4382l.f(this, R$id.start_at);
            this.newIcon = C4382l.f(this, R$id.new_icon);
        }

        public final View e() {
            return (View) this.newIcon.getValue();
        }

        public final ConstraintLayout f() {
            return (ConstraintLayout) this.newsLayout.getValue();
        }

        public final TextView g() {
            return (TextView) this.startAt.getValue();
        }

        public final TextView getTitle() {
            return (TextView) this.title.getValue();
        }
    }

    /* JADX INFO: compiled from: NewsListAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements l<jp.tokyodisneyresort.portalapp.ui.news.a, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f60485a = new b();

        b() {
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(jp.tokyodisneyresort.portalapp.ui.news.a Diff) {
            C4448t.f(Diff, "$this$Diff");
            return Diff.getId();
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f60487b;

        public c(a aVar) {
            this.f60487b = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O.this.l().invoke(O.this.k().get(this.f60487b.getAdapterPosition()));
        }
    }

    /* JADX INFO: compiled from: Delegates.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J+\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"x9/O$d", "Lkotlin/properties/b;", "LQa/m;", "property", "oldValue", "newValue", "Lza/G;", "afterChange", "(LQa/m;Ljava/lang/Object;Ljava/lang/Object;)V", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends ObservableProperty<List<? extends jp.tokyodisneyresort.portalapp.ui.news.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ O f60488a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Object obj, O o10) {
            super(obj);
            this.f60488a = o10;
        }

        @Override // p144kotlin.properties.ObservableProperty
        protected void afterChange(m<?> property, List<? extends jp.tokyodisneyresort.portalapp.ui.news.a> oldValue, List<? extends jp.tokyodisneyresort.portalapp.ui.news.a> newValue) {
            C4448t.f(property, "property");
            new C4389s(oldValue, newValue, b.f60485a).d().c(this.f60488a);
        }
    }

    public O(Context context) {
        C4448t.f(context, "context");
        this.context = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        C4448t.e(layoutInflaterFrom, "from(...)");
        this.layoutInflater = layoutInflaterFrom;
        p144kotlin.properties.a aVar = p144kotlin.properties.a.f47295a;
        this.newsList = new d(C4423q.k(), this);
        this.onClickListener = new l() { // from class: x9.N
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return O.m((a) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m(jp.tokyodisneyresort.portalapp.ui.news.a aVar) {
        C4448t.f(aVar, "<unused var>");
        return G.f62060a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: getItemCount */
    public int getGlobalSize() {
        return k().size();
    }

    public final List<jp.tokyodisneyresort.portalapp.ui.news.a> k() {
        return (List) this.newsList.getValue(this, f60475e[0]);
    }

    public final l<jp.tokyodisneyresort.portalapp.ui.news.a, G> l() {
        return this.onClickListener;
    }

    public final void n(List<? extends jp.tokyodisneyresort.portalapp.ui.news.a> list) {
        C4448t.f(list, "<set-?>");
        this.newsList.setValue(this, f60475e[0], list);
    }

    public final void o(l<? super jp.tokyodisneyresort.portalapp.ui.news.a, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickListener = lVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onBindViewHolder(RecyclerView.F holder, int position) {
        C4448t.f(holder, "holder");
        if (holder instanceof a) {
            a aVar = (a) holder;
            jp.tokyodisneyresort.portalapp.ui.news.a aVar2 = k().get(position);
            aVar.getTitle().setText(aVar2.getTitle());
            TextView textViewG = aVar.g();
            Date startAt = aVar2.getStartAt();
            String string = this.context.getString(R$string.label_date_format_6);
            C4448t.e(string, "getString(...)");
            textViewG.setText(jp.tokyodisneyresort.portalapp.utils.O.a(startAt, string));
            aVar.e().setVisibility(aVar2.getIsNew() ? 0 : 8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        C4448t.f(parent, "parent");
        View viewInflate = this.layoutInflater.inflate(R$layout.list_item_news, parent, false);
        C4448t.e(viewInflate, "inflate(...)");
        a aVar = new a(this, viewInflate);
        aVar.f().setOnClickListener(new c(aVar));
        return aVar;
    }
}
