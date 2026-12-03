package W6;

import V6.d;
import V6.g;
import V6.j;
import V6.l;
import V6.m;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\b\u0017\u0018\u0000 &*\u0004\b\u0000\u0010\u0001*\u0014\b\u0001\u0010\u0005*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00010\u00062\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007:\u0001UB+\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\n¢\u0006\u0004\b\f\u0010\rB\u001f\b\u0016\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\n¢\u0006\u0004\b\f\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000!\"\u00028\u0000H\u0017¢\u0006\u0004\b\"\u0010#J)\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b$\u0010%J)\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H\u0016¢\u0006\u0004\b&\u0010%J\u001b\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0016¢\u0006\u0004\b'\u0010(R*\u00100\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00107\u001a\b\u0012\u0004\u0012\u00028\u0001018\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00109\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010+\u001a\u0004\b9\u0010-\"\u0004\b:\u0010/R.\u0010B\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010;8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010C\u001a\u0004\bD\u0010ER0\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010\u000eR4\u0010K\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010J2\u000e\u0010K\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010J8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b8\u0010L\"\u0004\b*\u0010MR\u0014\u0010P\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00010Q8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006V"}, d2 = {"LW6/c;", "Model", "LV6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LV6/a;", "", "LV6/m;", "itemList", "Lkotlin/Function1;", "interceptor", "<init>", "(LV6/m;LKa/l;)V", "(LKa/l;)V", "model", "n", "(Ljava/lang/Object;)LV6/l;", "", "models", "o", "(Ljava/util/List;)Ljava/util/List;", "", "position", "d", "(I)LV6/l;", "items", "", "resetFilter", "LV6/g;", "adapterNotifier", "p", "(Ljava/util/List;ZLV6/g;)LW6/c;", "", "h", "([Ljava/lang/Object;)LW6/c;", "g", "(Ljava/util/List;)LW6/c;", "i", "j", "()LW6/c;", "value", "c", "Z", "getActive", "()Z", "setActive", "(Z)V", "active", "LV6/j;", "LV6/j;", "l", "()LV6/j;", "setIdDistributor", "(LV6/j;)V", "idDistributor", "e", "isUseIdDistributor", "setUseIdDistributor", "LW6/b;", "f", "LW6/b;", "m", "()LW6/b;", "setItemFilter", "(LW6/b;)V", "itemFilter", "LV6/m;", "getItemList", "()LV6/m;", "LKa/l;", "getInterceptor", "()LKa/l;", "setInterceptor", "LV6/b;", "fastAdapter", "()LV6/b;", "(LV6/b;)V", "b", "()I", "adapterItemCount", "", "k", "()Ljava/util/List;", "adapterItems", "a", "fastadapter"}, k = 1, mv = {1, 4, 2})
public class c<Model, Item extends l<? extends RecyclerView.F>> extends V6.a<Item> implements V6.c {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean active;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private j<Item> idDistributor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isUseIdDistributor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private b<Model, Item> itemFilter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final m<Item> itemList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Ka.l<? super Model, ? extends Item> interceptor;

    public c(m<Item> mVar, Ka.l<? super Model, ? extends Item> lVar) {
        t.f(mVar, "itemList");
        t.f(lVar, "interceptor");
        this.itemList = mVar;
        this.interceptor = lVar;
        this.active = true;
        j<Item> jVar = (j<Item>) j.a;
        if (jVar == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mikepenz.fastadapter.IIdDistributor<Item>");
        }
        this.idDistributor = jVar;
        this.isUseIdDistributor = true;
        this.itemFilter = new b<>(this);
    }

    @Override // V6.c
    public int b() {
        if (this.active) {
            return this.itemList.size();
        }
        return 0;
    }

    @Override // V6.a, V6.c
    public void c(V6.b<Item> bVar) {
        m<Item> mVar = this.itemList;
        if (mVar instanceof Z6.c) {
            if (mVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mikepenz.fastadapter.utils.DefaultItemList<Item>");
            }
            ((Z6.c) mVar).g(bVar);
        }
        super.c(bVar);
    }

    @Override // V6.c
    public Item d(int position) {
        Item item = (Item) this.itemList.get(position);
        if (item != null) {
            return item;
        }
        throw new RuntimeException("A normal ModelAdapter does not allow null items.");
    }

    @Override // V6.a
    public V6.b<Item> e() {
        return super.e();
    }

    public c<Model, Item> g(List<? extends Model> items) {
        t.f(items, "items");
        return i(o(items));
    }

    @SafeVarargs
    public c<Model, Item> h(Model... items) {
        t.f(items, "items");
        return g(q.n(Arrays.copyOf(items, items.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<Model, Item> i(List<? extends Item> items) {
        t.f(items, "items");
        if (this.isUseIdDistributor) {
            l().b(items);
        }
        V6.b<Item> bVarE = e();
        if (bVarE != null) {
            this.itemList.d(items, bVarE.x(getOrder()));
            return this;
        }
        this.itemList.d(items, 0);
        return this;
    }

    public c<Model, Item> j() {
        m<Item> mVar = this.itemList;
        V6.b<Item> bVarE = e();
        mVar.c(bVarE != null ? bVarE.x(getOrder()) : 0);
        return this;
    }

    public List<Item> k() {
        return this.itemList.a();
    }

    public j<Item> l() {
        return this.idDistributor;
    }

    public b<Model, Item> m() {
        return this.itemFilter;
    }

    public Item n(Model model) {
        return (Item) this.interceptor.invoke(model);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<Item> o(List<? extends Model> models) {
        t.f(models, "models");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = models.iterator();
        while (it.hasNext()) {
            l lVarN = n(it.next());
            if (lVarN != null) {
                arrayList.add(lVarN);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<Model, Item> p(List<? extends Item> items, boolean resetFilter, g adapterNotifier) {
        Collection<d<Item>> collectionO;
        t.f(items, "items");
        if (this.isUseIdDistributor) {
            l().b(items);
        }
        if (resetFilter && m().getConstraint() != null) {
            m().b();
        }
        V6.b<Item> bVarE = e();
        if (bVarE != null && (collectionO = bVarE.o()) != null) {
            Iterator<T> it = collectionO.iterator();
            while (it.hasNext()) {
                ((d) it.next()).c(items, resetFilter);
            }
        }
        V6.b<Item> bVarE2 = e();
        this.itemList.b(items, bVarE2 != null ? bVarE2.x(getOrder()) : 0, adapterNotifier);
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Ka.l<? super Model, ? extends Item> lVar) {
        t.f(lVar, "interceptor");
        List list = null;
        this(new Z6.d(list, 1, list), lVar);
    }
}
