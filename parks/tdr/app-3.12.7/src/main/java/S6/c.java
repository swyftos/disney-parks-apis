package S6;

import R6.d;
import R6.g;
import R6.j;
import R6.l;
import R6.m;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\b\u0017\u0018\u0000 &*\u0004\b\u0000\u0010\u0001*\u0014\b\u0001\u0010\u0005*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002j\u0002`\u00042\b\u0012\u0004\u0012\u00028\u00010\u00062\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007:\u0001UB+\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\n¢\u0006\u0004\b\f\u0010\rB\u001f\b\u0016\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\n¢\u0006\u0004\b\f\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00028\u00012\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J/\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000!\"\u00028\u0000H\u0017¢\u0006\u0004\b\"\u0010#J)\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016¢\u0006\u0004\b$\u0010%J)\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H\u0016¢\u0006\u0004\b&\u0010%J\u001b\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0016¢\u0006\u0004\b'\u0010(R*\u00100\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00107\u001a\b\u0012\u0004\u0012\u00028\u0001018\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00109\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010+\u001a\u0004\b9\u0010-\"\u0004\b:\u0010/R.\u0010B\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010;8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010C\u001a\u0004\bD\u0010ER0\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010\u000eR4\u0010K\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010J2\u000e\u0010K\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010J8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b8\u0010L\"\u0004\b*\u0010MR\u0014\u0010P\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00010Q8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006V"}, d2 = {"LS6/c;", "Model", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LR6/a;", "", "LR6/m;", "itemList", "Lkotlin/Function1;", "interceptor", "<init>", "(LR6/m;LKa/l;)V", "(LKa/l;)V", "model", "n", "(Ljava/lang/Object;)LR6/l;", "", "models", "o", "(Ljava/util/List;)Ljava/util/List;", "", "position", "d", "(I)LR6/l;", "items", "", "resetFilter", "LR6/g;", "adapterNotifier", "p", "(Ljava/util/List;ZLR6/g;)LS6/c;", "", "h", "([Ljava/lang/Object;)LS6/c;", "g", "(Ljava/util/List;)LS6/c;", "i", "j", "()LS6/c;", "value", "c", "Z", "getActive", "()Z", "setActive", "(Z)V", "active", "LR6/j;", "LR6/j;", "l", "()LR6/j;", "setIdDistributor", "(LR6/j;)V", "idDistributor", "e", "isUseIdDistributor", "setUseIdDistributor", "LS6/b;", "f", "LS6/b;", "m", "()LS6/b;", "setItemFilter", "(LS6/b;)V", "itemFilter", "LR6/m;", "getItemList", "()LR6/m;", "LKa/l;", "getInterceptor", "()LKa/l;", "setInterceptor", "LR6/b;", "fastAdapter", "()LR6/b;", "(LR6/b;)V", "b", "()I", "adapterItemCount", "", "k", "()Ljava/util/List;", "adapterItems", "a", "fastadapter"}, k = 1, mv = {1, 4, 2})
public class c<Model, Item extends l<? extends RecyclerView.F>> extends R6.a<Item> implements R6.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean active;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private j<Item> idDistributor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isUseIdDistributor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b<Model, Item> itemFilter;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final m<Item> itemList;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super Model, ? extends Item> interceptor;

    public c(m<Item> itemList, Ka.l<? super Model, ? extends Item> interceptor) {
        C4448t.f(itemList, "itemList");
        C4448t.f(interceptor, "interceptor");
        this.itemList = itemList;
        this.interceptor = interceptor;
        this.active = true;
        j<Item> jVar = (j<Item>) j.f10556a;
        if (jVar == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mikepenz.fastadapter.IIdDistributor<Item>");
        }
        this.idDistributor = jVar;
        this.isUseIdDistributor = true;
        this.itemFilter = new b<>(this);
    }

    @Override // R6.c
    public int b() {
        if (this.active) {
            return this.itemList.size();
        }
        return 0;
    }

    @Override // R6.a, R6.c
    public void c(R6.b<Item> bVar) {
        m<Item> mVar = this.itemList;
        if (mVar instanceof V6.c) {
            if (mVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mikepenz.fastadapter.utils.DefaultItemList<Item>");
            }
            ((V6.c) mVar).g(bVar);
        }
        super.c(bVar);
    }

    @Override // R6.c
    public Item d(int position) {
        Item item = (Item) this.itemList.get(position);
        if (item != null) {
            return item;
        }
        throw new RuntimeException("A normal ModelAdapter does not allow null items.");
    }

    @Override // R6.a
    public R6.b<Item> e() {
        return super.e();
    }

    public c<Model, Item> g(List<? extends Model> items) {
        C4448t.f(items, "items");
        return i(o(items));
    }

    @SafeVarargs
    public c<Model, Item> h(Model... items) {
        C4448t.f(items, "items");
        return g(C4423q.n(Arrays.copyOf(items, items.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c<Model, Item> i(List<? extends Item> items) {
        C4448t.f(items, "items");
        if (this.isUseIdDistributor) {
            l().b(items);
        }
        R6.b<Item> bVarE = e();
        if (bVarE != null) {
            this.itemList.d(items, bVarE.x(getOrder()));
            return this;
        }
        this.itemList.d(items, 0);
        return this;
    }

    public c<Model, Item> j() {
        m<Item> mVar = this.itemList;
        R6.b<Item> bVarE = e();
        mVar.b(bVarE != null ? bVarE.x(getOrder()) : 0);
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
        return this.interceptor.invoke(model);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<Item> o(List<? extends Model> models) {
        C4448t.f(models, "models");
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
        C4448t.f(items, "items");
        if (this.isUseIdDistributor) {
            l().b(items);
        }
        if (resetFilter && m().getConstraint() != null) {
            m().b();
        }
        R6.b<Item> bVarE = e();
        if (bVarE != null && (collectionO = bVarE.o()) != null) {
            Iterator<T> it = collectionO.iterator();
            while (it.hasNext()) {
                ((d) it.next()).c(items, resetFilter);
            }
        }
        R6.b<Item> bVarE2 = e();
        this.itemList.c(items, bVarE2 != null ? bVarE2.x(getOrder()) : 0, adapterNotifier);
        return this;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(Ka.l<? super Model, ? extends Item> interceptor) {
        this(new V6.d(null, 1, null), interceptor);
        C4448t.f(interceptor, "interceptor");
    }
}
